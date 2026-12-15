package com.fintrack.transaction;

/*
 * FT-201 | Testes unitários do TransactionService.
 *
 * O que fazer:
 * 1. Coloque @ExtendWith(MockitoExtension.class) na classe.
 * 2. Declare os repositories com @Mock e o service com @InjectMocks. O banco não é usado.
 * 3. Cada teste é um método @Test em três partes: given (when(...).thenReturn(...)), when (chamar o service),
 *    then (assertThat ou assertThrows).
 * 4. Casos sugeridos: create salva; conta de outro usuário dá 404; categoria com tipo diferente dá
 *    BusinessRuleException.
 */
class TransactionServiceTest {
}
