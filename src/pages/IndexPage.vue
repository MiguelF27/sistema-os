<template>
  <q-page class="flex flex-center bg-grey-2">
    <q-card style="width: 400px; max-width: 90vw;" class="q-pa-md shadow-2">
      <q-card-section class="text-center">
        <div class="text-h5 text-weight-bold text-primary">Sistema de O.S.</div>
        <div class="text-subtitle2 text-grey">Faça login para continuar</div>
      </q-card-section>

      <q-card-section>
        <q-input
          v-model.number="idUsuario"
          type="number"
          label="ID do Usuário (Ex: 1, 2 ou 3)"
          outlined
          dense
          @keyup.enter="fazerLogin"
        >
          <template v-slot:prepend>
            <q-icon name="person" />
          </template>
        </q-input>
      </q-card-section>

      <q-card-actions align="center">
        <q-btn
          color="primary"
          label="Entrar no Sistema"
          class="full-width"
          @click="fazerLogin"
        />
      </q-card-actions>
    </q-card>
  </q-page>
</template>

<script setup>
import { ref } from 'vue'
import { api } from 'boot/axios'
import { useQuasar } from 'quasar'
import { useRouter } from 'vue-router'

const $q = useQuasar()
const router = useRouter()

// Variável reativa que guarda o que o usuário digita no campo
const idUsuario = ref(null)

const fazerLogin = async () => {
  if (!idUsuario.value) {
    $q.notify({ type: 'warning', message: 'Por favor, digite o ID do usuário.' })
    return
  }

  try {
    // Dispara um POST para o nosso back-end Java!
    const response = await api.post('/api/auth/login', {
      idUsuario: idUsuario.value
    })

    const usuario = response.data

    // Salva o usuário no armazenamento do navegador (SessionStorage)
    sessionStorage.setItem('usuarioLogado', JSON.stringify(usuario))

    // Notificação verde de sucesso usando os dados que vieram do Java
    $q.notify({
      type: 'positive',
      message: `Bem-vindo(a), ${usuario.nome}! Papel: ${usuario.papel}`
    })

    // Futuramente, redirecionaremos para o painel aqui
    router.push('/painel')

  } catch (error) {
    // Se o Java lançar a "EntidadeNaoEncontradaException", o erro cai aqui
    const mensagemErro = error.response?.data?.message || 'Erro ao conectar com o servidor.'

    $q.notify({
      type: 'negative',
      message: mensagemErro
    })
  }
}
</script>
