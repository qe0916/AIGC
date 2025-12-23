<template>
  <div class="image-generate-view">
    <!-- 导航栏 -->
    <Navbar />
    
    <div class="pt-16">
      <div class="container mx-auto px-4 py-8">
        <!-- 工具标题 -->
        <div class="mb-8">
          <h1 class="text-3xl font-bold text-gray-900">{{ currentToolName || '图片生成' }}</h1>
          <p class="text-gray-600 mt-2">{{ currentToolDescription || '文生图、图生图等多种图像创作' }}</p>
        </div>
        
        <!-- 主内容区 - 修改布局结构 -->
        <div class="flex gap-8">
          <!-- 左侧功能区 -->
          <div class="flex-1">
            <!-- 使用组件 -->
            <ImageGenerate
              :tool-id="currentToolId"
              :tool-name="currentToolName"
              :tool-description="currentToolDescription"
              @generate="handleGenerate"
              @tab-change="handleTabChange"
              @subtool-change="handleSubToolChange"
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
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                  </svg>
                  <p class="mt-2">暂无创作记录</p>
                  <p class="text-sm mt-1">开始生成您的第一张图片吧</p>
                </div>
                
                <!-- 创作项目列表 -->
                <div v-else class="space-y-4">
                  <div
                    v-for="creation in filteredCreations"
                    :key="creation.id"
                    class="border border-gray-200 rounded-lg p-4 hover:border-gray-300 transition-colors"
                  >
                    <!-- 工具信息和参考图 -->
                    <div class="flex items-start justify-between mb-3">
                      <div>
                        <div class="flex items-center space-x-2">
                          <span class="text-sm font-medium text-gray-700">{{ creation.toolName }}</span>
                          <span class="text-xs px-2 py-0.5 bg-gray-100 text-gray-600 rounded">{{ creation.model }} v{{ creation.version }}</span>
                        </div>
                        <div class="mt-1">
                          <!-- 参考图预览 -->
                          <div v-if="creation.referenceImages && creation.referenceImages.length > 0" class="flex space-x-1 mt-1">
                            <div
                              v-for="(img, index) in creation.referenceImages.slice(0, 3)"
                              :key="index"
                              class="w-8 h-8 rounded overflow-hidden border border-gray-200"
                              @mouseenter="hoverReferenceImage = { id: creation.id, index }"
                              @mouseleave="hoverReferenceImage = null"
                            >
                              <img :src="img" class="w-full h-full object-cover">
                            </div>
                            <span v-if="creation.referenceImages.length > 3" class="text-xs text-gray-500 self-center">
                              +{{ creation.referenceImages.length - 3 }}
                            </span>
                          </div>
                        </div>
                      </div>
                      <div class="text-xs text-gray-500">{{ formatDate(creation.createdAt) }}</div>
                    </div>
                    
                    <!-- 提示词（可复制） -->
                    <div class="mb-3">
                      <div class="flex items-center justify-between mb-1">
                        <span class="text-xs text-gray-500">提示词</span>
                        <button
                          @click="copyPrompt(creation.prompt)"
                          class="text-xs text-blue-500 hover:text-blue-700 flex items-center"
                        >
                          <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z"/>
                          </svg>
                          复制
                        </button>
                      </div>
                      <p class="text-sm text-gray-600 line-clamp-2">{{ creation.prompt }}</p>
                    </div>
                    
                    <!-- 生成内容 -->
                    <div class="mb-4">
                      <div class="text-xs text-gray-500 mb-1">生成内容</div>
                      <div
                        v-if="creation.content"
                        class="relative group cursor-pointer"
                        @click="showImagePreview(creation.content)"
                      >
                        <img
                          :src="creation.content"
                          :alt="creation.prompt"
                          class="w-full h-40 object-cover rounded-lg"
                        />
                        
                        <!-- 悬停操作按钮 -->
                        <div class="absolute inset-0 bg-black bg-opacity-0 group-hover:bg-opacity-40 transition-all duration-200 rounded-lg flex items-center justify-center opacity-0 group-hover:opacity-100">
                          <div class="flex space-x-2">
                            <button
                              @click.stop="downloadImage(creation)"
                              class="p-2 bg-white text-gray-700 rounded-full hover:bg-gray-100"
                              title="下载"
                            >
                              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
                              </svg>
                            </button>
                            <button
                              @click.stop="publishCreation(creation)"
                              class="p-2 bg-white text-gray-700 rounded-full hover:bg-gray-100"
                              title="发布"
                            >
                              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 16a4 4 0 01-.88-7.903A5 5 0 1115.9 6L16 6a5 5 0 011 9.9M9 19l3 3m0 0l3-3m-3 3V10"/>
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
    
    <!-- 图片预览对话框 -->
    <div v-if="previewImage" class="fixed inset-0 bg-black bg-opacity-75 flex items-center justify-center z-50">
      <div class="relative">
        <img :src="previewImage" class="max-w-full max-h-[90vh] object-contain">
        <button
          @click="previewImage = null"
          class="absolute top-4 right-4 p-2 bg-black bg-opacity-50 text-white rounded-full hover:bg-opacity-70"
        >
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
          </svg>
        </button>
      </div>
    </div>
    
    <!-- 参考图预览浮层 -->
    <div
      v-if="hoverReferenceImage"
      class="fixed bg-white shadow-xl rounded-lg border border-gray-200 p-2 z-40"
      :style="{
        left: hoverReferencePosition.x + 'px',
        top: hoverReferencePosition.y + 'px'
      }"
    >
      <div class="grid grid-cols-3 gap-1 max-w-48">
        <img
          v-for="(img, index) in getReferenceImages(hoverReferenceImage.id)"
          :key="index"
          :src="img"
          class="w-16 h-16 object-cover rounded"
        >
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
import ImageGenerate from '@/components/aitools/tools/ImageGenerate.vue'

const route = useRoute()

// 数据
const activeCategory = ref('all')
const previewImage = ref(null)
const hoverReferenceImage = ref(null)
const hoverReferencePosition = ref({ x: 0, y: 0 })
const creations = ref([])

// 从路由参数获取当前选中的工具
const currentToolId = computed(() => route.params.toolId || 'image-generate')
const currentToolName = computed(() => route.query.toolName || '')
const currentToolDescription = computed(() => route.query.toolDescription || '')

// 创作分类
const creationCategories = [
  { id: 'all', name: '全部' },
  { id: 'image', name: '图片' },
  { id: 'video', name: '视频' },
  { id: 'music', name: '音乐' },
  { id: '3d', name: '3D' }
]

// 过滤创作记录
const filteredCreations = computed(() => {
  if (activeCategory.value === 'all') {
    return creations.value
  }
  return creations.value.filter(item => item.type === activeCategory.value)
})

// 获取参考图片
const getReferenceImages = (creationId) => {
  const creation = creations.value.find(item => item.id === creationId)
  return creation ? creation.referenceImages || [] : []
}

// 格式化日期
const formatDate = (date) => {
  const d = new Date(date)
  return `${d.getMonth() + 1}/${d.getDate()} ${d.getHours().toString().padStart(2, '0')}:${d.getMinutes().toString().padStart(2, '0')}`
}

// 复制提示词
const copyPrompt = async (prompt) => {
  try {
    await navigator.clipboard.writeText(prompt)
    alert('提示词已复制到剪贴板')
  } catch (err) {
    console.error('复制失败:', err)
  }
}

// 显示图片预览
const showImagePreview = (imageUrl) => {
  previewImage.value = imageUrl
}

// 下载图片
const downloadImage = (creation) => {
  const link = document.createElement('a')
  link.href = creation.content
  link.download = `AI生成_${creation.toolName}_${Date.now()}.jpg`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}

// 发布创作
const publishCreation = (creation) => {
  console.log('发布创作:', creation)
  alert('发布功能开发中')
}

// 删除创作
const deleteCreation = (id) => {
  if (confirm('确定要删除这条创作记录吗？')) {
    creations.value = creations.value.filter(item => item.id !== id)
  }
}

// 重新编辑
const reEditCreation = (creation) => {
  console.log('重新编辑:', creation)
  // 这里应该将creation的数据填充到左侧编辑面板
  alert('重新编辑功能开发中')
}

// 再次生成
const generateAgain = (creation) => {
  console.log('再次生成:', creation)
  // 这里应该用同样的参数重新生成
  alert('再次生成功能开发中')
}

// 处理生成事件
const handleGenerate = (data) => {
  // 模拟生成结果
  const newCreation = {
    id: Date.now().toString(),
    toolName: data.toolName,
    tool: data.tool,
    model: data.model,
    version: data.version,
    prompt: data.prompt,
    content: 'https://picsum.photos/400/300?random=' + Math.random(),
    type: 'image',
    referenceImages: data.uploadedImages?.map(img => img.url) || [],
    createdAt: new Date().toISOString(),
    powerCost: data.powerCost
  }
  
  creations.value.unshift(newCreation)
  console.log('生成完成:', data)
}

// 处理选项卡切换
const handleTabChange = (tabId) => {
  console.log('切换选项卡:', tabId)
}

// 处理子工具切换
const handleSubToolChange = (tool) => {
  console.log('选择子工具:', tool)
}

// 监听鼠标移动，用于参考图预览浮层
const handleMouseMove = (event) => {
  if (hoverReferenceImage.value) {
    hoverReferencePosition.value = {
      x: event.clientX + 10,
      y: event.clientY + 10
    }
  }
}

// 初始化加载示例数据
onMounted(() => {
  // 添加鼠标移动监听
  document.addEventListener('mousemove', handleMouseMove)
  
  // 加载示例创作记录
  creations.value = [
    {
      id: '1',
      toolName: '图片生成',
      tool: 'image-generate',
      model: 'sd3',
      version: 'v1',
      prompt: '赛博朋克城市夜景，霓虹灯闪烁，雨后的街道倒影',
      content: 'https://picsum.photos/400/300?random=1',
      type: 'image',
      referenceImages: ['https://picsum.photos/100/100?random=1'],
      createdAt: new Date(Date.now() - 3600000).toISOString(),
      powerCost: 35
    },
    {
      id: '2',
      toolName: 'logo设计',
      tool: 'logo-design',
      model: 'dalle3',
      version: 'v2',
      prompt: '科技公司logo，简约风格，蓝色调，抽象图形',
      content: 'https://picsum.photos/400/300?random=2',
      type: 'image',
      referenceImages: ['https://picsum.photos/100/100?random=2', 'https://picsum.photos/100/100?random=3'],
      createdAt: new Date(Date.now() - 7200000).toISOString(),
      powerCost: 42
    }
  ]
})

onUnmounted(() => {
  document.removeEventListener('mousemove', handleMouseMove)
})
</script>

<style scoped>
.image-generate-view {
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