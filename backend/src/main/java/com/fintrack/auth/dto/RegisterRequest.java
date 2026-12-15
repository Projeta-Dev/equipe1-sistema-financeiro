package com.fintrack.auth.dto;

/*
 * FT-101 | JSON do cadastro.
 *
 * O que fazer:
 * 1. String name com @NotBlank e @Size(max = 100).
 * 2. String email com @NotBlank, @Email e @Size(max = 150).
 * 3. String password com @NotBlank e @Size(min = 8, max = 72). O BCrypt ignora o que passa de 72 bytes.
 */
public record RegisterRequest() {
}
