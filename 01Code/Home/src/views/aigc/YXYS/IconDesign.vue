<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="游戏艺术" step="图标设计" />
      
      <div class="inspiration-panel">
        <el-form 
          label-width="100px" 
          :model="formData"
          class="icon-form"
        >
          <!-- 图标类型选择 -->
          <el-form-item label="图标类型" prop="style">
            <el-select 
              v-model="formData.style" 
              placeholder="选择图标类型"
              class="full-width-select"
              clearable
            >
              <el-option label="角色图标" value="character"></el-option>
              <el-option label="武器图标" value="weapon"></el-option>
              <el-option label="道具图标" value="item"></el-option>
              <el-option label="技能图标" value="skill"></el-option>
              <el-option label="场景图标" value="scene"></el-option>
              <el-option label="UI元素" value="ui-element"></el-option>
            </el-select>
          </el-form-item>
          
          <!-- 图标主题 -->
          <el-form-item label="图标主题" prop="keywords">
            <el-input 
              v-model="formData.keywords" 
              placeholder="输入图标主题，例如：火焰剑、魔法水晶、未来科技按钮..."
              class="full-width-input"
            ></el-input>
          </el-form-item>
          
          <!-- 设计风格 -->
          <el-form-item label="设计风格">
            <el-select 
              v-model="formData.designStyle" 
              placeholder="选择设计风格"
              class="full-width-select"
              clearable
            >
              <el-option label="卡通风格" value="cartoon"></el-option>
              <el-option label="写实风格" value="realistic"></el-option>
              <el-option label="像素风格" value="pixel"></el-option>
              <el-option label="扁平化" value="flat"></el-option>
              <el-option label="赛博朋克" value="cyberpunk"></el-option>
              <el-option label="古风仙侠" value="fantasy"></el-option>
            </el-select>
          </el-form-item>
          
          <!-- 尺寸选择 -->
          <el-form-item label="图标尺寸">
            <el-radio-group v-model="formData.size" class="size-radio-group">
              <el-radio label="32">32×32 px</el-radio>
              <el-radio label="64">64×64 px</el-radio>
              <el-radio label="128">128×128 px</el-radio>
              <el-radio label="256">256×256 px</el-radio>
            </el-radio-group>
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
              <div class="el-upload__text">点击上传参考图片<br/><small>支持jpg/png/svg格式，单张不超过5MB</small></div>
            </el-upload>
          </el-form-item>
        </el-form>
        
        <el-button 
          type="success" 
          class="generate-btn"
          :loading="isGenerating"
          @click="generateIcon"
          :disabled="!formData.style || !formData.keywords"
        >
          <i class="el-icon-brush"></i> 生成图标
        </el-button>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>
          <i class="el-icon-picture"></i> 图标预览
        </h3>
        <div class="preview-controls" v-if="previewIcon">
          <el-button 
            type="text" 
            size="small" 
            @click="zoomIn"
            class="zoom-btn"
          >
            <i class="el-icon-zoom-in"></i>
          </el-button>
          <el-button 
            type="text" 
            size="small" 
            @click="zoomOut"
            class="zoom-btn"
          >
            <i class="el-icon-zoom-out"></i>
          </el-button>
          <el-button 
            type="text" 
            size="small" 
            @click="resetZoom"
            class="zoom-btn"
          >
            <i class="el-icon-refresh"></i>
          </el-button>
        </div>
      </div>
      
      <div class="preview-content">
        <!-- 预览图片 -->
        <div v-if="previewIcon" class="icon-preview-container" :style="{ transform: `scale(${zoomScale})` }">
          <img 
            :src="previewIcon" 
            alt="游戏图标预览" 
            class="preview-icon"
            @load="iconLoaded"
          />
          <!-- 尺寸标注 -->
          <div class="icon-size-label">{{ formData.size }}×{{ formData.size }} px</div>
        </div>
        
        <!-- 占位提示 -->
        <div v-else class="preview-placeholder">
          <i class="el-icon-picture-outline icon-placeholder"></i>
          <p>{{ placeholderText }}</p>
        </div>
        
        <!-- 生成状态提示 -->
        <div v-if="isGenerating" class="generating-tips">
          <el-progress type="circle" :percentage="generateProgress" :width="80" />
          <p>正在生成图标，请稍候...</p>
        </div>
      </div>
      
      <!-- 操作按钮 -->
      <div class="preview-actions" v-if="previewIcon">
        <el-button type="primary" size="small" @click="downloadIcon">
          <i class="el-icon-download"></i> 下载图标
        </el-button>
        <el-button type="success" size="small" @click="regenerateIcon">
          <i class="el-icon-refresh"></i> 重新生成
        </el-button>
        <el-button type="default" size="small" @click="clearPreview">
          <i class="el-icon-delete"></i> 清空预览
        </el-button>
      </div>
      
      <!-- 格式选择 -->
      <div class="format-selector" v-if="previewIcon">
        <el-select 
          v-model="downloadFormat" 
          placeholder="选择下载格式"
          size="small"
          @change="changeFormat"
        >
          <el-option label="PNG (透明背景)" value="png"></el-option>
          <el-option label="SVG (矢量)" value="svg"></el-option>
          <el-option label="JPG (背景填充)" value="jpg"></el-option>
          <el-option label="WebP (高压缩)" value="webp"></el-option>
        </el-select>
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
  keywords: '',
  designStyle: '',
  size: '64' // 默认64px
})

// 上传文件列表
const fileList = ref([])

// 生成状态
const isGenerating = ref(false)
const generateProgress = ref(0)
const previewIcon = ref('')
const placeholderText = ref('上传素材后生成')

// 缩放控制
const zoomScale = ref(1)
const downloadFormat = ref('png')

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
  const isImage = ['image/jpeg', 'image/png', 'image/svg+xml'].includes(file.type)
  const isLt5M = file.size / 1024 / 1024 < 5

  if (!isImage) {
    ElMessage.error('只能上传JPG/PNG/SVG格式的图片!')
    return false
  }
  if (!isLt5M) {
    ElMessage.error('图片大小不能超过5MB!')
    return false
  }
  return true
}

// 生成图标
const generateIcon = () => {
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
        // 根据不同类型生成不同的示例图标
        const iconType = formData.style
        let iconUrl = ''
        
        if (iconType === 'character') {
          iconUrl = `https://picsum.photos/seed/character-${Math.random()}/500/500`
        } else if (iconType === 'weapon') {
          iconUrl = `https://picsum.photos/seed/weapon-${Math.random()}/500/500`
        } else if (iconType === 'item') {
          iconUrl = `https://picsum.photos/seed/item-${Math.random()}/500/500`
        } else if (iconType === 'skill') {
          iconUrl = `https://picsum.photos/seed/skill-${Math.random()}/500/500`
        } else {
          iconUrl = `https://picsum.photos/seed/icon-${Math.random()}/500/500`
        }
        
        previewIcon.value = iconUrl
        isGenerating.value = false
        zoomScale.value = 1
        ElMessage.success('图标生成成功！')
      }, 1000)
    }
  }, 300)
}

// 图标加载完成
const iconLoaded = () => {
  placeholderText.value = '上传素材后生成'
}

// 缩放控制
const zoomIn = () => {
  if (zoomScale.value < 2) {
    zoomScale.value += 0.2
  }
}

const zoomOut = () => {
  if (zoomScale.value > 0.4) {
    zoomScale.value -= 0.2
  }
}

const resetZoom = () => {
  zoomScale.value = 1
}

// 清空预览
const clearPreview = () => {
  ElMessageBox.confirm(
    '确定要清空预览图标吗？',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    previewIcon.value = ''
    zoomScale.value = 1
    ElMessage.success('已清空预览图标')
  })
}

// 下载图标
const downloadIcon = () => {
  const link = document.createElement('a')
  const size = formData.size
  const fileName = `游戏图标_${formData.keywords}_${size}x${size}.${downloadFormat.value}`
  
  // 实际项目中应该根据格式生成对应文件
  link.href = previewIcon.value
  link.download = fileName
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  
  ElMessage.success(`已开始下载${downloadFormat.value.toUpperCase()}格式图标！`)
}

// 重新生成
const regenerateIcon = () => {
  previewIcon.value = ''
  generateIcon()
}

// 切换格式
const changeFormat = (format) => {
  ElMessage.info(`已切换为${format.toUpperCase()}格式`)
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
.icon-form {
  margin-bottom: 24px;
}

.full-width-select, .full-width-input {
  width: 100%;
}

/* 尺寸选择单选框 */
.size-radio-group {
  display: flex;
  gap: 16px;
  flex-wrap: wrap;
  padding: 8px 0;
}

:deep(.el-radio) {
  color: #e0e0e0;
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

.preview-controls {
  display: flex;
  gap: 8px;
}

.zoom-btn {
  color: #67c23a;
  font-size: 14px;
  width: 32px;
  height: 32px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.preview-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  width: 100%;
  position: relative;
  min-height: 400px;
}

.preview-placeholder {
  width: 350px;
  height: 400px;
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

/* 图标预览容器 */
.icon-preview-container {
  position: relative;
  transition: transform 0.3s ease;
  transform-origin: center center;
  background-color: #1e1e2d;
  border-radius: 8px;
  padding: 20px;
}

.preview-icon {
  width: 300px;
  height: 300px;
  object-fit: contain;
  border-radius: 4px;
}

.icon-size-label {
  position: absolute;
  bottom: 8px;
  right: 8px;
  background-color: rgba(0, 0, 0, 0.7);
  color: #fff;
  font-size: 12px;
  padding: 4px 8px;
  border-radius: 4px;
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

/* 格式选择器 */
.format-selector {
  margin-top: 12px;
  width: 100%;
  display: flex;
  justify-content: center;
}

:deep(.el-select) {
  width: 200px;
}

/* Element组件样式适配 */
:deep(.el-form-item__label) {
  color: #ffffff !important;
  font-weight: 500;
}

:deep(.el-input), :deep(.el-select) {
  --el-input-bg-color: #333344;
  --el-input-text-color: #ffffff;
  --el-input-border-color: #444455;
  --el-input-hover-border-color: #67c23a;
  border-radius: 6px;
}

:deep(.el-select-dropdown) {
  background-color: #282838;
  border-color: #444;
}

:deep(.el-select-dropdown__item) {
  color: #fff;
}

:deep(.el-select-dropdown__item:hover) {
  background-color: #3a3a4a;
}

/* 滚动条优化 */
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background: #282838;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb {
  background: #555566;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background: #67c23a;
}
</style>