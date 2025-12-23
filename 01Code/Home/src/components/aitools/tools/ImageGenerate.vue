<template>
  <div class="image-generate-tool">
    <!-- 选项卡切换 -->
    <div class="mb-6">
      <div class="border-b border-gray-200">
        <nav class="-mb-px flex space-x-8">
          <button
            v-for="tab in imageRelatedTabs"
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
      <div class="mt-4 flex flex-wrap gap-2" v-if="activeTab === 'ai-image-editing'">
        <button
          v-for="subTool in aiImageEditingTools"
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
      
      <div class="mt-4 flex flex-wrap gap-2" v-if="activeTab === 'ecommerce-operations'">
        <button
          v-for="subTool in ecommerceTools"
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
      <div v-if="activeTab === 'basic'">
        <!-- 基础图片生成界面 -->
        <div class="mb-4">
          <textarea
            v-model="prompt"
            class="w-full h-32 p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
            placeholder="描述您想要生成的图片..."
          ></textarea>
        </div>
        
        <!-- 参数设置 -->
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-6">
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-2">图片质量</label>
            <select v-model="quality" class="w-full p-2 border border-gray-300 rounded">
              <option value="1k">1K</option>
              <option value="2k">2K</option>
              <option value="4k">4K</option>
            </select>
          </div>
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-2">比例</label>
            <select v-model="aspectRatio" class="w-full p-2 border border-gray-300 rounded">
              <option value="1:1">1:1</option>
              <option value="3:4">3:4</option>
              <option value="4:3">4:3</option>
              <option value="9:16">9:16</option>
              <option value="16:9">16:9</option>
            </select>
          </div>
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-2">生成数量</label>
            <select v-model="generateCount" class="w-full p-2 border border-gray-300 rounded">
              <option value="1">1张</option>
              <option value="2">2张</option>
              <option value="4">4张</option>
              <option value="6">6张</option>
              <option value="9">9张</option>
            </select>
          </div>
        </div>
        
        <button
          @click="handleGenerate"
          class="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
        >
          生成图片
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

const props = defineProps({
  toolId: {
    type: String,
    default: 'image-generate'
  },
  toolName: {
    type: String,
    default: ''
  },
  toolDescription: {
    type: String,
    default: ''
  }
})

const emit = defineEmits(['generate', 'tab-change', 'subtool-change'])

// 数据
const prompt = ref('')
const activeTab = ref('basic')
const selectedSubToolId = ref('')
const quality = ref('2k')
const aspectRatio = ref('1:1')
const generateCount = ref(1)

// 定义图片生成相关的选项卡
const imageRelatedTabs = [
  { id: 'basic', name: '基础生成' },
  { id: 'ai-image-editing', name: 'AI修图' },
  { id: 'ecommerce-operations', name: '电商运营' }
]

// AI修图工具
const aiImageEditingTools = [
  { id: 'inpainting', name: '局部重绘' },
  { id: 'hdr-enhance', name: '高清修复' },
  { id: 'image-expand', name: '智能扩图' },
  { id: 'image-matting', name: '智能抠图' }
]

// 电商运营工具
const ecommerceTools = [
  { id: 'logo-design', name: 'logo设计' },
  { id: 'poster-design', name: '海报设计' },
  { id: 'one-click-dressing', name: '一键换装' },
  { id: 'one-click-background', name: '一键换背景' },
  { id: 'product-handshot', name: '手持商品图' },
  { id: 'photo-talking', name: '照片说话' }
]

// 获取当前选中的子工具名称
const currentSubToolName = computed(() => {
  if (selectedSubToolId.value) {
    const allTools = [...aiImageEditingTools, ...ecommerceTools]
    const tool = allTools.find(t => t.id === selectedSubToolId.value)
    return tool ? tool.name : ''
  }
  return ''
})

// 根据工具ID自动选择对应的选项卡和子工具
const selectToolByRoute = (toolId) => {
  if (aiImageEditingTools.some(t => t.id === toolId)) {
    activeTab.value = 'ai-image-editing'
    selectedSubToolId.value = toolId
  } else if (ecommerceTools.some(t => t.id === toolId)) {
    activeTab.value = 'ecommerce-operations'
    selectedSubToolId.value = toolId
  } else if (toolId === 'image-generate') {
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
  return currentSubToolName.value || '图片生成'
}

// 生成图片
const handleGenerate = () => {
  if (!prompt.value.trim()) return
  
  const data = {
    prompt: prompt.value,
    tool: selectedSubToolId.value || 'image-generate',
    toolName: currentSubToolName.value || '图片生成',
    quality: quality.value,
    aspectRatio: aspectRatio.value,
    generateCount: generateCount.value
  }
  
  emit('generate', data)
}

// 初始化
onMounted(() => {
  selectToolByRoute(props.toolId)
})
</script>

<style scoped>
.image-generate-tool {
  width: 100%;
}
</style>