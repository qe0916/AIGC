import { createApp } from 'vue'
import App from './App.vue'
import { MotionPlugin } from '@vueuse/motion'
import router from './router'
import './assets/css/tailwind.css'
import { createPinia } from 'pinia' 
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
 import * as ElementPlusIconsVue from '@element-plus/icons-vue'
 
const app = createApp(App)

// 注册Element Plus图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

app.use(createPinia())
app.use(ElementPlus)
app.use(router)
app.use(MotionPlugin)

app.config.warnHandler = (msg, vm, trace) => {
  console.error('[Vue Warn]', msg, trace)
}
app.config.errorHandler = (err, vm, info) => {
  console.error('[Vue Error]', err, info)
}

app.mount('#app')