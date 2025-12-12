<template>
  <div class="fixed right-6 bottom-6 z-50">
    <!-- 收起/展开按钮 -->
    <button 
      class="w-12 h-12 rounded-full bg-blue-500 text-white flex items-center justify-center shadow-lg hover:bg-blue-600 transition absolute right-0 bottom-0 z-10"
      @click="isShow = !isShow"
    >
      {{ isShow ? '−' : '🤖' }}
    </button>

    <!-- AI助手窗口 -->
    <div 
      class="w-80 bg-white rounded-lg shadow-xl border overflow-hidden transition-all duration-300 absolute right-0 bottom-16"
      :class="isShow ? 'opacity-100 translate-y-0' : 'opacity-0 translate-y-10 pointer-events-none'"
    >
      <!-- 窗口头部 -->
      <div class="bg-blue-500 text-white p-4 flex justify-between items-center">
        <h3 class="font-medium">AI助手</h3>
        <button class="text-white hover:text-gray-200">×</button>
      </div>

      <!-- 快捷功能 -->
      <div class="p-4 border-b">
        <h4 class="font-medium mb-3">常用功能</h4>
        <div class="grid grid-cols-2 gap-2">
          <button class="px-3 py-2 border rounded hover:bg-gray-50 transition">问题反馈</button>
          <button class="px-3 py-2 border rounded hover:bg-gray-50 transition">使用教程</button>
          <button class="px-3 py-2 border rounded hover:bg-gray-50 transition">功能咨询</button>
          <button class="px-3 py-2 border rounded hover:bg-gray-50 transition">意见建议</button>
        </div>
      </div>

      <!-- 常见问题 -->
      <div class="p-4">
        <h4 class="font-medium mb-3">常见问题</h4>
        <div class="space-y-2">
          <a href="#" class="block text-blue-500 hover:underline text-sm">如何上传作品？</a>
          <a href="#" class="block text-blue-500 hover:underline text-sm">剩余额度如何获取？</a>
          <a href="#" class="block text-blue-500 hover:underline text-sm">LoRA训练需要什么配置？</a>
          <a href="#" class="block text-blue-500 hover:underline text-sm">如何加入机构账号？</a>
        </div>
      </div>

      <!-- 输入框 -->
      <div class="p-4 border-t">
        <div class="flex space-x-2">
          <input 
            type="text" 
            placeholder="请输入您的问题..." 
            class="flex-1 border rounded px-3 py-2 focus:outline-none focus:ring-1 focus:ring-blue-500"
          >
          <button class="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600 transition">发送</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

// 控制AI助手窗口显示/隐藏
const isShow = ref(false)
</script>

<style scoped>
</style>
