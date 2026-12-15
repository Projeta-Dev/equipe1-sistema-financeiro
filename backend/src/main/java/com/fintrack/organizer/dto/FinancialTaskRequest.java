package com.fintrack.organizer.dto;

/*
 * FT-603 | JSON de criar e editar tarefa.
 *
 * O que fazer:
 * 1. String title com @NotBlank e @Size(max = 120); String notes com @Size(max = 500); LocalDate dueDate
 *    opcional.
 */
public record FinancialTaskRequest() {
}
