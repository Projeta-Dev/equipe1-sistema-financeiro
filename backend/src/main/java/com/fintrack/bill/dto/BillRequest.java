package com.fintrack.bill.dto;

/*
 * FT-502 | JSON de criar e editar conta a pagar.
 *
 * O que fazer:
 * 1. description (@NotBlank, @Size(max = 255)), amount (@NotNull, @Positive), dueDate (@NotNull) e categoryId
 *    opcional.
 */
public record BillRequest() {
}
