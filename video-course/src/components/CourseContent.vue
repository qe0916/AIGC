<template>
  <div class="course-content">
    <div class="content-header">
      <h2>课程内容</h2>
      <div class="learning-progress">
        <div class="progress-info">
          <span>学习进度：{{ learningProgress }}%</span>
        </div>
      </div>

    </div>

    <!-- 章节列表 -->
    <div class="chapter-list">
      <div class="chapter-item" v-for="chapter in chapters" :key="chapter.id">
        <div class="chapter-header">
          <div class="chapter-title">{{ chapter.title }}</div>
          <div class="chapter-status" :class="getStatusClass(chapter.status)">
            {{ getStatusText(chapter.status) }}
          </div>
        </div>

        <div class="lesson-list">
          <div class="lesson-item" v-for="lesson in chapter.lessons" :key="lesson.id">
            <div class="lesson-info">
              <div class="lesson-title">{{ lesson.title }}</div>
              <div class="lesson-meta">
                <span class="lesson-type">{{ lesson.type }}</span>
                <span class="lesson-duration">{{ lesson.duration }}</span>
                <span class="lesson-progress">{{ lesson.progress }}</span>
              </div>
            </div>

            <div class="lesson-actions">
              <div class="action-btn">播放</div>
              <div class="action-btn">笔记</div>
              <div class="action-btn">资源</div>
              <div class="action-btn">作业</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">

import type { Chapter } from '@/types/chapter'

defineProps<{
  learningProgress: number
  chapters: Chapter[]
  getStatusClass(status: string): string
  getStatusText(status: string): string
}>()

</script>
