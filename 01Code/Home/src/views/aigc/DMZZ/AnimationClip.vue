<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="动漫制作" step="动画剪辑" />
      <div class="inspiration-panel">
        <el-form label-width="100px" class="animation-form">
          <el-form-item label="剪辑类型" prop="style">
            <el-select 
              v-model="style" 
              placeholder="选择类型"
              class="form-select"
              :disabled="isUploading"
            >
              <el-option label="原创" value="original"></el-option>
              <el-option label="翻唱" value="cover"></el-option>
              <el-option label="改编" value="remake"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="剪辑主题" prop="keywords">
            <el-input 
              v-model="keywords" 
              placeholder="输入剪辑主题，例如：热血战斗、治愈日常、科幻冒险"
              class="form-input"
              maxlength="80"
              show-word-limit
              :disabled="isUploading"
            ></el-input>
          </el-form-item>
          
          <el-form-item label="参考素材" prop="reference">
            <el-upload 
              action="#" 
              list-type="picture-card"
              :limit="5"
              :on-exceed="handleExceed"
              :disabled="isUploading"
              class="upload-component"
              accept=".mp4,.mov,.avi,.jpg,.png"
            >
              <i class="el-icon-plus"></i>
              <div class="el-upload__tip" slot="tip">
                最多上传5个素材，支持视频(MP4/MOV/AVI)和图片(JPG/PNG)格式
              </div>
            </el-upload>
          </el-form-item>
        </el-form>
        
        <el-button 
          type="success" 
          class="generate-btn"
          :disabled="!style || !keywords || isUploading"
          @click="handleGenerate"
          :loading="isGenerating"
        >
          <i class="el-icon-video-camera"></i> {{ isGenerating ? '生成中...' : '生成动画' }}
        </el-button>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>动画预览</h3>
        <el-button 
          type="text" 
          size="small" 
          class="preview-clear"
          @click="clearPreview"
          v-if="previewUrl"
        >
          <i class="el-icon-delete"></i> 清空
        </el-button>
      </div>
      
      <div class="preview-content">
        <div v-if="!previewUrl" class="preview-placeholder">
          <div class="placeholder-icon">
            <i class="el-icon-film"></i>
          </div>
          <p>生成动画后在此处预览</p>
          <p class="placeholder-tip">支持在线预览、编辑和导出</p>
        </div>
        
        <div v-else class="preview-video-container">
          <video 
            :src="previewUrl" 
            controls 
            class="preview-video"
            poster="https://picsum.photos/300/200"
          >
            您的浏览器不支持视频播放
          </video>
        </div>
      </div>
      
      <div v-if="previewUrl" class="preview-actions">
        <el-button type="primary" size="small" class="preview-btn">
          <i class="el-icon-edit"></i> 编辑剪辑
        </el-button>
        <el-button type="default" size="small" class="preview-btn">
          <i class="el-icon-download"></i> 导出视频
        </el-button>
        <el-button type="info" size="small" class="preview-btn">
          <i class="el-icon-share"></i> 分享
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

// 响应式数据
const style = ref('')
const keywords = ref('')
const previewUrl = ref('')
const isUploading = ref(false)
const isGenerating = ref(false)

// 处理上传数量超出限制
const handleExceed = () => {
  ElMessage.warning('最多只能上传5个素材文件')
}

// 生成动画按钮点击事件
const handleGenerate = () => {
  isGenerating.value = true
  ElMessage.info('正在生成动画剪辑，请稍候...')
  
  // 模拟异步生成过程
  setTimeout(() => {
    // 模拟视频预览地址
    previewUrl.value = 'https://www.w3school.com.cn/i/movie.mp4'
    isGenerating.value = false
    ElMessage.success('动画剪辑生成成功！')
  }, 2000)
}

// 清空预览
const clearPreview = () => {
  previewUrl.value = ''
  ElMessage.info('已清空预览内容')
}
</script>

<style scoped>
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  overflow: hidden;
}

/* 主内容区样式 */
.main-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
}

.inspiration-panel {
  background-color: #282838;
  padding: 28px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2);
}

.animation-form {
  margin-bottom: 24px;
}

.form-select, .form-input {
  width: 100%;
}

/* 自定义表单控件样式 */
.form-input {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444455;
  --el-input-hover-border-color: #666677;
}

.form-select {
  --el-select-bg-color: #333344;
  --el-select-text-color: #fff;
  --el-select-border-color: #444455;
  --el-select-hover-border-color: #666677;
}

.upload-component {
  --el-upload-bg-color: #333344;
  --el-upload-border-color: #444455;
  margin-top: 8px;
}

.generate-btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
  border-radius: 8px;
  transition: all 0.3s ease;
  font-weight: 500;
}

.generate-btn:not(:disabled):hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 18px rgba(72, 202, 228, 0.3);
}

/* 预览区样式 */
.preview-area {
  width: 420px;
  background-color: #282838;
  padding: 24px;
  display: flex;
  flex-direction: column;
  border-left: 1px solid #333344;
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
  font-size: 18px;
  font-weight: 600;
  color: #e5e5e5;
  display: flex;
  align-items: center;
  gap: 8px;
}

.preview-header h3::before {
  content: '';
  display: inline-block;
  width: 4px;
  height: 18px;
  background-color: #48cae4;
  border-radius: 2px;
}

.preview-clear {
  color: #999;
  font-size: 12px;
}

.preview-clear:hover {
  color: #ff4d4f;
}

.preview-content {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
  min-height: 380px;
}

.preview-placeholder {
  width: 340px;
  height: 380px;
  background-color: #1e1e2d;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #666;
  border: 1px dashed #444455;
  transition: all 0.3s ease;
}

.placeholder-icon {
  font-size: 72px;
  margin-bottom: 20px;
  color: #555;
}

.preview-placeholder p {
  margin: 6px 0;
  text-align: center;
}

.placeholder-tip {
  font-size: 12px;
  color: #777;
  margin-top: 12px;
}

.preview-video-container {
  width: 340px;
  height: 380px;
  background-color: #000;
  border-radius: 8px;
  overflow: hidden;
}

.preview-video {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.preview-actions {
  display: flex;
  gap: 10px;
  justify-content: center;
  width: 100%;
  flex-wrap: wrap;
}

.preview-btn {
  padding: 8px 16px;
  border-radius: 6px;
  transition: all 0.2s ease;
}

/* 响应式适配 */
@media (max-width: 1200px) {
  .preview-area {
    width: 360px;
  }
  
  .preview-placeholder, 
  .preview-video-container {
    width: 300px;
    height: 340px;
  }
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
  background: #444455;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #555566;
}

/* 加载状态动画 */
:deep(.el-button--loading .el-icon-loading) {
  margin-right: 8px;
}
</style>