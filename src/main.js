// src/main.js
import { createApp } from 'vue'
import App from './App.vue'
import router from './router'

const app = createApp(App)

app.use(router)

// 如果需要全局注册，可以在这里添加
// import RichTextEditor from '@/components/common/RichTextEditor.vue'
// app.component('RichTextEditor', RichTextEditor)

app.mount('#app')