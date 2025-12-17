<template>
  <div class="ai-toolbox-tool-card" @click="$emit('click', $event)">
    <div class="ai-toolbox-tool-card-header">
      <div class="ai-toolbox-tool-icon">
        <slot name="icon">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M13 10V3L4 14h7v7l9-11h-7z"/>
          </svg>
        </slot>
      </div>
      <span v-if="tool.isNew" class="ai-toolbox-badge ai-toolbox-badge-new">NEW</span>
    </div>
    
    <h3 class="ai-toolbox-tool-card-title">{{ tool.name }}</h3>
    <p class="ai-toolbox-tool-card-description">{{ tool.description }}</p>
  </div>
</template>

<script>
export default {
  name: 'AiToolboxToolCard',
  props: {
    tool: {
      type: Object,
      required: true
    }
  }
}
</script>

<style scoped>
/* 样式在components.css中定义，这里可以添加一些特定样式 */
.ai-toolbox-tool-card {
  cursor: pointer;
  transition: all 0.2s ease-in-out;
}

.ai-toolbox-tool-card:hover {
  transform: translateY(-4px);
}
</style>