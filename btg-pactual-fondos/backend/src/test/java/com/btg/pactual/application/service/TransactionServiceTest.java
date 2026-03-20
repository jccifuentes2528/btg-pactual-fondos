package com.btg.pactual.application.service;

import com.btg.pactual.application.dto.SubscribeFundRequest;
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
import com.btg.pactual.domain.valueobject.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias para TransactionService.
 */
@DisplayName("TransactionService Tests")
@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private FundRepository fundRepository;

    @Mock
    private NotificationApplicationService notificationService;

    @Mock
    private TransactionMapper transactionMapper;

    private TransactionService transactionService;

    @BeforeEach
    void setUp() {
        transactionService = new TransactionService(
                transactionRepository,
                userRepository,
                fundRepository,
                notificationService,
                transactionMapper
        );
    }

    @Test
    @DisplayName("Should subscribe to fund successfully")
    void testSubscribeFundSuccess() {
        String userId = "user123";
        String fundId = "fund123";
        SubscribeFundRequest request = new SubscribeFundRequest(fundId, "EMAIL");

        User user = User.create(
                "user@example.com",
                "password",
                "User",
                UserRole.CLIENTE,
                Money.of(500000)
        );
        user.setId(userId);

        Fund fund = Fund.create(
                "FPV_BTG_PACTUAL_RECAUDADORA",
                Money.of(75000),
                "FPV",
                "Description"
        );
        fund.setId(fundId);

        Transaction transaction = Transaction.createSubscription(
                userId,
                fundId,
                fund.getName(),
                fund.getMinAmount()
        );

        when(userRepository.findById(userId)).thenReturn(Mono.just(user));
        when(fundRepository.findById(fundId)).thenReturn(Mono.just(fund));
        when(userRepository.save(any(User.class))).thenReturn(Mono.just(user));
        when(transactionRepository.save(any(Transaction.class))).thenReturn(Mono.just(transaction));
        when(notificationService.sendNotification(any(), any(), any(), anyString()))
                .thenReturn(Mono.empty());
        when(transactionMapper.toDTO(any(Transaction.class))).thenReturn(
                com.btg.pactual.application.dto.TransactionDTO.builder()
                        .id(transaction.getId())
                        .userId(userId)
                        .fundId(fundId)
                        .fundName("FPV_BTG_PACTUAL_RECAUDADORA")
                        .type("SUSCRIPCION")
                        .amount(java.math.BigDecimal.valueOf(75000))
                        .status("COMPLETADA")
                        .description("Suscripción al fondo")
                        .createdAt(transaction.getCreatedAt())
                        .updatedAt(transaction.getUpdatedAt())
                        .build()
        );

        StepVerifier.create(transactionService.subscribeFund(userId, request))
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    @DisplayName("Should fail subscription when user not found")
    void testSubscribeFundUserNotFound() {
        String userId = "nonexistent";
        SubscribeFundRequest request = new SubscribeFundRequest("fund123", "EMAIL");

        when(userRepository.findById(userId)).thenReturn(Mono.empty());

        StepVerifier.create(transactionService.subscribeFund(userId, request))
                .expectError(UserNotFoundException.class)
                .verify();
    }

    @Test
    @DisplayName("Should fail subscription when fund not found")
    void testSubscribeFundNotFound() {
        String userId = "user123";
        String fundId = "nonexistent";
        SubscribeFundRequest request = new SubscribeFundRequest(fundId, "EMAIL");

        User user = User.create(
                "user@example.com",
                "password",
                "User",
                UserRole.CLIENTE,
                Money.of(500000)
        );

        when(userRepository.findById(userId)).thenReturn(Mono.just(user));
        when(fundRepository.findById(fundId)).thenReturn(Mono.empty());

        StepVerifier.create(transactionService.subscribeFund(userId, request))
                .expectError(FundNotFoundException.class)
                .verify();
    }

    @Test
    @DisplayName("Should fail subscription when insufficient balance")
    void testSubscribeFundInsufficientBalance() {
        String userId = "user123";
        String fundId = "fund123";
        SubscribeFundRequest request = new SubscribeFundRequest(fundId, "EMAIL");

        User user = User.create(
                "user@example.com",
                "password",
                "User",
                UserRole.CLIENTE,
                Money.of(50000) // Less than fund minimum
        );

        Fund fund = Fund.create(
                "FPV_BTG_PACTUAL_RECAUDADORA",
                Money.of(75000),
                "FPV",
                "Description"
        );

        when(userRepository.findById(userId)).thenReturn(Mono.just(user));
        when(fundRepository.findById(fundId)).thenReturn(Mono.just(fund));

        StepVerifier.create(transactionService.subscribeFund(userId, request))
                .expectError(InsufficientBalanceException.class)
                .verify();
    }

    @Test
    @DisplayName("Should get transaction history")
    void testGetTransactionHistory() {
        String userId = "user123";
        String fundId = "fund123";

        User user = User.create(
                "user@example.com",
                "password",
                "User",
                UserRole.CLIENTE,
                Money.of(500000)
        );

        Transaction transaction = Transaction.createSubscription(
                userId,
                fundId,
                "FPV_BTG_PACTUAL_RECAUDADORA",
                Money.of(75000)
        );

        when(userRepository.findById(userId)).thenReturn(Mono.just(user));
        when(transactionRepository.findByUserId(userId)).thenReturn(Flux.just(transaction));
        when(transactionMapper.toDTO(any(Transaction.class))).thenReturn(
                com.btg.pactual.application.dto.TransactionDTO.builder()
                        .id(transaction.getId())
                        .userId(userId)
                        .fundId(fundId)
                        .fundName("FPV_BTG_PACTUAL_RECAUDADORA")
                        .type("SUSCRIPCION")
                        .amount(java.math.BigDecimal.valueOf(75000))
                        .status("COMPLETADA")
                        .description("Suscripción al fondo")
                        .createdAt(transaction.getCreatedAt())
                        .updatedAt(transaction.getUpdatedAt())
                        .build()
        );

        StepVerifier.create(transactionService.getTransactionHistory(userId))
                .expectNextCount(1)
                .verifyComplete();
    }
}
