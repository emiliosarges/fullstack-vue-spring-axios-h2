// Ponto de entrada do frontend.
// Responsabilidade: montar a aplicação Vue, registrar Router e Pinia.
// Comunicação: O Router direciona para as views; a Store (Pinia) conversa com a API via Axios (services).

import { createApp } from 'vue'
import { createPinia } from 'pinia'
import router from './router'
import App from './App.vue'

const app = createApp(App)
app.use(createPinia())
app.use(router)
app.mount('#app')
