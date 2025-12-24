<template>
  <div class="fashion-page">
    <Sidebar />

    <div class="main-content">
      <StepHeader subject="服装设计" step="灵感生成" />

      <el-row :gutter="20" class="core-layout">
        
        <!-- 左侧：控制面板 -->
        <el-col :span="7" class="left-col-container">
          <div class="control-panel-wrapper">
            
            <!-- 1. 上半部分：可独立滚动的设置区 -->
            <div class="scrollable-content">
              
              <!-- 创意描述 -->
              <div class="control-section">
                <h4 class="panel-title">创意描述</h4>
                <el-input
                  v-model="description"
                  type="textarea"
                  :rows="4"
                  placeholder="请描述您想生成的图片内容"
                  resize="none"
                />
              </div>

              <!-- 上传参考图 -->
              <div class="control-section">
                <h4 class="panel-title">上传参考图 (非必传)</h4>
                <input 
                  type="file" 
                  ref="fileInputRef" 
                  @change="handleFileChange" 
                  accept="image/png, image/jpeg" 
                  hidden 
                />
                <div class="upload-box" @click="triggerFileUpload">
                  <img v-if="imageUrl" :src="imageUrl" class="preview-image" alt="参考图预览"/>
                  <div v-else class="upload-placeholder">
                    <el-icon class="upload-icon"><UploadFilled /></el-icon>
                    <div class="upload-text">点击上传图片</div>
                  </div>
                </div>
              </div>

              <!-- 参考强度 -->
              <div class="control-section">
                <h4 class="panel-title">参考强度</h4>
                <div class="slider-item">
                  <span class="slider-label">提示词</span>
                  <el-slider v-model="promptStrength" :show-tooltip="false" />
                  <span class="slider-value">{{ promptStrength }}</span>
                </div>
                <div class="slider-item">
                  <span class="slider-label">图片</span>
                  <el-slider v-model="imageStrength" :show-tooltip="false" />
                  <span class="slider-value">{{ imageStrength }}</span>
                </div>
              </div>

              <!-- 尺寸比例 -->
              <div class="control-section">
                <h4 class="panel-title">尺寸比例</h4>
                <div class="ratio-selector">
                  <div 
                    v-for="ratio in ratios" 
                    :key="ratio.value"
                    class="ratio-box"
                    :class="{ active: selectedRatio === ratio.value }"
                    @click="selectedRatio = ratio.value"
                  >
                    <div class="ratio-icon">{{ ratio.icon }}</div>
                    <div class="ratio-label">{{ ratio.label }}</div>
                  </div>
                </div>
              </div>

              <!-- 生成数量 (紧跟在尺寸下方) -->
              <div class="control-section">
                <h4 class="panel-title">生成数量</h4>
                <el-input-number v-model="generationCount" :min="1" :max="10" controls-position="right" />
              </div>
              
              <!-- 底部垫高，防止最后一个元素贴底太近 -->
              <div style="height: 10px;"></div>
            </div>

            <!-- 2. 下半部分：绝对固定的底部按钮区 -->
            <div class="fixed-footer">
              <el-button class="generate-button">立即生成</el-button>
            </div>

          </div>
        </el-col>
        
        <!-- 右侧：展示区域 -->
        <el-col :span="17" class="right-col-container">
          <div class="display-area">
            <div class="display-tabs">
              <span class="tab-item active">全部</span>
              <span class="tab-item">图片</span>
              <span class="tab-item">视频</span>
            </div>
            <div class="results-grid">
              <div class="result-placeholder">
                您的灵感将在光影中绽放
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { UploadFilled } from '@element-plus/icons-vue'
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'

const description = ref('')
const fileInputRef = ref(null)
const imageUrl = ref(null)
const promptStrength = ref(50)
const imageStrength = ref(50)
const selectedRatio = ref('1:1')
const ratios = ref([
  { label: '1:1', value: '1:1', icon: '■' },
  { label: '3:4', value: '3:4', icon: '▮' },
  { label: '4:3', value: '4:3', icon: '▬' },
  { label: '9:16', value: '9:16', icon: '▮' },
  { label: '16:9', value: '16:9', icon: '▬' },
])
const generationCount = ref(1)

const triggerFileUpload = () => {
  fileInputRef.value.click()
}

const handleFileChange = (event) => {
  const file = event.target.files[0]
  if (file) {
    imageUrl.value = URL.createObjectURL(file)
  }
}
</script>

<style scoped>
/* 1. 全局布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #0c0c0e;
  color: #fff;
}
.main-content {
  flex: 1;
  padding: 20px;
  display: flex;
  flex-direction: column;
  overflow: hidden; /* 防止最外层出现滚动条 */
}
.core-layout {
  flex: 1;
  margin-top: 20px;
  height: calc(100% - 70px); /* 扣除头部高度 */
}
.left-col-container, .right-col-container {
  height: 100%;
}

/* 2. 左侧控制面板容器 - 关键样式 */
.control-panel-wrapper {
  background-color: #1a1a24;
  border-radius: 8px;
  height: 100%;
  display: flex;        /* 启用Flex布局 */
  flex-direction: column; /* 垂直排列 */
  overflow: hidden;     /* 确保圆角不被内部内容溢出破坏 */
}

/* 2.1 上部：可滚动区域 */
.scrollable-content {
  flex: 1;              /* 占据剩余所有空间 */
  overflow-y: auto;     /* 只有这个区域滚动 */
  padding: 20px;
  padding-bottom: 0;    /* 底部由元素间距控制 */
  
  /* 隐藏滚动条但保留功能 (可选) */
  scrollbar-width: thin;
  scrollbar-color: #3a3a4a #1a1a24;
}

/* 2.2 下部：固定按钮区域 */
.fixed-footer {
  flex-shrink: 0;       /* 禁止被压缩 */
  padding: 20px;
  background-color: #1a1a24;
  border-top: 1px solid #2a2a34;
  z-index: 10;          /* 确保在最上层 */
}

/* 组件样式优化 */
.control-section {
  margin-bottom: 24px;
}
.panel-title {
  color: #fff;
  margin: 0 0 12px 0;
  font-size: 14px;
  font-weight: 500;
}

/* 上传框 */
.upload-box {
  background-color: #101018;
  border: 2px dashed #3a3a4a;
  border-radius: 8px;
  height: 160px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-direction: column;
  cursor: pointer;
  transition: border-color 0.3s;
  overflow: hidden;
}
.upload-box:hover { border-color: #29d997; }
.upload-icon { font-size: 28px; color: #6a6a7a; margin-bottom: 8px; }
.upload-text { font-size: 13px; color: #888; }
.preview-image { width: 100%; height: 100%; object-fit: cover; }

/* 滑块 */
.slider-item { display: flex; align-items: center; gap: 12px; margin-bottom: 8px; }
.slider-label { flex-shrink: 0; width: 50px; font-size: 13px; color: #ccc; }
.slider-value { width: 25px; text-align: right; font-size: 13px; color: #fff; }

/* 尺寸选择 - 优化布局防止遮挡 */
.ratio-selector {
  display: flex;
  flex-wrap: wrap; /* 允许换行 */
  gap: 10px;       /* 间距 */
}
.ratio-box {
  flex: 1 1 calc(20% - 10px); /* 弹性宽度，减去间距 */
  min-width: 50px; /* 最小宽度，防止太窄 */
  padding: 10px 0;
  background-color: #101018;
  border: 1px solid #3a3a4a;
  border-radius: 6px;
  text-align: center;
  cursor: pointer;
  transition: all 0.2s;
}
.ratio-box:hover { border-color: #29d997; }
.ratio-box.active { border-color: #29d997; background-color: rgba(41, 217, 151, 0.15); }
.ratio-icon { font-size: 16px; margin-bottom: 4px; }
.ratio-label { font-size: 12px; transform: scale(0.9); }

/* 生成按钮 */
.generate-button {
  width: 100%;
  height: 42px;
  background: linear-gradient(90deg, #29d997, #42f7b8);
  color: #0c0c0e;
  border: none;
  font-size: 15px;
  font-weight: 700;
  border-radius: 6px;
  letter-spacing: 1px;
}
.generate-button:hover { opacity: 0.95; box-shadow: 0 0 10px rgba(41, 217, 151, 0.3); }

/* 右侧展示区域 (保持不变) */
.display-area { height: 100%; display: flex; flex-direction: column; }
.display-tabs { margin-bottom: 15px; display: flex; gap: 10px; }
.tab-item { padding: 6px 16px; border-radius: 6px; cursor: pointer; background-color: #1a1a24; font-size: 14px; color: #aaa; transition: 0.3s; }
.tab-item.active { background-color: #333344; color: #fff; }
.results-grid { flex: 1; background-color: #101018; border-radius: 8px; display: grid; place-content: center; }
.result-placeholder { color: #444; font-size: 16px; letter-spacing: 2px; }

/* Element Plus 样式覆盖 */
:deep(.el-textarea__inner), :deep(.el-input-number .el-input__inner) {
  background-color: #101018;
  border: 1px solid #3a3a4a;
  color: #fff;
  box-shadow: none;
}
:deep(.el-slider__bar) { background-color: #29d997; }
:deep(.el-slider__button) { border: 2px solid #29d997; background-color: #1a1a24; }
:deep(.el-input-number) { width: 100%; }
:deep(.el-input-number__decrease), :deep(.el-input-number__increase) {
  background: transparent;
  border-left: 1px solid #3a3a4a;
  color: #fff;
}
</style>
