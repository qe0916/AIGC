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
            <template v-if="!generatedResult && !isGenerating">
              <el-empty description="暂无生成内容" />
            </template>
            
            <template v-else-if="isGenerating">
              <div class="generating-container">
                <el-icon class="loading-icon"><Loading /></el-icon>
                <p>正在生成中...</p>
                <el-progress :percentage="generationProgress" :stroke-width="8" :show-text="true" />
              </div>
            </template>
            
            <template v-else-if="generatedResult">
              <div class="result-container">
                <div class="music-visualization">
                  <img :src="generatedResult" alt="音乐可视化" class="music-image" />
                </div>
                <div class="result-info">
                  <div class="info-item">
                    <span class="label">格式:</span>
                    <span class="value">MP3</span>
                  </div>
                  <div class="info-item">
                    <span class="label">时长:</span>
                    <span class="value">{{ musicDuration }}秒</span>
                  </div>
                  <div class="info-item">
                    <span class="label">风格:</span>
                    <span class="value">{{ selectedStyle }}</span>
                  </div>
                  <div class="info-item">
                    <span class="label">标签:</span>
                    <span class="value">{{ selectedTags.join(', ') }}</span>
                  </div>
                </div>
                <div class="result-actions">
                  <el-button type="primary" @click="startGenerate">重新生成</el-button>
                  <el-button type="default">下载</el-button>
                </div>
              </div>
            </template>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import { ref } from 'vue'
import { Loading } from '@element-plus/icons-vue'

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

// 是否正在生成
const isGenerating = ref(false)
// 生成进度
const generationProgress = ref(0)
// 生成结果
const generatedResult = ref('')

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

// 灵感推荐
const getInspiration = () => {
  // 这里可以实现灵感推荐逻辑
  console.log('获取灵感推荐')
  // 示例：添加一些灵感文本
  musicText.value = '一首轻松愉快的流行音乐，适合作为短视频背景音乐，节奏明快，时长30秒'
}

// 语音输入
const startVoiceInput = () => {
  // 这里可以实现语音输入逻辑
  console.log('开始语音输入')
}

// 增加输入
const addInput = () => {
  // 这里可以实现增加输入框逻辑
  console.log('增加输入')
}

// 开始生成
const startGenerate = () => {
  if (!musicText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  console.log('开始生成:', {
    model: selectedModel.value,
    style: selectedStyle.value,
    text: musicText.value,
    duration: musicDuration.value,
    tags: selectedTags.value,
    useReferenceAudio: useReferenceAudio.value,
    enableSmartExpansion: enableSmartExpansion.value,
    saveAsProject: saveAsProject.value
  })
  
  // 模拟生成过程，带有进度跟踪
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isGenerating.value = false
      generatedResult.value = `https://picsum.photos/800/400?random=${Math.random()}`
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
  padding: 20px;
}

/* 生成中容器样式 */
.generating-container {
  text-align: center;
  color: #ffffff;
}

/* 加载图标样式 */
.loading-icon {
  font-size: 48px;
  color: #00e599;
  animation: spin 1.5s infinite linear;
  margin-bottom: 20px;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

/* 结果容器样式 */
.result-container {
  width: 100%;
  max-width: 800px;
}

/* 音乐可视化样式 */
.music-visualization {
  width: 100%;
  margin-bottom: 20px;
}

.music-image {
  width: 100%;
  height: auto;
  border-radius: 8px;
}

/* 结果信息样式 */
.result-info {
  background-color: #1a1a1f;
  padding: 15px;
  border-radius: 8px;
  margin-bottom: 20px;
}

.info-item {
  display: flex;
  margin-bottom: 10px;
}

.info-item:last-child {
  margin-bottom: 0;
}

.info-item .label {
  width: 80px;
  color: #8a8a9a;
}

.info-item .value {
  color: #ffffff;
  flex: 1;
}

/* 结果操作按钮样式 */
.result-actions {
  display: flex;
  gap: 10px;
  justify-content: flex-end;
}
</style>