package com.fintrack.account.dto;

/*
 * FT-104 | Conta devolvida pela API.
 *
 * O que fazer:
 * 1. Componentes: Long id, String name, AccountType type, BigDecimal initialBalance.
 * 2. Crie o método estático from(Account x) que converte a entidade. Nunca devolva a entidade direto na API.
 */
public record AccountResponse() {
}
