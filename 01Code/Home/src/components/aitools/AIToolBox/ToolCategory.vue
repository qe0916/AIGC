<template>
  <div class="ai-toolbox-category-section">
    <h2 class="ai-toolbox-category-title">
      {{ category.name || category.title }}
    </h2>
    <div class="ai-toolbox-category-grid">
      <AiToolboxToolCard
        v-for="tool in category.tools"
        :key="tool.id"
        :tool="tool"
        @click="$emit('tool-click', tool)"
      />
    </div>
  </div>
</template>

<script>
import AiToolboxToolCard from './ToolCard.vue'

export default {
  name: 'AiToolboxToolCategory',
  components: {
    AiToolboxToolCard
  },
  props: {
    category: {
      type: Object,
      required: true
    }
  }
}
</script>

<style scoped>
/* 分类区域样式 */
.ai-toolbox-category-section {
  margin-bottom: 40px;
}

/* 分类标题 */
.ai-toolbox-category-title {
  font-size: 20px;
  font-weight: 600;
  color: #111827;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 2px solid #f3f4f6;
  position: relative;
}

.ai-toolbox-category-title::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 80px;
  height: 2px;
  background-color: #6366f1;
}

/* 网格布局 - 一行3个卡片 */
.ai-toolbox-category-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 24px;
}

/* 响应式调整 */
@media (max-width: 1024px) {
  .ai-toolbox-category-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 640px) {
  .ai-toolbox-category-grid {
    grid-template-columns: 1fr;
  }
}
</style>