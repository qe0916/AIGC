import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import AuthView from '@/views/AuthView.vue'


const routes = [
  {
    path: '/',
    name: 'Home',
    component: HomeView
  },
  {
    path: '/auth',
    name: 'Auth',
    component: AuthView
  },
  // 添加一个重定向，确保默认路径正确
  {
    path: '/:pathMatch(.*)*',
    redirect: '/'
  },
  {
    path: '/ComfyUI',   
    name: 'ComfyUI',
    component:  () => import('@/views/EditorView.vue')
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router