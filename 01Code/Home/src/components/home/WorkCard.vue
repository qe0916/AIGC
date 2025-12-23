<template>
  <div 
    class="compact-work-card group bg-white rounded-lg overflow-hidden hover:shadow transition-all duration-150 border border-gray-200 cursor-pointer"
    @click="handleCardClick"
  >
    <!-- 媒体内容 - 紧凑版 -->
    <div class="relative overflow-hidden bg-gray-100" :style="{ paddingBottom: '55%' }">
      <!-- 图片/视频预览 -->
      <img
        v-if="work.type === 'image'"
        :src="work.imageUrl"
        :alt="work.title"
        class="absolute inset-0 w-full h-full object-cover transition-transform duration-200 group-hover:scale-[1.02]"
        loading="lazy"
      />
      
      <!-- 视频预览 -->
      <div v-else-if="work.type === 'video'" class="absolute inset-0 flex items-center justify-center">
        <div class="w-full h-full bg-gradient-to-br from-gray-50 to-gray-100 flex items-center justify-center">
          <div class="text-center">
            <div class="w-6 h-6 bg-gradient-to-r from-purple-400 to-blue-400 rounded-full flex items-center justify-center mx-auto mb-1">
              <svg class="w-3 h-3 text-white" fill="currentColor" viewBox="0 0 20 20">
                <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zM9.555 7.168A1 1 0 008 8v4a1 1 0 001.555.832l3-2a1 1 0 000-1.664l-3-2z" clip-rule="evenodd"/>
              </svg>
            </div>
            <span class="text-xs text-gray-500">视频</span>
          </div>
        </div>
      </div>
      
      <!-- 音乐预览 -->
      <div v-else-if="work.type === 'music'" class="absolute inset-0 flex items-center justify-center">
        <div class="w-full h-full bg-gradient-to-br from-blue-50 to-indigo-100 flex items-center justify-center">
          <div class="text-center">
            <div class="w-6 h-6 bg-gradient-to-r from-green-400 to-blue-400 rounded-full flex items-center justify-center mx-auto mb-1">
              <svg class="w-3 h-3 text-white" fill="currentColor" viewBox="0 0 20 20">
                <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-8.707l-3-3a1 1 0 00-1.414 0l-3 3a1 1 0 001.414 1.414L9 9.414V13a1 1 0 102 0V9.414l1.293 1.293a1 1 0 001.414-1.414z" clip-rule="evenodd"/>
              </svg>
            </div>
            <span class="text-xs text-gray-500">音乐</span>
          </div>
        </div>
      </div>
      
<<<<<<< HEAD
      <!-- 3D模型预览 -->
      <div v-else-if="work.type === 'model'" class="absolute inset-0 flex items-center justify-center">
=======
      <!-- 3D预览 -->
      <div v-else-if="work.type === '3d'" class="absolute inset-0 flex items-center justify-center">
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
        <div class="w-full h-full bg-gradient-to-br from-purple-50 to-pink-100 flex items-center justify-center">
          <div class="text-center">
            <div class="w-6 h-6 bg-gradient-to-r from-purple-400 to-pink-400 rounded-full flex items-center justify-center mx-auto mb-1">
              <svg class="w-3 h-3 text-white" fill="currentColor" viewBox="0 0 20 20">
                <path d="M5 3a2 2 0 00-2 2v2a2 2 0 002 2h2a2 2 0 002-2V5a2 2 0 00-2-2H5zM5 11a2 2 0 00-2 2v2a2 2 0 002 2h2a2 2 0 002-2v-2a2 2 0 00-2-2H5zM11 5a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2V5zM14 11a1 1 0 011 1v1h1a1 1 0 110 2h-1v1a1 1 0 11-2 0v-1h-1a1 1 0 110-2h1v-1a1 1 0 011-1z"/>
              </svg>
            </div>
<<<<<<< HEAD
            <span class="text-xs text-gray-500">3D模型</span>
=======
            <span class="text-xs text-gray-500">3D</span>
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
          </div>
        </div>
      </div>
      
      <!-- 悬停操作按钮 - 缩小版 -->
      <div 
        v-if="showHoverActions"
        class="absolute inset-0 bg-black/40 flex items-center justify-center gap-1 transition-all duration-150 opacity-0 group-hover:opacity-100"
      >
        <button
          @click.stop="$emit('quick-copy', work.id)"
          class="px-1.5 py-1 bg-green-500 text-white text-xs rounded hover:bg-green-600 transition-colors flex items-center gap-0.5 whitespace-nowrap"
        >
          <svg class="w-2.5 h-2.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z"/>
          </svg>
          同款
        </button>
        <button
          @click.stop="toggleCollect"
          class="px-1.5 py-1 bg-white/20 text-white text-xs rounded hover:bg-white/30 transition-colors flex items-center gap-0.5 whitespace-nowrap"
        >
          <svg class="w-2.5 h-2.5" :class="{ 'fill-red-500 text-red-500': work.collected }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/>
          </svg>
          {{ work.collected ? '已收藏' : '收藏' }}
        </button>
      </div>
      
      <!-- 作品类型标签 - 缩小版 -->
      <div class="absolute top-1 left-1">
        <span class="px-1.5 py-0.5 text-xs rounded-full bg-white/90 text-gray-700">
          {{ getTypeLabel(work.type) }}
        </span>
      </div>
    </div>
    
    <!-- 内容区域 - 紧凑版 -->
    <div class="p-2">
      <!-- 标题 -->
      <h3 class="font-medium text-gray-900 mb-1 line-clamp-1 text-xs">{{ work.title }}</h3>
      
      <!-- 描述 -->
      <p class="text-gray-500 mb-1.5 line-clamp-2 text-xs leading-tight">{{ work.description }}</p>
      
      <!-- 底部信息栏 -->
      <div class="flex justify-between items-center pt-1.5 border-t border-gray-100">
        <!-- 作者信息 -->
        <div class="flex items-center gap-1">
          <div class="w-4 h-4 rounded-full bg-gradient-to-r from-blue-300 to-purple-400 flex items-center justify-center text-white text-xs">
            {{ work.author.charAt(0) }}
          </div>
          <span class="text-xs text-gray-600 truncate max-w-[60px]">{{ work.author }}</span>
        </div>
        
        <!-- 点赞和浏览量 -->
        <div class="flex items-center gap-1.5">
          <button
            @click.stop="toggleLike"
            class="flex items-center gap-0.5 text-xs transition-colors"
            :class="work.liked ? 'text-red-500' : 'text-gray-500 hover:text-red-500'"
          >
            <svg class="w-3 h-3" :class="{ 'fill-red-500': work.liked }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/>
            </svg>
            <span class="text-xs">{{ formatCompactNumber(work.likes) }}</span>
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { defineProps, defineEmits } from 'vue'
import { useRouter } from 'vue-router'

const props = defineProps({
  work: {
    type: Object,
    required: true
  },
  showHoverActions: {
    type: Boolean,
    default: true
  }
})

const emit = defineEmits(['like', 'collect', 'quick-copy'])
const router = useRouter()

<<<<<<< HEAD
// WorkCard.vue 的 handleCardClick 函数
const handleCardClick = () => {
  const workType = props.work.type
  
  // 定义类型映射
  const typeMappings = {
    'music': 'music-detail',
    'video': 'video-detail',
    'model': 'model-detail',
    '3d': 'three-d-model-detail',
    'image': 'image-detail'
  }
  
  const routeName = typeMappings[workType]
  
  if (routeName) {
    console.log(`跳转到 ${routeName}, ID: ${props.work.id}`)
    router.push({
      name: routeName,
      params: { id: props.work.id },
      query: { 
        from: 'vision-featured', // 来源是视野页面
        tab: 'vision'  // 标签页是vision
      }
    })
  } else {
    console.log('未知作品类型:', workType, 'ID:', props.work.id)
    router.push(`/works/${props.work.id}`)
  }
}

=======
// 处理卡片点击
const handleCardClick = () => {
  // 根据作品类型跳转到不同的详情页
  if (props.work.type === 'music') {
    // 音乐作品跳转到音乐详情页
    router.push({
      name: 'music-detail',
      params: { id: props.work.id }
    })
  } else if (props.work.type === 'video') {
    // 视频作品跳转到视频详情页
    router.push({
      name: 'video-detail',
      params: { id: props.work.id }
    })
  } else {
    // 其他类型的作品可以跳转到对应的详情页
    console.log('点击了作品:', props.work.id, '类型:', props.work.type)
    // 这里可以添加其他类型作品的跳转逻辑
  }
}
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
// 工具方法
const getTypeLabel = (type) => {
  const types = {
    image: '图片',
    video: '视频',
    music: '音乐',
<<<<<<< HEAD
    model: '3D模型'
=======
    '3d': '3D'
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
  }
  return types[type] || '作品'
}

const formatCompactNumber = (num) => {
  if (num >= 10000) {
    return (num / 10000).toFixed(1) + 'w'
  } else if (num >= 1000) {
    return (num / 1000).toFixed(1) + 'k'
  }
  return num.toString()
}

// 事件处理
const toggleLike = () => {
  emit('like', props.work.id)
}

const toggleCollect = () => {
  emit('collect', props.work.id)
}
</script>

<style scoped>
.compact-work-card {
  transition: all 0.15s cubic-bezier(0.4, 0, 0.2, 1);
}

.compact-work-card:hover {
  transform: translateY(-1px);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.line-clamp-1 {
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  font-size: 0.65rem;
  line-height: 1.2;
}
</style>