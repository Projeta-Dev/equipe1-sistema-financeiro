package com.fintrack.shared.exception;

/*
 * FT-105 | Transforma exceções em respostas HTTP com corpo ApiError.
 *
 * O que fazer:
 * 1. Coloque @RestControllerAdvice na classe.
 * 2. Crie um método @ExceptionHandler(Xxx.class) por exceção, devolvendo ResponseEntity<ApiError>:
 *    ResourceNotFound -> 404, InvalidCredentials -> 401, Conflict -> 409, BusinessRule -> 422.
 * 3. MethodArgumentNotValidException (falha do @Valid) -> 400, com um item em details por campo:
 *    ex.getBindingResult().getFieldErrors() -> "campo: mensagem".
 * 4. Exception (qualquer outra) -> 500 com mensagem genérica. Nunca devolva ex.getMessage() nesse caso.
 *
 * Dica: crie um método privado build(status, message, request, details) para não repetir a montagem do
 *       ApiError. O path vem de HttpServletRequest.getRequestURI().
 */
public class GlobalExceptionHandler {
}
