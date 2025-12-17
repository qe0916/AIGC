<template>
  <aside class="sidebar">
    <div class="sidebar-section">
      <h3 class="sidebar-title">工具分类</h3>
      <ul class="sidebar-menu">
        <li
          v-for="category in categories"
          :key="category.id"
          class="sidebar-item"
          :class="{ active: activeCategory === category.id }"
          @click="$emit('category-change', category.id)"
        >
          <svg class="icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                  d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10"/>
          </svg>
          {{ category.name }}
        </li>
      </ul>
    </div>
    
    <div class="sidebar-section">
      <h3 class="sidebar-title">最近使用</h3>
      <ul class="sidebar-menu">
        <li
          v-for="tool in recentTools"
          :key="tool.id"
          class="sidebar-item"
          @click="$emit('tool-click', tool)"
        >
          <svg class="icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                  d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/>
          </svg>
          {{ tool.name }}
        </li>
      </ul>
    </div>
    
    <div class="sidebar-section">
      <h3 class="sidebar-title">热门工具</h3>
      <ul class="sidebar-menu">
        <li
          v-for="tool in popularTools"
          :key="tool.id"
          class="sidebar-item"
          @click="$emit('tool-click', tool)"
        >
          <svg class="icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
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
export default {
  name: 'Sidebar',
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
  }
}
</script>

<style scoped>
/* 样式在components.css中定义 */
</style>