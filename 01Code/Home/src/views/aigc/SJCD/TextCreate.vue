<template>
  <div class="fashion-page">
    <Sidebar />
    <div class="main-content">
      <StepHeader subject="视觉传达" step="文本创作" />
      
      <!-- 文本创作面板 -->
      <div class="copy-panel">
        <!-- 面板标题 -->
        <div class="panel-title">
          <i class="el-icon-pen"></i>
          <h3>智能文本创作</h3>
        </div>
        
        <el-form label-width="100px" class="copy-form">
          <el-form-item label="文本风格">
            <el-select 
              v-model="copyStyle" 
              placeholder="选择文本风格"
              clearable
              size="large"
              class="form-control"
            >
              <el-option label="文艺风" value="literary"></el-option>
              <el-option label="潮流风" value="trendy"></el-option>
              <el-option label="轻奢风" value="luxury"></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="核心场景">
            <el-input 
              v-model="sellingPoint" 
              placeholder="请输入场景描述（如：国风茶馆、街头潮牌店、高端会所...）"
              clearable
              size="large"
              maxlength="80"
              show-word-limit
              class="form-control"
              prefix-icon="el-icon-location"
            ></el-input>
          </el-form-item>
          
          <el-form-item label="生成文本">
            <el-input 
              type="textarea" 
              v-model="copyContent" 
              :rows="10" 
              readonly 
              placeholder="点击下方按钮生成文本内容"
              class="result-area"
            >
              <template #append>
                <el-button 
                  type="text" 
                  icon="el-icon-copy-document"
                  @click="copyToClipboard"
                  :disabled="!copyContent"
                  class="copy-btn"
                >
                  复制文本
                </el-button>
              </template>
            </el-input>
          </el-form-item>
        </el-form>
        
        <!-- 生成按钮 -->
        <el-button 
          type="success" 
          @click="generateCopy"
          size="large"
          class="generate-btn"
          :loading="isGenerating"
          icon="el-icon-refresh-right"
        >
          生成文本
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const copyStyle = ref('')
const sellingPoint = ref('')
const copyContent = ref('')
const isGenerating = ref(false)

// 生成文本
const generateCopy = () => {
  if (!copyStyle.value) {
    ElMessage.warning('请先选择文本风格')
    return
  }
  
  isGenerating.value = true
  
  // 模拟生成延迟
  setTimeout(() => {
    const styleText = copyStyle.value === 'literary' ? '文艺国风' 
                    : copyStyle.value === 'trendy' ? '潮流新宠' 
                    : '轻奢质感';
    
    copyContent.value = `【${styleText}】\n${sellingPoint.value || '国风盘扣+透气棉麻打造的空间'}，兼具设计感与舒适度，每一处细节都彰显独特品味，是视觉传达的金牌选择~`
    
    isGenerating.value = false
    ElMessage.success('文本生成成功！')
  }, 800)
}

// 复制到剪贴板
const copyToClipboard = () => {
  if (!copyContent.value) return
  
  navigator.clipboard.writeText(copyContent.value)
    .then(() => {
      ElMessage.success('文本已复制到剪贴板！')
    })
    .catch(() => {
      // 兼容处理
      const textArea = document.createElement('textarea')
      textArea.value = copyContent.value
      document.body.appendChild(textArea)
      textArea.select()
      document.execCommand('copy')
      document.body.removeChild(textArea)
      ElMessage.success('文本已复制到剪贴板！')
    })
}
</script>

<style scoped>
/* 基础布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
}

/* 内容区域 */
.main-content {
  flex: 1;
  padding: 30px;
  overflow-y: auto;
}

/* 文本面板 */
.copy-panel {
  background-color: #282838;
  padding: 30px;
  border-radius: 12px;
  margin-top: 20px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

/* 面板标题 */
.panel-title {
  display: flex;
  align-items: center;
  margin-bottom: 25px;
  padding-bottom: 15px;
  border-bottom: 1px solid #383848;
}

.panel-title i {
  font-size: 20px;
  color: #67c23a;
  margin-right: 10px;
}

.panel-title h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: #e5e5e5;
}

/* 表单样式 */
.copy-form {
  margin-bottom: 25px;
}

.form-control {
  width: 100%;
  margin-bottom: 15px;
}

/* 结果区域 */
.result-area {
  --el-textarea-bg-color: #333344;
  --el-textarea-text-color: #fff;
  --el-textarea-border-color: #444455;
  border-radius: 8px;
}

:deep(.el-textarea__inner) {
  padding: 15px;
  line-height: 1.6;
  font-size: 14px;
}

/* 复制按钮 */
.copy-btn {
  color: #409eff;
  font-size: 13px;
}

/* 生成按钮 */
.generate-btn {
  width: 100%;
  padding: 14px 0;
  font-size: 16px;
  border-radius: 8px;
  background-color: #67c23a;
  border: none;
  transition: all 0.3s;
}

.generate-btn:hover {
  background-color: #52c41a;
  transform: translateY(-2px);
}

/* Element组件适配 */
:deep(.el-form-item__label) {
  color: #e5e5e5 !important;
  font-weight: 500;
  font-size: 14px;
}

:deep(.el-select), :deep(.el-input) {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444455;
  --el-input-hover-border-color: #67c23a;
  border-radius: 8px;
}

:deep(.el-input__prefix) {
  color: #999;
}

:deep(.el-select-dropdown) {
  --el-select-dropdown-bg-color: #282838;
  --el-select-dropdown-text-color: #fff;
  --el-select-dropdown-item-hover-bg-color: #383848;
}

/* 滚动条优化 */
::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}

::-webkit-scrollbar-track {
  background: #282838;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb {
  background: #444;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #555;
}
</style>