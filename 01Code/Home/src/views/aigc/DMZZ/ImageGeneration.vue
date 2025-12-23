<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="动漫制作" step="配图生成" />
      
      <div class="inspiration-panel">
        <el-form 
          label-width="100px" 
          :model="formData"
          class="config-form"
        >
          <!-- 风格类型选择 -->
          <el-form-item label="风格类型" prop="style">
            <el-select 
              v-model="formData.style" 
              placeholder="选择动漫风格类型"
              class="full-width-select"
              clearable
            >
              <el-option label="复古风" value="retro"></el-option>
              <el-option label="极简风" value="minimalist"></el-option>
              <el-option label="中国风" value="chinese"></el-option>
              <el-option label="赛博朋克" value="cyberpunk"></el-option>
              <el-option label="日系萌系" value="japanese-cute"></el-option>
            </el-select>
          </el-form-item>
          
          <!-- 配图关键词 -->
          <el-form-item label="配图关键词" prop="keywords">
            <el-input 
              v-model="formData.keywords" 
              placeholder="输入关键词，多个关键词用逗号分隔（例如：樱花,猫,二次元,夜晚）"
              type="textarea"
              :rows="4"
              class="keywords-input"
            ></el-input>
          </el-form-item>
          
          <!-- 参考素材上传 -->
          <el-form-item label="参考素材">
            <el-upload
              class="upload-demo"
              action="#"
              list-type="picture-card"
              :file-list="fileList"
              :on-preview="handlePreview"
              :on-remove="handleRemove"
              :before-upload="beforeUpload"
              :limit="3"
              :on-exceed="handleExceed"
            >
              <i class="el-icon-plus"></i>
              <div class="el-upload__text">点击上传参考图片<br/><small>支持jpg/png格式，单张不超过5MB</small></div>
            </el-upload>
          </el-form-item>
        </el-form>
        
        <el-button 
          type="success" 
          class="generate-btn"
          :loading="isGenerating"
          @click="generateImage"
          :disabled="!formData.style || !formData.keywords"
        >
          <i class="el-icon-magic-stick"></i> 生成配图
        </el-button>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>
          <i class="el-icon-picture-outline"></i> 配图预览
        </h3>
        <el-button 
          type="text" 
          class="clear-preview-btn"
          @click="clearPreview"
          v-if="previewImage"
        >
          <i class="el-icon-refresh-left"></i> 清空预览
        </el-button>
      </div>
      
      <div class="preview-content">
        <!-- 预览图片 -->
        <img 
          v-if="previewImage" 
          :src="previewImage" 
          alt="动漫配图预览" 
          class="preview-image"
          @load="imageLoaded"
        />
        
        <!-- 占位提示 -->
        <div v-else class="preview-placeholder">
          <i class="el-icon-picture-outline icon-placeholder"></i>
          <p>{{ placeholderText }}</p>
        </div>
        
        <!-- 生成状态提示 -->
        <div v-if="isGenerating" class="generating-tips">
          <el-progress type="circle" :percentage="generateProgress" :width="80" />
          <p>正在生成配图，请稍候...</p>
        </div>
      </div>
      
      <!-- 操作按钮 -->
      <div class="preview-actions" v-if="previewImage">
        <el-button type="primary" size="small" @click="downloadImage">
          <i class="el-icon-download"></i> 下载图片
        </el-button>
        <el-button type="default" size="small" @click="regenerateImage">
          <i class="el-icon-refresh"></i> 重新生成
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

// 表单数据
const formData = reactive({
  style: '',
  keywords: ''
})

// 上传文件列表
const fileList = ref([])

// 生成状态
const isGenerating = ref(false)
const generateProgress = ref(0)
const previewImage = ref('')
const placeholderText = ref('上传素材后生成')

// 文件移除事件
const handleRemove = (file, uploadFiles) => {
  fileList.value = uploadFiles
  ElMessage.info(`已移除 ${file.name}`)
}

// 文件预览事件
const handlePreview = (file) => {
  console.log('预览文件：', file)
  // 可实现图片预览弹窗
}

// 文件超出限制
const handleExceed = (files, uploadFiles) => {
  ElMessage.warning(`当前限制选择3张图片，本次选择了${files.length}张，共选择了${files.length + uploadFiles.length}张`)
}

// 上传前校验
const beforeUpload = (file) => {
  const isImage = file.type === 'image/jpeg' || file.type === 'image/png'
  const isLt5M = file.size / 1024 / 1024 < 5

  if (!isImage) {
    ElMessage.error('只能上传JPG/PNG格式的图片!')
    return false
  }
  if (!isLt5M) {
    ElMessage.error('图片大小不能超过5MB!')
    return false
  }
  return true
}

// 生成配图
const generateImage = () => {
  isGenerating.value = true
  generateProgress.value = 0
  placeholderText.value = '生成中...'
  
  // 模拟生成进度
  const progressTimer = setInterval(() => {
    generateProgress.value += Math.floor(Math.random() * 10)
    if (generateProgress.value >= 100) {
      generateProgress.value = 100
      clearInterval(progressTimer)
      
      // 模拟生成完成
      setTimeout(() => {
        // 这里替换为实际生成的图片URL
        previewImage.value = 'https://picsum.photos/800/1000?random=' + Math.random()
        isGenerating.value = false
        ElMessage.success('配图生成成功！')
      }, 1000)
    }
  }, 300)
}

// 图片加载完成
const imageLoaded = () => {
  placeholderText.value = '上传素材后生成'
}

// 清空预览
const clearPreview = () => {
  ElMessageBox.confirm(
    '确定要清空预览图片吗？',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    previewImage.value = ''
    ElMessage.success('已清空预览图片')
  })
}

// 下载图片
const downloadImage = () => {
  const link = document.createElement('a')
  link.href = previewImage.value
  link.download = `动漫配图_${Date.now()}.png`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  ElMessage.success('图片下载成功！')
}

// 重新生成
const regenerateImage = () => {
  previewImage.value = ''
  generateImage()
}
</script>

<style scoped>
/* 整体布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  overflow: hidden;
}

/* 中间内容区 */
.main-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
}

/* 配置面板 */
.inspiration-panel {
  background-color: #282838;
  padding: 24px;
  border-radius: 12px;
  margin-top: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
}

/* 表单样式 */
.config-form {
  margin-bottom: 24px;
}

.full-width-select {
  width: 100%;
}

.keywords-input {
  width: 100%;
}

/* 生成按钮 */
.generate-btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
  border-radius: 8px;
  background: linear-gradient(135deg, #67c23a 0%, #52c41a 100%);
  border: none;
  transition: all 0.3s;
}

.generate-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(82, 196, 26, 0.3);
}

.generate-btn:disabled {
  background: #444;
  cursor: not-allowed;
  transform: none;
  box-shadow: none;
}

/* 上传组件样式 */
.upload-demo {
  --el-upload-text-color: #ccc;
}

:deep(.el-upload--picture-card) {
  width: 100%;
  height: 120px;
  background-color: #333;
  border: 1px dashed #555;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #ccc;
}

:deep(.el-upload-list--picture-card .el-upload-list__item) {
  background-color: #333;
}

/* 预览区域 */
.preview-area {
  width: 420px;
  background-color: #282838;
  padding: 24px;
  display: flex;
  flex-direction: column;
  border-left: 1px solid #333;
  overflow-y: auto;
}

.preview-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  margin-bottom: 20px;
}

.preview-header h3 {
  margin: 0;
  display: flex;
  align-items: center;
  gap: 8px;
  color: #fff;
}

.clear-preview-btn {
  color: #67c23a;
  font-size: 14px;
}

.preview-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  width: 100%;
}

.preview-placeholder {
  width: 350px;
  height: 450px;
  background-color: #1e1e2d;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #ccc;
  border-radius: 8px;
  border: 1px dashed #444;
}

.icon-placeholder {
  font-size: 48px;
  margin-bottom: 16px;
  color: #555;
}

.preview-image {
  width: 350px;
  height: auto;
  max-height: 600px;
  border-radius: 8px;
  object-fit: contain;
  background-color: #1e1e2d;
}

.generating-tips {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #ccc;
  gap: 16px;
}

/* 预览操作按钮 */
.preview-actions {
  display: flex;
  gap: 12px;
  margin-top: 20px;
  width: 100%;
  justify-content: center;
}

/* 滚动条样式优化 */
::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}

::-webkit-scrollbar-track {
  background: #282838;
}

::-webkit-scrollbar-thumb {
  background: #555;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #67c23a;
}
</style>