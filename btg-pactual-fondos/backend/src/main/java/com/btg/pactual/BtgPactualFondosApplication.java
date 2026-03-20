package com.btg.pactual;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

/**
 * Aplicación principal de BTG Pactual Fondos.
 * Plataforma de gestión de fondos de inversión con arquitectura hexagonal.
 */
@SpringBootApplication
@EnableReactiveMongoRepositories(basePackages = "com.btg.pactual.infrastructure.persistence")
@ComponentScan(basePackages = {
    "com.btg.pactual.presentation",
    "com.btg.pactual.application",
    "com.btg.pactual.infrastructure"
})
public class BtgPactualFondosApplication {

    public static void main(String[] args) {
        SpringApplication.run(BtgPactualFondosApplication.class, args);
    }
}
