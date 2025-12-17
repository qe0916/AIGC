<template>
  <div class="create-page">
    <!-- 步骤标题+说明（对应界面上方） -->
    <StepHeader :subject="currentSubject" />
    
  </div>
</template>

<script setup>
import { useRoute } from 'vue-router'
import StepHeader from '../../components/aigc/StepHeader.vue'

// 获取当前选中的学科（从路由参数）
const route = useRoute()
const currentSubject = route.params.subject
</script>