<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="电子商务" step="视频生成" />
      
      <div class="inspiration-panel">
        <!-- 表单标题 -->
        <div class="form-header">
          <i class="el-icon-video-camera"></i>
          <h4>视频生成设置</h4>
        </div>
        
        <el-form 
          label-width="100px" 
          :model="formData"
          :rules="formRules"
          ref="formRef"
          class="video-form"
        >
          <el-form-item 
            label="商品类型" 
            prop="style"
          >
            <el-select 
              v-model="formData.style" 
              placeholder="选择商品类型"
              clearable
              size="large"
              class="form-select"
            >
              <el-option label="实体商品" value="retro"></el-option>
              <el-option label="数字商品" value="minimalist"></el-option>
              <el-option label="服务类商品" value="chinese"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item 
            label="商品关键词" 
            prop="keywords"
          >
            <el-input 
              v-model="formData.keywords" 
              placeholder="输入关键词（如：衬衫、裤子、电子产品...）"
              clearable
              size="large"
              maxlength="50"
              show-word-limit
              prefix-icon="el-icon-search"
              class="form-input"
            ></el-input>
          </el-form-item>
          
          <!-- 新增：视频时长设置 -->
          <el-form-item label="视频时长">
            <el-select 
              v-model="formData.duration" 
              placeholder="选择视频时长"
              clearable
              size="large"
              class="form-select"
            >
              <el-option label="5秒 (短视频)" value="5"></el-option>
              <el-option label="10秒 (常规)" value="10"></el-option>
              <el-option label="15秒 (推广)" value="15"></el-option>
              <el-option label="30秒 (详情)" value="30"></el-option>
            </el-select>
          </el-form-item>
          
          <!-- 新增：视频风格 -->
          <el-form-item label="视频风格">
            <el-select 
              v-model="formData.videoStyle" 
              placeholder="选择视频风格"
              clearable
              size="large"
              class="form-select"
            >
              <el-option label="简约大气" value="simple"></el-option>
              <el-option label="动感节奏" value="dynamic"></el-option>
              <el-option label="温馨治愈" value="warm"></el-option>
              <el-option label="科技感" value="tech"></el-option>
              <el-option label="国潮风" value="guochao"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="参考素材">
            <div class="upload-tips">
              <i class="el-icon-info"></i>
              <span>支持图片/视频素材，最多上传5个，单个文件不超过20MB</span>
            </div>
            <el-upload
              class="upload-demo"
              action="#"
              list-type="picture-card"
              :on-preview="handlePreview"
              :on-remove="handleRemove"
              :before-upload="beforeUpload"
              :limit="5"
              :on-exceed="handleExceed"
              v-model:file-list="fileList"
              accept=".jpg,.png,.mp4,.mov,.avi"
              drag
            >
              <i class="el-icon-upload"></i>
              <div class="el-upload__text">
                点击或拖拽文件至此处上传<br>
                <small>支持jpg/png/mp4/mov/avi格式，单个不超过20MB</small>
              </div>
            </el-upload>
          </el-form-item>
        </el-form>
        
        <div class="btn-group">
          <el-button 
            type="primary" 
            class="reset-btn"
            @click="handleReset"
            icon="el-icon-refresh"
          >
            重置
          </el-button>
          <el-button 
            type="success" 
            class="generate-btn"
            :loading="isGenerating"
            @click="handleGenerate"
            icon="el-icon-video-play"
          >
            生成视频
          </el-button>
        </div>
      </div>
      
      <!-- 视频模板推荐 -->
      <div class="template-panel">
        <div class="template-header">
          <i class="el-icon-template"></i>
          <h4>推荐视频模板</h4>
        </div>
        <div class="template-list">
          <div 
            class="template-item" 
            v-for="(item, index) in templateList" 
            :key="index"
            @click="useTemplate(item)"
          >
            <div class="template-thumbnail">
              <img :src="item.thumbnail" alt="模板预览">
              <div class="template-duration">{{ item.duration }}s</div>
              <i class="el-icon-play"></i>
            </div>
            <div class="template-info">
              <p class="template-name">{{ item.name }}</p>
              <p class="template-tag">{{ item.tag }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>视频预览</h3>
        <div class="preview-actions">
          <el-button 
            type="text" 
            class="refresh-btn"
            :disabled="!previewVideo || isGenerating"
            @click="handleRegenerate"
          >
            <i class="el-icon-refresh"></i> 重新生成
          </el-button>
          <el-button 
            type="text" 
            class="download-btn"
            :disabled="!previewVideo"
            @click="handleDownload"
          >
            <i class="el-icon-download"></i> 下载
          </el-button>
        </div>
      </div>
      
      <div class="preview-container">
        <!-- 生成中状态 -->
        <div v-if="isGenerating" class="generating-loading">
          <el-progress type="circle" :percentage="generateProgress" width="80" />
          <p>正在生成视频，请稍候...</p>
          <p class="progress-tips">预计剩余 {{ Math.ceil((100 - generateProgress) * 0.3) }} 秒</p>
        </div>
        
        <!-- 视频预览 -->
        <div v-else-if="previewVideo" class="video-preview-wrapper">
          <video 
            :src="previewVideo" 
            controls 
            class="preview-video"
            poster="https://picsum.photos/800/450?random=1"
          >
            您的浏览器不支持HTML5视频播放
          </video>
          <div class="video-controls">
            <el-button 
              size="small" 
              icon="el-icon-full-screen"
              @click="toggleFullscreen"
            >
              全屏
            </el-button>
            <el-button 
              size="small" 
              icon="el-icon-edit"
              @click="handleEditVideo"
            >
              编辑视频
            </el-button>
          </div>
        </div>
        
        <!-- 占位符 -->
        <div v-else class="preview-placeholder">
          <i class="el-icon-video-play"></i>
          <p>{{ fileList.length > 0 ? '点击生成按钮开始创作' : '上传素材后生成' }}</p>
        </div>
      </div>
      
      <!-- 生成状态提示 -->
      <div v-if="generateStatus" class="status-tips">
        <el-tag :type="generateStatus.type" size="small" effect="dark">
          {{ generateStatus.message }}
        </el-tag>
      </div>
      
      <!-- 视频参数信息 -->
      <div v-if="previewVideo" class="video-info">
        <el-descriptions :column="2" borderless class="video-desc">
          <el-descriptions-item label="分辨率">1080P (1920×1080)</el-descriptions-item>
          <el-descriptions-item label="时长">{{ formData.duration || 10 }} 秒</el-descriptions-item>
          <el-descriptions-item label="格式">MP4</el-descriptions-item>
          <el-descriptions-item label="大小">约 {{ Math.ceil((formData.duration || 10) * 0.8) }} MB</el-descriptions-item>
        </el-descriptions>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

// 表单引用
const formRef = ref(null)

// 表单数据
const formData = reactive({
  style: '',
  keywords: '',
  duration: '',     // 视频时长
  videoStyle: ''    // 视频风格
})

// 表单校验规则
const formRules = ref({
  style: [{ required: true, message: '请选择商品类型', trigger: 'change' }],
  keywords: [{ 
    required: true, 
    message: '请输入商品关键词', 
    trigger: 'blur',
    min: 2,
    max: 50
  }]
})

// 上传文件列表
const fileList = ref([])

// 生成状态
const isGenerating = ref(false)
const generateProgress = ref(0)
const previewVideo = ref('')
const generateStatus = ref(null)

// 视频模板列表
const templateList = ref([
  {
    name: '商品展示模板',
    tag: '简约大气',
    duration: 10,
    thumbnail: 'https://picsum.photos/300/180?random=1'
  },
  {
    name: '动态节奏模板',
    tag: '动感节奏',
    duration: 15,
    thumbnail: 'https://picsum.photos/300/180?random=2'
  },
  {
    name: '产品细节模板',
    tag: '科技感',
    duration: 20,
    thumbnail: 'https://picsum.photos/300/180?random=3'
  },
  {
    name: '国潮风模板',
    tag: '国潮风',
    duration: 10,
    thumbnail: 'https://picsum.photos/300/180?random=4'
  }
])

// 处理文件移除
const handleRemove = (file, uploadFiles) => {
  console.log('移除文件:', file, uploadFiles)
}

// 处理文件预览
const handlePreview = (file) => {
  console.log('预览文件:', file)
}

// 文件上传前校验
const beforeUpload = (file) => {
  // 允许的文件类型
  const allowedTypes = [
    'image/jpeg', 
    'image/png',
    'video/mp4',
    'video/quicktime',
    'video/x-msvideo'
  ]
  
  // 文件大小限制 20MB
  const isLt20M = file.size / 1024 / 1024 < 20

  if (!allowedTypes.includes(file.type)) {
    ElMessage.error('只能上传JPG/PNG图片或MP4/MOV/AVI视频文件!')
    return false
  }
  
  if (!isLt20M) {
    ElMessage.error('文件大小不能超过20MB!')
    return false
  }
  
  return true
}

// 文件超出数量限制
const handleExceed = (files, uploadFiles) => {
  ElMessage.warning(`最多只能上传5个参考素材`)
}

// 生成视频
const handleGenerate = async () => {
  // 表单校验
  try {
    await formRef.value.validate()
  } catch (error) {
    ElMessage.warning('请完善必填项后再生成')
    return
  }
  
  isGenerating.value = true
  generateStatus.value = { type: 'info', message: '正在生成视频，请稍候...' }
  generateProgress.value = 0
  
  // 模拟进度条
  const progressTimer = setInterval(() => {
    generateProgress.value += Math.floor(Math.random() * 8)
    if (generateProgress.value >= 95) {
      clearInterval(progressTimer)
    }
  }, 500)
  
  // 模拟生成过程 (根据选择的时长调整生成时间)
  const generateTime = (formData.duration || 10) * 1000
  setTimeout(() => {
    clearInterval(progressTimer)
    isGenerating.value = false
    generateProgress.value = 100
    
    // 模拟生成成功
    previewVideo.value = 'https://test-videos.co.uk/vids/bigbuckbunny/mp4/h264/720/Big_Buck_Bunny_720_10s_1MB.mp4'
    generateStatus.value = { type: 'success', message: '视频生成成功！' }
    
    ElMessage.success('视频生成完成，可预览和下载')
  }, generateTime > 3000 ? generateTime : 3000)
}

// 重新生成
const handleRegenerate = () => {
  handleGenerate()
}

// 下载视频
const handleDownload = () => {
  if (!previewVideo.value) return
  
  // 创建下载链接
  const link = document.createElement('a')
  link.href = previewVideo.value
  link.download = `商品视频_${formData.keywords}_${new Date().getTime()}.mp4`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  
  ElMessage.success('视频下载已开始')
}

// 重置表单
const handleReset = () => {
  formRef.value.resetFields()
  fileList.value = []
  generateStatus.value = null
  previewVideo.value = ''
}

// 使用模板
const useTemplate = (template) => {
  formData.videoStyle = template.tag === '国潮风' ? 'guochao' : 
                        template.tag === '动感节奏' ? 'dynamic' : 
                        template.tag === '科技感' ? 'tech' : 'simple'
  formData.duration = template.duration.toString()
  
  ElMessage.success(`已应用「${template.name}」模板设置`)
}

// 全屏切换
const toggleFullscreen = () => {
  const video = document.querySelector('.preview-video')
  if (video.requestFullscreen) {
    video.requestFullscreen()
  } else if (video.webkitRequestFullscreen) {
    video.webkitRequestFullscreen()
  } else if (video.msRequestFullscreen) {
    video.msRequestFullscreen()
  }
}

// 编辑视频
const handleEditVideo = () => {
  ElMessage.info('视频编辑功能开发中，敬请期待！')
}

// 初始化
onMounted(() => {
  // 初始化一些默认值
  formData.duration = '10'
  formData.videoStyle = 'simple'
})
</script>

<style scoped>
/* 整体布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  overflow: hidden;
  font-size: 14px;
}

/* 中间内容区 */
.main-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
  scrollbar-width: thin;
  scrollbar-color: #444 #282838;
}

/* 生成面板 */
.inspiration-panel {
  background-color: #282838;
  padding: 28px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  border: 1px solid #333344;
}

/* 表单头部 */
.form-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.form-header i {
  font-size: 18px;
  color: #409eff;
  margin-right: 8px;
}

.form-header h4 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #e5e5e5;
}

/* 表单样式 */
.video-form {
  margin-bottom: 24px;
}

.form-select, .form-input {
  width: 100%;
}

/* 上传提示 */
.upload-tips {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
  font-size: 12px;
  color: #999;
}

.upload-tips i {
  font-size: 14px;
  margin-right: 4px;
  color: #409eff;
}

/* 上传组件样式 */
.upload-demo {
  --el-upload-text-color: #ccc;
  margin-top: 8px;
}

:deep(.el-upload--picture-card) {
  width: 100%;
  height: 140px;
  background-color: #333344;
  border: 1px dashed #444455;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #ccc;
  transition: all 0.3s;
  cursor: pointer;
}

:deep(.el-upload--picture-card:hover) {
  border-color: #409eff;
  background-color: #3a3a4a;
}

:deep(.el-upload-list--picture-card .el-upload-list__item) {
  background-color: #333344;
  border: 1px solid #444455;
}

/* 按钮组 */
.btn-group {
  display: flex;
  gap: 12px;
  margin-top: 16px;
}

.reset-btn {
  flex: 1;
  padding: 12px;
  font-size: 16px;
  border-radius: 8px;
  background-color: #409eff;
  border: none;
  transition: all 0.3s;
}

.reset-btn:hover {
  background-color: #337ecc;
  transform: translateY(-2px);
}

.generate-btn {
  flex: 2;
  padding: 12px;
  font-size: 16px;
  border-radius: 8px;
  background-color: #67c23a;
  border: none;
  transition: all 0.3s;
}

.generate-btn:hover {
  background-color: #52c41a;
  transform: translateY(-2px);
}

/* 模板面板 */
.template-panel {
  background-color: #282838;
  padding: 24px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  border: 1px solid #333344;
}

.template-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.template-header i {
  font-size: 16px;
  color: #fb8c00;
  margin-right: 8px;
}

.template-header h4 {
  margin: 0;
  font-size: 15px;
  font-weight: 600;
  color: #e5e5e5;
}

/* 模板列表 */
.template-list {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
}

.template-item {
  width: calc(25% - 12px);
  background-color: #333344;
  border-radius: 8px;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.3s;
}

.template-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
  background-color: #3a3a4a;
}

.template-thumbnail {
  position: relative;
  width: 100%;
  height: 160px;
  overflow: hidden;
}

.template-thumbnail img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: all 0.3s;
}

.template-item:hover .template-thumbnail img {
  transform: scale(1.05);
}

.template-duration {
  position: absolute;
  bottom: 8px;
  right: 8px;
  background-color: rgba(0, 0, 0, 0.7);
  color: #fff;
  font-size: 12px;
  padding: 2px 6px;
  border-radius: 4px;
}

.template-thumbnail i {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  font-size: 24px;
  color: rgba(255, 255, 255, 0.8);
  opacity: 0;
  transition: all 0.3s;
}

.template-item:hover .template-thumbnail i {
  opacity: 1;
}

.template-info {
  padding: 12px;
}

.template-name {
  margin: 0 0 4px 0;
  font-size: 14px;
  color: #e5e5e5;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.template-tag {
  margin: 0;
  font-size: 12px;
  color: #999;
}

/* 右侧预览区 */
.preview-area {
  width: 480px;
  background-color: #282838;
  padding: 24px;
  display: flex;
  flex-direction: column;
  border-left: 1px solid #333;
  box-shadow: -2px 0 10px rgba(0, 0, 0, 0.1);
}

.preview-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.preview-header h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: #e5e5e5;
}

.preview-actions {
  display: flex;
  gap: 8px;
}

.refresh-btn {
  color: #409eff;
  font-size: 14px;
}

.download-btn {
  color: #67c23a;
  font-size: 14px;
}

.preview-container {
  flex: 1;
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}

/* 生成中加载 */
.generating-loading {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 16px;
}

.generating-loading p {
  margin: 0;
  color: #ccc;
  font-size: 14px;
}

.progress-tips {
  font-size: 12px !important;
  color: #999 !important;
}

/* 视频预览容器 */
.video-preview-wrapper {
  width: 100%;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.preview-video {
  width: 100%;
  border-radius: 8px;
  background-color: #000;
  outline: none;
}

.video-controls {
  display: flex;
  gap: 8px;
  justify-content: center;
}

/* 占位符 */
.preview-placeholder {
  width: 400px;
  height: 420px;
  background-color: #1e1e2d;
  border-radius: 12px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #ccc;
  border: 1px dashed #444;
  transition: all 0.3s;
}

.preview-placeholder:hover {
  border-color: #409eff;
}

.preview-placeholder i {
  font-size: 56px;
  margin-bottom: 20px;
  color: #666;
  transition: all 0.3s;
}

.preview-placeholder:hover i {
  color: #409eff;
  transform: scale(1.1);
}

.preview-placeholder p {
  margin: 0;
  font-size: 14px;
  line-height: 1.5;
  text-align: center;
}

/* 状态提示 */
.status-tips {
  margin-top: 16px;
  width: 100%;
  text-align: center;
}

/* 视频信息 */
.video-info {
  margin-top: 20px;
  width: 100%;
}

.video-desc {
  --el-descriptions-item-label-color: #999;
  --el-descriptions-item-content-color: #e5e5e5;
  font-size: 12px;
}

/* 滚动条样式优化 */
::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}

::-webkit-scrollbar-track {
  background: #282838;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb {
  background: #444;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #555;
}

/* 响应式适配 */
@media (max-width: 1600px) {
  .preview-area {
    width: 420px;
  }
  
  .preview-placeholder {
    width: 360px;
  }
  
  .template-item {
    width: calc(33.33% - 11px);
  }
}

@media (max-width: 1400px) {
  .preview-area {
    width: 380px;
  }
  
  .preview-placeholder {
    width: 320px;
    height: 380px;
  }
  
  .template-item {
    width: calc(50% - 8px);
  }
}

@media (max-width: 1200px) {
  .preview-area {
    width: 340px;
  }
  
  .preview-placeholder {
    width: 300px;
    height: 360px;
  }
}

/* 深色模式适配 */
:deep(.el-progress__text) {
  color: #fff !important;
}

:deep(.el-tag--dark) {
  --el-tag-bg-color: #333344;
  --el-tag-border-color: #444455;
}

:deep(.el-select-dropdown) {
  --el-select-dropdown-bg-color: #282838;
  --el-select-dropdown-text-color: #fff;
}

:deep(.el-input__wrapper) {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444455;
}
</style>