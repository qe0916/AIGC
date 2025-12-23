<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <!-- 顶部导航 -->
      <div class="header">
        <div class="page-title">三维建模</div>
        
        <div class="model-selectors">
          <el-select v-model="selectedModel" placeholder="选择模型" class="selector">
            <el-option label="模型1" value="model1" />
            <el-option label="模型2" value="model2" />
          </el-select>
          <el-select v-model="selectedStyle" placeholder="选择风格" class="selector">
            <el-option label="风格1" value="style1" />
            <el-option label="风格2" value="style2" />
          </el-select>
        </div>
        
        <div class="content-tabs">
          <el-tabs v-model="activeTab" class="model-tabs">
            <el-tab-pane label="全部" name="all"></el-tab-pane>
            <el-tab-pane label="低模" name="lowpoly"></el-tab-pane>
            <el-tab-pane label="中模" name="midpoly"></el-tab-pane>
            <el-tab-pane label="高模" name="highpoly"></el-tab-pane>
          </el-tabs>
        </div>
      </div>
      
      <!-- 主内容区 -->
      <div class="main-container">
        <!-- 左侧控制面板 -->
        <div class="control-panel">
          <!-- 生成模式切换 -->
          <div class="generate-mode">
          <el-button-group>
            <el-button 
              v-for="mode in generateModes" 
              :key="mode.value"
              :class="{ 'active': activeMode === mode.value }"
              @click="toggleGenerationMode(mode.value)"
              size="small"
              class="mode-btn"
            >
              {{ mode.label }}
            </el-button>
          </el-button-group>
        </div>
          
          <!-- 文本输入区域 -->
          <div class="control-group">
            <div class="control-label">模型描述</div>
            <div class="control-desc">请详细描述您想要生成的3D模型，包括形状、材质、颜色等特征</div>
            <el-input 
              v-model="modelText" 
              type="textarea" 
              placeholder="例如：一个红色的塑料椅子，现代简约风格，四条腿，有靠背" 
              rows="6"
              class="text-input"
            ></el-input>
            <div class="input-actions">
              <el-button type="default" size="small" class="action-btn inspiration">
                <i class="el-icon-lightbulb"></i> 灵感推荐
              </el-button>
              <el-button type="default" size="small" class="action-btn">
                <i class="el-icon-picture"></i> 上传参考图
              </el-button>
              <el-button type="default" size="small" class="action-btn">
                <i class="el-icon-plus"></i> 增加输入
              </el-button>
            </div>
          </div>
          
          <!-- 推荐标签 -->
          <div class="control-group">
            <div class="control-label">推荐标签</div>
            <div class="recommend-tags">
              <el-tag 
                v-for="tag in recommendTags" 
                :key="tag"
                :class="{ 'active': selectedTags.includes(tag) }"
                @click="toggleTag(tag)"
                class="tag"
              >
                {{ tag }}
              </el-tag>
              <el-button type="default" size="small" class="refresh-btn" @click="refreshTags">
                <i class="el-icon-refresh"></i>
              </el-button>
            </div>
          </div>
          
          <!-- 模型精度 -->
          <div class="control-group">
            <div class="control-label">模型精度</div>
            <el-slider v-model="precisionLevel" :min="1" :max="5" show-input class="precision-slider" />
          </div>
          
          <!-- 导出格式 -->
          <div class="control-group">
            <div class="control-label">导出格式</div>
            <div class="export-formats">
              <el-radio-group v-model="exportFormat" class="format-group">
                <el-radio label="obj">OBJ</el-radio>
                <el-radio label="fbx">FBX</el-radio>
                <el-radio label="gltf">GLTF</el-radio>
                <el-radio label="usdz">USDZ</el-radio>
              </el-radio-group>
            </div>
          </div>
          
          <!-- 生成按钮 -->
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 5</el-tag>
            </div>
            <el-button type="success" size="large" style="width: 100%;" @click="startGenerate" :loading="isGenerating">{{ isGenerating ? '生成中...' : '生成模型' }}</el-button>
          </div>
        </div>
        
        <!-- 右侧内容区域 -->
        <div class="right-panel">
          <!-- 预览区域 -->
          <div class="preview-area">
            <!-- 生成前状态 -->
            <el-empty v-if="!isGenerating && !generatedModel" description="暂无生成内容" />
            
            <!-- 生成中状态 -->
            <div v-else-if="isGenerating" class="generating-state">
              <el-icon class="loading-icon"><Loading /></el-icon>
              <div class="progress-container">
                <el-progress :percentage="generationProgress" :stroke-width="15" />
                <div class="progress-text">正在生成模型... {{ generationProgress }}%</div>
              </div>
            </div>
            
            <!-- 生成完成状态 -->
            <div v-else-if="generatedModel" class="generated-state">
              <div class="model-preview">
                <img :src="generatedModel" alt="生成的3D模型预览" class="model-image" />
                <div class="model-info">
                  <div class="info-item">格式: {{ exportFormat }}</div>
                  <div class="info-item">精度: {{ precisionLevel }}</div>
                  <div class="info-item">标签: {{ selectedTags.join(', ') || '无' }}</div>
                </div>
              </div>
              <div class="action-buttons">
                <el-button type="primary" size="small">下载模型</el-button>
                <el-button type="default" size="small" @click="startGenerate">重新生成</el-button>
              </div>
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
import { Loading } from '@element-plus/icons-vue'

const selectedModel = ref('')
const selectedStyle = ref('')
const activeTab = ref('all')
const modelText = ref('')
const activeMode = ref('text')
const generateModes = ref([
  { label: '文本生成', value: 'text' },
  { label: '图像生成', value: 'image' },
  { label: '3D扫描', value: 'scan' }
])
const recommendTags = ref([
  '现代风格', '卡通风格', '写实风格', 
  '机械结构', '自然景观', '建筑模型'
])
const selectedTags = ref([])
const precisionLevel = ref(3)
const exportFormat = ref('obj')

// 是否正在生成
const isGenerating = ref(false)

// 生成进度
const generationProgress = ref(0)

// 生成结果
const generatedModel = ref('')

// 参考图像上传列表
const referenceImages = ref([])

// 是否显示高级设置
const showAdvancedSettings = ref(false)

// 高级设置
const advancedSettings = ref({
  textureQuality: 5,
  resolution: '1024x1024',
  symmetry: false,
  detailLevel: 'medium'
})

const toggleTag = (tag) => {
  const index = selectedTags.value.indexOf(tag)
  if (index > -1) {
    selectedTags.value.splice(index, 1)
  } else {
    selectedTags.value.push(tag)
  }
}

const refreshTags = () => {
  // 刷新推荐标签的逻辑
}

// 切换生成模式
const toggleGenerationMode = (mode) => {
  activeMode.value = mode
  console.log('生成模式切换为:', mode)
}

// 切换高级设置显示状态
const toggleAdvancedSettings = () => {
  showAdvancedSettings.value = !showAdvancedSettings.value
  console.log('高级设置显示状态:', showAdvancedSettings.value)
}

// 参考图像上传成功处理
const handleImageUploadSuccess = (response, file, fileList) => {
  console.log('参考图像上传成功:', response, file)
  referenceImages.value = fileList
}

// 参考图像上传失败处理
const handleImageUploadError = (error, file, fileList) => {
  console.log('参考图像上传失败:', error, file)
}

// 开始生成模型
const startGenerate = () => {
  if (!modelText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  generationProgress.value = 0
  generatedModel.value = ''
  
  console.log('开始生成模型:', {
    mode: activeMode.value,
    text: modelText.value,
    tags: selectedTags.value,
    precision: precisionLevel.value,
    format: exportFormat.value,
    referenceImages: referenceImages.value,
    advancedSettings: advancedSettings.value
  })
  
  // 模拟生成过程
  const interval = setInterval(() => {
    generationProgress.value += 10
    if (generationProgress.value >= 100) {
      clearInterval(interval)
      isGenerating.value = false
      generationProgress.value = 100
      // 生成完成，创建模拟结果
      generatedModel.value = `https://picsum.photos/800/600?random=${Math.random()}`
      console.log('模型生成完成')
    }
  }, 300)
}
</script>

<style scoped>
.simple-page {
  display: flex;
  height: 100vh;
  background-color: #0f0f12;
  color: #fff;
}
.main-content {
  flex: 1;
  padding: 0;
  overflow-y: auto;
}

/* 顶部导航 */
.header {
  padding: 1rem 2rem;
  border-bottom: 1px solid #2a2a30;
  display: flex;
  align-items: center;
  gap: 2rem;
}

.page-title {
  font-size: 1.5rem;
  font-weight: 600;
  color: #f0f0f5;
}

.model-selectors {
  display: flex;
  gap: 1rem;
  margin-right: 2rem;
}

.selector {
  background-color: #1a1a1f;
  color: #ffffff;
  border: 1px solid #333340;
  padding: 0.4rem 0.8rem;
  border-radius: 4px;
  cursor: pointer;
  font-size: 0.9rem;
  min-width: 120px;
}

.content-tabs {
  margin-left: auto;
}

.model-tabs .el-tabs__nav-wrap {
  border-bottom: none;
}

.model-tabs .el-tabs__item {
  color: #8a8a9a;
  padding: 0.3rem 0;
  font-size: 0.9rem;
  margin-right: 1.5rem;
}

.model-tabs .el-tabs__item.is-active {
  color: #ffffff;
}

.model-tabs .el-tabs__active-bar {
  background-color: #00e599;
  height: 2px;
}

/* 主内容区 */
.main-container {
  display: flex;
  flex: 1;
  height: calc(100vh - 70px);
}

/* 左侧控制面板 */
.control-panel {
  width: 350px;
  padding: 1.5rem 2rem;
  border-right: 1px solid #2a2a30;
  display: flex;
  flex-direction: column;
  gap: 1.8rem;
  overflow-y: auto;
}

/* 生成模式切换 */
.generate-mode {
  margin-bottom: 0.5rem;
}

.mode-btn {
  background-color: #1a1a1f;
  border: 1px solid #333340;
  color: #8a8a9a;
  border-radius: 4px;
  cursor: pointer;
  font-size: 0.9rem;
}

.mode-btn.active {
  border-color: #00e599;
  color: #00e599;
  background-color: rgba(0, 229, 153, 0.1);
}

/* 控制组通用样式 */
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

.text-input {
  background-color: #1a1a1f;
  border: 1px solid #333340;
  border-radius: 4px;
  color: #ffffff;
  font-size: 0.9rem;
}

/* 输入操作按钮 */
.input-actions {
  display: flex;
  gap: 0.8rem;
  margin-top: 0.5rem;
}

.action-btn {
  background-color: #2d2d3a;
  border: none;
  color: #ffffff;
  border-radius: 4px;
  cursor: pointer;
  font-size: 0.85rem;
  padding: 0.4rem 0.8rem;
}

.action-btn.inspiration {
  color: #00e599;
}

/* 推荐标签 */
.recommend-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 0.6rem;
  margin-top: 0.5rem;
  padding: 0.5rem 0;
}

.tag {
  background-color: #2d2d3a;
  padding: 0.3rem 0.9rem;
  border-radius: 20px;
  font-size: 0.85rem;
  cursor: pointer;
  transition: background-color 0.2s;
}

.tag:hover {
  background-color: #3d3d50;
}

.refresh-btn {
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
}

/* 模型精度滑块 */
.precision-slider {
  margin-top: 0.5rem;
}

/* 导出格式 */
.export-formats {
  margin-top: 0.5rem;
}

.format-group {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.format-group .el-radio {
  color: #ffffff;
  font-size: 0.9rem;
}

/* 生成按钮 */
.generate-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.consumption-info {
  text-align: center;
}

/* 右侧内容区域 */
.right-panel {
  flex: 1;
  background-color: #12121a;
  display: flex;
  flex-direction: column;
}

/* 预览区域 */
.preview-area {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #0a0a0f;
  padding: 2rem;
}

/* 生成中状态 */
.generating-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2rem;
  color: #ffffff;
}

.loading-icon {
  font-size: 4rem;
  color: #00e599;
  animation: spin 1s linear infinite;
}

.progress-container {
  text-align: center;
  width: 300px;
}

.progress-text {
  margin-top: 1rem;
  font-size: 1.1rem;
  color: #8a8a9a;
}

/* 生成完成状态 */
.generated-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2rem;
  width: 100%;
}

.model-preview {
  background-color: #12121a;
  padding: 1.5rem;
  border-radius: 8px;
  width: 100%;
  max-width: 600px;
}

.model-image {
  width: 100%;
  border-radius: 4px;
  margin-bottom: 1rem;
}

.model-info {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
  padding: 1rem;
  background-color: #1a1a24;
  border-radius: 4px;
}

.info-item {
  color: #8a8a9a;
  font-size: 0.9rem;
}

.action-buttons {
  display: flex;
  gap: 1rem;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}
</style>