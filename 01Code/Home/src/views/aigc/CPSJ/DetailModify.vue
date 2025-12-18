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
          <!-- 右侧内容区域 -->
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
const modifyText = ref('')
const fileList = ref([])
const modifyScope = ref([])
const precisionLevel = ref(3)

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

// 开始修改
const startModify = () => {
  if (!modifyText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  console.log('开始修改:', {
    style: styleSelect.value,
    model: modelSelect.value,
    text: modifyText.value,
    files: fileList.value,
    scope: modifyScope.value,
    precision: precisionLevel.value
  })
  
  // 模拟生成过程
  setTimeout(() => {
    isGenerating.value = false
    console.log('修改完成')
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
.generate-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.consumption-info {
  text-align: center;
}
</style>