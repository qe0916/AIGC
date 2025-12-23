<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <div class="page-header">
        <h2>视频剪辑</h2>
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
            <h3>剪辑需求</h3>
            <el-input 
              v-model="editingText" 
              type="textarea" 
              placeholder="描述您的视频剪辑需求，例如剪辑风格、节奏、特效等"
              :rows="4"
            ></el-input>
            <div class="tags-container">
              <el-tag type="success" effect="light">剪辑参考</el-tag>
              <el-tag type="info" effect="light">语音输入</el-tag>
            </div>
          </div>
          
          <div class="upload-section">
            <h3>上传视频素材</h3>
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
                <div class="el-upload__text">上传视频素材文件</div>
                <div class="el-upload__tip">从历史创作选择</div>
              </el-upload>
            </div>
          </div>
          
          <div class="parameters-section">
            <h3>剪辑风格</h3>
            <div class="aspect-ratio-buttons">
              <el-button type="primary" size="small" :class="{ 'active': editingStyle === 'cinematic' }" @click="handleStyleChange('cinematic')">电影感</el-button>
              <el-button type="primary" size="small" :class="{ 'active': editingStyle === 'fast' }" @click="handleStyleChange('fast')">快节奏</el-button>
              <el-button type="primary" size="small" :class="{ 'active': editingStyle === 'creative' }" @click="handleStyleChange('creative')">创意剪辑</el-button>
              <el-button type="primary" size="small" :class="{ 'active': editingStyle === 'minimalist' }" @click="handleStyleChange('minimalist')">极简</el-button>
            </div>
          </div>
          
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 5</el-tag>
            </div>
            <el-button type="success" size="large" style="width: 100%;" @click="startGenerate" :disabled="isGenerating">{{ isGenerating ? '生成中...' : '立即生成' }}</el-button>
          </div>
        </div>
        
        <div class="right-panel">
          <!-- 空闲状态 -->
          <div v-if="!isGenerating && !generatedResult" class="preview-area">
            <el-empty description="点击生成按钮开始创作" />
          </div>
          
          <!-- 生成中状态 -->
          <div v-else-if="isGenerating" class="preview-area">
            <div class="generating-container">
              <el-icon class="is-loading"><Loading /></el-icon>
              <el-progress :percentage="generationProgress" :stroke-width="6" />
            </div>
          </div>
          
          <!-- 生成完成状态 -->
          <div v-else-if="generatedResult" class="preview-area">
            <div class="result-container">
              <img :src="generatedResult" class="result-image">
              <div class="result-info">
                <div class="info-item"><span class="label">生成时间:</span><span class="value">{{ new Date().toLocaleString() }}</span></div>
                <div class="info-item"><span class="label">剪辑风格:</span><span class="value">{{ editingStyle === 'cinematic' ? '电影感' : editingStyle === 'fast' ? '快节奏' : editingStyle === 'creative' ? '创意剪辑' : '极简' }}</span></div>
                <div class="info-item"><span class="label">使用模型:</span><span class="value">{{ modelSelect === 'model1' ? '模型1' : '模型2' }}</span></div>
              </div>
            </div>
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
const editingText = ref('')
const fileList = ref([])
const editingStyle = ref('cinematic')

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

// 切换剪辑风格
const handleStyleChange = (style) => {
  editingStyle.value = style
  console.log('剪辑风格:', style)
}

// 开始生成
const startGenerate = () => {
  if (!editingText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  generatedResult.value = ''
  
  console.log('开始生成:', {
    style: styleSelect.value,
    model: modelSelect.value,
    text: editingText.value,
    files: fileList.value,
    editingStyle: editingStyle.value
  })
  
  // 模拟生成过程
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isGenerating.value = false
      generationProgress.value = 100
      generatedResult.value = `https://picsum.photos/800/400?random=${Math.random()}`
      console.log('生成完成')
    }
  }, 300)
}
</script>

<style scoped>
/* 预览区域 */
.preview-area {
  padding: 20px;
  min-height: 400px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

/* 生成中状态 */
.generating-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 40px 0;
  gap: 20px;
  width: 100%;
}

.is-loading {
  font-size: 48px;
  color: #0099ff;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

/* 生成完成状态 */
.result-container {
  width: 100%;
  padding: 20px;
  background-color: #1a1a24;
  border-radius: 8px;
}

.result-image {
  max-width: 100%;
  max-height: 300px;
  border-radius: 6px;
  margin-bottom: 20px;
  display: block;
  margin-left: auto;
  margin-right: auto;
}

.result-info {
  background-color: #12121a;
  border-radius: 6px;
  padding: 20px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
  padding: 5px 0;
  border-bottom: 1px solid #333;
}

.info-item:last-child {
  margin-bottom: 0;
  border-bottom: none;
}

.label {
  color: #999;
}

.value {
  color: #cccccc;
}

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

/* 确保生成按钮不会旋转 */
.generate-section .el-button {
  animation: none !important;
}
</style>