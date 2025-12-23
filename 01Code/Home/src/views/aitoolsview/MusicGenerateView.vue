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
                  >
                    <!-- 工具信息和封面图 -->
                    <div class="flex items-start justify-between mb-3">
                      <div>
                        <div class="flex items-center space-x-2">
                          <span class="text-sm font-medium text-gray-700">{{ creation.toolName }}</span>
                          <span class="text-xs px-2 py-0.5 bg-gray-100 text-gray-600 rounded">{{ creation.model }} v{{ creation.version }}</span>
                        </div>
                        <div class="mt-1 flex items-center space-x-2 text-xs text-gray-500">
                          <span>{{ creation.mode === 'simple' ? '简单模式' : '高级模式' }}</span>
                          <span>•</span>
                          <span>{{ creation.hasLyrics ? '有歌词' : '纯音乐' }}</span>
                          <span>•</span>
                          <span>{{ Math.floor(creation.duration / 60) }}:{{ (creation.duration % 60).toString().padStart(2, '0') }}</span>
                        </div>
                      </div>
                      <div class="text-xs text-gray-500">{{ formatDate(creation.createdAt) }}</div>
                    </div>
                    
                    <!-- 音乐封面图 -->
                    <div class="mb-3">
                      <div class="relative group cursor-pointer" @click="playMusic(creation)">
                        <img
                          :src="creation.coverImage"
                          :alt="creation.prompt || '音乐封面'"
                          class="w-full h-32 object-cover rounded-lg"
                        />
                        
                        <!-- 播放按钮 -->
                        <div class="absolute inset-0 bg-black bg-opacity-30 group-hover:bg-opacity-40 transition-all duration-200 rounded-lg flex items-center justify-center">
                          <div class="bg-white bg-opacity-90 rounded-full p-3">
                            <svg class="w-8 h-8 text-blue-600" fill="currentColor" viewBox="0 0 24 24">
                              <path d="M8 5v14l11-7z"/>
                            </svg>
                          </div>
                        </div>
                        
                        <!-- 悬停操作按钮 -->
                        <div class="absolute inset-0 bg-black bg-opacity-0 group-hover:bg-opacity-40 transition-all duration-200 rounded-lg flex items-center justify-center opacity-0 group-hover:opacity-100">
                          <div class="flex space-x-2">
                            <button
                              @click.stop="downloadMusic(creation)"
                              class="p-2 bg-white text-gray-700 rounded-full hover:bg-gray-100"
                              title="下载"
                            >
                              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
                              </svg>
                            </button>
                            <button
                              @click.stop="deleteCreation(creation.id)"
                              class="p-2 bg-white text-red-600 rounded-full hover:bg-red-50"
                              title="删除"
                            >
                              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"/>
                              </svg>
                            </button>
                          </div>
                        </div>
                      </div>
                    </div>
                    
                    <!-- 提示词/描述 -->
                    <div class="mb-3">
                      <p class="text-sm text-gray-600 line-clamp-2">
                        <span v-if="creation.mode === 'simple' && creation.prompt">{{ creation.prompt }}</span>
                        <span v-else-if="creation.mode === 'advanced'">
                          {{ getMusicStyleLabel(creation.musicStyle) }} • {{ getEmotionLabel(creation.emotion) }}
                        </span>
                      </p>
                    </div>
                    
                    <!-- 歌词预览 -->
                    <div v-if="creation.hasLyrics && creation.lyrics" class="mb-3">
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
                        class="text-xs text-gray-600 bg-gray-50 p-2 rounded max-h-32 overflow-y-auto"
                      >
                        <pre class="whitespace-pre-line">{{ creation.lyrics }}</pre>
                      </div>
                      <div v-else class="text-xs text-gray-500 italic">
                        点击展开查看歌词...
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
                        @click="generateAgain(creation)"
                        class="px-3 py-1.5 text-sm text-green-600 hover:text-green-800 flex items-center"
                      >
                        <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"/>
                        </svg>
                        再次生成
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
    
    <!-- 音乐播放对话框 -->
    <div v-if="playingMusic" class="fixed inset-0 bg-black bg-opacity-75 flex items-center justify-center z-50">
      <div class="relative w-full max-w-lg mx-4 bg-white rounded-lg overflow-hidden">
        <!-- 音乐播放器 -->
        <div class="p-6">
          <!-- 封面图 -->
          <div class="mb-6">
            <img
              :src="playingMusic.coverImage"
              :alt="playingMusic.prompt || '音乐封面'"
              class="w-full h-48 object-cover rounded-lg"
            />
          </div>
          
          <!-- 音乐信息 -->
          <div class="mb-6">
            <h3 class="text-lg font-medium text-gray-900 mb-2">
              {{ playingMusic.prompt || getMusicStyleLabel(playingMusic.musicStyle) }}
            </h3>
            <div class="grid grid-cols-2 gap-4 text-sm text-gray-600">
              <div>
                <span class="font-medium">模式:</span> {{ playingMusic.mode === 'simple' ? '简单模式' : '高级模式' }}
              </div>
              <div>
                <span class="font-medium">时长:</span> {{ Math.floor(playingMusic.duration / 60) }}:{{ (playingMusic.duration % 60).toString().padStart(2, '0') }}
              </div>
              <div>
                <span class="font-medium">模型:</span> {{ playingMusic.model }} v{{ playingMusic.version }}
              </div>
              <div>
                <span class="font-medium">类型:</span> {{ playingMusic.hasLyrics ? '歌曲' : '纯音乐' }}
              </div>
            </div>
          </div>
          
          <!-- 模拟播放器控件 -->
          <div class="mb-6">
            <div class="flex items-center justify-between mb-2">
              <span class="text-sm text-gray-600">播放进度</span>
              <span class="text-sm text-gray-600">{{ formatTime(currentPlayTime) }} / {{ formatTime(playingMusic.duration) }}</span>
            </div>
            
            <!-- 进度条 -->
            <div class="relative h-2 bg-gray-200 rounded-full mb-6">
              <div 
                class="absolute h-full bg-blue-600 rounded-full"
                :style="{ width: `${(currentPlayTime / playingMusic.duration) * 100}%` }"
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
          
          <!-- 歌词显示区域 -->
          <div v-if="playingMusic.hasLyrics && playingMusic.lyrics" class="mb-6">
            <div class="text-sm font-medium text-gray-700 mb-2">歌词</div>
            <div class="text-sm text-gray-600 bg-gray-50 p-3 rounded max-h-40 overflow-y-auto">
              <pre class="whitespace-pre-line">{{ playingMusic.lyrics }}</pre>
            </div>
          </div>
        </div>
        
        <button
          @click="playingMusic = null; isPlaying = false; currentPlayTime = 0"
          class="absolute top-4 right-4 p-2 bg-black bg-opacity-50 text-white rounded-full hover:bg-opacity-70"
        >
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
          </svg>
        </button>
        
        <!-- 底部操作按钮 -->
        <div class="p-4 border-t border-gray-200 flex justify-between">
          <button
            @click="downloadMusic(playingMusic)"
            class="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 flex items-center"
          >
            <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
            </svg>
            下载音乐
          </button>
          <button
            @click="playingMusic = null; isPlaying = false; currentPlayTime = 0"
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
import { ref, computed, onMounted, onUnmounted } from 'vue'  // 添加 onUnmounted 导入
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
      if (playInterval.value) {
        clearInterval(playInterval.value)
      }
    }
  }
}

// 重新编辑
const reEditCreation = (creation) => {
  console.log('重新编辑:', creation)
  alert('重新编辑功能开发中')
}

// 再次生成
const generateAgain = (creation) => {
  console.log('再次生成:', creation)
  alert('再次生成功能开发中')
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
   line-clamp: 3;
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