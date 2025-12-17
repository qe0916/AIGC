// src/router/index.js
import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },
    {
      path: '/course-center',
      name: 'course-center',
      component: () => import('../views/CourseCenter.vue'),
      props: (route) => ({ 
        showCourseList: true, // 默认显示课程列表
        courseId: route.query.courseId // 从查询参数获取课程ID
      })
    },
    {
      path: '/course/:id',
      name: 'course-detail',
      component: () => import('../views/CourseCenter.vue'),
      props: true
    },
    // 添加仿真实训页面路由
    {
      path: '/practice-center',
      name: 'practice-center',
      component: () => import('../views/PracticeCenter.vue')
    },
    {
      path: '/practice/:id',
      name: 'practice-detail',
      component: () => import('../views/PracticeCenter.vue'),
      props: true
    },
    // 添加我的学习页面路由
    {
      path: '/learning-center',
      name: 'learning-center',
      component: () => import('../views/LearningCenter.vue')
    },
    {
      path: '/learning/:id',
      name: 'learning-detail',
      component: () => import('../views/LearningCenter.vue'),
      props: true
    }
  ],
  // 添加滚动行为配置 - 修复跳转后滚动位置问题
  scrollBehavior(to, from, savedPosition) {
    // 如果路由有hash，滚动到对应元素
    if (to.hash) {
      return {
        el: to.hash,
        behavior: 'smooth',
        top: 100 // 距离顶部的偏移量
      }
    }
    
    // 如果保存了之前的位置（例如浏览器前进/后退），则恢复到该位置
    if (savedPosition) {
      return savedPosition
    }
    
    // 否则滚动到页面顶部
    return { 
      top: 0,
      left: 0,
      behavior: 'smooth'
    }
  }
})

export default router