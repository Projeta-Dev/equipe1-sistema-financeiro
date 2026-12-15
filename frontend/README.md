# FinTrack: front-end

React + Vite, sem bibliotecas de terceiros em execução.

## Rodar

Precisa do [nvm](https://github.com/nvm-sh/nvm) e do back-end em `http://localhost:8080`.

```bash
cd frontend
nvm install        # usa a versão do .nvmrc
npm install
npm run dev        # http://localhost:5173
```

As chamadas para `/api` são repassadas ao back-end pelo proxy do `vite.config.js`.
Para mudar o endereço base da API, copie `.env.example` para `.env`.

## Comandos

| Comando         | Faz                                   |
| --------------- | ------------------------------------- |
| `npm run dev`   | servidor local                        |
| `npm test`      | testes de funções e do cliente da API |
| `npm run lint`  | padrão de estilo                      |
| `npm run build` | build de produção                     |

Rode `npm test`, `npm run lint` e `npm run build` antes de abrir um PR.

## Pastas

```
src/
├── app/          App, roteador e lista de rotas
├── components/   componentes usados por várias features
├── features/     uma pasta por funcionalidade
├── hooks/        hooks compartilhados
├── services/     cliente da API
├── styles/       cores, espaçamentos e estilo global
└── utils/        funções puras
```

## Telas e rotas

| Caminho | Tela                            | Feature  |
| ------- | ------------------------------- | -------- |
| `/`     | teste de conexão com o back-end | `health` |

## Criando uma tela

Siga o padrão de `features/health/`:

| Arquivo        | Responsabilidade       |
| -------------- | ---------------------- |
| `XPage.jsx`    | tela ligada à rota     |
| `XForm.jsx`    | formulário             |
| `useX.js`      | estado e ações da tela |
| `xService.js`  | chamadas à API         |
| `X.module.css` | estilos                |

Crie só os arquivos que a tela precisar. Depois, registre a rota em `app/routes.js`:

```js
'/metas': { label: 'Metas', Page: GoalsPage },
```

## Regras

**Organização**

- Uma feature não importa arquivos internos de outra.
- Só mova algo para `components/`, `hooks/` ou `utils/` quando duas features usarem.
- Componentes em `PascalCase`, demais arquivos em `camelCase`.
- Não adicione dependências sem combinar com o time.

**Dados e estado**

- Telas não chamam `fetch`: use um service, que usa `services/api.js`.
- Para carregar dados, use `hooks/useRequest.js`.
- Trate sempre carregando, erro e lista vazia.
- Estado fica na tela. Use `Context` só para o usuário logado.
- Dinheiro é exibido com `formatMoney` e datas com `formatDate`.
- Cálculos de saldo vêm do back-end.

**Interface**

- Cores e espaçamentos vêm de `styles/tokens.css`.
- Estilo de componente em arquivo `.module.css`.
- Escreva o CSS pensando primeiro no celular.
- Todo campo tem `label`; `button` é para ações e link é para navegar.

**Segurança**

- Não use `dangerouslySetInnerHTML`.
- Não coloque senhas ou tokens no código nem em variáveis `VITE_`.
- Bloquear tela no front é só usabilidade: quem protege os dados é o back-end.

`type` é `INCOME` ou `EXPENSE`. Erros devem vir como `{ "message": "..." }`.

## Pendências
