<!-- src/views/ModelDetailView.vue -->
<template>
  <div class="three-d-model-detail-view">
    <Navbar />
    <div class="pt-16">
      <ThreeDModelDetail />
    </div>
  </div>
</template>

<script setup>
import Navbar from '@/components/layout/Navbar.vue'
import ThreeDModelDetail from '@/components/home/ThreeDModelDetail.vue'
</script>

<style scoped>
.model-detail-view {
  min-height: 100vh;
}
</style>