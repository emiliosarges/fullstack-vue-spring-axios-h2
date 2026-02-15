# Frontend (Vue 3 + Vite + Pinia + Axios + Router)

## Scripts
- `npm install`
- `npm run dev` (http://localhost:5173)

## Sobre o fluxo
- **Componentes/Views** chamam **actions** da **Store (Pinia)**.
- A **Store** usa **Axios** (arquivo `src/services/api.js`) para chamar a API: `http://localhost:8080/api`.
- A API no Spring responde JSON; a Store atualiza o **estado global** (lista, atual, loading, erro).
- Os componentes **reagem** às mudanças no estado e atualizam a UI.

## Estrutura
```
src/
  main.js           // cria App, registra Pinia e Router
  App.vue           // layout raiz com <router-view>
  router/
    index.js        // rotas: lista, novo, editar/:id
  stores/
    funcionarios.js // estado e actions (GET/POST/PUT/DELETE)
  services/
    api.js          // instância Axios com baseURL e interceptors
  views/
    Lista.vue       // tabela com funcionários
    Formulario.vue  // criar/editar.
```
