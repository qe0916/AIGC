<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="视觉传达" step="字体设计" />
      
      <!-- 字体设计面板 -->
      <div class="inspiration-panel">
        <!-- 面板标题 -->
        <div class="panel-header">
          <i class="el-icon-font-size"></i>
          <h4>智能字体生成</h4>
        </div>
        
        <el-form 
          label-width="100px" 
          :model="formData"
          :rules="formRules"
          ref="formRef"
          class="font-form"
        >
          <el-form-item label="字体类型" prop="style">
            <el-select 
              v-model="formData.style" 
              placeholder="选择字体类型"
              clearable
              size="large"
              class="form-control"
            >
              <el-option label="中文书法体" value="chinese-calligraphy"></el-option>
              <el-option label="中文美术体" value="chinese-art"></el-option>
              <el-option label="英文艺术体" value="english-art"></el-option>
              <el-option label="数字创意体" value="number-creative"></el-option>
              <el-option label="卡通趣味体" value="cartoon-fun"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="设计内容" prop="keywords">
            <el-input 
              v-model="formData.keywords" 
              placeholder="输入要设计的文字内容（如：国潮风、时尚前沿、2025）"
              clearable
              size="large"
              maxlength="20"
              show-word-limit
              prefix-icon="el-icon-edit"
              class="form-control"
            ></el-input>
          </el-form-item>
          
          <!-- 新增：字体风格 -->
          <el-form-item label="字体风格">
            <el-select 
              v-model="formData.fontStyle" 
              placeholder="选择字体风格"
              clearable
              size="large"
              class="form-control"
            >
              <el-option label="简约大气" value="simple"></el-option>
              <el-option label="国潮复古" value="retro"></el-option>
              <el-option label="动感潮流" value="dynamic"></el-option>
              <el-option label="轻奢优雅" value="luxury"></el-option>
              <el-option label="童趣可爱" value="cute"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="参考素材">
            <div class="upload-tips">
              <i class="el-icon-info"></i>
              <span>支持图片素材，最多上传3个，单个文件不超过10MB</span>
            </div>
            <el-upload
              class="upload-demo"
              action="#"
              list-type="picture-card"
              :on-preview="handlePreview"
              :on-remove="handleRemove"
              :before-upload="beforeUpload"
              :limit="3"
              :on-exceed="handleExceed"
              v-model:file-list="fileList"
              accept=".jpg,.png,.jpeg"
              drag
            >
              <i class="el-icon-upload"></i>
              <div class="el-upload__text">
                点击或拖拽文件至此处上传<br>
                <small>支持jpg/png/jpeg格式，单个不超过10MB</small>
              </div>
            </el-upload>
          </el-form-item>
        </el-form>
        
        <div class="btn-group">
          <el-button 
            type="primary" 
            @click="handleReset"
            icon="el-icon-refresh"
            size="large"
          >
            重置
          </el-button>
          <el-button 
            type="success" 
            @click="generateFont"
            :loading="isGenerating"
            icon="el-icon-magic-stick"
            size="large"
            class="generate-btn"
          >
            生成字体图
          </el-button>
        </div>
      </div>
      
      <!-- 字体模板推荐 -->
      <div class="template-panel">
        <div class="template-header">
          <i class="el-icon-template"></i>
          <h4>推荐字体模板</h4>
        </div>
        <div class="template-list">
          <div 
            class="template-item" 
            v-for="(item, index) in templateList" 
            :key="index"
            @click="useTemplate(item)"
          >
            <div class="template-preview">
              <img :src="item.preview" alt="字体模板">
              <div class="template-name">{{ item.name }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>字体图预览</h3>
        <div class="preview-actions">
          <el-button 
            type="text" 
            class="download-btn"
            :disabled="!previewImage"
            @click="handleDownload"
            icon="el-icon-download"
          >
            下载
          </el-button>
          <el-button 
            type="text" 
            class="refresh-btn"
            :disabled="isGenerating || !previewImage"
            @click="regenerateFont"
            icon="el-icon-refresh"
          >
            重新生成
          </el-button>
        </div>
      </div>
      
      <div class="preview-container">
        <!-- 生成中状态 -->
        <div v-if="isGenerating" class="generating-loading">
          <el-progress type="circle" :percentage="generateProgress" width="80" />
          <p>正在生成字体设计，请稍候...</p>
        </div>
        
        <!-- 预览图片 -->
        <div v-else-if="previewImage" class="preview-image-wrapper">
          <img :src="previewImage" alt="字体设计预览" class="preview-image">
          <div class="preview-tips">点击图片可放大查看</div>
        </div>
        
        <!-- 占位符 -->
        <div v-else class="preview-placeholder">
          <i class="el-icon-picture-outline"></i>
          <p>{{ fileList.length > 0 ? '点击生成按钮开始创作' : '上传素材后生成' }}</p>
        </div>
      </div>
      
      <!-- 生成状态提示 -->
      <div v-if="generateStatus" class="status-tips">
        <el-tag :type="generateStatus.type" size="small" effect="dark">
          {{ generateStatus.message }}
        </el-tag>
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
  style: '',        // 字体类型
  keywords: '',     // 设计内容
  fontStyle: ''     // 字体风格
})

// 表单校验规则
const formRules = ref({
  style: [{ required: true, message: '请选择字体类型', trigger: 'change' }],
  keywords: [{ 
    required: true, 
    message: '请输入设计内容', 
    trigger: 'blur',
    min: 1,
    max: 20
  }]
})

// 上传文件列表
const fileList = ref([])

// 生成状态
const isGenerating = ref(false)
const generateProgress = ref(0)
const previewImage = ref('')
const generateStatus = ref(null)

// 字体模板列表
const templateList = ref([
  {
    name: '国潮书法体',
    preview: 'https://picsum.photos/200/100?random=1',
    style: 'chinese-calligraphy',
    fontStyle: 'retro'
  },
  {
    name: '简约艺术体',
    preview: 'https://picsum.photos/200/100?random=2',
    style: 'chinese-art',
    fontStyle: 'simple'
  },
  {
    name: '英文潮流体',
    preview: 'https://picsum.photos/200/100?random=3',
    style: 'english-art',
    fontStyle: 'dynamic'
  },
  {
    name: '数字创意体',
    preview: 'https://picsum.photos/200/100?random=4',
    style: 'number-creative',
    fontStyle: 'luxury'
  },
  {
    name: '卡通趣味体',
    preview: 'https://picsum.photos/200/100?random=5',
    style: 'cartoon-fun',
    fontStyle: 'cute'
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
  const allowedTypes = ['image/jpeg', 'image/png', 'image/jpg']
  
  // 文件大小限制 10MB
  const isLt10M = file.size / 1024 / 1024 < 10

  if (!allowedTypes.includes(file.type)) {
    ElMessage.error('只能上传JPG/PNG图片文件!')
    return false
  }
  
  if (!isLt10M) {
    ElMessage.error('文件大小不能超过10MB!')
    return false
  }
  
  return true
}

// 文件超出数量限制
const handleExceed = (files, uploadFiles) => {
  ElMessage.warning(`最多只能上传3个参考素材`)
}

// 生成字体图
const generateFont = async () => {
  // 表单校验
  try {
    await formRef.value.validate()
  } catch (error) {
    ElMessage.warning('请完善必填项后再生成')
    return
  }
  
  isGenerating.value = true
  generateStatus.value = { type: 'info', message: '正在生成字体设计，请稍候...' }
  generateProgress.value = 0
  
  // 模拟进度条
  const progressTimer = setInterval(() => {
    generateProgress.value += Math.floor(Math.random() * 10)
    if (generateProgress.value >= 95) {
      clearInterval(progressTimer)
    }
  }, 300)
  
  // 模拟生成过程
  setTimeout(() => {
    clearInterval(progressTimer)
    isGenerating.value = false
    generateProgress.value = 100
    
    // 模拟生成成功
    previewImage.value = `https://picsum.photos/800/600?random=${Math.floor(Math.random() * 100)}`
    generateStatus.value = { type: 'success', message: '字体设计生成成功！' }
    
    ElMessage.success('字体设计生成完成，可预览和下载')
  }, 2000)
}

// 重新生成
const regenerateFont = () => {
  generateFont()
}

// 下载字体图
const handleDownload = () => {
  if (!previewImage.value) return
  
  // 创建下载链接
  const link = document.createElement('a')
  link.href = previewImage.value
  link.download = `字体设计_${formData.keywords}_${new Date().getTime()}.png`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  
  ElMessage.success('字体设计图片下载已开始')
}

// 重置表单
const handleReset = () => {
  formRef.value.resetFields()
  fileList.value = []
  generateStatus.value = null
  previewImage.value = ''
}

// 使用模板
const useTemplate = (template) => {
  formData.style = template.style
  formData.fontStyle = template.fontStyle
  ElMessage.success(`已应用「${template.name}」模板设置`)
}

// 初始化
onMounted(() => {
  // 初始化一些默认值
  formData.fontStyle = 'simple'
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

/* 字体设计面板 */
.inspiration-panel {
  background-color: #282838;
  padding: 28px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  border: 1px solid #333344;
}

/* 面板标题 */
.panel-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.panel-header i {
  font-size: 18px;
  color: #409eff;
  margin-right: 8px;
}

.panel-header h4 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #e5e5e5;
}

/* 表单样式 */
.font-form {
  margin-bottom: 24px;
}

.form-control {
  width: 100%;
  margin-bottom: 15px;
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
  height: 120px;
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

.btn-group .el-button {
  flex: 1;
  padding: 12px;
  border-radius: 8px;
}

.generate-btn {
  flex: 2 !important;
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
  width: calc(20% - 13px);
  cursor: pointer;
  transition: all 0.3s;
}

.template-item:hover {
  transform: translateY(-4px);
}

.template-preview {
  position: relative;
  border-radius: 8px;
  overflow: hidden;
}

.template-preview img {
  width: 100%;
  height: 100px;
  object-fit: cover;
  border-radius: 8px;
}

.template-name {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  padding: 4px;
  background-color: rgba(0, 0, 0, 0.7);
  color: #fff;
  font-size: 12px;
  text-align: center;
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

.download-btn {
  color: #67c23a;
  font-size: 14px;
}

.refresh-btn {
  color: #409eff;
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

/* 预览图片容器 */
.preview-image-wrapper {
  width: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.preview-image {
  max-width: 100%;
  max-height: 500px;
  border-radius: 8px;
  cursor: zoom-in;
  transition: all 0.3s;
}

.preview-image:hover {
  transform: scale(1.02);
}

.preview-tips {
  margin-top: 12px;
  font-size: 12px;
  color: #999;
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

/* 适配Element组件样式 */
:deep(.el-form-item__label) {
  color: #fff !important;
  font-weight: 500;
}

:deep(.el-input), :deep(.el-select) {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444455;
  --el-input-hover-border-color: #409eff;
  border-radius: 8px;
}

:deep(.el-input__prefix) {
  color: #999;
}

:deep(.el-select-dropdown) {
  --el-select-dropdown-bg-color: #282838;
  --el-select-dropdown-text-color: #fff;
  --el-select-dropdown-item-hover-bg-color: #333344;
}

:deep(.el-progress__text) {
  color: #fff !important;
}

:deep(.el-tag--dark) {
  --el-tag-bg-color: #333344;
  --el-tag-border-color: #444455;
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
    width: calc(25% - 12px);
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
    width: calc(33.33% - 11px);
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
</style>