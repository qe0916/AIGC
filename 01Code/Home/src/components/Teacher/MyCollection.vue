<!-- src/components/Teacher/MyCollection.vue -->
<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>我的收藏</span>
        <div class="section-controls">
          <el-tabs v-model="activeTab" size="small" class="collection-tabs">
            <el-tab-pane :label="`全部 (${totalCollection})`" name="all" />
            <el-tab-pane :label="`课程 (${collectionCount.course})`" name="course" />
            <el-tab-pane :label="`资源 (${collectionCount.resource})`" name="resource" />
            <el-tab-pane :label="`作品 (${collectionCount.work})`" name="work" />
          </el-tabs>
          <el-select v-model="collectionSort" size="small" placeholder="排序">
            <el-option label="最新收藏" value="latest" />
            <el-option label="最早收藏" value="earliest" />
            <el-option label="热门度" value="hottest" />
          </el-select>
        </div>
      </div>
    </template>

    <!-- 资源分类子标签（仅资源标签显示） -->
    <el-tabs v-if="activeTab === 'resource'" v-model="resourceType" size="small" class="resource-type-tabs">
      <el-tab-pane label="全部" name="all" />
      <el-tab-pane label="模型" name="models" />
      <el-tab-pane label="提示词" name="prompts" />
      <el-tab-pane label="插件" name="plugins" />
      <el-tab-pane label="教程" name="tutorials" />
    </el-tabs>

    <div class="collection-grid">
      <el-card 
        v-for="(item, index) in filteredCollection" 
        :key="item.id" 
        class="collection-item"
        hover
      >
        <div class="collection-cover">
          <el-image 
            :src="item.cover || `https://picsum.photos/200/200?random=${item.id}`" 
            fit="cover" 
            class="cover-img"
          >
            <template #error>
              <div class="image-error">
                <el-icon><Picture /></el-icon>
                <span>图片加载失败</span>
              </div>
            </template>
          </el-image>
          <!-- 收藏标签 -->
          <el-tag 
            class="collection-tag" 
            :type="getTagType(item.category)"
            size="small"
          >
            {{ getCategoryName(item.category) }}
          </el-tag>
          <!-- 收藏时间 -->
          <div class="collect-time">
            <el-icon><Clock /></el-icon>
            {{ formatTime(item.collectTime) }}
          </div>
        </div>
        
        <div class="collection-info">
          <h5 class="collection-title" @click="viewDetail(item)">
            {{ item.title }}
          </h5>
          <p class="collection-desc">{{ item.description }}</p>
          
          <div class="collection-footer">
            <div class="collection-source">
              <el-icon><User /></el-icon>
              <span>{{ item.source }}</span>
            </div>
            
            <div class="collection-actions">
              <el-button 
                size="small" 
                type="text" 
                class="detail-btn"
                @click="viewDetail(item)"
              >
                查看详情
              </el-button>
              <el-button 
                size="small" 
                type="text" 
                text 
                color="danger"
                class="cancel-btn"
                @click="handleCancelCollect(item, index)"
              >
                取消收藏
              </el-button>
            </div>
          </div>
        </div>
      </el-card>
    </div>

    <!-- 空状态 -->
    <div v-if="filteredCollection.length === 0" class="empty-collection">
      <el-empty 
        :image-size="120"
        :description="`暂无${getCategoryName(activeTab)}收藏`"
      >
        <el-button type="primary" @click="goExplore">去发现更多内容</el-button>
      </el-empty>
    </div>

    <!-- 收藏详情弹窗 -->
    <el-dialog
      v-model="showDetailDialog"
      :title="selectedItem ? getCategoryName(selectedItem.category) + '详情' : '详情'"
      width="70%"
      :before-close="closeDetailDialog"
    >
      <div v-if="selectedItem" class="collection-detail">
        <div class="detail-header">
          <el-image 
            :src="selectedItem.cover || `https://picsum.photos/400/200?random=${selectedItem.id}`" 
            fit="cover" 
            class="detail-cover"
          >
            <template #error>
              <div class="image-error">
                <el-icon><Picture /></el-icon>
                <span>图片加载失败</span>
              </div>
            </template>
          </el-image>
          
          <div class="detail-info">
            <h2 class="detail-title">{{ selectedItem.title }}</h2>
            <el-tag 
              :type="getTagType(selectedItem.category)"
              class="detail-tag"
            >
              {{ getCategoryName(selectedItem.category) }}
            </el-tag>
            
            <div class="detail-meta">
              <div class="meta-item">
                <el-icon><Clock /></el-icon>
                <span>收藏时间：{{ selectedItem.collectTime }}</span>
              </div>
              <div class="meta-item">
                <el-icon><User /></el-icon>
                <span>来源：{{ selectedItem.source }}</span>
              </div>
            </div>
            
            <div class="detail-stats">
              <div class="stat-item">
                <el-icon><View /></el-icon>
                <span>{{ selectedItem.views }} 浏览</span>
              </div>
              <div class="stat-item">
                <el-icon><Star /></el-icon>
                <span>{{ selectedItem.likes }} 点赞</span>
              </div>
            </div>
          </div>
        </div>
        
        <div class="detail-description">
          <h3>描述</h3>
          <p>{{ selectedItem.description }}</p>
        </div>
      </div>
      
      <template #footer>
        <el-button @click="closeDetailDialog">关闭</el-button>
        <el-button 
          type="danger" 
          @click="handleCancelCollect(selectedItem); closeDetailDialog()"
        >
          取消收藏
        </el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { Clock, User, Picture, View, Star } from '@element-plus/icons-vue';

// 激活的标签
const activeTab = ref('all');
const collectionSort = ref('latest');
const resourceType = ref('all');

// 详情弹窗相关
const showDetailDialog = ref(false);
const selectedItem = ref(null);

// 模拟收藏数据（实际项目中从接口获取）
const collectionList = ref([
  {
    id: 1,
    category: 'course',
    title: 'AI绘画实战进阶课程',
    description: '从基础到进阶，掌握Midjourney与Stable Diffusion的核心玩法',
    cover: '/images/course/ai-painting.jpg',
    collectTime: '2025-12-10 09:20',
    source: '课程中心',
    likes: 156,
    views: 2345
  },
  {
    id: 2,
    category: 'resource',
    title: 'Stable Diffusion 模型合集',
    description: '包含人物、风景、二次元等多种风格的LoRA模型与大模型',
    cover: '/images/resource/sd-models.jpg',
    collectTime: '2025-12-08 14:30',
    source: '资源库',
    likes: 89,
    views: 1876
  },
  {
    id: 3,
    category: 'work',
    title: 'AI生成的赛博朋克城市插画',
    description: '使用Midjourney生成的高细节赛博朋克风格城市插画作品',
    collectTime: '2025-12-05 16:45',
    source: '作品广场',
    likes: 245,
    views: 3241
  },
  {
    id: 4,
    category: 'course',
    title: 'AIGC基础入门课程',
    description: '零基础学习AIGC的核心概念与主流工具使用方法',
    collectTime: '2025-12-03 10:15',
    source: '课程中心',
    likes: 78,
    views: 1567
  },
  {
    id: 5,
    category: 'resource',
    title: 'AI绘画提示词大全',
    description: '涵盖多种风格、场景、人物的提示词模板与技巧',
    collectTime: '2025-12-01 11:20',
    source: '资源库',
    likes: 134,
    views: 2890
  },
  {
    id: 6,
    category: 'work',
    title: '未来科技感UI设计作品',
    description: '基于AI辅助设计的未来科技感用户界面展示',
    collectTime: '2025-11-28 15:30',
    source: '作品广场',
    likes: 198,
    views: 2678
  }
]);

// 过滤后的收藏列表（根据激活的标签）
const filteredCollection = computed(() => {
  let list = [...collectionList.value];
  
  // 按分类过滤
  if (activeTab.value !== 'all') {
    list = list.filter(item => item.category === activeTab.value);
  }
  
  // 资源类型子过滤
  if (activeTab.value === 'resource' && resourceType.value !== 'all') {
    // 这里可以根据实际业务逻辑进行更详细的过滤
    list = list.filter(item => {
      if (resourceType.value === 'models') {
        return item.title.includes('模型');
      } else if (resourceType.value === 'prompts') {
        return item.title.includes('提示词');
      }
      return true;
    });
  }
  
  // 排序
  switch (collectionSort.value) {
    case 'earliest':
      list.sort((a, b) => new Date(a.collectTime) - new Date(b.collectTime));
      break;
    case 'hottest':
      list.sort((a, b) => (b.likes || 0) - (a.likes || 0));
      break;
    default: // latest
      list.sort((a, b) => new Date(b.collectTime) - new Date(a.collectTime));
  }
  
  return list;
});

// 收藏数量统计
const collectionCount = computed(() => {
  return {
    course: collectionList.value.filter(item => item.category === 'course').length,
    resource: collectionList.value.filter(item => item.category === 'resource').length,
    work: collectionList.value.filter(item => item.category === 'work').length
  };
});

// 总收藏数
const totalCollection = computed(() => {
  return collectionList.value.length;
});

// 获取分类标签的类型
const getTagType = (category) => {
  const typeMap = {
    course: 'primary',
    resource: 'success',
    work: 'warning'
  };
  return typeMap[category] || 'info';
};

// 获取分类名称（中文）
const getCategoryName = (category) => {
  const nameMap = {
    course: '课程',
    resource: '资源',
    work: '作品',
    all: '所有'
  };
  return nameMap[category] || '未知';
};

// 格式化时间
const formatTime = (timeStr) => {
  return timeStr.split(' ')[0]; // 只显示日期部分
};

// 查看详情
const viewDetail = (item) => {
  showDetailDialog.value = true;
  selectedItem.value = { ...item };
};

// 关闭详情弹窗
const closeDetailDialog = () => {
  showDetailDialog.value = false;
  selectedItem.value = null;
};

// 取消收藏（含二次确认）
const handleCancelCollect = (item) => {
  ElMessageBox.confirm(
    `确定要取消收藏《${item.title}》吗？`,
    '取消收藏',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    collectionList.value = collectionList.value.filter(i => i.id !== item.id);
    ElMessage.success(`已取消收藏《${item.title}》`);
  }).catch(() => {
    ElMessage.info('已取消操作');
  });
};

// 去逛逛（空状态按钮）
const goExplore = () => {
  ElMessage.info('前往内容广场逛逛～');
  // 实际项目中：router.push({ path: '/explore' });
};

// 初始化
onMounted(() => {
  // 模拟数据加载
  setTimeout(() => {
    // 这里可以添加接口请求
  }, 500);
});
</script>

<style scoped>
/* 复用原样式，保持视觉统一 */
.section-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}

.section-controls {
  display: flex;
  gap: 10px;
  align-items: center;
}

.collection-tabs {
  width: auto;
}

.resource-type-tabs {
  margin-bottom: 20px;
  border-bottom: 1px solid #e6e6e6;
}

.collection-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
}

.collection-item {
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;
}

.collection-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.collection-cover {
  position: relative;
  height: 180px;
  overflow: hidden;
  border-radius: 8px 8px 0 0;
}

.cover-img {
  width: 100%;
  height: 100%;
  transition: transform 0.3s ease;
}

.collection-item:hover .cover-img {
  transform: scale(1.05);
}

.image-error {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  background: #f5f7fa;
  color: #909399;
}

.image-error .el-icon {
  font-size: 32px;
  margin-bottom: 8px;
}

.collection-tag {
  position: absolute;
  top: 10px;
  left: 10px;
  z-index: 1;
}

.collect-time {
  position: absolute;
  bottom: 10px;
  right: 10px;
  background: rgba(0, 0, 0, 0.6);
  color: white;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  display: flex;
  align-items: center;
  gap: 4px;
}

.collection-info {
  padding: 15px;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.collection-title {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #333;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  cursor: pointer;
}

.collection-title:hover {
  color: #409eff;
}

.collection-desc {
  margin: 0;
  font-size: 14px;
  color: #666;
  line-height: 1.4;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  flex-grow: 1;
}

.collection-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 10px;
}

.collection-source {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
  color: #909399;
}

.collection-actions {
  display: flex;
  gap: 8px;
}

.detail-btn, .cancel-btn {
  padding: 4px 8px;
  font-size: 12px;
}

.empty-collection {
  padding: 40px 0;
  text-align: center;
}

/* 详情弹窗样式 */
.collection-detail {
  padding: 10px 0;
}

.detail-header {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.detail-cover {
  width: 400px;
  height: 200px;
  border-radius: 8px;
}

.detail-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.detail-title {
  margin: 0;
  font-size: 20px;
  font-weight: 600;
}

.detail-tag {
  align-self: flex-start;
}

.detail-meta {
  display: flex;
  flex-direction: column;
  gap: 8px;
  color: #666;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
}

.detail-stats {
  display: flex;
  gap: 20px;
  margin-top: auto;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 5px;
  color: #666;
}

.detail-description {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #eee;
}

.detail-description h3 {
  margin-bottom: 10px;
  font-size: 16px;
  font-weight: 600;
}

.detail-description p {
  margin: 0;
  line-height: 1.6;
  color: #333;
}

/* 确保取消收藏按钮正常显示 */
.cancel-btn {
  display: inline-flex !important;
  opacity: 1 !important;
  visibility: visible !important;
}

/* 响应式适配 */
@media (max-width: 768px) {
  .card-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 10px;
  }
  
  .section-controls {
    width: 100%;
    justify-content: space-between;
  }
  
  .collection-grid {
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  }
  
  .detail-header {
    flex-direction: column;
  }
  
  .detail-cover {
    width: 100%;
    height: auto;
  }
}

@media (max-width: 480px) {
  .collection-grid {
    grid-template-columns: 1fr;
  }
}
</style>