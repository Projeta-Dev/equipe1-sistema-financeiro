package com.fintrack.importer;

/*
 * FT-304 | Lê um CSV e cria as transações. Tudo ou nada.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: TransactionRepository, AccountRepository,
 *    CategoryRepository e UserRepository.
 * 2. importCsv(userId, accountId, MultipartFile file): rejeite arquivo vazio ou maior que 1 MB
 *    (BusinessRuleException) e busque a conta do usuário (404).
 * 3. Leia com BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8)). A primeira
 *    linha precisa ser data;descricao;valor;tipo;categoria.
 * 4. Para cada linha: separe por ";", converta data, valor (maior que 0) e tipo, e ache a categoria do usuário
 *    pelo nome. Problema na linha: guarde um RowError e siga para a próxima.
 * 5. Se houver algum erro, devolva new ImportResult(0, erros) sem salvar nada. Senão, salve tudo e devolva a
 *    quantidade.
 *
 * Dica: exemplo de linha válida: 2026-12-05;Mercado;152.30;EXPENSE;Alimentação
 */
public class ImportService {
}
