<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="电子商务" step="商品图生成" />
      
      <div class="inspiration-panel">
        <!-- 表单标题 -->
        <div class="form-title">
          <i class="el-icon-s-tools"></i>
          <span>商品图生成设置</span>
        </div>
        
        <el-form 
          label-width="100px" 
          :model="formData"
          class="generate-form"
          :rules="formRules"
          ref="formRef"
        >
          <el-form-item 
            label="商品类型" 
            prop="style"
          >
            <el-select 
              v-model="formData.style" 
              placeholder="选择商品类型"
              clearable
              class="form-select"
              size="large"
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
              maxlength="50"
              show-word-limit
              class="form-input"
              size="large"
              prefix-icon="el-icon-search"
            ></el-input>
          </el-form-item>
          
          <!-- 新增：生成风格选择 -->
          <el-form-item label="生成风格">
            <el-select 
              v-model="formData.genStyle" 
              placeholder="选择生成风格"
              clearable
              class="form-select"
              size="large"
            >
              <el-option label="写实风" value="realistic"></el-option>
              <el-option label="卡通风" value="cartoon"></el-option>
              <el-option label="简约风" value="simple"></el-option>
              <el-option label="国潮风" value="guochao"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="参考素材">
            <div class="upload-tips">
              <i class="el-icon-info"></i>
              <span>最多上传3张参考图，支持jpg/png格式，单张不超过5MB</span>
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
              drag
            >
              <i class="el-icon-upload"></i>
              <div class="el-upload__text">
                点击或拖拽文件至此处上传<br>
                <small class="text-gray">支持jpg/png格式，单张不超过5MB</small>
              </div>
            </el-upload>
          </el-form-item>
        </el-form>
        
        <div class="btn-group">
          <el-button 
            type="primary" 
            class="reset-btn"
            @click="handleReset"
          >
            <i class="el-icon-refresh"></i> 重置
          </el-button>
          <el-button 
            type="success" 
            class="generate-btn"
            :loading="isGenerating"
            @click="handleGenerate"
          >
            <i class="el-icon-refresh-right"></i> 生成商品图
          </el-button>
        </div>
      </div>
      
      <!-- 新增：历史记录 -->
      <div class="history-panel" v-if="historyList.length > 0">
        <div class="history-title">
          <i class="el-icon-time"></i>
          <span>生成历史</span>
          <el-button type="text" class="clear-history" @click="clearHistory">清空</el-button>
        </div>
        <div class="history-list">
          <div 
            class="history-item" 
            v-for="(item, index) in historyList" 
            :key="index"
            @click="previewHistory(item)"
          >
            <img :src="item.image" alt="历史生成图" class="history-img">
            <div class="history-info">
              <p class="keywords">{{ item.keywords }}</p>
              <p class="time">{{ formatTime(item.time) }}</p>
            </div>
            <el-button 
              type="text" 
              class="history-del" 
              @click.stop="deleteHistory(index)"
            >
              <i class="el-icon-delete"></i>
            </el-button>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>商品图预览</h3>
        <div class="preview-actions">
          <el-button 
            type="text" 
            class="refresh-btn"
            :disabled="!previewImage || isGenerating"
            @click="handleRegenerate"
          >
            <i class="el-icon-refresh"></i> 重新生成
          </el-button>
          <el-button 
            type="text" 
            class="download-btn"
            :disabled="!previewImage"
            @click="handleDownload"
          >
            <i class="el-icon-download"></i> 下载
          </el-button>
        </div>
      </div>
      
      <div class="preview-container">
        <div v-if="isGenerating" class="generating-loading">
          <el-progress type="circle" :percentage="generateProgress" width="80" />
          <p>正在生成商品图...</p>
        </div>
        <div v-else-if="previewImage" class="preview-image-wrapper">
          <img 
            :src="previewImage" 
            alt="商品预览图" 
            class="preview-image"
            @click="previewImageDialog = true"
          >
        </div>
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
      
      <!-- 图片编辑操作 -->
      <div v-if="previewImage" class="preview-operations">
        <el-button 
          type="primary" 
          size="small" 
          @click="handleEditImage"
          icon="el-icon-edit"
        >
          编辑图片
        </el-button>
        <el-button 
          type="default" 
          size="small" 
          @click="handleSaveHistory"
          icon="el-icon-save"
        >
          保存到历史
        </el-button>
      </div>
    </div>
    
    <!-- 大图预览弹窗 -->
    <el-dialog 
      v-model="previewImageDialog" 
      title="商品图预览" 
      width="800px"
      append-to-body
    >
      <img :src="previewImage" alt="大图预览" class="dialog-preview-img">
    </el-dialog>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox, ElProgress } from 'element-plus'
import dayjs from 'dayjs'

// 表单引用
const formRef = ref(null)

// 表单数据
const formData = reactive({
  style: '',
  keywords: '',
  genStyle: '' // 新增：生成风格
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
const previewImage = ref('')
const generateStatus = ref(null)
const previewImageDialog = ref(false)

// 历史记录
const historyList = ref([])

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

// 文件超出数量限制
const handleExceed = (files, uploadFiles) => {
  ElMessage.warning(`最多只能上传3张参考素材`)
}

// 生成商品图
const handleGenerate = async () => {
  // 表单校验
  try {
    await formRef.value.validate()
  } catch (error) {
    ElMessage.warning('请完善必填项后再生成')
    return
  }
  
  isGenerating.value = true
  generateStatus.value = { type: 'info', message: '正在生成商品图，请稍候...' }
  generateProgress.value = 0
  
  // 模拟进度条
  const progressTimer = setInterval(() => {
    generateProgress.value += Math.floor(Math.random() * 10)
    if (generateProgress.value >= 90) {
      clearInterval(progressTimer)
    }
  }, 300)
  
  // 模拟生成过程
  setTimeout(() => {
    clearInterval(progressTimer)
    isGenerating.value = false
    generateProgress.value = 100
    
    // 模拟生成成功
    previewImage.value = `https://picsum.photos/800/1000?random=${Math.random()}`
    generateStatus.value = { type: 'success', message: '商品图生成成功！' }
    
    // 自动保存到历史
    saveToHistory()
    
    ElMessage.success('商品图生成完成')
  }, 3000)
}

// 重新生成
const handleRegenerate = () => {
  handleGenerate()
}

// 下载图片
const handleDownload = () => {
  if (!previewImage.value) return
  
  // 创建下载链接
  const link = document.createElement('a')
  link.href = previewImage.value
  link.download = `商品图_${formData.keywords}_${dayjs().format('YYYYMMDDHHmmss')}.png`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  
  ElMessage.success('图片下载成功')
}

// 重置表单
const handleReset = () => {
  formRef.value.resetFields()
  fileList.value = []
  generateStatus.value = null
}

// 编辑图片（占位功能）
const handleEditImage = () => {
  ElMessage.info('图片编辑功能开发中...')
}

// 保存到历史
const handleSaveHistory = () => {
  saveToHistory()
  ElMessage.success('已保存到生成历史')
}

// 保存历史记录
const saveToHistory = () => {
  if (!previewImage.value) return
  
  historyList.value.unshift({
    image: previewImage.value,
    keywords: formData.keywords,
    style: formData.style,
    genStyle: formData.genStyle,
    time: new Date().getTime()
  })
  
  // 最多保留10条记录
  if (historyList.value.length > 10) {
    historyList.value = historyList.value.slice(0, 10)
  }
}

// 预览历史记录
const previewHistory = (item) => {
  previewImage.value = item.image
  formData.style = item.style
  formData.keywords = item.keywords
  formData.genStyle = item.genStyle
  generateStatus.value = { type: 'info', message: '已加载历史生成图' }
}

// 删除单条历史
const deleteHistory = (index) => {
  ElMessageBox.confirm(
    '确定要删除这条记录吗？',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    historyList.value.splice(index, 1)
    ElMessage.success('删除成功')
  })
}

// 清空历史记录
const clearHistory = () => {
  ElMessageBox.confirm(
    '确定要清空所有生成历史吗？',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    historyList.value = []
    ElMessage.success('历史记录已清空')
  })
}

// 格式化时间
const formatTime = (timestamp) => {
  return dayjs(timestamp).format('YYYY-MM-DD HH:mm:ss')
}

// 初始化
onMounted(() => {
  // 模拟加载历史记录
  setTimeout(() => {
    historyList.value = [
      {
        image: 'https://picsum.photos/800/1000?random=1',
        keywords: '夏季纯棉T恤',
        style: 'retro',
        genStyle: 'realistic',
        time: dayjs().subtract(1, 'hour').valueOf()
      },
      {
        image: 'https://picsum.photos/800/1000?random=2',
        keywords: '商务休闲裤',
        style: 'retro',
        genStyle: 'simple',
        time: dayjs().subtract(2, 'hour').valueOf()
      }
    ]
  }, 500)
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

/* 表单标题 */
.form-title {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.form-title i {
  font-size: 18px;
  color: #67c23a;
  margin-right: 8px;
}

.form-title span {
  font-size: 16px;
  font-weight: 600;
  color: #e5e5e5;
}

/* 表单样式 */
.generate-form {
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
  border-color: #67c23a;
  background-color: #3a3a4a;
}

:deep(.el-upload-list--picture-card .el-upload-list__item) {
  background-color: #333344;
  border: 1px solid #444455;
}

.text-gray {
  color: #999;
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

/* 历史记录面板 */
.history-panel {
  background-color: #282838;
  padding: 24px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  border: 1px solid #333344;
}

.history-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.history-title i {
  font-size: 16px;
  color: #409eff;
  margin-right: 8px;
}

.history-title span {
  font-size: 15px;
  font-weight: 600;
  color: #e5e5e5;
}

.clear-history {
  color: #f56c6c;
  font-size: 12px;
}

/* 历史列表 */
.history-list {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  max-height: 200px;
  overflow-y: auto;
  padding-right: 8px;
}

.history-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px;
  background-color: #333344;
  border-radius: 8px;
  width: calc(50% - 8px);
  cursor: pointer;
  transition: all 0.2s;
}

.history-item:hover {
  background-color: #3a3a4a;
  transform: translateY(-2px);
}

.history-img {
  width: 60px;
  height: 80px;
  border-radius: 4px;
  object-fit: cover;
}

.history-info {
  flex: 1;
  overflow: hidden;
}

.history-info .keywords {
  margin: 0 0 4px 0;
  font-size: 13px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  color: #e5e5e5;
}

.history-info .time {
  margin: 0;
  font-size: 11px;
  color: #999;
}

.history-del {
  color: #f56c6c;
  font-size: 14px;
  opacity: 0.7;
}

.history-del:hover {
  opacity: 1;
}

/* 右侧预览区 */
.preview-area {
  width: 460px;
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

.preview-placeholder {
  width: 380px;
  height: 480px;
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
  border-color: #67c23a;
}

.preview-placeholder i {
  font-size: 56px;
  margin-bottom: 20px;
  color: #666;
  transition: all 0.3s;
}

.preview-placeholder:hover i {
  color: #67c23a;
  transform: scale(1.1);
}

.preview-placeholder p {
  margin: 0;
  font-size: 14px;
  line-height: 1.5;
  text-align: center;
}

.preview-image-wrapper {
  width: 380px;
  height: 480px;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.3);
  cursor: zoom-in;
  transition: all 0.3s;
}

.preview-image-wrapper:hover {
  transform: translateY(-4px);
  box-shadow: 0 12px 40px rgba(0, 0, 0, 0.4);
}

.preview-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* 状态提示 */
.status-tips {
  margin-top: 16px;
  width: 100%;
  text-align: center;
}

/* 预览操作按钮 */
.preview-operations {
  display: flex;
  gap: 12px;
  margin-top: 20px;
  justify-content: center;
}

/* 弹窗预览图 */
.dialog-preview-img {
  width: 100%;
  border-radius: 8px;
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
@media (max-width: 1400px) {
  .preview-area {
    width: 400px;
  }
  
  .preview-image-wrapper, .preview-placeholder {
    width: 340px;
    height: 440px;
  }
  
  .history-item {
    width: 100%;
  }
}

@media (max-width: 1200px) {
  .preview-area {
    width: 360px;
  }
  
  .preview-image-wrapper, .preview-placeholder {
    width: 300px;
    height: 400px;
  }
}

/* 深色模式适配 */
:deep(.el-dialog) {
  --el-dialog-bg-color: #282838;
  --el-dialog-header-text-color: #fff;
  --el-dialog-body-text-color: #fff;
}

:deep(.el-progress__text) {
  color: #fff !important;
}

:deep(.el-tag--dark) {
  --el-tag-bg-color: #333344;
  --el-tag-border-color: #444455;
}
</style>