<template>
  <q-layout view="lHh Lpr lFf">
    <q-header elevated>
      <q-toolbar>
        <q-btn flat dense round icon="menu" aria-label="Menu" @click="toggleLeftDrawer" />

        <q-toolbar-title> Quasar App </q-toolbar-title>

        <div>Quasar v{{ $q.version }}</div>
      </q-toolbar>
    </q-header>

    <q-drawer v-model="leftDrawerOpen" show-if-above bordered>
      <q-list>
          <q-item-label header> Menu do Sistema </q-item-label>

          <q-item clickable v-ripple to="/painel" exact>
            <q-item-section avatar>
              <q-icon name="dashboard" />
            </q-item-section>
            <q-item-section>Painel Inicial</q-item-section>
          </q-item>

          <q-item clickable v-ripple to="/ordens" exact>
            <q-item-section avatar>
              <q-icon name="build" />
            </q-item-section>
            <q-item-section>Ordens de Serviço</q-item-section>
          </q-item>

        <q-item clickable v-ripple to="/equipamentos" exact>
          <q-item-section avatar>
            <q-icon name="print" /> </q-item-section>
          <q-item-section>Equipamentos</q-item-section>
        </q-item>
        
        <q-item clickable v-ripple to="/usuarios" exact>
          <q-item-section avatar>
            <q-icon name="people" />
          </q-item-section>
          <q-item-section>Usuários</q-item-section>
        </q-item>
      </q-list>
    </q-drawer>

    <q-page-container>
      <router-view />
    </q-page-container>
  </q-layout>
</template>

<script setup>
import { ref } from 'vue'

const leftDrawerOpen = ref(false)

function toggleLeftDrawer() {
  leftDrawerOpen.value = !leftDrawerOpen.value
}
</script>
