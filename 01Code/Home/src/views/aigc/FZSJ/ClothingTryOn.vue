<template>
  <div class="fashion-page">
    <Sidebar />
    <div class="main-content">
      <StepHeader subject="服装设计" step="服装上身" />
      <el-row :gutter="20" class="page-layout">
        <!-- 左侧：控制面板 -->
        <el-col :span="8">
          <!-- 🟢 改造点 1: 增加了一个外层容器，用于实现 "flex" 布局 -->
          <div class="control-panel-wrapper">
            <!-- 🟢 改造点 2: 这是可以上下滑动的内容区域 -->
            <div class="control-panel-scrollable">
              <!-- 上传服装 -->
              <div class="control-section">
                <h4 class="panel-title">上传服装</h4>
                <!-- 🟢 改造点 3: 使用 el-upload 组件实现真实上传 -->
                <el-upload
                  class="uploader"
                  drag
                  action="#"
                  :show-file-list="false"
                  :on-success="handleClothingSuccess"
                  :before-upload="beforeImageUpload"
                >
                  <img v-if="clothingImageUrl" :src="clothingImageUrl" class="upload-preview-img" />
                  <div v-else>
                    <el-icon class="upload-icon"><UploadFilled /></el-icon>
                    <div class="upload-text">点击或拖拽上传服装</div>
                    <div class="upload-subtext">支持 JPG/PNG 格式</div>
                  </div>
                </el-upload>
              </div>

              <!-- 上传参考图 -->
              <div class="control-section">
                <h4 class="panel-title">上传参考图</h4>
                <el-upload
                  class="uploader"
                  drag
                  action="#"
                  :show-file-list="false"
                  :on-success="handleReferenceSuccess"
                  :before-upload="beforeImageUpload"
                >
                  <img v-if="referenceImageUrl" :src="referenceImageUrl" class="upload-preview-img" />
                  <div v-else>
                    <el-icon class="upload-icon"><UploadFilled /></el-icon>
                    <div class="upload-text">点击或拖拽上传参考图</div>
                  </div>
                </el-upload>
              </div>

              <!-- 参数设置 -->
              <div class="control-section">
                <h4 class="panel-title">参数设置</h4>
                <div class="slider-item">
                  <span class="slider-label">提示词参考</span>
                  <el-slider v-model="promptStrength" :show-tooltip="false" />
                  <span class="slider-value">{{ promptStrength }}</span>
                </div>
                <div class="slider-item">
                  <span class="slider-label">图片参考</span>
                  <el-slider v-model="imageStrength" :show-tooltip="false" />
                  <span class="slider-value">{{ imageStrength }}</span>
                </div>
              </div>

              <!-- 生成数量 -->
              <div class="control-section">
                <h4 class="panel-title">生成数量</h4>
                <el-input-number v-model="generationCount" :min="1" :max="10" />
              </div>
            </div>

            <!-- 🟢 改造点 4: 这是固定在底部的按钮区域 -->
            <div class="generate-section">
              <el-button class="generate-button">立即生成</el-button>
            </div>
          </div>
        </el-col>

        <!-- 右侧：展示区域 -->
        <el-col :span="16">
          <div class="display-area">
            <div class="display-tabs">
              <span class="tab-item active">图片</span>
              <span class="tab-item">视频</span>
            </div>
            <div class="tryon-preview">
              <div class="preview-placeholder">生成结果将在此处显示</div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { UploadFilled } from '@element-plus/icons-vue';
import { ElMessage } from 'element-plus';
import Sidebar from '../../../components/aigc/Sidebar.vue';
import StepHeader from '../../../components/aigc/StepHeader.vue';

const promptStrength = ref(50);
const imageStrength = ref(50);
const generationCount = ref(1);

// 🟢 改造点 5: 新增用于图片预览的 ref
const clothingImageUrl = ref('');
const referenceImageUrl = ref('');

// 上传成功的回调
const handleClothingSuccess = (response, uploadFile) => {
  // 使用本地 blob URL 进行预览
  clothingImageUrl.value = URL.createObjectURL(uploadFile.raw);
};
const handleReferenceSuccess = (response, uploadFile) => {
  referenceImageUrl.value = URL.createObjectURL(uploadFile.raw);
};

// 上传前的校验
const beforeImageUpload = (rawFile) => {
  if (rawFile.type !== 'image/jpeg' && rawFile.type !== 'image/png') {
    ElMessage.error('图片必须是 JPG 或 PNG 格式!');
    return false;
  } else if (rawFile.size / 1024 / 1024 > 5) { // 限制大小为 5MB
    ElMessage.error('图片大小不能超过 5MB!');
    return false;
  }
  return true;
};
</script>

<style scoped>
/* 1. 整体布局 */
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
  overflow: hidden; /* 防止外层也出现滚动条 */
}
.page-layout {
  flex: 1;
  min-height: 0; /* flex 布局下的子元素高度塌陷问题 */
}
.el-col {
  height: 100%;
}

/* 🟢 2. 左侧控制面板 (核心改造) */
.control-panel-wrapper {
  background-color: #1e1e2d;
  border-radius: 8px;
  height: 100%;
  display: flex;
  flex-direction: column; /* 垂直布局 */
  overflow: hidden; /* 隐藏内部滚动条 */
}
.control-panel-scrollable {
  flex: 1; /* 占满除按钮外的所有空间 */
  overflow-y: auto; /* 内容超出时，出现垂直滚动条 */
  padding: 20px;
}
/* 隐藏滚动条但保留滚动功能 (适用于 Webkit 内核浏览器) */
.control-panel-scrollable::-webkit-scrollbar {
    width: 0;
    height: 0;
}
.control-section {
  margin-bottom: 25px;
}
.panel-title {
  color: #fff;
  margin: 0 0 15px 0;
  font-size: 14px;
}

/* 🟢 3. 上传框样式 (核心改造) */
.uploader {
  width: 100%;
}
/* 深度选择器，修改 Element Plus 内部样式 */
:deep(.el-upload) {
  width: 100%;
}
:deep(.el-upload-dragger) {
  width: 100%;
  background-color: #161622;
  border: 2px dashed #3a3a4a;
  /* 🟢 核心修改：将上下的 padding 从 20px 增加到 40px 或你喜欢的值 */
  padding: 40px 10px; 
  transition: border-color 0.3s;
  /* 确保内部元素垂直排列 */
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

:deep(.el-upload-dragger:hover) {
  border-color: #29d997;
}
.upload-icon {
  font-size: 32px;
  color: #6a6a7a;
  margin-bottom: 10px;
}
.upload-text {
  font-size: 14px;
}
.upload-subtext {
  font-size: 12px;
  color: #888;
}
/* 新增：上传后预览图样式 */
.upload-preview-img {
  width: 100%;
  height: 100%;
  object-fit: cover; /* 覆盖整个区域，不变形 */
}

/* 4. 滑块样式 */
.slider-item { display: flex; align-items: center; gap: 15px; }
.slider-label { flex-shrink: 0; width: 70px; font-size: 14px; }
.slider-value { width: 30px; text-align: right; }

/* 🟢 5. 生成按钮区域 (核心改造) */
.generate-section {
  padding: 20px;
  background-color: #1e1e2d; /* 和面板背景色一致 */
  box-shadow: 0 -5px 10px -5px rgba(0, 0, 0, 0.2); /* 顶部加一点阴影，更有层次感 */
}
.generate-button {
  width: 100%;
  height: 45px;
  background-color: #29d997;
  color: #161622;
  border: none;
  font-size: 16px;
  font-weight: bold;
}
.generate-button:hover {
  background-color: #22c58b;
  color: #161622;
}

/* 6. 右侧展示区域 */
.display-area { height: 100%; display: flex; flex-direction: column; }
.display-tabs { margin-bottom: 15px; }
.tab-item { padding: 8px 16px; margin-right: 10px; border-radius: 6px; cursor: pointer; background-color: #282838; font-size: 14px; }
.tab-item.active, .tab-item:hover { background-color: #383848; }
.tryon-preview { flex: 1; background-color: #1e1e2d; border-radius: 8px; display: flex; align-items: center; justify-content: center; }
.preview-placeholder { color: #6a6a7a; font-size: 16px; }

/* 7. Element Plus 深度样式覆盖 */
:deep(.el-slider__bar) { background-color: #29d997; }
:deep(.el-slider__runway) { background-color: #4a4a5a; }
:deep(.el-slider__button) { border-color: #29d997; }
:deep(.el-input-number) { width: 100%; }
:deep(.el-input__inner) { background-color: #161622; border-color: #3a3a4a; color: #fff; text-align: center; }
</style>
