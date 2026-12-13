package com.fintrack.shared.exception;

/*
 * FT-105 | Recurso inexistente. Vira 404.
 *
 * O que fazer:
 * 1. Faça extends RuntimeException.
 * 2. Construtor (String resource, Long id) que chama super(resource + " " + id + " não encontrado").
 *
 * Dica: use 404 também quando o dado é de outro usuário: assim a API não confirma que ele existe.
 */
public class ResourceNotFoundException {
}
