<template>
  <nav class="fixed top-0 left-0 right-0 z-40 border-b bg-white/95 backdrop-blur-sm transition-all duration-300">
    <div class="container mx-auto px-4 py-3 flex items-center justify-between">
      <!-- Logo - 添加点击跳转到首页 -->
      <router-link to="/" class="flex items-center gap-2">
        <div class="w-10 h-10 rounded-full overflow-hidden border border-gray-100 shadow-sm flex items-center justify-center bg-blue-500 text-white">
          <img 
            src="@/assets/images/logo.jpg" 
            alt="平台logo" 
            class="w-full h-full object-cover transition-opacity"
            @error="(e) => e.target.style.display = 'none'"
          >
        </div>
        <span class="font-bold text-lg bg-gradient-to-r from-blue-600 to-indigo-600 bg-clip-text text-transparent">琥珀AIGC智慧教育平台</span>
      </router-link>

      <!-- 导航菜单 -->
      <div class="flex space-x-8">
        <!-- 首页 -->
        <router-link to="/" class="font-medium text-gray-700 hover:text-blue-600 transition-colors relative group py-2">
          首页
          <span class="absolute bottom-0 left-0 w-0 h-0.5 bg-blue-600 transition-all group-hover:w-full"></span>
        </router-link>
        
        <!-- 学堂菜单 -->
        <div class="relative group">
          <a href="#" class="font-medium text-gray-700 hover:text-blue-600 transition-colors relative group py-2 inline-block">
            学堂
            <span class="absolute bottom-0 left-0 w-0 h-0.5 bg-blue-600 transition-all group-hover:w-full"></span>
          </a>
          <!-- 二级导航 -->
          <div class="absolute hidden group-hover:block bg-white border border-gray-100 rounded-md p-2 mt-1 min-w-40 shadow-lg shadow-gray-100/80 z-50 transform opacity-0 group-hover:opacity-100 transition-all origin-top scale-95 group-hover:scale-100">
            <!-- 透明悬停区域 -->
            <div class="absolute -top-2 left-0 right-0 h-2 bg-transparent"></div>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">课程</a>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">资源</a>
          </div>
        </div>
        
        <!-- 视野 -->
        <a href="#" class="font-medium text-gray-700 hover:text-blue-600 transition-colors relative group py-2">
          视野
          <span class="absolute bottom-0 left-0 w-0 h-0.5 bg-blue-600 transition-all group-hover:w-full"></span>
        </a>
        
        <!-- 创作菜单 -->
        <div class="relative group">
          <a href="#" class="font-medium text-gray-700 hover:text-blue-600 transition-colors relative group py-2 inline-block">
            创作
            <span class="absolute bottom-0 left-0 w-0 h-0.5 bg-blue-600 transition-all group-hover:w-full"></span>
          </a>
          <!-- 二级导航 -->
          <div class="absolute hidden group-hover:block bg-white border border-gray-100 rounded-md p-2 mt-1 min-w-40 shadow-lg shadow-gray-100/80 z-50 transform opacity-0 group-hover:opacity-100 transition-all origin-top scale-95 group-hover:scale-100">
            <!-- 透明悬停区域 -->
            <div class="absolute -top-2 left-0 right-0 h-2 bg-transparent"></div>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">作品</a>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">模型</a>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">工作流</a>
          </div>
        </div>
      </div>

      <!-- 搜索框 + 发布 + 登录区域 -->
      <div class="flex items-center space-x-5">
        <!-- 搜索框 -->
        <div class="relative hidden md:block">
          <input 
            type="text" 
            placeholder="搜索课程、模型、作品..." 
            class="border border-gray-200 rounded-full px-4 py-1.5 pr-10 w-56 lg:w-64 focus:outline-none focus:ring-2 focus:ring-blue-500/30 focus:border-blue-500 transition-all text-sm"
          >
          <button class="absolute right-3 top-1/2 -translate-y-1/2 text-gray-400 hover:text-blue-600 transition-colors">
            🔍
          </button>
        </div>

        <!-- 发布入口（悬停显示下拉） -->
        <div class="relative group">
          <button class="px-3 py-1.5 border border-gray-200 rounded-full text-sm font-medium hover:bg-gray-50 transition-colors">
            + 发布
          </button>
          <div class="absolute hidden group-hover:block bg-white border border-gray-100 rounded-md p-1 mt-1 min-w-32 right-0 shadow-lg shadow-gray-100/80 z-50 transform opacity-0 group-hover:opacity-100 transition-all origin-top scale-95 group-hover:scale-100">
            <!-- 透明悬停区域 -->
            <div class="absolute -top-2 left-0 right-0 h-2 bg-transparent"></div>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">作品</a>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">模型</a>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">工作流</a>
            <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">笔记</a>
          </div>
        </div>

        <!-- 登录后状态 -->
        <div class="flex items-center space-x-3">
          <button class="text-gray-500 hover:text-blue-600 transition-colors relative">
            🔔
            <span class="absolute -top-1 -right-1 w-4 h-4 bg-red-500 rounded-full text-white text-xs flex items-center justify-center">3</span>
          </button>
          <div class="relative group">
            <button class="w-8 h-8 rounded-full bg-gray-100 border border-gray-200 flex items-center justify-center overflow-hidden hover:ring-2 hover:ring-blue-200 transition-all">
              <span class="text-gray-600 text-xs">头像</span>
            </button>
            <!-- 头像下拉菜单 -->
            <div class="absolute hidden group-hover:block bg-white border border-gray-100 rounded-md p-1 mt-1 min-w-36 right-0 shadow-lg shadow-gray-100/80 z-50 transform opacity-0 group-hover:opacity-100 transition-all origin-top scale-95 group-hover:scale-100">
              <!-- 透明悬停区域 -->
              <div class="absolute -top-2 left-0 right-0 h-2 bg-transparent"></div>
              <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">个人中心</a>
              <a href="#" class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">账号设置</a>
              <div class="border-t border-gray-100 my-0.5 relative z-10"></div>
              <!-- 退出登录按钮 -->
              <button 
                @click="handleLogout"
                class="block w-full text-left py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10"
              >
                退出登录
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { defineEmits } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const emit = defineEmits(['logout'])

const handleLogout = () => {
  console.log('Navbar: 退出登录按钮被点击')
  
  // 触发 logout 事件，让父组件处理
  emit('logout')
  
  // 也可以直接在这里跳转
  // router.push('/auth')
}
</script>

<style scoped>
/* 滚动时导航栏样式变化 */
nav.scrolled {
  @apply py-2 shadow-sm;
}
</style>