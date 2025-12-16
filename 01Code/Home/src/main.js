import { createApp } from 'vue'
import App from './App.vue'
import { MotionPlugin } from '@vueuse/motion'
import router from './router'
import './assets/css/tailwind.css'

const app = createApp(App)

app.use(router)
app.use(MotionPlugin)

app.mount('#app')