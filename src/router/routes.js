const routes = [
  {
    path: '/',
    component: () => import('layouts/MainLayout.vue'),
    children: [
      { path: '', component: () => import('pages/IndexPage.vue') },
      { path: 'painel', component: () => import('pages/PainelPage.vue') },
      { path: 'ordens', component: () => import('pages/OrdensPage.vue') },
      { path: 'equipamentos', component: () => import('pages/EquipamentosPage.vue') },
      { path: 'usuarios', component: () => import('pages/UsuariosPage.vue') }
    ],
  },

  // Always leave this as last one,
  // but you can also remove it
  {
    path: '/:catchAll(.*)*',
    component: () => import('pages/ErrorNotFound.vue'),
  },
]

export default routes
