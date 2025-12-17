<template>
  <div class="course-basic-info">
    <div class="course-cover-section">
      <!-- 课程封面 -->
      <div class="course-cover">
        <img :src="course.cover" alt="课程封面" width="500" height="228" />
      </div>

      <div class="course-basic-details">
        <!-- 课程标题和分类 -->
        <div class="course-title-section">
          <h1 class="course-title">{{ course.title }}</h1>
          <div class="course-category">{{ course.category }}</div>
        </div>

        <!-- 负责人 -->
        <div class="course-instructor">
          <span class="label">负责人：</span>
          <span class="value">{{ course.instructor }}</span>
        </div>

        <!-- 基本信息行 -->
        <div class="basic-info-row">
          <div class="info-item">
            <span class="label">开课学期：</span>
            <span class="value">{{ course.semester }}</span>
          </div>
          <div class="info-item">
            <span class="label">学分：</span>
            <span class="value">{{ course.credits }}</span>
          </div>
          <div class="info-item">
            <span class="label">学时：</span>
            <span class="value">{{ course.hours }}</span>
          </div>
        </div>

      </div>
    </div>
    <!-- 介绍视频 -->
    <div class="intro-video">
      <div class="video-player">
        <!-- 视频播放器占位 -->
        <div class="video-placeholder">课程介绍视频</div>
        <video controls width="100%">
          <source src="" type="video/mp4">
          您的浏览器不支持 video 标签。
        </video>
      </div>
    </div>
    <!-- 统计数据 -->
    <div class="course-statistics">
      <div class="stats-grid">
        <div class="stat-item">
          <div class="stat-label">点赞量:</div>
          <div class="stat-value">{{ course.likes }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">收藏量:</div>
          <div class="stat-value">{{ course.collections }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">累计浏览量:</div>
          <div class="stat-value">{{ course.views }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">累计选课人数:</div>
          <div class="stat-value">{{ course.enrollments }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">累计互动次数:</div>
          <div class="stat-value">{{ course.interactions }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">能力目标数量:</div>
          <div class="stat-value">{{ course.objectives }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">问题数量:</div>
          <div class="stat-value">{{ course.questions }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">知识点数量:</div>
          <div class="stat-value">{{ course.knowledgePoints }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">教学资源数量:</div>
          <div class="stat-value">{{ course.resources }}</div>
        </div>
      </div>
    </div>
  </div>
</template>


<script setup lang="ts">

import type { Course } from '@/types/course'

defineProps<{ course: Course }>()

</script>

<style scoped>
/* 外层 flex：左图右文 */
.course-cover-section {
  display: flex;
  gap: 32px;              /* 左右间距，可自行调整 */
  align-items: flex-start;/* 顶部对齐 */
}

/* 左侧图片：整体下移 300 px */
.course-cover {
  margin-top: 30px;
  flex-shrink: 0;         /* 防止图片被压缩 */
}

/* 右侧文字：占满剩余宽度 */
.course-basic-details {
  flex: 1;
}
.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;   /* 按需调整间距 */
}
.stat-item {
  display: flex;
  align-items: center;
  gap: 4px;   /* 文字和数值之间的间距 */
}
</style>
