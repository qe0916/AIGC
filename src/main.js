import { createApp } from 'vue'
import App from './App.vue'
import { MotionPlugin } from '@vueuse/motion'
import './assets/css/tailwind.css'

createApp(App).mount('#app')
app.use(MotionPlugin)
