<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <div class="page-header">
        <h2>配图生成</h2>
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
            <h3>配图描述</h3>
            <el-input 
              v-model="imageText" 
              type="textarea" 
              placeholder="描述您想生成的图片内容，或者是您的灵感创意关键词"
              :rows="4"
            ></el-input>
            <div class="tags-container">
              <el-tag type="success" effect="light">图片参考</el-tag>
              <el-tag type="info" effect="light">语音输入</el-tag>
            </div>
          </div>
          
          <div class="upload-section">
            <h3>上传参考图</h3>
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
                <div class="el-upload__text">上传参考图</div>
                <div class="el-upload__tip">从历史创作选择</div>
              </el-upload>
            </div>
          </div>
          
          <div class="parameters-section">
            <h3>图片尺寸</h3>
            <div class="aspect-ratio-buttons">
              <el-button type="primary" size="small" :class="{ 'active': aspectRatio === '1:1' }" @click="handleRatioChange('1:1')">1:1</el-button>
              <el-button type="primary" size="small" :class="{ 'active': aspectRatio === '4:3' }" @click="handleRatioChange('4:3')">4:3</el-button>
              <el-button type="primary" size="small" :class="{ 'active': aspectRatio === '16:9' }" @click="handleRatioChange('16:9')">16:9</el-button>
              <el-button type="primary" size="small" :class="{ 'active': aspectRatio === '3:4' }" @click="handleRatioChange('3:4')">3:4</el-button>
              <el-button type="primary" size="small" :class="{ 'active': aspectRatio === '9:16' }" @click="handleRatioChange('9:16')">9:16</el-button>
            </div>
          </div>
          
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 2</el-tag>
            </div>
            <el-button type="success" size="large" style="width: 100%;" @click="startGenerate" :loading="isGenerating">{{ isGenerating ? '生成中...' : '立即生成' }}</el-button>
          </div>
        </div>
        
        <div class="right-panel">
          <!-- 右侧内容区域 -->
          <div class="preview-area">
            <template v-if="!generatedResult && !isGenerating">
              <el-empty description="暂无生成内容" />
            </template>
            
            <template v-else-if="isGenerating">
              <div class="generating-container">
                <el-icon class="loading-icon"><Loading /></el-icon>
                <p>正在生成中...</p>
                <el-progress :percentage="generationProgress" :stroke-width="8" :show-text="true" />
              </div>
            </template>
            
            <template v-else-if="generatedResult">
              <div class="result-container">
                <img :src="generatedResult" alt="生成结果" class="result-image" />
                <div class="result-info">
                  <div class="info-item">
                    <span class="label">格式:</span>
                    <span class="value">JPG</span>
                  </div>
                  <div class="info-item">
                    <span class="label">分辨率:</span>
                    <span class="value">800×600</span>
                  </div>
                  <div class="info-item">
                    <span class="label">标签:</span>
                    <span class="value">图片, 配图, AI生成</span>
                  </div>
                </div>
                <div class="result-actions">
                  <el-button type="primary" @click="startGenerate">重新生成</el-button>
                  <el-button type="default">下载</el-button>
                </div>
              </div>
            </template>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import { ref } from 'vue'
import { Loading } from '@element-plus/icons-vue'

const styleSelect = ref('')
const modelSelect = ref('')
const activeTab = ref('all')
const imageText = ref('')
const fileList = ref([])
const aspectRatio = ref('1:1')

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

// 切换尺寸比例
const handleRatioChange = (ratio) => {
  aspectRatio.value = ratio
  console.log('尺寸比例:', ratio)
}

// 开始生成
const startGenerate = () => {
  if (!imageText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  console.log('开始生成:', {
    style: styleSelect.value,
    model: modelSelect.value,
    text: imageText.value,
    files: fileList.value,
    ratio: aspectRatio.value
  })
  
  // 模拟生成过程，带有进度跟踪
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isGenerating.value = false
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

/* 预览区域样式 */
.preview-area {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

/* 生成中容器样式 */
.generating-container {
  text-align: center;
  color: #fff;
}

/* 加载图标样式 */
.loading-icon {
  font-size: 48px;
  color: #67c23a;
  animation: spin 1.5s infinite linear;
  margin-bottom: 20px;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

/* 结果容器样式 */
.result-container {
  width: 100%;
  max-width: 800px;
}

/* 结果图片样式 */
.result-image {
  width: 100%;
  height: auto;
  border-radius: 8px;
  margin-bottom: 20px;
}

/* 结果信息样式 */
.result-info {
  background-color: #1a1a24;
  padding: 15px;
  border-radius: 8px;
  margin-bottom: 20px;
}

.info-item {
  display: flex;
  margin-bottom: 10px;
}

.info-item:last-child {
  margin-bottom: 0;
}

.info-item .label {
  width: 80px;
  color: #888;
}

.info-item .value {
  color: #fff;
  flex: 1;
}

/* 结果操作按钮样式 */
.result-actions {
  display: flex;
  gap: 10px;
  justify-content: flex-end;
}
</style>