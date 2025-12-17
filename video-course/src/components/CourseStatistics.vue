<template>
  <div class="course-statistics">
    <div class="stats-tabs">
      <div class="tab-header">
        <div class="tab-item" :class="{ active: activeTab === 'overview' }">
          课程运行概览
        </div>
        <div class="tab-item" :class="{ active: activeTab === 'knowledge' }">
          知识点掌握度
        </div>
        <div class="tab-item" :class="{ active: activeTab === 'analysis' }">
          学情分析
        </div>
        <div class="tab-item" :class="{ active: activeTab === 'ai' }">
          AI互动监控
        </div>
      </div>
    </div>

    <div class="stats-content">
      <!-- 概览数据卡片 -->
      <div class="overview-cards">
        <div class="stat-card">
          <div class="card-title">课程基本数据</div>
          <div class="card-content">
            <div class="data-item">
              <span class="label">开课时间：</span>
              <span class="value">{{ basicData.startTime }}</span>
            </div>
            <div class="data-item">
              <span class="label">课程时长：</span>
              <span class="value">{{ basicData.duration }}</span>
            </div>
            <!-- 更多数据项 -->
          </div>
        </div>

        <div class="stat-card">
          <div class="card-title">课程建设数据</div>
          <div class="card-content">
            <!-- 建设数据内容 -->
          </div>
        </div>

        <div class="stat-card">
          <div class="card-title">课程运行数据</div>
          <div class="card-content">
            <!-- 运行数据内容 -->
          </div>
        </div>
      </div>

      <!-- 图表区域 -->
      <div class="charts-section">
        <div class="chart-container">
          <div class="chart-title">图谱学习次数统计</div>
          <div class="chart-placeholder">图表区域</div>
        </div>

        <div class="chart-container">
          <div class="chart-title">教学互动次数统计</div>
          <div class="chart-placeholder">图表区域</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { BasicData } from '@/types/basicdata'
defineProps<{ activeTab: string, basicData: BasicData }>()
</script>
