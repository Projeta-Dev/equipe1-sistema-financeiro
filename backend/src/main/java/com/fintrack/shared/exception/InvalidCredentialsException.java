package com.fintrack.shared.exception;

/*
 * FT-105 | Login com e-mail ou senha errados. Vira 401.
 *
 * O que fazer:
 * 1. Faça extends RuntimeException.
 * 2. Construtor sem parâmetros com a mensagem fixa "E-mail ou senha inválidos".
 *
 * Dica: a mensagem não pode dizer se o erro foi no e-mail ou na senha.
 */
public class InvalidCredentialsException {
}
