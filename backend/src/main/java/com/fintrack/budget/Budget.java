package com.fintrack.budget;

/*
 * FT-401 | Entidade da tabela budgets: limite de gasto de uma categoria num mês.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "budgets") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. category: Category, @ManyToOne(fetch = FetchType.LAZY, optional = false), coluna category_id.
 * 4. referenceMonth: LocalDate (sempre o dia 1 do mês); limitAmount: BigDecimal (precision 14, scale 2).
 * 5. No construtor público, receba YearMonth month e guarde month.atDay(1). Crie getMonth() devolvendo
 *    YearMonth.from(referenceMonth).
 * 6. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 */
public class Budget {
}
