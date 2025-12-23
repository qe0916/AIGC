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
                <el-button type="default" size="small" :class="{ 'active': currentMovement === 'push-pull' }" @click="selectCameraMovement('push-pull')">推拉运镜</el-button>
                <el-button type="default" size="small" :class="{ 'active': currentMovement === 'horizontal' }" @click="selectCameraMovement('horizontal')">水平运镜</el-button>
                <el-button type="default" size="small" :class="{ 'active': currentMovement === 'vertical' }" @click="selectCameraMovement('vertical')">垂直运镜</el-button>
                <el-button type="default" size="small" :class="{ 'active': currentMovement === 'tracking' }" @click="selectCameraMovement('tracking')">跟拍运镜</el-button>
                <el-button type="default" size="small" :class="{ 'active': currentMovement === 'panorama' }" @click="selectCameraMovement('panorama')">全景运镜</el-button>
                <el-button type="default" size="small" :class="{ 'active': currentMovement === 'zoom' }" @click="selectCameraMovement('zoom')">缩放运镜</el-button>
              </div>
            </div>
          </div>
        </aside>
        
        <!-- 右侧内容预览区域 -->
        <section class="right-panel">
          <div class="video-preview-section">
            <!-- 全部内容预览 -->
            <div class="content-preview" v-if="activeTab === 'all'">
              <div v-if="!isGenerating && !generatedVideo" class="preview-placeholder">
                <el-icon class="preview-icon"><VideoCamera /></el-icon>
                <p class="preview-text">内容预览将显示在这里</p>
                <p class="preview-subtext">完成设置后点击"生成内容"按钮</p>
              </div>
              <div v-else-if="isGenerating" class="generating-container">
                <div class="generating-spinner">
                  <el-icon :size="48" class="spinning-icon"><Loading /></el-icon>
                </div>
                <div class="generating-text">正在生成视频...</div>
                <div class="generating-progress">
                  <el-progress 
                    :percentage="generationProgress" 
                    :stroke-width="3"
                    :color="['#10b981', '#34d399']"
                  ></el-progress>
                </div>
              </div>
              <div v-else class="result-container">
                <div class="result-header">
                  <h3>生成结果</h3>
                  <div class="result-actions">
                    <el-button type="text" @click="clearResult">
                      <el-icon><Delete /></el-icon> 清空
                    </el-button>
                    <el-button type="text" @click="downloadVideo">
                      <el-icon><Download /></el-icon> 下载
                    </el-button>
                  </div>
                </div>
                <div class="result-content">
                  <div class="result-video">
                    <img :src="generatedVideo" alt="生成的视频封面" />
                    <div class="video-overlay">
                      <el-icon :size="48" class="play-icon"><VideoPlay /></el-icon>
                    </div>
                  </div>
                  <div class="result-info">
                    <div class="info-item">
                      <span class="info-label">运镜方式:</span>
                      <span class="info-value">{{ 
                        currentMovement === 'push-pull' ? '推拉运镜' : 
                        currentMovement === 'horizontal' ? '水平运镜' : 
                        currentMovement === 'vertical' ? '垂直运镜' : 
                        currentMovement === 'tracking' ? '跟拍运镜' : 
                        currentMovement === 'panorama' ? '全景运镜' : 
                        currentMovement === 'zoom' ? '缩放运镜' : '无'
                      }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">视频时长:</span>
                      <span class="info-value">10秒</span>
                    </div>
                    <el-button type="primary" size="small" @click="regenerateContent">
                      <el-icon><Refresh /></el-icon> 重新生成
                    </el-button>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 图片内容预览 -->
            <div class="content-preview" v-if="activeTab === 'images'">
              <div v-if="!isGenerating && !generatedImage" class="preview-placeholder">
                <el-icon class="preview-icon"><Picture /></el-icon>
                <p class="preview-text">图片预览将显示在这里</p>
                <p class="preview-subtext">完成设置后点击"生成内容"按钮</p>
              </div>
              <div v-else-if="isGenerating" class="generating-container">
                <div class="generating-spinner">
                  <el-icon :size="48" class="spinning-icon"><Loading /></el-icon>
                </div>
                <div class="generating-text">正在生成图片...</div>
                <div class="generating-progress">
                  <el-progress 
                    :percentage="generationProgress" 
                    :stroke-width="3"
                    :color="['#10b981', '#34d399']"
                  ></el-progress>
                </div>
              </div>
              <div v-else class="result-container">
                <div class="result-header">
                  <h3>生成结果</h3>
                  <div class="result-actions">
                    <el-button type="text" @click="clearImageResult">
                      <el-icon><Delete /></el-icon> 清空
                    </el-button>
                    <el-button type="text" @click="downloadImage">
                      <el-icon><Download /></el-icon> 下载
                    </el-button>
                  </div>
                </div>
                <div class="result-content">
                  <div class="result-image">
                    <img :src="generatedImage" alt="生成的图片" />
                  </div>
                  <div class="result-info">
                    <div class="info-item">
                      <span class="info-label">图片类型:</span>
                      <span class="info-value">室内场景</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">分辨率:</span>
                      <span class="info-value">800x600</span>
                    </div>
                    <el-button type="primary" size="small" @click="regenerateImage">
                      <el-icon><Refresh /></el-icon> 重新生成
                    </el-button>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 视频内容预览 -->
            <div class="content-preview" v-if="activeTab === 'videos'">
              <div v-if="!isGenerating && !generatedVideo" class="preview-placeholder">
                <el-icon class="preview-icon"><VideoCamera /></el-icon>
                <p class="preview-text">视频预览将显示在这里</p>
                <p class="preview-subtext">完成设置后点击"生成内容"按钮</p>
              </div>
              <div v-else-if="isGenerating" class="generating-container">
                <div class="generating-spinner">
                  <el-icon :size="48" class="spinning-icon"><Loading /></el-icon>
                </div>
                <div class="generating-text">正在生成视频...</div>
                <div class="generating-progress">
                  <el-progress 
                    :percentage="generationProgress" 
                    :stroke-width="3"
                    :color="['#10b981', '#34d399']"
                  ></el-progress>
                </div>
              </div>
              <div v-else class="result-container">
                <div class="result-header">
                  <h3>生成结果</h3>
                  <div class="result-actions">
                    <el-button type="text" @click="clearResult">
                      <el-icon><Delete /></el-icon> 清空
                    </el-button>
                    <el-button type="text" @click="downloadVideo">
                      <el-icon><Download /></el-icon> 下载
                    </el-button>
                  </div>
                </div>
                <div class="result-content">
                  <div class="result-video">
                    <img :src="generatedVideo" alt="生成的视频封面" />
                    <div class="video-overlay">
                      <el-icon :size="48" class="play-icon"><VideoPlay /></el-icon>
                    </div>
                  </div>
                  <div class="result-info">
                    <div class="info-item">
                      <span class="info-label">运镜方式:</span>
                      <span class="info-value">{{ 
                        currentMovement === 'push-pull' ? '推拉运镜' : 
                        currentMovement === 'horizontal' ? '水平运镜' : 
                        currentMovement === 'vertical' ? '垂直运镜' : 
                        currentMovement === 'tracking' ? '跟拍运镜' : 
                        currentMovement === 'panorama' ? '全景运镜' : 
                        currentMovement === 'zoom' ? '缩放运镜' : '无'
                      }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">视频时长:</span>
                      <span class="info-value">10秒</span>
                    </div>
                    <el-button type="primary" size="small" @click="regenerateContent">
                      <el-icon><Refresh /></el-icon> 重新生成
                    </el-button>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 音乐内容预览 -->
            <div class="content-preview" v-if="activeTab === 'music'">
              <div v-if="!isGenerating && !generatedMusic" class="preview-placeholder">
                <el-icon class="preview-icon"><Music /></el-icon>
                <p class="preview-text">音乐预览将显示在这里</p>
                <p class="preview-subtext">完成设置后点击"生成内容"按钮</p>
              </div>
              <div v-else-if="isGenerating" class="generating-container">
                <div class="generating-spinner">
                  <el-icon :size="48" class="spinning-icon"><Loading /></el-icon>
                </div>
                <div class="generating-text">正在生成音乐...</div>
                <div class="generating-progress">
                  <el-progress 
                    :percentage="generationProgress" 
                    :stroke-width="3"
                    :color="['#10b981', '#34d399']"
                  ></el-progress>
                </div>
              </div>
              <div v-else class="result-container">
                <div class="result-header">
                  <h3>生成结果</h3>
                  <div class="result-actions">
                    <el-button type="text" @click="clearResult">
                      <el-icon><Delete /></el-icon> 清空
                    </el-button>
                    <el-button type="text" @click="downloadMusic">
                      <el-icon><Download /></el-icon> 下载
                    </el-button>
                  </div>
                </div>
                <div class="result-content">
                  <div class="result-music">
                    <img :src="generatedMusic" alt="生成的音乐封面" />
                    <div class="music-overlay">
                      <el-icon :size="48" class="music-icon"><Music /></el-icon>
                    </div>
                  </div>
                  <div class="result-info">
                    <div class="info-item">
                      <span class="info-label">音乐类型:</span>
                      <span class="info-value">环境音乐</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">时长:</span>
                      <span class="info-value">2分钟</span>
                    </div>
                    <el-button type="primary" size="small" @click="regenerateContent">
                      <el-icon><Refresh /></el-icon> 重新生成
                    </el-button>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 3D内容预览 -->
            <div class="content-preview" v-if="activeTab === '3d'">
              <div v-if="!isGenerating && !generated3DModel" class="preview-placeholder">
                <el-icon class="preview-icon"><Rank /></el-icon>
                <p class="preview-text">3D模型预览将显示在这里</p>
                <p class="preview-subtext">完成设置后点击"生成内容"按钮</p>
              </div>
              <div v-else-if="isGenerating" class="generating-container">
                <div class="generating-spinner">
                  <el-icon :size="48" class="spinning-icon"><Loading /></el-icon>
                </div>
                <div class="generating-text">正在生成3D模型...</div>
                <div class="generating-progress">
                  <el-progress 
                    :percentage="generationProgress" 
                    :stroke-width="3"
                    :color="['#10b981', '#34d399']"
                  ></el-progress>
                </div>
              </div>
              <div v-else class="result-container">
                <div class="result-header">
                  <h3>生成结果</h3>
                  <div class="result-actions">
                    <el-button type="text" @click="clearResult">
                      <el-icon><Delete /></el-icon> 清空
                    </el-button>
                    <el-button type="text" @click="download3DModel">
                      <el-icon><Download /></el-icon> 下载
                    </el-button>
                  </div>
                </div>
                <div class="result-content">
                  <div class="result-3d">
                    <img :src="generated3DModel" alt="生成的3D模型预览" />
                    <div class="model-overlay">
                      <el-icon :size="48" class="model-icon"><Rank /></el-icon>
                    </div>
                  </div>
                  <div class="result-info">
                    <div class="info-item">
                      <span class="info-label">模型格式:</span>
                      <span class="info-value">GLB</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">多边形数量:</span>
                      <span class="info-value">10,000</span>
                    </div>
                    <el-button type="primary" size="small" @click="regenerateContent">
                      <el-icon><Refresh /></el-icon> 重新生成
                    </el-button>
                  </div>
                </div>
              </div>
            </div>
            
            <div class="video-controls">
              <el-button type="primary" size="large" @click="generateContent" :disabled="isGenerating">
                <el-icon v-if="!isGenerating"><VideoCamera /></el-icon>
                <el-icon v-else><Loading /></el-icon>
                {{ isGenerating ? '生成中...' : '生成内容' }}
              </el-button>
              <el-button type="default" size="large" @click="resetSettings" :disabled="isGenerating">重置</el-button>
            </div>
          </div>
        </section>
      </main>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '@/components/aigc/Sidebar.vue'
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
const currentMovement = ref('')
const selectCameraMovement = (type) => {
  currentMovement.value = type
  ElMessage.success(`已选择${type === 'push-pull' ? '推拉' : type === 'horizontal' ? '水平' : type === 'vertical' ? '垂直' : type === 'tracking' ? '跟拍' : type === 'panorama' ? '全景' : '缩放'}运镜`)
}

// 刷新推荐
const refreshRecommendations = () => {
  ElMessage.info('已刷新推荐运镜方式')
}

// 生成状态变量
const isGenerating = ref(false)
const generationProgress = ref(0)

// 视频生成
const generatedVideo = ref('')

// 图片生成
const generatedImage = ref('')

// 3D模型生成
const generated3DModel = ref('')

// 音乐生成
const generatedMusic = ref('')

const generateContent = () => {
  if (!creativeDescription.value.trim()) {
    ElMessage.warning('请输入创意描述')
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  
  // 模拟生成过程
  const interval = setInterval(() => {
    generationProgress.value += 5
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      
      // 根据当前标签生成不同类型的内容
      const randomId = Math.random()
      let successMessage = ''
      
      if (activeTab.value === 'all' || activeTab.value === 'videos') {
        generatedVideo.value = 'https://picsum.photos/800/600?random=' + randomId
        successMessage = '视频生成完成！'
      } else if (activeTab.value === 'images') {
        generatedImage.value = 'https://picsum.photos/800/600?random=' + randomId
        successMessage = '图片生成完成！'
      } else if (activeTab.value === '3d') {
        generated3DModel.value = 'https://picsum.photos/800/600?random=' + randomId
        successMessage = '3D模型生成完成！'
      } else if (activeTab.value === 'music') {
        generatedMusic.value = 'https://picsum.photos/800/600?random=' + randomId
        successMessage = '音乐生成完成！'
      }
      
      isGenerating.value = false
      ElMessage.success(successMessage)
    }
  }, 100)
}

// 重置设置
const resetSettings = () => {
  fileList.value = []
  creativeDescription.value = ''
  sceneSelect.value = ''
  paramSelect.value = ''
  generatedVideo.value = ''
  generatedImage.value = ''
  generated3DModel.value = ''
  generatedMusic.value = ''
  isGenerating.value = false
  generationProgress.value = 0
  ElMessage.success('已重置所有设置')
}

// 从历史创作选择
const selectFromHistory = () => {
  ElMessage.info('从历史创作选择功能待实现')
}

// 清除生成结果
const clearResult = () => {
  generatedVideo.value = ''
  generatedImage.value = ''
  generated3DModel.value = ''
  generatedMusic.value = ''
  ElMessage.success('已清空生成结果')
}

// 下载视频
const downloadVideo = () => {
  if (!generatedVideo.value) {
    ElMessage.warning('没有可下载的视频')
    return
  }
  
  // 模拟下载功能
  const link = document.createElement('a')
  link.href = generatedVideo.value
  link.download = `室内漫游视频_${Date.now()}.jpg` // 实际项目中应该是.mp4格式
  link.click()
  
  ElMessage.success('视频下载已开始')
}

// 下载图片
const downloadImage = () => {
  if (!generatedImage.value) {
    ElMessage.warning('没有可下载的图片')
    return
  }
  
  // 模拟下载功能
  const link = document.createElement('a')
  link.href = generatedImage.value
  link.download = `室内漫游图片_${Date.now()}.jpg`
  link.click()
  
  ElMessage.success('图片下载已开始')
}

// 下载3D模型
const download3DModel = () => {
  if (!generated3DModel.value) {
    ElMessage.warning('没有可下载的3D模型')
    return
  }
  
  // 模拟下载功能
  const link = document.createElement('a')
  link.href = generated3DModel.value
  link.download = `室内漫游3D模型_${Date.now()}.glb`
  link.click()
  
  ElMessage.success('3D模型下载已开始')
}

// 下载音乐
const downloadMusic = () => {
  if (!generatedMusic.value) {
    ElMessage.warning('没有可下载的音乐')
    return
  }
  
  // 模拟下载功能
  const link = document.createElement('a')
  link.href = generatedMusic.value
  link.download = `室内漫游音乐_${Date.now()}.mp3`
  link.click()
  
  ElMessage.success('音乐下载已开始')
}

// 重新生成内容
const regenerateContent = () => {
  generateContent()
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

.camera-movement-buttons .el-button.active {
  background-color: #10b981;
  border-color: #10b981;
  color: white;
}

.camera-movement-buttons .el-button:hover {
  color: #10b981;
  border-color: #10b981;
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

.content-preview {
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