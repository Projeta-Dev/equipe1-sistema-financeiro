package com.fintrack.importer.dto;

/*
 * FT-304 | Resultado da importação.
 *
 * O que fazer:
 * 1. Componentes: int importedRows, List<RowError> errors.
 * 2. Com erros, importedRows é 0: o arquivo inteiro é rejeitado.
 */
public record ImportResult() {
}
