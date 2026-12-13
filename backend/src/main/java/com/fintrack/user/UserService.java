package com.fintrack.user;

/*
 * FT-101 | Dados do usuário logado.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor.
 * 2. UserResponse getProfile(Long userId): userRepository.findById(userId); vazio = ResourceNotFoundException;
 *    devolva UserResponse.from(user).
 */
public class UserService {
}
