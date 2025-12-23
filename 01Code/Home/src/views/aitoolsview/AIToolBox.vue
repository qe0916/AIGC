<template>
  <div class="flex flex-col min-h-screen">
    <!-- 添加导航栏 -->
    <Navbar @logout="handleLogout" />
    
    <!-- 为内容添加与导航栏等高的顶部间距 -->
    <div class="pt-16 flex-1">
      <div class="ai-toolbox">
        <div class="ai-toolbox-header">
          <div class="container">
            <h1 class="ai-toolbox-title">AI工具箱</h1>
            <p class="ai-toolbox-subtitle">集合多种AI工具，提升创作效率</p>
          </div>
        </div><br>
        
        <div class="container ai-toolbox-container">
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
    
    <!-- 添加页脚 -->
    <Footer />
  </div>
</template>

<script>
import Navbar from '@/components/layout/Navbar.vue'
import Footer from '@/components/layout/Footer.vue'
import AiToolboxSidebar from '@/components/aitools/AIToolBox/ToolSidebar.vue'
import AiToolboxToolCategory from '@/components/aitools/AIToolBox/ToolCategory.vue'
import { categories, recentTools, popularTools } from '@/utils/constants.js'

export default {
  name: 'AIToolBox',
  components: {
    Navbar,
    Footer,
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
    handleLogout() {
      console.log('退出登录，跳转到登录页面')
      this.$router.push('/auth')
    },
    handleCategoryChange(categoryId) {
      this.activeCategory = categoryId
    },
    handleToolClick(tool) {
      this.$router.push(`/ai-toolbox/${tool.route}`)
    }
  }
}
</script>

<style scoped>
/* 确保AI工具箱整体样式不被Tailwind覆盖 */
.ai-toolbox {
  min-height: 100vh;
  background-color: #f9fafb;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
}

.ai-toolbox-header {
  padding: 32px 0;
  background-color: white;
  border-bottom: 1px solid #e5e7eb;
}

.ai-toolbox-title {
  font-size: 32px;
  font-weight: 700;
  color: #111827;
  margin-bottom: 8px;
}

.ai-toolbox-subtitle {
  font-size: 16px;
  color: #6b7280;
}

.ai-toolbox-container {
  display: flex;
  padding: 32px 0;
  gap: 32px;
  max-width: 1280px;
  margin: 0 auto;
}

.ai-toolbox-sidebar {
  flex: 0 0 280px;
  min-width: 280px;
}

.ai-toolbox-content {
  flex: 1;
  min-width: 0; /* 防止内容溢出 */
}

/* 强制重置工具卡片布局 */
.ai-toolbox-content :deep(.ai-toolbox-category-grid) {
  display: grid !important;
  grid-template-columns: repeat(3, 1fr) !important;
  gap: 24px !important;
}

@media (max-width: 1024px) {
  .ai-toolbox-container {
    flex-direction: column;
  }
  
  .ai-toolbox-sidebar {
    width: 100%;
  }
  
  .ai-toolbox-content :deep(.ai-toolbox-category-grid) {
    grid-template-columns: repeat(2, 1fr) !important;
  }
}

@media (max-width: 640px) {
  .ai-toolbox-content :deep(.ai-toolbox-category-grid) {
    grid-template-columns: 1fr !important;
  }
}
</style>