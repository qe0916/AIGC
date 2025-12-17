<template>
  <div class="manager-container">
    <ManagerHeader />
    <div class="manager-content">
      <ManagerSidebar />
      <ManagerMain />
    </div>
  </div>
</template>

<script setup>
import ManagerHeader from '@/components/ManagerHeader.vue'
import ManagerSidebar from '@/components/ManagerSidebar.vue'
import ManagerMain from '@/components/ManagerMain.vue'
</script>

<style scoped>
.manager-container {
  min-height: 100vh;
  background-color: #f5f7fa;
}

.manager-content {
  display: flex;
  height: calc(100vh - 64px); /* 减去头部高度 */
}
</style>