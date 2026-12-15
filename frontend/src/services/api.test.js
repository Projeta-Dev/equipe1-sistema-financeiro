import { test } from 'node:test'
import assert from 'node:assert/strict'
import { api, getAuthToken, setAuthToken } from './api.js'

test('devolve o JSON quando a resposta é ok', async (t) => {
  t.mock.method(globalThis, 'fetch', async () => Response.json({ ok: true }))
  assert.deepEqual(await api.get('/x'), { ok: true })
})

test('lança erro com status e mensagem da API', async (t) => {
  t.mock.method(globalThis, 'fetch', async () =>
    Response.json({ message: 'Valor obrigatório' }, { status: 400 }),
  )
  await assert.rejects(api.post('/x', {}), {
    status: 400,
    message: 'Valor obrigatório',
  })
})

test('envia o token e o descarta quando recebe 401', async (t) => {
  const store = new Map()
  globalThis.sessionStorage = {
    getItem: (key) => store.get(key),
    setItem: (key, value) => store.set(key, value),
    removeItem: (key) => store.delete(key),
  }
  t.after(() => delete globalThis.sessionStorage)
  const fetchMock = t.mock.method(globalThis, 'fetch', async () =>
    Response.json({}, { status: 401 }),
  )

  setAuthToken('abc')
  await assert.rejects(api.get('/x'), { status: 401 })

  assert.equal(fetchMock.mock.calls[0].arguments[1].headers.Authorization, 'Bearer abc')
  assert.equal(getAuthToken(), null)
})

test('usa o detail do ProblemDetail do Spring', async (t) => {
  t.mock.method(globalThis, 'fetch', async () =>
    new Response(JSON.stringify({ status: 404, detail: 'Conta não encontrada' }), {
      status: 404,
      headers: { 'Content-Type': 'application/problem+json' },
    }),
  )
  await assert.rejects(api.get('/x'), { message: 'Conta não encontrada' })
})
