package com.fintrack.account;

/*
 * FT-104 | Regras das contas.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: AccountRepository e UserRepository.
 * 2. findAll, findById, create e update: mesmo caminho do CategoryService. Busque sempre com
 *    findByIdAndUserId(id, userId). Vazio = ResourceNotFoundException (404).
 * 3. delete(id, userId): busque e apague. Depois do FT-201, bloqueie com ConflictException se a conta tiver
 *    transações.
 *
 * Dica: o CategoryService é o modelo: esta classe é quase uma cópia dele.
 */
public class AccountService {
}
