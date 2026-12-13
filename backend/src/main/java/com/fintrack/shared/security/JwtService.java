package com.fintrack.shared.security;

/*
 * FT-102 | Gera o token JWT entregue no login.
 *
 * O que fazer:
 * 1. Coloque @Service. Receba pelo construtor o JwtEncoder e o valor de fintrack.jwt.expiration-minutes (com
 *    @Value).
 * 2. Método String generateToken(User user): monte um JwtClaimsSet com issuer "fintrack", issuedAt agora,
 *    expiresAt agora + expiração, subject = id do usuário e claim "role".
 * 3. Assine com JwsHeader.with(MacAlgorithm.HS256) e devolva jwtEncoder.encode(...).getTokenValue().
 * 4. Método long getExpirationSeconds() para o TokenResponse.
 */
public class JwtService {
}
