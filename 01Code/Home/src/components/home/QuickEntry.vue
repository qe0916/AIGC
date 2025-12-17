<template>
  <div class="container mx-auto px-4 py-8">
    <div class="grid grid-cols-4 gap-6">
      <!-- AI工具箱 -->
      <div class="flex flex-col items-center p-6 rounded-lg border bg-gray-50 hover:shadow-lg transition-all duration-200 cursor-pointer hover:-translate-y-1" 
      @click="goToAIToolBox">
        <div class="w-16 h-16 bg-blue-100 rounded-full flex items-center justify-center text-blue-500 text-2xl mb-3">
          🛠️
        </div>
        <span class="font-medium">AI工具箱</span>
      </div>

      <!-- WebUI -->
      <div class="flex flex-col items-center p-6 rounded-lg border bg-gray-50 hover:shadow-lg transition-all duration-200 cursor-pointer hover:-translate-y-1">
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
// 后续可添加点击跳转逻辑
import { useRouter } from 'vue-router'

const router = useRouter()

const goToAIToolBox = () => {
  router.push('/ai-toolbox')
}

// import { useRouter } from 'vue-router'
// import { onMounted } from 'vue'

// const router = useRouter()

// const goToAIToolBox = () => {
//   console.log('AI工具箱点击事件被触发')
//   console.log('当前路由对象:', router)
//   console.log('尝试跳转到 /ai-toolbox')
//   router.push('/ai-toolbox').then(() => {
//     console.log('路由跳转成功')
//   }).catch(err => {
//     console.error('路由跳转失败:', err)
//   })
// }

// // 添加事件监听器作为备用
// onMounted(() => {
//   const card = document.getElementById('ai-toolbox-card')
//   if (card) {
//     card.addEventListener('click', () => {
//       console.log('DOM点击事件被触发')
//     })
//   }
// })
</script>

<style scoped>
</style>