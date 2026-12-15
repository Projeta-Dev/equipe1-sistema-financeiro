package com.fintrack.transaction.dto;

/*
 * FT-201 | Transação devolvida pela API.
 *
 * O que fazer:
 * 1. Componentes: id, accountId, accountName, categoryId, categoryName, type, amount, transactionDate,
 *    description.
 * 2. Crie o método estático from(Transaction x) que converte a entidade. Nunca devolva a entidade direto na
 *    API.
 *
 * Dica: chame from dentro do service: conta e categoria são LAZY e só carregam com a transação de banco aberta.
 */
public record TransactionResponse() {
}
