<!-- src/components/layout/MobileMenu.vue - 完整更新 -->
<template>
  <div>
    <!-- 菜单遮罩层 -->
    <div 
      class="overlay" 
      :class="{ active: isOpen }"
      @click="closeMenu"
    ></div>
    
    <!-- 移动端菜单 -->
    <div class="mobile-menu" :class="{ active: isOpen }">
      <div class="mobile-menu-header">
        <div class="logo">
          <div class="logo-icon">
            <i class="fas fa-robot"></i>
          </div>
          <div class="logo-text">
            <h1>仿真课程平台</h1>
          </div>
        </div>
        <div class="mobile-menu-close" @click="closeMenu">
          <i class="fas fa-times"></i>
        </div>
      </div>
      
      <nav class="mobile-nav">
        <a 
          v-for="item in navItems" 
          :key="item.label"
          href="#" 
          :class="{ active: activeNav === item.id }"
          @click.prevent="handleNavClick(item)"
        >
          {{ item.label }}
        </a>
      </nav>
      
      <div class="mobile-user-info">
        <div class="user-avatar">
          <img :src="userAvatar" alt="用户头像">
        </div>
        <div class="user-info">
          <div class="user-name">{{ userName }}</div>
          <div class="user-role">{{ userRole }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, defineProps, defineEmits, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const props = defineProps({
  isOpen: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['close', 'nav-click'])

const router = useRouter()
const route = useRoute()

// 响应式数据
const activeNav = ref('home')
const userName = ref('张教授')
const userRole = ref('教师账号')
const userAvatar = ref('https://randomuser.me/api/portraits/men/32.jpg')

// 导航项数据 - 添加id和href属性
const navItems = ref([
  { id: 'home', label: '首页', href: '/' },
  { id: 'courses', label: '课程中心', href: '/course-center' },
  { id: 'practice', label: '仿真实训', href: '/practice-center' },
  { id: 'learning', label: '我的学习', href: '/learning-center' },
  { id: 'teaching', label: '教学管理', href: '#' },
  { id: 'resources', label: '资源库', href: '#' },
])

// 根据路由设置当前激活的导航项
const setActiveNavByRoute = () => {
  const path = route.path
  
  if (path === '/' || path === '/home') {
    activeNav.value = 'home'
  } else if (path.startsWith('/course')) {
    activeNav.value = 'courses'
  } else if (path.startsWith('/practice')) {
    activeNav.value = 'practice' // 添加仿真实训的路由识别
  } else {
    // 如果没有匹配到，尝试从navItems中查找
    const matchedItem = navItems.value.find(item => 
      item.href !== '#' && path.startsWith(item.href)
    )
    if (matchedItem) {
      activeNav.value = matchedItem.id
    }
  }
}

// 监听路由变化
watch(
  () => route.path,
  () => {
    setActiveNavByRoute()
  }
)

// 初始化时根据当前路由设置activeNav
onMounted(() => {
  setActiveNavByRoute()
})

// 方法
const closeMenu = () => {
  emit('close')
}

const handleNavClick = (item) => {
  activeNav.value = item.id
  emit('nav-click', item)
  
  // 如果有有效的href，则进行路由跳转
  if (item.href.startsWith('/')) {
    router.push(item.href)
  } else {
    // 其他链接使用alert
    alert(`跳转到: ${item.label}`)
  }
  
  closeMenu()
}
</script>

<style scoped>
/* 移动菜单样式 */
.mobile-menu {
  position: fixed;
  top: 0;
  right: -300px;
  width: 300px;
  height: 100%;
  background-color: white;
  box-shadow: -5px 0 15px rgba(0, 0, 0, 0.1);
  z-index: 1000;
  transition: right 0.3s ease;
  padding: 30px 20px;
  overflow-y: auto;
}

.mobile-menu.active {
  right: 0;
}

.mobile-menu-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.mobile-menu-close {
  font-size: 24px;
  color: #64748b;
  cursor: pointer;
}

.mobile-nav {
  display: flex;
  flex-direction: column;
  gap: 15px;
  margin-bottom: 30px;
}

.mobile-nav a {
  padding: 12px 15px;
  border-radius: 8px;
  font-weight: 500;
  color: #475569;
  text-decoration: none;
  cursor: pointer;
  transition: all 0.2s ease;
}

.mobile-nav a:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
}

.mobile-nav a.active {
  background-color: #eff6ff;
  color: #3b82f6;
  font-weight: 600;
}

.mobile-user-info {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 20px 0;
  border-top: 1px solid #e2e8f0;
  margin-top: 20px;
}

.overlay {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  z-index: 999;
  display: none;
}

.overlay.active {
  display: block;
}

/* 复用Header中的样式 */
.logo {
  display: flex;
  align-items: center;
  gap: 12px;
}

.logo-icon {
  width: 40px;
  height: 40px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 20px;
}

.logo-text h1 {
  font-size: 18px;
  font-weight: 700;
  color: #1e293b;
}

.user-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background-color: #e2e8f0;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  border: 2px solid #f1f5f9;
}

.user-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.user-info {
  display: flex;
  flex-direction: column;
}

.user-name {
  font-weight: 600;
  color: #1e293b;
}

.user-role {
  font-size: 12px;
  color: #64748b;
}
</style>