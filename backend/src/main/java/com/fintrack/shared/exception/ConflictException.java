package com.fintrack.shared.exception;

/*
 * FT-105 | Conflito com dado existente. Vira 409.
 *
 * O que fazer:
 * 1. Faça extends RuntimeException com construtor (String message).
 * 2. Exemplos de uso: e-mail já cadastrado, categoria com nome repetido, conta com transações.
 */
public class ConflictException {
}
