import { createApp } from 'vue'
import App from './App.vue'
import { MotionPlugin } from '@vueuse/motion'
import './assets/css/tailwind.css'
// 导入路由
import router from './router/index.js'

// 正确的挂载顺序
const app = createApp(App)
app.use(router) // 挂载路由
app.use(MotionPlugin) // 挂载动画插件
app.mount('#app')