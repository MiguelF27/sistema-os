<template>
  <q-page class="q-pa-md">
    <div class="row items-center q-mb-md">
      <div class="text-h5 text-primary">Gerenciar Usuários</div>
      <q-space />
      <q-btn color="primary" icon="person_add" label="Novo Usuário" @click="abrirDialogNovo" />
    </div>

    <q-table
      title="Usuários do Sistema"
      :rows="usuarios"
      :columns="colunas"
      row-key="id"
      :loading="carregando"
      no-data-label="Nenhum usuário encontrado."
    >
      <template v-slot:body-cell-papel="props">
        <q-td :props="props">
          <q-badge
            :color="props.row.papel === 'ADMINISTRADOR' ? 'purple' : (props.row.papel === 'TECNICO' ? 'blue' : 'teal')"
          >
            {{ props.row.papel }}
          </q-badge>
        </q-td>
      </template>
    </q-table>

    <q-dialog v-model="mostrarDialog" persistent>
      <q-card style="min-width: 350px">
        <q-card-section>
          <div class="text-h6">Cadastrar Funcionário</div>
        </q-card-section>

        <q-card-section class="q-pt-none">
          <q-input
            v-model="novoUsuario.nome"
            label="Nome Completo"
            outlined dense autofocus class="q-mb-sm"
          />
          <q-select
            v-model="novoUsuario.papel"
            :options="opcoesPapel"
            label="Cargo / Papel"
            outlined dense
          />
        </q-card-section>

        <q-card-actions align="right" class="text-primary">
          <q-btn flat label="Cancelar" v-close-popup />
          <q-btn flat label="Salvar" color="primary" @click="salvarUsuario" />
        </q-card-actions>
      </q-card>
    </q-dialog>

  </q-page>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { api } from 'boot/axios'
import { useQuasar } from 'quasar'

const $q = useQuasar()

// Variáveis da Tabela
const usuarios = ref([])
const carregando = ref(true)
const colunas = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', sortable: true },
  { name: 'nome', label: 'Nome', field: 'nome', align: 'left', sortable: true },
  { name: 'papel', label: 'Cargo', field: 'papel', align: 'center', sortable: true }
]

// Variáveis do Modal
const mostrarDialog = ref(false)
const opcoesPapel = ['ADMINISTRADOR', 'ATENDENTE', 'TECNICO']
const novoUsuario = ref({ nome: '', papel: '' })

const carregarUsuarios = async () => {
  carregando.value = true
  try {
    const response = await api.get('/api/usuarios')
    usuarios.value = response.data
  } catch (error) {
    // Como a regra de negócio diz que só o ADMIN pode listar, se um Atendente entrar aqui, o Java bloqueia!
    $q.notify({ type: 'negative', message: error.response?.data?.message || 'Erro ao carregar usuários.' })
  } finally {
    carregando.value = false
  }
}

const abrirDialogNovo = () => {
  novoUsuario.value = { nome: '', papel: '' }
  mostrarDialog.value = true
}

const salvarUsuario = async () => {
  if (!novoUsuario.value.nome || !novoUsuario.value.papel) {
    return $q.notify({ type: 'warning', message: 'Preencha todos os campos!' })
  }

  try {
    await api.post('/api/usuarios', novoUsuario.value)
    $q.notify({ type: 'positive', message: 'Usuário cadastrado com sucesso!' })
    mostrarDialog.value = false
    carregarUsuarios()
  } catch (error) {
    $q.notify({ type: 'negative', message: error.response?.data?.message || 'Erro ao cadastrar.' })
  }
}

onMounted(() => carregarUsuarios())
</script>
