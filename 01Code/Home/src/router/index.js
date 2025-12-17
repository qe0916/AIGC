import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import AuthView from '@/views/AuthView.vue'
import AIToolBox from '../views/aitoolsview/AIToolBox.vue'
import ImageGenerateView from '../views/aitoolsview/ImageGenerateView.vue'
import MusicGenerateView from '../views/aitoolsview/MusicGenerateView.vue'
import TextGenerateView from '../views/aitoolsview/TextGenerateView.vue'
import ThreeDGenerateView from '../views/aitoolsview/ThreeDGenerateView.vue'
import VideoGenerateView from '../views/aitoolsview/VideoGenerateView.vue'
import VoiceGenerateView from '../views/aitoolsview/VoiceGenerateView.vue'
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
  {
    path: '/ai-toolbox',
    name: 'AIToolBox',
    component: AIToolBox
  },
  {
    path: '/ai-toolbox/image-generate',
    name: 'ImageGenerate',
    component: ImageGenerateView
  },
  {
    path: '/ai-toolbox/music-generate',
    name: 'MusicGenerate',
    component: MusicGenerateView
  },
  {
    path: '/ai-toolbox/text-generate',
    name: 'TextGenerate',
    component: TextGenerateView
  },
  {
    path: '/ai-toolbox/3d-generate',
    name: 'ThreeDGenerate',
    component: ThreeDGenerateView
  },
  {
    path: '/ai-toolbox/video-generate',
    name: 'VideoGenerate',
    component: VideoGenerateView
  },
  {
    path: '/ai-toolbox/voice-generate',
    name: 'VoiceGenerate',
    component: VoiceGenerateView
  },
  // 添加一个重定向，确保默认路径正确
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