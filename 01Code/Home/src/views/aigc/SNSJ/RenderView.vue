<template>
  <div class="render-view-page">
    <Sidebar />
    <!-- 控制面板 -->
    <div class="control-panel">
      <!-- 底图区域 -->
      <div class="section">
        <h3 class="section-title">底图</h3>
        
        <!-- 视图类型选项卡 -->
        <el-tabs v-model="activeTab" class="content-tabs">
          <el-tab-pane label="模型视图" name="model"></el-tab-pane>
          <el-tab-pane label="效果图" name="render"></el-tab-pane>
        </el-tabs>
        
        <!-- 上传区域 -->
        <div 
          class="upload-area" 
          :class="{ 'active': isUploadHovered || fileList.length > 0 }"
          @mouseenter="isUploadHovered = true"
          @mouseleave="isUploadHovered = false"
          @click="triggerFileUpload"
        >
          <input 
            ref="fileInput" 
            type="file" 
            accept=".jpg,.png" 
            class="file-input" 
            @change="handleFileChange"
          />
          <el-icon class="upload-icon"><Upload /></el-icon>
          <p class="upload-text">{{ fileList.length > 0 ? '点击或拖拽继续上传' : '上传模型图 (.jpg/.png)' }}</p>
          <p 
            class="upload-history" 
            @click.stop="selectFromHistory"
            :class="{ 'active': isHistoryMenuOpen }"
          >从历史创作选择</p>
        </div>
        <!-- 文件预览 -->
        <div v-if="fileList.length > 0" class="file-preview">
          <div class="preview-title">已上传 {{ fileList.length }} 个文件</div>
          <div class="preview-list">
            <div 
              v-for="(file, index) in fileList" 
              :key="file.uid || index" 
              class="preview-item"
            >
              <el-icon><Document /></el-icon>
              <span class="file-name">{{ file.name }}</span>
              <el-button 
                type="text" 
                size="small"
                @click.stop="handleFileRemove(file, fileList)"
              >
                <el-icon><Delete /></el-icon>
              </el-button>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 指令描述 -->
      <div class="section">
        <h3 class="section-title">指令描述</h3>
        <p class="section-desc">请描述重绘区内内容</p>
        <textarea class="text-input" placeholder="输入重绘内容描述..." v-model="instruction"></textarea>
      </div>
      
      <!-- 文本参考 -->
      <div class="section">
        <h3 class="section-title">文本参考</h3>
        <div class="slider-container">
          <input type="range" class="slider" min="0" max="100" v-model="textReference">
          <div class="slider-value">{{ textReference }}%</div>
        </div>
      </div>
      
      <!-- 重绘强度 -->
      <div class="section">
        <h3 class="section-title">重绘强度</h3>
        <div class="slider-container">
          <input type="range" class="slider" min="0" max="100" v-model="redrawIntensity">
          <div class="slider-value">{{ redrawIntensity }}%</div>
        </div>
      </div>
      
      <!-- 尺寸比例 -->
      <div class="section">
        <h3 class="section-title">尺寸比例</h3>
        <select class="select-input" v-model="aspectRatio">
          <option value="1:1">1:1 正方形</option>
          <option value="4:3">4:3 标准</option>
          <option value="16:9">16:9 宽屏</option>
          <option value="9:16">9:16 竖屏</option>
        </select>
      </div>
      
      <!-- 生成按钮 -->
      <div class="generate-section">
        <div class="cost-info">
          <el-icon class="cost-icon"><Diamond /></el-icon>
          <span>消耗: 2</span>
        </div>
        <button 
          class="generate-btn" 
          @click="handleGenerate"
          :class="{ 'active': isGenerating }"
          :disabled="isGenerating"
        >
          <el-icon v-if="!isGenerating"><Camera /></el-icon>
          <el-icon v-else><Loading /></el-icon>
          {{ isGenerating ? '渲染中...' : '立即生成' }}
        </button>
      </div>
    </div>
    
    <!-- 主内容区 -->
    <div class="main-content">
      <!-- 顶部导航 -->
      <div class="top-nav">
        <h2 class="page-title">渲染视图</h2>
        
        <div class="selectors">
          <select class="nav-select" v-model="renderEngine">
            <option value="firefly">火焰引擎</option>
            <option value="other">其他引擎</option>
          </select>
          <select class="nav-select" v-model="renderModel">
            <option value="premium">premium_2...</option>
            <option value="standard">标准模型</option>
          </select>
        </div>
        
        <el-tabs v-model="contentType" class="content-tabs">
          <el-tab-pane label="全部" name="all"></el-tab-pane>
          <el-tab-pane label="图片" name="image"></el-tab-pane>
          <el-tab-pane label="视频" name="video"></el-tab-pane>
          <el-tab-pane label="音乐" name="music"></el-tab-pane>
          <el-tab-pane label="3D" name="3d"></el-tab-pane>
        </el-tabs>
      </div>
      
      <!-- 预览区域 -->
      <div class="preview-area" :class="{ 'generating': isGenerating }">
        <div v-if="!isGenerating && !renderedImage" class="preview-placeholder">
          <el-icon class="preview-icon"><Picture /></el-icon>
          <p class="preview-text">渲染结果将显示在这里</p>
          <p class="preview-subtext">完成设置后点击"立即生成"按钮</p>
        </div>
        <div v-else-if="isGenerating" class="generating-container">
          <div class="generating-spinner">
            <el-icon :size="48" class="spinning-icon"><Loading /></el-icon>
          </div>
          <div class="generating-text">正在渲染图像...</div>
          <div class="generating-progress">
            <el-progress 
              :percentage="renderProgress" 
              :stroke-width="3"
              :color="['#10b981', '#34d399']"
            ></el-progress>
          </div>
        </div>
        <div v-else class="result-container">
          <div class="result-header">
            <h3>渲染结果</h3>
            <div class="result-actions">
              <el-button type="text" @click="clearResult">
                <el-icon><Delete /></el-icon> 清空
              </el-button>
              <el-button type="text" @click="downloadResult">
                <el-icon><Download /></el-icon> 下载
              </el-button>
            </div>
          </div>
          <div class="result-content">
            <div class="result-image">
              <img :src="renderedImage" alt="渲染的图片" />
            </div>
            <div class="result-info">
              <div class="info-item">
                <span class="info-label">渲染引擎:</span>
                <span class="info-value">{{ renderEngine === 'firefly' ? '火焰引擎' : '其他引擎' }}</span>
              </div>
              <div class="info-item">
                <span class="info-label">渲染模型:</span>
                <span class="info-value">{{ renderModel === 'premium' ? '高级模型' : '标准模型' }}</span>
              </div>
              <el-button type="primary" size="small" @click="regenerate">
                <el-icon><Refresh /></el-icon> 重新渲染
              </el-button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import { ref, watch, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
// 所有Element Plus图标已在main.js中全局注册，无需单独导入

// 数据绑定
const instruction = ref('')
const textReference = ref(0)
const redrawIntensity = ref(0)
const aspectRatio = ref('1:1')
const renderEngine = ref('firefly')
const renderModel = ref('premium')
const contentType = ref('image')
const activeTab = ref('model') // 视图类型选项卡

// 新增状态变量
const isGenerating = ref(false)
const renderProgress = ref(0)
const renderedImage = ref('')
const isUploadHovered = ref(false)
const fileList = ref([])
const isHistoryMenuOpen = ref(false)
const hoveredContentType = ref('')
const hoveredTab = ref('')
const fileInput = ref(null)

// 交互逻辑
const selectFromHistory = () => {
  isHistoryMenuOpen.value = true
  ElMessage.info('从历史创作选择功能待实现')
  // 模拟关闭历史菜单
  setTimeout(() => {
    isHistoryMenuOpen.value = false
  }, 1500)
}

// 滑块交互增强

// 监听滑块值变化，更新CSS变量
watch(textReference, (newVal) => {
  const sliders = document.querySelectorAll('.slider-container .slider')
  if (sliders.length > 0) {
    sliders[0].style.setProperty('--slider-value', `${newVal}%`)
  }
})

watch(redrawIntensity, (newVal) => {
  const sliders = document.querySelectorAll('.slider-container .slider')
  if (sliders.length > 1) {
    sliders[1].style.setProperty('--slider-value', `${newVal}%`)
  }
})

// 初始化滑块状态
textReference.value = 50
redrawIntensity.value = 50

// 组件挂载时初始化滑块样式
onMounted(() => {
  const sliders = document.querySelectorAll('.slider-container .slider')
  if (sliders.length > 0) {
    sliders[0].style.setProperty('--slider-value', `${textReference.value}%`)
  }
  if (sliders.length > 1) {
    sliders[1].style.setProperty('--slider-value', `${redrawIntensity.value}%`)
  }
})

const handleGenerate = () => {
  if (!instruction.value.trim()) {
    ElMessage.warning('请输入重绘内容描述')
    return
  }
  
  isGenerating.value = true
  renderProgress.value = 0
  
  // 模拟渲染过程
  const interval = setInterval(() => {
    renderProgress.value += 5
    if (renderProgress.value >= 100) {
      clearInterval(interval)
      renderedImage.value = 'https://picsum.photos/800/600?random=' + Math.random()
      isGenerating.value = false
      ElMessage.success('渲染完成！')
    }
  }, 100)
}

// 新增交互函数
const changeContentType = (type) => {
  contentType.value = type
  ElMessage.info(`切换到${type === 'all' ? '全部' : type === 'image' ? '图片' : type === 'video' ? '视频' : type === 'music' ? '音乐' : '3D'}`)
}

const changeTab = (tab) => {
  activeTab.value = tab
  ElMessage.info(`切换到${tab === 'model' ? '模型视图' : '效果图'}`)
}

const triggerFileUpload = () => {
  fileInput.value?.click()
}

const handleFileChange = (event) => {
  const files = Array.from(event.target.files)
  if (files.length > 0) {
    files.forEach(file => {
      fileList.value.push({
        name: file.name,
        uid: Date.now() + Math.random().toString(36).substr(2, 9)
      })
    })
    ElMessage.success(`已上传 ${files.length} 个文件`)
    // 清空input的值，以便可以重新选择同一个文件
    event.target.value = ''
  }
}

const handleFileRemove = (file, files) => {
  const index = files.indexOf(file)
  if (index > -1) {
    files.splice(index, 1)
    ElMessage.success('文件已移除')
  }
}

const clearResult = () => {
  ElMessageBox.confirm('确定要清空渲染结果吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    renderedImage.value = ''
    ElMessage.success('结果已清空')
  }).catch(() => {
    // 取消操作
  })
}

const regenerate = () => {
  handleGenerate()
}

const downloadResult = () => {
  ElMessage.success('下载功能待实现')
}
</script>

<style scoped>
.render-view-page {
  display: flex;
  height: 100vh;
  background-color: #0a0a0f;
  color: #fff;
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
}

/* 控制面板样式 - 保持与之前一致 */
.control-panel {
  width: 300px;
  background-color: #111827;
  border-right: 1px solid #374151;
  padding: 20px;
  overflow-y: auto;
}

.section {
  margin-bottom: 30px;
}

.section-title {
  font-size: 14px;
  font-weight: 500;
  color: #9ca3af;
  margin-bottom: 12px;
}

.section-desc {
  font-size: 12px;
  color: #9ca3af;
  margin-bottom: 8px;
}

/* 选项卡样式 */
.tabs {
  display: flex;
  margin-bottom: 16px;
  border-bottom: 1px solid #374151;
}

.tab {
  padding: 8px 12px;
  background: transparent;
  border: none;
  color: #9ca3af;
  font-size: 13px;
  cursor: pointer;
  position: relative;
  transition: all 0.3s ease;
}

.tab:hover {
  color: #10b981;
  background-color: rgba(16, 185, 129, 0.1);
}

.tab.active {
  color: #10b981;
}

.tab.active::after {
  content: '';
  position: absolute;
  bottom: -1px;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: #10b981;
  animation: slideIn 0.3s ease;
}

@keyframes slideIn {
  from {
    width: 0;
  }
  to {
    width: 100%;
  }
}

/* 上传区域样式 */
.upload-area {
  background-color: #374151;
  border-radius: 8px;
  padding: 30px 20px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
  border: 2px dashed transparent;
}

.upload-area:hover,
.upload-area.active {
  background-color: #4b5563;
  border-color: #10b981;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(16, 185, 129, 0.1);
}

.upload-area:active {
  transform: translateY(0);
}

.upload-icon {
  font-size: 24px;
  color: #9ca3af;
  margin-bottom: 8px;
  display: inline-block;
  transition: color 0.3s ease;
}

.upload-area:hover .upload-icon,
.upload-area.active .upload-icon {
  color: #10b981;
  transform: scale(1.1);
}

.upload-text {
  font-size: 13px;
  color: #d1d5db;
  margin-bottom: 4px;
  transition: color 0.3s ease;
}

.upload-history {
  font-size: 12px;
  color: #10b981;
  cursor: pointer;
  transition: all 0.3s ease;
}

.upload-history:hover,
.upload-history.active {
  color: #34d399;
  text-decoration: underline;
  transform: translateY(-1px);
}

.file-input {
  display: none;
}

/* 文件预览 */
.file-preview {
  margin-top: 15px;
  padding: 10px;
  background-color: #1f2937;
  border-radius: 8px;
  animation: fadeIn 0.3s ease;
}

.preview-title {
  font-size: 12px;
  color: #9ca3af;
  margin-bottom: 10px;
}

.preview-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.preview-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 6px;
  background-color: #374151;
  border-radius: 6px;
  font-size: 13px;
  transition: all 0.3s ease;
}

.preview-item:hover {
  background-color: #4b5563;
  transform: translateX(5px);
}

.file-name {
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  color: #d1d5db;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(-10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

/* 输入控件样式 */
.text-input {
  width: 100%;
  background-color: #374151;
  border: none;
  border-radius: 8px;
  padding: 12px;
  color: #d1d5db;
  min-height: 100px;
  resize: vertical;
  font-family: inherit;
  font-size: 13px;
}

.text-input:focus {
  outline: none;
  box-shadow: 0 0 0 2px rgba(16, 185, 129, 0.3);
}

.text-input::placeholder {
  color: #9ca3af;
}

.slider-container {
  position: relative;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.slider {
  width: 100%;
  height: 6px;
  background: linear-gradient(to right, #10b981 0%, #10b981 var(--slider-value), #374151 var(--slider-value), #374151 100%);
  border-radius: 3px;
  appearance: none;
  outline: none;
  transition: all 0.2s ease;
}

.slider::-webkit-slider-thumb {
  appearance: none;
  width: 20px;
  height: 20px;
  border-radius: 50%;
  background-color: #10b981;
  cursor: pointer;
  box-shadow: 0 2px 8px rgba(16, 185, 129, 0.3);
  transition: all 0.2s ease;
}

.slider::-webkit-slider-thumb:hover {
  transform: scale(1.2);
  box-shadow: 0 4px 12px rgba(16, 185, 129, 0.4);
}

.slider::-webkit-slider-thumb:active {
  transform: scale(1.3);
  box-shadow: 0 4px 16px rgba(16, 185, 129, 0.5);
}

.slider-value {
  text-align: right;
  color: #10b981;
  font-weight: 500;
  font-size: 14px;
  transition: all 0.2s ease;
}

.select-input {
  width: 100%;
  background-color: #374151;
  border: none;
  border-radius: 8px;
  padding: 10px 12px;
  color: #d1d5db;
  font-size: 13px;
  appearance: none;
  background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='12' viewBox='0 0 24 24' fill='none' stroke='%239ca3af' stroke-width='2' stroke-linecap='round' stroke-linejoin='round'%3E%3Cpolyline points='6 9 12 15 18 9'%3E%3C/polyline%3E%3C/svg%3E");
  background-repeat: no-repeat;
  background-position: right 12px center;
}

/* 生成按钮区域 */
.generate-section {
  margin-top: 20px;
}

.cost-info {
  font-size: 12px;
  color: #9ca3af;
  margin-bottom: 10px;
  display: flex;
  align-items: center;
  gap: 4px;
}

.cost-icon {
  font-size: 14px;
}

.generate-btn {
  width: 100%;
  background-color: #10b981;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 12px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
}

.generate-btn:hover:not(:disabled) {
  background-color: #059669;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(16, 185, 129, 0.3);
}

.generate-btn:active:not(:disabled) {
  transform: translateY(0);
}

.generate-btn:disabled {
  background-color: #4b5563;
  cursor: not-allowed;
  opacity: 0.7;
}

.generate-btn.active {
  animation: pulse 1.5s infinite;
}

@keyframes pulse {
  0%, 100% {
    box-shadow: 0 0 0 0 rgba(16, 185, 129, 0.4);
  }
  50% {
    box-shadow: 0 0 0 10px rgba(16, 185, 129, 0);
  }
}

/* 主内容区样式 */
.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  background-color: #111827;
}

/* 顶部导航 */
.top-nav {
  padding: 16px 20px;
  border-bottom: 1px solid #374151;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.page-title {
  font-size: 18px;
  font-weight: 500;
  color: #d1d5db;
}

.selectors {
  display: flex;
  gap: 12px;
}

.nav-select {
  background-color: #374151;
  border: none;
  border-radius: 6px;
  padding: 6px 30px 6px 12px;
  color: #d1d5db;
  font-size: 13px;
  appearance: none;
  background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='12' viewBox='0 0 24 24' fill='none' stroke='%239ca3af' stroke-width='2' stroke-linecap='round' stroke-linejoin='round'%3E%3Cpolyline points='6 9 12 15 18 9'%3E%3C/polyline%3E%3C/svg%3E");
  background-repeat: no-repeat;
  background-position: right 10px center;
}

.content-tabs {
  display: flex;
  gap: 4px;
}

.content-tab {
  padding: 6px 12px;
  background: transparent;
  border: none;
  color: #9ca3af;
  font-size: 13px;
  cursor: pointer;
  border-radius: 4px;
  transition: all 0.3s ease;
}

.content-tab:hover {
  background-color: #374151;
  color: #10b981;
  transform: translateY(-2px);
}

.content-tab.active {
  background-color: #374151;
  color: #10b981;
  animation: tabActive 0.3s ease;
}

@keyframes tabActive {
  from {
    transform: scale(0.95);
  }
  to {
    transform: scale(1);
  }
}

/* 预览区域样式 */
.preview-area {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
  transition: all 0.3s ease;
}

.preview-area.generating {
  background-color: #0f172a;
}

.preview-placeholder {
  text-align: center;
  padding: 40px;
  border: 2px dashed #374151;
  border-radius: 8px;
  width: 100%;
  max-width: 800px;
  transition: all 0.3s ease;
}

.preview-placeholder:hover {
  border-color: #10b981;
  background-color: rgba(16, 185, 129, 0.05);
}

/* 生成中状态 */
.generating-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  gap: 20px;
  padding: 40px;
  width: 100%;
  max-width: 800px;
}

.generating-spinner {
  display: flex;
  justify-content: center;
  align-items: center;
}

.spinning-icon {
  animation: rotate 2s linear infinite;
  color: #10b981;
}

@keyframes rotate {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.generating-text {
  font-size: 16px;
  color: #10b981;
  font-weight: 500;
}

.generating-progress {
  width: 100%;
  max-width: 300px;
}

/* 结果容器 */
.result-container {
  width: 100%;
  max-width: 800px;
  height: 100%;
  display: flex;
  flex-direction: column;
  background-color: #1f2937;
  border-radius: 8px;
  overflow: hidden;
  animation: slideUp 0.3s ease;
}

@keyframes slideUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.result-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #374151;
}

.result-header h3 {
  margin: 0;
  font-size: 16px;
  color: #d1d5db;
}

.result-actions {
  display: flex;
  gap: 10px;
}

.result-content {
  flex: 1;
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 15px;
  overflow: hidden;
}

.result-image {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #111827;
  border-radius: 6px;
  overflow: hidden;
  transition: all 0.3s ease;
}

.result-image img {
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
  transition: all 0.3s ease;
}

.result-image:hover {
  box-shadow: 0 0 0 2px rgba(16, 185, 129, 0.3);
}

.result-image img:hover {
  transform: scale(1.02);
}

.result-info {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.info-item {
  display: flex;
  gap: 10px;
  align-items: center;
}

.info-label {
  font-size: 13px;
  color: #9ca3af;
  width: 80px;
}

.info-value {
  font-size: 13px;
  color: #d1d5db;
}

/* 滚动条样式增强 */
.control-panel::-webkit-scrollbar {
  width: 6px;
}

.control-panel::-webkit-scrollbar-track {
  background: #1f2937;
  border-radius: 3px;
}

.control-panel::-webkit-scrollbar-thumb {
  background: #4b5563;
  border-radius: 3px;
  transition: background 0.3s ease;
}

.control-panel::-webkit-scrollbar-thumb:hover {
  background: #6b7280;
  transform: scale(1.2);
}

/* 预览区域 */
.preview-area {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.preview-placeholder {
  text-align: center;
  padding: 40px;
  border: 2px dashed #374151;
  border-radius: 8px;
  width: 100%;
  max-width: 800px;
}

.preview-icon {
  font-size: 48px;
  color: #4b5563;
  margin-bottom: 16px;
  display: inline-block;
}

.preview-text {
  font-size: 16px;
  color: #9ca3af;
  margin-bottom: 8px;
}

.preview-subtext {
  font-size: 13px;
  color: #6b7280;
}

/* 滚动条样式 */
.control-panel::-webkit-scrollbar {
  width: 6px;
}

.control-panel::-webkit-scrollbar-track {
  background: #1f2937;
  border-radius: 3px;
}

.control-panel::-webkit-scrollbar-thumb {
  background: #4b5563;
  border-radius: 3px;
}

.control-panel::-webkit-scrollbar-thumb:hover {
  background: #6b7280;
}
</style>