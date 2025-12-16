<!-- src/components/Teacher/MyCourse.vue -->
<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>我的课堂</span>
        <div class="section-controls">
          <el-select v-model="courseSort" size="small" placeholder="排序">
            <el-option label="最新" value="latest" />
            <el-option label="最热" value="hottest" />
          </el-select>
        </div>
      </div>
    </template>
    <div class="course-grid">
      <el-card v-for="i in 6" :key="i" class="course-item">
        <div class="course-cover">
          <el-image :src="`https://picsum.photos/300/200?random=${i}`" fit="cover" />
        </div>
        <div class="course-info">
          <h4 class="course-title">AIGC基础课程 - 第{{ i }}期</h4>
          <div class="course-meta">
            <span class="course-students"><el-icon><User /></el-icon> {{ 100 + i * 20 }}人学习</span>
            <span class="course-score"><el-icon><Star /></el-icon> {{ (4.5 + i * 0.1).toFixed(1) }}</span>
          </div>
        </div>
      </el-card>
    </div>
  </el-card>
</template>

<script setup>
import { ref } from 'vue';
import { User, Star } from '@element-plus/icons-vue';

const courseSort = ref('latest');
</script>

<style scoped>
/* 复用原样式 */
</style>