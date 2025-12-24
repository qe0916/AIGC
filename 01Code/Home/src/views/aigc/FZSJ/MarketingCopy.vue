<template>
  <div class="fashion-page">
    <Sidebar />

    <div class="main-content">
      <StepHeader subject="服装设计" step="营销文案" />

      <el-row :gutter="20" class="core-layout">
        
        <!-- 左侧：控制面板 -->
        <el-col :span="7" class="left-col-container">
          <div class="control-panel-wrapper">
            
            <!-- 1. 上半部分：可滚动设置区 -->
            <div class="scrollable-content">
              
              <!-- 发布平台 -->
              <div class="control-section">
                <h4 class="panel-title">发布平台</h4>
                <div class="platform-grid">
                  <div 
                    v-for="p in platforms" 
                    :key="p.value" 
                    class="platform-card"
                    :class="{ active: form.platform === p.value }"
                    @click="form.platform = p.value"
                  >
                    <el-icon class="p-icon"><component :is="p.icon" /></el-icon>
                    <span class="p-name">{{ p.label }}</span>
                  </div>
                </div>
              </div>

              <!-- 核心信息 -->
              <div class="control-section">
                <h4 class="panel-title">核心卖点</h4>
                <el-input
                  v-model="form.sellingPoints"
                  type="textarea"
                  :rows="3"
                  placeholder="请输入关键词，如：复古盘扣、透气棉麻、显瘦版型..."
                  resize="none"
                />
                <!-- 快捷标签 -->
                <div class="quick-tags">
                  <span class="tag" @click="addTag('透气亲肤')">+ 透气亲肤</span>
                  <span class="tag" @click="addTag('修身显瘦')">+ 修身显瘦</span>
                  <span class="tag" @click="addTag('国潮设计')">+ 国潮设计</span>
                </div>
              </div>

              <!-- 文案风格 -->
              <div class="control-section">
                <h4 class="panel-title">文案风格</h4>
                <div class="style-selector">
                  <span 
                    v-for="s in styles" 
                    :key="s" 
                    class="style-chip"
                    :class="{ active: form.style === s }"
                    @click="form.style = s"
                  >
                    {{ s }}
                  </span>
                </div>
              </div>

              <!-- 其他设置 -->
              <div class="control-section">
                <h4 class="panel-title">高级选项</h4>
                <div class="slider-item">
                  <span class="slider-label">文案长度</span>
                  <el-slider v-model="form.length" :min="1" :max="3" :step="1" :show-tooltip="false" :marks="{1:'短', 2:'中', 3:'长'}" />
                </div>
                <div class="slider-item" style="margin-top: 25px;">
                  <span class="slider-label">Emoji含量</span>
                  <el-switch v-model="form.useEmoji" active-color="#29d997" />
                </div>
              </div>

              <div style="height: 10px;"></div>
            </div>

            <!-- 2. 下半部分：固定底部按钮 -->
            <div class="fixed-footer">
              <el-button class="generate-button" :loading="isGenerating" @click="handleGenerate">
                <el-icon style="margin-right: 6px"><Auto /></el-icon>
                开始生成
              </el-button>
            </div>

          </div>
        </el-col>
        
        <!-- 右侧：文案展示区 -->
        <el-col :span="17" class="right-col-container">
          <div class="display-area">
            <!-- 顶部工具栏 -->
            <div class="display-header">
              <div class="header-left">
                <span class="result-title">生成结果</span>
                <span class="word-count" v-if="resultText">约 {{ resultText.length }} 字</span>
              </div>
              <div class="header-right">
                <el-button size="small" class="action-btn" @click="copyText" v-if="resultText">
                  <el-icon><CopyDocument /></el-icon> 复制
                </el-button>
              </div>
            </div>

            <!-- 内容区域 -->
            <div class="content-viewport">
              <div v-if="resultText" class="result-card">
                <!-- 模拟文案排版 -->
                <div class="text-content" v-html="formattedResult"></div>
              </div>
              
              <!-- 空状态 -->
              <div v-else class="empty-state">
                <el-icon class="empty-icon"><Document /></el-icon>
                <p>配置左侧参数，一键生成爆款文案</p>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
// 修复：将 Auto 替换为 MagicStick
import { MagicStick, CopyDocument, Document, Star, ChatDotRound, Share } from '@element-plus/icons-vue'
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ElMessage } from 'element-plus'

// --- 数据模型 ---
const form = ref({
  platform: 'xhs',
  sellingPoints: '',
  style: '种草风',
  length: 2,
  useEmoji: true
})

const platforms = [
  { label: '小红书', value: 'xhs', icon: 'Star' },
  { label: '朋友圈', value: 'pyq', icon: 'Share' }, // 图标也可以换成 ChatDotRound
  { label: '电商详情', value: 'tb', icon: 'Document' },
]

const styles = ['种草风', '文艺风', '高级感', '幽默风', '极简风']

const isGenerating = ref(false)
const resultText = ref('')

// --- 计算属性 ---
const formattedResult = computed(() => {
  return resultText.value.replace(/\n/g, '<br/>')
})

// --- 方法 ---
const addTag = (tag) => {
  if (form.value.sellingPoints) {
    form.value.sellingPoints += `，${tag}`
  } else {
    form.value.sellingPoints = tag
  }
}

const handleGenerate = () => {
  if (!form.value.sellingPoints) {
    ElMessage.warning('请输入核心卖点')
    return
  }
  
  isGenerating.value = true
  resultText.value = '' 

  setTimeout(() => {
    const demoText = `✨今日OOTD | 谁穿谁好看的新中式穿搭！🎋\n\n家人们！这件衣服真的绝绝子！😭\n\n👉 ${form.value.sellingPoints}，真的太懂我们国风女孩了！\n\n既有东方的温婉，又不失现代的利落。穿上它去逛展、喝茶，回头率满分！💯\n\n版型也是没得说，遮肉显瘦，在这个季节穿刚刚好。喜欢的姐妹赶紧冲！🛒`
    
    resultText.value = demoText
    isGenerating.value = false
  }, 1000)
}

const copyText = () => {
  navigator.clipboard.writeText(resultText.value).then(() => {
    ElMessage.success('复制成功')
  })
}
</script>


<style scoped>
/* 1. 全局布局 (保持统一) */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #0c0c0e;
  color: #fff;
}
.main-content {
  flex: 1;
  padding: 20px;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}
.core-layout {
  flex: 1;
  margin-top: 20px;
  height: calc(100% - 70px);
}
.left-col-container, .right-col-container { height: 100%; }

/* 2. 左侧控制面板 */
.control-panel-wrapper {
  background-color: #1a1a24;
  border-radius: 8px;
  height: 100%;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}
.scrollable-content {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  scrollbar-width: thin;
  scrollbar-color: #3a3a4a #1a1a24;
}
.fixed-footer {
  flex-shrink: 0;
  padding: 20px;
  background-color: #1a1a24;
  border-top: 1px solid #2a2a34;
  z-index: 10;
}
.control-section { margin-bottom: 24px; }
.panel-title { color: #fff; margin: 0 0 12px 0; font-size: 14px; font-weight: 500; }

/* 2.1 平台选择 Grid */
.platform-grid {
  display: flex;
  gap: 10px;
}
.platform-card {
  flex: 1;
  background-color: #101018;
  border: 1px solid #3a3a4a;
  border-radius: 6px;
  padding: 10px 0;
  text-align: center;
  cursor: pointer;
  transition: 0.2s;
  color: #888;
}
.platform-card:hover { border-color: #29d997; color: #fff; }
.platform-card.active { border-color: #29d997; background-color: rgba(41, 217, 151, 0.1); color: #29d997; }
.p-icon { font-size: 18px; margin-bottom: 4px; display: block; margin: 0 auto 4px; }
.p-name { font-size: 12px; }

/* 2.2 风格 Tag 选择 */
.style-selector { display: flex; flex-wrap: wrap; gap: 8px; }
.style-chip {
  padding: 6px 12px;
  background-color: #101018;
  border: 1px solid #3a3a4a;
  border-radius: 20px;
  font-size: 12px;
  color: #aaa;
  cursor: pointer;
  transition: 0.2s;
}
.style-chip:hover { color: #fff; border-color: #666; }
.style-chip.active { background-color: #29d997; color: #000; border-color: #29d997; font-weight: bold; }

/* 2.3 快捷标签 */
.quick-tags { margin-top: 8px; display: flex; flex-wrap: wrap; gap: 8px; }
.tag { font-size: 12px; color: #29d997; cursor: pointer; opacity: 0.8; }
.tag:hover { opacity: 1; text-decoration: underline; }

/* 2.4 滑块与按钮 */
.slider-item { display: flex; align-items: center; justify-content: space-between; gap: 15px; }
.slider-label { font-size: 13px; color: #ccc; }
.generate-button {
  width: 100%;
  height: 42px;
  background: linear-gradient(90deg, #29d997, #42f7b8);
  color: #0c0c0e;
  border: none;
  font-size: 15px;
  font-weight: 700;
  border-radius: 6px;
}
.generate-button:hover { opacity: 0.95; }

/* 3. 右侧展示区 */
.display-area {
  height: 100%;
  background-color: #1a1a24;
  border-radius: 8px;
  display: flex;
  flex-direction: column;
}
.display-header {
  height: 50px;
  border-bottom: 1px solid #2a2a34;
  padding: 0 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.result-title { font-size: 14px; font-weight: 500; margin-right: 10px; }
.word-count { font-size: 12px; color: #666; }
.action-btn { background: transparent; border: 1px solid #3a3a4a; color: #fff; }
.action-btn:hover { border-color: #29d997; color: #29d997; background: transparent; }

.content-viewport {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
  display: flex;
  justify-content: center; /* 内容居中，模拟手机阅读 */
}

/* 结果卡片 */
.result-card {
  width: 100%;
  max-width: 450px; /* 限制宽度，模拟手机 */
  background-color: #101018;
  border: 1px solid #2a2a34;
  border-radius: 8px;
  padding: 25px;
  height: fit-content;
  min-height: 300px;
  line-height: 1.8;
  font-size: 15px;
  color: #e0e0e0;
  white-space: pre-wrap; /* 保留换行 */
}

/* 空状态 */
.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #555;
  height: 100%;
}
.empty-icon { font-size: 48px; margin-bottom: 10px; }

/* 4. Element Plus 样式覆盖 */
:deep(.el-textarea__inner) {
  background-color: #101018;
  border: 1px solid #3a3a4a;
  color: #fff;
  box-shadow: none;
  font-family: inherit;
}
:deep(.el-textarea__inner):focus { border-color: #29d997; }
:deep(.el-slider__bar) { background-color: #29d997; }
:deep(.el-slider__button) { border: 2px solid #29d997; background-color: #1a1a24; }
:deep(.el-switch.is-checked .el-switch__core) { background-color: #29d997; border-color: #29d997; }
</style>
