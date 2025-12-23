<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <div class="page-header">
        <h2>细节修改</h2>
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
      
      <div class="main-content-area">
        <div class="left-panel">
          <div class="input-section">
            <h3>修改需求</h3>
            <el-input 
              v-model="modifyText" 
              type="textarea" 
              placeholder="描述您需要修改的细节内容" 
              :rows="4"
            ></el-input>
          </div>
          
          <div class="upload-section">
            <h3>上传原始文件</h3>
            <div class="upload-container">
              <el-upload
                class="upload-demo"
                drag
                action="#"
                multiple
                :file-list="fileList"
              >
                <i class="el-icon-upload"></i>
                <div class="el-upload__text">上传需要修改的文件</div>
                <div class="el-upload__tip">支持多种格式</div>
              </el-upload>
            </div>
          </div>
          
          <div class="parameters-section">
            <h3>修改范围</h3>
            <el-checkbox-group v-model="modifyScope">
              <el-checkbox label="颜色" name="scope"></el-checkbox>
              <el-checkbox label="形状" name="scope"></el-checkbox>
              <el-checkbox label="纹理" name="scope"></el-checkbox>
              <el-checkbox label="布局" name="scope"></el-checkbox>
            </el-checkbox-group>
            
            <h3>精细度</h3>
            <el-slider v-model="precisionLevel" :min="1" :max="5" show-input />
          </div>
          
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 1</el-tag>
            </div>
            <el-button type="success" size="large" style="width: 100%;" @click="startModify" :loading="isGenerating">{{ isGenerating ? '修改中...' : '开始修改' }}</el-button>
          </div>
        </div>
        
        <div class="right-panel">
          <!-- 预览区域 -->
          <div class="preview-area">
            <!-- 修改前状态 -->
            <el-empty v-if="!isGenerating && !modifiedResult" description="暂无修改内容" />
            
            <!-- 修改中状态 -->
            <div v-else-if="isGenerating" class="generating-state">
              <el-icon class="loading-icon"><Loading /></el-icon>
              <div class="progress-container">
                <el-progress :percentage="generationProgress" :stroke-width="15" />
                <div class="progress-text">正在修改细节... {{ generationProgress }}%</div>
              </div>
            </div>
            
            <!-- 修改完成状态 -->
            <div v-else-if="modifiedResult" class="generated-state">
              <div class="result-preview">
                <img :src="modifiedResult" alt="修改后的结果预览" class="result-image" />
                <div class="result-info">
                  <div class="info-item">修改范围: {{ modifyScope.join(', ') || '无' }}</div>
                  <div class="info-item">精细度: {{ precisionLevel }}</div>
                  <div class="info-item">风格: {{ styleSelect || '未选择' }}</div>
                </div>
              </div>
              <div class="action-buttons">
                <el-button type="primary" size="small">下载结果</el-button>
                <el-button type="default" size="small" @click="startModify">重新修改</el-button>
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
const modifyText = ref('')
const fileList = ref([])
const modifyScope = ref([])
const precisionLevel = ref(3)

// 是否正在生成
const isGenerating = ref(false)

// 生成进度
const generationProgress = ref(0)

// 修改结果
const modifiedResult = ref('')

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

// 开始修改
const startModify = () => {
  if (!modifyText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  modifiedResult.value = ''
  
  console.log('开始修改:', {
    style: styleSelect.value,
    model: modelSelect.value,
    text: modifyText.value,
    files: fileList.value,
    scope: modifyScope.value,
    precision: precisionLevel.value
  })
  
  // 模拟生成过程
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isGenerating.value = false
      generationProgress.value = 100
      // 生成完成，创建模拟结果
      modifiedResult.value = `https://picsum.photos/800/600?random=${Math.random()}`
      console.log('修改完成')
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

/* 修改完成状态 */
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
.generate-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.consumption-info {
  text-align: center;
}
</style>