<template>
  <div class="assignments-exams">
    <div class="tabs-section">
      <div class="tab-header">
        <div class="tab-item" :class="{ active: activeTab === 'assignments' }">
          作业任务
        </div>
        <div class="tab-item" :class="{ active: activeTab === 'exams' }">
          考试任务
        </div>
      </div>
    </div>

    <div class="tasks-list">
      <div class="task-item" v-for="task in tasks" :key="task.id">
        <div class="task-info">
          <div class="task-title">{{ task.title }}</div>
          <div class="task-meta">
            <span class="task-type">{{ task.type }}</span>
            <span class="task-deadline">截止时间：{{ task.deadline }}</span>
            <span class="task-status">状态：{{ task.status }}</span>
          </div>
        </div>

        <div class="task-progress">
          <div class="progress-info">
            <div class="progress-text">完成情况：{{ task.completion }}</div>
            <div class="progress-score">成绩：{{ task.score }}</div>
          </div>
        </div>

        <div class="task-actions">
          <div class="action-btn">查看详情</div>
          <div class="action-btn">开始作业</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">

import type { Task } from '@/types/task'

defineProps<{ activeTab: string, tasks: Task[] }>()

</script>
