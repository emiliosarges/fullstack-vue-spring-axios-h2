// Store Pinia para Funcionários.
// Responsabilidade: manter estado global (lista, item atual, loading, erros) e
// expor actions que fazem chamadas HTTP via Axios (services/api.js).
// Comunicação: As Views chamam actions da Store; a Store chama a API (Controller) -> Service -> DAO -> Repository -> H2.

import { defineStore } from 'pinia'
import api from '../services/api'

export const useFuncionariosStore = defineStore('funcionarios', {
  state: () => ({
    lista: [],
    atual: { id: null, nome: '', email: '', cargo: '', salario: null },
    loading: false,
    erro: null
  }),

  actions: {
    async carregarTodos() {
      this.loading = true
      this.erro = null
      try {
        const { data } = await api.get('/funcionarios')
        this.lista = data
      } catch (e) {
        this.erro = e?.response?.data?.message || 'Erro ao carregar funcionários.'
      } finally {
        this.loading = false
      }
    },

    async carregarPorId(id) {
      this.loading = true
      this.erro = null
      try {
        const { data } = await api.get(`/funcionarios/${id}`)
        this.atual = data
      } catch (e) {
        this.erro = e?.response?.data?.message || 'Erro ao carregar funcionário.'
      } finally {
        this.loading = false
      }
    },

    async criar(payload) {
      this.loading = true
      this.erro = null
      try {
        const { data } = await api.post('/funcionarios', payload)
        this.lista.push(data)
        return data
      } catch (e) {
        this.erro = e?.response?.data?.message || 'Erro ao criar funcionário.'
        throw e
      } finally {
        this.loading = false
      }
    },

    async atualizar(id, payload) {
      this.loading = true
      this.erro = null
      try {
        const { data } = await api.put(`/funcionarios/${id}`, payload)
        const idx = this.lista.findIndex(x => x.id === id)
        if (idx >= 0) this.lista[idx] = data
        return data
      } catch (e) {
        this.erro = e?.response?.data?.message || 'Erro ao atualizar funcionário.'
        throw e
      } finally {
        this.loading = false
      }
    },

    async deletar(id) {
      this.loading = true
      this.erro = null
      try {
        await api.delete(`/funcionarios/${id}`)
        this.lista = this.lista.filter(x => x.id !== id)
      } catch (e) {
        this.erro = e?.response?.data?.message || 'Erro ao deletar funcionário.'
      } finally {
        this.loading = false
      }
    },

    limparAtual() {
      this.atual = { id: null, nome: '', email: '', cargo: '', salario: null }
    }
  }
})
