<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="动漫制作" step="视频制作" />
      <div class="inspiration-panel">
        <el-form label-width="100px" class="video-form">
          <el-form-item label="视频类型" prop="style">
            <el-select 
              v-model="style" 
              placeholder="选择视频类型"
              class="form-select"
              :disabled="isGenerating"
            >
              <el-option label="2D动画" value="2danimation"></el-option>
              <el-option label="3D动画" value="3danimation"></el-option>
              <el-option label="剧情短片" value="story"></el-option>
              <el-option label="游戏剪辑" value="game"></el-option>
              <el-option label="MV动画" value="mv"></el-option>
              <el-option label="动态漫画" value="comic"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="视频主题" prop="keywords">
            <el-input 
              v-model="keywords" 
              placeholder="输入视频主题，例如：赛博朋克战斗、校园日常、科幻冒险"
              class="form-input"
              maxlength="80"
              show-word-limit
              :disabled="isGenerating"
            ></el-input>
          </el-form-item>
          
          <el-form-item label="参考素材" prop="reference">
            <el-upload 
              action="#" 
              list-type="picture-card"
              :limit="6"
              :on-exceed="handleExceed"
              :disabled="isGenerating"
              class="upload-component"
              accept=".mp4,.mov,.avi,.jpg,.png,.gif"
            >
              <i class="el-icon-plus"></i>
              <div class="el-upload__tip" slot="tip">
                最多上传6个素材，支持视频(MP4/MOV/AVI)、图片、GIF格式
              </div>
            </el-upload>
          </el-form-item>
          
          <el-form-item label="视频参数">
            <el-row :gutter="12">
              <el-col :span="12">
                <el-select 
                  v-model="resolution" 
                  placeholder="分辨率"
                  class="param-select"
                  :disabled="isGenerating"
                >
                  <el-option label="720P (1280×720)" value="720p"></el-option>
                  <el-option label="1080P (1920×1080)" value="1080p"></el-option>
                  <el-option label="2K (2560×1440)" value="2k"></el-option>
                  <el-option label="4K (3840×2160)" value="4k"></el-option>
                </el-select>
              </el-col>
              <el-col :span="12">
                <el-select 
                  v-model="duration" 
                  placeholder="时长(秒)"
                  class="param-select"
                  :disabled="isGenerating"
                >
                  <el-option label="15秒" value="15"></el-option>
                  <el-option label="30秒" value="30"></el-option>
                  <el-option label="1分钟" value="60"></el-option>
                  <el-option label="2分钟" value="120"></el-option>
                  <el-option label="自定义" value="custom"></el-option>
                </el-select>
              </el-col>
            </el-row>
          </el-form-item>
        </el-form>
        
        <el-button 
          type="success" 
          class="generate-btn"
          :disabled="!style || !keywords || isGenerating"
          @click="handleGenerate"
          :loading="isGenerating"
        >
          <i class="el-icon-video-play"></i> {{ isGenerating ? '生成中...' : '生成视频' }}
        </el-button>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>视频预览</h3>
        <el-button 
          type="text" 
          size="small" 
          class="preview-clear"
          @click="clearPreview"
          v-if="videoUrl"
        >
          <i class="el-icon-delete"></i> 清空
        </el-button>
      </div>
      
      <div class="preview-content">
        <div v-if="!videoUrl" class="preview-placeholder">
          <div class="placeholder-icon">
            <i class="el-icon-camera"></i>
          </div>
          <p>生成视频后在此处预览</p>
          <p class="placeholder-tip">支持在线播放、调整画质和导出</p>
        </div>
        
        <div v-else class="video-preview-container">
          <!-- 视频播放器 -->
          <div class="video-player-wrapper">
            <video 
              :src="videoUrl" 
              controls 
              class="video-player"
              ref="videoRef"
              :poster="videoPoster"
            >
              您的浏览器不支持HTML5视频播放
            </video>
            
            <!-- 视频控制浮层 -->
            <div class="video-controls-overlay">
              <el-button 
                type="text" 
                size="small" 
                @click="togglePlayPause"
                class="video-control-btn"
              >
                <i :class="isPlaying ? 'el-icon-pause' : 'el-icon-play'"></i>
              </el-button>
              <el-button 
                type="text" 
                size="small" 
                @click="toggleFullscreen"
                class="video-control-btn"
              >
                <i class="el-icon-full-screen"></i>
              </el-button>
              <el-select 
                v-model="playbackRate" 
                size="small" 
                class="playback-rate-select"
                @change="changePlaybackRate"
              >
                <el-option label="0.5x" value="0.5"></el-option>
                <el-option label="1.0x" value="1"></el-option>
                <el-option label="1.5x" value="1.5"></el-option>
                <el-option label="2.0x" value="2"></el-option>
              </el-select>
            </div>
          </div>
          
          <!-- 视频信息 -->
          <div class="video-info">
            <div class="video-meta">
              <span class="video-type">{{ getVideoTypeName(style) }}</span>
              <span class="video-resolution">{{ getResolutionText(resolution) }}</span>
              <span class="video-duration">{{ duration }}秒</span>
            </div>
            <h4 class="video-title">{{ keywords || '未命名视频' }}</h4>
            
            <!-- 画质选择 -->
            <div class="video-quality">
              <label>画质选择：</label>
              <el-radio-group v-model="videoQuality" @change="changeQuality">
                <el-radio label="low">流畅</el-radio>
                <el-radio label="medium">标清</el-radio>
                <el-radio label="high">高清</el-radio>
              </el-radio-group>
            </div>
          </div>
        </div>
      </div>
      
      <div v-if="videoUrl" class="preview-actions">
        <el-button type="primary" size="small" class="preview-btn">
          <i class="el-icon-edit"></i> 编辑视频
        </el-button>
        <el-button type="default" size="small" class="preview-btn">
          <i class="el-icon-download"></i> 导出视频
        </el-button>
        <el-button type="info" size="small" class="preview-btn">
          <i class="el-icon-share"></i> 分享视频
        </el-button>
        <el-button type="warning" size="small" class="preview-btn">
          <i class="el-icon-setting"></i> 调整参数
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
const resolution = ref('1080p')
const duration = ref('30')
const videoUrl = ref('')
const videoPoster = ref('')
const videoQuality = ref('high')
const playbackRate = ref('1')
const isGenerating = ref(false)
const isPlaying = ref(false)
const videoRef = ref(null)

// 处理上传数量超出限制
const handleExceed = () => {
  ElMessage.warning('最多只能上传6个素材文件')
}

// 获取视频类型名称
const getVideoTypeName = (value) => {
  const typeMap = {
    '2danimation': '2D动画',
    '3danimation': '3D动画',
    'story': '剧情短片',
    'game': '游戏剪辑',
    'mv': 'MV动画',
    'comic': '动态漫画'
  }
  return typeMap[value] || '自定义视频'
}

// 获取分辨率文本
const getResolutionText = (value) => {
  const resMap = {
    '720p': '720P',
    '1080p': '1080P',
    '2k': '2K',
    '4k': '4K',
    'custom': '自定义'
  }
  return resMap[value] || '1080P'
}

// 生成视频按钮点击事件
const handleGenerate = () => {
  isGenerating.value = true
  ElMessage.info(`正在生成${getVideoTypeName(style.value)}视频，请稍候...`)
  
  // 模拟异步生成过程
  setTimeout(() => {
    // 模拟视频预览地址
    videoUrl.value = 'https://www.w3school.com.cn/i/movie.mp4'
    // 生成视频封面
    videoPoster.value = `https://picsum.photos/seed/${keywords.value}/800/450`
    isGenerating.value = false
    ElMessage.success('视频生成成功！')
  }, 3000)
}

// 清空预览
const clearPreview = () => {
  videoUrl.value = ''
  videoPoster.value = ''
  isPlaying.value = false
  if (videoRef.value) {
    videoRef.value.pause()
    videoRef.value.currentTime = 0
  }
  ElMessage.info('已清空预览内容')
}

// 播放/暂停切换
const togglePlayPause = () => {
  if (!videoRef.value) return
  
  if (isPlaying.value) {
    videoRef.value.pause()
  } else {
    videoRef.value.play()
  }
  isPlaying.value = !isPlaying.value
}

// 切换全屏
const toggleFullscreen = () => {
  if (!videoRef.value) return
  
  const video = videoRef.value
  if (video.requestFullscreen) {
    video.requestFullscreen()
  } else if (video.webkitRequestFullscreen) {
    video.webkitRequestFullscreen()
  } else if (video.msRequestFullscreen) {
    video.msRequestFullscreen()
  }
}

// 改变播放速度
const changePlaybackRate = () => {
  if (videoRef.value) {
    videoRef.value.playbackRate = parseFloat(playbackRate.value)
    ElMessage.success(`播放速度已调整为${playbackRate.value}x`)
  }
}

// 切换画质
const changeQuality = () => {
  const qualityText = {
    'low': '流畅',
    'medium': '标清',
    'high': '高清'
  }
  ElMessage.success(`已切换至${qualityText[videoQuality.value]}画质`)
}

// 监听视频播放状态
watch(videoRef, (el) => {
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
    el.addEventListener('fullscreenchange', () => {
      // 全屏状态变化处理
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

.video-form {
  margin-bottom: 24px;
}

.form-select, .form-input {
  width: 100%;
}

.param-select {
  width: 100%;
  margin-top: 8px;
}

/* 自定义表单控件样式 */
.form-input {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444455;
  --el-input-hover-border-color: #666677;
}

.form-select, .param-select {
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
  box-shadow: 0 4px 18px rgba(255, 107, 107, 0.3);
}

/* 预览区样式 */
.preview-area {
  width: 480px;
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
  background-color: #ff6b6b;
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
  min-height: 420px;
}

.preview-placeholder {
  width: 400px;
  height: 420px;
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
  font-size: 80px;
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

/* 视频预览样式 */
.video-preview-container {
  width: 400px;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.video-player-wrapper {
  position: relative;
  width: 100%;
  border-radius: 8px;
  overflow: hidden;
  background-color: #000;
}

.video-player {
  width: 100%;
  height: 225px;
  object-fit: cover;
  display: block;
}

.video-controls-overlay {
  position: absolute;
  bottom: 10px;
  right: 10px;
  display: flex;
  gap: 8px;
  align-items: center;
  background: rgba(0,0,0,0.5);
  padding: 4px 8px;
  border-radius: 4px;
}

.video-control-btn {
  color: #fff;
  font-size: 14px;
  width: 30px;
  height: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.playback-rate-select {
  width: 70px;
  --el-select-text-color: #fff;
  --el-select-bg-color: transparent;
  --el-select-border-color: transparent;
  font-size: 12px;
}

:deep(.playback-rate-select .el-select__wrapper) {
  background-color: transparent !important;
  border: none !important;
}

.video-info {
  background-color: #1e1e2d;
  border-radius: 8px;
  padding: 16px;
}

.video-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 8px;
  font-size: 12px;
  color: #999;
}

.video-type {
  color: #ff6b6b;
}

.video-title {
  margin: 8px 0 12px 0;
  font-size: 16px;
  color: #e5e5e5;
}

.video-quality {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 12px;
  color: #ccc;
}

:deep(.video-quality .el-radio) {
  color: #ccc;
}

:deep(.video-quality .el-radio__input.is-checked + .el-radio__label) {
  color: #ff6b6b;
}

.preview-actions {
  display: flex;
  gap: 8px;
  justify-content: center;
  width: 100%;
  flex-wrap: wrap;
}

.preview-btn {
  padding: 8px 14px;
  border-radius: 6px;
  transition: all 0.2s ease;
  font-size: 12px;
}

/* 响应式适配 */
@media (max-width: 1400px) {
  .preview-area {
    width: 420px;
  }
  
  .preview-placeholder, 
  .video-preview-container {
    width: 360px;
  }
  
  .video-player {
    height: 202px;
  }
}

@media (max-width: 1200px) {
  .preview-area {
    width: 380px;
  }
  
  .preview-placeholder, 
  .video-preview-container {
    width: 320px;
  }
  
  .video-player {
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