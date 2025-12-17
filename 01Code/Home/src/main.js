// src/main.js
import { createApp } from 'vue'
import App from './App.vue'
import { MotionPlugin } from '@vueuse/motion'
import router from './router'  // 新增导入
import './assets/css/tailwind.css'

const app = createApp(App)

app.use(router)  // 使用路由
app.use(MotionPlugin)

app.mount('#app')