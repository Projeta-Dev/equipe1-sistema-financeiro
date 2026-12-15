package com.fintrack.alert;

/*
 * FT-402 | Lista e marca alertas como lidos.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependência: AlertRepository.
 * 2. findAll(userId): findAllByUserIdOrderByCreatedAtDesc, convertendo para AlertResponse.
 * 3. markAsRead(id, userId): Busque sempre com findByIdAndUserId(id, userId). Vazio = ResourceNotFoundException
 *    (404). Depois chame alert.markAsRead().
 */
public class AlertService {
}
