<<<<<<< HEAD
<!-- HomeView.vue -->
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
<template>
  <div class="flex flex-col min-h-screen">
    <Navbar />
    <!-- 为内容添加与导航栏等高的顶部间距，避免被导航栏遮挡 -->
    <div class="pt-16">
      <Banner />
      <QuickEntry />
<<<<<<< HEAD
      <!-- 注意：这里不需要传递 initial-tab 了，因为 AcademyAndVisionTabs 会自己处理 -->
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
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
<<<<<<< HEAD
</script>
=======
</script>

<style scoped>
</style>
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
