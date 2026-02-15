<template>
  <!-- Formulário de criação/edição. -->
  <!-- Comunicação: Lê/escreve dados na Store; a Store usa Axios para falar com a API. -->
  <section style="max-width:600px;">
    <h2>{{ isEdicao ? 'Editar' : 'Novo' }} Funcionário</h2>

    <form @submit.prevent="salvar">
      <label>Nome<br />
        <input v-model="form.nome" required />
      </label>
      <br /><br />
      <label>Email<br />
        <input v-model="form.email" type="email" required />
      </label>
      <br /><br />
      <label>Cargo<br />
        <input v-model="form.cargo" required />
      </label>
      <br /><br />
      <label>Salário<br />
        <input v-model.number="form.salario" type="number" min="0" step="0.01" required />
      </label>
      <br /><br />

      <button type="submit">{{ isEdicao ? 'Atualizar' : 'Criar' }}</button>
      <router-link to="/" style="margin-left: 8px;">Voltar</router-link>
    </form>

    <p v-if="store.erro" style="color:crimson; margin-top:8px;">{{ store.erro }}</p>
  </section>
</template>

<script setup>
import { reactive, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useFuncionariosStore } from '../stores/funcionarios'

const route = useRoute()
const router = useRouter()
const store = useFuncionariosStore()

const isEdicao = computed(() => !!route.params.id)

const form = reactive({
  id: null,
  nome: '',
  email: '',
  cargo: '',
  salario: null
})

onMounted(async () => {
  if (isEdicao.value) {
    await store.carregarPorId(Number(route.params.id))
    Object.assign(form, store.atual)
  } else {
    store.limparAtual()
  }
})

async function salvar() {
  try {
    if (isEdicao.value) {
      await store.atualizar(form.id, form)
    } else {
      const criado = await store.criar(form)
      Object.assign(form, criado)
    }
    router.push('/')
  } catch (e) {
    // erro já tratado na store, apenas impede navegação
  }
}
</script>
