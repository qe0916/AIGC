<template>
  <div class="text-generate-tool">
    <!-- 选项卡切换 -->
    <div class="mb-6">
      <div class="border-b border-gray-200">
        <nav class="-mb-px flex space-x-8">
          <button
            v-for="tab in textRelatedTabs"
            :key="tab.id"
            @click="handleTabChange(tab.id)"
            :class="[
              'py-4 px-1 border-b-2 font-medium text-sm',
              activeTab === tab.id
                ? 'border-blue-500 text-blue-600'
                : 'border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300'
            ]"
          >
            {{ tab.name }}
          </button>
        </nav>
      </div>
      
      <!-- 子选项卡（根据主选项卡变化） -->
      <div class="mt-4 flex flex-wrap gap-2" v-if="activeTab === 'education'">
        <button
          v-for="subTool in educationTools"
          :key="subTool.id"
          @click="handleSubToolClick(subTool)"
          :class="[
            'px-4 py-2 rounded-full text-sm font-medium transition-colors',
            selectedSubToolId === subTool.id
              ? 'bg-blue-100 text-blue-700'
              : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
          ]"
        >
          {{ subTool.name }}
        </button>
      </div>
      
      <div class="mt-4 flex flex-wrap gap-2" v-if="activeTab === 'media-copywriting'">
        <button
          v-for="subTool in mediaTools"
          :key="subTool.id"
          @click="handleSubToolClick(subTool)"
          :class="[
            'px-4 py-2 rounded-full text-sm font-medium transition-colors',
            selectedSubToolId === subTool.id
              ? 'bg-blue-100 text-blue-700'
              : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
          ]"
        >
          {{ subTool.name }}
        </button>
      </div>
      
      <div class="mt-4 flex flex-wrap gap-2" v-if="activeTab === 'aesthetic-appreciation'">
        <button
          v-for="subTool in aestheticTools"
          :key="subTool.id"
          @click="handleSubToolClick(subTool)"
          :class="[
            'px-4 py-2 rounded-full text-sm font-medium transition-colors',
            selectedSubToolId === subTool.id
              ? 'bg-blue-100 text-blue-700'
              : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
          ]"
        >
          {{ subTool.name }}
        </button>
      </div>
    </div>
    
    <!-- 工具主界面 -->
    <div class="bg-white rounded-lg shadow p-6">
      <!-- 这里根据不同的工具显示不同的界面 -->
      <div v-if="activeTab === 'basic'">
        <!-- 基础文案生成界面 -->
        <div class="mb-4">
          <textarea
            v-model="prompt"
            class="w-full h-48 p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
            placeholder="请输入您想要生成的文案内容..."
          ></textarea>
        </div>
        <button
          @click="handleGenerate"
          class="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
        >
          生成文案
        </button>
      </div>
      
      <div v-else>
        <!-- 其他工具的特定界面 -->
        <div class="text-center py-12 text-gray-500">
          <p>{{ getToolDescription() }} 功能开发中...</p>
          <p class="text-sm mt-2">当前选中的工具：{{ currentSubToolName }}</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted } from 'vue'

// 定义props接收外部参数
const props = defineProps({
  // 当前选中的工具ID
  toolId: {
    type: String,
    default: 'text-generate'
  },
  // 工具名称
  toolName: {
    type: String,
    default: ''
  },
  // 工具描述
  toolDescription: {
    type: String,
    default: ''
  }
})

// 定义emits
const emit = defineEmits(['generate', 'tab-change', 'subtool-change'])

// 数据
const prompt = ref('')
const activeTab = ref('basic')
const selectedSubToolId = ref('')

// 定义文案生成相关的选项卡
const textRelatedTabs = [
  { id: 'basic', name: '基础文案' },
  { id: 'education', name: '教学辅助' },
  { id: 'media-copywriting', name: '媒体文案' },
  { id: 'aesthetic-appreciation', name: '美育鉴赏' }
]

// 工具数据
const educationTools = [
  { id: 'lesson-plan', name: '教案编写' },
  { id: 'question-generate', name: '智能出题' },
  { id: 'solution-assistant', name: '解题助手' },
  { id: 'reading-assistant', name: '阅读助手' },
  { id: 'code-generate', name: '代码生成' },
  { id: 'ppt-generate', name: 'PPT生成' }
]

const mediaTools = [
  { id: 'xiaohongshu-copy', name: '小红书文案' },
  { id: 'wechat-copy', name: '公众号文案' },
  { id: 'short-video-script', name: '短视频脚本' },
  { id: 'short-video-copy', name: '短视频文案' },
  { id: 'monologue-script', name: '口播脚本' },
  { id: 'monologue-copy', name: '口播文案' },
  { id: 'viral-title', name: '爆款标题' },
  { id: 'product-copy', name: '产品文案' }
]

const aestheticTools = [
  { id: 'literature-appreciation', name: '文学鉴赏' },
  { id: 'painting-appreciation', name: '绘画鉴赏' },
  { id: 'calligraphy-appreciation', name: '书法鉴赏' },
  { id: 'sculpture-appreciation', name: '雕塑鉴赏' },
  { id: 'music-appreciation', name: '音乐鉴赏' },
  { id: 'film-appreciation', name: '影像鉴赏' },
  { id: 'graphic-design-appreciation', name: '平面设计鉴赏' },
  { id: 'product-design-appreciation', name: '产品设计鉴赏' },
  { id: 'space-design-appreciation', name: '空间设计鉴赏' },
  { id: 'fashion-design-appreciation', name: '服装设计鉴赏' }
]

// 获取当前选中的子工具名称
const currentSubToolName = computed(() => {
  if (selectedSubToolId.value) {
    const allTools = [...educationTools, ...mediaTools, ...aestheticTools]
    const tool = allTools.find(t => t.id === selectedSubToolId.value)
    return tool ? tool.name : ''
  }
  return ''
})

// 根据工具ID自动选择对应的选项卡和子工具
const selectToolByRoute = (toolId) => {
  // 检查属于哪个分类
  if (educationTools.some(t => t.id === toolId)) {
    activeTab.value = 'education'
    selectedSubToolId.value = toolId
  } else if (mediaTools.some(t => t.id === toolId)) {
    activeTab.value = 'media-copywriting'
    selectedSubToolId.value = toolId
  } else if (aestheticTools.some(t => t.id === toolId)) {
    activeTab.value = 'aesthetic-appreciation'
    selectedSubToolId.value = toolId
  } else if (toolId === 'text-generate') {
    activeTab.value = 'basic'
    selectedSubToolId.value = ''
  }
}

// 监听toolId变化
watch(() => props.toolId, (newToolId) => {
  selectToolByRoute(newToolId)
})

// 切换选项卡
const handleTabChange = (tabId) => {
  activeTab.value = tabId
  selectedSubToolId.value = ''
  emit('tab-change', tabId)
}

// 选择子工具
const handleSubToolClick = (tool) => {
  selectedSubToolId.value = tool.id
  emit('subtool-change', tool)
}

// 获取工具描述
const getToolDescription = () => {
  return currentSubToolName.value || '文案生成'
}

// 生成文本
const handleGenerate = () => {
  if (!prompt.value.trim()) return
  
  const data = {
    prompt: prompt.value,
    tool: selectedSubToolId.value || 'text-generate',
    toolName: currentSubToolName.value || '文案生成'
  }
  
  emit('generate', data)
}

// 初始化
onMounted(() => {
  selectToolByRoute(props.toolId)
})
</script>
