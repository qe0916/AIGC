<template>
  <aside class="manager-sidebar">
    <div class="sidebar-section">
      <h3 class="section-title">用户管理</h3>
      <ul class="sidebar-menu">
        <li v-for="item in userManagementItems" :key="item.id">
          <button class="menu-item" @click="navigateTo(item.route)">
            <span class="menu-icon">{{ item.icon }}</span>
            <span class="menu-text">{{ item.text }}</span>
          </button>
        </li>
      </ul>
    </div>
    
    <div class="sidebar-section">
      <h3 class="section-title">资源管理</h3>
      <ul class="sidebar-menu">
        <li v-for="item in resourceManagementItems" :key="item.id">
          <button class="menu-item" @click="navigateTo(item.route)">
            <span class="menu-icon">{{ item.icon }}</span>
            <span class="menu-text">{{ item.text }}</span>
          </button>
        </li>
      </ul>
    </div>
    
    <div class="sidebar-section">
      <h3 class="section-title">通知管理</h3>
      <ul class="sidebar-menu">
        <li v-for="item in notificationManagementItems" :key="item.id">
          <button class="menu-item" @click="navigateTo(item.route)">
            <span class="menu-icon">{{ item.icon }}</span>
            <span class="menu-text">{{ item.text }}</span>
          </button>
        </li>
      </ul>
    </div>
  </aside>
</template>

<script setup>
import { ref } from 'vue'

// 用户管理菜单项
const userManagementItems = ref([
  { id: 1, text: '用户信息管理', icon: '👥', route: '/user/info' },
  { id: 2, text: '学生信息管理', icon: '🎓', route: '/student/manage' },
  { id: 3, text: '教师信息管理', icon: '👨‍🏫', route: '/teacher/manage' },
  { id: 4, text: 'AI助手管理', icon: '🤖', route: '/ai/manage' }
])

// 资源管理菜单项
const resourceManagementItems = ref([
  { id: 5, text: '数据专业管理', icon: '📊', route: '/data/major' },
  { id: 6, text: '知识库管理', icon: '📚', route: '/knowledge/base' },
  { id: 7, text: '课程路径管理', icon: '🗺️', route: '/course/path' },
  { id: 8, text: '课程信息管理', icon: '📖', route: '/course/info' }
])

// 通知管理菜单项
const notificationManagementItems = ref([
  { id: 9, text: '通知列表', icon: '📋', route: '/notification/list' },
  { id: 10, text: '话题管理', icon: '💬', route: '/topic/manage' },
  { id: 11, text: '评论管理', icon: '💭', route: '/comment/manage' }
])

const navigateTo = (route) => {
  // 路由跳转逻辑（暂时不做具体页面）
  console.log(`跳转到: ${route}`)
}
</script>

<style scoped>
.manager-sidebar {
  width: 240px;
  background-color: white;
  border-right: 1px solid #e4e7eb;
  padding: 20px 0;
  overflow-y: auto;
  height: 100%;
}

.sidebar-section {
  margin-bottom: 24px;
}

.section-title {
  font-size: 14px;
  font-weight: 600;
  color: #64748b;
  padding: 0 20px;
  margin-bottom: 12px;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.sidebar-menu {
  list-style: none;
  padding: 0;
  margin: 0;
}

.menu-item {
  width: 100%;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 20px;
  background: transparent;
  border: none;
  text-align: left;
  cursor: pointer;
  transition: all 0.2s ease;
  color: #475569;
}

.menu-item:hover {
  background-color: #f1f5f9;
  color: #334155;
}

.menu-item:hover .menu-icon {
  transform: scale(1.1);
}

.menu-icon {
  font-size: 18px;
  transition: transform 0.2s ease;
}

.menu-text {
  font-size: 14px;
  font-weight: 500;
}
</style>