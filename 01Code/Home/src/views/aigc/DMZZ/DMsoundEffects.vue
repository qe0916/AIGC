<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="动漫制作" step="音效配音" />
      <div class="inspiration-panel">
        <el-form label-width="100px" class="sound-form">
          <el-form-item label="音效类型" prop="style">
            <el-select 
              v-model="style" 
              placeholder="选择音效类型"
              class="form-select"
              :disabled="isGenerating"
            >
              <el-option label="环境音" value="ambient"></el-option>
              <el-option label="动作音" value="action"></el-option>
              <el-option label="特效音" value="effect"></el-option>
              <el-option label="人声配音" value="voice"></el-option>
              <el-option label="背景音乐" value="bgm"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="音效关键词" prop="keywords">
            <el-input 
              v-model="keywords" 
              placeholder="输入音效关键词，例如：脚步声、爆炸声、风铃声"
              class="form-input"
              maxlength="50"
              show-word-limit
              :disabled="isGenerating"
            ></el-input>
          </el-form-item>
          
          <el-form-item label="参考素材" prop="reference">
            <el-upload 
              action="#" 
              list-type="picture-card"
              :limit="4"
              :on-exceed="handleExceed"
              :disabled="isGenerating"
              class="upload-component"
              accept=".mp3,.wav,.ogg,.mp4,.jpg,.png"
            >
              <i class="el-icon-plus"></i>
              <div class="el-upload__tip" slot="tip">
                最多上传4个素材，支持音频/视频/参考图片格式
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
          <i class="el-icon-microphone"></i> {{ isGenerating ? '生成中...' : '生成音效' }}
        </el-button>
      </div>
    </div>
    
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <div class="preview-header">
        <h3>音效预览</h3>
        <el-button 
          type="text" 
          size="small" 
          class="preview-clear"
          @click="clearPreview"
          v-if="soundUrl"
        >
          <i class="el-icon-delete"></i> 清空
        </el-button>
      </div>
      
      <div class="preview-content">
        <div v-if="!soundUrl" class="preview-placeholder">
          <div class="placeholder-icon">
            <i class="el-icon-volume-full"></i>
          </div>
          <p>生成音效后在此处预览</p>
          <p class="placeholder-tip">支持在线播放、调整音量和下载</p>
        </div>
        
        <div v-else class="sound-preview-container">
          <!-- 音效信息卡片 -->
          <div class="sound-info-card">
            <div class="sound-type-badge">
              {{ getSoundTypeName(style) }}
            </div>
            <h4 class="sound-title">{{ keywords || '未命名音效' }}</h4>
            <div class="sound-meta">
              <span>{{ soundDuration }}</span>
              <span>48kHz · 立体声</span>
            </div>
          </div>
          
          <!-- 音频播放器 -->
          <audio 
            :src="soundUrl" 
            controls 
            class="sound-player"
            ref="soundRef"
          >
            您的浏览器不支持音频播放
          </audio>
          
          <!-- 音效控制面板 -->
          <div class="sound-controls">
            <div class="volume-control">
              <label><i class="el-icon-volume"></i> 音量调节</label>
              <el-slider 
                v-model="volume" 
                :min="0" 
                :max="100" 
                :step="1"
                size="small"
                @change="adjustVolume"
              ></el-slider>
            </div>
            
            <div class="sound-actions">
              <el-button 
                type="text" 
                size="small" 
                @click="togglePlayPause"
                class="sound-control-btn"
              >
                <i :class="isPlaying ? 'el-icon-pause' : 'el-icon-play'"></i>
                {{ isPlaying ? '暂停' : '播放' }}
              </el-button>
              <el-button 
                type="text" 
                size="small" 
                @click="loopSound"
                class="sound-control-btn"
              >
                <i :class="isLoop ? 'el-icon-refresh active' : 'el-icon-refresh'"></i>
                {{ isLoop ? '取消循环' : '循环播放' }}
              </el-button>
            </div>
          </div>
        </div>
      </div>
      
      <div v-if="soundUrl" class="preview-actions">
        <el-button type="primary" size="small" class="preview-btn">
          <i class="el-icon-edit"></i> 编辑音效
        </el-button>
        <el-button type="default" size="small" class="preview-btn">
          <i class="el-icon-download"></i> 下载音效
        </el-button>
        <el-button type="info" size="small" class="preview-btn">
          <i class="el-icon-share"></i> 导出素材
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
const soundUrl = ref('')
const isGenerating = ref(false)
const isPlaying = ref(false)
const isLoop = ref(false)
const volume = ref(80)
const soundRef = ref(null)
const soundDuration = ref('00:15') // 模拟音效时长

// 处理上传数量超出限制
const handleExceed = () => {
  ElMessage.warning('最多只能上传4个素材文件')
}

// 获取音效类型名称
const getSoundTypeName = (value) => {
  const typeMap = {
    ambient: '环境音',
    action: '动作音',
    effect: '特效音',
    voice: '人声配音',
    bgm: '背景音乐'
  }
  return typeMap[value] || '未知音效'
}

// 生成音效按钮点击事件
const handleGenerate = () => {
  isGenerating.value = true
  ElMessage.info('正在生成音效，请稍候...')
  
  // 模拟异步生成过程
  setTimeout(() => {
    // 模拟音效预览地址
    soundUrl.value = 'https://www.w3school.com.cn/i/horse.ogg'
    // 随机生成音效时长
    const randomSec = Math.floor(Math.random() * 20) + 5
    soundDuration.value = `00:${randomSec.toString().padStart(2, '0')}`
    isGenerating.value = false
    ElMessage.success('音效生成成功！')
  }, 1800)
}

// 清空预览
const clearPreview = () => {
  soundUrl.value = ''
  isPlaying.value = false
  isLoop.value = false
  volume.value = 80
  if (soundRef.value) {
    soundRef.value.pause()
    soundRef.value.currentTime = 0
    soundRef.value.loop = false
  }
  ElMessage.info('已清空预览内容')
}

// 播放/暂停切换
const togglePlayPause = () => {
  if (!soundRef.value) return
  
  if (isPlaying.value) {
    soundRef.value.pause()
  } else {
    soundRef.value.play()
  }
  isPlaying.value = !isPlaying.value
}

// 循环播放切换
const loopSound = () => {
  if (!soundRef.value) return
  
  isLoop.value = !isLoop.value
  soundRef.value.loop = isLoop.value
  ElMessage.success(isLoop.value ? '已开启循环播放' : '已取消循环播放')
}

// 调整音量
const adjustVolume = (val) => {
  if (soundRef.value) {
    soundRef.value.volume = val / 100
  }
}

// 监听音频播放状态
watch(soundRef, (el) => {
  if (el) {
    // 初始化音量
    el.volume = volume.value / 100
    
    el.addEventListener('play', () => {
      isPlaying.value = true
    })
    el.addEventListener('pause', () => {
      isPlaying.value = false
    })
    el.addEventListener('ended', () => {
      if (!isLoop.value) {
        isPlaying.value = false
      }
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

.sound-form {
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
  box-shadow: 0 4px 18px rgba(0, 183, 255, 0.3);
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
  background-color: #00b7ff;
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

/* 音效预览样式 */
.sound-preview-container {
  width: 340px;
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.sound-info-card {
  background-color: #1e1e2d;
  border-radius: 8px;
  padding: 16px;
  position: relative;
}

.sound-type-badge {
  position: absolute;
  top: -10px;
  left: 16px;
  background-color: #00b7ff;
  color: white;
  font-size: 12px;
  padding: 4px 12px;
  border-radius: 12px;
  font-weight: 500;
}

.sound-title {
  margin: 12px 0 8px 0;
  font-size: 16px;
  color: #e5e5e5;
}

.sound-meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #999;
}

.sound-player {
  width: 100%;
  outline: none;
  border-radius: 4px;
  background-color: #333;
  padding: 8px;
}

.sound-controls {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.volume-control {
  background-color: #1e1e2d;
  padding: 12px;
  border-radius: 6px;
}

.volume-control label {
  display: block;
  margin-bottom: 8px;
  font-size: 12px;
  color: #ccc;
}

:deep(.el-slider__bar) {
  background-color: #00b7ff;
}

:deep(.el-slider__button) {
  border-color: #00b7ff;
}

.sound-actions {
  display: flex;
  gap: 16px;
  justify-content: center;
}

.sound-control-btn {
  color: #ccc;
  font-size: 12px;
  display: flex;
  align-items: center;
  gap: 4px;
}

.sound-control-btn:hover {
  color: #00b7ff;
}

.sound-control-btn .active {
  color: #00b7ff;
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
  .sound-preview-container {
    width: 300px;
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