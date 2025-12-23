<!-- src/views/VideoDetailView.vue -->
<template>
  <div class="model-detail-view">
    <Navbar />
    <div class="pt-16">
      <ModelDetail />
    </div>
  </div>
</template>

<script setup>
import Navbar from '@/components/layout/Navbar.vue'
import ModelDetail from '@/components/home/ModelDetail.vue'
</script>

<style scoped>
.model-detail-view {
  min-height: 100vh;
}
</style>