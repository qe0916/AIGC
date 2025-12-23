<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="动漫制作" step="音乐生成" />
      <div class="inspiration-panel">
        <el-form label-width="100px" class="music-form">
          <el-form-item label="音乐风格" prop="style">
            <el-select 
              v-model="style" 
              placeholder="选择风格"
              class="form-select"
              :disabled="isGenerating"
            >
              <el-option label="流行" value="pop"></el-option>
              <el-option label="摇滚" value="rock"></el-option>
              <el-option label="民谣" value="country"></el-option>
              <el-option label="电子" value="electronic"></el-option>
              <el-option label="古典" value="classic"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="歌名" prop="keywords">
            <el-input 
              v-model="keywords" 
              placeholder="输入歌名"
              class="form-input"
              maxlength="30"
              show-word-limit
              :disabled="isGenerating"
            ></el-input>
          </el-form-item>
          
          <el-form-item label="参考素材" prop="reference">
            <el-upload 
              action="#" 
              list-type="picture-card"
              :limit="3"
              :on-exceed="handleExceed"
              :disabled="isGenerating"
              class="upload-component"
              accept=".mp3,.wav,.flac,.jpg,.png"
            >
              <i class="el-icon-plus"></i>
              <div class="el-upload__tip" slot="tip">
                最多上传3个素材，支持音频(MP3/WAV/FLAC)和参考图片格式
              </div>
            </el-upload>
          </el-form-item>
        </el-form>
        
        <el-button 
          type="success" 
          class="generate-btn"
          :disabled="!style || !keywords || isGenerating"
          @click="handleGenerate"
          :loading="isGenerating"
        >
          <i class="el-icon-music"></i> {{ isGenerating ? '生成中...' : '生成音乐' }}
        </el-button>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>音乐预览</h3>
        <el-button 
          type="text" 
          size="small" 
          class="preview-clear"
          @click="clearPreview"
          v-if="audioUrl"
        >
          <i class="el-icon-delete"></i> 清空
        </el-button>
      </div>
      
      <div class="preview-content">
        <div v-if="!audioUrl" class="preview-placeholder">
          <div class="placeholder-icon">
            <i class="el-icon-headphones"></i>
          </div>
          <p>生成音乐后在此处预览</p>
          <p class="placeholder-tip">支持在线播放、编辑和下载</p>
        </div>
        
        <div v-else class="audio-preview-container">
          <div class="audio-cover">
            <img :src="audioCover" alt="音乐封面" class="cover-image">
            <div class="audio-info">
              <h4>{{ keywords || '未命名音乐' }}</h4>
              <p class="audio-style">{{ getStyleName(style) }}风格</p>
            </div>
          </div>
          
          <audio 
            :src="audioUrl" 
            controls 
            class="audio-player"
            ref="audioRef"
          >
            您的浏览器不支持音频播放
          </audio>
          
          <div class="audio-controls">
            <el-button 
              type="text" 
              size="small" 
              class="audio-control-btn"
              @click="togglePlayPause"
            >
              <i :class="isPlaying ? 'el-icon-pause' : 'el-icon-play'"></i>
              {{ isPlaying ? '暂停' : '播放' }}
            </el-button>
            <el-button 
              type="text" 
              size="small" 
              class="audio-control-btn"
              @click="setVolume(0.5)"
            >
              <i class="el-icon-volume-medium"></i> 音量50%
            </el-button>
            <el-button 
              type="text" 
              size="small" 
              class="audio-control-btn"
              @click="audioRef.value.currentTime = 0"
            >
              <i class="el-icon-refresh"></i> 重新播放
            </el-button>
          </div>
        </div>
      </div>
      
      <div v-if="audioUrl" class="preview-actions">
        <el-button type="primary" size="small" class="preview-btn">
          <i class="el-icon-edit"></i> 编辑音乐
        </el-button>
        <el-button type="default" size="small" class="preview-btn">
          <i class="el-icon-download"></i> 下载音频
        </el-button>
        <el-button type="info" size="small" class="preview-btn">
          <i class="el-icon-share"></i> 分享
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref, watch } from 'vue'
import { ElMessage } from 'element-plus'

// 响应式数据
const style = ref('')
const keywords = ref('')
const audioUrl = ref('')
const audioCover = ref('')
const isGenerating = ref(false)
const isPlaying = ref(false)
const audioRef = ref(null)

// 处理上传数量超出限制
const handleExceed = () => {
  ElMessage.warning('最多只能上传3个素材文件')
}

// 获取风格名称
const getStyleName = (value) => {
  const styleMap = {
    pop: '流行',
    rock: '摇滚',
    country: '民谣',
    electronic: '电子',
    classic: '古典'
  }
  return styleMap[value] || '未知'
}

// 生成音乐按钮点击事件
const handleGenerate = () => {
  isGenerating.value = true
  ElMessage.info('正在生成音乐，请稍候...')
  
  // 模拟异步生成过程
  setTimeout(() => {
    // 模拟音频预览地址
    audioUrl.value = 'https://www.w3school.com.cn/i/horse.ogg'
    // 随机封面图
    audioCover.value = `https://picsum.photos/seed/${keywords.value}/300/200`
    isGenerating.value = false
    ElMessage.success('音乐生成成功！')
  }, 2000)
}

// 清空预览
const clearPreview = () => {
  audioUrl.value = ''
  audioCover.value = ''
  isPlaying.value = false
  if (audioRef.value) {
    audioRef.value.pause()
    audioRef.value.currentTime = 0
  }
  ElMessage.info('已清空预览内容')
}

// 播放/暂停切换
const togglePlayPause = () => {
  if (!audioRef.value) return
  
  if (isPlaying.value) {
    audioRef.value.pause()
  } else {
    audioRef.value.play()
  }
  isPlaying.value = !isPlaying.value
}

// 设置音量
const setVolume = (volume) => {
  if (audioRef.value) {
    audioRef.value.volume = volume
    ElMessage.success(`音量已设置为${volume * 100}%`)
  }
}

// 监听音频播放状态
watch(audioRef, (el) => {
  if (el) {
    el.addEventListener('play', () => {
      isPlaying.value = true
    })
    el.addEventListener('pause', () => {
      isPlaying.value = false
    })
    el.addEventListener('ended', () => {
      isPlaying.value = false
    })
  }
})
</script>

<style scoped>
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  overflow: hidden;
}

/* 主内容区样式 */
.main-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
}

.inspiration-panel {
  background-color: #282838;
  padding: 28px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2);
}

.music-form {
  margin-bottom: 24px;
}

.form-select, .form-input {
  width: 100%;
}

/* 自定义表单控件样式 */
.form-input {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444455;
  --el-input-hover-border-color: #666677;
}

.form-select {
  --el-select-bg-color: #333344;
  --el-select-text-color: #fff;
  --el-select-border-color: #444455;
  --el-select-hover-border-color: #666677;
}

.upload-component {
  --el-upload-bg-color: #333344;
  --el-upload-border-color: #444455;
  margin-top: 8px;
}

.generate-btn {
  width: 100%;
  padding: 12px;
  font-size: 16px;
  border-radius: 8px;
  transition: all 0.3s ease;
  font-weight: 500;
}

.generate-btn:not(:disabled):hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 18px rgba(163, 73, 243, 0.3);
}

/* 预览区样式 */
.preview-area {
  width: 420px;
  background-color: #282838;
  padding: 24px;
  display: flex;
  flex-direction: column;
  border-left: 1px solid #333344;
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
  font-size: 18px;
  font-weight: 600;
  color: #e5e5e5;
  display: flex;
  align-items: center;
  gap: 8px;
}

.preview-header h3::before {
  content: '';
  display: inline-block;
  width: 4px;
  height: 18px;
  background-color: #a349f3;
  border-radius: 2px;
}

.preview-clear {
  color: #999;
  font-size: 12px;
}

.preview-clear:hover {
  color: #ff4d4f;
}

.preview-content {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
  min-height: 380px;
}

.preview-placeholder {
  width: 340px;
  height: 380px;
  background-color: #1e1e2d;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #666;
  border: 1px dashed #444455;
  transition: all 0.3s ease;
}

.placeholder-icon {
  font-size: 72px;
  margin-bottom: 20px;
  color: #555;
}

.preview-placeholder p {
  margin: 6px 0;
  text-align: center;
}

.placeholder-tip {
  font-size: 12px;
  color: #777;
  margin-top: 12px;
}

/* 音频预览样式 */
.audio-preview-container {
  width: 340px;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.audio-cover {
  width: 100%;
  border-radius: 8px;
  overflow: hidden;
  position: relative;
}

.cover-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
  display: block;
}

.audio-info {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  background: linear-gradient(transparent, rgba(0,0,0,0.8));
  padding: 16px;
  color: #fff;
}

.audio-info h4 {
  margin: 0 0 4px 0;
  font-size: 16px;
}

.audio-style {
  margin: 0;
  font-size: 12px;
  color: #ddd;
}

.audio-player {
  width: 100%;
  outline: none;
  border-radius: 4px;
  background-color: #333;
  padding: 8px;
}

.audio-controls {
  display: flex;
  gap: 12px;
  justify-content: center;
  flex-wrap: wrap;
}

.audio-control-btn {
  color: #ccc;
  font-size: 12px;
}

.audio-control-btn:hover {
  color: #a349f3;
}

.preview-actions {
  display: flex;
  gap: 10px;
  justify-content: center;
  width: 100%;
  flex-wrap: wrap;
}

.preview-btn {
  padding: 8px 16px;
  border-radius: 6px;
  transition: all 0.2s ease;
}

/* 响应式适配 */
@media (max-width: 1200px) {
  .preview-area {
    width: 360px;
  }
  
  .preview-placeholder, 
  .audio-preview-container {
    width: 300px;
  }
  
  .cover-image {
    height: 180px;
  }
}

/* 滚动条样式优化 */
::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}

::-webkit-scrollbar-track {
  background: #282838;
}

::-webkit-scrollbar-thumb {
  background: #444455;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #555566;
}

/* 加载状态动画 */
:deep(.el-button--loading .el-icon-loading) {
  margin-right: 8px;
}
</style>