<!-- src/components/Teacher/MyCreation.vue -->
<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>我的创作</span>
      </div>
    </template>
    <div class="publish-grid">
      <el-card v-for="i in 6" :key="i" class="publish-item">
        <div class="publish-cover">
          <el-image :src="`https://picsum.photos/200/200?random=${i+20}`" fit="cover" />
        </div>
        <div class="publish-info">
          <h5 class="publish-title">AIGC创作作品 - {{ i }}</h5>
          <div class="publish-stats">
            <span class="publish-likes"><el-icon><Star /></el-icon> {{ 50 + i * 10 }}</span>
            <span class="publish-comments"><el-icon><ChatDotRound /></el-icon> {{ 5 + i }}</span>
          </div>
        </div>
      </el-card>
    </div>
  </el-card>
</template>

<script setup>
import { ref } from 'vue';
import { Star, ChatDotRound } from '@element-plus/icons-vue';
</script>