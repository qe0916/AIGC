<template>
  <div class="simple-page">
    <Sidebar />
    <div class="main-content">
      <div class="page-header">
        <h2>灵感生成</h2>
        <div class="header-controls">
          <el-select v-model="styleSelect" placeholder="选择风格">
            <el-option label="风格1" value="style1" />
            <el-option label="风格2" value="style2" />
          </el-select>
          <el-select v-model="modelSelect" placeholder="选择模型">
            <el-option label="模型1" value="model1" />
            <el-option label="模型2" value="model2" />
          </el-select>
        </div>
      </div>
      
      <div class="content-tabs">
        <el-tabs v-model="activeTab">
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
            <h3>创建需求</h3>
            <el-input 
              v-model="inspirationText" 
              type="textarea" 
              placeholder="请描述你想要的图片内容，或用英文单词生成提示词"
              :rows="4"
            ></el-input>
            <div class="tags-container">
              <el-tag type="success" effect="light" @click="getInspiration">灵感参考</el-tag>
              <el-tag type="info" effect="light" @click="startVoiceInput">语音输入</el-tag>
            </div>
          </div>
          
          <div class="upload-section">
            <h3>上传参考图</h3>
            <div class="upload-container">
              <el-upload
                class="upload-demo"
                drag
                action="#"
                multiple
                :file-list="fileList"
                :on-success="handleUploadSuccess"
                :on-error="handleUploadError"
              >
                <i class="el-icon-upload"></i>
                <div class="el-upload__text">上传参考图 (8张内)</div>
                <div class="el-upload__tip">从历史创作选择</div>
              </el-upload>
            </div>
          </div>
          
          <div class="parameters-section">
            <h3>标签</h3>
            <div class="tags-container">
              <el-tag :type="selectedTags.includes('drone') ? 'primary' : 'info'" @click="toggleTag('drone')">无人机</el-tag>
              <el-tag :type="selectedTags.includes('mechanical') ? 'primary' : 'info'" @click="toggleTag('mechanical')">机械</el-tag>
              <el-tag :type="selectedTags.includes('ai_hand') ? 'primary' : 'info'" @click="toggleTag('ai_hand')">人工智能手绘</el-tag>
            </div>
            <div class="tags-container">
              <el-button type="default" size="small" icon="el-icon-refresh" @click="refreshTags">刷新</el-button>
            </div>
            
            <h3>历史创作参考</h3>
            <el-slider v-model="historyReference" :min="0" :max="100" show-input />
            
            <h3>图片参考</h3>
            <el-slider v-model="imageReference" :min="0" :max="100" show-input />
          </div>
          
          <div class="generate-section">
            <div class="consumption-info">
              <el-tag type="warning">消耗: 2</el-tag>
            </div>
            <el-button type="success" size="large" style="width: 100%;" @click="startGenerate" :loading="isGenerating">{{ isGenerating ? '生成中...' : '立即生成' }}</el-button>
          </div>
        </div>
        
        <div class="right-panel">
          <!-- 右侧内容区域 -->
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '@/components/aigc/Sidebar.vue'
import { ref } from 'vue'

const styleSelect = ref('')
const modelSelect = ref('')
const activeTab = ref('all')
const inspirationText = ref('')
const fileList = ref([])
const selectedTags = ref([])
const historyReference = ref(50)
const imageReference = ref(50)

// 是否正在生成
const isGenerating = ref(false)

// 文件上传成功处理
const handleUploadSuccess = (response, file, fileList) => {
  console.log('文件上传成功:', response, file)
  // 这里可以添加文件上传成功后的逻辑
}

// 文件上传失败处理
const handleUploadError = (error, file, fileList) => {
  console.log('文件上传失败:', error, file)
  // 这里可以添加文件上传失败后的逻辑
}

// 切换标签
const toggleTag = (tag) => {
  const index = selectedTags.value.indexOf(tag)
  if (index === -1) {
    selectedTags.value.push(tag)
  } else {
    selectedTags.value.splice(index, 1)
  }
  console.log('选择的标签:', selectedTags.value)
}

// 刷新标签
const refreshTags = () => {
  // 这里可以添加刷新标签的逻辑
  console.log('刷新标签')
}

// 获取灵感参考
const getInspiration = () => {
  // 这里可以添加获取灵感参考的逻辑
  inspirationText.value = '示例灵感：未来科技城市，无人机在空中穿梭，机械装置与自然环境融合'
  console.log('获取灵感参考')
}

// 开始语音输入
const startVoiceInput = () => {
  // 这里可以添加语音输入的逻辑
  console.log('开始语音输入')
}

// 开始生成
const startGenerate = () => {
  if (!inspirationText.value.trim()) {
    // 可以添加提示信息
    return
  }
  
  isGenerating.value = true
  console.log('开始生成:', {
    style: styleSelect.value,
    model: modelSelect.value,
    text: inspirationText.value,
    files: fileList.value,
    tags: selectedTags.value,
    historyReference: historyReference.value,
    imageReference: imageReference.value
  })
  
  // 模拟生成过程
  setTimeout(() => {
    isGenerating.value = false
    console.log('生成完成')
    // 这里可以添加生成完成后的逻辑，比如更新预览内容
  }, 2000)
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
.content-tabs {
  margin-bottom: 20px;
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
}
.input-section, .upload-section, .parameters-section {
  background-color: #12121a;
  padding: 20px;
  border-radius: 8px;
}
.tags-container {
  margin-top: 10px;
  display: flex;
  gap: 10px;
}
.upload-container {
  margin-top: 10px;
  background-color: #1a1a24;
  border: 1px dashed #444;
  border-radius: 4px;
  padding: 20px;
  text-align: center;
}
.parameters-section h3 {
  margin-top: 20px;
  margin-bottom: 10px;
  font-size: 14px;
}
.tags-container {
  margin-top: 10px;
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
}
.tags-container .el-tag {
  cursor: pointer;
}
.tags-container .el-button {
  margin-top: 10px;
}
.generate-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.consumption-info {
  text-align: center;
}
</style>