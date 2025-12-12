<template>
  <div class="container mx-auto px-4 py-8">

    <!-- 标签栏 -->
    <div class="flex justify-center space-x-4 mb-6">
      <button 
        class="px-6 py-3 rounded-md text-lg font-medium transition-colors duration-200"
        :class="activeTab === 'course' ? 'bg-green-700 text-white shadow-md' : 'bg-green-500 text-white hover:bg-green-600'"
        @click="activeTab = 'course'"
      >
        课程
      </button>
      <button 
        class="px-6 py-3 rounded-md text-lg font-medium transition-colors duration-200"
        :class="activeTab === 'resource' ? 'bg-green-700 text-white shadow-md' : 'bg-green-500 text-white hover:bg-green-600'"
        @click="activeTab = 'resource'"
      >
        资源
      </button>
    </div>

    <!-- 内容列表（课程） -->
    <div class="grid grid-cols-4 gap-6" v-if="activeTab === 'course'">
      <div v-for="item in courseList" :key="item.id" class="border rounded-lg overflow-hidden hover:shadow-lg transition">
        <div class="h-40 bg-gray-200">
          <!-- 课程封面 -->
        </div>
        <div class="p-4">
          <h3 class="font-medium mb-2 line-clamp-1">{{ item.title }}</h3>
          <p class="text-gray-500 text-sm mb-3 line-clamp-2">{{ item.desc }}</p>
          <div class="flex justify-between items-center">
            <span class="text-orange-500 font-medium">{{ item.price }}</span>
            <span class="text-gray-400 text-sm">热度：{{ item.hot }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 内容列表（资源） -->
    <div class="grid grid-cols-4 gap-6" v-if="activeTab === 'resource'">
      <div v-for="item in resourceList" :key="item.id" class="border rounded-lg overflow-hidden hover:shadow-lg transition">
        <div class="h-40 bg-gray-200">
          <!-- 资源封面 -->
        </div>
        <div class="p-4">
          <h3 class="font-medium mb-2 line-clamp-1">{{ item.title }}</h3>
          <p class="text-gray-500 text-sm mb-3 line-clamp-2">{{ item.desc }}</p>
          <div class="flex justify-between items-center">
            <span class="text-green-500 font-medium">{{ item.type }}</span>
            <span class="text-gray-400 text-sm">热度：{{ item.hot }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

// 激活的标签
const activeTab = ref('course')

// 课程列表模拟数据
const courseList = ref([
  { id: 1, title: 'AI绘画从入门到精通', desc: '详细讲解Stable Diffusion的使用技巧和创作思路', price: '¥99', hot: 987 },
  { id: 2, title: 'LoRA模型训练实战', desc: '手把手教你训练专属的LoRA模型', price: '¥129', hot: 856 },
  { id: 3, title: 'ComfyUI工作流搭建', desc: '掌握ComfyUI的节点组合和工作流设计', price: '¥89', hot: 745 },
  { id: 4, title: 'AI文案创作技巧', desc: '利用大模型快速生成高质量文案', price: '¥69', hot: 632 },
])

// 资源列表模拟数据
const resourceList = ref([
  { id: 1, title: 'SD常用模型合集', desc: '包含上千个高质量的SD基础模型和风格模型', type: '免费', hot: 1200 },
  { id: 2, title: 'LoRA模型库', desc: '涵盖人物、场景、风格等各类LoRA模型', type: '会员', hot: 950 },
  { id: 3, title: 'ComfyUI节点插件', desc: '扩展ComfyUI功能的各类实用插件', type: '免费', hot: 820 },
  { id: 4, title: 'AI绘画素材包', desc: '高清背景、素材、字体等创作资源', type: '付费', hot: 780 },
])
</script>

<style scoped>
</style>