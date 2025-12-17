<template>
  <div class="container mx-auto px-4 py-8">
    <!-- 顶部切换按钮 -->
    <div class="flex justify-center space-x-4 mb-6">
      <button class="px-6 py-3 rounded-md text-lg font-medium bg-blue-500 text-white transition-colors duration-200"
        :class="activeTab === 'academy' ? 'bg-blue-700 shadow-md' : 'hover:bg-blue-600'" @click="activeTab = 'academy'">
        学堂
      </button>
      <button class="px-6 py-3 rounded-md text-lg font-medium bg-blue-500 text-white transition-colors duration-200"
        :class="activeTab === 'vision' ? 'bg-blue-700 shadow-md' : 'hover:bg-blue-600'" @click="activeTab = 'vision'">
        视野
      </button>
    </div>

    <!-- 内容区域 -->
    <div v-if="activeTab === 'academy'">
      <AcademyFeatured />
    </div>
    <div v-if="activeTab === 'vision'">
      <VisionFeatured />
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import AcademyFeatured from './AcademyFeatured.vue'
import VisionFeatured from './VisionFeatured.vue'

// 激活的标签
const activeTab = ref('academy')
</script>

<style scoped>
/* 可以添加切换动画效果 */
.v-enter-active,
.v-leave-active {
  transition: opacity 0.3s ease;
}

.v-enter-from,
.v-leave-to {
  opacity: 0;
}
</style>