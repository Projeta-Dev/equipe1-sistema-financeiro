import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
  server: {
    // Tudo que começa com /api vai para o Spring Boot (evita CORS no ambiente local)
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
