<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <!-- 头部区域 -->
      <div class="header">
        <div class="title">音效配音</div>
        <div class="header-controls">
          <el-select v-model="selectedModel" placeholder="选择模型" size="small">
            <el-option label="MiniMax" value="minimax" />
          </el-select>
          <el-select v-model="selectedVoice" placeholder="选择声音" size="small">
            <el-option label="speech-02" value="speech-02" />
          </el-select>
        </div>
      </div>

      <!-- 标签栏 -->
      <div class="tabs">
        <el-tabs v-model="activeTab" type="card" class="voice-tabs">
          <el-tab-pane label="声音复刻" name="voice-copy">
            <div class="tab-content">
              <div class="prompt">录制或上传音频，轻松复刻</div>
              <div class="tips">推荐上传或录制10-30s音频，上传支持小于8M的wav、mp3、m4a格式文件避免多人对话、明星杂音、噪音、混音等情况</div>
              <div class="btn-group">
                <el-upload
                  class="upload-btn"
                  action="#"
                  :show-file-list="false"
                  accept=".wav,.mp3,.m4a"
                  :on-success="handleUploadSuccess"
                  :on-error="handleUploadError"
                  :before-upload="startUpload"
                >
                  <el-button type="primary" size="large" :loading="isUploading">{{ isUploading ? '上传中...' : '上传声音' }}</el-button>
                </el-upload>
                <el-button type="primary" size="large" @click="startRecording">{{ isRecording ? '停止录制' : '开始录制' }}</el-button>
              </div>
            </div>
          </el-tab-pane>
          <el-tab-pane label="语音合成" name="voice-synthesis">
            <div class="tab-content">
              <div class="prompt">输入文本，智能合成语音</div>
              <div class="tips">支持多种音色和语速选择，生成自然流畅的语音</div>
              <div class="text-input">
                <el-input
                  v-model="voiceText"
                  type="textarea"
                  placeholder="输入您想要合成的文本内容"
                  :rows="4"
                  class="voice-textarea"
                ></el-input>
              </div>
              <div class="btn-group">
                <el-button type="primary" size="large" @click="startSynthesis" :loading="isSynthesizing">{{ isSynthesizing ? '合成中...' : '开始合成' }}</el-button>
              </div>
              
              <!-- 生成状态和结果展示 -->
              <div class="generation-status">
                <!-- 生成中状态 -->
                <div v-if="isSynthesizing" class="generating-container">
                  <el-icon class="is-loading"><Loading /></el-icon>
                  <el-progress :percentage="generationProgress" :stroke-width="10" :show-text="true" />
                </div>
                
                <!-- 生成完成状态 -->
                <div v-else-if="generatedResult" class="result-container">
                  <div class="voice-preview">
                    <img :src="generatedResult" class="result-image">
                    <div class="voice-player-placeholder">
                      <el-icon class="play-icon"><VideoPlay /></el-icon>
                      <span>点击播放语音</span>
                    </div>
                  </div>
                  <div class="result-info">
                    <div class="info-item"><span class="label">生成时间:</span><span class="value">{{ new Date().toLocaleString() }}</span></div>
                    <div class="info-item"><span class="label">生成模式:</span><span class="value">{{ selectedModel === 'minimax' ? 'MiniMax模型' : '默认模型' }}</span></div>
                    <div class="info-item"><span class="label">语音类型:</span><span class="value">{{ selectedVoice }}</span></div>
                  </div>
                </div>
                
                <!-- 空闲状态 -->
                <div v-else class="idle-state">
                  <el-empty description="点击'开始合成'按钮开始创作" />
                </div>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>

      <!-- 复刻历史区 -->
      <div class="history-section">
        <div class="history-header">
          <h3>复刻历史</h3>
        </div>
        <div class="history-list">
          <!-- 历史记录内容可后续动态添加 -->
          <div class="empty-history">
            <el-empty description="暂无历史记录" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import { ref } from 'vue'
import { VideoPlay, Loading } from '@element-plus/icons-vue'

const activeTab = ref('voice-copy')
const voiceText = ref('')
const selectedModel = ref('minimax')
const selectedVoice = ref('speech-02')

// 上传状态
const isUploading = ref(false)
// 录制状态
const isRecording = ref(false)
// 合成状态
const isSynthesizing = ref(false)
// 生成进度
const generationProgress = ref(0)
// 生成结果
const generatedResult = ref('')

// 文件上传成功处理
const handleUploadSuccess = (response, file) => {
  isUploading.value = false
  console.log('文件上传成功:', response, file)
  // 这里可以添加文件上传成功后的逻辑
}

// 文件上传失败处理
const handleUploadError = (error, file) => {
  isUploading.value = false
  console.log('文件上传失败:', error, file)
  // 这里可以添加文件上传失败后的逻辑
}

// 开始上传
const startUpload = () => {
  isUploading.value = true
  console.log('开始上传声音文件')
  // 这里可以添加上传前的准备逻辑
}

// 开始录制
const startRecording = () => {
  isRecording.value = !isRecording.value
  if (isRecording.value) {
    console.log('开始录制声音')
    // 这里可以添加开始录制的逻辑
  } else {
    console.log('停止录制声音')
    // 这里可以添加停止录制的逻辑
  }
}

// 开始合成
const startSynthesis = () => {
  if (!voiceText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isSynthesizing.value = true
  generationProgress.value = 0
  generatedResult.value = ''
  
  console.log('开始合成语音:', {
    model: selectedModel.value,
    voice: selectedVoice.value,
    text: voiceText.value
  })
  
  // 模拟合成过程
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isSynthesizing.value = false
      generationProgress.value = 100
      generatedResult.value = `https://picsum.photos/800/400?random=${Math.random()}`
      console.log('语音合成完成')
    }
  }, 300)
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
  overflow-y: auto;
  background-color: #121212;
}

/* 头部区域 */
.header {
  padding: 15px 20px;
  background-color: #1a1a1a;
  border-bottom: 1px solid #333;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.header .title {
  font-size: 18px;
  font-weight: bold;
}
.header-controls {
  display: flex;
  gap: 15px;
}

/* 标签栏 */
.tabs {
  background-color: #1a1a1a;
  padding: 0 20px;
}
.voice-tabs {
  border-bottom: none;
}
.voice-tabs .el-tabs__header {
  margin-bottom: 0;
}
.voice-tabs .el-tabs__nav-wrap::after {
  height: 0;
}
.voice-tabs .el-tabs__item {
  background-color: #222;
  border: 1px solid #333;
  border-bottom: none;
  border-radius: 6px 6px 0 0;
  color: #999;
  margin-right: 10px;
  padding: 12px 20px;
}
.voice-tabs .el-tabs__item.is-active {
  background-color: #121212;
  border-color: #333;
  color: #00ff9d;
}

/* 标签内容 */
.tab-content {
  padding: 60px 20px;
  text-align: center;
}
.prompt {
  font-size: 20px;
  margin-bottom: 20px;
  color: #fff;
}
.tips {
  font-size: 14px;
  color: #999;
  margin-bottom: 40px;
  line-height: 1.5;
  max-width: 800px;
  margin-left: auto;
  margin-right: auto;
}
.btn-group {
  display: flex;
  justify-content: center;
  gap: 20px;
  flex-wrap: wrap;
}
.btn-group .el-button {
  padding: 12px 30px;
  font-size: 16px;
}

/* 文本输入 */
.text-input {
  max-width: 800px;
  margin: 0 auto 40px;
}
.voice-textarea {
  background-color: #1a1a24;
  border: 1px solid #333;
  color: #fff;
  border-radius: 6px;
}
.voice-textarea:focus {
  border-color: #0099ff;
}

/* 历史记录区域 */
.history-section {
  padding: 20px;
  margin-top: 40px;
}
.history-header {
  margin-bottom: 15px;
}
.history-header h3 {
  font-size: 16px;
  color: #fff;
}
.history-list {
  background-color: #1a1a1a;
  border-radius: 6px;
  padding: 20px;
  min-height: 100px;
}
.empty-history {
  text-align: center;
  padding: 40px 0;
}

/* 生成状态区域 */
.generation-status {
  margin-top: 40px;
  padding: 20px;
  background-color: #1a1a1a;
  border-radius: 6px;
}

/* 生成中状态 */
.generating-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 40px 0;
  gap: 20px;
}

.is-loading {
  font-size: 48px;
  color: #0099ff;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

/* 生成完成状态 */
.result-container {
  padding: 20px;
}

.voice-preview {
  position: relative;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
}

.result-image {
  max-width: 100%;
  max-height: 300px;
  border-radius: 6px;
  margin-bottom: 20px;
}

.voice-player-placeholder {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 20px;
  background-color: #1a1a24;
  border-radius: 6px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.voice-player-placeholder:hover {
  background-color: #2a2a34;
}

.play-icon {
  font-size: 56px;
  color: #0099ff;
}

.result-info {
  background-color: #1a1a24;
  border-radius: 6px;
  padding: 20px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
  padding: 5px 0;
  border-bottom: 1px solid #333;
}

.info-item:last-child {
  margin-bottom: 0;
  border-bottom: none;
}

.label {
  color: #999;
}

.value {
  color: #cccccc;
}

/* 空闲状态 */
.idle-state {
  padding: 40px 0;
}
</style>