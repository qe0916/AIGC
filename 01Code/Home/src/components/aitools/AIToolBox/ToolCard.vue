<template>
  <div class="ai-toolbox-tool-card" @click="$emit('click', $event)">
    <div class="ai-toolbox-tool-icon-container">
      <img 
        v-if="iconSrc" 
        :src="iconSrc" 
        :alt="tool.name"
        class="ai-toolbox-tool-icon"
      />
      <div v-else class="ai-toolbox-tool-icon ai-toolbox-tool-icon-default">
        <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <path d="M13 10V3L4 14h7v7l9-11h-7z"/>
        </svg>
      </div>
      <span v-if="tool.isNew" class="ai-toolbox-badge ai-toolbox-badge-new">NEW</span>
    </div>
    
    <h3 class="ai-toolbox-tool-title">{{ tool.name }}</h3>
    <p class="ai-toolbox-tool-description">{{ tool.description }}</p>
  </div>
</template>

<script>
import { toolIcons } from '@/utils/constants.js'

export default {
  name: 'AiToolboxToolCard',
  props: {
    tool: {
      type: Object,
      required: true
    }
  },
  computed: {
    iconSrc() {
      return toolIcons[this.tool.id]
    }
  }
}
</script>

<style scoped>
/* 简洁卡片样式 - 模仿第二张图片效果 */
.ai-toolbox-tool-card {
  background-color: white;
  border-radius: 12px;
  border: 1px solid #cbccce; /* 灰色边框 */
  padding: 24px 20px;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  flex-direction: column;
  align-items: center; /* 居中对齐 */
  text-align: center; /* 文字居中 */
  height: 100%;
  min-height: 220px;
  position: relative;
}

.ai-toolbox-tool-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
  border-color: #6366f1; /* 悬停时边框变蓝色 */
}

/* 图标容器 */
.ai-toolbox-tool-icon-container {
  position: relative;
  margin-bottom: 20px;
}

.ai-toolbox-tool-icon {
  width: 60px;
  height: 60px;
  object-fit: contain;
  border-radius: 12px;
  background-color: #f8fafc;
  padding: 12px;
  border: 1px solid #f1f5f9;
}

.ai-toolbox-tool-icon-default {
  display: flex;
  align-items: center;
  justify-content: center;
  color: #6366f1;
}

.ai-toolbox-tool-icon-default svg {
  width: 32px;
  height: 32px;
}

/* 标题样式 */
.ai-toolbox-tool-title {
  font-size: 16px;
  font-weight: 600;
  color: #1f2937;
  margin-bottom: 8px;
  line-height: 1.3;
}

/* 描述样式 */
.ai-toolbox-tool-description {
  font-size: 13px;
  color: #6b7280;
  line-height: 1.5;
  flex-grow: 1;
  display: flex;
  align-items: center;
  justify-content: center;
}
</style>