<template>
  <div class="related-courses">
    <div class="section-header">
      <h3>相关推荐</h3>
    </div>

    <div class="courses-list">
      <div class="course-card" v-for="course in relatedCourses" :key="course.id">
        <div class="course-cover">
          <img :src="course.cover" :alt="course.title" />
        </div>
        <div class="course-info">
          <div class="course-title">{{ course.title }}</div>
          <div class="course-category">{{ course.category }}</div>
          <div class="course-meta">
            <span class="meta-item">学时：{{ course.hours }}</span>
            <span class="meta-item">学分：{{ course.credits }}</span>
          </div>
          <div class="course-stats">
            <span class="stat-item">学习人数：{{ course.enrollments }}</span>
            <span class="stat-item">评分：{{ course.rating }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { Course } from '@/types/course'
defineProps<{ relatedCourses: Course[] }>()
</script>
