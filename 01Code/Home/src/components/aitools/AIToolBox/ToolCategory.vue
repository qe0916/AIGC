<template>
  <div class="tool-category-section">
    <h2 class="tool-category-title">
      {{ category.title }}
    </h2>
    <div class="tools-grid">
      <ToolCard
        v-for="tool in category.tools"
        :key="tool.id"
        :tool="tool"
        @click="$emit('tool-click', tool)"
      />
    </div>
  </div>
</template>

<script>
import ToolCard from './ToolCard.vue'

export default {
  name: 'ToolCategory',
  components: {
    ToolCard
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
/* 样式在ai-tools.css中定义 */
</style>