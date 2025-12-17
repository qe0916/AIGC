<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <StepHeader subject="服装设计" step="营销文案" />
      <div class="business-area">
        <el-button type="success" style="width:100%;">生成营销文案</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
</script>

<style scoped>
.simple-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
}
.main-content {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}
.business-area {
  margin-top: 20px;
  background-color: #282838;
  padding: 20px;
  border-radius: 8px;
}
</style>