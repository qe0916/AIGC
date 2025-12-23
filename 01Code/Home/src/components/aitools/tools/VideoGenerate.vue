<template>
  <div class="video-generate-tool">
    <!-- 主内容区 -->
    <!-- 注意：标题已移除，由父组件VideoGenerateView.vue统一管理 -->
    <div class="bg-white rounded-lg shadow">
      <!-- 模式切换 -->
      <div class="p-6 border-b border-gray-200">
        <div class="flex items-center justify-between mb-6">
          <div class="flex items-center space-x-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">选择模型</label>
              <select v-model="selectedModel" class="w-48 p-2 border border-gray-300 rounded-lg">
                <option value="stable-video">Stable Video Diffusion</option>
                <option value="gen2">Gen-2</option>
                <option value="pika">Pika</option>
                <option value="sora">Sora</option>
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
            v-for="mode in videoModes"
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
            <!-- 图生视频的参考图上传 -->
            <div v-if="selectedMode === 'img2video'" class="mb-6">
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
                  <p class="text-xs text-gray-400">支持JPG、PNG格式，首尾帧可传2张</p>
                </div>
                
                <!-- 已上传图片预览 -->
                <div v-if="uploadedImages.length > 0" class="mt-4">
                  <div class="grid grid-cols-2 gap-2">
                    <div
                      v-for="(image, index) in uploadedImages"
                      :key="index"
                      class="relative group"
                    >
                      <img :src="image.url" :alt="image.name" class="w-full h-32 object-cover rounded">
                      <div class="absolute top-2 left-2 bg-black bg-opacity-50 text-white text-xs px-2 py-1 rounded">
                        {{ index === 0 ? '首帧' : '尾帧' }}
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
                placeholder="描述您想要生成的视频内容..."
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
            
            <!-- 参考强度（图生视频模式） -->
            <div v-if="selectedMode === 'img2video'" class="mb-6">
              <div class="flex justify-between items-center mb-2">
                <label class="text-sm font-medium text-gray-700">提示词参考强度</label>
                <span class="text-sm text-gray-600">{{ promptReference }}%</span>
              </div>
              <input
                type="range"
                v-model="promptReference"
                min="0"
                max="100"
                class="w-full"
              />
            </div>
            
            <!-- 参数设置 -->
            <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
              <!-- 文生视频的尺寸比例 -->
              <div v-if="selectedMode === 'text2video'">
                <label class="block text-sm font-medium text-gray-700 mb-2">尺寸比例</label>
                <select v-model="aspectRatio" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="16:9">16:9</option>
                  <option value="4:3">4:3</option>
                  <option value="1:1">1:1</option>
                  <option value="3:4">3:4</option>
                  <option value="9:16">9:16</option>
                </select>
              </div>
              
              <!-- 图生视频不显示尺寸比例，显示分辨率 -->
              <div v-if="selectedMode === 'img2video'">
                <label class="block text-sm font-medium text-gray-700 mb-2">分辨率</label>
                <select v-model="resolution" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="720p">720p</option>
                  <option value="1080p">1080p</option>
                  <option value="2k">2K</option>
                  <option value="4k">4K</option>
                </select>
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">生成时长</label>
                <select v-model="duration" class="w-full p-2 border border-gray-300 rounded-lg">
                  <option value="5">5秒</option>
                  <option value="10">10秒</option>
                  <option value="15">15秒</option>
                  <option value="30">30秒</option>
                  <option value="60">1分钟</option>
                </select>
              </div>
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
                  <li>• 图生视频时，上传首尾帧效果更佳</li>
                  <li>• 支持动态描述，如：从左向右移动</li>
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
              <p>视频生成时间较长，请耐心等待</p>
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
              placeholder="向AI助手提问，获取视频创作灵感建议..."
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
              <span class="text-gray-600">视频时长</span>
              <span class="font-medium">{{ costDetails.duration }} 算力</span>
            </div>
            <div class="flex justify-between">
              <span class="text-gray-600">分辨率</span>
              <span class="font-medium">{{ costDetails.resolution }} 算力</span>
            </div>
            <div v-if="selectedMode === 'img2video'" class="flex justify-between">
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
    default: 'video-generate'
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
const selectedMode = ref('text2video')
const selectedModel = ref('stable-video')
const selectedVersion = ref('v1')
const resolution = ref('1080p')
const aspectRatio = ref('16:9')
const duration = ref('5')
const isGenerating = ref(false)
const showInspirationGuide = ref(false)
const showCostDetail = ref(false)
const aiChatMessage = ref('')
const promptReference = ref(70)
const activeUploadMethod = ref('local')
const uploadedImages = ref([])

// 视频模式
const videoModes = [
  { id: 'text2video', name: '文生视频' },
  { id: 'img2video', name: '图生视频' }
]

// 上传选项
const uploadOptions = [
  { id: 'local', name: '本地上传' },
  { id: 'history-creations', name: '历史创作' },
  { id: 'history-uploads', name: '历史上传' }
]

// 推荐提示词
const recommendedPrompts = ref([
  '蔚蓝海洋中游动的鱼群，阳光透过水面形成光斑',
  '城市夜景，车流如织，霓虹灯闪烁，延时摄影效果',
  '春日樱花树下，花瓣随风飘落的慢动作场景',
  '科幻太空站内部，机械臂自动操作的未来感场景',
  '森林中晨雾弥漫，阳光透过树叶的丁达尔效应'
])

// 算力消耗明细
const costDetails = computed(() => {
  const baseCost = {
    model: selectedModel.value === 'stable-video' ? 20 : selectedModel.value === 'sora' ? 40 : 30,
    duration: (parseInt(duration.value) / 5) * 15, // 每5秒15算力
    resolution: resolution.value === '720p' ? 10 : resolution.value === '1080p' ? 20 : resolution.value === '2k' ? 30 : 40,
    reference: selectedMode.value === 'img2video' ? 15 : 0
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
  console.log('视频工具ID:', newToolId)
}, { immediate: true })

// 刷新推荐提示词
const refreshRecommendations = () => {
  const newPrompts = [
    '沙漠日落，沙丘光影变化，骆驼队伍行进',
    '微观世界，水滴在荷叶上滚动的特写',
    '未来城市空中交通，飞行器穿梭的场景',
    '海边冲浪，浪花拍打海岸的慢动作',
    '星空延时，银河在夜空中旋转移动'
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
  files.slice(0, 2).forEach((file, index) => {
    const reader = new FileReader()
    reader.onload = (e) => {
      uploadedImages.value[index] = {
        url: e.target.result,
        name: file.name,
        file: file,
        type: index === 0 ? '首帧' : '尾帧'
      }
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
      '建议您添加更多动态描述，比如镜头运动方向、物体移动轨迹、速度变化等。',
      '可以尝试描述环境氛围，如"黄昏时分的暖色调"、"雨天的湿润感"、"雪景的纯净感"等。',
      '考虑添加情感元素能让视频更有感染力，如"温馨的家庭场景"、"紧张的动作场面"、"浪漫的约会氛围"等。',
      '添加声音描述可以增强视频的沉浸感，如"海浪拍打声"、"鸟鸣声"、"城市交通声"等。'
    ]
    const randomResponse = responses[Math.floor(Math.random() * responses.length)]
    
    console.log('AI回复:', randomResponse)
    aiChatMessage.value = ''
    showInspirationGuide.value = false
    
    // 在实际应用中，这里应该显示AI的回复
    alert('AI建议：' + randomResponse)
  }
}

// 生成视频
const handleGenerate = () => {
  if (!prompt.value.trim()) {
    alert('请输入提示词')
    return
  }
  
  if (selectedMode.value === 'img2video' && uploadedImages.value.length === 0) {
    alert('请上传参考图片')
    return
  }
  
  if (selectedMode.value === 'img2video' && uploadedImages.value.length > 2) {
    alert('图生视频最多支持2张参考图片（首尾帧）')
    return
  }
  
  isGenerating.value = true
  
  const data = {
    prompt: prompt.value,
    tool: 'video-generate',
    toolName: props.toolName || '视频生成',
    mode: selectedMode.value,
    model: selectedModel.value,
    version: selectedVersion.value,
    resolution: selectedMode.value === 'img2video' ? resolution.value : undefined,
    aspectRatio: selectedMode.value === 'text2video' ? aspectRatio.value : undefined,
    duration: parseInt(duration.value),
    promptReference: promptReference.value,
    uploadedImages: uploadedImages.value,
    powerCost: calculatePowerCost()
  }
  
  // 模拟生成过程
  setTimeout(() => {
    isGenerating.value = false
    emit('generate', data)
    console.log('视频生成参数:', data)
  }, 3000)
}
</script>

<style scoped>
.video-generate-tool {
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