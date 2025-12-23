<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <div class="page-header">
        <h2>功能梳理</h2>
        <div class="header-controls">
          <el-select v-model="categorySelect" placeholder="选择分类">
            <el-option label="功能分类1" value="category1" />
            <el-option label="功能分类2" value="category2" />
          </el-select>
          <el-select v-model="modelSelect" placeholder="选择模型">
            <el-option label="模型1" value="model1" />
            <el-option label="模型2" value="model2" />
          </el-select>
        </div>
      </div>
      
      <div class="main-content-area">
        <div class="left-panel">
          <div class="input-section">
            <h3>功能需求</h3>
            <el-input 
              v-model="functionText" 
              type="textarea" 
              placeholder="描述您需要梳理的功能需求" 
              :rows="4"
            ></el-input>
          </div>
          
          <div class="upload-section">
            <h3>上传参考文档</h3>
            <div class="upload-container">
              <el-upload
                class="upload-demo"
                drag
                action="#"
                multiple
                :file-list="fileList"
              >
                <i class="el-icon-upload"></i>
                <div class="el-upload__text">上传参考文档</div>
                <div class="el-upload__tip">支持多种格式</div>
              </el-upload>
            </div>
          </div>
          
          <div class="parameters-section">
            <h3>优先级设置</h3>
            <el-slider v-model="priorityLevel" :min="1" :max="5" show-input />
            
            <h3>功能类型</h3>
            <div class="function-type-buttons">
              <el-button type="primary" size="small" :class="{ 'active': functionType === 'core' }" @click="handleTypeChange('core')">核心功能</el-button>
              <el-button type="primary" size="small" :class="{ 'active': functionType === 'secondary' }" @click="handleTypeChange('secondary')">次要功能</el-button>
              <el-button type="primary" size="small" :class="{ 'active': functionType === 'enhancement' }" @click="handleTypeChange('enhancement')">增强功能</el-button>
            </div>
          </div>
          
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 1</el-tag>
            </div>
            <el-button type="success" size="large" style="width: 100%;" @click="startAnalysis" :loading="isGenerating">{{ isGenerating ? '梳理中...' : '开始梳理' }}</el-button>
          </div>
        </div>
        
        <div class="right-panel">
          <!-- 预览区域 -->
          <div class="preview-area">
            <!-- 梳理前状态 -->
            <el-empty v-if="!isGenerating && !analysisResult" description="暂无梳理内容" />
            
            <!-- 梳理中状态 -->
            <div v-else-if="isGenerating" class="generating-state">
              <el-icon class="loading-icon"><Loading /></el-icon>
              <div class="progress-container">
                <el-progress :percentage="generationProgress" :stroke-width="15" />
                <div class="progress-text">正在梳理功能... {{ generationProgress }}%</div>
              </div>
            </div>
            
            <!-- 梳理完成状态 -->
            <div v-else-if="analysisResult" class="generated-state">
              <div class="result-preview">
                <img :src="analysisResult" alt="梳理后的结果预览" class="result-image" />
                <div class="result-info">
                  <div class="info-item">优先级: {{ priorityLevel }}</div>
                  <div class="info-item">功能类型: {{ functionType === 'core' ? '核心功能' : functionType === 'secondary' ? '次要功能' : '增强功能' }}</div>
                  <div class="info-item">分类: {{ categorySelect || '未选择' }}</div>
                </div>
              </div>
              <div class="action-buttons">
                <el-button type="primary" size="small">导出报告</el-button>
                <el-button type="default" size="small" @click="startAnalysis">重新梳理</el-button>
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

const categorySelect = ref('')
const modelSelect = ref('')
const functionText = ref('')
const fileList = ref([])
const priorityLevel = ref(3)
const functionType = ref('core')

// 是否正在生成
const isGenerating = ref(false)

// 生成进度
const generationProgress = ref(0)

// 梳理结果
const analysisResult = ref('')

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

// 切换功能类型
const handleTypeChange = (type) => {
  functionType.value = type
  console.log('功能类型:', type)
}

// 开始梳理
const startAnalysis = () => {
  if (!functionText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  analysisResult.value = ''
  
  console.log('开始梳理:', {
    category: categorySelect.value,
    model: modelSelect.value,
    text: functionText.value,
    files: fileList.value,
    priority: priorityLevel.value,
    type: functionType.value
  })
  
  // 模拟生成过程
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isGenerating.value = false
      generationProgress.value = 100
      // 生成完成，创建模拟结果
      analysisResult.value = `https://picsum.photos/800/600?random=${Math.random()}`
      console.log('梳理完成')
    }
  }, 200)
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
  display: flex;
  flex-direction: column;
}

/* 预览区域 */
.preview-area {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #0a0a0f;
  padding: 2rem;
}

/* 生成中状态 */
.generating-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2rem;
  color: #ffffff;
}

.loading-icon {
  font-size: 4rem;
  color: #00e599;
  animation: spin 1s linear infinite;
}

.progress-container {
  text-align: center;
  width: 300px;
}

.progress-text {
  margin-top: 1rem;
  font-size: 1.1rem;
  color: #8a8a9a;
}

/* 梳理完成状态 */
.generated-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2rem;
  width: 100%;
}

.result-preview {
  background-color: #12121a;
  padding: 1.5rem;
  border-radius: 8px;
  width: 100%;
  max-width: 600px;
}

.result-image {
  width: 100%;
  border-radius: 4px;
  margin-bottom: 1rem;
}

.result-info {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
  padding: 1rem;
  background-color: #1a1a24;
  border-radius: 4px;
}

.info-item {
  color: #8a8a9a;
  font-size: 0.9rem;
}

.action-buttons {
  display: flex;
  gap: 1rem;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}
.input-section, .upload-section, .parameters-section {
  background-color: #12121a;
  padding: 20px;
  border-radius: 8px;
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
.function-type-buttons {
  display: flex;
  gap: 10px;
  margin-top: 10px;
}
.function-type-buttons .active {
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
</style>