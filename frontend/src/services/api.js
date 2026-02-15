// Camada de serviço HTTP (Axios).
// Responsabilidade: centralizar configuração de baseURL e interceptors.
// Comunicação: É usada pela Store (Pinia) para chamar os endpoints da API Spring Boot.

import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api' // back-end Spring
})

// Exemplo de interceptor (opcional): log de requisições/respostas para estudo didático.
api.interceptors.request.use((config) => {
  console.log('[Axios][Request]', config.method?.toUpperCase(), config.url, config.data ?? '')
  return config
})

api.interceptors.response.use(
  (response) => {
    console.log('[Axios][Response]', response.status, response.config.url, response.data ?? '')
    return response
  },
  (error) => {
    console.error('[Axios][Error]', error.response?.status, error.response?.data)
    return Promise.reject(error)
  }
)

export default api
