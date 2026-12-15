package com.fintrack.organizer;

/*
 * FT-603 | Entidade da tabela financial_tasks: tarefa do organizador.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "financial_tasks") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. title: String (length 120); notes: String (length 500, opcional); dueDate: LocalDate (opcional); done:
 *    boolean (começa false).
 * 4. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 */
public class FinancialTask {
}
