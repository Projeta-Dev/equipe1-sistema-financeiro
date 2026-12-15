package com.fintrack.goal;

/*
 * FT-403 | Entidade da tabela goals: meta de economia.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "goals") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. name: String (length 100); targetAmount e savedAmount: BigDecimal (precision 14, scale 2); deadline:
 *    LocalDate (opcional).
 * 4. savedAmount começa em BigDecimal.ZERO. Método addContribution(BigDecimal amount) soma ao savedAmount.
 * 5. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 */
public class Goal {
}
