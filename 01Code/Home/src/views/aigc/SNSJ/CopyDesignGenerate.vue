<template>
  <div class="ai-chat-page">
    <Sidebar />
    <div class="chat-container">
      <!-- 主界面内容 -->
      <div class="chat-main" v-if="chatMessages.length === 0">
        <div class="welcome-section">
          <h1 class="welcome-title">Hi~我是阿布，很高兴见到你！</h1>
          <p class="welcome-message">
            你好，我是你的室内设计助手，我可以帮你撰写设计说明、风格与材质介绍，提升汇报效率，快来一起创造有趣的内容吧！
          </p>
        </div>
      </div>
      
      <!-- 聊天内容区域 -->
      <div class="chat-messages" v-else>
        <div 
          v-for="(message, index) in chatMessages" 
          :key="index" 
          :class="['message', message.type]"
        >
          <div class="message-content">
            <template v-if="message.type === 'ai' && message.isTyping">
              {{ message.displayContent }}<span class="typing-indicator">...</span>
            </template>
            <template v-else>
              {{ message.content }}
            </template>
            <!-- 图片预览 -->
            <div v-if="message.images && message.images.length > 0" class="message-images">
              <img 
                v-for="(image, imgIndex) in message.images" 
                :key="imgIndex" 
                :src="image.url" 
                :alt="`上传的图片 ${imgIndex + 1}`"
                class="message-image"
              >
            </div>
            <!-- 文件预览 -->
            <div v-if="message.files && message.files.length > 0" class="message-files">
              <div 
                v-for="(file, fileIndex) in message.files" 
                :key="fileIndex" 
                class="message-file"
              >
                <el-icon><Document /></el-icon>
                <span>{{ file.name }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 输入区域 -->
      <div class="chat-input-area">
        <div class="input-container">
          <el-input
            v-model="userInput"
            type="textarea"
            :rows="3"
            placeholder="分享你的创意，我来帮你润色"
            class="message-input"
          ></el-input>
          
          <!-- 底部工具栏 -->
          <div class="input-toolbar">
            <div class="model-selectors">
              <el-select v-model="selectedModel" placeholder="Deepseek" style="width: 120px;">
                <el-option label="Deepseek" value="deepseek"></el-option>
                <el-option label="Other Model" value="other"></el-option>
              </el-select>
              <el-select v-model="selectedModelVersion" placeholder="deepseek-reasoning" style="width: 180px;">
                <el-option label="deepseek-reasoning" value="reasoning"></el-option>
                <el-option label="deepseek-creative" value="creative"></el-option>
              </el-select>
            </div>
            <div class="input-actions">
              <!-- 文件选择隐藏input -->
              <input 
                ref="imageInput" 
                type="file" 
                accept="image/*" 
                style="display: none;" 
                @change="handleImageUpload"
              >
              <input 
                ref="fileInput" 
                type="file" 
                accept=".doc,.docx,.pdf,.txt" 
                style="display: none;" 
                @change="handleFileUpload"
              >
              
              <el-button 
                type="text" 
                @click="imageInput.click()"
                class="icon-btn"
                :class="{ 'active': imagePreview }"
              >
                <el-icon><Picture /></el-icon>
              </el-button>
              <el-button 
                type="text" 
                @click="fileInput.click()"
                class="icon-btn"
                :class="{ 'active': filePreview.length > 0 }"
              >
                <el-icon><Document /></el-icon>
              </el-button>
              <el-button 
                type="primary" 
                circle
                @click="sendMessage"
                class="send-btn"
                :loading="isSending"
                :disabled="isSending"
              >
                <el-icon><ArrowRight /></el-icon>
              </el-button>
            </div>
          </div>
          
          <!-- 上传预览 -->
          <div v-if="imagePreview || filePreview.length > 0" class="upload-preview">
            <div v-if="imagePreview" class="image-preview-container">
              <img :src="imagePreview" alt="图片预览" class="image-preview">
              <el-button 
                type="text" 
                size="small" 
                @click="removeImagePreview"
                class="remove-preview-btn"
              >
                <el-icon><Delete /></el-icon> 移除
              </el-button>
            </div>
            <div v-if="filePreview.length > 0" class="file-preview-container">
              <div 
                v-for="(file, index) in filePreview" 
                :key="index" 
                class="file-preview-item"
              >
                <el-icon><Document /></el-icon>
                <span>{{ file.name }}</span>
                <el-button 
                  type="text" 
                  size="small" 
                  @click="removeFilePreview(index)"
                  class="remove-file-btn"
                >
                  <el-icon><Delete /></el-icon>
                </el-button>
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
import { ref, nextTick, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
// 所有Element Plus图标已在main.js中全局注册，无需单独导入

// 聊天相关数据
const chatMessages = ref([])
const userInput = ref('')
const selectedModel = ref('deepseek')
const selectedModelVersion = ref('reasoning')
const isSending = ref(false)
const imageInput = ref(null)
const fileInput = ref(null)
const imagePreview = ref('')
const filePreview = ref([])

// 发送消息
const sendMessage = () => {
  if (!userInput.value.trim() && !imagePreview.value && filePreview.value.length === 0) {
    ElMessage.warning('请输入消息内容或上传文件')
    return
  }
  
  isSending.value = true
  
  // 添加用户消息
  const userMessage = {
    type: 'user',
    content: userInput.value.trim(),
    images: imagePreview.value ? [{ url: imagePreview.value }] : [],
    files: filePreview.value
  }
  chatMessages.value.push(userMessage)
  
  // 清空输入和预览
  userInput.value = ''
  imagePreview.value = ''
  filePreview.value = []
  
  // 滚动到底部
  scrollToBottom()
  
  // 模拟AI回复
  setTimeout(() => {
    const aiContent = generateAiReply(userMessage.content)
    const aiReply = {
      type: 'ai',
      content: aiContent,
      displayContent: '',
      isTyping: true
    }
    chatMessages.value.push(aiReply)
    
    // 滚动到底部
    scrollToBottom()
    
    // 打字机效果
    let index = 0
    const typingInterval = setInterval(() => {
      if (index < aiContent.length) {
        aiReply.displayContent += aiContent.charAt(index)
        index++
        scrollToBottom()
      } else {
        clearInterval(typingInterval)
        aiReply.isTyping = false
        isSending.value = false
      }
    }, 30)
  }, 1000)
}

// 生成AI回复（模拟）
const generateAiReply = (userContent) => {
  // 根据用户输入生成不同的回复
  const replies = [
    `感谢您的分享！基于您的创意，我可以为您生成一份精美的设计文案。`,
    `您的想法非常有创意！让我为您润色一下：\n${userContent}\n\n这样的表述更加生动有力，能够更好地传达设计理念。`,
    `根据您的需求，我建议从以下几个方面来撰写设计说明：\n1. 设计风格与理念\n2. 材质选择与搭配\n3. 空间布局与功能\n4. 色彩方案与氛围\n\n需要我为您详细展开吗？`,
    `您的创意非常棒！我可以为您生成专业的设计介绍，包括风格解析、材质说明和空间规划等内容。`,
    `让我为您润色一下这段创意描述：\n${userContent}\n\n经过优化后，这段文案更加流畅自然，能够更好地展现设计的独特魅力。`
  ]
  
  // 随机选择一个回复
  return replies[Math.floor(Math.random() * replies.length)]
}

// 处理图片上传
const handleImageUpload = (event) => {
  const file = event.target.files[0]
  if (file) {
    const reader = new FileReader()
    reader.onload = (e) => {
      imagePreview.value = e.target.result
    }
    reader.readAsDataURL(file)
  }
}

// 处理文件上传
const handleFileUpload = (event) => {
  const files = event.target.files
  if (files.length > 0) {
    for (let i = 0; i < files.length; i++) {
      filePreview.value.push({
        name: files[i].name,
        size: files[i].size,
        type: files[i].type
      })
    }
  }
}

// 移除图片预览
const removeImagePreview = () => {
  imagePreview.value = ''
  if (imageInput.value) {
    imageInput.value.value = ''
  }
}

// 移除文件预览
const removeFilePreview = (index) => {
  filePreview.value.splice(index, 1)
  if (fileInput.value) {
    fileInput.value.value = ''
  }
}

// 滚动到底部
const scrollToBottom = () => {
  nextTick(() => {
    const chatMessagesEl = document.querySelector('.chat-messages')
    if (chatMessagesEl) {
      chatMessagesEl.scrollTop = chatMessagesEl.scrollHeight
    }
  })
}
</script>

<style scoped>
.ai-chat-page {
  display: flex;
  height: 100vh;
  background-color: #0a0a0f;
  color: #fff;
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
}

.chat-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  position: relative;
  background-color: #111827;
}

.chat-main {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.welcome-section {
  text-align: center;
  max-width: 600px;
}

.welcome-title {
  font-size: 24px;
  font-weight: 500;
  color: #10b981;
  margin-bottom: 20px;
}

.welcome-message {
  font-size: 16px;
  line-height: 1.6;
  color: #d1d5db;
  margin-bottom: 30px;
}

.chat-messages {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.message {
  max-width: 80%;
  padding: 12px 16px;
  border-radius: 8px;
  line-height: 1.6;
}

.message.user {
  align-self: flex-end;
  background-color: #10b981;
  color: white;
  border-bottom-right-radius: 2px;
}

.message.ai {
  align-self: flex-start;
  background-color: #374151;
  color: #d1d5db;
  border-bottom-left-radius: 2px;
}

/* 打字机效果 */
.typing-indicator {
  animation: blink 1s infinite;
  color: #9ca3af;
}

@keyframes blink {
  0%, 50% { opacity: 1; }
  51%, 100% { opacity: 0; }
}

/* 图片预览 */
.message-images {
  margin-top: 8px;
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.message-image {
  max-width: 150px;
  max-height: 150px;
  border-radius: 4px;
  object-fit: cover;
  cursor: pointer;
  transition: transform 0.2s;
}

.message-image:hover {
  transform: scale(1.05);
}

/* 文件预览 */
.message-files {
  margin-top: 8px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.message-file {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 4px 8px;
  background-color: rgba(0, 0, 0, 0.2);
  border-radius: 4px;
  font-size: 12px;
}

.chat-input-area {
  padding: 20px;
  background-color: #111827;
  border-top: 1px solid #374151;
}

.input-container {
  background-color: #374151;
  border-radius: 8px;
  padding: 16px;
}

.message-input {
  background-color: transparent;
  border: none;
  color: #d1d5db;
  resize: none;
  margin-bottom: 12px;
  min-height: 80px;
}

.message-input:focus {
  outline: none;
  box-shadow: 0 0 0 2px rgba(16, 185, 129, 0.3);
}

.message-input::placeholder {
  color: #9ca3af;
}

.input-toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.model-selectors {
  display: flex;
  gap: 12px;
}

.model-selectors .el-select {
  background-color: #1E1E1E;
  border: 1px solid #2D2D2D;
  border-radius: 6px;
  color: #d1d5db;
}

.model-selectors .el-select .el-input__inner {
  background-color: transparent;
  border: none;
  color: #d1d5db;
}

.input-actions {
  display: flex;
  align-items: center;
  gap: 8px;
}

.icon-btn {
  color: #9ca3af;
  padding: 8px;
  transition: all 0.2s;
  border-radius: 4px;
}

.icon-btn:hover {
  color: #d1d5db;
  background-color: rgba(255, 255, 255, 0.1);
}

.icon-btn.active {
  color: #10b981;
  background-color: rgba(16, 185, 129, 0.2);
}

.send-btn {
  background-color: #10b981;
  border-color: #10b981;
  transition: background-color 0.2s;
  padding: 8px;
}

.send-btn:hover {
  background-color: #059669;
  border-color: #059669;
}

/* 上传预览 */
.upload-preview {
  margin-top: 12px;
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  padding: 12px;
  background-color: rgba(0, 0, 0, 0.2);
  border-radius: 6px;
}

.image-preview-container {
  position: relative;
}

.image-preview {
  width: 100px;
  height: 100px;
  object-fit: cover;
  border-radius: 4px;
  border: 1px solid rgba(255, 255, 255, 0.2);
}

.file-preview-container {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.file-preview-item {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 6px 12px;
  background-color: rgba(0, 0, 0, 0.3);
  border-radius: 4px;
  font-size: 13px;
}

.remove-preview-btn,
.remove-file-btn {
  color: #ef4444 !important;
  padding: 2px 6px !important;
  font-size: 12px !important;
}

.remove-preview-btn:hover,
.remove-file-btn:hover {
  background-color: rgba(239, 68, 68, 0.2) !important;
}

.chat-watermark {
  position: absolute;
  bottom: 10px;
  right: 20px;
  color: #6b7280;
  font-size: 14px;
}

.watermark-content {
  display: flex;
  align-items: center;
  gap: 8px;
}

.watermark-icon {
  width: 32px;
  height: 32px;
  background-color: #10b981;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  font-size: 16px;
}

/* 滚动条样式 */
.chat-messages::-webkit-scrollbar {
  width: 6px;
}

.chat-messages::-webkit-scrollbar-track {
  background: #1f2937;
  border-radius: 3px;
}

.chat-messages::-webkit-scrollbar-thumb {
  background: #4b5563;
  border-radius: 3px;
}

.chat-messages::-webkit-scrollbar-thumb:hover {
  background: #6b7280;
}
</style>