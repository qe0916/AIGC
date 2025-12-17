import { createApp } from 'vue'
import App from './App.vue'
import { MotionPlugin } from '@vueuse/motion'
import router from './router'
import './assets/css/tailwind.css'
import './assets/css/aitoolscss/ai-tools.css'
import './assets/css/aitoolscss/components.css'
import './assets/css/aitoolscss/common.css'

const app = createApp(App)

app.use(router)
app.use(MotionPlugin)

app.mount('#app')