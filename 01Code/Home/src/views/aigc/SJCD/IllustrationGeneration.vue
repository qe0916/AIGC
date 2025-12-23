<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="视觉传达" step="插画生成" />
      <div class="inspiration-panel">
        <el-form label-width="100px" :inline="false" class="illustration-form">
          <el-form-item label="插画风格">
            <el-select v-model="style" placeholder="选择风格" class="form-select">
              <el-option label="复古" value="retro"></el-option>
              <el-option label="简约" value="minimalist"></el-option>
              <el-option label="浪漫" value="chinese"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="插画关键词">
            <el-input 
              v-model="keywords" 
              placeholder="输入关键词，多个关键词用逗号分隔" 
              class="form-input"
              type="textarea"
              :rows="3"
            ></el-input>
          </el-form-item>
          <el-form-item label="参考素材">
            <el-upload 
              action="#" 
              list-type="picture-card" 
              class="upload-component"
              :limit="3"
            >
              <i class="el-icon-plus"></i>
            </el-upload>
          </el-form-item>
        </el-form>
        <el-button type="success" class="generate-btn" icon="el-icon-magic-stick">生成插画</el-button>
      </div>
    </div>
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3><i class="el-icon-picture"></i> 插画预览</h3>
        <el-divider direction="horizontal" style="margin: 10px 0;"></el-divider>
      </div>
      <div class="preview-content">
        <div class="preview-placeholder">
          <div class="placeholder-content">
            <i class="el-icon-picture-outline"></i>
            <p>上传素材后生成插画预览</p>
          </div>
        </div>
      </div>
      <!-- 新增操作按钮 -->
      <div class="preview-actions">
        <el-button type="primary" size="small" icon="el-icon-download" disabled>下载</el-button>
        <el-button type="default" size="small" icon="el-icon-refresh" disabled>刷新</el-button>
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
</script>

<style scoped>
/* 整体布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  gap: 16px; /* 增加间距 */
  padding: 16px;
  box-sizing: border-box;
}

/* 中间内容区 */
.main-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto; /* 内容超出时滚动 */
}

/* 表单面板 */
.inspiration-panel {
  background-color: #282838;
  padding: 24px;
  border-radius: 12px;
  margin-top: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
}

/* 表单样式 */
.illustration-form {
  margin-bottom: 24px;
}

.form-select, .form-input {
  width: 100%;
}

/* 上传组件 */
.upload-component {
  --el-upload-picture-card-size: 120px;
}

/* 生成按钮 */
.generate-btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
  border-radius: 8px;
  background: linear-gradient(135deg, #67c23a 0%, #52c41a 100%);
  border: none;
}

.generate-btn:hover {
  background: linear-gradient(135deg, #5daf34 0%, #4ab216 100%);
}

/* 预览区域 */
.preview-area {
  width: 420px;
  background-color: #282838;
  padding: 20px;
  border-radius: 12px;
  display: flex;
  flex-direction: column;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
  margin-right: 8px;
}

.preview-header {
  width: 100%;
  text-align: center;
}

.preview-content {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 16px;
}

.preview-placeholder {
  width: 320px;
  height: 420px;
  background-color: #1e1e2d;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #ccc;
  border: 2px dashed #444;
  transition: all 0.3s ease;
}

.preview-placeholder:hover {
  border-color: #67c23a;
  color: #67c23a;
}

.placeholder-content {
  text-align: center;
}

.placeholder-content i {
  font-size: 48px;
  margin-bottom: 16px;
  display: block;
}

.placeholder-content p {
  font-size: 14px;
  line-height: 1.5;
}

/* 预览区操作按钮 */
.preview-actions {
  display: flex;
  justify-content: space-between;
  padding: 16px;
  margin-top: auto;
}

/* 响应式适配 */
@media (max-width: 1200px) {
  .fashion-page {
    flex-direction: column;
    height: auto;
  }
  
  .preview-area {
    width: 100%;
    margin-right: 0;
    margin-top: 20px;
  }
  
  .preview-placeholder {
    width: 100%;
    max-width: 400px;
    margin: 0 auto;
  }
}

/* 美化分割线 */
:deep(.el-divider__text) {
  color: #ccc;
}

/* 美化表单标签 */
:deep(.el-form-item__label) {
  color: #eee;
}

/* 美化输入框 */
:deep(.el-input__inner), :deep(.el-textarea__inner) {
  background-color: #333;
  border-color: #444;
  color: #fff;
}

:deep(.el-input__inner:focus), :deep(.el-textarea__inner:focus) {
  border-color: #67c23a;
}

/* 美化选择器 */
:deep(.el-select .el-input__inner) {
  background-color: #333;
  border-color: #444;
  color: #fff;
}

:deep(.el-select-dropdown) {
  background-color: #282838;
  border-color: #444;
}

:deep(.el-select-dropdown__item) {
  color: #fff;
}

:deep(.el-select-dropdown__item:hover) {
  background-color: #383848;
}
</style>