package com.fintrack.shared.entity;

/*
 * FT-101 | Pai de todas as entidades: id e data de criação.
 *
 * O que fazer:
 * 1. Coloque @MappedSuperclass na classe (ela não vira tabela; os campos vão para a tabela de cada filha).
 * 2. Campo id: Long, com @Id e @GeneratedValue(strategy = GenerationType.IDENTITY).
 * 3. Campo createdAt: Instant, com @CreationTimestamp e @Column(name = "created_at", nullable = false,
 *    updatable = false).
 * 4. Só getters. Toda entidade do projeto faz extends BaseEntity.
 */
public abstract class BaseEntity {
}
