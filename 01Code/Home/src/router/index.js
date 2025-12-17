import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import AuthView from '@/views/AuthView.vue'

import AIGCHome from '../views/aigc/Home.vue'
import InspirationGenerate from '../views/aigc/FZSJ/InspirationGenerate.vue'
import DetailModify from '../views/aigc/FZSJ/DetailModify.vue'
import ClothingTryOn from '../views/aigc/FZSJ/ClothingTryOn.vue'
import MarketingCopy from '../views/aigc/FZSJ/MarketingCopy.vue'
import CreatePage from '../views/aigc/CreatePage.vue' 
import InspirationGeneratesec from '../views/aigc/SNSJ/InspirationGenerate.vue'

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
  // 服装设计-灵感生成
  {
    path: '/fashion/inspiration',
    name: 'InspirationGenerate',
    component: InspirationGenerate
  },
  // 服装设计-细节修改
  {
    path: '/fashion/detail',
    name: 'DetailModify',
    component: DetailModify
  },
  // 服装设计-服装上身
  {
    path: '/fashion/tryon',
    name: 'ClothingTryOn',
    component: ClothingTryOn
  },
  // 服装设计-营销文案
  {
    path: '/fashion/marketing',
    name: 'MarketingCopy',
    component: MarketingCopy
  },
  {
    path: '/interior/inspiration',
    name: 'InspirationGeneratesec',
    component: InspirationGeneratesec
  },
  {
    path: '/aigc-home',
    name: 'AIGCHome',
    component: AIGCHome // 首页路由
  },
  {
    path: '/create/:subject',
    name: 'CreatePage',
    component: CreatePage // 通用创作页路由（可选）
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

export default router