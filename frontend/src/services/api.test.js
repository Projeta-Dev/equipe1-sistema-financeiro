import { test } from 'node:test'
import assert from 'node:assert/strict'
import { api } from './api.js'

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
