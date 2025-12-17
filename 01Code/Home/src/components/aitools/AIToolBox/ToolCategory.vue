<template>
  <div class="ai-toolbox-tool-category-section">
    <h2 class="ai-toolbox-tool-category-title">
      {{ category.name || category.title }}
    </h2>
    <div class="ai-toolbox-tools-grid">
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
/* 样式在ai-tools.css中定义，这里可以添加一些特定样式 */
.ai-toolbox-tool-category-section {
  margin-bottom: 2.5rem;
}

.ai-toolbox-tool-category-title {
  font-size: 1.5rem;
  font-weight: 600;
  margin-bottom: 1.5rem;
  color: #111827;
}

.ai-toolbox-tools-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 1.5rem;
}
</style>