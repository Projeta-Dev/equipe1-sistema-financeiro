package com.fintrack.shared.exception;

/*
 * FT-105 | Formato do JSON de todo erro da API.
 *
 * O que fazer:
 * 1. Componentes: Instant timestamp, int status, String error, String message, String path, List<String>
 *    details.
 * 2. details guarda um item por problema, por exemplo um por campo inválido.
 */
public record ApiError() {
}
