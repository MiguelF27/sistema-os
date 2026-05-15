<template>
  <q-page class="q-pa-md">
    <div class="row items-center q-mb-md">
      <div class="text-h5 text-primary">Gerenciar Ordens de Serviço</div>
      <q-space />
      <q-btn color="primary" icon="add" label="Nova O.S." @click="abrirDialogNovaOs" />
    </div>

    <q-table
      title="Lista de O.S."
      :rows="ordens"
      :columns="colunas"
      row-key="id"
      :loading="carregando"
      no-data-label="Nenhuma Ordem de Serviço encontrada."
    >
      <template v-slot:body-cell-status="props">
        <q-td :props="props">
          <q-badge
            :color="props.row.status === 'ABERTA' ? 'green' : (props.row.status === 'EM_ANDAMENTO' ? 'orange' : 'grey')"
          >
            {{ props.row.status }}
          </q-badge>
        </q-td>
      </template>

      <template v-slot:body-cell-acoes="props">
        <q-td :props="props">
          <q-btn
            flat round color="primary"
            icon="edit"
            size="sm"
            @click="abrirDialogAtualizar(props.row)"
          >
            <q-tooltip>Atualizar Status</q-tooltip>
          </q-btn>
        </q-td>
      </template>
    </q-table>

    <q-dialog v-model="mostrarDialogCriar" persistent>
      <q-card style="min-width: 350px">
        <q-card-section>
          <div class="text-h6">Criar Nova Ordem de Serviço</div>
        </q-card-section>

        <q-card-section class="q-pt-none">
          <q-input v-model.number="novaOs.idEquipamento" type="number" label="ID do Equipamento" outlined dense autofocus class="q-mb-sm" />
          <q-input v-model.number="novaOs.idTecnico" type="number" label="ID do Técnico" outlined dense />
        </q-card-section>

        <q-card-actions align="right" class="text-primary">
          <q-btn flat label="Cancelar" v-close-popup />
          <q-btn flat label="Salvar" color="primary" @click="salvarNovaOs" />
        </q-card-actions>
      </q-card>
    </q-dialog>

    <q-dialog v-model="mostrarDialogAtualizar" persistent>
      <q-card style="min-width: 400px">
        <q-card-section>
          <div class="text-h6">Atualizar O.S. #{{ osAtualizacao.id }}</div>
        </q-card-section>

        <q-card-section class="q-pt-none">
          <q-select
            v-model="osAtualizacao.novoStatus"
            :options="opcoesStatus"
            label="Novo Status"
            outlined dense class="q-mb-sm"
          />
          <q-input
            v-model="osAtualizacao.descricaoIntervencao"
            type="textarea"
            label="Descrição do que foi feito"
            outlined dense
          />
        </q-card-section>

        <q-card-actions align="right" class="text-primary">
          <q-btn flat label="Cancelar" v-close-popup />
          <q-btn flat label="Atualizar" color="primary" @click="salvarAtualizacaoOs" />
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

// --- Variáveis da Tabela ---
const ordens = ref([])
const carregando = ref(true)
const colunas = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', sortable: true },
  { name: 'equipamento', label: 'Equipamento', field: 'idEquipamento', align: 'center' },
  { name: 'tecnico', label: 'Técnico', field: 'idTecnicoAtribuido', align: 'center' },
  { name: 'status', label: 'Status', field: 'status', align: 'center' },
  { name: 'acoes', label: 'Ações', align: 'center' } // Nova coluna de ações!
]

// --- Variáveis de Criação ---
const mostrarDialogCriar = ref(false)
const novaOs = ref({ idEquipamento: null, idTecnico: null })

// --- Variáveis de Atualização ---
const mostrarDialogAtualizar = ref(false)
const opcoesStatus = ['ABERTA', 'EM_ANDAMENTO', 'CONCLUIDA', 'CANCELADA']
const osAtualizacao = ref({
  id: null,
  novoStatus: '',
  descricaoIntervencao: ''
})

// --- Funções Principais ---
const carregarOrdens = async () => {
  carregando.value = true
  try {
    const response = await api.get('/api/ordens')
    ordens.value = response.data
  } catch (error) {
    $q.notify({ type: 'negative', message: 'Erro ao carregar Ordens de Serviço.', error})
  } finally {
    carregando.value = false
  }
}

// Funções de Criar
const abrirDialogNovaOs = () => {
  novaOs.value = { idEquipamento: null, idTecnico: null }
  mostrarDialogCriar.value = true
}

const salvarNovaOs = async () => {
  if (!novaOs.value.idEquipamento || !novaOs.value.idTecnico) return $q.notify({ type: 'warning', message: 'Preencha todos os campos!' })
  try {
    await api.post('/api/ordens', novaOs.value)
    $q.notify({ type: 'positive', message: 'Ordem de Serviço criada com sucesso!' })
    mostrarDialogCriar.value = false
    carregarOrdens()
  } catch (error) {
    $q.notify({ type: 'negative', message: error.response?.data?.message || 'Erro ao criar O.S.' })
  }
}

// Funções de Atualizar (NOVAS)
const abrirDialogAtualizar = (os) => {
  osAtualizacao.value = {
    id: os.id,
    novoStatus: os.status, // Já vem preenchido com o status atual
    descricaoIntervencao: ''
  }
  mostrarDialogAtualizar.value = true
}

const salvarAtualizacaoOs = async () => {
  if (!osAtualizacao.value.descricaoIntervencao) return $q.notify({ type: 'warning', message: 'A descrição da intervenção é obrigatória!' })
  try {
    // Faz um PATCH mandando os dados para a URL com o ID da OS
    await api.patch(`/api/ordens/${osAtualizacao.value.id}/status`, {
      novoStatus: osAtualizacao.value.novoStatus,
      descricaoIntervencao: osAtualizacao.value.descricaoIntervencao
    })

    $q.notify({ type: 'positive', message: 'Status atualizado com sucesso!' })
    mostrarDialogAtualizar.value = false
    carregarOrdens() // Recarrega a tabela para mostrar o novo status
  } catch (error) {
    // Se não for Técnico ou não for o Técnico dono da OS, o Java bloqueia e cai aqui!
    $q.notify({ type: 'negative', message: error.response?.data?.message || 'Erro ao atualizar O.S.' })
  }
}

onMounted(() => carregarOrdens())
</script>
