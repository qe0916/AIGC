<template>
<<<<<<< HEAD
  <div class="model-card bg-white rounded-xl shadow-sm overflow-hidden hover:shadow-md transition-all duration-300"
  @click="handleCardClick"
  >
=======
  <div class="model-card bg-white rounded-xl shadow-sm overflow-hidden hover:shadow-md transition-all duration-300">
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
    <!-- 模型图片 -->
    <div class="relative aspect-video overflow-hidden">
      <img 
        :src="model.imageUrl" 
        :alt="model.name"
        class="w-full h-full object-cover hover:scale-105 transition-transform duration-300"
      >
      <!-- 模型标签 - 左上角显示模型类型和基础模型 -->
      <div class="absolute top-2 left-2 flex flex-col gap-1">
        <!-- 模型类型标签 -->
        <span class="px-2 py-1 bg-green-600 text-white text-xs rounded-md max-w-[120px] truncate">
          {{ getModelTypeLabel(model.type) }}
        </span>
        <!-- 基础模型标签 -->
        <span class="px-2 py-1 bg-blue-600 text-white text-xs rounded-md max-w-[120px] truncate">
          {{ getBaseModelLabel(model.baseModel) }}
        </span>
        <!-- 新模型标签 -->
        <span v-if="model.isNew" class="px-2 py-1 bg-red-500 text-white text-xs rounded-md">
          新
        </span>
      </div>
      <!-- 下载按钮 -->
      <button
        @click.stop="$emit('download', model.id)"
        class="absolute bottom-2 right-2 p-2 bg-white rounded-full shadow-md hover:bg-gray-100 transition-colors"
        title="下载模型"
      >
        <svg class="w-5 h-5 text-gray-700" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
        </svg>
      </button>
    </div>

    <!-- 模型信息 -->
    <div class="p-4">
      <!-- 标题和作者 -->
      <div class="mb-3">
        <h3 class="font-semibold text-gray-900 line-clamp-1 mb-1">{{ model.name }}</h3>
        <p class="text-sm text-gray-500 flex items-center gap-1">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"/>
          </svg>
          {{ model.author }}
        </p>
      </div>

      <!-- 模型描述 -->
      <p class="text-sm text-gray-600 mb-3 line-clamp-2">{{ model.description }}</p>

      <!-- 模型规格 -->
      <div class="flex flex-wrap gap-2 mb-3">
        <span class="px-2 py-1 bg-gray-100 text-gray-700 text-xs rounded">
          {{ model.version }}
        </span>
        <span class="px-2 py-1 bg-gray-100 text-gray-700 text-xs rounded">
          {{ model.fileSize }}
        </span>
      </div>

      <!-- 统计数据 -->
      <div class="flex items-center justify-between text-sm text-gray-500">
        <div class="flex items-center gap-4">
          <!-- 点赞 -->
          <button
            @click.stop="$emit('like', model.id)"
            class="flex items-center gap-1 hover:text-green-600 transition-colors"
            :class="{ 'text-green-600': model.liked }"
          >
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                :d="model.liked ? 'M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z' : 'M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z'"
                :fill="model.liked ? 'currentColor' : 'none'"/>
            </svg>
            <span>{{ formatNumber(model.likes) }}</span>
          </button>

          <!-- 下载 -->
          <div class="flex items-center gap-1">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
            </svg>
            <span>{{ formatNumber(model.downloads) }}</span>
          </div>

          <!-- 评分 -->
          <div class="flex items-center gap-1">
            <svg class="w-5 h-5 text-yellow-500" fill="currentColor" viewBox="0 0 20 20">
              <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"/>
            </svg>
            <span>{{ model.rating }}</span>
          </div>
        </div>

        <!-- 收藏 -->
        <button
          @click.stop="$emit('collect', model.id)"
          class="p-1 hover:text-yellow-500 transition-colors"
          :class="{ 'text-yellow-500': model.collected }"
          :title="model.collected ? '已收藏' : '收藏'"
        >
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
              :d="model.collected ? 'M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z' : 'M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z'"
              :fill="model.collected ? 'currentColor' : 'none'"/>
          </svg>
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
<<<<<<< HEAD
import router from '@/router'

const router = useRouter()
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63

const props = defineProps({
  model: {
    type: Object,
    required: true
  }
})

defineEmits(['like', 'collect', 'download'])

// 模型类型标签映射
const getModelTypeLabel = (type) => {
  const map = {
    'lora': 'LoRA模型',
    'checkpoint': 'CheckPoint',
    'embedding': 'Embedding',
    'vae': 'VAE模型',
    'controlnet': 'ControlNet'
  }
  return map[type] || type
}

// 基础模型标签映射
const getBaseModelLabel = (baseModel) => {
  const map = {
    'sd15': 'SD 1.5',
    'sdxl': 'SDXL',
    'sd21': 'SD 2.1',
    'flux': 'Flux',
    'other': '其他'
  }
  return map[baseModel] || baseModel
}

// 格式化数字显示
const formatNumber = (num) => {
  if (num >= 1000) {
    return (num / 1000).toFixed(1) + 'k'
  }
  return num.toString()
}
<<<<<<< HEAD

const handleCardClick = () => {
  router.push({
    name: 'model-detail',
    params: { id: props.model.id }
  })
}
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
</script>

<style scoped>
.line-clamp-1 {
  overflow: hidden;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 1;
}

.line-clamp-2 {
  overflow: hidden;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
}

.model-card {
  transition: all 0.3s ease;
}

.model-card:hover {
  transform: translateY(-4px);
}
</style>