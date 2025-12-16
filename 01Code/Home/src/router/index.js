import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import PersonalCenter from '@/views/Teacher/PersonalCenter.vue'

// 导入所有子组件（新增我的发布/收藏/消息中心）
import PersonalHome from '@/components/Teacher/PersonalHome.vue'
import MyCourse from '@/components/Teacher/MyCourse.vue'
import MyAcademy from '@/components/Teacher/MyAcademy.vue'
import MyCreation from '@/components/Teacher/MyCreation.vue'
import MyPublish from '@/components/Teacher/MyPublish.vue'
import MyCollection from '@/components/Teacher/MyCollection.vue'
import MessageCenter from '@/components/Teacher/MessageCenter.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: HomeView
  },
  {
    path: '/personal-center',
    name: 'PersonalCenter',
    component: PersonalCenter,
    // 子路由配置（新增3个路由）
    children: [
      {
        path: '', // 默认子路由
        name: 'PersonalHome',
        component: PersonalHome
      },
      {
        path: 'my-course',
        name: 'MyCourse',
        component: MyCourse
      },
      {
        path: 'my-academy',
        name: 'MyAcademy',
        component: MyAcademy
      },
      {
        path: 'my-creation',
        name: 'MyCreation',
        component: MyCreation
      },
      {
        path: 'my-publish', // 我的发布路由
        name: 'MyPublish',
        component: MyPublish
      },
      {
        path: 'my-collection', // 我的收藏路由
        name: 'MyCollection',
        component: MyCollection
      },
      {
        path: 'message-center', // 消息中心路由
        name: 'MessageCenter',
        component: MessageCenter
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

export default router