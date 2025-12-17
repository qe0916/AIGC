// src/router/index.js
import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import MusicDetailView from '@/views/MusicDetailView.vue'
import VideoDetailView from '@/views/VideoDetailView.vue'

const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView,
    meta: { title: '首页' }
  },
  {
    path: '/music/:id',
    name: 'music-detail',
    component: MusicDetailView,
    meta: { title: '音乐作品详情' }
  },
  {
    path: '/video/:id',
    name: 'video-detail',
    component: VideoDetailView,
    meta: { title: '视频作品详情' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router