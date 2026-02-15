import { createRouter, createWebHistory } from 'vue-router'
import Lista from '../views/Lista.vue'
import Formulario from '../views/Formulario.vue'

// Router define as páginas do app.
// Comunicação: Os componentes nas rotas usam a Store (Pinia) para obter/alterar dados.
// A Store conversa com a API usando Axios (em services/api.js).

const routes = [
  { path: '/', name: 'lista', component: Lista },
  { path: '/novo', name: 'novo', component: Formulario },
  { path: '/editar/:id', name: 'editar', component: Formulario, props: true }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
