<template>
  <div class="ai-toolbox">
    <div class="ai-toolbox-header">
      <div class="container">
        <h1 class="ai-toolbox-title">AI工具箱</h1>
        <p class="ai-toolbox-subtitle">集合多种AI工具，提升创作效率</p>
      </div>
    </div><br>
    
    <div class="container ai-toolbox-container">
      <div class="ai-toolbox-sidebar">
        <Sidebar
          :categories="categories"
          :recent-tools="recentTools"
          :popular-tools="popularTools"
          :active-category="activeCategory"
          @category-change="handleCategoryChange"
          @tool-click="handleToolClick"
        />
      </div>
      
      <div class="ai-toolbox-content">
        <ToolCategory
          v-for="category in filteredCategories"
          :key="category.id"
          :category="category"
          @tool-click="handleToolClick"
        />
      </div>
    </div>
  </div>
</template>

<script>
import Sidebar from '@/components/aitools/AIToolBox/ToolSidebar.vue'
import ToolCategory from '@/components/aitools/AIToolBox/ToolCategory.vue'
import { categories, recentTools, popularTools } from '@/utils/constants.js'

export default {
  name: 'AIToolBox',
  components: {
    Sidebar,
    ToolCategory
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
    // 初始化数据
  }
}
</script>

<style scoped>
/* 样式在ai-tools.css中定义 */
</style>