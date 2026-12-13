package com.fintrack.recurrence;

/*
 * FT-501 | Entidade da tabela recurrences: lançamento que se repete.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "recurrences") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. account: Account e category: Category, ambos @ManyToOne(fetch = FetchType.LAZY, optional = false).
 * 4. type: TransactionType; amount: BigDecimal; description: String (opcional); frequency: Frequency (STRING).
 * 5. startDate, endDate (opcional) e nextDate: LocalDate; active: boolean. No construtor, nextDate = startDate
 *    e active = true.
 * 6. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 */
public class Recurrence {
}
