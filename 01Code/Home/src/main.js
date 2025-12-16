import { createApp } from 'vue'
import App from './App.vue'
import { MotionPlugin } from '@vueuse/motion'
import './assets/css/tailwind.css'
import router from './router'

// 1. 引入Element Plus核心库和样式
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
// 2. 可选：引入Element Plus全部图标（也可按需引入，见下方说明）
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

// 创建应用实例
const app = createApp(App)

// 注册插件/路由/UI库
app.use(MotionPlugin) // 动画插件
app.use(router)       // 路由
app.use(ElementPlus)  // Element Plus核心库

// 全局注册Element Plus所有图标（无需在组件内单独导入）
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

// 挂载应用
app.mount('#app')