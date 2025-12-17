<template>
  <div class="flex flex-col min-h-screen">
    <Navbar @logout="handleLogout" />
    <!-- 为内容添加与导航栏等高的顶部间距，避免被导航栏遮挡 -->
    <div class="pt-16">
      <Banner />
      <QuickEntry />
      <AcademyAndVisionTabs />
      <AiAssistant />     
    </div>
    <Footer></Footer>
  </div>
</template>

<script setup>
import Navbar from '@/components/layout/Navbar.vue'
import Banner from '@/components/layout/Banner.vue'
import QuickEntry from '@/components/home/QuickEntry.vue'
import AcademyAndVisionTabs from '@/components/home/AcademyAndVisionTabs.vue'
import AiAssistant from '@/components/layout/AiAssistant.vue'
import Footer from '@/components/layout/Footer.vue'
import { useRouter } from 'vue-router'

const router = useRouter()

// 处理退出登录
const handleLogout = () => {
  console.log('退出登录，跳转到登录页面')
  
  // 在实际应用中，这里应该清除登录状态（token等）
  // localStorage.removeItem('token')
  // localStorage.removeItem('userInfo')
  
  // 跳转到登录页面
  router.push('/auth')
}
</script>

<style scoped>
</style>