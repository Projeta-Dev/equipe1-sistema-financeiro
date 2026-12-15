package com.fintrack.auth;

/*
 * FT-101 e FT-102 | Testes unitários do AuthService.
 *
 * O que fazer:
 * 1. Coloque @ExtendWith(MockitoExtension.class) na classe.
 * 2. Declare os repositories com @Mock e o service com @InjectMocks. O banco não é usado.
 * 3. Cada teste é um método @Test em três partes: given (when(...).thenReturn(...)), when (chamar o service),
 *    then (assertThat ou assertThrows).
 * 4. Casos sugeridos: cadastro salva a senha com hash; e-mail repetido dá ConflictException; login devolve
 *    token; senha errada dá InvalidCredentialsException.
 */
class AuthServiceTest {
}
