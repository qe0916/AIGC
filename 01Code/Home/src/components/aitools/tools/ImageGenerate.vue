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
      
      <!-- 子选项卡（根据主选项卡变化）- 只在需要时显示 -->
      <div class="mt-4" v-if="activeTab === 'ai-image-editing'">
        <div class="flex flex-wrap gap-2">
          <button
            v-for="subTool in aiImageEditingTools"
            :key="subTool.id"
            @click="handleSubToolClick(subTool)"
            :class="[
              'px-4 py-2 rounded-full text-sm font-medium transition-colors',
              selectedSubToolId === subTool.id
                ? 'bg-blue-100 text-blue-700 border border-blue-200'
                : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
            ]"
          >
            {{ subTool.name }}
          </button>
        </div>
      </div>
      
      <div class="mt-4" v-if="activeTab === 'ecommerce-operations'">
        <div class="flex flex-wrap gap-2">
          <button
            v-for="subTool in ecommerceTools"
            :key="subTool.id"
            @click="handleSubToolClick(subTool)"
            :class="[
              'px-4 py-2 rounded-full text-sm font-medium transition-colors',
              selectedSubToolId === subTool.id
                ? 'bg-blue-100 text-blue-700 border border-blue-200'
                : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
            ]"
          >
            {{ subTool.name }}
          </button>
        </div>
      </div>
    </div>

    <!-- 主内容区 -->
    <div class="bg-white rounded-lg shadow">
      <!-- 模型和模式切换 -->
      <div class="p-6 border-b border-gray-200">
        <div class="flex items-center justify-between mb-4">
          <div class="flex items-center space-x-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">选择模型</label>
              <select v-model="selectedModel" class="w-48 p-2 border border-gray-300 rounded-lg">
                <option value="sd3">Stable Diffusion 3</option>
                <option value="midjourney">Midjourney</option>
                <option value="dalle3">DALL-E 3</option>
                <option value="flux">Flux</option>
              </select>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">模型版本</label>
              <select v-model="selectedVersion" class="w-32 p-2 border border-gray-300 rounded-lg">
                <option value="v1">v1.0</option>
                <option value="v2">v2.0</option>
                <option value="v3">v3.0</option>
              </select>
            </div>
          </div>
          <div class="text-right">
            <div class="text-sm text-gray-600">预计消耗算力</div>
            <div class="text-lg font-semibold text-blue-600">{{ calculatePowerCost() }} 算力</div>
            <button 
              @click="showCostDetail = !showCostDetail"
              class="text-sm text-blue-500 hover:text-blue-700"
            >
              查看明细
            </button>
          </div>
        </div>
        
        <!-- 模式切换选项卡 -->
        <div class="flex space-x-2 mb-4">
          <button
            v-for="mode in generationModes"
            :key="mode.id"
            @click="selectedMode = mode.id"
            :class="[
              'px-4 py-2 rounded-lg text-sm font-medium transition-colors',
              selectedMode === mode.id
                ? 'bg-blue-600 text-white'
                : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
            ]"
          >
            {{ mode.name }}
          </button>
        </div>
      </div>
      
      <!-- 参数面板 -->
      <div class="p-6">
        <div class="grid grid-cols-1 lg:grid-cols-2 gap-8">
          <!-- 左侧参数面板 -->
          <div>
            <!-- 图生图的参考图上传 -->
            <div v-if="selectedMode === 'img2img'" class="mb-6">
              <label class="block text-sm font-medium text-gray-700 mb-3">参考图</label>
              <div class="flex space-x-2 mb-2">
                <button
                  v-for="uploadOption in uploadOptions"
                  :key="uploadOption.id"
                  @click="activeUploadMethod = uploadOption.id"
                  :class="[
                    'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                    activeUploadMethod === uploadOption.id
                      ? 'bg-blue-100 text-blue-700'
                      : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                  ]"
                >
                  {{ uploadOption.name }}
                </button>
              </div>
              
              <!-- 本地上传 -->
              <div v-if="activeUploadMethod === 'local'" class="border-2 border-dashed border-gray-300 rounded-lg p-6 text-center">
                <input
                  type="file"
                  ref="fileInput"
                  @change="handleImageUpload"
                  accept="image/*"
                  multiple
                  class="hidden"
                />
                <div class="cursor-pointer" @click="$refs.fileInput.click()">
                  <svg class="mx-auto h-12 w-12 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                  </svg>
                  <p class="mt-2 text-sm text-gray-600">点击上传图片</p>
                  <p class="text-xs text-gray-400">支持JPG、PNG格式，最多9张</p>
                </div>
                
                <!-- 已上传图片预览 -->
                <div v-if="uploadedImages.length > 0" class="mt-4">
                  <div class="grid grid-cols-3 gap-2">
                    <div
                      v-for="(image, index) in uploadedImages"
                      :key="index"
                      class="relative group"
                    >
                      <img :src="image.url" :alt="image.name" class="w-full h-24 object-cover rounded">
                      <button
                        @click="removeImage(index)"
                        class="absolute -top-2 -right-2 bg-red-500 text-white rounded-full p-1 opacity-0 group-hover:opacity-100 transition-opacity"
                      >
                        <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
                        </svg>
                      </button>
                    </div>
                  </div>
                </div>
              </div>
              
              <!-- 历史创作 -->
              <div v-if="activeUploadMethod === 'history-creations'" class="border border-gray-300 rounded-lg p-4">
                <div class="text-center text-gray-500 py-8">
                  <p>从历史创作中选择图片</p>
                  <p class="text-sm mt-1">（功能开发中）</p>
                </div>
              </div>
              
              <!-- 历史上传 -->
              <div v-if="activeUploadMethod === 'history-uploads'" class="border border-gray-300 rounded-lg p-4">
                <div class="text-center text-gray-500 py-8">
                  <p>从历史上传中选择图片</p>
                  <p class="text-sm mt-1">（功能开发中）</p>
                </div>
              </div>
            </div>
            
            <!-- 提示词区域 -->
            <div class="mb-6">
              <div class="flex justify-between items-center mb-2">
                <label class="text-sm font-medium text-gray-700">提示词</label>
                <button
                  @click="showInspirationGuide = !showInspirationGuide"
                  class="text-sm text-blue-500 hover:text-blue-700 flex items-center"
                >
                  <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8.228 9c.549-1.165 2.03-2 3.772-2 2.21 0 4 1.343 4 3 0 1.4-1.278 2.575-3.006 2.907-.542.104-.994.54-.994 1.093m0 3h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>
                  </svg>
                  灵感向导
                </button>
              </div>
              <textarea
                v-model="prompt"
                rows="4"
                class="w-full p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
                placeholder="描述您想要生成的图片内容..."
              ></textarea>
              
              <!-- 推荐提示词 -->
              <div class="mt-3">
                <div class="flex justify-between items-center mb-2">
                  <span class="text-sm text-gray-600">推荐提示词</span>
                  <button
                    @click="refreshRecommendations"
                    class="text-sm text-blue-500 hover:text-blue-700 flex items-center"
                  >
                    <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"/>
                    </svg>
                    刷新
                  </button>
                </div>
                <div class="flex flex-wrap gap-2">
                  <button
                    v-for="(recommendation, index) in recommendedPrompts"
                    :key="index"
                    @click="useRecommendation(recommendation)"
                    class="px-3 py-1.5 bg-gray-100 hover:bg-gray-200 text-gray-700 rounded-full text-sm transition-colors"
                  >
                    {{ recommendation }}
                  </button>
                </div>
              </div>
            </div>
            
            <!-- 参考强度（图生图模式） -->
            <div v-if="selectedMode === 'img2img'" class="mb-6">
              <div class="flex justify-between items-center mb-2">
                <label class="text-sm font-medium text-gray-700">参考强度</label>
                <span class="text-sm text-gray-600">{{ referenceStrength }}%</span>
              </div>
              <div class="grid grid-cols-2 gap-4 mb-3">
                <div>
                  <label class="block text-xs text-gray-500 mb-1">提示词参考</label>
                  <input
                    type="range"
                    v-model="promptReference"
                    min="0"
                    max="100"
                    class="w-full"
                  />
                </div>
                <div>
                  <label class="block text-xs text-gray-500 mb-1">图片参考</label>
                  <input
                    type="range"
                    v-model="imageReference"
                    min="0"
                    max="100"
                    class="w-full"
                  />
                </div>
              </div>
            </div>
            
            <!-- 参数设置 -->
            <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">图像质量</label>
                <select v-model="imageQuality" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="1k">1K</option>
                  <option value="2k">2K</option>
                  <option value="4k">4K</option>
                </select>
              </div>
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">尺寸比例</label>
                <select v-model="aspectRatio" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="1:1">1:1</option>
                  <option value="3:4">3:4</option>
                  <option value="4:3">4:3</option>
                  <option value="9:16">9:16</option>
                  <option value="16:9">16:9</option>
                </select>
              </div>
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">生成数量</label>
                <select v-model="generateCount" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="1">1张</option>
                  <option value="2">2张</option>
                  <option value="3">3张</option>
                  <option value="4">4张</option>
                </select>
              </div>
            </div>
          </div>
          
          <!-- 右侧生成按钮区域 -->
          <div class="flex flex-col justify-between">
            <div>
              <!-- 占位区域，可以放一些辅助信息 -->
              <div class="bg-blue-50 border border-blue-200 rounded-lg p-4 mb-6">
                <h4 class="font-medium text-blue-800 mb-2">生成提示</h4>
                <ul class="text-sm text-blue-700 space-y-1">
                  <li>• 描述越详细，生成效果越好</li>
                  <li>• 可以使用逗号分隔多个关键词</li>
                  <li>• 支持中文和英文描述</li>
                </ul>
              </div>
            </div>
            
            <!-- 生成按钮 -->
            <button
              @click="handleGenerate"
              :disabled="isGenerating"
              :class="[
                'w-full px-6 py-4 rounded-lg font-medium transition-colors flex items-center justify-center',
                isGenerating
                  ? 'bg-gray-400 text-white cursor-not-allowed'
                  : 'bg-blue-600 text-white hover:bg-blue-700'
              ]"
            >
              <svg v-if="isGenerating" class="animate-spin -ml-1 mr-3 h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
              </svg>
              {{ isGenerating ? '生成中...' : '立即生成' }}
            </button>
            
            <div class="mt-4 text-sm text-gray-500">
              <p>生成任务将提交到队列，参数不会清空</p>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 灵感向导对话框 -->
    <div v-if="showInspirationGuide" class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <div class="bg-white rounded-lg shadow-xl w-full max-w-2xl mx-4">
        <div class="p-6">
          <div class="flex justify-between items-center mb-4">
            <h3 class="text-lg font-medium text-gray-900">灵感向导</h3>
            <button @click="showInspirationGuide = false" class="text-gray-400 hover:text-gray-500">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
              </svg>
            </button>
          </div>
          <div class="mb-4">
            <textarea
              v-model="aiChatMessage"
              rows="3"
              class="w-full p-3 border border-gray-300 rounded-lg"
              placeholder="向AI助手提问，获取灵感建议..."
            ></textarea>
          </div>
          <div class="flex justify-end space-x-3">
            <button
              @click="showInspirationGuide = false"
              class="px-4 py-2 border border-gray-300 rounded-lg text-gray-700 hover:bg-gray-50"
            >
              取消
            </button>
            <button
              @click="sendAIChatMessage"
              class="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700"
            >
              发送
            </button>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 算力消耗明细对话框 -->
    <div v-if="showCostDetail" class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <div class="bg-white rounded-lg shadow-xl w-full max-w-md mx-4">
        <div class="p-6">
          <div class="flex justify-between items-center mb-4">
            <h3 class="text-lg font-medium text-gray-900">算力消耗明细</h3>
            <button @click="showCostDetail = false" class="text-gray-400 hover:text-gray-500">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
              </svg>
            </button>
          </div>
          <div class="space-y-3">
            <div class="flex justify-between">
              <span class="text-gray-600">模型使用</span>
              <span class="font-medium">{{ costDetails.model }} 算力</span>
            </div>
            <div class="flex justify-between">
              <span class="text-gray-600">图像质量</span>
              <span class="font-medium">{{ costDetails.quality }} 算力</span>
            </div>
            <div class="flex justify-between">
              <span class="text-gray-600">生成数量</span>
              <span class="font-medium">{{ costDetails.count }} 算力</span>
            </div>
            <div v-if="selectedMode === 'img2img'" class="flex justify-between">
              <span class="text-gray-600">图片参考</span>
              <span class="font-medium">{{ costDetails.reference }} 算力</span>
            </div>
            <div class="border-t border-gray-200 pt-3 mt-3">
              <div class="flex justify-between text-lg font-semibold">
                <span>总计</span>
                <span class="text-blue-600">{{ calculatePowerCost() }} 算力</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted } from 'vue'
import { useRouter } from 'vue-router' // 添加路由

const router = useRouter() // 使用路由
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
const selectedModel = ref('sd3')
const selectedVersion = ref('v1')
const selectedMode = ref('text2img')
const imageQuality = ref('2k')
const aspectRatio = ref('1:1')
const generateCount = ref(1)
const isGenerating = ref(false)
const showInspirationGuide = ref(false)
const showCostDetail = ref(false)
const aiChatMessage = ref('')
const promptReference = ref(70)
const imageReference = ref(50)
const activeUploadMethod = ref('local')
const uploadedImages = ref([])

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

// 生成模式
const generationModes = [
  { id: 'text2img', name: '文生图' },
  { id: 'img2img', name: '图生图' }
]

// 上传选项
const uploadOptions = [
  { id: 'local', name: '本地上传' },
  { id: 'history-creations', name: '历史创作' },
  { id: 'history-uploads', name: '历史上传' }
]

// 推荐提示词（实际应从后台获取）
const recommendedPrompts = ref([
  '赛博朋克城市夜景',
  '宁静的山水风景画',
  '未来科技感的室内设计',
  '可爱的卡通动物角色',
  '复古风格的插画海报'
])

// 算力消耗明细
const costDetails = computed(() => {
  const baseCost = {
    model: selectedModel.value === 'sd3' ? 10 : selectedModel.value === 'dalle3' ? 15 : 12,
    quality: imageQuality.value === '1k' ? 5 : imageQuality.value === '2k' ? 10 : 20,
    count: (generateCount.value - 1) * 5,
    reference: selectedMode.value === 'img2img' ? 8 : 0
  }
  return baseCost
})

// 计算总算力消耗
const calculatePowerCost = () => {
  const total = Object.values(costDetails.value).reduce((sum, cost) => sum + cost, 0)
  return total
}

// 参考强度计算（图生图模式）
const referenceStrength = computed(() => {
  if (selectedMode.value === 'img2img') {
    return Math.round((promptReference.value + imageReference.value) / 2)
  }
  return 100
})

// 根据工具ID自动选择对应的选项卡和子工具
const selectToolByRoute = (toolId) => {
  console.log('路由工具ID:', toolId)
  
  // 重置状态
  activeTab.value = 'basic'
  selectedSubToolId.value = ''
  
  // 检查是否为AI修图工具
  const aiTool = aiImageEditingTools.find(t => t.id === toolId)
  if (aiTool) {
    activeTab.value = 'ai-image-editing'
    selectedSubToolId.value = toolId
    return
  }
  
  // 检查是否为电商运营工具
  const ecomTool = ecommerceTools.find(t => t.id === toolId)
  if (ecomTool) {
    activeTab.value = 'ecommerce-operations'
    selectedSubToolId.value = toolId
    return
  }
  
  // 检查是否为图片生成
  if (toolId === 'image-generate') {
    activeTab.value = 'basic'
    selectedSubToolId.value = ''
    return
  }
}

// 切换选项卡
const handleTabChange = (tabId) => {
  console.log('切换选项卡:', tabId)
  
  // 更新本地状态
  activeTab.value = tabId
  selectedSubToolId.value = ''
  
  // 根据不同选项卡进行路由跳转
  switch(tabId) {
    case 'basic':
      // 跳转到基础图片生成
      router.push({
        name: 'ImageGenerate',
        params: { toolId: 'image-generate' },
        query: {
          toolName: '图片生成',
          toolDescription: '文生图、图生图等多种图像创作'
        }
      })
      break
      
    case 'ai-image-editing':
      // 跳转到AI修图的第一个工具
      const firstAITool = aiImageEditingTools[0]
      router.push({
        name: 'ImageGenerate',
        params: { toolId: firstAITool.id },
        query: {
          toolName: firstAITool.name,
          toolDescription: 'AI修图功能'
        }
      })
      break
      
    case 'ecommerce-operations':
      // 跳转到电商运营的第一个工具
      const firstEcomTool = ecommerceTools[0]
      router.push({
        name: 'ImageGenerate',
        params: { toolId: firstEcomTool.id },
        query: {
          toolName: firstEcomTool.name,
          toolDescription: '电商运营功能'
        }
      })
      break
  }
  
  emit('tab-change', tabId)
}

// 选择子工具
const handleSubToolClick = (tool) => {
  console.log('选择子工具:', tool)
  
  // 更新本地状态
  selectedSubToolId.value = tool.id
  
  // 确定主选项卡
  if (aiImageEditingTools.some(t => t.id === tool.id)) {
    activeTab.value = 'ai-image-editing'
  } else if (ecommerceTools.some(t => t.id === tool.id)) {
    activeTab.value = 'ecommerce-operations'
  }
  
  // 跳转到对应的工具页面
  router.push({
    name: 'ImageGenerate',
    params: { toolId: tool.id },
    query: {
      toolName: tool.name,
      toolDescription: `${tool.name}功能`
    }
  })
  
  emit('subtool-change', tool)
}

// 监听toolId变化
watch(() => props.toolId, (newToolId) => {
  console.log('toolId变化:', newToolId)
  selectToolByRoute(newToolId)
}, { immediate: true })

// 刷新推荐提示词
const refreshRecommendations = () => {
  // 模拟从后台获取新的推荐提示词
  const newPrompts = [
    '梦幻星空下的城堡',
    '极简风格的现代家具',
    '中国风水墨画风格',
    '科幻太空站内部',
    '夏日海边的度假场景'
  ]
  recommendedPrompts.value = newPrompts
}

// 使用推荐提示词
const useRecommendation = (text) => {
  prompt.value = text
}

// 处理图片上传
const handleImageUpload = (event) => {
  const files = Array.from(event.target.files)
  files.slice(0, 9).forEach(file => {
    const reader = new FileReader()
    reader.onload = (e) => {
      uploadedImages.value.push({
        url: e.target.result,
        name: file.name,
        file: file
      })
    }
    reader.readAsDataURL(file)
  })
}

// 移除图片
const removeImage = (index) => {
  uploadedImages.value.splice(index, 1)
}

// 发送AI聊天消息
const sendAIChatMessage = () => {
  if (aiChatMessage.value.trim()) {
    // 模拟AI回复
    const responses = [
      '建议您添加更多细节描述，比如光照条件、色彩风格、构图方式等。',
      '可以尝试添加艺术风格关键词，如"印象派"、"超现实主义"、"极简主义"等。',
      '考虑增加环境描述，如"早晨的阳光"、"雨后的街道"、"夜晚的灯光"等。',
      '添加情感元素能让图片更有感染力，如"温馨的"、"神秘的"、"浪漫的"等。'
    ]
    const randomResponse = responses[Math.floor(Math.random() * responses.length)]
    
    // 这里应该调用AI接口，现在用模拟数据
    console.log('AI回复:', randomResponse)
    aiChatMessage.value = ''
    showInspirationGuide.value = false
    
    // 在实际应用中，这里应该显示AI的回复
    alert('AI建议：' + randomResponse)
  }
}

// 生成图片
const handleGenerate = () => {
  if (!prompt.value.trim()) {
    alert('请输入提示词')
    return
  }
  
  if (selectedMode.value === 'img2img' && uploadedImages.value.length === 0) {
    alert('请上传参考图片')
    return
  }
  
  isGenerating.value = true
  
  const data = {
    prompt: prompt.value,
    tool: selectedSubToolId.value || 'image-generate',
    toolName: getToolName(),
    model: selectedModel.value,
    version: selectedVersion.value,
    mode: selectedMode.value,
    quality: imageQuality.value,
    aspectRatio: aspectRatio.value,
    generateCount: generateCount.value,
    referenceStrength: referenceStrength.value,
    uploadedImages: uploadedImages.value,
    powerCost: calculatePowerCost()
  }
  
  // 模拟生成过程
  setTimeout(() => {
    isGenerating.value = false
    emit('generate', data)
    console.log('生成参数:', data)
  }, 2000)
}

// 获取工具名称
const getToolName = () => {
  if (selectedSubToolId.value) {
    const allTools = [...aiImageEditingTools, ...ecommerceTools]
    const tool = allTools.find(t => t.id === selectedSubToolId.value)
    return tool ? tool.name : props.toolName
  }
  return props.toolName || '图片生成'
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

/* 滑动条样式 */
input[type="range"] {
  -webkit-appearance: none;
  width: 100%;
  height: 6px;
  background: #e5e7eb;
  border-radius: 3px;
  outline: none;
}

input[type="range"]::-webkit-slider-thumb {
  -webkit-appearance: none;
  width: 18px;
  height: 18px;
  background: #3b82f6;
  border-radius: 50%;
  cursor: pointer;
}

input[type="range"]::-moz-range-thumb {
  width: 18px;
  height: 18px;
  background: #3b82f6;
  border-radius: 50%;
  cursor: pointer;
  border: none;
}
</style>