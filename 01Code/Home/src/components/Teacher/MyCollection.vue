<!-- src/components/Teacher/MyCollection.vue -->
<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>我的收藏</span>
        <div class="section-controls">
          <el-select v-model="collectionType" size="small" placeholder="收藏类型">
            <el-option label="全部" value="all" />
            <el-option label="课程" value="course" />
            <el-option label="作品" value="works" />
            <el-option label="模型" value="models" />
            <el-option label="笔记" value="notes" />
          </el-select>
          <el-select v-model="collectionSort" size="small" placeholder="排序">
            <el-option label="最新收藏" value="latest" />
            <el-option label="最早收藏" value="oldest" />
          </el-select>
        </div>
      </div>
    </template>

    <div class="collection-grid">
      <el-card v-for="i in 6" :key="i" class="collection-item">
        <div class="collection-cover">
          <el-image :src="`https://picsum.photos/200/200?random=${i+30}`" fit="cover" />
        </div>
        <div class="collection-info">
          <h5 class="collection-title">
            {{ collectionType === 'course' ? 'AIGC进阶课程' : 
              collectionType === 'works' ? 'AI绘画作品' : 
              collectionType === 'models' ? 'Stable Diffusion模型' : 
              collectionType === 'notes' ? 'AIGC学习笔记' : '收藏内容' }} - {{ i }}
          </h5>
          <div class="collection-meta">
            <span class="collection-time">收藏于 {{ 2025 - Math.floor(i/2) }}-{{ 10 + i%2 }}-{{ 10 + i%3 }}</span>
            <el-button size="mini" type="text" class="remove-btn" @click="removeCollection(i)">取消收藏</el-button>
          </div>
        </div>
      </el-card>
    </div>
  </el-card>
</template>

<script setup>
import { ref } from 'vue';
import { ElMessage } from 'element-plus';

// 收藏类型/排序响应式数据
const collectionType = ref('all');
const collectionSort = ref('latest');

// 取消收藏方法
const removeCollection = (id) => {
  ElMessage.success(`已取消收藏第 ${id} 条内容`);
};
</script>

<style scoped>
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
.collection-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
}
.collection-item {
  cursor: pointer;
  transition: all 0.3s ease;
}
.collection-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}
.collection-cover {
  height: 180px;
  overflow: hidden;
  border-radius: 8px 8px 0 0;
}
.collection-cover img {
  width: 100%;
  height: 100%;
  transition: transform 0.3s ease;
}
.collection-item:hover .collection-cover img {
  transform: scale(1.05);
}
.collection-info {
  padding: 15px;
}
.collection-title {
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
.collection-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #666;
  font-size: 12px;
}
.remove-btn {
  color: #ff4d4f;
}
</style>