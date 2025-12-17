<!-- src/views/MusicDetailView.vue -->
<template>
  <div class="music-detail-view min-h-screen bg-gray-50">
    <Navbar />
    <div class="pt-16">
      <MusicDetail />
    </div>
  </div>
</template>

<script setup>
import Navbar from '@/components/layout/Navbar.vue'
import MusicDetail from '@/components/home/MusicDetail.vue'
</script>

<style scoped>
.music-detail-view {
  min-height: 100vh;
}
</style>