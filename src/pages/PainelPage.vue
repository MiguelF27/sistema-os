<template>
  <q-page class="q-pa-md">
    <div class="text-h4 text-primary q-mb-md">Painel de Controle</div>

    <q-card class="q-pa-md shadow-1">
      <div class="text-h6">Bem-vindo(a), {{ usuario?.nome }}!</div>
      <div class="text-subtitle2 text-grey">Seu nível de acesso é: {{ usuario?.papel }}</div>

      <q-separator class="q-my-md" />

      <p>Aqui ficarão as listas de Ordens de Serviço e Equipamentos em breve.</p>

      <q-btn color="negative" label="Sair (Logout)" @click="fazerLogout" class="q-mt-md" />
    </q-card>
  </q-page>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const usuario = ref(null)

// Quando a tela carregar, vamos buscar quem é o usuário salvo na sessão
onMounted(() => {
  const userString = sessionStorage.getItem('usuarioLogado')
  if (userString) {
    usuario.value = JSON.parse(userString)
  } else {
    // Se tentar acessar o painel sem logar, é expulso de volta pro login
    router.push('/')
  }
})

const fazerLogout = () => {
  sessionStorage.removeItem('usuarioLogado')
  router.push('/')
}
</script>
