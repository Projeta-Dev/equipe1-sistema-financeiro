import { test } from 'node:test'
import assert from 'node:assert/strict'
import { formatDate } from './formatDate.js'

test('mantém o dia informado', () => {
  assert.equal(formatDate('2026-12-13'), '13/12/2026')
})
