import { createApp } from 'vue'
import App from './App.vue'
import { MotionPlugin } from '@vueuse/motion'
import router from './router'
import './assets/css/tailwind.css'
import './assets/css/aitoolscss/common.css'   // AI工具箱通用
// import './assets/css/aitoolscss/components.css' // AI工具箱组件
// import './assets/css/aitoolscss/ai-tools.css' // AI工具箱页面
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
createApp(App).use(ElementPlus).mount('#app')

const app = createApp(App)

app.use(router)
app.use(MotionPlugin)

app.mount('#app')