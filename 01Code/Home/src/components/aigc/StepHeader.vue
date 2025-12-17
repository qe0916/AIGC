<template>
  <!-- 仅保留标题+标签，删除说明区域 -->
  <div class="step-header">
    <div class="step-title">
      <h2>{{ currentStep.title }}</h2>
      <el-tag type="success">{{ currentStep.subject }}</el-tag>
    </div>
  </div>
</template>

<script setup>
import { defineProps } from 'vue'

// 接收父组件传递的学科、步骤参数（保留原有传参逻辑）
const props = defineProps({
  subject: {
    type: String,
    default: '服装设计'
  },
  step: {
    type: String,
    default: '灵感生成'
  }
})

const currentStep = {
  title: props.step,
  subject: props.subject
}
</script>

<style scoped>
.step-header {
  background-color: #282838;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 20px;
}
.step-title {
  display: flex;
  align-items: center;
  gap: 10px;
  /* 删掉说明后，取消标题的底部外边距，视觉更紧凑 */
  margin-bottom: 0;
}
.step-title h2 {
  margin: 0;
  font-size: 20px;
  color: #fff;
}
/* 移除所有和step-desc相关的样式（彻底清理） */
</style>