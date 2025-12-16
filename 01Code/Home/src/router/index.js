// src/router/index.js
import { createRouter, createWebHistory } from 'vue-router'
// 导入PersonalCenter组件
import PersonalCenter from '@/views/Teacher/PersonalCenter.vue'
// 导入首页组件（示例）
import HomeView from '@/views/HomeView.vue'

const routes = [
  {
    path: '/', // 首页路径
    name: 'Home',
    component: HomeView
  },
  {
    path: '/teacher/personal-center', // 个人中心的路由路径
    name: 'PersonalCenter',
    component: PersonalCenter
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

export default router