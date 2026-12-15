import { test } from 'node:test'
import assert from 'node:assert/strict'
import { formatMoney } from './formatMoney.js'

test('formata em reais', () => {
  // o Intl usa espaço não separável depois de R$
  assert.equal(formatMoney(1234.5).replace(/\s/g, ' '), 'R$ 1.234,50')
})
