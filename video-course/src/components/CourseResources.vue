<template>
  <div class="course-resources">
    <div class="resources-header">
      <h2>课程资源</h2>
      <div class="resource-categories">
        <div class="category-tabs">
          <div class="tab-item">全部资源</div>
          <div class="tab-item">教材文档</div>
          <div class="tab-item">多媒体</div>
          <div class="tab-item">仿真软件</div>
          <div class="tab-item">试题资源</div>
        </div>
      </div>
    </div>

    <div class="resource-list">
      <div class="resource-item" v-for="resource in resources" :key="resource.id">
        <div class="resource-icon">
          <!-- 根据资源类型显示不同图标 -->
        </div>
        <div class="resource-info">
          <div class="resource-name">{{ resource.name }}</div>
          <div class="resource-meta">
            <span class="resource-type">{{ resource.type }}</span>
            <span class="resource-size">{{ resource.size }}</span>
            <span class="resource-time">{{ resource.time }}</span>
          </div>
        </div>
        <div class="resource-actions">
          <div class="action-btn">预览</div>
          <div class="action-btn">下载</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { Resource } from '@/types/resource'
defineProps<{ resources: Resource[] }>()
</script>
