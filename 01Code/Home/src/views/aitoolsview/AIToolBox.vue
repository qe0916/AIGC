<template>
  <div class="ai-toolbox-root">
    <div class="ai-toolbox">
      <div class="ai-toolbox-header">
        <div class="ai-toolbox-container">
          <h1 class="ai-toolbox-title">AI工具箱</h1><br>
          <p class="ai-toolbox-subtitle">集合多种AI工具，提升创作效率</p>
        </div>
      </div><br>
      
      <div class="ai-toolbox-container ai-toolbox-inner">
        <div class="ai-toolbox-sidebar">
          <AiToolboxSidebar
            :categories="categories"
            :recent-tools="recentTools"
            :popular-tools="popularTools"
            :active-category="activeCategory"
            @category-change="handleCategoryChange"
            @tool-click="handleToolClick"
          />
        </div>
        
        <div class="ai-toolbox-content">
          <AiToolboxToolCategory
            v-for="category in filteredCategories"
            :key="category.id"
            :category="category"
            @tool-click="handleToolClick"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import AiToolboxSidebar from '@/components/aitools/AIToolBox/ToolSidebar.vue'
import AiToolboxToolCategory from '@/components/aitools/AIToolBox/ToolCategory.vue'
import { categories, recentTools, popularTools } from '@/utils/constants.js'

export default {
  name: 'AIToolBox',
  components: {
    AiToolboxSidebar,
    AiToolboxToolCategory
  },
  data() {
    return {
      categories: categories.map(cat => ({
        id: cat.id,
        name: cat.name
      })),
      recentTools: recentTools,
      popularTools: popularTools,
      activeCategory: 'basic'
    }
  },
  computed: {
    filteredCategories() {
      if (this.activeCategory === 'all') {
        return categories
      }
      return categories.filter(cat => cat.id === this.activeCategory)
    }
  },
  methods: {
    handleCategoryChange(categoryId) {
      this.activeCategory = categoryId
    },
    handleToolClick(tool) {
      this.$router.push(`/ai-toolbox/${tool.route}`)
    }
  },
  mounted() {
    // 为body添加类名，限制样式影响范围
    document.body.classList.add('ai-toolbox-page')
  },
  beforeUnmount() {
    // 移除类名，避免影响其他页面
    document.body.classList.remove('ai-toolbox-page')
  }
}
</script>

<style scoped>
/* 样式已在外部的CSS文件中定义 */
</style>