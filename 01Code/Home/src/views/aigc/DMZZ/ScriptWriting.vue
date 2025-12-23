<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="动漫制作" step="剧本创作" />
      
      <div class="copy-panel">
        <el-form 
          label-width="100px" 
          :model="formData"
          class="script-form"
        >
          <!-- 剧本风格选择 -->
          <el-form-item label="剧本风格" prop="copyStyle">
            <el-select 
              v-model="formData.copyStyle" 
              placeholder="选择剧本风格"
              class="full-width-control"
              clearable
              @change="clearScriptContent"
            >
              <el-option label="经典复古" value="classic"></el-option>
              <el-option label="现代都市" value="modern"></el-option>
              <el-option label="科幻未来" value="sci-fi"></el-option>
              <el-option label="奇幻冒险" value="fantasy"></el-option>
              <el-option label="治愈温馨" value="healing"></el-option>
              <el-option label="悬疑推理" value="mystery"></el-option>
            </el-select>
          </el-form-item>
          
          <!-- 核心场景 -->
          <el-form-item label="核心场景" prop="sellingPoint">
            <el-input 
              v-model="formData.sellingPoint" 
              placeholder="例如：未来都市的霓虹街道、魔法森林中的古老城堡、校园天台的黄昏..."
              class="full-width-control"
              @input="handleInputChange"
            ></el-input>
          </el-form-item>
          
          <!-- 剧本长度选择 -->
          <el-form-item label="剧本长度">
            <el-radio-group v-model="formData.scriptLength" class="length-radio-group">
              <el-radio label="short">短篇 (100-200字)</el-radio>
              <el-radio label="medium">中篇 (300-500字)</el-radio>
              <el-radio label="long">长篇 (800-1000字)</el-radio>
            </el-radio-group>
          </el-form-item>
          
          <!-- 角色设定 -->
          <el-form-item label="角色设定">
            <el-input 
              v-model="formData.characterSetting" 
              placeholder="例如：主角是17岁的高中生，拥有时空穿梭能力；配角是神秘的猫形机器人..."
              type="textarea"
              :rows="3"
              class="full-width-control"
            ></el-input>
          </el-form-item>
          
          <!-- 生成剧本展示 -->
          <el-form-item label="生成剧本">
            <el-input 
              type="textarea" 
              v-model="scriptContent" 
              :rows="12" 
              readonly 
              placeholder="点击生成按钮后，剧本内容将显示在这里..."
              class="script-content-area"
            ></el-input>
            <!-- 字数统计 -->
            <div class="word-count" v-if="scriptContent">
              字数统计：{{ scriptContent.length }} 字
            </div>
          </el-form-item>
        </el-form>
        
        <!-- 操作按钮组 -->
        <div class="button-group">
          <el-button 
            type="success" 
            @click="generateCopy"
            :loading="isGenerating"
            :disabled="!formData.copyStyle || !formData.sellingPoint"
            class="generate-btn"
          >
            <i class="el-icon-edit-outline"></i> 生成剧本
          </el-button>
          
          <el-button 
            type="primary" 
            @click="copyToClipboard"
            :disabled="!scriptContent"
            class="copy-btn"
          >
            <i class="el-icon-copy-document"></i> 复制剧本
          </el-button>
          
          <el-button 
            type="default" 
            @click="clearAll"
            class="clear-btn"
          >
            <i class="el-icon-refresh-left"></i> 清空内容
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

// 表单数据
const formData = reactive({
  copyStyle: '',
  sellingPoint: '',
  scriptLength: 'medium', // 默认中篇
  characterSetting: ''
})

// 响应式变量
const scriptContent = ref('')
const isGenerating = ref(false)

// 清空剧本内容
const clearScriptContent = () => {
  if (scriptContent.value) {
    ElMessageBox.confirm(
      '切换风格会清空已生成的剧本，是否继续？',
      '提示',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    ).then(() => {
      scriptContent.value = ''
    }).catch(() => {
      // 取消操作，恢复之前的风格选择
      // 这里可以根据需要添加逻辑
    })
  }
}

// 输入变化处理
const handleInputChange = () => {
  // 可以添加输入验证逻辑
}

// 生成剧本
const generateCopy = () => {
  isGenerating.value = true
  
  // 风格文本映射
  const styleMap = {
    'classic': '经典复古风格',
    'modern': '现代都市风格',
    'sci-fi': '科幻未来风格',
    'fantasy': '奇幻冒险风格',
    'healing': '治愈温馨风格',
    'mystery': '悬疑推理风格'
  }
  
  // 长度配置
  const lengthConfig = {
    'short': { min: 100, max: 200 },
    'medium': { min: 300, max: 500 },
    'long': { min: 800, max: 1000 }
  }
  
  // 获取当前配置
  const styleText = styleMap[formData.copyStyle] || '未知风格'
  const length = lengthConfig[formData.scriptLength]
  const character = formData.characterSetting || '未指定角色'
  
  // 模拟生成延迟，增强真实感
  setTimeout(() => {
    // 生成不同长度的剧本内容
    const baseContent = `【${styleText}】
场景：${formData.sellingPoint}
角色设定：${character}

`
    
    // 根据长度生成不同内容
    let content = ''
    if (formData.scriptLength === 'short') {
      content = baseContent + `
在${formData.sellingPoint}，主角开启了一段短暂而精彩的冒险。${character}，面对突如其来的挑战，展现出了非凡的勇气和智慧。故事在高潮处戛然而止，留下无限的想象空间。
`
    } else if (formData.scriptLength === 'medium') {
      content = baseContent + `
夜幕降临，${formData.sellingPoint}笼罩在神秘的氛围中。${character}，踏上了寻找真相的旅程。途中遇到了形形色色的人物，经历了数次危机与转机。
随着剧情的推进，隐藏在表象下的秘密逐渐浮出水面，主角必须做出艰难的选择，决定自己和同伴的命运。
最终，在一场惊心动魄的对决后，主角找到了属于自己的答案，故事也迎来了圆满的结局。
`
    } else {
      content = baseContent + `
第一章：相遇
在${formData.sellingPoint}，命运的齿轮开始转动。${character}，偶然间发现了一个改变命运的秘密。这个发现不仅改变了主角的人生轨迹，也牵扯出一段被遗忘的历史。

第二章：冒险
为了揭开真相，主角踏上了充满未知的冒险之路。途中结识了志同道合的伙伴，也遭遇了强大的敌人。每一次的挑战都让主角成长，也让团队的羁绊更加深厚。

第三章：真相
经过重重考验，主角终于来到了秘密的核心。原来这一切都与一个古老的预言有关，而主角正是预言中关键的一环。面对最终的抉择，主角选择了坚守自己的信念。

第四章：结局
在${formData.sellingPoint}的见证下，主角完成了自己的使命。虽然过程充满艰辛，但最终迎来了和平与希望。故事的结尾，主角站在熟悉的场景中，望向远方，新的冒险正在等待着他。
`
    }
    
    scriptContent.value = content.trim()
    isGenerating.value = false
    ElMessage.success('剧本生成成功！')
  }, 1500)
}

// 复制到剪贴板
const copyToClipboard = () => {
  navigator.clipboard.writeText(scriptContent.value).then(() => {
    ElMessage.success('剧本已复制到剪贴板！')
  }).catch(() => {
    // 降级方案：创建临时文本框复制
    const textarea = document.createElement('textarea')
    textarea.value = scriptContent.value
    document.body.appendChild(textarea)
    textarea.select()
    document.execCommand('copy')
    document.body.removeChild(textarea)
    ElMessage.success('剧本已复制到剪贴板！')
  })
}

// 清空所有内容
const clearAll = () => {
  ElMessageBox.confirm(
    '确定要清空所有内容吗？',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    formData.copyStyle = ''
    formData.sellingPoint = ''
    formData.scriptLength = 'medium'
    formData.characterSetting = ''
    scriptContent.value = ''
    ElMessage.success('已清空所有内容！')
  })
}
</script>

<style scoped>
/* 整体布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  overflow: hidden;
}

/* 中间内容区 */
.main-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
}

/* 剧本面板样式 */
.copy-panel {
  background-color: #282838;
  padding: 28px;
  border-radius: 12px;
  margin-top: 20px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.2);
}

/* 表单样式 */
.script-form {
  margin-bottom: 24px;
}

.full-width-control {
  width: 100%;
}

/* 长度选择单选框 */
.length-radio-group {
  display: flex;
  gap: 20px;
  flex-wrap: wrap;
  padding: 8px 0;
}

:deep(.el-radio) {
  color: #e0e0e0;
}

/* 剧本内容区域 */
.script-content-area {
  font-family: 'Consolas', 'Monaco', monospace;
  line-height: 1.6;
}

.word-count {
  text-align: right;
  font-size: 12px;
  color: #999;
  margin-top: 8px;
}

/* 按钮组样式 */
.button-group {
  display: flex;
  gap: 12px;
  width: 100%;
}

.generate-btn {
  flex: 2;
  padding: 12px;
  font-size: 16px;
  background: linear-gradient(135deg, #67c23a 0%, #52c41a 100%);
  border: none;
  border-radius: 8px;
  transition: all 0.3s;
}

.generate-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(82, 196, 26, 0.3);
}

.generate-btn:disabled {
  background: #444;
  cursor: not-allowed;
  transform: none;
  box-shadow: none;
}

.copy-btn, .clear-btn {
  flex: 1;
  padding: 12px;
  border-radius: 8px;
  transition: all 0.3s;
}

.copy-btn:hover, .clear-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
}

/* Element组件样式适配 */
:deep(.el-form-item__label) {
  color: #ffffff !important;
  font-weight: 500;
}

:deep(.el-input), :deep(.el-select) {
  --el-input-bg-color: #333344;
  --el-input-text-color: #ffffff;
  --el-input-border-color: #444455;
  --el-input-hover-border-color: #67c23a;
  border-radius: 6px;
}

:deep(.el-textarea__inner) {
  background-color: #333344;
  color: #ffffff;
  border-color: #444455;
  border-radius: 6px;
  line-height: 1.6;
}

:deep(.el-select-dropdown) {
  background-color: #282838;
  border-color: #444;
}

:deep(.el-select-dropdown__item) {
  color: #fff;
}

:deep(.el-select-dropdown__item:hover) {
  background-color: #3a3a4a;
}

/* 滚动条优化 */
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background: #282838;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb {
  background: #555566;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background: #67c23a;
}
</style>