<template>
  <q-page class="q-pa-md">
    <div class="row items-center q-mb-md">
      <div class="text-h5 text-primary">Gerenciar Equipamentos</div>
      <q-space />
      <q-btn color="primary" icon="add" label="Novo Equipamento" @click="abrirDialogNovo" />
    </div>

    <q-table
      title="Equipamentos Cadastrados"
      :rows="equipamentos"
      :columns="colunas"
      row-key="id"
      :loading="carregando"
      no-data-label="Nenhum equipamento encontrado."
    />

    <q-dialog v-model="mostrarDialog" persistent>
      <q-card style="min-width: 350px">
        <q-card-section>
          <div class="text-h6">Cadastrar Equipamento</div>
        </q-card-section>

        <q-card-section class="q-pt-none">
          <q-input v-model="novoEquipamento.nome" label="Nome do Equipamento" outlined dense autofocus class="q-mb-sm" />
          <q-input v-model="novoEquipamento.descricao" type="textarea" label="Descrição" outlined dense />
        </q-card-section>

        <q-card-actions align="right" class="text-primary">
          <q-btn flat label="Cancelar" v-close-popup />
          <q-btn flat label="Salvar" color="primary" @click="salvarEquipamento" />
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
const equipamentos = ref([])
const carregando = ref(true)
const colunas = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', sortable: true },
  { name: 'nome', label: 'Nome', field: 'nome', align: 'left', sortable: true },
  { name: 'descricao', label: 'Descrição', field: 'descricao', align: 'left' }
]

// Variáveis do Modal
const mostrarDialog = ref(false)
const novoEquipamento = ref({ nome: '', descricao: '' })

const carregarEquipamentos = async () => {
  carregando.value = true
  try {
    const response = await api.get('/api/equipamentos')
    equipamentos.value = response.data
  } catch (error) {
    $q.notify({ type: 'negative', message: 'Erro ao carregar equipamentos.',error })
  } finally {
    carregando.value = false
  }
}

const abrirDialogNovo = () => {
  novoEquipamento.value = { nome: '', descricao: '' }
  mostrarDialog.value = true
}

const salvarEquipamento = async () => {
  if (!novoEquipamento.value.nome) return $q.notify({ type: 'warning', message: 'O nome é obrigatório!' })

  try {
    await api.post('/api/equipamentos', novoEquipamento.value)
    $q.notify({ type: 'positive', message: 'Equipamento cadastrado com sucesso!' })
    mostrarDialog.value = false
    carregarEquipamentos()
  } catch (error) {
    // Se o usuário logado for Técnico, vai cair aqui (Acesso Negado)
    $q.notify({ type: 'negative', message: error.response?.data?.message || 'Erro ao cadastrar.' })
  }
}

onMounted(() => carregarEquipamentos())
</script>
