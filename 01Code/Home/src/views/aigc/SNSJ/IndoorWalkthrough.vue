<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <!-- 顶部导航栏 -->
      <header class="page-header">
        <div class="container mx-auto flex items-center justify-between">
          <h1 class="text-xl font-semibold">室内漫游</h1>
          <div class="flex space-x-2">
            <!-- 场景选择下拉框 -->
            <el-select v-model="sceneSelect" placeholder="可见1" class="scene-select">
              <el-option label="可见1" value="scene1" />
              <el-option label="可见2" value="scene2" />
              <el-option label="可见3" value="scene3" />
            </el-select>
            <!-- 参数选择下拉框 -->
            <el-select v-model="paramSelect" placeholder="king-v2-5-..." class="param-select">
              <el-option label="king-v2-5-..." value="king-v2-5" />
              <el-option label="其他参数1" value="param1" />
              <el-option label="其他参数2" value="param2" />
            </el-select>
          </div>
        </div>
      </header>
      
      <!-- 内容类型导航栏 -->
      <nav class="content-type-navbar">
        <div class="container mx-auto">
          <div class="content-tabs">
            <el-tabs v-model="activeTab">
              <el-tab-pane label="全部" name="all"></el-tab-pane>
              <el-tab-pane label="图片" name="images"></el-tab-pane>
              <el-tab-pane label="视频" name="videos"></el-tab-pane>
              <el-tab-pane label="音乐" name="music"></el-tab-pane>
              <el-tab-pane label="3D" name="3d"></el-tab-pane>
            </el-tabs>
          </div>
        </div>
      </nav>
    
      <!-- 主内容区 -->
      <main class="flex-1 flex">
        <!-- 左侧控制面板 -->
        <aside class="left-panel">
          <!-- 智能板区域 -->
          <div class="control-section">
            <h3 class="section-title">智能板</h3>
            <div class="upload-area">
              <el-upload
                class="upload-demo"
                action=""
                :on-preview="handlePreview"
                :on-remove="handleRemove"
                :file-list="fileList"
                :auto-upload="false"
              >
                <el-button type="text" class="upload-btn">
                  <el-icon><Upload /></el-icon>
                  <span>上传参考图 (.jpg/.png)</span>
                  <div class="upload-hint" @click="selectFromHistory">从历史创作选择</div>
                </el-button>
              </el-upload>
              
              <!-- 前后帧按钮 -->
              <div class="frame-buttons">
                <el-button type="default" size="small" @click="addFirstFrame">
                  <el-icon><Plus /></el-icon>首帧图
                </el-button>
                <el-button type="default" size="small" @click="addLastFrame">
                  <el-icon><Plus /></el-icon>尾帧图
                </el-button>
              </div>
            </div>
          </div>
          
          <!-- 创意描述区域 -->
          <div class="control-section">
            <h3 class="section-title">创意描述</h3>
            <div class="description-hint">请描述你想生成的视频内容，或使用灵感向导生成提示词</div>
            
            <el-input
              v-model="creativeDescription"
              type="textarea"
              :rows="5"
              placeholder="输入创意描述..."
              class="description-input"
            ></el-input>
            
            <!-- 灵感向导和语音输入 -->
            <div class="description-buttons">
              <el-button type="default" size="small" @click="openInspirationGuide">
                <el-icon><InfoFilled /></el-icon>灵感向导
              </el-button>
              <el-button type="default" size="small" @click="voiceInput">
                <el-icon><Microphone /></el-icon>语音输入
              </el-button>
            </div>
            
            <!-- 推荐运镜方式 -->
            <div class="recommendation-section">
              <div class="recommendation-header">
                <div class="description-hint">推荐</div>
                <el-button type="text" size="small" @click="refreshRecommendations" class="refresh-btn">
                  <el-icon><Refresh /></el-icon>
                </el-button>
              </div>
              <div class="camera-movement-buttons">
                <el-button type="default" size="small" @click="selectCameraMovement('push-pull')">推拉运镜</el-button>
                <el-button type="default" size="small" @click="selectCameraMovement('horizontal')">水平运镜</el-button>
                <el-button type="default" size="small" @click="selectCameraMovement('vertical')">垂直运镜</el-button>
                <el-button type="default" size="small" @click="selectCameraMovement('tracking')">跟拍运镜</el-button>
                <el-button type="default" size="small" @click="selectCameraMovement('panorama')">全景运镜</el-button>
                <el-button type="default" size="small" @click="selectCameraMovement('zoom')">缩放运镜</el-button>
              </div>
            </div>
          </div>
        </aside>
        
        <!-- 右侧视频预览区域 -->
        <section class="right-panel">
          <div class="video-preview-section">
            <div class="video-preview">
              <el-empty description="视频预览区域"></el-empty>
            </div>
            <div class="video-controls">
              <el-button type="primary" size="large" @click="generateVideo">生成视频</el-button>
              <el-button type="default" size="large" @click="resetSettings">重置</el-button>
            </div>
          </div>
        </section>
      </main>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
// 所有Element Plus图标已在main.js中全局注册，无需单独导入

// 场景和参数选择
const sceneSelect = ref('')
const paramSelect = ref('')

// 内容类型标签
const activeTab = ref('all')

// 文件上传
const fileList = ref([])

const handlePreview = (file) => {
  console.log('预览文件:', file)
}

const handleRemove = (file) => {
  const index = fileList.value.indexOf(file)
  if (index > -1) {
    fileList.value.splice(index, 1)
  }
  console.log('移除文件:', file)
}

// 前后帧按钮
const addFirstFrame = () => {
  ElMessage.info('添加首帧图功能待实现')
}

const addLastFrame = () => {
  ElMessage.info('添加尾帧图功能待实现')
}

// 创意描述
const creativeDescription = ref('')

// 灵感向导和语音输入
const openInspirationGuide = () => {
  ElMessage.info('灵感向导功能待实现')
}

const voiceInput = () => {
  ElMessage.info('语音输入功能待实现')
}

// 运镜方式选择
const selectCameraMovement = (type) => {
  ElMessage.success(`已选择${type === 'push-pull' ? '推拉' : type === 'horizontal' ? '水平' : type === 'vertical' ? '垂直' : type === 'tracking' ? '跟拍' : type === 'panorama' ? '全景' : '缩放'}运镜`)
}

// 刷新推荐
const refreshRecommendations = () => {
  ElMessage.info('已刷新推荐运镜方式')
}

// 视频生成
const generateVideo = () => {
  if (!creativeDescription.value.trim()) {
    ElMessage.warning('请输入创意描述')
    return
  }
  ElMessage.success('开始生成视频...')
}

// 重置设置
const resetSettings = () => {
  fileList.value = []
  creativeDescription.value = ''
  sceneSelect.value = ''
  paramSelect.value = ''
  ElMessage.success('已重置所有设置')
}

// 从历史创作选择
const selectFromHistory = () => {
  ElMessage.info('从历史创作选择功能待实现')
}
</script>

<style scoped>
/* 全局样式 */
.simple-page {
  display: flex;
  height: 100vh;
  background-color: #0a0a0f;
  color: #ffffff;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
}

.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow-y: auto;
}

/* 顶部导航栏 */
.page-header {
  background-color: #111827;
  border-bottom: 1px solid #374151;
  padding: 12px 16px;
}

.container {
  width: 100%;
}

.scene-select,
.param-select {
  width: 100px;
  background-color: #374151;
  border: 1px solid #4b5563;
  border-radius: 6px;
}

/* 内容类型导航栏 */
.content-type-navbar {
  background-color: #1f2937;
  border-bottom: 1px solid #374151;
  padding: 8px 16px;
}

.content-tabs {
  display: flex;
  justify-content: center;
}

/* 主内容区 */
main {
  flex: 1;
  display: flex;
  overflow: hidden;
}

/* 左侧控制面板 */
.left-panel {
  width: 350px;
  background-color: #111827;
  border-right: 1px solid #374151;
  padding: 20px;
  overflow-y: auto;
}

.control-section {
  margin-bottom: 24px;
}

.section-title {
  font-size: 18px;
  font-weight: 500;
  color: #ffffff;
  margin-bottom: 16px;
}

/* 上传区域 */
.upload-area {
  border: 1px dashed #4b5563;
  border-radius: 8px;
  padding: 24px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
}

.upload-area:hover {
  border-color: #10b981;
  background-color: rgba(16, 185, 129, 0.05);
}

.upload-btn {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  width: 100%;
  padding: 32px 0;
}

.upload-hint {
  font-size: 14px;
  color: #10b981;
  margin-top: 4px;
  cursor: pointer;
}

.frame-buttons {
  display: flex;
  justify-content: center;
  gap: 16px;
  margin-top: 16px;
}

/* 创意描述区域 */
.description-hint {
  font-size: 14px;
  color: #9ca3af;
  margin-bottom: 16px;
}

.description-input {
  background-color: #374151;
  border: 1px solid #4b5563;
  border-radius: 8px;
  resize: none;
  height: 128px;
  color: #d1d5db;
}

.description-buttons {
  display: flex;
  gap: 8px;
  margin-top: 8px;
}

/* 推荐区域 */
.recommendation-section {
  margin-top: 20px;
}

.recommendation-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.refresh-btn {
  background: none;
  border: none;
  color: #10b981;
  cursor: pointer;
  padding: 8px;
  font-size: 14px;
  display: flex;
  align-items: center;
  gap: 4px;
  transition: color 0.2s ease;
}

.refresh-btn:hover {
  color: #059669;
}

/* 运镜方式选择 */
.camera-movement-buttons {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
  margin-top: 8px;
}

/* 右侧视频预览区域 */
.right-panel {
  flex: 1;
  background-color: #0a0a0f;
  padding: 20px;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.video-preview-section {
  display: flex;
  flex-direction: column;
  height: 100%;
}

.video-preview {
  flex: 1;
  background-color: #111827;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border: 1px solid #374151;
  overflow: hidden;
  margin-bottom: 16px;
}

.video-controls {
  display: flex;
  gap: 16px;
  justify-content: center;
}

/* 参数设置区域样式 */
.parameter-row {
  display: flex;
  flex-direction: column;
  margin-bottom: 16px;
}

.parameter-label {
  font-size: 14px;
  color: #9ca3af;
  margin-bottom: 8px;
}

.el-select {
  width: 100%;
  background-color: #374151;
  border: 1px solid #4b5563;
  border-radius: 6px;
  color: #d1d5db;
}

.el-select .el-input__inner {
  background-color: transparent;
  border: none;
  color: #d1d5db;
}

/* 滚动条样式 */
.left-panel::-webkit-scrollbar,
.description-input::-webkit-scrollbar {
  width: 4px;
}

.left-panel::-webkit-scrollbar-thumb,
.description-input::-webkit-scrollbar-thumb {
  background-color: rgba(255, 255, 255, 0.2);
  border-radius: 2px;
}
</style>