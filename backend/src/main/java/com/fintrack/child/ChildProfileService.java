package com.fintrack.child;

/*
 * FT-602 | Perfis infantis e mesadas, usados pelo responsável.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: UserRepository, AllowanceRepository e
 *    PasswordEncoder.
 * 2. createChild(ChildRequest, parentId): o responsável não pode ser CHILD; e-mail único como no cadastro;
 *    salve um User com Role.CHILD e parent = responsável.
 * 3. findChildren(parentId): userRepository.findAllByParentIdOrderByNameAsc.
 * 4. findAllowances, createAllowance e deleteAllowance: confira antes que o filho é do responsável
 *    (findByIdAndParentId; vazio = 404).
 *
 * Dica: as metas simples do perfil infantil usam o mesmo GoalService, logado como a criança.
 */
public class ChildProfileService {
}
