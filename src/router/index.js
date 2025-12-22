import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import PersonalCenterView from '@/views/PersonalCenterView.vue'
import WorkDetailView from '@/views/WorkDetailView.vue'
import MessageCenterView from '@/views/MessageCenterView.vue'
import UserDetailView from '@/views/UserDetailView.vue'
import CourseDetailView from '@/views/CourseDetailView.vue'
import SystemNotificationsView from '@/views/SystemNotificationsView.vue'
import AccountSettingView from '@/views/AccountSettingView.vue'
import AiPaintingDetail from '../components/students/courseDetail/AiPaintingDetail.vue'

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
    },
    // 作品详情页路由
    {
        path: '/works/:id',
        name: 'WorkDetailView',
        component: WorkDetailView
    },
    // 消息中心路由
    {
        path: '/message-center',
        name: 'MessageCenterView',
        component: MessageCenterView
    },
    // 用户详情路由
    {
        path: '/user/:id',
        name: 'UserDetailView',
        component: UserDetailView
    },
    // 课程详情路由
    {
        path: '/courses/:id',
        name: 'CourseDetailView',
        component: CourseDetailView
    },
    // 系统通知路由
    {
        path: '/system-notifications',
        name: 'SystemNotificationsView',
        component: SystemNotificationsView
    },
    // 新增：账号设置路由
    {
        path: '/account-setting',
        name: 'AccountSettingView',
        component: AccountSettingView
    },
    {
        path: '/student/course-detail/ai-painting',
        name: 'AiPaintingDetail',
        component: AiPaintingDetail
    },
    // 作品详情页路由
    {
        path: '/works/:id',
        name: 'WorkDetailView',
        component: WorkDetailView
    },
    // 消息中心路由
    {
        path: '/message-center',
        name: 'MessageCenterView',
        component: MessageCenterView
    },
    // 用户详情路由
    {
        path: '/user/:id',
        name: 'UserDetailView',
        component: UserDetailView
    },
    // 课程详情路由
    {
        path: '/courses/:id',
        name: 'CourseDetailView',
        component: CourseDetailView
    },
    // 系统通知路由
    {
        path: '/system-notifications',
        name: 'SystemNotificationsView',
        component: SystemNotificationsView
    },
    // 新增：账号设置路由
    {
        path: '/account-setting',
        name: 'AccountSettingView',
        component: AccountSettingView
    },
    {
        path: '/student/course-detail/ai-painting',
        name: 'AiPaintingDetail',
        component: AiPaintingDetail
    }
]

const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes
})

export default router