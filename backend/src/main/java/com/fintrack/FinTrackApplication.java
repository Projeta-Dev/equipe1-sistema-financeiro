package com.fintrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Ponto de partida da aplicação. Não precisa mexer.
 * No FT-501, acrescente @EnableScheduling aqui para a rotina diária funcionar.
 */
@SpringBootApplication
public class FinTrackApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinTrackApplication.class, args);
    }
}
