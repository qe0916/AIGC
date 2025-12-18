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
          <!-- 右侧内容区域 -->
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import { ref } from 'vue'

const categorySelect = ref('')
const modelSelect = ref('')
const functionText = ref('')
const fileList = ref([])
const priorityLevel = ref(3)
const functionType = ref('core')

// 是否正在生成
const isGenerating = ref(false)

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
  console.log('开始梳理:', {
    category: categorySelect.value,
    model: modelSelect.value,
    text: functionText.value,
    files: fileList.value,
    priority: priorityLevel.value,
    type: functionType.value
  })
  
  // 模拟生成过程
  setTimeout(() => {
    isGenerating.value = false
    console.log('梳理完成')
    // 这里可以添加生成完成后的逻辑，比如更新预览内容
  }, 2000)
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