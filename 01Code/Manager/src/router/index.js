import { createRouter, createWebHistory } from 'vue-router'
import ManagerView from '@/views/ManagerView.vue'

const routes = [
  {
    path: '/',
    name: 'ManagerView',
    component: ManagerView,
    meta: { title: '琥珀智慧平台 - 管理端' }
  },
  // 可以在此处添加其他路由
  {
    path: '/:pathMatch(.*)*',
    redirect: '/'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫：设置页面标题
router.beforeEach((to) => {
  document.title = to.meta.title || '琥珀智慧平台'
})

export default router