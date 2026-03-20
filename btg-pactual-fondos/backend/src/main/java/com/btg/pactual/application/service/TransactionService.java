package com.btg.pactual.application.service;

import com.btg.pactual.application.dto.SubscribeFundRequest;
import com.btg.pactual.application.dto.TransactionDTO;
import com.btg.pactual.application.mapper.TransactionMapper;
import com.btg.pactual.domain.entity.Fund;
import com.btg.pactual.domain.entity.Transaction;
import com.btg.pactual.domain.entity.User;
import com.btg.pactual.domain.exception.FundNotFoundException;
import com.btg.pactual.domain.exception.InsufficientBalanceException;
import com.btg.pactual.domain.exception.UserNotFoundException;
import com.btg.pactual.domain.port.FundRepository;
import com.btg.pactual.domain.port.TransactionRepository;
import com.btg.pactual.domain.port.UserRepository;
import com.btg.pactual.domain.valueobject.Money;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Servicio de transacciones - Casos de uso de suscripción y cancelación de fondos.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final FundRepository fundRepository;
    private final NotificationApplicationService notificationService;
    private final TransactionMapper transactionMapper;

    /**
     * Suscribe un usuario a un fondo.
     */
    public Mono<TransactionDTO> subscribeFund(String userId, SubscribeFundRequest request) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.error(new UserNotFoundException(userId)))
                .flatMap(user -> fundRepository.findById(request.getFundId())
                        .switchIfEmpty(Mono.error(new FundNotFoundException(request.getFundId())))
                        .flatMap(fund -> performSubscription(user, fund, request)));
    }

    /**
     * Realiza la suscripción a un fondo.
     */
    private Mono<TransactionDTO> performSubscription(User user, Fund fund, SubscribeFundRequest request) {
        if (!fund.meetsMinimumAmount(fund.getMinAmount())) {
            return Mono.error(new IllegalArgumentException("El monto mínimo del fondo es inválido"));
        }

        if (!user.hasSufficientBalance(fund.getMinAmount())) {
            return Mono.error(new InsufficientBalanceException(fund.getName()));
        }

        // Deducir saldo del usuario
        user.deductBalance(fund.getMinAmount());

        // Crear transacción
        Transaction transaction = Transaction.createSubscription(
                user.getId(),
                fund.getId(),
                fund.getName(),
                fund.getMinAmount()
        );

        return userRepository.save(user)
                .flatMap(savedUser -> transactionRepository.save(transaction)
                        .flatMap(savedTransaction -> {
                            // Enviar notificación
                            return notificationService.sendNotification(
                                    user,
                                    fund,
                                    savedTransaction,
                                    request.getNotificationChannel()
                            ).then(Mono.just(transactionMapper.toDTO(savedTransaction)))
                                    .doOnSuccess(tx -> log.info("Suscripción completada: usuario={}, fondo={}", 
                                            user.getId(), fund.getName()));
                        }));
    }

    /**
     * Cancela la suscripción de un usuario a un fondo.
     */
    public Mono<TransactionDTO> cancelSubscription(String userId, String fundId) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.error(new UserNotFoundException(userId)))
                .flatMap(user -> fundRepository.findById(fundId)
                        .switchIfEmpty(Mono.error(new FundNotFoundException(fundId)))
                        .flatMap(fund -> performCancellation(user, fund)));
    }

    /**
     * Realiza la cancelación de suscripción a un fondo.
     */
    private Mono<TransactionDTO> performCancellation(User user, Fund fund) {
        // Verificar que el usuario tiene una suscripción activa
        return transactionRepository.findByUserIdAndFundId(user.getId(), fund.getId())
                .collectList()
                .flatMap(transactions -> {
                    if (transactions.isEmpty()) {
                        return Mono.error(new IllegalStateException(
                                "El usuario no tiene una suscripción activa a este fondo"));
                    }

                    // Devolver el monto al usuario
                    user.addBalance(fund.getMinAmount());

                    // Crear transacción de cancelación
                    Transaction transaction = Transaction.createCancellation(
                            user.getId(),
                            fund.getId(),
                            fund.getName(),
                            fund.getMinAmount()
                    );

                    return userRepository.save(user)
                            .flatMap(savedUser -> transactionRepository.save(transaction)
                                    .map(transactionMapper::toDTO)
                                    .doOnSuccess(tx -> log.info("Cancelación completada: usuario={}, fondo={}", 
                                            user.getId(), fund.getName())));
                });
    }

    /**
     * Obtiene el historial de transacciones de un usuario.
     */
    public Flux<TransactionDTO> getTransactionHistory(String userId) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.error(new UserNotFoundException(userId)))
                .flatMapMany(user -> transactionRepository.findByUserId(userId)
                        .map(transactionMapper::toDTO)
                        .doOnNext(tx -> log.debug("Transacción obtenida: {}", tx.getId())));
    }

    /**
     * Obtiene una transacción por su ID.
     */
    public Mono<TransactionDTO> getTransactionById(String transactionId) {
        return transactionRepository.findById(transactionId)
                .map(transactionMapper::toDTO);
    }
}
