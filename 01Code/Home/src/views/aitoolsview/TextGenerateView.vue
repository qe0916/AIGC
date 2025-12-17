<template>
  <div class="tool-detail-page">
    <div class="container">
      <div class="page-header">
        <h1 class="page-title">文案生成</h1>
        <p class="page-subtitle">智能文案创作助手，支持多种写作场景</p>
      </div>
      
      <TextGenerate />
    </div>
  </div>
</template>

<script>
import TextGenerate from '../../components/aitools/tools/TextGenerate.vue'

export default {
  name: 'TextGenerateView',
  components: {
    TextGenerate
  }
}
</script>

<style scoped>
.tool-detail-page {
  padding: 2rem 0;
}

.page-header {
  margin-bottom: 2rem;
}

.page-title {
  font-size: 2rem;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 0.5rem;
}

.page-subtitle {
  font-size: 1rem;
  color: var(--text-secondary);
}
</style>

