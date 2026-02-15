<template>
  <!-- Layout básico com um header e o router-view exibindo as páginas -->
  <header style="padding: 12px; background: #0f172a; color: white;">
    <h1>Cadastro de Funcionários</h1>
    <p style="opacity:.7">Vue 3 (Composition API) + Pinia + Axios + Spring Boot (H2)</p>
  </header>
  <main style="padding:16px;">
    <router-view />
  </main>
</template>

<script setup>
// Componente raiz. Responsabilidade: conter o layout e a saída das rotas.
// Comunicação: Usa <router-view> que carrega as Views; as Views usam a Store (Pinia) e Services (Axios).
</script>

<style>
body { margin: 0; font-family: system-ui, -apple-system, Segoe UI, Roboto, Ubuntu, Cantarell, 'Helvetica Neue', Arial, 'Noto Sans', 'Apple Color Emoji', 'Segoe UI Emoji', 'Segoe UI Symbol'; }
</style>
