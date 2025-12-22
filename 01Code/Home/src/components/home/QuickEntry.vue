<template>
  <div class="container mx-auto px-4 py-8">
    <div class="grid grid-cols-4 gap-6">
      <!-- AI工具箱 -->
      <div class="flex flex-col items-center p-6 rounded-lg border bg-gray-50 hover:shadow-lg transition-all duration-200 cursor-pointer hover:-translate-y-1">
        <div class="w-16 h-16 bg-blue-100 rounded-full flex items-center justify-center text-blue-500 text-2xl mb-3">
          🛠️
        </div>
        <span class="font-medium">AI工具箱</span>
      </div>

      <!-- WebUI -->
      <div 
        class="flex flex-col items-center p-6 rounded-lg border bg-gray-50 hover:shadow-lg transition-all duration-200 cursor-pointer hover:-translate-y-1"
        @click="goToWebUI"
      >
        <div class="w-16 h-16 bg-green-100 rounded-full flex items-center justify-center text-green-500 text-2xl mb-3">
          🌐
        </div>
        <span class="font-medium">WebUI</span>
      </div>

      <!-- ComfyUI -->
      <div class="flex flex-col items-center p-6 rounded-lg border bg-gray-50 hover:shadow-lg transition-all duration-200 cursor-pointer hover:-translate-y-1">
        <div class="w-16 h-16 bg-purple-100 rounded-full flex items-center justify-center text-purple-500 text-2xl mb-3">
          🧩
        </div>
        <span class="font-medium">ComfyUI</span>
      </div>

      <!-- 训练LoRA -->
      <div class="flex flex-col items-center p-6 rounded-lg border bg-gray-50 hover:shadow-lg transition-all duration-200 cursor-pointer hover:-translate-y-1">
        <div class="w-16 h-16 bg-orange-100 rounded-full flex items-center justify-center text-orange-500 text-2xl mb-3">
          📚
        </div>
        <span class="font-medium">训练LoRA</span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()

const goToWebUI = () => {
  try {
    router.push('/webui').catch(err => {
      console.error('路由跳转失败：', err) // 捕获跳转错误
    })
  } catch (e) {
    console.error('WebUI跳转异常：', e)
  }
}
</script>

<style scoped>
  router-link {
  text-decoration: none;
  }
</style>