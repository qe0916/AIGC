<<<<<<< HEAD
=======
// src/router/index.js
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import MusicDetailView from '@/views/MusicDetailView.vue'
import VideoDetailView from '@/views/VideoDetailView.vue'
<<<<<<< HEAD
import ThreeDModelDetailView from '@/views/ThreeDModelDetailView.vue'
import ImageDetailView from '@/views/ImageDetailView.vue'
import ModelDetailView from '@/views/ModelDetailView.vue'
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63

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
<<<<<<< HEAD
  },
  {
    path: '/three-d-model/:id',
    name: 'three-d-model-detail',
    component: ThreeDModelDetailView,
    meta: { title: '3D模型作品详情' }
  },
  {
    path: '/image/:id',
    name: 'image-detail',
    component: ImageDetailView,
    meta: { title: '图片作品详情' }
  },
    {
    path: '/model/:id',
    name: 'model-detail',
    component: ModelDetailView,
    meta: { title: '模型详情' }
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router