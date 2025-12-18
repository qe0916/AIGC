<!-- src/components/layout/Header.vue  -->
<template>
  <header class="header">
    <div class="header-container">
      <!-- 左侧Logo -->
      <div class="logo-section" @click="handleLogoClick">
        <div class="logo-icon">
          <i class="fas fa-robot"></i>
        </div>
        <div class="logo-text">
          <h1 class="logo-title">仿真课程平台</h1>
          <p class="logo-subtitle">Simulation Course Platform</p>
        </div>
      </div>
      
      <!-- 桌面导航 -->
      <nav class="nav-section" v-if="!isMobile">
        <div class="nav-items">
          <a 
            v-for="item in navItems" 
            :key="item.id"
            :href="item.href"
            :class="['nav-item', { 'nav-item-active': activeNav === item.id }]"
            @click.prevent="handleNavClick(item)"
          >
            <i :class="item.icon" class="nav-icon"></i>
            <span class="nav-label">{{ item.label }}</span>
            <span v-if="item.badge" class="nav-badge">{{ item.badge }}</span>
          </a>
        </div>
      </nav>
      
      <!-- 右侧用户操作区 -->
      <div class="user-section" v-if="!isMobile">
        <div class="user-actions">
          <button class="action-btn" @click="handleSearchClick" title="搜索">
            <i class="fas fa-search"></i>
          </button>
          <button class="action-btn notification-btn" @click="handleNotificationClick" title="通知">
            <i class="fas fa-bell"></i>
            <span v-if="notificationCount > 0" class="notification-count">{{ notificationCount }}</span>
          </button>
          <div class="user-menu" @click="toggleUserMenu">
            <div class="user-avatar">
              <img :src="user.avatar" :alt="user.name" />
            </div>
            <div class="user-info">
              <span class="user-name">{{ user.name }}</span>
              <span class="user-role">{{ user.role }}</span>
            </div>
            <i class="fas fa-chevron-down user-dropdown-icon"></i>
            
            <!-- 用户下拉菜单 -->
            <div v-if="showUserMenu" class="user-dropdown-menu">
              <div class="dropdown-item" @click="handleProfileClick">
                <i class="fas fa-user"></i>
                <span>个人中心</span>
              </div>
              <div class="dropdown-item" @click="handleSettingsClick">
                <i class="fas fa-cog"></i>
                <span>设置</span>
              </div>
              <div class="dropdown-divider"></div>
              <div class="dropdown-item" @click="handleLogoutClick">
                <i class="fas fa-sign-out-alt"></i>
                <span>退出登录</span>
              </div>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 移动端菜单按钮 -->
      <div v-if="isMobile" class="mobile-menu-btn" @click="toggleMobileMenu">
        <i class="fas fa-bars"></i>
      </div>
    </div>
    
    <!-- 移动端搜索框 -->
    <div v-if="showMobileSearch" class="mobile-search-container">
      <div class="mobile-search-input">
        <i class="fas fa-search search-icon"></i>
        <input 
          type="text" 
          placeholder="搜索课程、资源..." 
          v-model="searchQuery"
          @keyup.enter="handleSearchSubmit"
        />
        <button class="search-clear-btn" @click="clearSearch">
          <i class="fas fa-times"></i>
        </button>
      </div>
      <button class="search-cancel-btn" @click="hideMobileSearch">取消</button>
    </div>
  </header>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

const emit = defineEmits(['toggleMobileMenu'])

// 响应式数据
const activeNav = ref('home') // 默认首页
const showUserMenu = ref(false)
const notificationCount = ref(3)
const searchQuery = ref('')
const showMobileSearch = ref(false)
const windowWidth = ref(window.innerWidth)

// 用户数据
const user = ref({
  name: '张教授',
  role: '教师账号',
  avatar: 'https://randomuser.me/api/portraits/men/32.jpg'
})

// 导航数据 - 更新href为实际路由路径
const navItems = ref([
  { id: 'home', label: '首页', icon: 'fas fa-home', href: '/', badge: null },
  { id: 'courses', label: '课程中心', icon: 'fas fa-book-open', href: '/course-center', badge: 12 },
  { id: 'practice', label: '仿真实训', icon: 'fas fa-laptop-code', href: '/practice-center', badge: null },
  { id: 'learning', label: '我的学习', icon: 'fas fa-graduation-cap', href: '/learning-center', badge: 3 },
  
])

// 计算属性
const isMobile = computed(() => windowWidth.value <= 768)

// 根据路由设置当前激活的导航项
const setActiveNavByRoute = () => {
  const path = route.path
  
  // 使用更精确的匹配逻辑
  console.log('路由变化:', path) // 调试用
  
  // 根据路径匹配对应的导航项
  if (path === '/' || path === '/home') {
    activeNav.value = 'home'
  } else if (path.startsWith('/course') || path.includes('course')) {
    activeNav.value = 'courses'
  } else if (path.startsWith('/practice') || path.includes('practice')) {
    activeNav.value = 'practice'
  } else if (path.startsWith('/learning') || path.includes('learning')) {
    activeNav.value = 'learning'
  } else {
    // 如果没有匹配到，尝试从navItems中查找
    const matchedItem = navItems.value.find(item => 
      item.href !== '#' && path.startsWith(item.href.replace('/#', ''))
    )
    if (matchedItem) {
      activeNav.value = matchedItem.id
    }
  }
  console.log('设置 activeNav:', activeNav.value) // 调试用
}

// 监听路由变化
watch(
  () => route.path,
  () => {
    setActiveNavByRoute()
  }
)

// 生命周期钩子
onMounted(() => {
  window.addEventListener('resize', handleResize)
  // 初始化时根据当前路由设置activeNav
  setActiveNavByRoute()
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
})

// 方法
const handleResize = () => {
  windowWidth.value = window.innerWidth
}

const handleLogoClick = () => {
  activeNav.value = 'home'
  router.push('/')
}

const handleNavClick = (item) => {
  // 设置当前激活的导航项
  activeNav.value = item.id
  
  if (item.href.startsWith('/')) {
    // 使用路由跳转
    router.push(item.href)
  } else {
    // 其他链接使用alert
    alert(`跳转到: ${item.label}`)
  }
}

const handleSearchClick = () => {
  if (isMobile.value) {
    showMobileSearch.value = true
  } else {
    alert('搜索功能')
  }
}

const handleSearchSubmit = () => {
  if (searchQuery.value.trim()) {
    alert(`搜索: ${searchQuery.value}`)
  }
}

const clearSearch = () => {
  searchQuery.value = ''
}

const hideMobileSearch = () => {
  showMobileSearch.value = false
  searchQuery.value = ''
}

const handleNotificationClick = () => {
  alert('查看通知')
  notificationCount.value = 0
}

const toggleUserMenu = () => {
  showUserMenu.value = !showUserMenu.value
}

const handleProfileClick = () => {
  alert('个人中心')
  showUserMenu.value = false
}

const handleSettingsClick = () => {
  alert('设置')
  showUserMenu.value = false
}

const handleLogoutClick = () => {
  alert('退出登录')
  showUserMenu.value = false
}

const toggleMobileMenu = () => {
  emit('toggleMobileMenu')
}
</script>

<style scoped>
/* Header样式 - 保持不变 */
.header {
  background-color: white;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  position: sticky;
  top: 0;
  z-index: 1000;
  transition: all 0.3s ease;
}

.header-container {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 70px;
  padding: 0 24px;
  max-width: 1400px;
  margin: 0 auto;
}

/* Logo区域 */
.logo-section {
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
  transition: transform 0.2s;
}

.logo-section:hover {
  transform: translateY(-1px);
}

.logo-icon {
  width: 42px;
  height: 42px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 20px;
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.3);
}

.logo-text {
  display: flex;
  flex-direction: column;
}

.logo-title {
  font-size: 22px;
  font-weight: 700;
  color: #1e293b;
  margin: 0;
  line-height: 1.2;
}

.logo-subtitle {
  font-size: 12px;
  color: #64748b;
  margin: 0;
  letter-spacing: 0.5px;
}

/* 导航区域 */
.nav-section {
  flex: 1;
  margin: 0 40px;
}

.nav-items {
  display: flex;
  justify-content: center;
  gap: 8px;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 16px;
  border-radius: 8px;
  color: #475569;
  font-weight: 500;
  font-size: 14px;
  text-decoration: none;
  transition: all 0.2s ease;
  position: relative;
}

.nav-item:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
  transform: translateY(-1px);
}

.nav-item-active {
  background-color: #eff6ff;
  color: #3b82f6;
  font-weight: 600;
}

.nav-item-active::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 50%;
  transform: translateX(-50%);
  width: 20px;
  height: 3px;
  background-color: #3b82f6;
  border-radius: 3px;
}

.nav-icon {
  font-size: 16px;
}

.nav-label {
  white-space: nowrap;
}

.nav-badge {
  position: absolute;
  top: -6px;
  right: -6px;
  background-color: #ef4444;
  color: white;
  font-size: 11px;
  font-weight: 600;
  min-width: 18px;
  height: 18px;
  border-radius: 9px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 4px;
}

/* 用户操作区域 */
.user-section {
  display: flex;
  align-items: center;
}

.user-actions {
  display: flex;
  align-items: center;
  gap: 16px;
}

.action-btn {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  border: none;
  background: none;
  color: #64748b;
  font-size: 18px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
}

.action-btn:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
  transform: scale(1.05);
}

.notification-btn {
  position: relative;
}

.notification-count {
  position: absolute;
  top: -4px;
  right: -4px;
  background-color: #ef4444;
  color: white;
  font-size: 10px;
  font-weight: 600;
  min-width: 16px;
  height: 16px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.user-menu {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 6px 12px;
  border-radius: 20px;
  cursor: pointer;
  transition: all 0.2s ease;
  position: relative;
}

.user-menu:hover {
  background-color: #f1f5f9;
}

.user-avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  overflow: hidden;
  border: 2px solid #e2e8f0;
}

.user-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.user-info {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

.user-name {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  line-height: 1.2;
}

.user-role {
  font-size: 11px;
  color: #64748b;
  line-height: 1.2;
}

.user-dropdown-icon {
  font-size: 12px;
  color: #94a3b8;
  transition: transform 0.2s;
}

.user-menu:hover .user-dropdown-icon {
  transform: rotate(180deg);
}

.user-dropdown-menu {
  position: absolute;
  top: calc(100% + 8px);
  right: 0;
  width: 200px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
  border: 1px solid #e2e8f0;
  z-index: 100;
  overflow: hidden;
}

.dropdown-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  color: #475569;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.dropdown-item:hover {
  background-color: #f8fafc;
  color: #3b82f6;
}

.dropdown-item i {
  width: 16px;
  text-align: center;
}

.dropdown-divider {
  height: 1px;
  background-color: #e2e8f0;
  margin: 4px 0;
}

/* 移动端菜单按钮 */
.mobile-menu-btn {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  border: none;
  background: none;
  color: #475569;
  font-size: 20px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
}

.mobile-menu-btn:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
}

/* 移动端搜索框 */
.mobile-search-container {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 24px;
  background-color: white;
  border-top: 1px solid #e2e8f0;
}

.mobile-search-input {
  flex: 1;
  position: relative;
  display: flex;
  align-items: center;
}

.mobile-search-input input {
  width: 100%;
  padding: 12px 16px 12px 40px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  font-size: 14px;
  color: #1e293b;
  background-color: #f8fafc;
  transition: all 0.2s ease;
}

.mobile-search-input input:focus {
  outline: none;
  border-color: #3b82f6;
  background-color: white;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.search-icon {
  position: absolute;
  left: 12px;
  color: #94a3b8;
  font-size: 16px;
}

.search-clear-btn {
  position: absolute;
  right: 12px;
  background: none;
  border: none;
  color: #94a3b8;
  font-size: 14px;
  cursor: pointer;
  padding: 4px;
  border-radius: 4px;
  transition: all 0.2s ease;
}

.search-clear-btn:hover {
  background-color: #f1f5f9;
  color: #64748b;
}

.search-cancel-btn {
  padding: 10px 16px;
  border: none;
  background: none;
  color: #64748b;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  border-radius: 6px;
  transition: all 0.2s ease;
}

.search-cancel-btn:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .header-container {
    padding: 0 20px;
  }
  
  .nav-section {
    margin: 0 20px;
  }
  
  .nav-item {
    padding: 10px 12px;
  }
}

@media (max-width: 992px) {
  .nav-section {
    margin: 0 10px;
  }
  
  .nav-label {
    font-size: 13px;
  }
  
  .nav-item {
    padding: 10px;
    gap: 6px;
  }
}

@media (max-width: 768px) {
  .header-container {
    padding: 0 16px;
    height: 60px;
  }
  
  .nav-section,
  .user-section {
    display: none;
  }
  
  .logo-title {
    font-size: 18px;
  }
  
  .logo-icon {
    width: 36px;
    height: 36px;
    font-size: 18px;
  }
}
</style>