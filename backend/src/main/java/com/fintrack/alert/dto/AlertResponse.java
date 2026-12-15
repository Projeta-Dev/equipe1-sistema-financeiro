package com.fintrack.alert.dto;

/*
 * FT-402 | Alerta devolvido pela API.
 *
 * O que fazer:
 * 1. Componentes: Long id, AlertType type, String message, Instant createdAt, boolean read.
 * 2. Crie o método estático from(Alert x) que converte a entidade. Nunca devolva a entidade direto na API.
 */
public record AlertResponse() {
}
