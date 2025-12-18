<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <div class="page-header">
        <h2>灵感生成</h2>
        <div class="header-controls">
          <el-select v-model="styleSelect" placeholder="选择风格" :class="{ 'active': styleSelect }">
            <el-option label="风格1" value="style1" />
            <el-option label="风格2" value="style2" />
          </el-select>
          <el-select v-model="modelSelect" placeholder="选择模型" :class="{ 'active': modelSelect }">
            <el-option label="模型1" value="model1" />
            <el-option label="模型2" value="model2" />
          </el-select>
        </div>
      </div>
      
      <div class="content-tabs">
        <el-tabs v-model="activeTab" @tab-click="handleTabClick">
          <el-tab-pane label="全部" name="all"></el-tab-pane>
          <el-tab-pane label="图片" name="images"></el-tab-pane>
          <el-tab-pane label="视频" name="videos"></el-tab-pane>
          <el-tab-pane label="音乐" name="music"></el-tab-pane>
          <el-tab-pane label="3D" name="3d"></el-tab-pane>
        </el-tabs>
      </div>
      
      <div class="main-content-area">
        <div class="left-panel">
          <div class="input-section">
            <h3>灵感描述</h3>
            <el-input 
              v-model="inspirationText" 
              type="textarea" 
              placeholder="描述您想生成的图片内容，或者是您的灵感创意关键词"
              :rows="4"
              :class="{ 'active': inspirationText.trim() }"
            ></el-input>
            <div class="tags-container">
              <el-tag 
                type="success" 
                effect="light" 
                @click="showReference"
                :class="{ 'active': showReferenceModal }"
                @mouseenter="hoveredTag = 'reference'"
                @mouseleave="hoveredTag = ''"
              >
                灵感参考
              </el-tag>
              <el-tag 
                type="info" 
                effect="light" 
                @click="voiceInput"
                :class="{ 'active': isVoiceRecording }"
                @mouseenter="hoveredTag = 'voice'"
                @mouseleave="hoveredTag = ''"
              >
                语音输入
              </el-tag>
            </div>
          </div>
          
          <div class="upload-section">
            <h3>上传参考图</h3>
            <div class="upload-container" :class="{ 'active': fileList.length > 0 }">
              <el-upload
                class="upload-demo"
                drag
                action="#"
                multiple
                :file-list="fileList"
                :on-preview="handleFilePreview"
                :on-remove="handleFileRemove"
                :on-change="handleFileChange"
              >
                <i class="el-icon-upload"></i>
                <div class="el-upload__text">{{ fileList.length > 0 ? '点击或拖拽继续上传' : '上传参考图 (opppm)' }}</div>
                <div class="el-upload__tip" @click="selectFromHistory" :class="{ 'active': isHistoryMenuOpen }">从历史创作选择</div>
              </el-upload>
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
          
          <div class="parameters-section">
            <h3>参考强度</h3>
            <el-slider 
              v-model="referenceStrength" 
              :min="0" 
              :max="100" 
              show-input
              @change="handleStrengthChange"
            />
            
            <h3>尺寸比例</h3>
            <div class="aspect-ratio-buttons">
              <el-button 
                type="primary" 
                size="small" 
                :class="{ 'active': aspectRatio === '1:1' }" 
                @click="aspectRatio = '1:1'"
              >1:1</el-button>
              <el-button 
                type="primary" 
                size="small" 
                :class="{ 'active': aspectRatio === '4:3' }" 
                @click="aspectRatio = '4:3'"
              >4:3</el-button>
              <el-button 
                type="primary" 
                size="small" 
                :class="{ 'active': aspectRatio === '16:9' }" 
                @click="aspectRatio = '16:9'"
              >16:9</el-button>
              <el-button 
                type="primary" 
                size="small" 
                :class="{ 'active': aspectRatio === '3:4' }" 
                @click="aspectRatio = '3:4'"
              >3:4</el-button>
              <el-button 
                type="primary" 
                size="small" 
                :class="{ 'active': aspectRatio === '9:16' }" 
                @click="aspectRatio = '9:16'"
              >9:16</el-button>
            </div>
          </div>
          
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 2</el-tag>
            </div>
            <el-button 
              type="success" 
              size="large" 
              style="width: 100%;" 
              @click="generateInspiration"
              :loading="isGenerating"
              :disabled="!inspirationText.trim()"
            >
              <el-icon><Sparkles /></el-icon> 立即生成
            </el-button>
          </div>
        </div>
        
        <div class="right-panel" :class="{ 'generating': isGenerating }">
          <!-- 右侧内容区域 -->
          <div v-if="!isGenerating && !generatedResult" class="panel-placeholder">
            <el-icon><Picture /></el-icon>
            <span>点击生成按钮查看结果</span>
          </div>
          <div v-else-if="isGenerating" class="generating-container">
            <div class="generating-spinner">
              <el-icon :size="48" class="spinning-icon"><Loading /></el-icon>
            </div>
            <div class="generating-text">正在生成灵感...</div>
            <div class="generating-progress">
              <el-progress 
                :percentage="generationProgress" 
                :stroke-width="3"
                :color="['#67c23a', '#409eff']"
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
                <img :src="generatedResult" alt="生成的图片" />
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
  </div>
</template>

<script setup>
import Sidebar from '@/components/aigc/Sidebar.vue'
import { ref, nextTick } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

const styleSelect = ref('')
const modelSelect = ref('')
const activeTab = ref('all')
const inspirationText = ref('')
const fileList = ref([])
const referenceStrength = ref(50)
const aspectRatio = ref('1:1')

// 新增状态变量
const isGenerating = ref(false)
const generationProgress = ref(0)
const showReferenceModal = ref(false)
const isVoiceRecording = ref(false)
const isHistoryMenuOpen = ref(false)
const hoveredTag = ref('')
const generatedResult = ref('')

// 交互逻辑
const showReference = () => {
  showReferenceModal.value = true
  ElMessage.info('灵感参考功能待实现')
  // 模拟关闭模态框
  setTimeout(() => {
    showReferenceModal.value = false
  }, 1500)
}

const voiceInput = () => {
  isVoiceRecording.value = true
  ElMessage.info('开始语音输入...')
  // 模拟语音输入
  setTimeout(() => {
    isVoiceRecording.value = false
    inspirationText.value += ' 现代简约风格 明亮通透'
    ElMessage.success('语音输入完成')
  }, 2000)
}

const selectFromHistory = () => {
  isHistoryMenuOpen.value = true
  ElMessage.info('从历史创作选择功能待实现')
  // 模拟关闭历史菜单
  setTimeout(() => {
    isHistoryMenuOpen.value = false
  }, 1500)
}

const generateInspiration = () => {
  if (!inspirationText.value.trim()) {
    ElMessage.warning('请输入灵感描述')
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  
  // 模拟生成过程
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      generatedResult.value = 'https://picsum.photos/800/600?random=' + Math.random()
      isGenerating.value = false
      ElMessage.success('灵感生成成功！')
    }
  }, 200)
}

// 新增交互函数
const handleTabClick = (tab) => {
  ElMessage.info(`切换到${tab.props.label}标签页`)
}

const handleStrengthChange = (value) => {
  // 可以在这里添加强度变化的响应逻辑
}

const handleFilePreview = (file) => {
  ElMessage.info(`预览文件：${file.name}`)
}

const handleFileRemove = (file, files) => {
  const index = files.indexOf(file)
  if (index > -1) {
    files.splice(index, 1)
    ElMessage.success('文件已移除')
  }
}

const handleFileChange = (file, fileList) => {
  ElMessage.success(`已上传文件：${file.name}`)
}

const regenerate = () => {
  generateInspiration()
}

const saveResult = () => {
  ElMessage.success('保存功能待实现')
}

const clearResult = () => {
  ElMessageBox.confirm('确定要清空结果吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    generatedResult.value = ''
    ElMessage.success('结果已清空')
  }).catch(() => {
    // 取消操作
  })
}
</script>

<style scoped>
.simple-page {
  display: flex;
  height: 100vh;
  background-color: #0a0a0f;
  color: #fff;
}
.main-content {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
.header-controls {
  display: flex;
  gap: 10px;
}
.header-controls .el-select {
  transition: all 0.2s;
}
.header-controls .el-select.active {
  border-color: #67c23a;
}
.content-tabs {
  margin-bottom: 20px;
}
.content-tabs .el-tabs__nav-wrap::after {
  background-color: #222;
}
.content-tabs .el-tabs__item {
  color: #999;
  transition: all 0.2s;
}
.content-tabs .el-tabs__item:hover {
  color: #67c23a;
}
.content-tabs .el-tabs__item.is-active {
  color: #67c23a;
}
.content-tabs .el-tabs__active-bar {
  background-color: #67c23a;
}
.main-content-area {
  display: flex;
  gap: 20px;
}
.left-panel {
  width: 350px;
  display: flex;
  flex-direction: column;
  gap: 20px;
}
.right-panel {
  flex: 1;
  background-color: #12121a;
  border-radius: 8px;
  transition: all 0.3s;
  overflow: hidden;
  position: relative;
}
.right-panel.generating {
  border-color: #67c23a;
}
.panel-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #666;
  gap: 10px;
}
.panel-placeholder .el-icon {
  font-size: 48px;
}
.input-section, .upload-section, .parameters-section {
  background-color: #12121a;
  padding: 20px;
  border-radius: 8px;
  transition: all 0.2s;
}
.input-section:hover, .upload-section:hover, .parameters-section:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
}
.tags-container {
  margin-top: 10px;
  display: flex;
  gap: 10px;
}
.tags-container .el-tag {
  cursor: pointer;
  transition: all 0.2s;
  border-radius: 20px;
  padding: 4px 16px;
}
.tags-container .el-tag:hover {
  transform: translateY(-2px);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.2);
}
.tags-container .el-tag.active {
  box-shadow: 0 0 0 2px rgba(103, 194, 58, 0.3);
}
.upload-container {
  margin-top: 10px;
  background-color: #1a1a24;
  border: 1px dashed #444;
  border-radius: 4px;
  padding: 20px;
  text-align: center;
  transition: all 0.3s;
  cursor: pointer;
}
.upload-container:hover {
  border-color: #67c23a;
  background-color: rgba(103, 194, 58, 0.1);
}
.upload-container.active {
  border-color: #67c23a;
  background-color: rgba(103, 194, 58, 0.1);
}
.upload-container .el-upload__tip {
  cursor: pointer;
  transition: all 0.2s;
  color: #67c23a;
}
.upload-container .el-upload__tip:hover {
  color: #85ce61;
  text-decoration: underline;
}
.upload-container .el-upload__tip.active {
  color: #85ce61;
}
.file-preview {
  margin-top: 15px;
  padding: 10px;
  background-color: #1a1a24;
  border-radius: 4px;
}
.preview-title {
  font-size: 12px;
  color: #999;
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
  background-color: #222;
  border-radius: 4px;
  font-size: 13px;
}
.preview-item .file-name {
  flex: 1;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.parameters-section h3 {
  margin-top: 20px;
  margin-bottom: 10px;
  font-size: 14px;
}
.aspect-ratio-buttons {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-top: 10px;
}
.aspect-ratio-buttons .el-button {
  transition: all 0.2s;
  background-color: #222;
  border-color: #444;
  color: #fff;
}
.aspect-ratio-buttons .el-button:hover {
  border-color: #67c23a;
  color: #67c23a;
  transform: translateY(-2px);
}
.aspect-ratio-buttons .el-button.active {
  background-color: #67c23a;
  border-color: #67c23a;
  color: white;
}
.generate-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.consumption-info {
  text-align: center;
}
.generate-section .el-button {
  transition: all 0.3s;
  border-radius: 4px;
  height: 44px;
  font-size: 16px;
}
.generate-section .el-button:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(103, 194, 58, 0.3);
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
}
.generating-spinner {
  display: flex;
  justify-content: center;
  align-items: center;
}
.spinning-icon {
  animation: rotate 2s linear infinite;
  color: #67c23a;
}
@keyframes rotate {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}
.generating-text {
  font-size: 16px;
  color: #67c23a;
  font-weight: 500;
}
.generating-progress {
  width: 100%;
  max-width: 300px;
}
/* 结果容器 */
.result-container {
  height: 100%;
  display: flex;
  flex-direction: column;
}
.result-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 20px;
  border-bottom: 1px solid #222;
}
.result-header h3 {
  margin: 0;
  font-size: 16px;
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
  background-color: #1a1a24;
  border-radius: 4px;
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
/* 自定义按钮样式 */
.el-button {
  transition: all 0.2s;
}
.el-button:hover {
  transform: translateY(-1px);
}
.el-button:active {
  transform: translateY(0);
}
/* 滚动条样式 */
.main-content::-webkit-scrollbar {
  width: 6px;
}
.main-content::-webkit-scrollbar-track {
  background: #111;
}
.main-content::-webkit-scrollbar-thumb {
  background: #333;
  border-radius: 3px;
}
.main-content::-webkit-scrollbar-thumb:hover {
  background: #444;
}
</style>