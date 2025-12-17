<!-- src/App.vue -->
<template>
  <div class="app">
    <!-- Header组件 -->
    <Header @toggle-mobile-menu="openMobileMenu" />
    
    <!-- 路由视图 -->
    <router-view :is-mobile-menu-open="isMobileMenuOpen" @close-mobile-menu="closeMobileMenu" />
    
    <!-- Footer组件 -->
    <Footer />
  </div>
</template>

<script setup>
import { ref } from 'vue'
import Header from '@/components/layout/Header.vue'
import Footer from '@/components/layout/Footer.vue'

// 响应式数据
const isMobileMenuOpen = ref(false)

// 方法
const openMobileMenu = () => {
  isMobileMenuOpen.value = true
  document.body.style.overflow = 'hidden'
}

const closeMobileMenu = () => {
  isMobileMenuOpen.value = false
  document.body.style.overflow = 'auto'
}
</script>

<style>
/* 全局样式重置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: 'Segoe UI', 'Microsoft YaHei', sans-serif;
}

body {
  background-color: #f8fafc;
  color: #333;
  line-height: 1.6;
}

.app {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
}

a {
  text-decoration: none;
  color: inherit;
}

/* 导入Font Awesome */
@import '@fortawesome/fontawesome-free/css/all.min.css';
</style>