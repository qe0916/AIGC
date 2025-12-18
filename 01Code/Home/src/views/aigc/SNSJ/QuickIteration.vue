<template>
  <div class="rapid-iteration-page">
    <Sidebar />
    <!-- 控制面板 -->
    <div class="control-panel">
      <!-- 底图区域 -->
      <div class="section">
        <h3 class="section-title">底图</h3>
        
        <!-- 指令类型选项卡 -->
        <div class="tabs">
          <button 
            class="tab active" 
            @click="changeTab('instruction')"
            @mouseenter="hoveredTab = 'instruction'"
            @mouseleave="hoveredTab = ''"
          >指令编辑</button>
          <button 
            class="tab" 
            @click="changeTab('partial')"
            @mouseenter="hoveredTab = 'partial'"
            @mouseleave="hoveredTab = ''"
          >局部重绘</button>
          <button 
            class="tab" 
            @click="changeTab('enhance')"
            @mouseenter="hoveredTab = 'enhance'"
            @mouseleave="hoveredTab = ''"
          >高清修复</button>
        </div>
        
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
          <p class="upload-text">{{ fileList.length > 0 ? '点击或拖拽继续上传' : '上传原图 (.jpg/.png)' }}</p>
          <p 
            class="upload-history" 
            @click.stop="selectFromHistory"
            :class="{ 'active': isHistoryMenuOpen }"
          >
            从历史创作选择
          </p>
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
        <p class="section-desc">请描述指令内容</p>
        <textarea class="text-input" placeholder="输入指令描述..." v-model="instruction"></textarea>
      </div>
      
      <!-- 推荐内容 -->
      <div class="section">
        <h3 class="section-title">推荐标签</h3>
        <div class="tags-container">
          <div v-for="tag in recommendedTags" :key="tag" class="tag-item" @click="toggleTag(tag)">
            {{ tag }}
          </div>
        </div>
      </div>
      
      <!-- 文本参考 -->
      <div class="section">
        <h3 class="section-title">文本参考</h3>
        <input type="range" class="slider" min="0" max="100" v-model="textReference">
      </div>
      
      <!-- 重绘强度 -->
      <div class="section">
        <h3 class="section-title">重绘强度</h3>
        <input type="range" class="slider" min="0" max="100" v-model="redrawIntensity">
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
          <span>消耗: 2</span>
        </div>
        <button 
          class="generate-btn" 
          @click="handleGenerate"
          :class="{ 'active': isGenerating }"
          :disabled="isGenerating || !instruction.trim()"
        >
          <el-icon v-if="!isGenerating"><Sparkles /></el-icon>
          <el-icon v-else><Loading /></el-icon>
          {{ isGenerating ? '生成中...' : '立即生成' }}
        </button>
      </div>
    </div>
    
    <!-- 主内容区 -->
    <div class="main-content">
      <!-- 顶部导航 -->
      <div class="top-nav">
        <h2 class="page-title">快速迭代</h2>
        
        <div class="selectors">
          <select class="nav-select">
            <option>语义理解</option>
            <option>其他选项</option>
          </select>
          <select class="nav-select">
            <option>wanz-2.1m...</option>
            <option>其他模型</option>
          </select>
        </div>
        
        <div class="content-tabs">
        <button 
          class="content-tab" 
          :class="{ 'active': activeContentType === 'all' }"
          @click="changeContentType('all')"
          @mouseenter="hoveredContentType = 'all'"
          @mouseleave="hoveredContentType = ''"
        >全部</button>
        <button 
          class="content-tab active" 
          :class="{ 'active': activeContentType === 'images' }"
          @click="changeContentType('images')"
          @mouseenter="hoveredContentType = 'images'"
          @mouseleave="hoveredContentType = ''"
        >图片</button>
        <button 
          class="content-tab" 
          :class="{ 'active': activeContentType === 'videos' }"
          @click="changeContentType('videos')"
          @mouseenter="hoveredContentType = 'videos'"
          @mouseleave="hoveredContentType = ''"
        >视频</button>
        <button 
          class="content-tab" 
          :class="{ 'active': activeContentType === 'music' }"
          @click="changeContentType('music')"
          @mouseenter="hoveredContentType = 'music'"
          @mouseleave="hoveredContentType = ''"
        >音乐</button>
        <button 
          class="content-tab" 
          :class="{ 'active': activeContentType === '3d' }"
          @click="changeContentType('3d')"
          @mouseenter="hoveredContentType = '3d'"
          @mouseleave="hoveredContentType = ''"
        >3D</button>
      </div>
      </div>
      
      <!-- 预览区域 -->
      <div class="preview-area" :class="{ 'generating': isGenerating }">
        <div v-if="!isGenerating && !generatedImage" class="preview-placeholder">
          <el-icon class="preview-icon"><Picture /></el-icon>
          <p class="preview-text">图片预览将显示在这里</p>
          <p class="preview-subtext">完成设置后点击"立即生成"按钮</p>
        </div>
        <div v-else-if="isGenerating" class="generating-container">
          <div class="generating-spinner">
            <el-icon :size="48" class="spinning-icon"><Loading /></el-icon>
          </div>
          <div class="generating-text">正在生成迭代内容...</div>
          <div class="generating-progress">
            <el-progress 
              :percentage="generationProgress" 
              :stroke-width="3"
              :color="['#10b981', '#409eff']"
            ></el-progress>
          </div>
        </div>
        <div v-else class="result-container">
          <div class="result-header">
            <h3>生成结果</h3>
            <el-button type="text" @click="clearResult">
              <el-icon><Delete /></el-icon> 清空
            </el-button>
          </div>
          <div class="result-content">
            <div class="result-image">
              <img :src="generatedImage" alt="生成的图片" />
            </div>
            <div class="result-actions">
              <el-button type="primary" size="small" @click="regenerate">
                <el-icon><Refresh /></el-icon> 重新生成
              </el-button>
              <el-button type="default" size="small" @click="saveResult">
                <el-icon><Download /></el-icon> 保存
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
import { ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

// 数据绑定
const instruction = ref('')
const textReference = ref(0)
const redrawIntensity = ref(0)
const aspectRatio = ref('1:1')
const selectedTags = ref([])
const recommendedTags = ref(['现代风格', '简约', '北欧', '轻奢', '美式', '新中式'])

// 新增状态变量
const activeTab = ref('instruction')
const activeContentType = ref('images')
const isGenerating = ref(false)
const generationProgress = ref(0)
const generatedImage = ref('')
const isUploadHovered = ref(false)
const fileList = ref([])
const isHistoryMenuOpen = ref(false)
const hoveredTab = ref('')
const hoveredContentType = ref('')
const fileInput = ref(null)

// 交互逻辑
const handleGenerate = () => {
  if (!instruction.trim()) {
    ElMessage.warning('请输入指令描述')
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  
  // 模拟生成过程
  const interval = setInterval(() => {
    generationProgress.value += 5
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      generatedImage.value = 'https://picsum.photos/800/600?random=' + Math.random()
      isGenerating.value = false
      ElMessage.success('迭代生成完成！')
    }
  }, 100)
}

const toggleTag = (tag) => {
  const index = selectedTags.value.indexOf(tag)
  if (index === -1) {
    selectedTags.value.push(tag)
    ElMessage.success(`已添加标签: ${tag}`)
  } else {
    selectedTags.value.splice(index, 1)
    ElMessage.info(`已移除标签: ${tag}`)
  }
}

const selectFromHistory = () => {
  isHistoryMenuOpen.value = true
  ElMessage.info('从历史创作选择功能待实现')
  // 模拟关闭历史菜单
  setTimeout(() => {
    isHistoryMenuOpen.value = false
  }, 1500)
}

// 新增交互函数
const changeTab = (tabName) => {
  activeTab.value = tabName
  ElMessage.info(`切换到${tabName === 'instruction' ? '指令编辑' : tabName === 'partial' ? '局部重绘' : '高清修复'}`)
}

const changeContentType = (contentType) => {
  activeContentType.value = contentType
  ElMessage.info(`切换到${contentType === 'all' ? '全部' : contentType === 'images' ? '图片' : contentType === 'videos' ? '视频' : contentType === 'music' ? '音乐' : '3D'}`)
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
  ElMessageBox.confirm('确定要清空结果吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    generatedImage.value = ''
    ElMessage.success('结果已清空')
  }).catch(() => {
    // 取消操作
  })
}

const regenerate = () => {
  handleGenerate()
}

const saveResult = () => {
  ElMessage.success('保存功能待实现')
}
</script>

<style scoped>
.rapid-iteration-page {
  display: flex;
  height: 100vh;
  background-color: #0a0a0f;
  color: #fff;
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
}

/* 控制面板样式 */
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
}

/* 上传区域样式 */
.upload-area {
  background-color: #374151;
  border-radius: 8px;
  padding: 30px 20px;
  text-align: center;
  cursor: pointer;
  transition: background-color 0.2s;
}

.upload-area:hover {
  background-color: #4b5563;
}

.upload-icon {
  font-size: 24px;
  color: #9ca3af;
  margin-bottom: 8px;
  display: inline-block;
}

.upload-text {
  font-size: 13px;
  color: #d1d5db;
  margin-bottom: 4px;
}

.upload-history {
  font-size: 12px;
  color: #10b981;
  cursor: pointer;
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

.slider {
  width: 100%;
  height: 4px;
  background-color: #374151;
  border-radius: 2px;
  appearance: none;
  outline: none;
}

.slider::-webkit-slider-thumb {
  appearance: none;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  background-color: #10b981;
  cursor: pointer;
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
  transition: all 0.3s;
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
  transition: all 0.3s;
}

.content-tab:hover {
  background-color: #374151;
  color: #10b981;
  transform: translateY(-2px);
}

.content-tab.active {
  background-color: #374151;
  color: #10b981;
}

/* 预览区域 */
.preview-area {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
  transition: all 0.3s;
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
  transition: all 0.3s;
}

.preview-placeholder:hover {
  border-color: #10b981;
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

.result-content {
  flex: 1;
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.result-image {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #111827;
  border-radius: 6px;
  overflow: hidden;
}

.result-image img {
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
  transition: all 0.3s;
}

.result-image img:hover {
  transform: scale(1.02);
}

.result-actions {
  display: flex;
  gap: 10px;
  justify-content: center;
}

.result-actions .el-button {
  font-size: 13px;
  padding: 8px 16px;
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