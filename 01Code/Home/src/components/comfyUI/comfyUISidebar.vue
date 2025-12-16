<!-- src/components/comfyUISidebar.vue -->
<template>
  <div class="sidebar-layer">
    
    <!-- A. 最左侧图标栏 (始终显示) -->
    <div class="icon-bar">
      <!-- Logo -->
      <div class="logo-area">C</div>

      <!-- 导航图标 -->
      <div 
        v-for="tab in tabs" 
        :key="tab.id"
        class="icon-item"
        :class="{ active: currentTab === tab.id }"
        @click="toggleTab(tab.id)"
      >
        <!-- 使用简单的 Emoji 或 SVG -->
        <span class="icon">{{ tab.icon }}</span>
      </div>

      <div class="spacer"></div>
      
      <!-- 底部图标 -->
      <div class="icon-item"><span class="icon">⚙️</span></div>
    </div>

    <!-- B. 侧滑面板 (只有选中时才显示) -->
    <div class="panel-drawer" v-if="currentTab">
      
      <!-- 顶部标题与搜索 -->
      <div class="panel-header">
        <div class="panel-title">{{ getTabName(currentTab) }}</div>
        <div class="panel-controls">
           <!-- 模拟截图右上角的按钮 -->
           <span>📂</span> <span>🔄</span>
        </div>
      </div>
      
      <!-- 搜索框 -->
      <div class="search-box">
        <input type="text" placeholder="搜索节点..." v-model="searchQuery">
        <span class="search-icon">🔍</span>
      </div>

      <!-- 内容区域：节点树 -->
      <div class="panel-content" v-if="currentTab === 'nodes'">
        
        <!-- 递归/列表渲染文件夹 -->
        <div v-for="(category, index) in filteredTree" :key="index" class="tree-category">
          
          <!-- 文件夹标题 -->
          <div class="category-header" @click="category.expanded = !category.expanded">
            <span class="arrow">{{ category.expanded ? 'v' : '>' }}</span>
            <span class="folder-icon">📂</span>
            <span class="cat-name">{{ category.name }}</span>
            <span class="count-badge">{{ category.items.length }}</span>
          </div>

          <!-- 文件夹内容 (展开时显示) -->
          <div class="category-items" v-show="category.expanded">
            <div 
              v-for="node in category.items" 
              :key="node.type"
              class="node-item"
              draggable="true"
              @dragstart="handleDragStart($event, node)"
            >
              {{ node.label }}
            </div>
          </div>

        </div>

      </div>

      <!-- 其他面板占位 -->
      <div v-else class="panel-content empty">
        暂无内容
      </div>

    </div>

  </div>
</template>

<script setup>
import { ref, computed, reactive } from 'vue';

const currentTab = ref(null);
const searchQuery = ref('');

const tabs = [
  { id: 'assets', name: '资产', icon: '🖼️' },
  { id: 'nodes', name: '节点库', icon: '🔗' },
  { id: 'templates', name: '模板', icon: '📄' },
  { id: 'workflows', name: '工作流', icon: '🔀' },
];

const toggleTab = (id) => {
  if (currentTab.value === id) {
    currentTab.value = null; // 关闭
  } else {
    currentTab.value = id; // 切换
  }
};

const getTabName = (id) => tabs.find(t => t.id === id)?.name;

// === 模拟截图中的树形数据 ===
// 实际上这里应该解析后端返回的 object_info
const nodeTree = reactive([
  {
    name: '加载器 (Loaders)',
    expanded: true,
    items: [
      { label: 'Checkpoint 加载器', type: 'Comfy/loaders/CheckpointLoaderSimple' },
      { label: '加载图像', type: 'Comfy/loaders/LoadImage' },
    ]
  },
  {
    name: '采样 (Sampling)',
    expanded: false,
    items: [
      { label: 'K采样器 (KSampler)', type: 'Comfy/sampling/KSampler' },
    ]
  },
  {
    name: '条件 (Conditioning)',
    expanded: false,
    items: [
      { label: 'CLIP 文本编码 (Prompt)', type: 'Comfy/conditioning/CLIPTextEncode' },
    ]
  },
  {
    name: 'Latent',
    expanded: false,
    items: [
      { label: '空 Latent', type: 'Comfy/latent/EmptyLatentImage' },
      { label: 'VAE 解码', type: 'Comfy/latent/VAEDecode' },
    ]
  }
]);

// 简单的搜索过滤逻辑
const filteredTree = computed(() => {
  if (!searchQuery.value) return nodeTree;
  
  // 这是一个简单的过滤，实际项目中可能需要更复杂的递归过滤
  return nodeTree.map(cat => {
    const matchingItems = cat.items.filter(item => 
      item.label.toLowerCase().includes(searchQuery.value.toLowerCase())
    );
    return {
      ...cat,
      expanded: true, // 搜索时自动展开
      items: matchingItems
    };
  }).filter(cat => cat.items.length > 0);
});

const handleDragStart = (event, node) => {
  event.dataTransfer.setData('nodeType', node.type);
  event.dataTransfer.effectAllowed = 'copy';
};
</script>

<style scoped>
/* 关键点：这个组件是悬浮层，不占布局空间 */
.sidebar-layer {
   position: absolute;
  top: 0;
  left: 0;
  bottom: 0;
  width: 100%; /* 或者去掉 width，靠内容撑开，但在 flex 下建议设为 100% 并穿透 */
  z-index: 200; 
  display: flex;
  
  pointer-events: none; /* 让鼠标点击穿过透明区域，直达底下的画布 */
}

/* 使得内部元素可以点击 */
.sidebar-layer > * {
  pointer-events: auto;
}

/* === A. 图标栏 === */
.icon-bar {
  width: 50px;
  background: #181818; /* 深色背景 */
  border-right: 1px solid #2a2a2a;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding-bottom: 10px;
}

.logo-area {
  width: 36px;
  height: 36px;
  background: linear-gradient(135deg, #fff, #ccc);
  color: #000;
  font-weight: bold;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 10px 0 20px 0;
  font-size: 20px;
}

.icon-item {
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  margin-bottom: 8px;
  cursor: pointer;
  color: #888;
  transition: all 0.2s;
}

.icon-item:hover {
  background: #333;
  color: #eee;
}

.icon-item.active {
  background: #333;
  color: #fff;
  border-left: 3px solid #6c5ce7; /* 选中高亮条 */
}

.spacer {
  flex: 1;
}

/* === B. 侧滑面板 === */
.panel-drawer {
  width: 260px; /* 模拟截图宽度 */
  background: #1e1e1e;
  border-right: 1px solid #333;
  display: flex;
  flex-direction: column;
  box-shadow: 4px 0 15px rgba(0,0,0,0.3);
}

.panel-header {
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 12px;
  border-bottom: 1px solid #2a2a2a;
  font-size: 14px;
  color: #ddd;
}

/* 搜索框样式 */
.search-box {
  padding: 10px;
  position: relative;
}

.search-box input {
  width: 100%;
  background: #121212;
  border: 1px solid #333;
  color: #fff;
  padding: 6px 0px 6px 10px;
  border-radius: 4px;
  outline: none;
}

.search-box input:focus {
  border-color: #555;
}

.search-icon {
  position: absolute;
  right: 18px;
  top: 16px;
  font-size: 12px;
  color: #666;
}

/* 列表内容 */
.panel-content {
  flex: 1;
  overflow-y: auto;
}

/* 树形菜单 */
.category-header {
  padding: 8px 12px;
  cursor: pointer;
  display: flex;
  align-items: center;
  color: #ccc;
  font-size: 13px;
  user-select: none;
}

.category-header:hover {
  background: #2a2a2a;
}

.arrow {
  font-size: 10px;
  width: 15px;
  color: #666;
}

.folder-icon {
  margin-right: 6px;
  font-size: 14px;
}

.count-badge {
  margin-left: auto;
  background: #333;
  padding: 1px 6px;
  border-radius: 10px;
  font-size: 10px;
  color: #888;
}

.category-items {
  padding-bottom: 4px;
}

.node-item {
  padding: 6px 12px 6px 42px; /* 缩进 */
  color: #999;
  font-size: 13px;
  cursor: grab;
}

.node-item:hover {
  color: #fff;
  background: #2d2d2d;
}
</style>