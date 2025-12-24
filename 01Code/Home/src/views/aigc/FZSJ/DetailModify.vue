<template>
  <div class="fashion-page">
    <Sidebar />

    <div class="main-content">
      <StepHeader subject="服装设计" step="细节修改" />

      <el-row :gutter="20" class="core-layout">
        
        <!-- 左侧：控制面板 -->
        <el-col :span="7" class="left-col-container">
          <div class="control-panel-wrapper">
            
            <!-- 1. 上半部分：可滚动设置区 -->
            <div class="scrollable-content">
              
              <!-- 涂抹工具设置 -->
              <div class="control-section">
                <h4 class="panel-title">涂抹工具</h4>
                <!-- 工具切换 -->
                <div class="tool-switch">
                  <div 
                    class="tool-btn" 
                    :class="{ active: currentTool === 'brush' }"
                    @click="currentTool = 'brush'"
                  >
                    <el-icon><EditPen /></el-icon>
                    <span>画笔</span>
                  </div>
                  <div 
                    class="tool-btn" 
                    :class="{ active: currentTool === 'eraser' }"
                    @click="currentTool = 'eraser'"
                  >
                    <el-icon><Delete /></el-icon>
                    <span>橡皮</span>
                  </div>
                </div>
                <!-- 笔刷大小 -->
                <div class="slider-item">
                  <span class="slider-label">笔刷大小</span>
                  <el-slider v-model="brushSize" :min="1" :max="100" :show-tooltip="false" />
                  <span class="slider-value">{{ brushSize }}</span>
                </div>
              </div>

              <!-- 修改描述 -->
              <div class="control-section">
                <h4 class="panel-title">修改描述</h4>
                <el-input
                  v-model="prompt"
                  type="textarea"
                  :rows="4"
                  placeholder="请涂抹需要修改的区域，并描述修改后的效果（例如：将圆领改为V领，材质改为丝绸）"
                  resize="none"
                />
              </div>

              <!-- 高级设置 -->
              <div class="control-section">
                <h4 class="panel-title">高级设置</h4>
                <div class="slider-item">
                  <span class="slider-label">重绘幅度</span>
                  <el-slider v-model="denoisingStrength" :step="0.05" :max="1" :show-tooltip="false" />
                  <span class="slider-value">{{ denoisingStrength }}</span>
                </div>
                <!-- 保留原来的参数作为快捷标签 (可选) -->
                 <div class="quick-tags">
                   <span class="tag" @click="appendPrompt('V领')">V领</span>
                   <span class="tag" @click="appendPrompt('丝绸')">丝绸</span>
                   <span class="tag" @click="appendPrompt('刺绣')">刺绣</span>
                 </div>
              </div>

              <div style="height: 10px;"></div>
            </div>

            <!-- 2. 下半部分：固定底部按钮 -->
            <div class="fixed-footer">
              <el-button class="generate-button">
                <el-icon style="margin-right: 6px"><MagicStick /></el-icon>
                立即修改
              </el-button>
            </div>

          </div>
        </el-col>
        
        <!-- 右侧：画布展示区 -->
        <el-col :span="17" class="right-col-container">
          <div class="canvas-area">
            
            <!-- 画布顶部工具栏 -->
            <div class="canvas-toolbar">
              <div class="toolbar-left">
                <span class="toolbar-title">当前画布: 1024x1024</span>
              </div>
              <div class="toolbar-right">
                <el-tooltip content="撤销" placement="top">
                   <div class="icon-btn"><el-icon><RefreshLeft /></el-icon></div>
                </el-tooltip>
                <el-tooltip content="重做" placement="top">
                   <div class="icon-btn"><el-icon><RefreshRight /></el-icon></div>
                </el-tooltip>
                <div class="divider"></div>
                <el-tooltip content="清除遮罩" placement="top">
                   <div class="icon-btn" @click="clearMask"><el-icon><Delete /></el-icon></div>
                </el-tooltip>
              </div>
            </div>

            <!-- 画布容器 -->
            <div class="canvas-viewport">
              <div class="canvas-wrapper">
                <!-- 底图 -->
                <img src="https://picsum.photos/600/800" class="base-image" alt="设计图" />
                <!-- 模拟遮罩层 (半透明黑 + 笔触) -->
                <div class="mask-layer" v-if="showMaskHint">
                    <div class="mask-stroke"></div>
                </div>
              </div>
            </div>

          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { EditPen, Delete, MagicStick, RefreshLeft, RefreshRight } from '@element-plus/icons-vue'
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'

// 左侧数据
const currentTool = ref('brush')
const brushSize = ref(30)
const prompt = ref('')
const denoisingStrength = ref(0.75)
const showMaskHint = ref(true)

// 方法
const appendPrompt = (text) => {
  prompt.value += (prompt.value ? '，' : '') + text
}

const clearMask = () => {
    // 实际逻辑中清除Canvas遮罩
    console.log('Mask cleared')
}
</script>

<style scoped>
/* 1. 布局框架 (复用之前的稳健布局) */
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
.left-col-container, .right-col-container {
  height: 100%;
}

/* 2. 左侧控制面板 (上滚下固) */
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

/* 面板组件样式 */
.control-section { margin-bottom: 24px; }
.panel-title { color: #fff; margin: 0 0 12px 0; font-size: 14px; font-weight: 500; }

/* 2.1 工具切换按钮 */
.tool-switch {
    display: flex;
    background-color: #101018;
    padding: 4px;
    border-radius: 6px;
    margin-bottom: 15px;
    border: 1px solid #3a3a4a;
}
.tool-btn {
    flex: 1;
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 6px;
    height: 32px;
    border-radius: 4px;
    font-size: 13px;
    cursor: pointer;
    color: #888;
    transition: all 0.2s;
}
.tool-btn.active {
    background-color: #282838;
    color: #29d997;
    font-weight: 500;
}
.tool-btn:hover:not(.active) { color: #fff; }

/* 2.2 滑块 */
.slider-item { display: flex; align-items: center; gap: 12px; margin-bottom: 8px; }
.slider-label { flex-shrink: 0; width: 60px; font-size: 13px; color: #ccc; }
.slider-value { width: 30px; text-align: right; font-size: 13px; color: #fff; }

/* 2.3 快捷标签 */
.quick-tags { display: flex; gap: 8px; flex-wrap: wrap; margin-top: 10px; }
.tag {
    font-size: 12px;
    background-color: #282838;
    padding: 4px 10px;
    border-radius: 12px;
    color: #aaa;
    cursor: pointer;
    border: 1px solid transparent;
    transition: 0.2s;
}
.tag:hover { border-color: #29d997; color: #29d997; }

/* 2.4 生成按钮 */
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
.generate-button:hover { opacity: 0.95; box-shadow: 0 0 10px rgba(41, 217, 151, 0.3); }

/* 3. 右侧画布区域 */
.canvas-area {
    height: 100%;
    background-color: #101018; /* 深色背景 */
    border-radius: 8px;
    display: flex;
    flex-direction: column;
    overflow: hidden;
    border: 1px solid #2a2a34;
}

/* 3.1 画布工具栏 */
.canvas-toolbar {
    height: 48px;
    background-color: #1a1a24;
    border-bottom: 1px solid #2a2a34;
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 0 15px;
}
.toolbar-title { font-size: 12px; color: #666; }
.toolbar-right { display: flex; align-items: center; gap: 5px; }
.icon-btn {
    width: 30px;
    height: 30px;
    display: flex;
    align-items: center;
    justify-content: center;
    border-radius: 4px;
    cursor: pointer;
    color: #aaa;
    transition: 0.2s;
}
.icon-btn:hover { background-color: #282838; color: #fff; }
.divider { width: 1px; height: 16px; background-color: #3a3a4a; margin: 0 8px; }

/* 3.2 画布可视区 */
.canvas-viewport {
    flex: 1;
    display: flex;
    align-items: center;
    justify-content: center;
    overflow: auto;
    /* 透明网格背景，模拟PS效果 */
    background-image: 
      linear-gradient(45deg, #15151e 25%, transparent 25%), 
      linear-gradient(-45deg, #15151e 25%, transparent 25%), 
      linear-gradient(45deg, transparent 75%, #15151e 75%), 
      linear-gradient(-45deg, transparent 75%, #15151e 75%);
    background-size: 20px 20px;
    background-position: 0 0, 0 10px, 10px -10px, -10px 0px;
}

.canvas-wrapper {
    position: relative;
    box-shadow: 0 0 20px rgba(0,0,0,0.5);
    /* 限制图片最大显示尺寸 */
    max-width: 90%;
    max-height: 90%;
}
.base-image {
    display: block;
    max-width: 100%;
    max-height: 100%;
}

/* 模拟遮罩效果 */
.mask-layer {
    position: absolute;
    top: 0; left: 0; right: 0; bottom: 0;
    pointer-events: none;
}
.mask-stroke {
    position: absolute;
    top: 30%; left: 30%;
    width: 100px; height: 100px;
    background: rgba(41, 217, 151, 0.3); /* 绿色半透明遮罩 */
    filter: blur(20px);
    border-radius: 50%;
}

/* 4. Element Plus 样式覆盖 */
:deep(.el-textarea__inner) {
  background-color: #101018;
  border: 1px solid #3a3a4a;
  color: #fff;
  box-shadow: none;
}
:deep(.el-slider__bar) { background-color: #29d997; }
:deep(.el-slider__button) { border: 2px solid #29d997; background-color: #1a1a24; }
:deep(.el-slider__runway) { background-color: #4a4a5a; }
</style>
