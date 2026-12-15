package com.fintrack.budget;

/*
 * FT-401 | Testes unitários do BudgetService.
 *
 * O que fazer:
 * 1. Coloque @ExtendWith(MockitoExtension.class) na classe.
 * 2. Declare os repositories com @Mock e o service com @InjectMocks. O banco não é usado.
 * 3. Cada teste é um método @Test em três partes: given (when(...).thenReturn(...)), when (chamar o service),
 *    then (assertThat ou assertThrows).
 * 4. Casos sugeridos: categoria de receita é recusada; segundo orçamento no mesmo mês dá ConflictException;
 *    estouro cria alerta.
 */
class BudgetServiceTest {
}
