<template>
  <div class="right-panel">
    <!-- 顶部导航 -->
    <div class="panel-header">
      <div class="tab-selector">
        <div 
          class="tab-item" 
          :class="{ active: activeTab === 'inspiration' }" 
          @click="activeTab = 'inspiration'"
        >
          灵感库
        </div>
        <div 
          class="tab-item" 
          :class="{ active: activeTab === 'history' }" 
          @click="activeTab = 'history'"
        >
          历史记录
        </div>
      </div>
    </div>

    <!-- 筛选和搜索 -->
    <div class="panel-filters">
      <!-- 灵感库筛选 -->
      <div v-if="activeTab === 'inspiration'" class="inspiration-filters">
        <select class="style-selector" v-model="selectedStyle">
          <option value="">全部风格</option>
          <option value="二次元">二次元</option>
          <option value="赛博朋克">赛博朋克</option>
          <option value="古风">古风</option>
        </select>
        <input 
          type="text" 
          placeholder="搜索" 
          class="search-input"
          v-model="searchQuery"
        >
      </div>

      <!-- 历史记录筛选 -->
      <div v-if="activeTab === 'history'" class="history-filters">
        <div class="date-filter">
          <input 
            type="date" 
            class="date-input" 
            v-model="historyDateFilter"
          >
          <button class="filter-btn" @click="filterHistory">搜索</button>
        </div>
      </div>
    </div>

    <!-- 内容区 - 滚动容器 -->
    <div class="panel-content-scroll">
      <!-- 灵感库内容（响应式列数） -->
      <div v-show="activeTab === 'inspiration'" class="inspiration-grid">
        <div 
          v-for="item in filteredInspiration" 
          :key="item.id" 
          class="inspiration-card-wrapper"
        >
          <div 
            class="inspiration-card"
            @mouseenter="hoverId = item.id"
            @mouseleave="hoverId = ''"
          >
            <div class="image-container">
              <img :src="item.imgUrl" alt="作品">
              <div class="image-stats">
                <span>👀{{ item.views || 1040 }}</span>
                <span>❤️{{ item.likes || 854 }}</span>
              </div>
            </div>
            
            <!-- 悬停操作面板 -->
            <div v-if="hoverId === item.id" class="hover-panel">
              <div class="author-info">
                <span>作者：{{ item.author }}</span>
                <button 
                  class="collect-btn" 
                  @click.stop="toggleCollect(item.id)"
                  :class="{ collected: item.collected }"
                >
                  {{ item.collected ? '已收藏' : '收藏' }}
                </button>
              </div>
              
              <div class="action-buttons">
                <button 
                  class="same-style-btn" 
                  @click.stop="store.syncParams(item.params)"
                >
                  一键同款
                </button>
                <button 
                  class="view-params-btn" 
                  @click.stop="viewParams(item.params)"
                >
                  生成参数
                </button>
              </div>
            </div>
            
            <div class="card-footer">
              <span class="work-title">{{ item.title || '毛绒小动物·自由变装' }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 历史记录内容 -->
      <div v-show="activeTab === 'history'" class="history-grid">
        <div 
          v-for="item in filteredHistory" 
          :key="item.id" 
          class="history-card"
          @mouseenter="hoverHistoryId = item.id"
          @mouseleave="hoverHistoryId = ''"
        >
          <div class="history-item">
            <img :src="item.imgUrl" alt="历史作品">
            <div class="history-date">{{ item.createDate || '2025-10-20' }}</div>
          </div>
          
          <!-- 悬浮面板 -->
          <div v-if="hoverHistoryId === item.id" class="history-hover-panel">
            <button 
              class="use-params-btn" 
              @click="store.syncParams(item.params)"
            >
              使用此参数
            </button>
            <button 
              class="view-params-btn" 
              @click="viewParams(item.params)"
            >
              生成参数
            </button>
            <button 
              class="delete-btn" 
              @click="deleteHistory(item.id)"
            >
              删除
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from "vue";
// 模拟store
const store = {
  syncParams: (params) => {
    console.log("同步参数：", params);
  }
};

const activeTab = ref("inspiration");
const hoverId = ref("");
const hoverHistoryId = ref("");
const searchQuery = ref("");
const selectedStyle = ref("");
const historyDateFilter = ref("");

// 示例图片URL
const exampleInspiration = 'file-751302516955269.png';
const exampleHistory = 'file-751302517745733.png';

// 灵感库数据
const inspirationList = ref([
  { id: 1, imgUrl: exampleInspiration, author: "用户123", title: "毛绒小动物·自由变装", views: 1040, likes: 854, collected: false, params: { prompt: "二次元少女，樱花，长发", sampler: "DPM++ 2M", width: 768 } },
  { id: 2, imgUrl: "https://picsum.photos/300/300?2", author: "用户456", title: "赛博朋克机械猫", views: 850, likes: 680, collected: true, params: { prompt: "赛博朋克，机械猫", sampler: "Euler", height: 1024 } },
  { id: 3, imgUrl: "https://picsum.photos/300/300?3", author: "用户789", title: "古风山水", views: 650, likes: 520, collected: false, params: { prompt: "古风山水，水墨", sampler: "DPM++ 2M", width: 1024 } },
  { id: 4, imgUrl: "https://picsum.photos/300/300?4", author: "用户101", title: "现代城市夜景", views: 750, likes: 600, collected: false, params: { prompt: "现代城市，夜景", sampler: "Euler", steps: 28 } },
  { id: 5, imgUrl: "https://picsum.photos/300/300?5", author: "用户202", title: "二次元萌宠", views: 920, likes: 780, collected: false, params: { prompt: "二次元，萌宠，治愈", sampler: "DPM++ 2M", steps: 25 } },
  { id: 6, imgUrl: "https://picsum.photos/300/300?6", author: "用户303", title: "赛博朋克城市", views: 880, likes: 720, collected: true, params: { prompt: "赛博朋克，城市，霓虹", sampler: "Euler", steps: 30 } },
  { id: 7, imgUrl: "https://picsum.photos/300/300?7", author: "用户404", title: "古风仙侠", views: 780, likes: 650, collected: false, params: { prompt: "古风仙侠，御剑飞行", sampler: "DPM++ 2M", steps: 28 } },
  { id: 8, imgUrl: "https://picsum.photos/300/300?8", author: "用户505", title: "未来机甲", views: 950, likes: 820, collected: false, params: { prompt: "未来机甲，科幻", sampler: "Euler", steps: 30 } },
  { id: 9, imgUrl: "https://picsum.photos/300/300?9", author: "用户606", title: "治愈系插画", views: 820, likes: 710, collected: true, params: { prompt: "治愈系，猫咪，下午茶", sampler: "DPM++ 2M", steps: 25 } }
]);

// 历史记录数据
const historyList = ref([
  { id: 101, imgUrl: exampleHistory, createDate: "2025-12-10", params: { prompt: "猫咪，落日，草地", sampler: "Euler", steps: 25 } },
  { id: 102, imgUrl: "https://picsum.photos/300/300/?102", createDate: "2025-12-11", params: { prompt: "星空，大海，帆船", sampler: "DPM++ 2M", steps: 30 } },
  { id: 103, imgUrl: "https://picsum.photos/300/300/?103", createDate: "2025-12-12", params: { prompt: "森林中的小屋", sampler: "DDIM", steps: 30 } },
  { id: 104, imgUrl: "https://picsum.photos/300/300/?104", createDate: "2025-12-13", params: { prompt: "未来科技感城市", sampler: "DPM++ 2M", steps: 25 } },
  { id: 105, imgUrl: "https://picsum.photos/300/300/?105", createDate: "2025-12-14", params: { prompt: "古风仙侠人物", sampler: "Euler", steps: 28 } },
  { id: 106, imgUrl: "https://picsum.photos/300/300/?106", createDate: "2025-12-15", params: { prompt: "赛博朋克机器人", sampler: "DPM++ 2M", steps: 25 } },
  { id: 107, imgUrl: "https://picsum.photos/300/300/?107", createDate: "2025-12-16", params: { prompt: "冬日雪景", sampler: "Euler", steps: 28 } },
  { id: 108, imgUrl: "https://picsum.photos/300/300/?108", createDate: "2025-12-17", params: { prompt: "夏日海滩", sampler: "DPM++ 2M", steps: 30 } },
  { id: 109, imgUrl: "https://picsum.photos/300/300/?109", createDate: "2025-12-18", params: { prompt: "秋日枫叶", sampler: "DDIM", steps: 25 } },
  { id: 110, imgUrl: "https://picsum.photos/300/300/?110", createDate: "2025-12-19", params: { prompt: "春日花海", sampler: "Euler", steps: 28 } }
]);

// 筛选逻辑
const filteredInspiration = computed(() => {
  return inspirationList.value.filter(item => 
    (item.title.includes(searchQuery.value) || item.author.includes(searchQuery.value)) &&
    (selectedStyle.value ? item.title.includes(selectedStyle.value) : true)
  );
});

const filteredHistory = computed(() => {
  if (!historyDateFilter.value) return historyList.value;
  return historyList.value.filter(item => item.createDate.includes(historyDateFilter.value));
});

// 收藏切换
const toggleCollect = (id) => {
  const item = inspirationList.value.find(item => item.id === id);
  if (item) item.collected = !item.collected;
};

// 删除历史记录
const deleteHistory = (id) => {
  historyList.value = historyList.value.filter(item => item.id !== id);
};

// 查看参数
const viewParams = (params) => {
  alert(JSON.stringify(params, null, 2));
};

// 筛选历史记录
const filterHistory = () => {
  console.log("筛选历史记录:", historyDateFilter.value);
};
</script>

<style scoped>
/* 基础布局 - 优化响应式基础 */
.right-panel {
  width: 100%;
  height: 100vh;
  background: #fff;
  border-left: 1px solid #eee;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  margin: 0;
  padding: 0;
  /* 响应式最大宽度适配 */
  max-width: 100%;
  box-sizing: border-box;
}

/* 顶部导航 - 优化响应式 */
.panel-header {
  padding: 12px 16px;
  border-bottom: 1px solid #eee;
  width: 100%;
  box-sizing: border-box;
}

.tab-selector {
  display: flex;
  width: 100%;
}

.tab-item {
  padding: 8px 16px;
  cursor: pointer;
  color: #666;
  font-size: 14px;
  flex: 1;
  text-align: center;
  white-space: nowrap;
}

.tab-item.active {
  color: #000;
  font-weight: 500;
  position: relative;
}

.tab-item.active::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 2px;
  background: #FFD700;
}

/* 筛选区域 - 优化响应式布局 */
.panel-filters {
  padding: 12px 16px;
  border-bottom: 1px solid #eee;
  width: 100%;
  box-sizing: border-box;
}

.inspiration-filters, .history-filters {
  display: flex;
  gap: 10px;
  width: 100%;
  flex-wrap: wrap; /* 允许换行 */
}

.style-selector, .search-input, .date-input {
  flex: 1;
  min-width: 120px; /* 最小宽度，防止过窄 */
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 13px;
  box-sizing: border-box;
}

.filter-btn {
  padding: 8px 16px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 13px;
  background: #f8f8f8;
  cursor: pointer;
  transition: all 0.2s ease;
  white-space: nowrap;
  min-width: 80px; /* 最小宽度 */
}

.filter-btn:hover {
  background: #f0f0f0;
}

/* 滚动容器 - 优化滚动体验 */
.panel-content-scroll {
  flex: 1;
  overflow-y: auto !important;
  width: 100%;
  box-sizing: border-box;
  padding: 16px;
  margin: 0;
  scrollbar-width: thin;
}

.panel-content-scroll::-webkit-scrollbar {
  width: 6px;
  display: block !important;
}

.panel-content-scroll::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 4px;
}

.panel-content-scroll::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 4px;
}

.panel-content-scroll::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}

/* 灵感库样式 - 响应式网格布局 */
.inspiration-grid {
  display: grid;
  /* 响应式列数：自动适配，最小200px一列，最大均分 */
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 12px;
  width: 100%;
  box-sizing: border-box;
}

.inspiration-card-wrapper {
  height: 100%; /* 自适应高度 */
  min-height: 280px; /* 最小高度保证体验 */
  display: flex;
  flex-direction: column;
  width: 100%;
}

.inspiration-card {
  width: 100%;
  height: 100%;
  border-radius: 8px;
  overflow: hidden;
  border: 1px solid #eee;
  transition: all 0.3s ease;
  position: relative;
  display: flex;
  flex-direction: column;
}

.inspiration-card:hover {
  box-shadow: 0 4px 12px rgba(0,0,0,0.08);
  border-color: #FFD700;
}

.image-container {
  position: relative;
  flex: 1;
  min-height: 0;
}

.image-container img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.image-stats {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  display: flex;
  justify-content: space-between;
  padding: 8px 12px;
  background: linear-gradient(transparent, rgba(0,0,0,0.4));
  color: white;
  font-size: 12px;
}

.hover-panel {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  background: white;
  padding: 12px;
  border-top: 1px solid #eee;
  display: flex;
  flex-direction: column;
  gap: 8px;
  box-shadow: 0 -4px 12px rgba(0,0,0,0.08);
  border-bottom-left-radius: 8px;
  border-bottom-right-radius: 8px;
  z-index: 100;
}

.author-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 12px;
}

.collect-btn {
  padding: 4px 8px;
  border: 1px solid #eee;
  border-radius: 4px;
  background: #f8f8f8;
  cursor: pointer;
  font-size: 12px;
  transition: all 0.2s ease;
}

.collect-btn:hover {
  background: #e8f4ff;
}

.collect-btn.collected {
  background: #e8f4ff;
  color: #1976d2;
  border-color: #1976d2;
}

.action-buttons {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.same-style-btn {
  width: 100%;
  padding: 8px;
  background: #FFD700;
  color: #000;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-weight: 500;
  font-size: 13px;
  transition: all 0.2s ease;
}

.same-style-btn:hover {
  background: #ffc700;
  transform: translateY(-1px);
}

.view-params-btn {
  width: 100%;
  padding: 8px;
  background: #f8f8f8;
  color: #333;
  border: 1px solid #eee;
  border-radius: 4px;
  cursor: pointer;
  font-size: 12px;
  transition: all 0.2s ease;
}

.view-params-btn:hover {
  background: #f0f0f0;
  transform: translateY(-1px);
}

.card-footer {
  padding: 12px;
}

.work-title {
  font-size: 13px;
  color: #333;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

/* 历史记录样式 - 响应式网格 */
.history-grid {
  display: grid;
  /* 响应式列数：自动适配 */
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 12px;
  width: 100%;
  box-sizing: border-box;
}

.history-card {
  position: relative;
  height: 100%;
  width: 100%;
}

.history-item {
  height: 100%;
  border: 1px solid #eee;
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s ease;
  display: flex;
  flex-direction: column;
  width: 100%;
}

.history-item:hover {
  box-shadow: 0 4px 12px rgba(0,0,0,0.08);
}

.history-item img {
  width: 100%;
  /* 响应式图片高度 */
  height: clamp(120px, 60%, 200px);
  object-fit: cover;
}

.history-date {
  font-size: 12px;
  color: #666;
  padding: 10px;
  flex: 1;
  display: flex;
  align-items: center;
}

/* 历史记录悬浮面板 - 响应式调整 */
.history-hover-panel {
  position: absolute;
  top: 8px;
  right: 8px;
  background: white;
  border: 1px solid #eee;
  border-radius: 6px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.08);
  padding: 8px;
  display: flex;
  flex-direction: column;
  gap: 6px;
  z-index: 10;
  min-width: 100px; /* 响应式最小宽度 */
}

.use-params-btn, .view-params-btn, .delete-btn {
  padding: 6px 10px;
  font-size: 12px;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.2s ease;
  width: 100%;
  box-sizing: border-box;
}

.use-params-btn {
  background: #333;
  color: white;
  border: none;
}

.view-params-btn {
  background: #f8f8f8;
  color: #333;
  border: 1px solid #eee;
}

.delete-btn {
  background: #ffebee;
  color: #d32f2f;
  border: none;
}

/* 悬停效果优化 */
.use-params-btn:hover,
.view-params-btn:hover,
.delete-btn:hover {
  transform: translateY(-1px);
}

.use-params-btn:hover {
  background: #000;
}

.view-params-btn:hover {
  background: #f0f0f0;
}

.delete-btn:hover {
  background: #ffcdcd;
}

/* 响应式断点优化 */
/* 超小屏 (手机) */
@media (max-width: 480px) {
  .right-panel {
    height: 100vh;
    border-left: none;
  }
  
  .panel-header {
    padding: 10px 12px;
  }
  
  .tab-item {
    padding: 6px 12px;
    font-size: 13px;
  }
  
  .panel-filters {
    padding: 10px 12px;
  }
  
  .inspiration-filters, .history-filters {
    flex-direction: column;
    gap: 8px;
  }
  
  .panel-content-scroll {
    padding: 12px;
  }
  
  .inspiration-grid, .history-grid {
    grid-template-columns: 1fr; /* 手机端单列 */
    gap: 10px;
  }
  
  .inspiration-card-wrapper {
    min-height: 240px;
  }
  
  .hover-panel {
    padding: 8px;
  }
  
  .history-hover-panel {
    min-width: 90px;
  }
}

/* 小屏 (平板竖屏) */
@media (min-width: 481px) and (max-width: 768px) {
  .inspiration-grid, .history-grid {
    grid-template-columns: repeat(2, 1fr); /* 平板2列 */
  }
  
  .panel-header {
    padding: 10px 14px;
  }
  
  .panel-filters {
    padding: 10px 14px;
  }
}

/* 中屏 (平板横屏) */
@media (min-width: 769px) and (max-width: 1024px) {
  .right-panel {
    max-width: 500px;
  }
  
  .inspiration-grid, .history-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

/* 大屏 (桌面) */
@media (min-width: 1025px) {
  .right-panel {
    max-width: 550px;
  }
  
  .inspiration-grid, .history-grid {
    /* 大屏最多3列 */
    grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
    max-width: 100%;
  }
}

/* 超大屏 */
@media (min-width: 1440px) {
  .right-panel {
    max-width: 600px;
  }
}

/* 触摸设备优化 */
@media (hover: none) and (pointer: coarse) {
  /* 移动端触摸优化 */
  .inspiration-card:hover, .history-item:hover {
    box-shadow: none;
  }
  
  .same-style-btn:hover, .view-params-btn:hover {
    transform: none;
  }
  
  /* 移动端长按显示面板，这里简化为始终显示关键按钮 */
  .hover-panel, .history-hover-panel {
    opacity: 0.95;
  }
}
</style>