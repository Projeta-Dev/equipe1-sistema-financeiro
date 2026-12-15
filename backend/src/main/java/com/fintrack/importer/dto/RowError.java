package com.fintrack.importer.dto;

/*
 * FT-304 | Erro de uma linha do CSV.
 *
 * O que fazer:
 * 1. Componentes: int line (começa em 1 e conta o cabeçalho), String message.
 */
public record RowError() {
}
