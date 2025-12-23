<template>
  <aside class="ai-toolbox-sidebar">
    <div class="ai-toolbox-sidebar-section">
      <h3 class="ai-toolbox-sidebar-title">工具分类</h3>
      <ul class="ai-toolbox-sidebar-menu">
        <li
          v-for="category in categories"
          :key="category.id"
          class="ai-toolbox-sidebar-item"
          :class="{ 'ai-toolbox-active': activeCategory === category.id }"
          @click="handleCategoryClick(category.id)"
        >
          <svg class="ai-toolbox-icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                  d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10"/>
          </svg>
          {{ category.name }}
        </li>
      </ul>
    </div>
    
    <div class="ai-toolbox-sidebar-section">
      <h3 class="ai-toolbox-sidebar-title">最近使用</h3>
      <ul class="ai-toolbox-sidebar-menu">
        <li
          v-for="tool in recentTools"
          :key="tool.id"
          class="ai-toolbox-sidebar-item"
          @click="handleToolClick(tool)"
        >
          <svg class="ai-toolbox-icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                  d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/>
          </svg>
          {{ tool.name }}
        </li>
      </ul>
    </div>
    
    <div class="ai-toolbox-sidebar-section">
      <h3 class="ai-toolbox-sidebar-title">热门工具</h3>
      <ul class="ai-toolbox-sidebar-menu">
        <li
          v-for="tool in popularTools"
          :key="tool.id"
          class="ai-toolbox-sidebar-item"
          @click="handleToolClick(tool)"
        >
          <svg class="ai-toolbox-icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                  d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z"/>
          </svg>
          {{ tool.name }}
        </li>
      </ul>
    </div>
  </aside>
</template>

<script>
// 导入分类数据来查找完整的工具信息
import { categories } from '@/utils/constants.js'

export default {
  name: 'AiToolboxSidebar',
  props: {
    categories: {
      type: Array,
      default: () => []
    },
    recentTools: {
      type: Array,
      default: () => []
    },
    popularTools: {
      type: Array,
      default: () => []
    },
    activeCategory: {
      type: String,
      default: ''
    }
  },
  methods: {
    handleCategoryClick(categoryId) {
      this.$emit('category-change', categoryId)
    },
    
    handleToolClick(tool) {
      // 查找完整的工具信息
      const fullTool = this.findFullToolInfo(tool.id)
      
      if (fullTool && fullTool.route) {
        // 发射完整工具信息给父组件
        this.$emit('tool-click', fullTool)
      } else {
        console.warn('未找到工具的路由信息:', tool)
        // 如果找不到完整信息，使用原始工具对象
        this.$emit('tool-click', tool)
      }
    },
    
    // 在所有分类中查找完整的工具信息
    findFullToolInfo(toolId) {
      // 遍历所有分类
      for (const category of categories) {
        // 在当前分类的工具中查找
        const tool = category.tools.find(t => t.id === toolId)
        if (tool) {
          return tool
        }
      }
      return null
    }
  }
}
</script>

<style scoped>
/* 保持原有样式不变 */
.ai-toolbox-sidebar {
  width: 280px;
  background: #ffffff;
  border-radius: 0.75rem;
  border: 1px solid #e5e7eb;
  padding: 1.5rem;
  height: fit-content;
  position: sticky;
  top: 1.5rem;
}

.ai-toolbox-sidebar-section {
  margin-bottom: 2rem;
}

.ai-toolbox-sidebar-section:last-child {
  margin-bottom: 0;
}

.ai-toolbox-sidebar-title {
  font-size: 1rem;
  font-weight: 600;
  color: #374151;
  margin-bottom: 0.75rem;
}

.ai-toolbox-sidebar-menu {
  list-style: none;
  padding: 0;
  margin: 0;
}

.ai-toolbox-sidebar-item {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  padding: 0.625rem 0.875rem;
  border-radius: 0.5rem;
  cursor: pointer;
  transition: all 0.2s;
  color: #6b7280;
  margin-bottom: 0.25rem;
}

.ai-toolbox-sidebar-item:hover {
  background-color: #f3f4f6;
  color: #374151;
}

.ai-toolbox-sidebar-item.ai-toolbox-active {
  background-color: #eef2ff;
  color: #4f46e5;
  font-weight: 500;
}

.ai-toolbox-icon-sm {
  width: 1rem;
  height: 1rem;
  flex-shrink: 0;
}
</style>