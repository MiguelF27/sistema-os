import { boot } from 'quasar/wrappers'
import axios from 'axios'

// 1. Apontamos o baseURL para a porta onde o Spring Boot está rodando
const api = axios.create({ baseURL: 'http://localhost:8080' })

export default boot(({ app }) => {
  // Disponibiliza o axios globalmente no Vue (opcional, mas recomendado pelo Quasar)
  app.config.globalProperties.$axios = axios
  app.config.globalProperties.$api = api
})

// Exportamos a 'api' para podermos importar nas nossas telas (como fizemos no IndexPage.vue)
export { api }
