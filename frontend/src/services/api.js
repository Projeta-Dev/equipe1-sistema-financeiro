// Único lugar do projeto que chama fetch.
const env = import.meta.env ?? {}
const BASE_URL = env.VITE_API_URL ?? '/api'

// sessionStorage: o login sobrevive ao recarregar a página e some ao fechar a aba
const TOKEN_KEY = 'fintrack.token'
export const getAuthToken = () => globalThis.sessionStorage?.getItem(TOKEN_KEY) ?? null

// Chame com o token depois do login e com null no logout
export function setAuthToken(token) {
  if (token) globalThis.sessionStorage?.setItem(TOKEN_KEY, token)
  else globalThis.sessionStorage?.removeItem(TOKEN_KEY)
}

export class ApiError extends Error {
  constructor(message, status) {
    super(message)
    this.name = 'ApiError'
    this.status = status
  }
}

const DEFAULT_MESSAGES = {
  400: 'Dados inválidos.',
  401: 'Faça login para continuar.',
  404: 'Não encontrado.',
}

async function request(path, { method = 'GET', body, signal } = {}) {
  const headers = {}
  if (body !== undefined) headers['Content-Type'] = 'application/json'
  const token = getAuthToken()
  if (token) headers.Authorization = `Bearer ${token}`

  let response
  try {
    response = await fetch(`${BASE_URL}${path}`, {
      method,
      headers,
      body: body === undefined ? undefined : JSON.stringify(body),
      signal,
    })
  } catch (error) {
    if (error.name === 'AbortError') throw error
    throw new ApiError('Sem conexão com o servidor.', 0)
  }

  const isJson = response.headers.get('content-type')?.includes('json')
  const text = await response.text()
  const data = isJson && text ? JSON.parse(text) : text

  if (!response.ok) {
    // token vencido ou inválido: descarta
    if (response.status === 401) setAuthToken(null)
    // detail vem do ProblemDetail do Spring Boot; message, de erros personalizados
    const message =
      data?.detail ?? data?.message ?? DEFAULT_MESSAGES[response.status] ?? 'Erro no servidor.'
    throw new ApiError(message, response.status)
  }
  return data
}

export const api = {
  get: (path, options) => request(path, options),
  post: (path, body, options) => request(path, { ...options, method: 'POST', body }),
  put: (path, body, options) => request(path, { ...options, method: 'PUT', body }),
  delete: (path, options) => request(path, { ...options, method: 'DELETE' }),
}
