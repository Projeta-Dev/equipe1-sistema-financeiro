package com.fintrack.child;

/*
 * FT-602 | Entidade da tabela allowances: mesada do perfil infantil.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "allowances") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. child: User (com role CHILD), @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name =
 *    "child_id", nullable = false).
 * 3. amount: BigDecimal; frequency: Frequency (STRING); nextPaymentDate: LocalDate; active: boolean.
 * 4. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 */
public class Allowance {
}
