<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <div class="page-header">
        <h2>视频制作</h2>
        <div class="header-controls">
          <el-select v-model="styleSelect" placeholder="选择风格">
            <el-option label="风格1" value="style1" />
            <el-option label="风格2" value="style2" />
          </el-select>
          <el-select v-model="modelSelect" placeholder="选择模型">
            <el-option label="模型1" value="model1" />
            <el-option label="模型2" value="model2" />
          </el-select>
        </div>
      </div>
      
      <div class="content-tabs">
        <el-tabs v-model="activeTab">
          <el-tab-pane label="全部" name="all"></el-tab-pane>
          <el-tab-pane label="图片" name="images"></el-tab-pane>
          <el-tab-pane label="视频" name="videos"></el-tab-pane>
          <el-tab-pane label="音乐" name="music"></el-tab-pane>
          <el-tab-pane label="3D" name="3d"></el-tab-pane>
        </el-tabs>
      </div>
      
      <div class="main-content-area">
        <div class="left-panel">
          <div class="input-section">
            <h3>视频描述</h3>
            <el-input 
              v-model="videoText" 
              type="textarea" 
              placeholder="描述您想生成的视频内容，或者是您的灵感创意关键词"
              :rows="4"
            ></el-input>
            <div class="tags-container">
              <el-tag type="success" effect="light">视频参考</el-tag>
              <el-tag type="info" effect="light">语音输入</el-tag>
            </div>
          </div>
          
          <div class="upload-section">
            <h3>上传参考素材</h3>
            <div class="upload-container">
              <el-upload
                class="upload-demo"
                drag
                action="#"
                multiple
                :file-list="fileList"
                :on-success="handleUploadSuccess"
                :on-error="handleUploadError"
              >
                <i class="el-icon-upload"></i>
                <div class="el-upload__text">上传参考图片或视频</div>
                <div class="el-upload__tip">从历史创作选择</div>
              </el-upload>
            </div>
          </div>
          
          <div class="parameters-section">
            <h3>视频时长</h3>
            <el-slider v-model="videoDuration" :min="1" :max="60" show-input />
            
            <h3>分辨率</h3>
            <div class="aspect-ratio-buttons">
              <el-button type="primary" size="small" :class="{ 'active': resolution === '720p' }" @click="handleResolutionChange('720p')">720p</el-button>
              <el-button type="primary" size="small" :class="{ 'active': resolution === '1080p' }" @click="handleResolutionChange('1080p')">1080p</el-button>
              <el-button type="primary" size="small" :class="{ 'active': resolution === '4k' }" @click="handleResolutionChange('4k')">4K</el-button>
            </div>
          </div>
          
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 5</el-tag>
            </div>
            <el-button type="success" size="large" style="width: 100%;" @click="startGenerate" :loading="isGenerating">{{ isGenerating ? '生成中...' : '立即生成' }}</el-button>
          </div>
        </div>
        
        <div class="right-panel">
          <!-- 右侧内容区域 -->
          <div v-if="isGenerating" class="generating-container">
            <div class="loading-spinner">
              <el-icon class="is-loading"><Loading /></el-icon>
              <span>正在生成视频...</span>
            </div>
            <el-progress :percentage="generationProgress" :stroke-width="20" :show-text="true" />
          </div>
          <div v-else-if="generatedResult" class="result-container">
            <div class="preview-area">
              <img :src="generatedResult" alt="视频预览" class="result-image">
            </div>
            <div class="result-info">
              <div class="info-item">
                <span class="label">生成时间:</span>
                <span class="value">{{ new Date().toLocaleString() }}</span>
              </div>
              <div class="info-item">
                <span class="label">视频时长:</span>
                <span class="value">{{ videoDuration }}秒</span>
              </div>
              <div class="info-item">
                <span class="label">分辨率:</span>
                <span class="value">{{ resolution }}</span>
              </div>
            </div>
          </div>
          <div v-else class="empty-container">
            <el-empty description="点击'立即生成'按钮开始生成视频" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import { ref } from 'vue'

const styleSelect = ref('')
const modelSelect = ref('')
const activeTab = ref('all')
const videoText = ref('')
const fileList = ref([])
const videoDuration = ref(10)
const resolution = ref('1080p')

// 是否正在生成
const isGenerating = ref(false)
// 生成进度
const generationProgress = ref(0)
// 生成结果
const generatedResult = ref('')

// 文件上传成功处理
const handleUploadSuccess = (response, file, fileList) => {
  console.log('文件上传成功:', response, file)
  // 这里可以添加文件上传成功后的逻辑
}

// 文件上传失败处理
const handleUploadError = (error, file, fileList) => {
  console.log('文件上传失败:', error, file)
  // 这里可以添加文件上传失败后的逻辑
}

// 切换分辨率
const handleResolutionChange = (res) => {
  resolution.value = res
  console.log('分辨率:', res)
}

// 开始生成
const startGenerate = () => {
  if (!videoText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  generatedResult.value = ''
  
  console.log('开始生成:', {
    style: styleSelect.value,
    model: modelSelect.value,
    text: videoText.value,
    files: fileList.value,
    duration: videoDuration.value,
    resolution: resolution.value
  })
  
  // 模拟生成过程，使用setInterval来更新进度
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isGenerating.value = false
      generationProgress.value = 100
      generatedResult.value = `https://picsum.photos/800/600?random=${Math.random()}`
      console.log('生成完成')
    }
  }, 300)
}
</script>

<style scoped>
.simple-page {
  display: flex;
  height: 100vh;
  background-color: #0a0a0f;
  color: #fff;
}
.main-content {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
.header-controls {
  display: flex;
  gap: 10px;
}
.content-tabs {
  margin-bottom: 20px;
}
.main-content-area {
  display: flex;
  gap: 20px;
}
.left-panel {
  width: 350px;
  display: flex;
  flex-direction: column;
  gap: 20px;
}
.right-panel {
  flex: 1;
  background-color: #12121a;
  border-radius: 8px;
}
.input-section, .upload-section, .parameters-section {
  background-color: #12121a;
  padding: 20px;
  border-radius: 8px;
}
.tags-container {
  margin-top: 10px;
  display: flex;
  gap: 10px;
}
.upload-container {
  margin-top: 10px;
  background-color: #1a1a24;
  border: 1px dashed #444;
  border-radius: 4px;
  padding: 20px;
  text-align: center;
}
.parameters-section h3 {
  margin-top: 20px;
  margin-bottom: 10px;
  font-size: 14px;
}
.aspect-ratio-buttons {
  display: flex;
  gap: 10px;
  margin-top: 10px;
}
.aspect-ratio-buttons .active {
  background-color: #67c23a;
  border-color: #67c23a;
}
.generate-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.consumption-info {
  text-align: center;
}
/* 生成状态相关样式 */
.generating-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 40px;
  height: 100%;
}

.loading-spinner {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 20px;
  font-size: 16px;
  color: #fff;
}

.loading-spinner .el-icon {
  font-size: 20px;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

/* 结果容器样式 */
.result-container {
  display: flex;
  flex-direction: column;
  padding: 20px;
  height: 100%;
}

.preview-area {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #1a1a24;
  border-radius: 8px;
  margin-bottom: 20px;
  overflow: hidden;
}

.result-image {
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
  border-radius: 4px;
}

.result-info {
  display: flex;
  flex-direction: column;
  gap: 10px;
  padding: 15px;
  background-color: #1a1a24;
  border-radius: 8px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 14px;
}

.info-item .label {
  color: #999;
}

.info-item .value {
  color: #fff;
  font-weight: 500;
}

/* 空状态容器样式 */
.empty-container {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100%;
  padding: 40px;
}

/* 进度条样式 */
.el-progress {
  width: 100%;
  margin: 20px 0;
}

.el-progress__bar {
  height: 6px;
  border-radius: 3px;
}

.el-progress__bar-inner {
  background-color: #67c23a;
  border-radius: 3px;
}

.el-progress__text {
  color: #fff;
  font-size: 14px;
}
</style>