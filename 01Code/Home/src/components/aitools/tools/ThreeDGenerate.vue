<template>
  <div class="three-d-generate-tool">
    <!-- 主内容区 -->
    <!-- 注意：标题由父组件ThreeDGenerateView.vue统一管理 -->
    <div class="bg-white rounded-lg shadow">
      <!-- 模式切换 -->
      <div class="p-6 border-b border-gray-200">
        <div class="flex items-center justify-between mb-6">
          <div class="flex items-center space-x-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">选择模型</label>
              <select v-model="selectedModel" class="w-48 p-2 border border-gray-300 rounded-lg">
                <option value="shap-e">Shap-E</option>
                <option value="dreamfusion">DreamFusion</option>
                <option value="point-e">Point-E</option>
                <option value="magic3d">Magic3D</option>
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
            v-for="mode in threeDModes"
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
            <!-- 图生3D的参考图上传 -->
            <div v-if="selectedMode === 'img2three'" class="mb-6">
              <label class="block text-sm font-medium text-gray-700 mb-3">参考图片</label>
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
                  <p class="text-xs text-gray-400">支持JPG、PNG格式，单张图片或多张视图（正视图、后视图、左视图、右视图）</p>
                </div>
                
                <!-- 视图类型选择 -->
                <div v-if="uploadedImages.length > 0" class="mt-4">
                  <label class="block text-xs text-gray-600 mb-2">指定视图类型</label>
                  <div class="grid grid-cols-4 gap-2">
                    <div
                      v-for="(image, index) in uploadedImages"
                      :key="index"
                      class="relative group"
                    >
                      <img :src="image.url" :alt="image.name" class="w-full h-24 object-cover rounded">
                      
                      <!-- 视图类型选择 -->
                      <div class="mt-1">
                        <select 
                          v-model="image.viewType"
                          class="w-full text-xs p-1 border border-gray-300 rounded"
                          @change="updateViewType(index, $event.target.value)"
                        >
                          <option value="">请选择视图</option>
                          <option value="front">正视图</option>
                          <option value="back">后视图</option>
                          <option value="left">左视图</option>
                          <option value="right">右视图</option>
                          <option value="top">顶视图</option>
                          <option value="bottom">底视图</option>
                        </select>
                      </div>
                      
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
                placeholder="描述您想要生成的3D模型或场景..."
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
            
            <!-- 参数设置 -->
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4 mb-4">
              <!-- 模型面数 -->
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">模型面数</label>
                <select v-model="faceCount" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="1.5m">1.5M（高细节）</option>
                  <option value="1m">1M（中等细节）</option>
                  <option value="500k">500K（标准细节）</option>
                  <option value="50k">50K（低细节）</option>
                </select>
              </div>
              
              <!-- 文生3D的风格 -->
              <div v-if="selectedMode === 'text2three'">
                <label class="block text-sm font-medium text-gray-700 mb-2">风格</label>
                <select v-model="style" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="realistic">写实风格</option>
                  <option value="cartoon">卡通风格</option>
                  <option value="lowpoly">低多边形</option>
                  <option value="scifi">科幻风格</option>
                  <option value="fantasy">奇幻风格</option>
                  <option value="anime">动漫风格</option>
                  <option value="clay">粘土风格</option>
                </select>
              </div>
              
              <!-- 模型格式 -->
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">模型格式</label>
                <select v-model="modelFormat" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="glb">GLB（推荐）</option>
                  <option value="obj">OBJ</option>
                  <option value="fbx">FBX</option>
                  <option value="stl">STL</option>
                  <option value="ply">PLY</option>
                </select>
              </div>
            </div>
            
            <!-- 包含材质纹理 -->
            <div class="flex items-center mb-6">
              <input
                type="checkbox"
                v-model="includeTextures"
                id="includeTextures"
                class="h-4 w-4 text-blue-600 border-gray-300 rounded"
              />
              <label for="includeTextures" class="ml-2 block text-sm text-gray-700">
                包含材质纹理
              </label>
            </div>
          </div>
          
          <!-- 右侧生成按钮区域 -->
          <div class="flex flex-col justify-between">
            <div>
              <!-- 生成提示 -->
              <div class="bg-blue-50 border border-blue-200 rounded-lg p-4 mb-6">
                <h4 class="font-medium text-blue-800 mb-2">生成提示</h4>
                <ul class="text-sm text-blue-700 space-y-1">
                  <li>• 描述越详细，生成效果越好</li>
                  <li v-if="selectedMode === 'img2three'">• 图生3D时，提供多个视图角度效果更佳</li>
                  <li v-if="selectedMode === 'text2three'">• 可描述材质、光照、环境等细节</li>
                  <li>• 高面数模型渲染时间较长</li>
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
              <p>3D模型生成时间较长，请耐心等待</p>
              <p class="text-xs mt-1">生成任务将提交到队列，参数不会清空</p>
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
              placeholder="向AI助手提问，获取3D模型创作灵感建议..."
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
              <span class="text-gray-600">模型面数</span>
              <span class="font-medium">{{ costDetails.faceCount }} 算力</span>
            </div>
            <div class="flex justify-between">
              <span class="text-gray-600">模型格式</span>
              <span class="font-medium">{{ costDetails.format }} 算力</span>
            </div>
            <div v-if="includeTextures" class="flex justify-between">
              <span class="text-gray-600">材质纹理</span>
              <span class="font-medium">{{ costDetails.textures }} 算力</span>
            </div>
            <div v-if="selectedMode === 'img2three'" class="flex justify-between">
              <span class="text-gray-600">参考图片</span>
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
import { ref, computed, watch } from 'vue'

const props = defineProps({
  toolId: {
    type: String,
    default: '3d-generate'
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

const emit = defineEmits(['generate'])

// 数据
const prompt = ref('')
const selectedMode = ref('text2three')
const selectedModel = ref('shap-e')
const selectedVersion = ref('v1')
const faceCount = ref('500k')
const style = ref('realistic')
const modelFormat = ref('glb')
const includeTextures = ref(true)
const isGenerating = ref(false)
const showInspirationGuide = ref(false)
const showCostDetail = ref(false)
const aiChatMessage = ref('')
const activeUploadMethod = ref('local')
const uploadedImages = ref([])

// 3D模式
const threeDModes = [
  { id: 'text2three', name: '文生3D' },
  { id: 'img2three', name: '图生3D' }
]

// 上传选项
const uploadOptions = [
  { id: 'local', name: '本地上传' },
  { id: 'history-creations', name: '历史创作' },
  { id: 'history-uploads', name: '历史上传' }
]

// 推荐提示词
const recommendedPrompts = ref([
  '未来主义机器人，金属质感，蓝色发光线条',
  '卡通风格的小猫，圆润可爱，大眼睛',
  '中世纪城堡，石质建筑，塔楼尖顶',
  '科幻太空飞船，流线型设计，推进器火焰',
  '奇幻龙模型，翅膀展开，鳞片细节'
])

// 算力消耗明细
const costDetails = computed(() => {
  const faceCountMap = {
    '1.5m': 40,
    '1m': 30,
    '500k': 20,
    '50k': 10
  }
  
  const formatMap = {
    'glb': 10,
    'obj': 5,
    'fbx': 15,
    'stl': 5,
    'ply': 8
  }
  
  const baseCost = {
    model: selectedModel.value === 'shap-e' ? 25 : selectedModel.value === 'magic3d' ? 40 : 30,
    faceCount: faceCountMap[faceCount.value] || 20,
    format: formatMap[modelFormat.value] || 10,
    textures: includeTextures.value ? 15 : 0,
    reference: selectedMode.value === 'img2three' ? 20 : 0
  }
  
  return baseCost
})

// 计算总算力消耗
const calculatePowerCost = () => {
  const total = Object.values(costDetails.value).reduce((sum, cost) => sum + cost, 0)
  return total
}

// 根据toolId自动设置
watch(() => props.toolId, (newToolId) => {
  console.log('3D工具ID:', newToolId)
}, { immediate: true })

// 刷新推荐提示词
const refreshRecommendations = () => {
  const newPrompts = [
    '低多边形风格的树木，三角形面片组成',
    '写实人物头像，精细的皮肤纹理和毛发',
    '抽象艺术雕塑，有机形态，光滑表面',
    '复古汽车模型，铬合金装饰，轮毂细节',
    '魔法水晶球，透明材质，内部发光效果'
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
  files.slice(0, 6).forEach((file, index) => {
    const reader = new FileReader()
    reader.onload = (e) => {
      uploadedImages.value[index] = {
        url: e.target.result,
        name: file.name,
        file: file,
        viewType: '' // 初始为空，用户需要手动选择
      }
    }
    reader.readAsDataURL(file)
  })
}

// 更新视图类型
const updateViewType = (index, viewType) => {
  if (uploadedImages.value[index]) {
    uploadedImages.value[index].viewType = viewType
  }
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
      '建议您描述模型的材质特性，如"金属质感"、"玻璃透明"、"布料柔软"等。',
      '可以添加光照和环境描述，如"阳光照射下的反光"、"室内灯光环境"等。',
      '考虑添加比例和尺寸信息，如"真实尺寸"、"微型模型"等。',
      '描述模型的用途场景可以帮助生成更合适的模型，如"游戏角色"、"建筑展示"、"3D打印"等。'
    ]
    const randomResponse = responses[Math.floor(Math.random() * responses.length)]
    
    console.log('AI回复:', randomResponse)
    aiChatMessage.value = ''
    showInspirationGuide.value = false
    
    // 在实际应用中，这里应该显示AI的回复
    alert('AI建议：' + randomResponse)
  }
}

// 生成3D模型
const handleGenerate = () => {
  if (!prompt.value.trim()) {
    alert('请输入提示词')
    return
  }
  
  if (selectedMode.value === 'img2three' && uploadedImages.value.length === 0) {
    alert('请上传参考图片')
    return
  }
  
  // 检查是否所有图片都指定了视图类型（如果是多张图片）
  if (selectedMode.value === 'img2three' && uploadedImages.value.length > 1) {
    const unspecifiedViews = uploadedImages.value.filter(img => !img.viewType)
    if (unspecifiedViews.length > 0) {
      alert('请为所有图片指定视图类型（正视图、后视图等）')
      return
    }
  }
  
  isGenerating.value = true
  
  const data = {
    prompt: prompt.value,
    tool: '3d-generate',
    toolName: props.toolName || '3D生成',
    mode: selectedMode.value,
    model: selectedModel.value,
    version: selectedVersion.value,
    faceCount: faceCount.value,
    style: selectedMode.value === 'text2three' ? style.value : undefined,
    modelFormat: modelFormat.value,
    includeTextures: includeTextures.value,
    uploadedImages: uploadedImages.value,
    powerCost: calculatePowerCost()
  }
  
  // 模拟生成过程
  setTimeout(() => {
    isGenerating.value = false
    emit('generate', data)
    console.log('3D生成参数:', data)
  }, 4000)
}
</script>

<style scoped>
.three-d-generate-tool {
  width: 100%;
}
</style>