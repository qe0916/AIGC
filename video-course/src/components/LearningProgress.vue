<template>
  <div class="learning-progress">
    <div class="progress-header">
      <h3>学习进度</h3>
    </div>

    <div class="progress-content">
      <div class="progress-circle">
        <!-- 圆形进度条 -->
        <div class="circle-container">
          <div class="progress-value">{{ overallProgress }}%</div>
          <div class="progress-label">总体进度</div>
        </div>
      </div>

      <div class="progress-details">
        <div class="detail-item">
          <span class="label">已学章节：</span>
          <span class="value">{{ completedChapters }}/{{ totalChapters }}</span>
        </div>
        <div class="detail-item">
          <span class="label">已学课时：</span>
          <span class="value">{{ completedLessons }}/{{ totalLessons }}</span>
        </div>
        <div class="detail-item">
          <span class="label">学习时长：</span>
          <span class="value">{{ learningTime }}</span>
        </div>
        <div class="detail-item">
          <span class="label">最近学习：</span>
          <span class="value">{{ lastStudyTime }}</span>
        </div>
      </div>
    </div>

    <div class="progress-analysis">
      <div class="analysis-btn">查看学情分析</div>
    </div>
  </div>
</template>

<script setup lang="ts">

defineProps<{
  overallProgress: number
  completedChapters: number
  totalChapters: number
  completedLessons: number
  totalLessons: number
  learningTime: number
  lastStudyTime: number
}>()
</script>
