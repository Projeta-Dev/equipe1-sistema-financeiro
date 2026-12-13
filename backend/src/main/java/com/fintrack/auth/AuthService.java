package com.fintrack.auth;

/*
 * FT-101 e FT-102 | Cadastro e login.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: UserRepository, PasswordEncoder e, no FT-102,
 *    JwtService.
 * 2. FT-101 register(RegisterRequest): normalize o e-mail (trim e toLowerCase); se existsByEmail, lance
 *    ConflictException; gere o hash com passwordEncoder.encode; salve o User e devolva UserResponse.
 * 3. FT-102 login(LoginRequest): findByEmail; confira com passwordEncoder.matches(senha, hash); se o usuário
 *    não existir ou a senha estiver errada, lance InvalidCredentialsException nos dois casos.
 * 4. FT-102: devolva new TokenResponse(jwtService.generateToken(user), "Bearer",
 *    jwtService.getExpirationSeconds()).
 */
public class AuthService {
}
