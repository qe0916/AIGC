<template>
  <div class="teaching-interaction">
    <!-- 教师发布区域 -->
    <div class="teacher-section">
      <div class="section-header">
        <h3>教师讨论任务</h3>
      </div>
      <div class="discussion-tasks">
        <div class="task-item" v-for="task in teacherTasks" :key="task.id">
          <div class="task-title">{{ task.title }}</div>
          <div class="task-content">{{ task.content }}</div>
          <div class="task-meta">
            <span class="task-time">{{ task.time }}</span>
            <span class="task-participants">{{ task.participants }}人参与</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 学生提问区域 -->
    <div class="student-section">
      <div class="section-header">
        <h3>学生提问</h3>
        <div class="ask-question-btn">我要提问</div>
      </div>

      <div class="questions-list">
        <div class="question-item" v-for="question in questions" :key="question.id">
          <div class="question-header">
            <div class="question-author">{{ question.author }}</div>
            <div class="question-time">{{ question.time }}</div>
          </div>
          <div class="question-content">{{ question.content }}</div>
          <div class="question-actions">
            <div class="action-btn">回答</div>
            <div class="action-btn">点赞</div>
            <div class="action-btn">收藏</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { Task } from '@/types/task'
import type { Question } from '@/types/question'

defineProps<{ teacherTasks: Task[], questions: Question[] }>()
</script>
