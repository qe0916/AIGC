<template>
  <div class="fashion-page">
    <Sidebar />
    <div class="main-content">
      <StepHeader subject="服装设计" step="营销文案" />
      <div class="copy-panel">
        <el-form label-width="80px"> <!-- 加label宽度，布局更整齐 -->
          <el-form-item label="文案风格">
            <el-select v-model="copyStyle" placeholder="选择文案风格">
              <el-option label="文艺风" value="literary"></el-option>
              <el-option label="潮流风" value="trendy"></el-option>
              <el-option label="轻奢风" value="luxury"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="核心卖点">
            <el-input v-model="sellingPoint" placeholder="输入卖点（如：国风盘扣、透气棉麻）"></el-input>
          </el-form-item>
          <el-form-item label="生成文案">
            <el-input 
              type="textarea" 
              v-model="copyContent" 
              :rows="8" 
              readonly 
              placeholder="点击生成后显示"
            ></el-input>
          </el-form-item>
        </el-form>
        <el-button type="success" @click="generateCopy" style="width:100%;margin-top:10px;">生成营销文案</el-button>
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

const generateCopy = () => {
  // 修复：copyStyle是响应式变量，必须加.value！
  const styleText = copyStyle.value === 'literary' ? '文艺国风' 
                  : copyStyle.value === 'trendy' ? '潮流新宠' 
                  : '轻奢质感';
  // 修复：sellingPoint也要加.value
  copyContent.value = `【${styleText}】\n这款服装采用${sellingPoint.value || '国风盘扣+透气棉麻'}，兼具设计感与舒适度，是本季衣橱必备单品~`
}
</script>

<style scoped>
/* 1. 根布局：必加！否则页面空白 */
.fashion-page {
  display: flex;          /* 侧边栏+内容区横向排列 */
  height: 100vh;          /* 占满屏幕高度 */
  background-color: #1e1e2d; /* 深色背景，和其他页面统一 */
  color: #fff;            /* 文字白色，避免看不见 */
}

/* 2. 中间内容区：适配flex布局 */
.main-content {
  flex: 1;                /* 占满剩余宽度 */
  padding: 20px;          /* 内边距，避免内容贴边 */
  overflow-y: auto;       /* 内容超出时滚动 */
}

/* 3. 文案面板样式：补全细节 */
.copy-panel {
  background-color: #282838;
  padding: 20px;
  border-radius: 8px;
  margin-top: 20px;
  color: #fff; /* 面板内文字白色 */
}

/* 4. 适配Element组件样式（深度选择器） */
:deep(.el-form-item__label) {
  color: #fff !important; /* 表单标签白色，避免看不见 */
}
:deep(.el-input), :deep(.el-select) {
  --el-input-bg-color: #333344; /* 输入框/选择框深色背景 */
  --el-input-text-color: #fff;  /* 输入框文字白色 */
  --el-input-border-color: #444;/* 边框灰色，适配深色 */
  width: 100%; /* 输入框占满宽度 */
}
:deep(.el-textarea__inner) {
  background-color: #333344; /* 文本域深色背景 */
  color: #fff; /* 文本域文字白色 */
  border-color: #444;
}
</style>