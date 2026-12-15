package com.fintrack.alert;

/*
 * FT-402 | Entidade da tabela alerts: aviso para o usuário.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "alerts") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. type: AlertType (STRING, length 30); message: String (length 255); readAt: Instant (nulo = não lido).
 * 4. budget: Budget, @ManyToOne(fetch = FetchType.LAZY), coluna budget_id, opcional.
 * 5. FT-503 acrescenta bill: Bill, @ManyToOne(fetch = FetchType.LAZY), coluna bill_id, opcional.
 * 6. Construtor privado + métodos estáticos budgetExceeded(user, budget, message) e, no FT-503, billDue(user,
 *    bill, message). Método markAsRead() preenche readAt.
 *
 * Dica: os métodos estáticos garantem que todo alerta de orçamento tenha budget preenchido.
 */
public class Alert {
}
