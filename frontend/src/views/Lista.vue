<template>
  <!-- Lista de funcionários. -->
  <!-- Comunicação: Usa a Store (Pinia) para buscar dados (que por sua vez usa Axios). -->
  <section>
    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:12px;">
      <h2>Funcionários</h2>
      <router-link to="/novo">Novo Funcionário</router-link>
    </div>

    <div v-if="store.loading">Carregando...</div>
    <div v-else>
      <table border="1" cellpadding="6" cellspacing="0" style="width:100%; border-collapse:collapse;">
        <thead>
          <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Email</th>
            <th>Cargo</th>
            <th>Salário</th>
            <th>Ações</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="f in store.lista" :key="f.id">
            <td>{{ f.id }}</td>
            <td>{{ f.nome }}</td>
            <td>{{ f.email }}</td>
            <td>{{ f.cargo }}</td>
            <td>R$ {{ Number(f.salario).toFixed(2) }}</td>
            <td>
              <router-link :to="{ name: 'editar', params: { id: f.id } }">Editar</router-link>
              <button style="margin-left:8px" @click="remover(f.id)">Excluir</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <p v-if="store.erro" style="color:crimson; margin-top:8px;">{{ store.erro }}</p>
  </section>
</template>

<script setup>
import { onMounted } from 'vue'
import { useFuncionariosStore } from '../stores/funcionarios'

const store = useFuncionariosStore()

onMounted(() => {
  // Ao montar, busca a lista na API (GET /api/funcionarios)
  store.carregarTodos()
})

function remover(id) {
  if (confirm('Remover funcionário?')) {
    store.deletar(id)
  }
}
</script>
