<template>
  <div class="tool-card" @click="$emit('click', $event)">
    <div class="tool-card-header">
      <div class="tool-icon">
        <slot name="icon">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M13 10V3L4 14h7v7l9-11h-7z"/>
          </svg>
        </slot>
      </div>
      <span v-if="tool.isNew" class="badge badge-new">NEW</span>
    </div>
    
    <h3 class="tool-card-title">{{ tool.name }}</h3>
    <p class="tool-card-description">{{ tool.description }}</p>
  </div>
</template>

<script>
export default {
  name: 'ToolCard',
  props: {
    tool: {
      type: Object,
      required: true
    }
  }
}
</script>

<style scoped>
/* 样式在components.css中定义 */
</style>