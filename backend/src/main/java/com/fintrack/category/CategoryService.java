package com.fintrack.category;

/*
 * FT-103 | Regras das categorias.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: CategoryRepository e UserRepository.
 * 2. findAll(userId): findAllByUserIdOrderByNameAsc, convertendo com stream().map(CategoryResponse::from).
 * 3. findById(id, userId). Busque sempre com findByIdAndUserId(id, userId). Vazio = ResourceNotFoundException
 *    (404).
 * 4. create(request, userId): se existsByUserIdAndNameIgnoreCaseAndType, lance ConflictException; senão salve
 *    new Category(userRepository.getReferenceById(userId), nome, tipo).
 * 5. update(id, request, userId): busque como no findById, repita a checagem de nome e use os setters.
 * 6. delete(id, userId): busque e apague. Depois do FT-201, bloqueie com ConflictException se a categoria já
 *    estiver em alguma transação.
 *
 * Dica: getReferenceById não consulta o banco: só cria a referência ao usuário para salvar o user_id.
 */
public class CategoryService {
}
