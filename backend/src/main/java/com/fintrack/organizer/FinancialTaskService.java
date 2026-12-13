package com.fintrack.organizer;

/*
 * FT-603 | Regras do organizador.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: FinancialTaskRepository e UserRepository.
 * 2. findAll, findById, create, update e delete. Busque sempre com findByIdAndUserId(id, userId). Vazio =
 *    ResourceNotFoundException (404).
 * 3. markAsDone(id, userId): busque a tarefa e chame setDone(true).
 *
 * Dica: o CategoryService é o modelo: esta classe é quase uma cópia dele.
 */
public class FinancialTaskService {
}
