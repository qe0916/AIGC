<template>
  <div class="music-generate-view">
    <!-- 导航栏 -->
    <Navbar />
    
    <div class="pt-16">
      <div class="container mx-auto px-4 py-8">
        <!-- 工具标题 -->
        <div class="mb-8">
          <h1 class="text-3xl font-bold text-gray-900">{{ currentToolName || '音乐生成' }}</h1>
          <p class="text-gray-600 mt-2">{{ currentToolDescription || 'AI音乐创作与生成工具' }}</p>
        </div>
        
        <!-- 主内容区 -->
        <div class="flex gap-8">
          <!-- 左侧功能区 -->
          <div class="flex-1">
            <!-- 使用组件 -->
            <MusicGenerate
              :tool-id="currentToolId"
              :tool-name="currentToolName"
              :tool-description="currentToolDescription"
              @generate="handleGenerate"
            />
          </div>
          
          <!-- 右侧创作面板 -->
          <div class="w-96">
            <!-- 右侧面板的标题区域 -->
            <div class="mb-8">
              <h2 class="text-3xl font-bold text-gray-900 opacity-0">创作记录</h2>
              <p class="text-gray-600 mt-2 opacity-0">历史创作内容</p>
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
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19V6l12-3v13M9 19c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2zm12-3c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2zM9 10l12-3"/>
                  </svg>
                  <p class="mt-2">暂无创作记录</p>
                  <p class="text-sm mt-1">开始生成您的第一首音乐吧</p>
                </div>
                
                <!-- 创作项目列表 -->
                <div v-else class="space-y-4">
                  <div
                    v-for="creation in filteredCreations"
                    :key="creation.id"
                    class="border border-gray-200 rounded-lg p-4 hover:border-gray-300 transition-colors"
                    :class="{ 'bg-blue-50': playingMusic && playingMusic.id === creation.id }"
                  >
                    <!-- 工具信息和封面图 -->
                    <div class="flex items-start justify-between mb-3">
                      <div>
                        <div class="flex items-center space-x-2 mb-1">
                          <span class="text-sm font-medium text-gray-700">{{ creation.toolName }}</span>
                          <span class="text-xs px-2 py-0.5 bg-gray-100 text-gray-600 rounded">{{ creation.model }} v{{ creation.version }}</span>
                        </div>
                        <div class="flex items-center space-x-2 text-xs text-gray-500">
                          <span>{{ creation.mode === 'simple' ? '简单模式' : '高级模式' }}</span>
                          <span>•</span>
                          <span>{{ creation.hasLyrics ? '有歌词' : '纯音乐' }}</span>
                          <span>•</span>
                          <span>{{ Math.floor(creation.duration / 60) }}:{{ (creation.duration % 60).toString().padStart(2, '0') }}</span>
                        </div>
                      </div>
                      <div class="text-xs text-gray-500">{{ formatDate(creation.createdAt) }}</div>
                    </div>
                    
                    <!-- 提示词/描述 -->
                    <div class="mb-2">
                      <p class="text-sm text-gray-600 line-clamp-2">
                        <span v-if="creation.mode === 'simple' && creation.prompt">{{ creation.prompt }}</span>
                        <span v-else-if="creation.mode === 'advanced'">
                          {{ getMusicStyleLabel(creation.musicStyle) }} • {{ getEmotionLabel(creation.emotion) }}
                        </span>
                      </p>
                    </div>
                    
                    <!-- 音乐封面图和播放控制 -->
                    <div class="mb-3">
                      <div class="flex items-center">
                        <!-- 封面图 -->
                        <div class="relative group cursor-pointer mr-3 flex-shrink-0" @click="playMusic(creation)">
                          <img
                            :src="creation.coverImage"
                            :alt="creation.prompt || '音乐封面'"
                            class="w-16 h-16 object-cover rounded-lg"
                          />
                          
                          <!-- 播放按钮 -->
                          <div class="absolute inset-0 bg-black bg-opacity-30 group-hover:bg-opacity-40 transition-all duration-200 rounded-lg flex items-center justify-center">
                            <div class="bg-white bg-opacity-90 rounded-full p-1">
                              <svg class="w-5 h-5 text-blue-600" fill="currentColor" viewBox="0 0 24 24">
                                <path d="M8 5v14l11-7z"/>
                              </svg>
                            </div>
                          </div>
                          
                          <!-- 当前播放指示 -->
                          <div v-if="playingMusic && playingMusic.id === creation.id" class="absolute -top-1 -right-1">
                            <div class="w-3 h-3 bg-green-500 rounded-full animate-pulse"></div>
                          </div>
                        </div>
                        
                        <!-- 播放控制和小信息 -->
                        <div class="flex-1 min-w-0">
                          <!-- 播放状态 -->
                          <div v-if="playingMusic && playingMusic.id === creation.id" class="mb-1">
                            <div class="flex items-center text-xs text-gray-600">
                              <span v-if="isPlaying" class="flex items-center text-green-600">
                                <svg class="w-3 h-3 mr-1" fill="currentColor" viewBox="0 0 24 24">
                                  <path d="M6 19h4V5H6v14zm8-14v14h4V5h-4z"/>
                                </svg>
                                播放中
                              </span>
                              <span v-else class="flex items-center text-gray-500">
                                <svg class="w-3 h-3 mr-1" fill="currentColor" viewBox="0 0 24 24">
                                  <path d="M8 5v14l11-7z"/>
                                </svg>
                                已暂停
                              </span>
                              <span class="mx-2">•</span>
                              <span>{{ formatTime(currentPlayTime) }} / {{ formatTime(creation.duration) }}</span>
                            </div>
                            
                            <!-- 迷你进度条 -->
                            <div class="w-full h-1 bg-gray-200 rounded-full mt-1">
                              <div 
                                class="h-full bg-blue-600 rounded-full"
                                :style="{ width: `${(currentPlayTime / creation.duration) * 100}%` }"
                              ></div>
                            </div>
                          </div>
                          
                          <!-- 控制按钮 -->
                          <div class="flex items-center space-x-2 mt-1">
                            <button
                              @click="playMusic(creation)"
                              class="px-2 py-1 text-xs bg-blue-100 text-blue-700 rounded hover:bg-blue-200 flex items-center"
                            >
                              <svg class="w-3 h-3 mr-1" fill="currentColor" viewBox="0 0 24 24">
                                <path d="M8 5v14l11-7z"/>
                              </svg>
                              播放
                            </button>
                            <button
                              @click.stop="downloadMusic(creation)"
                              class="px-2 py-1 text-xs bg-gray-100 text-gray-700 rounded hover:bg-gray-200 flex items-center"
                            >
                              <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
                              </svg>
                              下载
                            </button>
                            <button
                              @click.stop="deleteCreation(creation.id)"
                              class="px-2 py-1 text-xs bg-red-100 text-red-700 rounded hover:bg-red-200 flex items-center"
                            >
                              <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"/>
                              </svg>
                              删除
                            </button>
                          </div>
                        </div>
                      </div>
                    </div>
                    
                    <!-- 歌词预览 -->
                    <div v-if="creation.hasLyrics && creation.lyrics" class="mb-2">
                      <div class="flex items-center justify-between mb-1">
                        <span class="text-xs text-gray-500">歌词预览</span>
                        <button
                          @click="toggleLyrics(creation.id)"
                          class="text-xs text-blue-500 hover:text-blue-700"
                        >
                          {{ expandedLyricsId === creation.id ? '收起' : '展开' }}
                        </button>
                      </div>
                      <div 
                        v-if="expandedLyricsId === creation.id"
                        class="text-xs text-gray-600 bg-gray-50 p-2 rounded max-h-24 overflow-y-auto"
                      >
                        <pre class="whitespace-pre-line">{{ creation.lyrics }}</pre>
                      </div>
                      <div v-else class="text-xs text-gray-500 italic truncate">
                        {{ getLyricsPreview(creation.lyrics) }}
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 音乐播放对话框（缩小版） -->
    <div v-if="playingMusic" class="fixed inset-0 bg-black bg-opacity-75 flex items-center justify-center z-50">
      <div class="relative w-full max-w-md mx-4 bg-white rounded-lg overflow-hidden">
        <!-- 音乐播放器 -->
        <div class="p-4">
          <!-- 封面图和基本信息 -->
          <div class="flex items-start mb-4">
            <!-- 封面图 -->
            <div class="relative flex-shrink-0 mr-4">
              <img
                :src="playingMusic.coverImage"
                :alt="playingMusic.prompt || '音乐封面'"
                class="w-24 h-24 object-cover rounded-lg"
              />
              
              <!-- 播放状态 -->
              <div v-if="playingMusic" class="absolute -top-1 -right-1">
                <div v-if="isPlaying" class="w-4 h-4 bg-green-500 rounded-full animate-pulse"></div>
              </div>
            </div>
            
            <!-- 基本信息 -->
            <div class="flex-1 min-w-0">
              <h3 class="text-lg font-medium text-gray-900 mb-1 truncate">
                {{ playingMusic.prompt || getMusicStyleLabel(playingMusic.musicStyle) }}
              </h3>
              <div class="text-sm text-gray-600 space-y-1">
                <div class="flex items-center">
                  <span class="font-medium mr-2">模式:</span>
                  <span>{{ playingMusic.mode === 'simple' ? '简单模式' : '高级模式' }}</span>
                </div>
                <div class="flex items-center">
                  <span class="font-medium mr-2">时长:</span>
                  <span>{{ Math.floor(playingMusic.duration / 60) }}:{{ (playingMusic.duration % 60).toString().padStart(2, '0') }}</span>
                </div>
                <div class="flex items-center">
                  <span class="font-medium mr-2">类型:</span>
                  <span>{{ playingMusic.hasLyrics ? '歌曲' : '纯音乐' }}</span>
                </div>
              </div>
            </div>
          </div>
          
          <!-- 播放器控件 -->
          <div class="mb-4">
            <!-- 进度显示 -->
            <div class="flex items-center justify-between mb-1">
              <span class="text-xs text-gray-600">{{ formatTime(currentPlayTime) }}</span>
              <span class="text-xs text-gray-600">{{ formatTime(playingMusic.duration) }}</span>
            </div>
            
            <!-- 进度条 -->
            <div class="relative h-2 bg-gray-200 rounded-full mb-3">
              <div 
                class="absolute h-full bg-blue-600 rounded-full"
                :style="{ width: `${(currentPlayTime / playingMusic.duration) * 100}%` }"
              ></div>
            </div>
            
            <!-- 控制按钮 -->
            <div class="flex items-center justify-center space-x-6">
              <button
                @click="skipBackward"
                class="p-2 text-gray-700 hover:text-blue-600"
                title="后退10秒"
              >
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"/>
                </svg>
              </button>
              
              <button
                @click="togglePlayPause"
                class="p-2 bg-blue-600 text-white rounded-full hover:bg-blue-700"
              >
                <svg v-if="!isPlaying" class="w-6 h-6" fill="currentColor" viewBox="0 0 24 24">
                  <path d="M8 5v14l11-7z"/>
                </svg>
                <svg v-else class="w-6 h-6" fill="currentColor" viewBox="0 0 24 24">
                  <path d="M6 19h4V5H6v14zm8-14v14h4V5h-4z"/>
                </svg>
              </button>
              
              <button
                @click="skipForward"
                class="p-2 text-gray-700 hover:text-blue-600"
                title="前进10秒"
              >
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/>
                </svg>
              </button>
            </div>
          </div>
          
          <!-- 歌词显示区域 -->
          <div v-if="playingMusic.hasLyrics && playingMusic.lyrics" class="mb-4">
            <div class="text-sm font-medium text-gray-700 mb-2 flex items-center justify-between">
              <span>歌词</span>
              <button
                @click="toggleLyricsInDialog = !toggleLyricsInDialog"
                class="text-xs text-blue-500 hover:text-blue-700"
              >
                {{ toggleLyricsInDialog ? '收起歌词' : '展开歌词' }}
              </button>
            </div>
            <div 
              v-if="toggleLyricsInDialog"
              class="text-sm text-gray-600 bg-gray-50 p-2 rounded max-h-32 overflow-y-auto"
            >
              <pre class="whitespace-pre-line">{{ playingMusic.lyrics }}</pre>
            </div>
            <div v-else class="text-xs text-gray-500 italic">
              点击"展开歌词"查看完整歌词
            </div>
          </div>
        </div>
        
        <!-- 关闭按钮 -->
        <button
          @click="playingMusic = null; isPlaying = false; currentPlayTime = 0; toggleLyricsInDialog = false"
          class="absolute top-2 right-2 p-1 bg-black bg-opacity-30 text-white rounded-full hover:bg-opacity-50"
        >
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
          </svg>
        </button>
        
        <!-- 底部操作按钮 -->
        <div class="p-3 border-t border-gray-200 bg-gray-50 flex justify-between">
          <button
            @click="downloadMusic(playingMusic)"
            class="px-3 py-1.5 text-sm bg-blue-600 text-white rounded hover:bg-blue-700 flex items-center"
          >
            <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
            </svg>
            下载
          </button>
          <button
            @click="playingMusic = null; isPlaying = false; currentPlayTime = 0; toggleLyricsInDialog = false"
            class="px-3 py-1.5 text-sm border border-gray-300 text-gray-700 rounded hover:bg-gray-50"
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
import MusicGenerate from '@/components/aitools/tools/MusicGenerate.vue'

const route = useRoute()

// 数据
const activeCategory = ref('all')
const playingMusic = ref(null)
const isPlaying = ref(false)
const currentPlayTime = ref(0)
const playInterval = ref(null)
const expandedLyricsId = ref(null)
const toggleLyricsInDialog = ref(false) // 对话框内的歌词展开状态
const creations = ref([])

// 从路由参数获取当前选中的工具
const currentToolId = computed(() => route.params.toolId || 'music-generate')
const currentToolName = computed(() => route.query.toolName || '')
const currentToolDescription = computed(() => route.query.toolDescription || '')

// 创作分类
const creationCategories = [
  { id: 'all', name: '全部' },
  { id: 'music', name: '音乐' },
  { id: 'image', name: '图片' },
  { id: 'video', name: '视频' },
  { id: '3d', name: '3D' }
]

// 过滤创作记录
const filteredCreations = computed(() => {
  if (activeCategory.value === 'all') {
    return creations.value
  }
  return creations.value.filter(item => item.type === activeCategory.value)
})

// 音乐风格标签
const getMusicStyleLabel = (value) => {
  const styleMap = {
    'pop': '流行',
    'hiphop': '嘻哈',
    'chinese': '国风',
    'dj': 'DJ',
    'rock': '摇滚',
    'folk': '民谣',
    'rnb': 'R&B',
    'reggae': '雷鬼',
    'punk': '朋克',
    'electronic': '电音',
    'jazz': '爵士'
  }
  return styleMap[value] || value
}

// 情绪标签
const getEmotionLabel = (value) => {
  const emotionMap = {
    'happy': '快乐',
    'relax': '放松',
    'energetic': '活力',
    'excited': '兴奋',
    'melancholy': '忧郁',
    'inspiring': '鼓舞',
    'sad': '伤感',
    'nostalgic': '怀旧',
    'romantic': '浪漫'
  }
  return emotionMap[value] || value
}

// 歌词预览
const getLyricsPreview = (lyrics) => {
  if (!lyrics) return ''
  const lines = lyrics.split('\n')
  const firstLine = lines.find(line => line.trim() && !line.startsWith('[') && !line.startsWith('('))
  return firstLine ? `${firstLine.substring(0, 30)}...` : '点击展开查看歌词...'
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

// 切换歌词显示
const toggleLyrics = (id) => {
  expandedLyricsId.value = expandedLyricsId.value === id ? null : id
}

// 播放音乐
const playMusic = (creation) => {
  playingMusic.value = creation
  isPlaying.value = true
  currentPlayTime.value = 0
  toggleLyricsInDialog.value = false
  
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
    }
  }, 1000)
}

// 切换播放/暂停
const togglePlayPause = () => {
  isPlaying.value = !isPlaying.value
}

// 快进
const skipForward = () => {
  if (playingMusic.value) {
    currentPlayTime.value = Math.min(currentPlayTime.value + 10, playingMusic.value.duration)
  }
}

// 快退
const skipBackward = () => {
  currentPlayTime.value = Math.max(currentPlayTime.value - 10, 0)
}

// 下载音乐
const downloadMusic = (creation) => {
  // 模拟下载链接
  const link = document.createElement('a')
  link.href = '#'
  link.download = `AI音乐_${creation.toolName}_${Date.now()}.mp3`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  alert('音乐下载开始（模拟）')
}

// 删除创作
const deleteCreation = (id) => {
  if (confirm('确定要删除这条创作记录吗？')) {
    creations.value = creations.value.filter(item => item.id !== id)
    if (playingMusic.value && playingMusic.value.id === id) {
      playingMusic.value = null
      isPlaying.value = false
      currentPlayTime.value = 0
      toggleLyricsInDialog.value = false
      if (playInterval.value) {
        clearInterval(playInterval.value)
      }
    }
  }
}

// 处理生成事件
const handleGenerate = (data) => {
  // 模拟生成结果
  const coverImages = [
    'https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=400&h=300&fit=crop',
    'https://images.unsplash.com/photo-1511379938547-c1f69419868d?w=400&h=300&fit=crop',
    'https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4?w=400&h=300&fit=crop',
    'https://images.unsplash.com/photo-1508700115892-45ecd05ae2ad?w=400&h=300&fit=crop',
    'https://images.unsplash.com/photo-1518609878373-06d740f60d8b?w=400&h=300&fit=crop'
  ]
  
  const newCreation = {
    id: Date.now().toString(),
    toolName: data.toolName,
    tool: data.tool,
    model: data.model,
    version: data.version,
    mode: data.mode,
    duration: data.duration,
    hasLyrics: data.hasLyrics,
    lyrics: data.lyrics,
    powerCost: data.powerCost,
    type: 'music',
    coverImage: coverImages[Math.floor(Math.random() * coverImages.length)],
    createdAt: new Date().toISOString()
  }
  
  // 添加模式特定的字段
  if (data.mode === 'simple') {
    newCreation.prompt = data.prompt
    newCreation.isInstrumental = data.isInstrumental
  } else {
    newCreation.musicStyle = data.musicStyle
    newCreation.emotion = data.emotion
    newCreation.singerGender = data.singerGender
  }
  
  creations.value.unshift(newCreation)
  console.log('音乐生成完成:', data)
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
      toolName: '音乐生成',
      tool: 'music-generate',
      model: 'musiclm',
      version: 'v1',
      mode: 'simple',
      prompt: '轻松愉快的流行音乐，适合早晨听',
      duration: 60,
      hasLyrics: true,
      lyrics: `Verse 1:\n阳光洒在窗前\n新的一天开始\n带着希望出发\n追逐心中的梦想\n\nChorus:\n向前走，不回头\n相信自己能够\n创造美好的明天\n未来就在前方`,
      isInstrumental: false,
      type: 'music',
      coverImage: 'https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=400&h=300&fit=crop',
      createdAt: new Date(Date.now() - 3600000).toISOString(),
      powerCost: 45
    },
    {
      id: '2',
      toolName: '音乐生成',
      tool: 'music-generate',
      model: 'suno',
      version: 'v2',
      mode: 'advanced',
      musicStyle: 'chinese',
      emotion: 'romantic',
      singerGender: 'female',
      duration: 180,
      hasLyrics: true,
      lyrics: `[中国风，浪漫情绪]\n\nVerse 1:\n江南烟雨中\n你撑着油纸伞\n走过青石板路\n身影渐行渐远\n\nChorus:\n相思如春雨\n绵绵不绝期\n愿化蝶双飞\n相伴到永远`,
      type: 'music',
      coverImage: 'https://images.unsplash.com/photo-1511379938547-c1f69419868d?w=400&h=300&fit=crop',
      createdAt: new Date(Date.now() - 7200000).toISOString(),
      powerCost: 70
    }
  ]
})

// 组件卸载时清理定时器
onUnmounted(() => {
  cleanupPlayer()
})
</script>

<style scoped>
.music-generate-view {
  min-height: 100vh;
  background-color: #f9fafb;
}

.line-clamp-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.truncate {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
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

/* 创作项目的高度控制 */
.border-gray-200 {
  max-height: none;
}

/* 确保内容紧凑 */
.p-4 {
  padding: 1rem;
}

/* 调整音乐项目内部间距 */
.mb-2 {
  margin-bottom: 0.5rem;
}

.mb-3 {
  margin-bottom: 0.75rem;
}

/* 对话框缩小样式 */
.max-w-md {
  max-width: 28rem; /* 448px */
}
</style>