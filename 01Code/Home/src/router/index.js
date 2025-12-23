import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import AuthView from '@/views/AuthView.vue'
import AIToolBox from '@/views/aitoolsview/AIToolBox.vue'
import ImageGenerateView from '@/views/aitoolsview/ImageGenerateView.vue'
import MusicGenerateView from '@/views/aitoolsview/MusicGenerateView.vue'
import TextGenerateView from '@/views/aitoolsview/TextGenerateView.vue'
import ThreeDGenerateView from '@/views/aitoolsview/ThreeDGenerateView.vue'
import VideoGenerateView from '@/views/aitoolsview/VideoGenerateView.vue'
import VoiceGenerateView from '@/views/aitoolsview/VoiceGenerateView.vue'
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
    // 文案生成相关工具（包括教学辅助、媒体文案）
    path: '/ai-toolbox/text-generate/:toolId?',
    name: 'TextGenerate',
    component: TextGenerateView,
    props: true
  },
  {
    // 图片生成相关工具（包括AI修图、电商运营）
    path: '/ai-toolbox/image-generate/:toolId?',
    name: 'ImageGenerate',
    component: ImageGenerateView,
    props: true
  },
  {
    path: '/ai-toolbox/music-generate/:toolId?',
    name: 'MusicGenerate',
    component: MusicGenerateView,
    props: true
  },
  {
    path: '/ai-toolbox/3d-generate/:toolId?',
    name: 'ThreeDGenerate',
    component: ThreeDGenerateView,
    props: true
  },
  {
    path: '/ai-toolbox/video-generate/:toolId?',
    name: 'VideoGenerate',
    component: VideoGenerateView,
    props: true
  },
  {
    path: '/ai-toolbox/voice-generate/:toolId?',
    name: 'VoiceGenerate',
    component: VoiceGenerateView,
    props: true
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