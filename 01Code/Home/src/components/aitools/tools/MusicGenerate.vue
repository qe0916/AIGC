<template>
  <div class="music-generate-tool">
    <!-- 主内容区 -->
    <!-- 注意：标题由父组件MusicGenerateView.vue统一管理 -->
    <div class="bg-white rounded-lg shadow">
      <!-- 模式切换 -->
      <div class="p-6 border-b border-gray-200">
        <div class="flex items-center justify-between mb-6">
          <div class="flex items-center space-x-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">选择模型</label>
              <select v-model="selectedModel" class="w-48 p-2 border border-gray-300 rounded-lg">
                <option value="musiclm">MusicLM</option>
                <option value="jukebox">Jukebox</option>
                <option value="muse">MuseNet</option>
                <option value="stable-audio">Stable Audio</option>
                <option value="suno">Suno AI</option>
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
            v-for="mode in musicModes"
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
            <!-- 简单模式：提示词 -->
            <div v-if="selectedMode === 'simple'" class="mb-6">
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
                v-model="simplePrompt"
                rows="3"
                class="w-full p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
                placeholder="描述您想要的音乐风格和情绪..."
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
            
            <!-- 高级模式：歌词设置 -->
            <div v-if="selectedMode === 'advanced'" class="mb-6">
              <div class="flex justify-between items-center mb-2">
                <label class="text-sm font-medium text-gray-700">歌词设置</label>
                <div class="flex space-x-2">
                  <button
                    @click="lyricsMode = 'custom'"
                    :class="[
                      'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                      lyricsMode === 'custom'
                        ? 'bg-blue-100 text-blue-700 border border-blue-200'
                        : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                    ]"
                  >
                    自定义歌词
                  </button>
                  <button
                    @click="generateLyrics"
                    :class="[
                      'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                      'bg-green-100 text-green-700 border border-green-200 hover:bg-green-200'
                    ]"
                  >
                    帮我写歌词
                  </button>
                </div>
              </div>
              
              <!-- 自定义歌词输入 -->
              <div v-if="lyricsMode === 'custom'" class="mb-4">
                <textarea
                  v-model="customLyrics"
                  rows="5"
                  class="w-full p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
                  placeholder="请输入您的歌词...（支持Verse、Chorus、Bridge等结构标记）"
                ></textarea>
              </div>
              
              <!-- AI生成的歌词 -->
              <div v-if="lyricsMode === 'ai-generated'" class="mb-4">
                <div class="bg-green-50 border border-green-200 rounded-lg p-4">
                  <div class="flex justify-between items-center mb-2">
                    <span class="text-sm font-medium text-green-800">AI生成的歌词</span>
                    <button
                      @click="regenerateLyrics"
                      class="text-sm text-green-600 hover:text-green-800 flex items-center"
                    >
                      <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"/>
                      </svg>
                      重新生成
                    </button>
                  </div>
                  <div class="text-sm text-gray-700 whitespace-pre-line">{{ aiLyrics }}</div>
                  <button
                    @click="useAILyrics"
                    class="mt-3 px-4 py-2 bg-green-600 text-white text-sm rounded-lg hover:bg-green-700"
                  >
                    使用此歌词
                  </button>
                </div>
              </div>
            </div>
            
            <!-- 参数设置 -->
            <div class="mb-6">
              <!-- 简单模式参数 -->
              <div v-if="selectedMode === 'simple'" class="space-y-4">
                <!-- 歌词选项 -->
                <div>
                  <label class="block text-sm font-medium text-gray-700 mb-2">歌词选项</label>
                  <div class="flex space-x-2 mb-3">
                    <button
                      @click="simpleLyricsMode = 'custom'"
                      :class="[
                        'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                        simpleLyricsMode === 'custom'
                          ? 'bg-blue-100 text-blue-700 border border-blue-200'
                          : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                      ]"
                    >
                      自定义歌词
                    </button>
                    <button
                      @click="generateLyrics"
                      :class="[
                        'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                        'bg-green-100 text-green-700 border border-green-200 hover:bg-green-200'
                      ]"
                    >
                      帮我写歌词
                    </button>
                  </div>
                  
                  <!-- 简单模式歌词输入 -->
                  <div v-if="simpleLyricsMode === 'custom'" class="mt-2">
                    <textarea
                      v-model="simpleCustomLyrics"
                      rows="3"
                      class="w-full p-3 border border-gray-300 rounded-lg"
                      placeholder="输入您的歌词..."
                    ></textarea>
                  </div>
                </div>
                
                <!-- 是否纯音乐 -->
                <div class="flex items-center">
                  <input
                    type="checkbox"
                    v-model="isInstrumental"
                    id="isInstrumental"
                    class="h-4 w-4 text-blue-600 border-gray-300 rounded"
                  />
                  <label for="isInstrumental" class="ml-2 block text-sm text-gray-700">
                    纯音乐（无歌词）
                  </label>
                </div>
              </div>
              
              <!-- 高级模式参数 -->
              <div v-if="selectedMode === 'advanced'" class="space-y-4">
                <!-- 音乐风格 -->
                <div>
                  <label class="block text-sm font-medium text-gray-700 mb-2">音乐风格</label>
                  <div class="flex flex-wrap gap-2">
                    <button
                      v-for="style in musicStyles"
                      :key="style.value"
                      @click="advancedMusicStyle = style.value"
                      :class="[
                        'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                        advancedMusicStyle === style.value
                          ? 'bg-blue-100 text-blue-700 border border-blue-200'
                          : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                      ]"
                    >
                      {{ style.label }}
                    </button>
                  </div>
                </div>
                
                <!-- 情绪 -->
                <div>
                  <label class="block text-sm font-medium text-gray-700 mb-2">情绪</label>
                  <div class="flex flex-wrap gap-2">
                    <button
                      v-for="emotion in emotions"
                      :key="emotion.value"
                      @click="advancedEmotion = emotion.value"
                      :class="[
                        'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                        advancedEmotion === emotion.value
                          ? 'bg-blue-100 text-blue-700 border border-blue-200'
                          : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                      ]"
                    >
                      {{ emotion.label }}
                    </button>
                  </div>
                </div>
                
                <!-- 歌手性别 -->
                <div>
                  <label class="block text-sm font-medium text-gray-700 mb-2">歌手性别</label>
                  <div class="flex space-x-4">
                    <div class="flex items-center">
                      <input
                        type="radio"
                        v-model="singerGender"
                        value="male"
                        id="maleSinger"
                        class="h-4 w-4 text-blue-600 border-gray-300"
                      />
                      <label for="maleSinger" class="ml-2 block text-sm text-gray-700">
                        男声
                      </label>
                    </div>
                    <div class="flex items-center">
                      <input
                        type="radio"
                        v-model="singerGender"
                        value="female"
                        id="femaleSinger"
                        class="h-4 w-4 text-blue-600 border-gray-300"
                      />
                      <label for="femaleSinger" class="ml-2 block text-sm text-gray-700">
                        女声
                      </label>
                    </div>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 时长设置 -->
            <div class="mb-6">
              <label class="block text-sm font-medium text-gray-700 mb-2">音乐时长</label>
              <div class="flex space-x-2">
                <button
                  v-for="durationOption in durationOptions"
                  :key="durationOption.value"
                  @click="duration = durationOption.value"
                  :class="[
                    'px-4 py-2 rounded-lg text-sm transition-colors',
                    duration === durationOption.value
                      ? 'bg-blue-100 text-blue-700 border border-blue-300'
                      : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                  ]"
                >
                  {{ durationOption.label }}
                </button>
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
                  <li v-if="selectedMode === 'simple'">• 描述越详细，生成效果越好</li>
                  <li v-if="selectedMode === 'simple'">• 可以描述风格、情绪、节奏、乐器等</li>
                  <li v-if="selectedMode === 'advanced'">• 提供歌词可生成完整歌曲</li>
                  <li v-if="selectedMode === 'advanced'">• 多种风格和情绪组合效果更佳</li>
                  <li>• 音乐生成时间较长，请耐心等待</li>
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
              <p>音乐生成时间较长，请耐心等待</p>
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
              placeholder="向AI助手提问，获取音乐创作灵感建议..."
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
              <span class="text-gray-600">音乐时长</span>
              <span class="font-medium">{{ costDetails.duration }} 算力</span>
            </div>
            <div v-if="hasLyrics" class="flex justify-between">
              <span class="text-gray-600">歌词生成</span>
              <span class="font-medium">{{ costDetails.lyrics }} 算力</span>
            </div>
            <div v-if="selectedMode === 'advanced'" class="flex justify-between">
              <span class="text-gray-600">高级参数</span>
              <span class="font-medium">{{ costDetails.advanced }} 算力</span>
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
    default: 'music-generate'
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
const selectedMode = ref('simple')
const selectedModel = ref('musiclm')
const selectedVersion = ref('v1')
const isGenerating = ref(false)
const showInspirationGuide = ref(false)
const showCostDetail = ref(false)
const aiChatMessage = ref('')

// 简单模式
const simplePrompt = ref('')
const simpleLyricsMode = ref('none')
const simpleCustomLyrics = ref('')
const isInstrumental = ref(false)

// 高级模式
const lyricsMode = ref('custom')
const customLyrics = ref('')
const aiLyrics = ref('')
const advancedMusicStyle = ref('pop')
const advancedEmotion = ref('happy')
const singerGender = ref('female')

// 通用参数
const duration = ref(60)

// 音乐模式
const musicModes = [
  { id: 'simple', name: '简单模式' },
  { id: 'advanced', name: '高级模式' }
]

// 音乐风格选项
const musicStyles = [
  { value: 'pop', label: '流行' },
  { value: 'hiphop', label: '嘻哈' },
  { value: 'chinese', label: '国风' },
  { value: 'dj', label: 'DJ' },
  { value: 'rock', label: '摇滚' },
  { value: 'folk', label: '民谣' },
  { value: 'rnb', label: 'R&B' },
  { value: 'reggae', label: '雷鬼' },
  { value: 'punk', label: '朋克' },
  { value: 'electronic', label: '电音' },
  { value: 'jazz', label: '爵士' }
]

// 情绪选项
const emotions = [
  { value: 'happy', label: '快乐' },
  { value: 'relax', label: '放松' },
  { value: 'energetic', label: '活力' },
  { value: 'excited', label: '兴奋' },
  { value: 'melancholy', label: '忧郁' },
  { value: 'inspiring', label: '鼓舞' },
  { value: 'sad', label: '伤感' },
  { value: 'nostalgic', label: '怀旧' },
  { value: 'romantic', label: '浪漫' }
]

// 时长选项
const durationOptions = [
  { value: 30, label: '30秒' },
  { value: 60, label: '1分钟' },
  { value: 180, label: '3分钟' },
  { value: 300, label: '5分钟' }
]

// 推荐提示词
const recommendedPrompts = ref([
  '轻松愉快的流行音乐，适合早晨听',
  '忧郁的爵士钢琴曲，深夜氛围',
  '动感的电子音乐，适合运动时听',
  '浪漫的R&B情歌，温柔男声',
  '激昂的摇滚乐，充满力量感'
])

// 检查是否有歌词
const hasLyrics = computed(() => {
  if (selectedMode.value === 'simple') {
    return !isInstrumental.value && (simpleLyricsMode.value === 'custom' && simpleCustomLyrics.value.trim())
  } else {
    return lyricsMode.value === 'custom' && customLyrics.value.trim() || 
           lyricsMode.value === 'ai-generated' && aiLyrics.value.trim()
  }
})

// 获取当前歌词内容
const currentLyrics = computed(() => {
  if (selectedMode.value === 'simple') {
    return isInstrumental.value ? '' : simpleCustomLyrics.value
  } else {
    if (lyricsMode.value === 'custom') {
      return customLyrics.value
    } else if (lyricsMode.value === 'ai-generated') {
      return aiLyrics.value
    }
    return ''
  }
})

// 算力消耗明细
const costDetails = computed(() => {
  const durationCost = {
    30: 15,
    60: 25,
    180: 40,
    300: 55
  }
  
  const baseCost = {
    model: selectedModel.value === 'musiclm' ? 20 : selectedModel.value === 'suno' ? 35 : 25,
    duration: durationCost[duration.value] || 25,
    lyrics: hasLyrics.value ? 15 : 0,
    advanced: selectedMode.value === 'advanced' ? 20 : 0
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
  console.log('音乐工具ID:', newToolId)
}, { immediate: true })

// 刷新推荐提示词
const refreshRecommendations = () => {
  const newPrompts = [
    '古风国韵，笛声悠扬，山水意境',
    '轻快的城市流行曲，夏日海滩风情',
    '深情的民谣吉他，讲述旅途故事',
    '未来感的赛博朋克电子乐',
    '温暖的乡村音乐，阳光洒满田野'
  ]
  recommendedPrompts.value = newPrompts
}

// 使用推荐提示词
const useRecommendation = (text) => {
  simplePrompt.value = text
}

// 生成歌词
const generateLyrics = () => {
  if (selectedMode.value === 'simple') {
    // 为简单模式生成歌词
    const simpleLyricsSamples = [
      `Verse 1:\n阳光洒在窗前\n新的一天开始\n带着希望出发\n追逐心中的梦想\n\nChorus:\n向前走，不回头\n相信自己能够\n创造美好的明天\n未来就在前方`,
      
      `Verse 1:\n夜晚的星空\n如此美丽宁静\n想起你的微笑\n温暖了我的心\n\nChorus:\n这份爱不会变\n永远在你身边\n一起看日出日落\n直到永远`
    ]
    aiLyrics.value = simpleLyricsSamples[Math.floor(Math.random() * simpleLyricsSamples.length)]
    
    if (selectedMode.value === 'simple') {
      simpleLyricsMode.value = 'custom'
      simpleCustomLyrics.value = aiLyrics.value
    } else {
      lyricsMode.value = 'ai-generated'
    }
  } else {
    // 为高级模式生成歌词（基于选择的风格和情绪）
    const styleMap = {
      pop: '流行',
      hiphop: '嘻哈',
      chinese: '中国风',
      rock: '摇滚',
      jazz: '爵士'
    }
    
    const emotionMap = {
      happy: '快乐',
      romantic: '浪漫',
      melancholy: '忧郁',
      nostalgic: '怀旧'
    }
    
    const advancedLyricsSamples = [
      `[${styleMap[advancedMusicStyle.value] || '流行'}风格，${emotionMap[advancedEmotion.value] || '快乐'}情绪]\n\nVerse 1:\n在这个特别的时刻\n感受心中的旋律\n让音乐自由飞翔\n带走所有烦恼\n\nChorus:\n唱出心中的歌\n跳起欢乐的舞\n生活如此美好\n我们一起分享`,
      
      `[${styleMap[advancedMusicStyle.value] || '流行'}风格，${emotionMap[advancedEmotion.value] || '浪漫'}情绪]\n\nVerse 1:\n月光下的街道\n只有你我两个人\n手牵着手漫步\n时间仿佛停止\n\nChorus:\n爱是如此甜蜜\n心连心在一起\n无论风雨多大\n我会永远爱你`
    ]
    
    aiLyrics.value = advancedLyricsSamples[Math.floor(Math.random() * advancedLyricsSamples.length)]
    lyricsMode.value = 'ai-generated'
  }
}

// 重新生成歌词
const regenerateLyrics = () => {
  generateLyrics()
}

// 使用AI歌词
const useAILyrics = () => {
  if (selectedMode.value === 'simple') {
    simpleCustomLyrics.value = aiLyrics.value
    simpleLyricsMode.value = 'custom'
  } else {
    customLyrics.value = aiLyrics.value
    lyricsMode.value = 'custom'
  }
}

// 发送AI聊天消息
const sendAIChatMessage = () => {
  if (aiChatMessage.value.trim()) {
    // 模拟AI回复
    const responses = [
      '建议您结合具体场景描述音乐，如"清晨起床时听的轻快音乐"、"学习工作时的专注背景音乐"等。',
      '可以描述具体的乐器组合，如"钢琴伴奏的抒情歌"、"电吉他为主的摇滚乐"、"传统民乐融合现代编曲"等。',
      '考虑音乐的节奏和速度，如"舒缓的慢板"、"中等节奏的舞曲"、"快速的电子节拍"等。',
      '描述音乐的氛围和情感传递，如"温暖治愈的感觉"、"激昂向上的力量"、"宁静深远的意境"等。'
    ]
    const randomResponse = responses[Math.floor(Math.random() * responses.length)]
    
    console.log('AI回复:', randomResponse)
    aiChatMessage.value = ''
    showInspirationGuide.value = false
    
    alert('AI建议：' + randomResponse)
  }
}

// 生成音乐
const handleGenerate = () => {
  // 验证输入
  if (selectedMode.value === 'simple' && !simplePrompt.value.trim()) {
    alert('请输入提示词')
    return
  }
  
  if (selectedMode.value === 'simple' && !isInstrumental.value && simpleLyricsMode.value === 'custom' && !simpleCustomLyrics.value.trim()) {
    alert('请输入歌词或选择"帮我写歌词"')
    return
  }
  
  if (selectedMode.value === 'advanced' && lyricsMode.value === 'custom' && !customLyrics.value.trim()) {
    alert('请输入歌词或选择"帮我写歌词"')
    return
  }
  
  isGenerating.value = true
  
  const data = {
    tool: 'music-generate',
    toolName: props.toolName || '音乐生成',
    mode: selectedMode.value,
    model: selectedModel.value,
    version: selectedVersion.value,
    duration: duration.value,
    hasLyrics: hasLyrics.value,
    lyrics: currentLyrics.value,
    powerCost: calculatePowerCost()
  }
  
  // 添加模式特定的参数
  if (selectedMode.value === 'simple') {
    data.prompt = simplePrompt.value
    data.isInstrumental = isInstrumental.value
    if (!isInstrumental.value) {
      data.lyrics = simpleCustomLyrics.value
    }
  } else {
    data.musicStyle = advancedMusicStyle.value
    data.emotion = advancedEmotion.value
    data.singerGender = singerGender.value
    data.lyrics = customLyrics.value
    data.lyricsMode = lyricsMode.value
  }
  
  // 模拟生成过程
  setTimeout(() => {
    isGenerating.value = false
    emit('generate', data)
    console.log('音乐生成参数:', data)
  }, 3500)
}
</script>

<style scoped>
.music-generate-tool {
  width: 100%;
}
</style>