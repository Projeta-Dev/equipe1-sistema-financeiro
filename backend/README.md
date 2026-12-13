# FinTrack: back-end

API REST em Java 21 + Spring Boot 4.1, com PostgreSQL, Flyway (tabelas), Spring Security (login com token JWT) e
Swagger.

Todas as classes já existem, mas estão vazias. Cada arquivo tem no topo um comentário com o card, o que fazer e
como fazer. Basta abrir o arquivo do seu card e seguir os passos.

## Como rodar

Precisa de JDK 21, Maven e Docker (ou um PostgreSQL instalado com banco, usuário e senha `fintrack`).

```bash
cd backend
docker compose up -d      # sobe o PostgreSQL
mvn spring-boot:run       # sobe a API
```

- Hello World (depois do FT-006): http://localhost:8080/hello
- Swagger, para testar as rotas: http://localhost:8080/swagger-ui.html
- Testes: `mvn test`

## Como fazer um card

Crie as classes nesta ordem. Cada passo só usa o que veio antes, então o código compila a cada etapa.

| Passo | O que | Onde |
| --- | --- | --- |
| 1 | Migração (a tabela) | `src/main/resources/db/migration/`, veja o README de lá |
| 2 | Entidade | `Xxx.java` |
| 3 | Repository | `XxxRepository.java` |
| 4 | DTOs | `dto/XxxRequest.java` e `dto/XxxResponse.java` |
| 5 | Service (as regras) | `XxxService.java` |
| 6 | Controller (as rotas) | `XxxController.java` |
| 7 | Teste | `src/test/java/.../XxxServiceTest.java` |
| 8 | Testar no Swagger | http://localhost:8080/swagger-ui.html |

Rode `mvn spring-boot:run` depois do passo 2. Se a entidade não bater com a tabela, o erro aparece na hora.

## Ordem dos cards

Os cards da Etapa 1 dependem uns dos outros. Faça nesta ordem:

1. **FT-006** Hello World
2. **FT-105** Exceções e tratamento de erros
3. **FT-101** Usuário e cadastro
4. **FT-102** Login e token. A partir daqui, as rotas exigem token.
5. **FT-103** Categorias e **FT-104** Contas (podem ser em paralelo)

Depois: Etapa 2 (FT-201 a FT-204), Etapa 3 e assim por diante.

## Onde está cada card

| Card | Arquivos |
| --- | --- |
| FT-006 | `shared/HelloController` |
| FT-101 | `shared/entity/BaseEntity`, `user/*`, `auth/AuthService`, `auth/AuthController`, `auth/dto/RegisterRequest`, `PasswordEncoder` no `SecurityConfig` |
| FT-102 | `shared/security/*`, `shared/config/OpenApiConfig`, `auth/dto/LoginRequest`, `auth/dto/TokenResponse` |
| FT-103 | `category/*` e `transaction/TransactionType` |
| FT-104 | `account/*` |
| FT-105 | `shared/exception/*` |
| FT-201 | `transaction/*` (menos o filtro) |
| FT-202, FT-203 | `dashboard/*` |
| FT-204 | Validações dos `dto/*Request` |
| FT-301 | `transaction/dto/TransactionFilter` e o `findAll` do `TransactionService` |
| FT-302 | `DashboardService.monthlyEvolution` |
| FT-303 | `TransactionService.exportCsv` e `GET /transactions/export` |
| FT-304 | `importer/*` |
| FT-401 | `budget/*` |
| FT-402 | `alert/*` e `BudgetService.checkBudgetAlert` |
| FT-403 | `goal/*` |
| FT-501 | `recurrence/*` e `shared/DailyScheduler` |
| FT-502 | `bill/*` |
| FT-503 | `BillService.generateDueReminders` e o campo `bill` do `Alert` |
| FT-602 | `child/*`, campo `parent` do `User` e a regra no `SecurityConfig` |
| FT-603 | `organizer/*` |

## Regras

- **Dono do dado:** o id do usuário vem só do token, com `CurrentUser.id(jwt)`. Toda busca usa
  `findByIdAndUserId`. Dado de outro usuário responde 404.
- **Dinheiro:** sempre `BigDecimal`, nunca `double`.
- **Resposta:** o controller devolve sempre um `XxxResponse`, nunca a entidade.
- **Banco:** migração que já foi para a `main` nunca é editada. Mudança no banco entra em um arquivo novo.
- **Card pronto:** pode apagar o comentário de instrução do topo do arquivo.
