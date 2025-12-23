<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="游戏艺术" step="宣传物料" />
      <div class="inspiration-panel">
        <div class="panel-header">
          <i class="el-icon-video-camera"></i>
          <span>宣传片生成设置</span>
        </div>
        <el-form label-width="100px" class="form-content">
          <el-form-item label="宣传类型" class="form-item">
            <el-select 
              v-model="style" 
              placeholder="选择类型"
              class="form-select"
              :disabled="isGenerating"
            >
              <el-option label="游戏宣传片" value="game-film"></el-option> 
              <el-option label="剧情宣传片" value="story"></el-option>
              <el-option label="游戏实机演示" value="game"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="游戏主题" class="form-item">
            <el-input 
              v-model="keywords" 
              placeholder="输入游戏核心主题（例如：赛博朋克冒险、仙侠世界）"
              class="form-input"
              :disabled="isGenerating"
            />
          </el-form-item>
          <el-form-item label="参考素材" class="form-item">
            <div class="upload-wrapper">
              <el-upload 
                action="#" 
                list-type="picture-card"
                :disabled="isGenerating"
                :on-preview="handlePreview"
                :on-remove="handleRemove"
                class="upload-component"
              >
                <i class="el-icon-plus upload-icon"></i>
              </el-upload>
              <div class="upload-tips">
                <i class="el-icon-info"></i>
                <span>支持上传参考图片/视频素材，格式：jpg/png/mp4，单文件≤10MB</span>
              </div>
            </div>
          </el-form-item>
        </el-form>
        <el-button 
          type="success" 
          class="generate-btn"
          :loading="isGenerating"
          :disabled="!style || !keywords || isGenerating"
          @click="generateVideo"
        >
          <i class="el-icon-video-play"></i>
          {{ isGenerating ? '生成中...' : '生成宣传片' }}
        </el-button>
      </div>
    </div>
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3><i class="el-icon-s-preview"></i> 宣传片预览</h3>
      </div>
      <div class="preview-content">
        <div 
          class="preview-placeholder" 
          v-if="!previewUrl"
        >
          <div class="placeholder-content">
            <i class="el-icon-picture-outline"></i>
            <p>上传素材后生成预览</p>
            <p class="tips">支持实时预览宣传片效果</p>
          </div>
        </div>
        <div class="preview-video" v-else>
          <video 
            :src="previewUrl" 
            controls
            class="preview-video-player"
          >
            您的浏览器不支持视频播放
          </video>
        </div>
      </div>
      <div class="preview-actions" v-if="previewUrl">
        <el-button type="text" class="preview-btn"><i class="el-icon-download"></i> 下载</el-button>
        <el-button type="text" class="preview-btn"><i class="el-icon-edit"></i> 编辑</el-button>
        <el-button type="text" class="preview-btn"><i class="el-icon-share"></i> 分享</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref } from 'vue'

const style = ref('')
const keywords = ref('')
const isGenerating = ref(false)
const previewUrl = ref('')

// 生成宣传片
const generateVideo = async () => {
  if (!style.value || !keywords.value) return
  
  isGenerating.value = true
  
  // 模拟生成延迟
  await new Promise(resolve => setTimeout(resolve, 2000))
  
  // 模拟生成预览链接（实际项目中替换为真实视频地址）
  previewUrl.value = '#'
  
  isGenerating.value = false
}

// 上传文件预览
const handlePreview = (file) => {
  console.log('预览文件：', file)
}

// 移除上传文件
const handleRemove = (file, fileList) => {
  console.log('移除文件：', file, fileList)
}
</script>

<style scoped>
/* 基础布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  font-family: 'Microsoft YaHei', sans-serif;
}

/* 主内容区 */
.main-content {
  flex: 1;
  padding: 30px;
  overflow-y: auto;
}

/* 生成设置面板 */
.inspiration-panel {
  background-color: #282838;
  border-radius: 12px;
  margin-top: 20px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
  border: 1px solid #333;
  transition: all 0.3s ease;
  overflow: hidden;
}

.inspiration-panel:hover {
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.4);
  transform: translateY(-2px);
}

/* 面板头部 */
.panel-header {
  padding: 16px 20px;
  background-color: #2c2c40;
  border-bottom: 1px solid #333;
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: 600;
}

.panel-header i {
  color: #67c23a;
  font-size: 18px;
}

/* 表单内容区 */
.form-content {
  padding: 20px;
}

/* 表单项样式 */
.form-item {
  margin-bottom: 20px;
}

/* 选择框和输入框样式 */
.form-select, .form-input {
  width: 100%;
  border-radius: 8px;
  transition: all 0.2s ease;
}

/* 上传区域样式 */
.upload-wrapper {
  width: 100%;
}

.upload-component {
  --el-upload-picture-card-size: 100px;
}

.upload-icon {
  font-size: 24px;
  color: #ccc;
}

.upload-tips {
  margin-top: 10px;
  font-size: 12px;
  color: #aaa;
  display: flex;
  align-items: center;
  gap: 5px;
}

/* 生成按钮样式 */
.generate-btn {
  width: 100%;
  margin: 0 20px 20px;
  padding: 12px 10px;
  height: 48px;
  border-radius: 8px;
  font-size: 16px;
  font-weight: 500;
  transition: all 0.2s ease;
}

.generate-btn:hover:not(:disabled) {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(67, 181, 129, 0.3);
}

/* 右侧预览区 */
.preview-area {
  width: 420px;
  background-color: #282838;
  padding: 0;
  display: flex;
  flex-direction: column;
  border-left: 1px solid #333;
}

/* 预览区头部 */
.preview-header {
  padding: 16px 20px;
  background-color: #2c2c40;
  border-bottom: 1px solid #333;
  width: 100%;
}

.preview-header h3 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  display: flex;
  align-items: center;
  gap: 8px;
}

/* 预览内容区 */
.preview-content {
  flex: 1;
  padding: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
}

/* 预览占位符 */
.preview-placeholder {
  width: 360px;
  height: 420px;
  background-color: #1e1e2d;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #ccc;
  border: 1px dashed #444;
  transition: all 0.3s ease;
}

.preview-placeholder:hover {
  border-color: #67c23a;
  background-color: #222233;
}

.placeholder-content {
  text-align: center;
  padding: 20px;
}

.placeholder-content i {
  font-size: 48px;
  margin-bottom: 15px;
  color: #888;
}

.placeholder-content p {
  margin: 0 0 8px 0;
  font-size: 14px;
}

.placeholder-content .tips {
  font-size: 12px;
  color: #888;
}

/* 视频预览样式 */
.preview-video {
  width: 360px;
  border-radius: 8px;
  overflow: hidden;
  background-color: #000;
}

.preview-video-player {
  width: 100%;
  height: 420px;
  object-fit: cover;
}

/* 预览操作按钮 */
.preview-actions {
  padding: 15px 20px;
  border-top: 1px solid #333;
  display: flex;
  justify-content: center;
  gap: 20px;
}

.preview-btn {
  color: #ccc;
  font-size: 14px;
  transition: all 0.2s ease;
}

.preview-btn:hover {
  color: #67c23a;
}

/* Element组件深度样式 */
:deep(.el-form-item__label) {
  color: #fff !important;
  font-size: 14px;
  font-weight: 500;
}

:deep(.el-input), :deep(.el-select) {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444;
  --el-input-hover-border-color: #666;
}

:deep(.el-input__inner), :deep(.el-select__wrapper) {
  padding: 12px 15px;
  font-size: 14px;
  border-radius: 8px;
}

:deep(.el-textarea__inner) {
  background-color: #333344;
  color: #fff;
  border-color: #444;
  border-radius: 8px;
}

:deep(.el-select-dropdown) {
  background-color: #282838;
  border-color: #444;
}

:deep(.el-select-dropdown__item) {
  color: #fff;
}

:deep(.el-select-dropdown__item:hover) {
  background-color: #333344;
}

:deep(.el-upload--picture-card) {
  background-color: #333344;
  border: 1px dashed #444;
  border-radius: 8px;
}

:deep(.el-upload--picture-card:hover) {
  border-color: #67c23a;
}

/* 响应式适配 */
@media (max-width: 1200px) {
  .preview-area {
    width: 360px;
  }
  
  .preview-placeholder, .preview-video {
    width: 300px;
    height: 380px;
  }
  
  .preview-video-player {
    height: 380px;
  }
}

@media (max-width: 768px) {
  .fashion-page {
    flex-direction: column;
  }
  
  .preview-area {
    width: 100%;
    height: 400px;
  }
  
  .main-content {
    padding: 15px;
  }
}
</style>