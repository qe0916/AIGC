<!-- src/views/ImageDetailView.vue -->
<template>
  <div class="image-detail-view">
    <Navbar />
    <div class="pt-16">
      <ImageDetail />
    </div>
  </div>
</template>

<script setup>
import Navbar from '@/components/layout/Navbar.vue'
import ImageDetail from '@/components/home/ImageDetail.vue'
</script>

<style scoped>
.image-detail-view {
  min-height: 100vh;
}
</style>