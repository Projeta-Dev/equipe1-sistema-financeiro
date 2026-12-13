package com.fintrack.bill.dto;

/*
 * FT-502 | JSON de pagar uma conta.
 *
 * O que fazer:
 * 1. Long accountId e LocalDate paidOn com @NotNull; Long categoryId opcional (obrigatório só se a conta a
 *    pagar não tiver categoria).
 */
public record BillPaymentRequest() {
}
