<template>
  <header class="manager-header">
    <div class="header-left">
      <div class="logo-container">
        <!-- 这里可以使用实际的logo图片 -->
        <div class="logo-placeholder">
          <span class="logo-text">琥珀</span>
        </div>
        <h1 class="platform-title">琥珀智慧平台</h1>
      </div>
    </div>
    
    <div class="header-right">
      <button class="icon-button" title="返回首页" @click="goHome">
        <span class="icon home-icon">🏠</span>
      </button>
      
      <button class="icon-button" title="通知消息" @click="goNotifications">
        <span class="icon notification-icon">🔔</span>
        <span class="notification-badge" v-if="notificationCount > 0">{{ notificationCount }}</span>
      </button>
      
      <div class="user-menu-container">
        <button class="icon-button user-avatar" @click="toggleUserMenu">
          <span class="icon avatar-icon">👤</span>
        </button>
        
        <div v-if="showUserMenu" class="user-dropdown">
          <div class="dropdown-item" @click="goProfile">
            <span class="dropdown-icon">👤</span>
            <span>个人中心</span>
          </div>
          <div class="dropdown-divider"></div>
          <div class="dropdown-item logout" @click="logout">
            <span class="dropdown-icon">🚪</span>
            <span>退出系统</span>
          </div>
        </div>
      </div>
    </div>
  </header>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const showUserMenu = ref(false)
const notificationCount = ref(3) // 模拟通知数量

const goHome = () => {
  // 首页跳转逻辑（暂时不做具体页面）
  console.log('跳转到首页')
}

const goNotifications = () => {
  // 通知页面跳转逻辑（暂时不做具体页面）
  console.log('跳转到系统通知')
}

const toggleUserMenu = () => {
  showUserMenu.value = !showUserMenu.value
}

const goProfile = () => {
  showUserMenu.value = false
  // 个人中心跳转逻辑（暂时不做具体页面）
  console.log('跳转到个人中心')
}

const logout = () => {
  showUserMenu.value = false
  // 退出系统逻辑
  console.log('退出系统')
  // 这里可以添加实际的退出逻辑，如清除token，跳转到登录页等
}

// 点击页面其他地方关闭用户菜单
document.addEventListener('click', (e) => {
  const userMenu = document.querySelector('.user-menu-container')
  if (userMenu && !userMenu.contains(e.target)) {
    showUserMenu.value = false
  }
})
</script>

<style scoped>
@import '@/assets/css/manager/manager.css';

.manager-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 64px;
  background-color: white;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  padding: 0 24px;
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-left {
  display: flex;
  align-items: center;
}

.logo-container {
  display: flex;
  align-items: center;
  gap: 12px;
}

.logo-placeholder {
  width: 36px;
  height: 36px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.logo-text {
  color: white;
  font-weight: bold;
  font-size: 16px;
}

.platform-title {
  font-size: 20px;
  font-weight: 600;
  color: #333;
  margin: 0;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 16px;
}

.icon-button {
  position: relative;
  width: 40px;
  height: 40px;
  border-radius: 50%;
  border: none;
  background: #f5f7fa;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
}

.icon-button:hover {
  background: #e4e7eb;
  transform: translateY(-2px);
}

.icon {
  font-size: 20px;
}

.notification-badge {
  position: absolute;
  top: -5px;
  right: -5px;
  background-color: #ef4444;
  color: white;
  font-size: 12px;
  width: 18px;
  height: 18px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.user-menu-container {
  position: relative;
}

.user-dropdown {
  position: absolute;
  top: 50px;
  right: 0;
  width: 160px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.15);
  overflow: hidden;
  z-index: 101;
}

.dropdown-item {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  cursor: pointer;
  transition: background-color 0.2s ease;
  gap: 10px;
}

.dropdown-item:hover {
  background-color: #f5f7fa;
}

.dropdown-item.logout {
  color: #ef4444;
}

.dropdown-icon {
  font-size: 16px;
}

.dropdown-divider {
  height: 1px;
  background-color: #e4e7eb;
  margin: 4px 0;
}
</style>