import { api } from '../../services/api.js'

// Ajuste o caminho para o endpoint Hello World do back-end (FT-006)
export const getHello = (options) => api.get('/hello', options)
