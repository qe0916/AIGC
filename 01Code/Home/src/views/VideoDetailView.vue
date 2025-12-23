<!-- src/views/VideoDetailView.vue -->
<template>
  <div class="video-detail-view">
    <Navbar />
    <div class="pt-16">
      <VideoDetail />
    </div>
  </div>
</template>

<script setup>
import Navbar from '@/components/layout/Navbar.vue'
import VideoDetail from '@/components/home/VideoDetail.vue'
</script>

<style scoped>
.video-detail-view {
  min-height: 100vh;
}
</style>