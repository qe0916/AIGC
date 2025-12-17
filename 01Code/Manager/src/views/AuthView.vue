
<!-- src/views/AuthView.vue -->
<template>
  <div class="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-50 flex items-center justify-center p-4">
    <!-- 使用 Navbar 组件并监听 logout 事件 -->
    <Navbar v-if="isLoggedIn" @logout="handleLogout" />
    
    <div class="w-full max-w-5xl">
      <!-- 顶部装饰性元素 -->
      <div class="text-center mb-8">
        <div class="text-5xl font-bold bg-gradient-to-r from-indigo-600 to-purple-600 bg-clip-text text-transparent inline-block mb-2">
          琥珀AIGC智慧教育平台
        </div>
        <p class="text-gray-600 text-lg">开启智能学习之旅</p>
      </div>
      
      <!-- 登录/注册卡片 -->
      <div class="flex justify-center">
        <component 
          :is="currentComponent" 
          @switchToRegister="handleSwitchToRegister"
          @switchToLogin="handleSwitchToLogin"
        />
      </div>
      
      <!-- 底部信息 -->
      <div class="text-center mt-8 text-gray-500 text-sm">
        <p>© 2024 琥珀AIGC智慧教育平台. 保留所有权利.</p>
        <p class="mt-1">让AI助力您的学习与创作</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import Login from "@/components/auth/login.vue";
import Register from "@/components/auth/register.vue";
import Navbar from "@/components/layout/Navbar.vue";
import { ref } from "vue";

// 控制当前显示的组件（默认显示登录）
const currentComponent = ref(Login);

// 模拟登录状态
const isLoggedIn = ref(false);

// 处理切换到注册
const handleSwitchToRegister = () => {
  console.log("AuthView: 接收到 switchToRegister 事件");
  currentComponent.value = Register;
};

// 处理切换到登录
const handleSwitchToLogin = () => {
  console.log("AuthView: 接收到 switchToLogin 事件");
  currentComponent.value = Login;
};

// 处理退出登录
const handleLogout = () => {
  isLoggedIn.value = false;
  currentComponent.value = Login;
}
</script>

<style scoped>
/* 添加一些自定义动画效果 */
@keyframes fadeIn {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}

.auth-transition {
  animation: fadeIn 0.3s ease-out;
}
</style>