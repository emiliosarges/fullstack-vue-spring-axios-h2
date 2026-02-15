import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// Configuração Vite para rodar o app em http://localhost:5173
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173
  }
})
