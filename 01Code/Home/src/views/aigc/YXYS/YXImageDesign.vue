<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="游戏艺术" step="形象设计" />
      <div class="inspiration-panel">
        <div class="panel-header">
          <h2>形象设计设置</h2>
          <p class="panel-desc">自定义游戏角色、卡牌或武器设计，上传参考素材生成专属作品</p>
        </div>
        <el-form label-width="100px" class="design-form">
          <el-form-item label="作品类型">
            <el-select v-model="style" placeholder="选择类型" class="form-select">
              <el-option label="角色" value="character"></el-option>
              <el-option label="卡牌" value="card"></el-option>
              <el-option label="武器" value="weapon"></el-option>
              <el-option label="道具" value="prop"></el-option>
              <el-option label="场景物件" value="scene-item"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="作品名称">
            <el-input 
              v-model="keywords" 
              placeholder="输入名称（例如：暗黑骑士、魔法卡牌、激光剑）"
              class="form-input"
              clearable
            ></el-input>
          </el-form-item>
          <el-form-item label="参考素材">
            <div class="upload-wrapper">
              <el-upload 
                action="#" 
                list-type="picture-card"
                :auto-upload="false"
                class="image-uploader"
              >
                <div class="upload-plus">
                  <i class="el-icon-plus"></i>
                  <p class="upload-text">点击上传参考图片</p>
                </div>
              </el-upload>
              <p class="upload-tip">支持JPG/PNG格式，单张不超过5MB，最多上传3张</p>
            </div>
          </el-form-item>
        </el-form>
        <el-button 
          type="success" 
          class="generate-btn"
          icon="el-icon-brush"
          :disabled="!style || !keywords"
        >
          生成作品
        </el-button>
      </div>
    </div>
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3><i class="el-icon-picture"></i> 作品预览</h3>
        <el-divider direction="horizontal"></el-divider>
      </div>
      <div class="preview-content">
        <div class="preview-placeholder" v-if="!previewImage">
          <div class="placeholder-content">
            <i class="el-icon-s-tools icon-lg"></i>
            <p class="placeholder-text">完成设置并点击生成</p>
            <p class="placeholder-subtext">作品将在此处实时预览</p>
          </div>
        </div>
      </div>
      <div class="preview-controls" v-if="previewImage">
        <el-button size="small" icon="el-icon-download">下载</el-button>
        <el-button size="small" icon="el-icon-refresh">刷新</el-button>
        <el-button size="small" icon="el-icon-edit">编辑</el-button>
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
const previewImage = ref('')
</script>

<style scoped>
/* 基础布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  font-family: 'Inter', sans-serif;
}

/* 主内容区 */
.main-content {
  flex: 1;
  padding: 30px;
  overflow-y: auto;
}

/* 面板样式 */
.inspiration-panel {
  background-color: #282838;
  padding: 30px;
  border-radius: 12px;
  margin-top: 20px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
  transition: all 0.3s ease;
}

.inspiration-panel:hover {
  box-shadow: 0 6px 25px rgba(0, 0, 0, 0.4);
}

.panel-header {
  margin-bottom: 25px;
  border-bottom: 1px solid #383848;
  padding-bottom: 15px;
}

.panel-header h2 {
  margin: 0;
  color: #409eff;
  font-size: 18px;
  font-weight: 600;
}

.panel-desc {
  margin: 5px 0 0 0;
  color: #a0a0b0;
  font-size: 14px;
}

/* 表单样式 */
.design-form {
  margin-bottom: 25px;
}

.form-select, .form-input {
  width: 100%;
  background-color: #383848;
  border: 1px solid #484858;
  color: #fff;
}

.form-select:focus, .form-input:focus {
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

/* 上传区域 */
.upload-wrapper {
  width: 100%;
}

.image-uploader {
  --el-upload-list-picture-card-width: 100px;
  --el-upload-list-picture-card-height: 100px;
}

.upload-plus {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  background-color: #383848;
  border: 1px dashed #484858;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.upload-plus:hover {
  border-color: #409eff;
  background-color: #303040;
}

.upload-text {
  margin: 8px 0 0 0;
  font-size: 12px;
  color: #a0a0b0;
}

.upload-tip {
  margin: 8px 0 0 0;
  font-size: 12px;
  color: #808090;
}

/* 生成按钮 */
.generate-btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
  font-weight: 600;
  border-radius: 8px;
  background: linear-gradient(135deg, #67c23a 0%, #52c41a 100%);
  border: none;
  transition: all 0.3s ease;
}

.generate-btn:not(:disabled):hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(82, 196, 26, 0.3);
}

.generate-btn:disabled {
  background: #484858;
  color: #808090;
  cursor: not-allowed;
}

/* 预览区 */
.preview-area {
  width: 420px;
  background-color: #282838;
  padding: 20px;
  display: flex;
  flex-direction: column;
  border-left: 1px solid #383848;
  box-shadow: -2px 0 15px rgba(0, 0, 0, 0.2);
}

.preview-header {
  width: 100%;
  margin-bottom: 20px;
}

.preview-header h3 {
  margin: 0;
  color: #409eff;
  display: flex;
  align-items: center;
  gap: 8px;
}

.preview-content {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
}

.preview-placeholder {
  width: 360px;
  height: 480px;
  background-color: #1e1e2d;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #ccc;
  border: 1px dashed #484858;
  transition: all 0.3s ease;
}

.placeholder-content {
  text-align: center;
  padding: 20px;
}

.icon-lg {
  font-size: 48px;
  color: #484858;
  margin-bottom: 15px;
}

.placeholder-text {
  font-size: 16px;
  margin: 0 0 8px 0;
  color: #a0a0b0;
}

.placeholder-subtext {
  font-size: 14px;
  color: #808090;
  margin: 0;
}

.preview-controls {
  display: flex;
  justify-content: center;
  gap: 10px;
  margin-top: 20px;
}

/* 响应式适配 */
@media (max-width: 1200px) {
  .preview-area {
    width: 350px;
  }
  .preview-placeholder {
    width: 300px;
    height: 400px;
  }
}

/* 滚动条样式 */
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background: #282838;
}

::-webkit-scrollbar-thumb {
  background: #484858;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background: #585868;
}
</style>