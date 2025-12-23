<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="视觉传达" step="Logo设计" />
      <div class="inspiration-panel">
        <el-form label-width="100px" class="logo-form">
          <el-form-item label="Logo类型" prop="style">
            <el-select 
              v-model="style" 
              placeholder="选择类型"
              class="form-select"
            >
              <el-option label="文字" value="retro"></el-option>
              <el-option label="缩写" value="minimalist"></el-option>
              <el-option label="图形" value="chinese"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="Logo关键词" prop="keywords">
            <el-input 
              v-model="keywords" 
              placeholder="输入关键词，多个关键词用逗号分隔"
              class="form-input"
              maxlength="50"
              show-word-limit
            ></el-input>
          </el-form-item>
          
          <el-form-item label="参考素材" prop="reference">
            <el-upload 
              action="#" 
              list-type="picture-card"
              :limit="3"
              :on-exceed="handleExceed"
              class="upload-component"
            >
              <i class="el-icon-plus"></i>
              <div class="el-upload__tip" slot="tip">
                最多上传3张参考图片，支持JPG/PNG格式
              </div>
            </el-upload>
          </el-form-item>
        </el-form>
        
        <el-button 
          type="success" 
          class="generate-btn"
          :disabled="!style || !keywords"
          @click="handleGenerate"
        >
          <i class="el-icon-refresh-right"></i> 生成Logo
        </el-button>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>Logo预览</h3>
        <el-button 
          type="text" 
          size="small" 
          class="preview-clear"
          @click="clearPreview"
        >
          <i class="el-icon-delete"></i> 清空
        </el-button>
      </div>
      
      <div class="preview-content">
        <div v-if="!previewUrl" class="preview-placeholder">
          <div class="placeholder-icon">
            <i class="el-icon-picture-outline"></i>
          </div>
          <p>生成Logo后在此处预览</p>
          <p class="placeholder-tip">支持在线编辑和下载</p>
        </div>
        
        <img v-else :src="previewUrl" alt="Logo预览" class="preview-image">
      </div>
      
      <div v-if="previewUrl" class="preview-actions">
        <el-button type="primary" size="small" class="preview-btn">
          <i class="el-icon-edit"></i> 编辑
        </el-button>
        <el-button type="default" size="small" class="preview-btn">
          <i class="el-icon-download"></i> 下载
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

// 处理上传数量超出限制
const handleExceed = () => {
  ElMessage.warning('最多只能上传3张参考图片')
}

// 生成Logo按钮点击事件
const handleGenerate = () => {
  // 模拟生成过程
  ElMessage.info('正在生成Logo，请稍候...')
  
  // 模拟异步生成
  setTimeout(() => {
    previewUrl.value = 'https://picsum.photos/300/300' // 占位图
    ElMessage.success('Logo生成成功！')
  }, 1500)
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
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.logo-form {
  margin-bottom: 24px;
}

.form-select, .form-input {
  width: 100%;
}

.form-input {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444455;
}

.upload-component {
  --el-upload-bg-color: #333344;
  --el-upload-border-color: #444455;
}

.generate-btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.generate-btn:not(:disabled):hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 15px rgba(64, 158, 255, 0.3);
}

/* 预览区样式 */
.preview-area {
  width: 420px;
  background-color: #282838;
  padding: 24px;
  display: flex;
  flex-direction: column;
  border-left: 1px solid #333344;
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
  font-size: 64px;
  margin-bottom: 16px;
  color: #555;
}

.preview-placeholder p {
  margin: 4px 0;
}

.placeholder-tip {
  font-size: 12px;
  color: #777;
}

.preview-image {
  width: 340px;
  height: 380px;
  object-fit: contain;
  border-radius: 8px;
  background-color: #1e1e2d;
}

.preview-actions {
  display: flex;
  gap: 12px;
  justify-content: center;
  width: 100%;
}

.preview-btn {
  padding: 8px 20px;
  border-radius: 6px;
}

/* 响应式适配 */
@media (max-width: 1200px) {
  .preview-area {
    width: 360px;
  }
  
  .preview-placeholder, .preview-image {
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
</style>