<template>
  <div class="fashion-page">
    <Sidebar />
    <div class="main-content">
      <StepHeader subject="服装设计" step="服装上身" />
      <div class="tryon-panel">
        <!-- 给el-row加宽度，避免栅格布局失效 -->
        <el-row :gutter="20" class="tryon-row">
          <el-col :span="12">
            <h4 class="panel-title">选择模特</h4>
            <div class="model-list">
              <!-- v-for循环加key唯一性，避免Vue警告 -->
              <el-card v-for="(item, idx) in 3" :key="`model-${idx}`" class="model-card">
                <img :src="`https://picsum.photos/200/300?random=${idx+1}`" alt="模特" />
              </el-card>
            </div>
          </el-col>
          <el-col :span="12">
            <h4 class="panel-title">上身效果预览</h4>
            <div class="tryon-preview">
              <img src="https://picsum.photos/400/600?random=2" alt="上身效果" />
            </div>
          </el-col>
        </el-row>
        <el-button type="success" style="width:100%;margin-top:20px;">生成上身效果图</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
// 确保组件引入路径正确（FZSJ/ → views/ → components/，是2层../）
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
</script>

<style scoped>
/* 1. 根布局：必须加！否则页面空白 */
.fashion-page {
  display: flex;          /* 侧边栏+内容区横向排列 */
  height: 100vh;          /* 占满屏幕高度 */
  background-color: #1e1e2d; /* 深色背景，和其他页面统一 */
  color: #fff;            /* 文字白色，避免看不见 */
}

/* 2. 中间内容区：适配flex布局，加内边距 */
.main-content {
  flex: 1;                /* 占满剩余宽度 */
  padding: 20px;          /* 内边距，避免内容贴边 */
  overflow-y: auto;       /* 内容超出时滚动 */
}

/* 3. 栅格行：确保宽度100% */
.tryon-row {
  width: 100%;
}

/* 4. 标题样式：确保文字可见 */
.panel-title {
  color: #fff;
  margin: 0 0 10px 0;
  font-size: 16px;
}

/* 5. 模特列表：适配flex布局 */
.model-list {
  display: flex;
  gap: 10px;
  margin-top: 10px;
  flex-wrap: wrap; /* 防止溢出 */
}

/* 6. 模特卡片：加背景色，确保可见 */
.model-card {
  width: 150px;
  cursor: pointer;
  border: 2px solid transparent;
  background-color: #333344; /* 卡片背景色 */
  --el-card-header-padding: 0; /* 去掉卡片默认内边距 */
  --el-card-padding: 5px;     /* 减小卡片内边距 */
}

.model-card:hover {
  border-color: #42b983; /*  hover时绿色边框 */
}

.model-card img {
  width: 100%;
  height: auto;
  display: block; /* 去掉图片下方空白 */
}

/* 7. 预览区：深色背景，确保和页面统一 */
.tryon-preview {
  margin-top: 10px;
  background-color: #1e1e2d;
  padding: 20px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 400px; /* 最小高度，避免空白 */
}

.tryon-preview img {
  width: 100%;
  max-height: 400px;
  object-fit: contain;
}

/* 8. 面板样式：深色背景，加内边距 */
.tryon-panel {
  background-color: #282838;
  padding: 20px;
  border-radius: 8px;
  margin-top: 20px;
  color: #fff; /* 面板内文字白色 */
}

/* 9. 适配Element组件文字颜色（深度选择器） */
:deep(.el-card) {
  color: #fff;
  border: none; /* 去掉默认边框 */
}
</style>