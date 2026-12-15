package com.fintrack.bill.dto;

/*
 * FT-502 | Conta a pagar devolvida pela API.
 *
 * O que fazer:
 * 1. Componentes: id, description, amount, dueDate, categoryId, paid, paidOn, paymentTransactionId.
 * 2. Crie o método estático from(Bill x) que converte a entidade. Nunca devolva a entidade direto na API.
 */
public record BillResponse() {
}
