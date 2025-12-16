<!-- src/components/Teacher/MyPublish.vue -->
<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>我的发布</span>
        <div class="section-controls">
          <el-tabs v-model="publishTab" size="small" class="publish-tabs">
            <el-tab-pane label="全部" name="all" />
            <el-tab-pane label="作品" name="works" />
            <el-tab-pane label="模型" name="models" />
            <el-tab-pane label="工作流" name="workflows" />
            <el-tab-pane label="笔记" name="notes" />
          </el-tabs>
          <el-select v-model="publishSort" size="small" placeholder="排序">
            <el-option label="最新" value="latest" />
            <el-option label="最热" value="hottest" />
          </el-select>
        </div>
      </div>
    </template>

    <!-- 作品分类子标签（仅作品标签显示） -->
    <el-tabs v-if="publishTab === 'works'" v-model="workType" size="small" class="work-type-tabs">
      <el-tab-pane label="全部" name="all" />
      <el-tab-pane label="图片" name="images" />
      <el-tab-pane label="视频" name="videos" />
      <el-tab-pane label="音乐" name="music" />
      <el-tab-pane label="3D" name="3d" />
    </el-tabs>

    <div class="publish-grid">
      <el-card v-for="i in 9" :key="i" class="publish-item">
        <div class="publish-cover">
          <el-image :src="`https://picsum.photos/200/200?random=${i+10}`" fit="cover" />
        </div>
        <div class="publish-info">
          <h5 class="publish-title">AIGC创作作品 - {{ i }}</h5>
          <div class="publish-stats">
            <span class="publish-likes"><el-icon><Star /></el-icon> {{ 50 + i * 10 }}</span>
            <span class="publish-comments"><el-icon><ChatDotRound /></el-icon> {{ 5 + i }}</span>
          </div>
        </div>
      </el-card>
    </div>
  </el-card>
</template>

<script setup>
import { ref } from 'vue';
import { Star, ChatDotRound } from '@element-plus/icons-vue';

// 发布内容排序/分类响应式数据
const publishTab = ref('all');
const publishSort = ref('latest');
const workType = ref('all');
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
.publish-tabs {
  width: auto;
}
.work-type-tabs {
  margin-bottom: 20px;
  border-bottom: 1px solid #e6e6e6;
}
.publish-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
}
.publish-item {
  cursor: pointer;
  transition: all 0.3s ease;
}
.publish-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}
.publish-cover {
  height: 180px;
  overflow: hidden;
  border-radius: 8px 8px 0 0;
}
.publish-cover img {
  width: 100%;
  height: 100%;
  transition: transform 0.3s ease;
}
.publish-item:hover .publish-cover img {
  transform: scale(1.05);
}
.publish-info {
  padding: 15px;
}
.publish-title {
  margin: 0 0 10px 0;
  font-size: 14px;
  font-weight: 600;
  color: #333;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}
.publish-stats {
  display: flex;
  justify-content: space-between;
  color: #666;
  font-size: 12px;
}
.publish-likes, .publish-comments {
  display: flex;
  align-items: center;
  gap: 3px;
}
</style>