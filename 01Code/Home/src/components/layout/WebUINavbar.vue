# 更新 WebUINavbar.vue，添加选项卡功能
@'
<template>
  <nav class="fixed top-0 left-0 right-0 z-40 border-b bg-white/95 backdrop-blur-sm transition-all duration-300">
    <div class="container mx-auto px-4 py-3 flex items-center justify-between">
      <!-- Logo和返回 -->
      <div class="flex items-center gap-3">
        <!-- 返回首页按钮 -->
        <router-link 
          to="/"
          class="flex items-center px-3 py-1.5 bg-gray-100 text-gray-700 rounded-md hover:bg-gray-200 transition text-sm"
        >
          ←
        </router-link>
        
        <div class="flex items-center gap-2">
          <div class="w-10 h-10 rounded-full overflow-hidden border border-gray-100 shadow-sm flex items-center justify-center bg-blue-500 text-white">
            <span class="text-xs font-bold">WUI</span>
          </div>
          <span class="font-bold text-lg bg-gradient-to-r from-blue-600 to-indigo-600 bg-clip-text text-transparent">WebUI 创作工具</span>
        </div>
      </div>

      <!-- WebUI专属导航 - 添加点击事件 -->
      <div class="flex space-x-4">
        <button 
          class="px-3 py-2 text-sm font-medium transition-colors"
          :class="activeTab === 'text2img' ? 'text-blue-600 border-b-2 border-blue-600' : 'text-gray-500 hover:text-gray-700'"
          @click="switchTab('text2img')"
        >
          文生图
        </button>
        <button 
          class="px-3 py-2 text-sm font-medium transition-colors"
          :class="activeTab === 'img2img' ? 'text-blue-600 border-b-2 border-blue-600' : 'text-gray-500 hover:text-gray-700'"
          @click="switchTab('img2img')"
        >
          图生图
        </button>
        <button 
          class="px-3 py-2 text-sm font-medium transition-colors"
          :class="activeTab === 'upscale' ? 'text-blue-600 border-b-2 border-blue-600' : 'text-gray-500 hover:text-gray-700'"
          @click="switchTab('upscale')"
        >
          超清放大
        </button>
        <button 
          class="px-3 py-2 text-sm font-medium transition-colors"
          :class="activeTab === 'inpaint' ? 'text-blue-600 border-b-2 border-blue-600' : 'text-gray-500 hover:text-gray-700'"
          @click="switchTab('inpaint')"
        >
          后期处理
        </button>
        <button 
          class="px-3 py-2 text-sm font-medium transition-colors"
          :class="activeTab === 'model' ? 'text-blue-600 border-b-2 border-blue-600' : 'text-gray-500 hover:text-gray-700'"
          @click="switchTab('model')"
        >
          模型库
        </button>
      </div>

      <!-- 用户功能区 -->
      <div class="flex items-center space-x-5">
        <!-- 搜索框 -->
        <div class="relative hidden md:block">
          <input 
            type="text" 
            placeholder="搜索参数、工作流..." 
            class="border border-gray-200 rounded-full px-4 py-1.5 pr-10 w-56 lg:w-64 focus:outline-none focus:ring-2 focus:ring-blue-500/30 focus:border-blue-500 transition-all text-sm"
          >
          <button class="absolute right-3 top-1/2 -translate-y-1/2 text-gray-400 hover:text-blue-600 transition-colors">
            🔍
          </button>
        </div>

        <!-- 消息提示 -->
        <button class="text-gray-500 hover:text-blue-600 transition-colors relative">
          🔔
          <span class="absolute -top-1 -right-1 w-4 h-4 bg-red-500 rounded-full text-white text-xs flex items-center justify-center">2</span>
        </button>

        <!-- 头像 -->
        <div class="relative group">
          <button class="w-8 h-8 rounded-full bg-gray-100 border border-gray-200 flex items-center justify-center overflow-hidden hover:ring-2 hover:ring-blue-200 transition-all">
            <span class="text-gray-600 text-xs">我</span>
          </button>
        </div>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const activeTab = ref('text2img') // 默认激活文生图

// 切换选项卡
const switchTab = (tabName) => {
  activeTab.value = tabName
  // 触发自定义事件，让父组件知道选项卡切换了
  emit('tab-change', tabName)
}

// 定义事件
const emit = defineEmits(['tab-change'])
</script>

<style scoped>
/* 滚动时导航栏样式变化 */
/* nav.scrolled {
  @apply py-2 shadow-sm;
} */
</style>
'@ | Out-File -FilePath src/components/layout/WebUINavbar.vue -Encoding UTF8 -Force