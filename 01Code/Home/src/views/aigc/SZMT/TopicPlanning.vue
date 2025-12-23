<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <div class="page-header">
        <h2>选题策划</h2>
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
            <h3>选题描述</h3>
            <el-input 
              v-model="topicText" 
              type="textarea" 
              placeholder="描述您想策划的主题内容，或者是您的灵感创意关键词"
              :rows="4"
            ></el-input>
            <div class="tags-container">
              <el-tag type="success" effect="light">主题参考</el-tag>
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
            <h3>主题类型</h3>
            <div class="aspect-ratio-buttons">
              <el-button type="primary" size="small" :class="{ 'active': topicType === 'type1' }" @click="handleTopicTypeChange('type1')">类型1</el-button>
              <el-button type="primary" size="small" :class="{ 'active': topicType === 'type2' }" @click="handleTopicTypeChange('type2')">类型2</el-button>
              <el-button type="primary" size="small" :class="{ 'active': topicType === 'type3' }" @click="handleTopicTypeChange('type3')">类型3</el-button>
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
          <!-- 生成中状态 -->
          <div v-if="isGenerating" class="generating-container">
            <el-icon class="loading-icon"><Loading /></el-icon>
            <h3>正在生成选题策划...</h3>
            <el-progress :percentage="generationProgress" :stroke-width="6" :show-text="true" />
          </div>
          
          <!-- 生成结果状态 -->
          <div v-else-if="generatedResult" class="result-container">
            <div class="result-preview">
              <img :src="generatedResult" alt="生成的选题策划" />
            </div>
            <div class="result-info">
              <h3>选题策划已生成</h3>
              <div class="metadata">
                <p><strong>生成时间：</strong>{{ new Date().toLocaleString() }}</p>
                <p><strong>风格：</strong>{{ styleSelect === 'style1' ? '风格1' : '风格2' }}</p>
                <p><strong>模型：</strong>{{ modelSelect === 'model1' ? '模型1' : '模型2' }}</p>
                <p><strong>主题类型：</strong>{{ topicType === 'type1' ? '类型1' : topicType === 'type2' ? '类型2' : '类型3' }}</p>
              </div>
              <div class="action-buttons">
                <el-button type="primary" @click="startGenerate">重新生成</el-button>
                <el-button @click="downloadResult">下载</el-button>
              </div>
            </div>
          </div>
          
          <!-- 空闲状态 -->
          <div v-else class="empty-container">
            <el-empty description="点击生成按钮开始创作" />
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
const topicText = ref('')
const fileList = ref([])
const topicType = ref('type1')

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

// 切换主题类型
const handleTopicTypeChange = (type) => {
  topicType.value = type
  console.log('主题类型:', type)
}

// 开始生成
const startGenerate = () => {
  if (!topicText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  generatedResult.value = ''
  
  console.log('开始生成:', {
    style: styleSelect.value,
    model: modelSelect.value,
    text: topicText.value,
    files: fileList.value,
    type: topicType.value
  })
  
  // 模拟生成过程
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

// 下载结果
const downloadResult = () => {
  if (generatedResult.value) {
    // 创建一个临时的下载链接
    const link = document.createElement('a')
    link.href = generatedResult.value
    link.download = `选题策划_${new Date().getTime()}.png`
    link.click()
  }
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
/* 生成状态样式 */
.generating-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  padding: 40px;
}

.loading-icon {
  font-size: 48px;
  animation: spin 1s linear infinite;
  margin-bottom: 20px;
  color: #67c23a;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.generating-container h3 {
  margin-bottom: 20px;
  color: #fff;
}

/* 结果容器样式 */
.result-container {
  padding: 20px;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.result-preview {
  flex: 1;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #1a1a24;
  border-radius: 8px;
  margin-bottom: 20px;
  overflow: hidden;
}

.result-preview img {
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
}

.result-info {
  background-color: #1a1a24;
  padding: 20px;
  border-radius: 8px;
}

.result-info h3 {
  margin-bottom: 15px;
  color: #fff;
}

.metadata {
  margin-bottom: 20px;
}

.metadata p {
  margin-bottom: 10px;
  color: #666;
}

.metadata p strong {
  color: #999;
}

.action-buttons {
  display: flex;
  gap: 10px;
}

/* 空闲状态样式 */
.empty-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  padding: 40px;
}

/* 进度条样式 */
.el-progress {
  width: 100%;
  margin-top: 20px;
}

.el-progress__bar {
  height: 6px;
  border-radius: 3px;
  background-color: #1a1a24;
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