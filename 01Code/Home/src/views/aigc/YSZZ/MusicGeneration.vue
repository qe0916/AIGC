<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <!-- 顶部区域 -->
      <div class="header">
        <div class="header-top">
          <div class="page-title">音乐生成</div>
          <div class="model-selectors">
            <el-select v-model="selectedModel" placeholder="选择模型" class="selector">
              <el-option label="模型1" value="model1" />
              <el-option label="模型2" value="model2" />
            </el-select>
            <el-select v-model="selectedStyle" placeholder="选择风格" class="selector">
              <el-option label="流行" value="pop" />
              <el-option label="古典" value="classical" />
              <el-option label="摇滚" value="rock" />
              <el-option label="电子" value="electronic" />
            </el-select>
          </div>
        </div>
        
        <div class="content-tabs">
          <el-tabs v-model="activeTab" class="music-tabs">
            <el-tab-pane label="全部" name="all"></el-tab-pane>
            <el-tab-pane label="我的创作" name="my-works"></el-tab-pane>
            <el-tab-pane label="素材库" name="materials"></el-tab-pane>
            <el-tab-pane label="模板库" name="templates"></el-tab-pane>
          </el-tabs>
        </div>
      </div>
      
      <!-- 主内容区 -->
      <div class="main-container">
        <!-- 左侧控制面板 -->
        <div class="control-panel">
          <!-- 模式标签 -->
          <div class="mode-tabs">
            <el-tabs v-model="activeModeTab" class="mode-tab-group">
              <el-tab-pane label="文本生成" name="text"></el-tab-pane>
              <el-tab-pane label="旋律生成" name="melody"></el-tab-pane>
              <el-tab-pane label="音频生成" name="audio"></el-tab-pane>
            </el-tabs>
          </div>
          
          <!-- 文本输入区域 -->
          <div class="control-group">
            <div class="control-label">音乐描述</div>
            <div class="control-desc">请描述您想要生成的音乐风格、情感、节奏等特征，以便获得更精准的结果</div>
            <el-input 
              v-model="musicText" 
              type="textarea" 
              placeholder="例如：一首轻松愉快的流行音乐，适合作为短视频背景音乐，节奏明快，时长30秒"
              rows="6"
              class="text-input"
            ></el-input>
            <div class="input-actions">
              <el-button type="default" size="small" class="action-btn inspiration" @click="getInspiration">
                <i class="el-icon-lightbulb"></i> 灵感推荐
              </el-button>
              <el-button type="default" size="small" class="action-btn" @click="startVoiceInput">
                <i class="el-icon-sound"></i> 语音输入
              </el-button>
              <el-button type="default" size="small" class="action-btn" @click="addInput">
                <i class="el-icon-plus"></i> 增加输入
              </el-button>
            </div>
          </div>
          
          <!-- 风格标签 -->
          <div class="control-group">
            <div class="control-label">风格标签 <span class="optional">(可选)</span></div>
            <div class="control-desc">选择适合的风格标签，有助于优化生成结果</div>
            <div class="style-tags">
              <el-tag 
                v-for="tag in styleTags" 
                :key="tag" 
                :class="{ 'active': selectedTags.includes(tag) }"
                @click="toggleTag(tag)"
                class="style-tag"
              >
                {{ tag }}
              </el-tag>
              <el-button type="default" size="small" class="refresh-tags" @click="refreshTags">
                <i class="el-icon-refresh"></i>
              </el-button>
            </div>
          </div>
          
          <!-- 音乐时长 -->
          <div class="control-group">
            <div class="control-label">音乐时长</div>
            <el-slider v-model="musicDuration" :min="10" :max="300" show-input class="duration-slider" />
          </div>
          
          <!-- 高级设置 -->
          <div class="control-group">
            <div class="control-label">高级设置</div>
            <div class="toggle-group">
              <span class="toggle-label">使用参考音频</span>
              <el-switch v-model="useReferenceAudio" />
            </div>
            <div class="toggle-group">
              <span class="toggle-label">启用智能扩展</span>
              <el-switch v-model="enableSmartExpansion" />
            </div>
            <div class="toggle-group">
              <span class="toggle-label">保存为项目</span>
              <el-switch v-model="saveAsProject" />
            </div>
          </div>
          
          <!-- 生成按钮 -->
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 3</el-tag>
            </div>
            <el-button type="success" size="large" style="width: 100%;" @click="startGenerate" :loading="isGenerating">{{ isGenerating ? '生成中...' : '立即生成' }}</el-button>
          </div>
        </div>
        
        <!-- 右侧内容区域 -->
        <div class="right-panel">
          <!-- 预览区域 -->
          <div class="preview-area">
            <div v-if="isGenerating" class="generating-container">
              <div class="loading-spinner">
                <el-icon class="is-loading"><Loading /></el-icon>
                <span>正在生成音乐...</span>
              </div>
              <el-progress :percentage="generationProgress" :stroke-width="20" :show-text="true" />
            </div>
            <div v-else-if="generatedResult" class="result-container">
              <div class="music-preview">
                <img :src="generatedResult" alt="音乐预览" class="result-image">
                <div class="music-player-placeholder">
                  <el-icon class="play-icon"><VideoPlay /></el-icon>
                  <span>点击播放音乐</span>
                </div>
              </div>
              <div class="result-info">
                <div class="info-item">
                  <span class="label">生成时间:</span>
                  <span class="value">{{ new Date().toLocaleString() }}</span>
                </div>
                <div class="info-item">
                  <span class="label">音乐风格:</span>
                  <span class="value">{{ selectedStyle === 'pop' ? '流行' : selectedStyle === 'classical' ? '古典' : selectedStyle === 'rock' ? '摇滚' : '电子' }}</span>
                </div>
                <div class="info-item">
                  <span class="label">音乐时长:</span>
                  <span class="value">{{ musicDuration }}秒</span>
                </div>
              </div>
            </div>
            <el-empty v-else description="点击'立即生成'按钮开始创作" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import { ref } from 'vue'
import { Loading, VideoPlay } from '@element-plus/icons-vue'

// 主要标签页
const activeTab = ref('all')

// 模型和风格选择
const selectedModel = ref('model1')
const selectedStyle = ref('pop')

// 模式标签页
const activeModeTab = ref('text')

// 音乐描述文本
const musicText = ref('')

// 音乐时长
const musicDuration = ref(60)

// 风格标签
const styleTags = ref(['轻快', '激昂', '舒缓', '悲伤', '动感', '古典', '流行', '摇滚', '电子', '爵士', '民谣', '嘻哈'])
const selectedTags = ref([])

// 高级设置开关
const useReferenceAudio = ref(false)
const enableSmartExpansion = ref(false)
const saveAsProject = ref(true)

// 标签切换方法
const toggleTag = (tag) => {
  const index = selectedTags.value.indexOf(tag)
  if (index === -1) {
    selectedTags.value.push(tag)
  } else {
    selectedTags.value.splice(index, 1)
  }
}

// 刷新标签方法
const refreshTags = () => {
  // 这里可以实现标签刷新逻辑
  console.log('刷新风格标签')
}

// 是否正在生成
const isGenerating = ref(false)
// 生成进度
const generationProgress = ref(0)
// 生成结果
const generatedResult = ref('')

// 灵感推荐
const getInspiration = () => {
  // 这里可以添加灵感推荐的逻辑，例如从预设的灵感库中随机选择一个
  const inspirations = [
    "一首轻松愉快的流行音乐，适合作为短视频背景音乐，节奏明快，时长30秒",
    "一段舒缓的古典音乐，用于纪录片旁白背景，优雅庄重，时长60秒",
    "动感十足的电子音乐，适合游戏视频剪辑，充满活力，时长45秒"
  ]
  const randomInspiration = inspirations[Math.floor(Math.random() * inspirations.length)]
  musicText.value = randomInspiration
  console.log('灵感推荐:', randomInspiration)
}

// 语音输入
const startVoiceInput = () => {
  console.log('开始语音输入')
  // 这里可以添加语音输入的逻辑
}

// 增加输入
const addInput = () => {
  console.log('增加输入')
  // 这里可以添加增加输入框的逻辑
}

// 开始生成
const startGenerate = () => {
  if (!musicText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  generatedResult.value = ''
  
  console.log('开始生成:', {
    model: selectedModel.value,
    style: selectedStyle.value,
    text: musicText.value,
    tags: selectedTags.value,
    duration: musicDuration.value,
    useReferenceAudio: useReferenceAudio.value,
    enableSmartExpansion: enableSmartExpansion.value,
    saveAsProject: saveAsProject.value
  })
  
  // 模拟生成过程，使用setInterval来更新进度
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isGenerating.value = false
      generationProgress.value = 100
      generatedResult.value = `https://picsum.photos/800/600?random=${Math.random()}`
      console.log('生成完成')
    }
  }, 300)
}
</script>

<style scoped>
.simple-page {
  display: flex;
  height: 100vh;
  background-color: #0f0f12;
  color: #ffffff;
}

.main-content {
  flex: 1;
  overflow-y: auto;
}

/* 顶部区域 */
.header {
  padding: 1rem 2rem;
  border-bottom: 1px solid #2a2a30;
  background-color: #0f0f12;
}

.header-top {
  display: flex;
  align-items: center;
  gap: 2rem;
  margin-bottom: 1.5rem;
}

.page-title {
  font-size: 1.5rem;
  font-weight: 600;
  color: #f0f0f5;
}

.model-selectors {
  display: flex;
  gap: 1rem;
  margin-left: auto;
}

.selector {
  background-color: #1a1a1f;
  color: #ffffff;
  border: 1px solid #333340;
  border-radius: 4px;
  font-size: 0.9rem;
  min-width: 120px;
}

.selector .el-input__inner {
  background-color: #1a1a1f;
  color: #ffffff;
  border: none;
}

.selector .el-input__inner:focus {
  box-shadow: 0 0 0 2px rgba(0, 229, 153, 0.2);
}

/* 内容标签 */
.content-tabs {
  padding-top: 0.5rem;
}

.music-tabs .el-tabs__header {
  margin-bottom: 0;
}

.music-tabs .el-tabs__nav-wrap::after {
  height: 0;
}

.music-tabs .el-tabs__item {
  color: #8a8a9a;
  font-size: 0.9rem;
  padding: 0.3rem 0;
}

.music-tabs .el-tabs__item.is-active {
  color: #ffffff;
}

.music-tabs .el-tabs__item.is-active::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: #00e599;
}

/* 主内容区 */
.main-container {
  display: flex;
  min-height: calc(100vh - 120px);
}

/* 左侧控制面板 */
.control-panel {
  width: 350px;
  padding: 2rem;
  border-right: 1px solid #2a2a30;
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
  background-color: #0f0f12;
}

/* 模式标签 */
.mode-tabs {
  border: 1px solid #333340;
  border-radius: 4px;
  overflow: hidden;
}

.mode-tab-group .el-tabs__header {
  margin-bottom: 0;
}

.mode-tab-group .el-tabs__nav-wrap::after {
  height: 0;
}

.mode-tab-group .el-tabs__item {
  background-color: #1a1a1f;
  color: #8a8a9a;
  font-size: 0.9rem;
  padding: 0.6rem 0;
  border-right: 1px solid #333340;
}

.mode-tab-group .el-tabs__item:last-child {
  border-right: none;
}

.mode-tab-group .el-tabs__item.is-active {
  background-color: #2d2d3a;
  color: #00e599;
}

/* 控制面板组 */
.control-group {
  display: flex;
  flex-direction: column;
  gap: 0.8rem;
}

.control-label {
  font-weight: 500;
  color: #e0e0e5;
  font-size: 1rem;
}

.control-desc {
  font-size: 0.85rem;
  color: #8a8a9a;
  line-height: 1.4;
}

/* 文本输入 */
.text-input {
  background-color: #1a1a1f;
  border: 1px solid #333340;
  border-radius: 4px;
  color: #ffffff;
  font-size: 0.9rem;
}

.text-input .el-textarea__inner {
  background-color: #1a1a1f;
  color: #ffffff;
  border: none;
  resize: vertical;
}

.text-input .el-textarea__inner:focus {
  box-shadow: 0 0 0 2px rgba(0, 229, 153, 0.2);
}

/* 输入操作按钮 */
.input-actions {
  display: flex;
  gap: 0.8rem;
  margin-top: 0.5rem;
}

.action-btn {
  background-color: #2d2d3a;
  color: #ffffff;
  border: none;
  border-radius: 4px;
  font-size: 0.85rem;
  display: flex;
  align-items: center;
  gap: 0.3rem;
}

.action-btn.inspiration {
  color: #00e599;
}

.action-btn:hover {
  background-color: #3d3d50;
}

/* 风格标签 */
.style-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 0.6rem;
  margin-top: 0.5rem;
  padding: 0.5rem 0;
}

.style-tag {
  background-color: #2d2d3a;
  padding: 0.3rem 0.9rem;
  border-radius: 20px;
  font-size: 0.85rem;
  cursor: pointer;
  transition: background-color 0.2s;
}

.style-tag:hover {
  background-color: #3d3d50;
}

.style-tag.active {
  background-color: #00e599;
  color: #0f0f12;
}

/* 刷新标签按钮 */
.refresh-tags {
  background-color: transparent;
  border: 1px dashed #5a5a68;
  color: #8a8a9a;
  border-radius: 50%;
  width: 26px;
  height: 26px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  font-size: 0.9rem;
  margin-left: 0.5rem;
}

.refresh-tags:hover {
  border-color: #8a8a9a;
  color: #ffffff;
}

.optional {
  color: #8a8a9a;
  font-weight: normal;
  font-size: 0.85rem;
  margin-left: 0.5rem;
}

/* 切换开关 */
.toggle-group {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-top: 1rem;
  padding: 0.5rem 0;
}

.toggle-label {
  color: #e0e0e5;
  font-size: 0.9rem;
}

.toggle-switch {
  position: relative;
  display: inline-block;
  width: 42px;
  height: 22px;
}

/* 生成按钮 */
.generate-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
  margin-top: 1rem;
}

.consumption-info {
  text-align: center;
}

/* 右侧内容区域 */
.right-panel {
  flex: 1;
  background-color: #12121a;
  padding: 2rem;
}

.preview-area {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
}
/* 生成状态相关样式 */
.generating-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 40px;
  height: 100%;
}

.loading-spinner {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 20px;
  font-size: 16px;
  color: #fff;
}

.loading-spinner .el-icon {
  font-size: 20px;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

/* 结果容器样式 */
.result-container {
  display: flex;
  flex-direction: column;
  padding: 20px;
  height: 100%;
  width: 100%;
}

.music-preview {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background-color: #1a1a24;
  border-radius: 8px;
  margin-bottom: 20px;
  overflow: hidden;
  position: relative;
}

.result-image {
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
  border-radius: 4px;
  opacity: 0.6;
}

.music-player-placeholder {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
  color: #00e599;
}

.play-icon {
    font-size: 56px;
    cursor: pointer;
    transition: transform 0.3s;
  }

.play-icon:hover {
  transform: scale(1.1);
}

.result-info {
  display: flex;
  flex-direction: column;
  gap: 10px;
  padding: 15px;
  background-color: #1a1a24;
  border-radius: 8px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 14px;
}

.info-item .label {
  color: #8a8a9a;
}

.info-item .value {
  color: #fff;
  font-weight: 500;
}

/* 进度条样式 */
.el-progress {
  width: 100%;
  margin: 20px 0;
}

.el-progress__bar {
  height: 6px;
  border-radius: 3px;
}

.el-progress__bar-inner {
  background-color: #00e599;
  border-radius: 3px;
}

.el-progress__text {
  color: #fff;
  font-size: 14px;
}
</style>