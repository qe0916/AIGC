<template>
  <div class="fashion-page">
    <Sidebar />
    <div class="main-content">
      <StepHeader subject="游戏艺术" step="剧情设定" />
      <div class="copy-panel">
        <div class="panel-header">
          <i class="el-icon-s-data"></i>
          <span>剧情设定生成器</span>
        </div>
        <el-form label-width="80px" class="form-content">
          <el-form-item label="剧情类型" class="form-item">
            <el-select 
              v-model="copyStyle" 
              placeholder="选择剧情类型"
              class="select-input"
              :disabled="isGenerating"
            >
              <el-option label="传统" value="traditional"></el-option>
              <el-option label="现代" value="modern"></el-option>
              <el-option label="科幻" value="sci-fi"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="核心场景" class="form-item">
            <el-input 
              v-model="sellingPoint" 
              placeholder="场景描述"
              class="text-input"
              :disabled="isGenerating"
            />
          </el-form-item>
          <el-form-item label="生成剧情" class="form-item">
            <el-input 
              type="textarea" 
              v-model="copyContent" 
              :rows="8" 
              readonly 
              placeholder="点击生成后显示"
              class="result-textarea"
            />
          </el-form-item>
        </el-form>
        <div class="button-group">
          <el-button 
            type="success" 
            @click="generateCopy" 
            :loading="isGenerating"
            class="generate-btn"
            :disabled="!copyStyle || !sellingPoint"
          >
            <i class="el-icon-refresh"></i>
            {{ isGenerating ? '生成中...' : '生成剧情' }}
          </el-button>
          <el-button 
            type="default" 
            @click="resetForm"
            class="reset-btn"
            :disabled="isGenerating"
          >
            <i class="el-icon-refresh-left"></i>
            重置
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref } from 'vue'

const copyStyle = ref('')
const sellingPoint = ref('')
const copyContent = ref('')
const isGenerating = ref(false)

const generateCopy = async () => {
  if (!copyStyle.value || !sellingPoint.value) return
  
  isGenerating.value = true
  // 模拟生成延迟，提升交互体验
  await new Promise(resolve => setTimeout(resolve, 800))
  
  const styleText = copyStyle.value === 'traditional' ? '传统' 
                  : copyStyle.value === 'modern' ? '现代' 
                  : '科幻';
                  
  copyContent.value = `【${styleText}】
这个剧情的核心场景是：${sellingPoint.value}
故事围绕着这个核心场景展开，采用${sellingPoint.value || '科幻的风格'}，讲述了一个关于${sellingPoint.value || '未知的世界'}的故事。`
  
  isGenerating.value = false
}

const resetForm = () => {
  copyStyle.value = ''
  sellingPoint.value = ''
  copyContent.value = ''
}
</script>

<style scoped>
/* 1. 根布局：保留原有颜色体系 */
.fashion-page {
  display: flex;          
  height: 100vh;          
  background-color: #1e1e2d; /* 保留原背景色 */
  color: #fff;            
  font-family: 'Microsoft YaHei', sans-serif;
}

/* 2. 中间内容区：优化布局和间距 */
.main-content {
  flex: 1;                
  padding: 30px;          /* 优化内边距 */
  overflow-y: auto;       
}

/* 3. 文案面板样式：增强视觉层次，保留原配色 */
.copy-panel {
  background-color: #282838; /* 保留原面板背景色 */
  padding: 0; /* 调整为内部分段padding */
  border-radius: 12px; /* 优化圆角 */
  margin-top: 20px;
  color: #fff; 
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3); /* 增加阴影提升层次 */
  border: 1px solid #333; /* 增加边框 */
  transition: all 0.3s ease; /* 过渡效果 */
}

/* 面板悬浮效果 */
.copy-panel:hover {
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.4);
  transform: translateY(-2px);
}

/* 面板头部 */
.panel-header {
  padding: 16px 20px;
  background-color: #2c2c40; /* 略深的同色系 */
  border-bottom: 1px solid #333;
  border-radius: 12px 12px 0 0;
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: 600;
}

/* 表单内容区 */
.form-content {
  padding: 20px;
}

/* 表单项间距优化 */
.form-item {
  margin-bottom: 20px;
}

/* 按钮组布局 */
.button-group {
  display: flex;
  gap: 10px;
  padding: 0 20px 20px;
}

/* 生成按钮样式优化 */
.generate-btn {
  flex: 2;
  height: 46px;
  border-radius: 8px; /* 优化圆角 */
  font-size: 15px;
  font-weight: 500;
  transition: all 0.2s ease;
}

/* 重置按钮样式 */
.reset-btn {
  flex: 1;
  height: 46px;
  border-radius: 8px;
  font-size: 15px;
  transition: all 0.2s ease;
}

/* 按钮hover效果 */
.generate-btn:hover:not(:disabled) {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(67, 181, 129, 0.3);
}

.reset-btn:hover:not(:disabled) {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(156, 163, 175, 0.2);
}

/* 4. 适配Element组件样式（保留原颜色） */
:deep(.el-form-item__label) {
  color: #fff !important; /* 保留原白色 */
  font-size: 14px;
  font-weight: 500;
}

:deep(.el-input), :deep(.el-select) {
  --el-input-bg-color: #333344; /* 保留原输入框背景 */
  --el-input-text-color: #fff;  /* 保留原文字颜色 */
  --el-input-border-color: #444;/* 保留原边框颜色 */
  --el-input-hover-border-color: #666; /* 增加hover边框效果 */
  width: 100%; 
  border-radius: 8px; /* 优化输入框圆角 */
}

/* 输入框内边距优化 */
:deep(.el-input__inner), :deep(.el-select__wrapper) {
  padding: 12px 15px;
  font-size: 14px;
}

:deep(.el-textarea__inner) {
  background-color: #333344; /* 保留原背景 */
  color: #fff; /* 保留原文字颜色 */
  border-color: #444;
  border-radius: 8px; /* 优化圆角 */
  padding: 12px 15px;
  line-height: 1.6; /* 优化行高 */
}

/* 下拉选项样式保留 */
:deep(.el-select-dropdown) {
  background-color: #282838;
  border-color: #444;
}

:deep(.el-select-dropdown__item) {
  color: #fff;
}

:deep(.el-select-dropdown__item:hover) {
  background-color: #333344;
}

/* 加载状态优化 */
:deep(.el-button--loading .el-icon-loading) {
  margin-right: 8px;
}

/* 响应式适配 */
@media (max-width: 768px) {
  .main-content {
    padding: 15px;
  }
  
  .button-group {
    flex-direction: column;
  }
  
  .generate-btn, .reset-btn {
    width: 100%;
  }
}
</style>