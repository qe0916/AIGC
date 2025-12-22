<template>
  <nav class="fixed top-0 left-0 right-0 z-40 border-b bg-white/95 backdrop-blur-sm transition-all duration-300">
    <div class="container mx-auto px-4 py-3 flex items-center justify-between">
      <!-- Logo 部分 -->
      <div class="flex items-center gap-2">
        <div
          class="w-10 h-10 rounded-full overflow-hidden border border-gray-100 shadow-sm flex items-center justify-center bg-blue-500 text-white">
          <img src="@/assets/images/logo.jpg" alt="平台logo" class="w-full h-full object-cover transition-opacity"
            @error="(e) => e.target.style.display = 'none'">
        </div>
        <span
          class="font-bold text-lg bg-gradient-to-r from-blue-600 to-indigo-600 bg-clip-text text-transparent">琥珀AIGC智慧教育平台</span>
      </div>

      <!-- 导航菜单（不变） -->
      <div class="flex space-x-8">
        <router-link to="/" class="font-medium text-gray-700 hover:text-blue-600 transition-colors relative group py-2">
          首页
          <span class="absolute bottom-0 left-0 w-0 h-0.5 bg-blue-600 transition-all group-hover:w-full"></span>
        </router-link>
        <div class="relative group">
          <a href="#"
            class="font-medium text-gray-700 hover:text-blue-600 transition-colors relative group py-2 inline-block">
            学堂
            <span class="absolute bottom-0 left-0 w-0 h-0.5 bg-blue-600 transition-all group-hover:w-full"></span>
          </a>
          <div
            class="absolute hidden group-hover:block bg-white border border-gray-100 rounded-md p-2 mt-1 min-w-40 shadow-lg shadow-gray-100/80 z-50 transform opacity-0 group-hover:opacity-100 transition-all origin-top scale-95 group-hover:scale-100">
            <div class="absolute -top-2 left-0 right-0 h-2 bg-transparent"></div>
            <a href="#"
              class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">课程</a>
            <a href="#"
              class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">资源</a>
          </div>
        </div>
        <a href="#" class="font-medium text-gray-700 hover:text-blue-600 transition-colors relative group py-2">
          视野
          <span class="absolute bottom-0 left-0 w-0 h-0.5 bg-blue-600 transition-all group-hover:w-full"></span>
        </a>
        <div class="relative group">
          <a href="#"
            class="font-medium text-gray-700 hover:text-blue-600 transition-colors relative group py-2 inline-block">
            创作
            <span class="absolute bottom-0 left-0 w-0 h-0.5 bg-blue-600 transition-all group-hover:w-full"></span>
          </a>
          <div
            class="absolute hidden group-hover:block bg-white border border-gray-100 rounded-md p-2 mt-1 min-w-40 shadow-lg shadow-gray-100/80 z-50 transform opacity-0 group-hover:opacity-100 transition-all origin-top scale-95 group-hover:scale-100">
            <div class="absolute -top-2 left-0 right-0 h-2 bg-transparent"></div>
            <a href="#"
              class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">作品</a>
            <a href="#"
              class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">模型</a>
            <a href="#"
              class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors relative z-10">工作流</a>
          </div>
        </div>
      </div>

      <!-- 搜索框 + 发布 + 登录区域 -->
      <div class="flex items-center space-x-5">
        <!-- 搜索框 -->
        <div class="relative hidden md:block">
          <input type="text" placeholder="搜索课程、模型、作品..."
            class="border border-gray-200 rounded-full px-4 py-1.5 pr-10 w-56 lg:w-64 focus:outline-none focus:ring-2 focus:ring-blue-500/30 focus:border-blue-500 transition-all text-sm">
          <button class="absolute right-3 top-1/2 -translate-y-1/2 text-gray-400 hover:text-blue-600 transition-colors">
            🔍
          </button>
        </div>

        <!-- 发布入口 -->
        <PublishWork>
          <template #default="{ onClick }">
            <button @click="onClick"
              class="px-3 py-1.5 border border-gray-200 rounded-full text-sm font-medium hover:bg-gray-50 transition-colors">
              + 发布
            </button>
          </template>
        </PublishWork>

        <!-- 登录后状态（核心：从localStorage读头像） -->
        <div class="flex items-center space-x-3">
          <MessageNotification />
          <div class="relative group">
            <!-- 动态头像：优先读localStorage，无则显示默认 -->
            <button
              class="w-8 h-8 rounded-full bg-gray-100 border border-gray-200 flex items-center justify-center overflow-hidden hover:ring-2 hover:ring-blue-200 transition-all">
              <img :src="userAvatar" alt="用户头像" class="w-full h-full object-cover" @error="(e) => {
                e.target.parentElement.innerHTML = `<span class='text-gray-600 text-xs'>头像</span>`;
              }">
            </button>
            <!-- 下拉菜单 -->
            <div
              class="absolute hidden group-hover:block bg-white border border-gray-100 rounded-md p-1 mt-1 min-w-36 right-0 shadow-lg shadow-gray-100/80 z-50 transform opacity-0 group-hover:opacity-100 transition-all origin-top scale-95 group-hover:scale-100">
              <div class="absolute -top-2 left-0 right-0 h-2 bg-transparent"></div>
              <router-link to="/personal-center"
                class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">
                个人中心
              </router-link>
              <router-link to="/account-setting"
                class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">
                账号设置
              </router-link>
              <div class="border-t border-gray-100 my-0.5 relative z-10"></div>
              <a href="#"
                class="block py-1.5 px-3 rounded hover:bg-gray-50 text-gray-700 transition-colors text-sm relative z-10">退出登录</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </nav>
</template>

<script setup>
import PublishWork from '@/components/students/PublishWork.vue'
import MessageNotification from '@/components/students/MessageNotification.vue'
import { ref, watch, onMounted, onUnmounted } from 'vue'

// 1. 修复Vite本地图片路径（默认头像）
const defaultAvatar = new URL('@/assets/images/touxiang.png', import.meta.url).href;
// 响应式头像
const userAvatar = ref(defaultAvatar);

// 2. 封装读取用户信息的方法
const updateUserAvatar = () => {
  const userInfo = JSON.parse(localStorage.getItem('userInfo')) || {};
  // 兼容两种字段名，优先取 avatarUrl（账号设置页的字段）
  userAvatar.value = userInfo.avatarUrl || userInfo.avatar || defaultAvatar;
};

// 3. 页面加载时初始化 + 监听storage变化
onMounted(() => {
  updateUserAvatar();
  // 监听localStorage变化（跨页面/同页面）
  window.addEventListener('storage', updateUserAvatar);
});

// 4. 组件卸载时移除监听（防止内存泄漏）
onUnmounted(() => {
  window.removeEventListener('storage', updateUserAvatar);
});

// 5. 额外监听（兜底）
watch(() => localStorage.getItem('userInfo'), () => {
  updateUserAvatar();
}, { immediate: true });
</script>

<style scoped>
nav.scrolled {
  @apply py-2 shadow-sm;
}
</style>