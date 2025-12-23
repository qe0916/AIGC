<template>
  <div class="voice-generate-view">
    <!-- 导航栏 -->
    <Navbar />
    
    <div class="pt-16">
      <div class="container mx-auto px-4 py-8">
        <!-- 工具标题 -->
        <div class="mb-8">
          <h1 class="text-3xl font-bold text-gray-900">{{ currentToolName || 'AI配音' }}</h1>
          <p class="text-gray-600 mt-2">{{ currentToolDescription || '文本转语音与语音克隆工具' }}</p>
        </div>
        
        <!-- 主内容区 -->
        <div class="flex gap-8">
          <!-- 左侧功能区 -->
          <div class="flex-1">
            <!-- 使用组件 -->
            <VoiceGenerate
              :tool-id="currentToolId"
              :tool-name="currentToolName"
              :tool-description="currentToolDescription"
              @generate="handleGenerate"
              @preview="handlePreview"
              @stop-preview="handleStopPreview"
            />
          </div>
          
          <!-- 右侧创作面板 -->
          <div class="w-96">
            <!-- 右侧面板的标题区域 -->
            <div class="mb-8">
              <h2 class="text-3xl font-bold text-gray-900 opacity-0">创作记录</h2>
              <p class="text-gray-600 mt-2 opacity-0">历史配音内容</p>
            </div>
            
            <!-- 分类选项卡 -->
            <div class="bg-white rounded-lg shadow">
              <div class="border-b border-gray-200">
                <nav class="flex space-x-1 px-4">
                  <button
                    v-for="category in creationCategories"
                    :key="category.id"
                    @click="activeCategory = category.id"
                    :class="[
                      'py-3 px-4 border-b-2 font-medium text-sm',
                      activeCategory === category.id
                        ? 'border-blue-500 text-blue-600'
                        : 'border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300'
                    ]"
                  >
                    {{ category.name }}
                  </button>
                </nav>
              </div>
              
              <!-- 创作列表 -->
              <div class="p-4 max-h-[calc(100vh-280px)] overflow-y-auto">
                <!-- 空状态 -->
                <div v-if="filteredCreations.length === 0" class="text-center py-12 text-gray-500">
                  <svg class="mx-auto h-12 w-12 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11a7 7 0 01-7 7m0 0a7 7 0 01-7-7m7 7v4m0 0H8m4 0h4m-4-8a3 3 0 01-3-3V5a3 3 0 116 0v6a3 3 0 01-3 3z"/>
                  </svg>
                  <p class="mt-2">暂无创作记录</p>
                  <p class="text-sm mt-1">开始生成您的第一段配音吧</p>
                </div>
                
                <!-- 创作项目列表 -->
                <div v-else class="space-y-4">
                  <div
                    v-for="creation in filteredCreations"
                    :key="creation.id"
                    class="border border-gray-200 rounded-lg p-4 hover:border-gray-300 transition-colors"
                  >
                    <!-- 工具信息和封面 -->
                    <div class="flex items-start justify-between mb-3">
                      <div>
                        <div class="flex items-center space-x-2">
                          <span class="text-sm font-medium text-gray-700">{{ creation.toolName }}</span>
                          <span class="text-xs px-2 py-0.5 bg-gray-100 text-gray-600 rounded">{{ getVoiceStyleLabel(creation.voiceStyle) }}</span>
                        </div>
                        <div class="mt-1 flex items-center space-x-2 text-xs text-gray-500">
                          <span>{{ getVoiceTypeLabel(creation.voiceType) }}</span>
                          <span>•</span>
                          <span>{{ getSpeedLabel(creation.speed) }}</span>
                          <span>•</span>
                          <span>{{ creation.textLength }}字</span>
                        </div>
                      </div>
                      <div class="text-xs text-gray-500">{{ formatDate(creation.createdAt) }}</div>
                    </div>
                    
                    <!-- 文本预览和播放区域 -->
                    <div class="mb-3">
                      <div class="bg-gray-50 rounded-lg p-3">
                        <div class="flex items-start justify-between mb-2">
                          <span class="text-xs text-gray-500">文本预览</span>
                          <div class="flex space-x-1">
                            <button
                              @click.stop="playAudio(creation)"
                              class="p-1 text-blue-600 hover:text-blue-800"
                              title="播放"
                            >
                              <svg v-if="playingAudioId !== creation.id" class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24">
                                <path d="M8 5v14l11-7z"/>
                              </svg>
                              <svg v-else class="w-4 h-4" fill="currentColor" viewBox="0 0 24 24">
                                <path d="M6 19h4V5H6v14zm8-14v14h4V5h-4z"/>
                              </svg>
                            </button>
                            <button
                              @click.stop="stopAudio"
                              class="p-1 text-gray-500 hover:text-gray-700"
                              title="停止"
                            >
                              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 10a1 1 0 011-1h4a1 1 0 011 1v4a1 1 0 01-1 1h-4a1 1 0 01-1-1v-4z"/>
                              </svg>
                            </button>
                          </div>
                        </div>
                        <p class="text-sm text-gray-600 line-clamp-2">
                          {{ creation.text }}
                        </p>
                      </div>
                    </div>
                    
                    <!-- 音频时长 -->
                    <div class="mb-3">
                      <div class="flex items-center text-xs text-gray-500">
                        <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.536 8.464a5 5 0 010 7.072m2.828-9.9a9 9 0 010 12.728M5.586 15H4a1 1 0 01-1-1v-4a1 1 0 011-1h1.586l4.707-4.707C10.923 3.663 12 4.109 12 5v14c0 .891-1.077 1.337-1.707.707L5.586 15z"/>
                        </svg>
                        <span>音频时长: {{ formatTime(creation.duration) }}</span>
                      </div>
                    </div>
                    
                    <!-- 底部操作按钮 -->
                    <div class="flex justify-between pt-3 border-t border-gray-100">
                      <button
                        @click="reEditCreation(creation)"
                        class="px-3 py-1.5 text-sm text-blue-600 hover:text-blue-800 flex items-center"
                      >
                        <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z"/>
                        </svg>
                        重新编辑
                      </button>
                      <button
                        @click="downloadAudio(creation)"
                        class="px-3 py-1.5 text-sm text-green-600 hover:text-green-800 flex items-center"
                      >
                        <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
                        </svg>
                        下载
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 音频播放对话框 -->
    <div v-if="playingCreation" class="fixed inset-0 bg-black bg-opacity-75 flex items-center justify-center z-50">
      <div class="relative w-full max-w-lg mx-4 bg-white rounded-lg overflow-hidden">
        <!-- 音频播放器 -->
        <div class="p-6">
          <!-- 音频信息 -->
          <div class="mb-6">
            <h3 class="text-lg font-medium text-gray-900 mb-2">配音播放</h3>
            <div class="grid grid-cols-2 gap-4 text-sm text-gray-600">
              <div>
                <span class="font-medium">音色:</span> {{ getVoiceTypeLabel(playingCreation.voiceType) }}
              </div>
              <div>
                <span class="font-medium">风格:</span> {{ getVoiceStyleLabel(playingCreation.voiceStyle) }}
              </div>
              <div>
                <span class="font-medium">语速:</span> {{ getSpeedLabel(playingCreation.speed) }}
              </div>
              <div>
                <span class="font-medium">时长:</span> {{ formatTime(playingCreation.duration) }}
              </div>
            </div>
          </div>
          
          <!-- 文本内容 -->
          <div class="mb-6">
            <div class="text-sm font-medium text-gray-700 mb-2">文本内容</div>
            <div class="text-sm text-gray-600 bg-gray-50 p-3 rounded max-h-32 overflow-y-auto">
              {{ playingCreation.text }}
            </div>
          </div>
          
          <!-- 模拟播放器控件 -->
          <div class="mb-6">
            <div class="flex items-center justify-between mb-2">
              <span class="text-sm text-gray-600">播放进度</span>
              <span class="text-sm text-gray-600">{{ formatTime(currentPlayTime) }} / {{ formatTime(playingCreation.duration) }}</span>
            </div>
            
            <!-- 进度条 -->
            <div class="relative h-2 bg-gray-200 rounded-full mb-6">
              <div 
                class="absolute h-full bg-blue-600 rounded-full"
                :style="{ width: `${(currentPlayTime / playingCreation.duration) * 100}%` }"
              ></div>
            </div>
            
            <!-- 控制按钮 -->
            <div class="flex items-center justify-center space-x-8">
              <button
                @click="skipBackward"
                class="p-2 text-gray-700 hover:text-blue-600"
              >
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"/>
                </svg>
              </button>
              
              <button
                @click="togglePlayPause"
                class="p-3 bg-blue-600 text-white rounded-full hover:bg-blue-700"
              >
                <svg v-if="!isPlaying" class="w-8 h-8" fill="currentColor" viewBox="0 0 24 24">
                  <path d="M8 5v14l11-7z"/>
                </svg>
                <svg v-else class="w-8 h-8" fill="currentColor" viewBox="0 0 24 24">
                  <path d="M6 19h4V5H6v14zm8-14v14h4V5h-4z"/>
                </svg>
              </button>
              
              <button
                @click="skipForward"
                class="p-2 text-gray-700 hover:text-blue-600"
              >
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/>
                </svg>
              </button>
            </div>
          </div>
        </div>
        
        <button
          @click="stopPlaying"
          class="absolute top-4 right-4 p-2 bg-black bg-opacity-50 text-white rounded-full hover:bg-opacity-70"
        >
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
          </svg>
        </button>
        
        <!-- 底部操作按钮 -->
        <div class="p-4 border-t border-gray-200 flex justify-between">
          <button
            @click="downloadAudio(playingCreation)"
            class="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 flex items-center"
          >
            <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
            </svg>
            下载音频
          </button>
          <button
            @click="stopPlaying"
            class="px-4 py-2 border border-gray-300 text-gray-700 rounded-lg hover:bg-gray-50"
          >
            关闭
          </button>
        </div>
      </div>
    </div>
    
    <Footer />
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRoute } from 'vue-router'
import Navbar from '@/components/layout/Navbar.vue'
import Footer from '@/components/layout/Footer.vue'
import VoiceGenerate from '@/components/aitools/tools/VoiceGenerate.vue'

const route = useRoute()

// 数据
const activeCategory = ref('all')
const playingCreation = ref(null)
const playingAudioId = ref(null)
const isPlaying = ref(false)
const currentPlayTime = ref(0)
const playInterval = ref(null)
const creations = ref([])

// 从路由参数获取当前选中的工具
const currentToolId = computed(() => route.params.toolId || 'voice-generate')
const currentToolName = computed(() => route.query.toolName || '')
const currentToolDescription = computed(() => route.query.toolDescription || '')

// 创作分类
const creationCategories = [
  { id: 'all', name: '全部' },
  { id: 'voice', name: '配音' },
  { id: 'clone', name: '语音克隆' }
]

// 过滤创作记录
const filteredCreations = computed(() => {
  if (activeCategory.value === 'all') {
    return creations.value
  }
  return creations.value.filter(item => {
    if (activeCategory.value === 'clone') {
      return item.enableVoiceClone
    }
    return item.type === activeCategory.value
  })
})

// 语音风格标签
const getVoiceStyleLabel = (value) => {
  const styleMap = {
    'standard': '标准',
    'story': '讲故事',
    'news': '新闻播报',
    'commercial': '广告宣传',
    'emotional': '情感丰富'
  }
  return styleMap[value] || value
}

// 音色标签
const getVoiceTypeLabel = (value) => {
  const typeMap = {
    'female1': '女声1',
    'female2': '女声2',
    'male1': '男声1',
    'male2': '男声2',
    'child': '儿童',
    'elder': '老年'
  }
  return typeMap[value] || value
}

// 语速标签
const getSpeedLabel = (value) => {
  const speedMap = {
    'slow': '慢速',
    'normal': '正常',
    'fast': '快速'
  }
  return speedMap[value] || value
}

// 格式化日期
const formatDate = (date) => {
  const d = new Date(date)
  return `${d.getMonth() + 1}/${d.getDate()} ${d.getHours().toString().padStart(2, '0')}:${d.getMinutes().toString().padStart(2, '0')}`
}

// 格式化时间
const formatTime = (seconds) => {
  const mins = Math.floor(seconds / 60)
  const secs = Math.floor(seconds % 60)
  return `${mins}:${secs.toString().padStart(2, '0')}`
}

// 播放音频
const playAudio = (creation) => {
  if (playingAudioId.value === creation.id && isPlaying.value) {
    // 如果正在播放这个音频，则暂停
    togglePlayPause()
  } else {
    // 否则播放新的音频
    playingCreation.value = creation
    playingAudioId.value = creation.id
    isPlaying.value = true
    currentPlayTime.value = 0
    
    // 模拟播放进度
    if (playInterval.value) {
      clearInterval(playInterval.value)
    }
    
    playInterval.value = setInterval(() => {
      if (isPlaying.value && currentPlayTime.value < creation.duration) {
        currentPlayTime.value += 1
      } else if (currentPlayTime.value >= creation.duration) {
        clearInterval(playInterval.value)
        isPlaying.value = false
        currentPlayTime.value = 0
        playingAudioId.value = null
      }
    }, 1000)
  }
}

// 停止音频
const stopAudio = () => {
  if (playInterval.value) {
    clearInterval(playInterval.value)
  }
  isPlaying.value = false
  currentPlayTime.value = 0
  playingAudioId.value = null
}

// 停止播放（关闭对话框）
const stopPlaying = () => {
  playingCreation.value = null
  playingAudioId.value = null
  isPlaying.value = false
  currentPlayTime.value = 0
  if (playInterval.value) {
    clearInterval(playInterval.value)
  }
}

// 切换播放/暂停
const togglePlayPause = () => {
  isPlaying.value = !isPlaying.value
}

// 快进
const skipForward = () => {
  if (playingCreation.value) {
    currentPlayTime.value = Math.min(currentPlayTime.value + 10, playingCreation.value.duration)
  }
}

// 快退
const skipBackward = () => {
  currentPlayTime.value = Math.max(currentPlayTime.value - 10, 0)
}

// 下载音频
const downloadAudio = (creation) => {
  // 模拟下载链接
  const link = document.createElement('a')
  link.href = '#'
  link.download = `AI配音_${creation.toolName}_${Date.now()}.mp3`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  alert('音频下载开始（模拟）')
}

// 删除创作
const deleteCreation = (id) => {
  if (confirm('确定要删除这条创作记录吗？')) {
    creations.value = creations.value.filter(item => item.id !== id)
    if (playingCreation.value && playingCreation.value.id === id) {
      stopPlaying()
    }
  }
}

// 重新编辑
const reEditCreation = (creation) => {
  console.log('重新编辑:', creation)
  alert('重新编辑功能开发中')
}

// 处理生成事件
const handleGenerate = (data) => {
  // 计算预计时长（根据字数）
  const baseDuration = 2 // 基础时长
  const wordDuration = data.text.length / 10 // 每10个字加1秒
  const duration = Math.min(baseDuration + wordDuration, 60) // 最长60秒
  
  const newCreation = {
    id: Date.now().toString(),
    toolName: data.toolName,
    tool: data.tool,
    voiceStyle: data.voiceStyle,
    voiceType: data.voiceType,
    speed: data.speed,
    enableVoiceClone: data.enableVoiceClone,
    text: data.text,
    textLength: data.text.length,
    duration: Math.round(duration),
    type: data.enableVoiceClone ? 'clone' : 'voice',
    createdAt: new Date().toISOString()
  }
  
  creations.value.unshift(newCreation)
  console.log('配音生成完成:', data)
  
  // 显示生成成功提示
  alert(`配音生成成功！时长约${Math.round(duration)}秒`)
}

// 处理试听事件
const handlePreview = (data) => {
  console.log('试听:', data)
  alert('试听功能开发中')
}

// 处理停止试听
const handleStopPreview = () => {
  console.log('停止试听')
}

// 清理播放器
const cleanupPlayer = () => {
  if (playInterval.value) {
    clearInterval(playInterval.value)
  }
}

// 初始化加载示例数据
onMounted(() => {
  // 加载示例创作记录
  creations.value = [
    {
      id: '1',
      toolName: 'AI配音',
      tool: 'voice-generate',
      voiceStyle: 'story',
      voiceType: 'female1',
      speed: 'normal',
      enableVoiceClone: false,
      text: '这是一个美丽的夜晚，星空璀璨，月光如水。在这个宁静的时刻，让我们聆听内心的声音，感受生命的奇迹。',
      textLength: 30,
      duration: 18,
      type: 'voice',
      createdAt: new Date(Date.now() - 3600000).toISOString()
    },
    {
      id: '2',
      toolName: 'AI配音',
      tool: 'voice-generate',
      voiceStyle: 'commercial',
      voiceType: 'male2',
      speed: 'fast',
      enableVoiceClone: true,
      text: '全新产品上市，限时优惠！前100名购买者享受5折优惠，更有精美礼品相送。立即行动，机会不容错过！',
      textLength: 40,
      duration: 15,
      type: 'clone',
      createdAt: new Date(Date.now() - 7200000).toISOString()
    }
  ]
})

// 组件卸载时清理定时器
onUnmounted(() => {
  cleanupPlayer()
})
</script>

<style scoped>
.voice-generate-view {
  min-height: 100vh;
  background-color: #f9fafb;
}

.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

/* 自定义滚动条 */
::-webkit-scrollbar {
  width: 6px;
}

::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}
</style>