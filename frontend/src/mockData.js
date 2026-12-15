// mockData.js
// Dados fictícios baseados no DB_MF.sql (nomes de campos em snake_case, igual ao banco).
// Quando o backend ficar pronto, basta trocar o corpo das funções de `api` por fetch().

// ---------- USERS ----------
// Adultos têm parent_id = null (não têm responsável);
// crianças usam o user_id do adulto responsável em parent_id.
export const users = [
  { user_id: 1, name: "Carlos Silva", email: "carlos@email.com", password_hash: "$2b$10$mockhashcarlos", role: "ADULT", parent_id: null },
  { user_id: 2, name: "Ana Silva", email: "ana@email.com", password_hash: "$2b$10$mockhashana", role: "ADULT", parent_id: null },
  { user_id: 3, name: "Pedro Silva", email: "pedro@email.com", password_hash: "$2b$10$mockhashpedro", role: "CHILD", parent_id: 1 },
  { user_id: 4, name: "Lia Silva", email: "lia@email.com", password_hash: "$2b$10$mockhashlia", role: "CHILD", parent_id: 1 },
];

// ---------- CATEGORIES ----------
export const categories = [
  { category_id: 1, name: "Salário", type: "INCOME", user_id: 1, parent_id: null },
  { category_id: 2, name: "Freelance", type: "INCOME", user_id: 1, parent_id: null },
  { category_id: 3, name: "Moradia", type: "EXPENSE", user_id: 1, parent_id: null },
  { category_id: 4, name: "Alimentação", type: "EXPENSE", user_id: 1, parent_id: null },
  { category_id: 5, name: "Transporte", type: "EXPENSE", user_id: 1, parent_id: null },
  { category_id: 6, name: "Lazer", type: "EXPENSE", user_id: 1, parent_id: null },
  { category_id: 7, name: "Saúde", type: "EXPENSE", user_id: 1, parent_id: null },
  { category_id: 8, name: "Educação", type: "EXPENSE", user_id: 1, parent_id: null },
  { category_id: 9, name: "Mesada", type: "EXPENSE", user_id: 1, parent_id: null },
  { category_id: 10, name: "Doces e lanches", type: "EXPENSE", user_id: 3, parent_id: 1 },
];

// ---------- ACCOUNTS ----------
export const accounts = [
  { account_id: 1, name: "Conta Corrente Nubank", type: "CHECKING", initial_balance: 2500.0, user_id: 1, parent_id: null },
  { account_id: 2, name: "Poupança Caixa", type: "SAVINGS", initial_balance: 8000.0, user_id: 1, parent_id: null },
  { account_id: 3, name: "Carteira", type: "CASH", initial_balance: 150.0, user_id: 1, parent_id: null },
  { account_id: 4, name: "Cofrinho do Pedro", type: "CASH", initial_balance: 40.0, user_id: 3, parent_id: 1 },
];

// ---------- TRANSACTIONS ----------
// type: "INCOME" | "EXPENSE"
const t = (transaction_id, type, amount, transaction_date, description, account_id, category_id, user_id = 1, parent_id = null) => ({
  transaction_id, type, amount, transaction_date, description, account_id, category_id, user_id, parent_id,
});

export const transactions = [
  t(1, "INCOME", 6500.0, "2026-12-05T09:00:00-03:00", "Salário dezembro", 1, 1),
  t(2, "INCOME", 900.0, "2026-12-10T14:30:00-03:00", "Projeto site cliente", 1, 2),
  t(3, "EXPENSE", 1800.0, "2026-12-06T08:00:00-03:00", "Aluguel", 1, 3),
  t(4, "EXPENSE", 215.9, "2026-12-07T19:20:00-03:00", "Supermercado", 1, 4),
  t(5, "EXPENSE", 89.5, "2026-12-08T12:45:00-03:00", "Almoço no restaurante", 3, 4),
  t(6, "EXPENSE", 150.0, "2026-12-08T18:00:00-03:00", "Gasolina", 1, 5),
  t(7, "EXPENSE", 55.9, "2026-12-09T21:00:00-03:00", "Cinema", 1, 6),
  t(8, "EXPENSE", 120.0, "2026-12-09T10:15:00-03:00", "Consulta dentista", 1, 7),
  t(9, "EXPENSE", 450.0, "2026-12-10T09:00:00-03:00", "Mensalidade inglês", 1, 8),
  t(10, "EXPENSE", 50.0, "2026-12-11T08:00:00-03:00", "Mesada Pedro", 1, 9),
  t(11, "EXPENSE", 12.5, "2026-12-11T15:30:00-03:00", "Sorvete", 4, 10, 3, 1),
  t(12, "EXPENSE", 189.9, "2026-12-12T20:00:00-03:00", "Internet + celular", 1, 3),
  t(13, "EXPENSE", 98.0, "2026-12-13T11:00:00-03:00", "Feira da semana", 3, 4),
  t(14, "EXPENSE", 180.0, "2026-12-14T16:00:00-03:00", "Conta de energia", 1, 3),
  t(15, "EXPENSE", 74.3, "2026-12-14T19:10:00-03:00", "Aplicativo de transporte", 1, 5),
  t(16, "INCOME", 100.0, "2026-12-01T10:00:00-03:00", "Presente da vovó", 2, 2),
  t(17, "EXPENSE", 230.0, "2026-11-28T17:00:00-03:00", "Supermercado", 1, 4),
  t(18, "INCOME", 6500.0, "2026-11-05T09:00:00-03:00", "Salário novembro", 1, 1),
];

// ---------- BUDGETS ----------
export const budgets = [
  { budget_id: 1, limit_amount: 1000.0, reference_month: "2026-12-01T00:00:00-03:00", category_id: 4, user_id: 1, parent_id: null },
  { budget_id: 2, limit_amount: 400.0, reference_month: "2026-12-01T00:00:00-03:00", category_id: 5, user_id: 1, parent_id: null },
  { budget_id: 3, limit_amount: 300.0, reference_month: "2026-12-01T00:00:00-03:00", category_id: 6, user_id: 1, parent_id: null },
  { budget_id: 4, limit_amount: 500.0, reference_month: "2026-12-01T00:00:00-03:00", category_id: 7, user_id: 1, parent_id: null },
];

// ---------- GOALS ----------
export const goals = [
  { goal_id: 1, name: "Viagem de férias", target_amount: 5000.0, saved_amount: 1800.0, deadline: "2027-07-01T00:00:00-03:00", user_id: 1, parent_id: null },
  { goal_id: 2, name: "Reserva de emergência", target_amount: 20000.0, saved_amount: 8000.0, deadline: "2027-12-31T00:00:00-03:00", user_id: 1, parent_id: null },
  { goal_id: 3, name: "Bicicleta nova", target_amount: 600.0, saved_amount: 40.0, deadline: "2027-03-15T00:00:00-03:00", user_id: 3, parent_id: 1 },
];

// ---------- RECURRENCES ----------
// ATENÇÃO: no SQL a PK desta tabela se chama "goal_id" (provável erro de nome, deveria ser recurrence_id).
// Mantive igual ao schema. frequency = intervalo em dias.
export const recurrences = [
  { goal_id: 1, amount: 1800.0, saved_amount: 0, start_date: "2026-01-06T00:00:00-03:00", type: "EXPENSE", description: "Aluguel mensal", frequency: 30, end_date: "2027-01-06T00:00:00-03:00", next_date: "2027-01-06T00:00:00-03:00", active: true, account_id: 1, category_id: 3, user_id: 1, parent_id: null },
  { goal_id: 2, amount: 6500.0, saved_amount: 0, start_date: "2026-01-05T00:00:00-03:00", type: "INCOME", description: "Salário mensal", frequency: 30, end_date: "2027-12-05T00:00:00-03:00", next_date: "2027-01-05T00:00:00-03:00", active: true, account_id: 1, category_id: 1, user_id: 1, parent_id: null },
  { goal_id: 3, amount: 39.9, saved_amount: 0, start_date: "2026-03-10T00:00:00-03:00", type: "EXPENSE", description: "Streaming", frequency: 30, end_date: "2027-03-10T00:00:00-03:00", next_date: "2026-12-10T00:00:00-03:00", active: false, account_id: 1, category_id: 6, user_id: 1, parent_id: null },
];

// ---------- BILLS ----------
// transaction_id é UNIQUE e aponta para uma transação existente.
// paid = valor pago; paid_on = flag boolean conforme o schema.
export const bills = [
  { bill_id: 1, amount: 1800.0, deadline: "2026-12-10T00:00:00-03:00", description: "Aluguel", due_date: "2026-12-06T00:00:00-03:00", paid: 1800.0, paid_on: true, user_id: 1, parent_id: null, category_id: 3, transaction_id: 3 },
  { bill_id: 2, amount: 189.9, deadline: "2026-12-15T00:00:00-03:00", description: "Internet + celular", due_date: "2026-12-12T00:00:00-03:00", paid: 189.9, paid_on: true, user_id: 1, parent_id: null, category_id: 3, transaction_id: 12 },
  { bill_id: 3, amount: 180.0, deadline: "2026-12-20T00:00:00-03:00", description: "Conta de energia", due_date: "2026-12-14T00:00:00-03:00", paid: 180.0, paid_on: true, user_id: 1, parent_id: null, category_id: 3, transaction_id: 14 },
  { bill_id: 4, amount: 450.0, deadline: "2026-12-10T00:00:00-03:00", description: "Mensalidade inglês", due_date: "2026-12-10T00:00:00-03:00", paid: 450.0, paid_on: true, user_id: 1, parent_id: null, category_id: 8, transaction_id: 9 },
];

// ---------- ALLOWANCES (mesadas) ----------
export const allowances = [
  { allowance_id: 1, amount: 50.0, next_payment_date: "2026-12-18T00:00:00-03:00", active: true, frequency: 7, user_id: 3, parent_id: 1 },
  { allowance_id: 2, amount: 30.0, next_payment_date: "2026-12-18T00:00:00-03:00", active: true, frequency: 7, user_id: 4, parent_id: 1 },
];

// ---------- FINANCIAL TASKS ----------
export const financial_tasks = [
  { financial_task_id: 1, due_date: "2026-12-20T00:00:00-03:00", done: false, frequency: 30, title: "Revisar orçamento do mês", notes: "Comparar gastos com os limites definidos", user_id: 1, parent_id: null },
  { financial_task_id: 2, due_date: "2026-12-18T00:00:00-03:00", done: false, frequency: 7, title: "Pagar mesada das crianças", notes: "Pedro e Lia", user_id: 1, parent_id: null },
  { financial_task_id: 3, due_date: "2026-12-05T00:00:00-03:00", done: true, frequency: null, title: "Declarar IPTU", notes: "Já enviado", user_id: 1, parent_id: null },
];

// ---------- ALERTS ----------
// read_at é NOT NULL no schema; para "não lida" uso null aqui (ajustar quando o backend definir).
export const alerts = [
  { alert_id: 1, read_at: null, type: "BUDGET_WARNING", message: "Você já usou 80% do orçamento de Alimentação.", user_id: 1, budget_id: 1 },
  { alert_id: 2, read_at: "2026-12-10T09:00:00-03:00", type: "BUDGET_EXCEEDED", message: "O orçamento de Lazer foi ultrapassado.", user_id: 1, budget_id: 3 },
  { alert_id: 3, read_at: null, type: "BUDGET_WARNING", message: "Transporte atingiu 56% do limite.", user_id: 1, budget_id: 2 },
];

// ---------- API FALSA ----------
// Mesma assinatura que você usaria com fetch(). Depois é só trocar por chamadas reais.
const delay = (data, ms = 300) => new Promise((resolve) => setTimeout(() => resolve(structuredClone(data)), ms));
let nextId = { transaction: 100 };

// ---------- AUTH / TOKEN ----------
// Senha de todos os usuários mock: "123456"
const MOCK_PASSWORD = "123456";
const TOKEN_KEY = "fintrack_token";
const USER_KEY = "fintrack_user";
const TOKEN_TTL_MS = 60 * 60 * 1000; // 1h

// Gera um JWT falso (header.payload.assinatura) só para o front ter algo realista para decodificar.
const b64 = (obj) => btoa(JSON.stringify(obj)).replace(/=+$/, "");
const makeMockToken = (user) => {
  const now = Math.floor(Date.now() / 1000);
  const payload = { sub: user.user_id, parent_id: user.parent_id, role: user.role, iat: now, exp: now + TOKEN_TTL_MS / 1000 };
  return `${b64({ alg: "HS256", typ: "JWT" })}.${b64(payload)}.mock-signature`;
};

// Helpers de armazenamento (localStorage). Com o backend real, continuam iguais.
export const auth = {
  saveSession: ({ token, user }) => {
    localStorage.setItem(TOKEN_KEY, token);
    localStorage.setItem(USER_KEY, JSON.stringify(user));
  },
  getToken: () => localStorage.getItem(TOKEN_KEY),
  getUser: () => {
    const raw = localStorage.getItem(USER_KEY);
    return raw ? JSON.parse(raw) : null;
  },
  isTokenValid: () => {
    const token = localStorage.getItem(TOKEN_KEY);
    if (!token) return false;
    try {
      const payload = JSON.parse(atob(token.split(".")[1]));
      return payload.exp * 1000 > Date.now();
    } catch {
      return false;
    }
  },
  clear: () => {
    localStorage.removeItem(TOKEN_KEY);
    localStorage.removeItem(USER_KEY);
  },
};

export const api = {
  // Retorna { token, user }. Use: const session = await api.login(email, senha); auth.saveSession(session);
  login: async (email, password) => {
    const user = users.find((u) => u.email === email);
    if (!user || password !== MOCK_PASSWORD) throw new Error("E-mail ou senha inválidos");
    const { password_hash, ...safe } = user;
    return delay({ token: makeMockToken(user), user: safe });
  },
  logout: async () => {
    auth.clear();
    return delay({ ok: true }, 100);
  },
  // Devolve o usuário do token salvo (útil ao recarregar a página).
  me: async () => {
    if (!auth.isTokenValid()) throw new Error("Sessão expirada");
    return delay(auth.getUser(), 150);
  },
  getUsers: () => delay(users.map(({ password_hash, ...u }) => u)),
  getCategories: () => delay(categories),
  getAccounts: () => delay(accounts),
  getTransactions: () => delay(transactions),
  addTransaction: async (data) => {
    const novo = { transaction_id: nextId.transaction++, ...data };
    transactions.push(novo);
    return delay(novo);
  },
  getBudgets: () => delay(budgets),
  getGoals: () => delay(goals),
  getRecurrences: () => delay(recurrences),
  getBills: () => delay(bills),
  getAllowances: () => delay(allowances),
  getFinancialTasks: () => delay(financial_tasks),
  getAlerts: () => delay(alerts),
};
