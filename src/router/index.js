import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import PersonalCenterView from '@/views/PersonalCenterView.vue'

const routes = [
    // 首页必须是第一个路由，path为'/'
    {
        path: '/',
        name: 'HomeView',
        component: HomeView
    },
    // 个人中心路由
    {
        path: '/personal-center',
        name: 'PersonalCenterView',
        component: PersonalCenterView
    }
]

const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes
})

export default router