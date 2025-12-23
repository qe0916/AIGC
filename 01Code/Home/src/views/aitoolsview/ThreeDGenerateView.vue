<template>
  <div class="three-d-generate-view">
    <!-- 导航栏 -->
    <Navbar />
    
    <div class="pt-16">
      <div class="container mx-auto px-4 py-8">
        <!-- 工具标题 -->
        <div class="mb-8">
          <h1 class="text-3xl font-bold text-gray-900">{{ currentToolName || '3D生成' }}</h1>
          <p class="text-gray-600 mt-2">{{ currentToolDescription || '文生3D、图生3D等多种3D模型创作' }}</p>
        </div>
        
        <!-- 主内容区 -->
        <div class="flex gap-8">
          <!-- 左侧功能区 -->
          <div class="flex-1">
            <!-- 使用组件 -->
            <ThreeDGenerate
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
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 10l-2 1m0 0l-2-1m2 1v2.5M20 7l-2 1m2-1l-2-1m2 1v2.5M14 4l-2-1-2 1M4 7l2-1M4 7l2 1M4 7v2.5M12 21l-2-1m2 1l2-1m-2 1v-2.5M6 18l-2-1v-2.5M18 18l2-1v-2.5"/>
                  </svg>
                  <p class="mt-2">暂无创作记录</p>
                  <p class="text-sm mt-1">开始生成您的第一个3D模型吧</p>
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
                              v-for="(img, index) in creation.referenceImages.slice(0, 4)"
                              :key="index"
                              class="w-8 h-8 rounded overflow-hidden border border-gray-200"
                            >
                              <img :src="img.url || img" class="w-full h-full object-cover">
                            </div>
                            <span v-if="creation.referenceImages.length > 4" class="text-xs text-gray-500 self-center">
                              +{{ creation.referenceImages.length - 4 }}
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
                    
                    <!-- 3D模型内容 -->
                    <div class="mb-4">
                      <div class="text-xs text-gray-500 mb-1">生成内容</div>
                      <div
                        class="relative group cursor-pointer"
                        @click="view3DModel(creation)"
                      >
                        <!-- 3D模型封面图 -->
                        <img
                          :src="creation.thumbnail || 'https://images.unsplash.com/photo-1581094794329-c8112a89af12?w=400&h=300&fit=crop'"
                          :alt="creation.prompt"
                          class="w-full h-40 object-cover rounded-lg"
                        />
                        
                        <!-- 3D模型图标 -->
                        <div class="absolute inset-0 bg-black bg-opacity-30 group-hover:bg-opacity-40 transition-all duration-200 rounded-lg flex items-center justify-center">
                          <div class="bg-white bg-opacity-90 rounded-full p-3">
                            <svg class="w-8 h-8 text-blue-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 10l-2 1m0 0l-2-1m2 1v2.5M20 7l-2 1m2-1l-2-1m2 1v2.5M14 4l-2-1-2 1M4 7l2-1M4 7l2 1M4 7v2.5M12 21l-2-1m2 1l2-1m-2 1v-2.5M6 18l-2-1v-2.5M18 18l2-1v-2.5"/>
                            </svg>
                          </div>
                        </div>
                        
                        <!-- 模型信息 -->
                        <div class="absolute bottom-2 left-2 right-2 flex justify-between text-xs text-white">
                          <div class="bg-black bg-opacity-60 px-2 py-1 rounded">
                            面数: {{ getFaceCountLabel(creation.faceCount) }}
                          </div>
                          <div class="bg-black bg-opacity-60 px-2 py-1 rounded">
                            {{ creation.modelFormat?.toUpperCase() || 'GLB' }}
                          </div>
                        </div>
                        
                        <!-- 悬停操作按钮 -->
                        <div class="absolute inset-0 bg-black bg-opacity-0 group-hover:bg-opacity-40 transition-all duration-200 rounded-lg flex items-center justify-center opacity-0 group-hover:opacity-100">
                          <div class="flex space-x-2">
                            <button
                              @click.stop="downloadModel(creation)"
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
    
    <!-- 3D模型查看器对话框 -->
    <div v-if="viewing3DModel" class="fixed inset-0 bg-black bg-opacity-75 flex items-center justify-center z-50">
      <div class="relative w-full max-w-4xl mx-4 bg-white rounded-lg overflow-hidden">
        <!-- 3D模型查看器容器 -->
        <div class="h-96 bg-gray-800 relative">
          <!-- 这里应该集成一个3D模型查看器，如three.js -->
          <div class="absolute inset-0 flex items-center justify-center">
            <div class="text-center text-white">
              <svg class="w-16 h-16 mx-auto mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 10l-2 1m0 0l-2-1m2 1v2.5M20 7l-2 1m2-1l-2-1m2 1v2.5M14 4l-2-1-2 1M4 7l2-1M4 7l2 1M4 7v2.5M12 21l-2-1m2 1l2-1m-2 1v-2.5M6 18l-2-1v-2.5M18 18l2-1v-2.5"/>
              </svg>
              <p class="text-lg font-medium">3D模型预览</p>
              <p class="text-sm text-gray-300 mt-1">支持旋转、缩放、平移查看</p>
              
              <!-- 控制按钮 -->
              <div class="mt-6 flex justify-center space-x-4">
                <button
                  @click="rotateModel('left')"
                  class="px-4 py-2 bg-blue-600 hover:bg-blue-700 rounded-lg text-white text-sm"
                >
                  ← 旋转
                </button>
                <button
                  @click="zoomModel('in')"
                  class="px-4 py-2 bg-blue-600 hover:bg-blue-700 rounded-lg text-white text-sm"
                >
                  + 放大
                </button>
                <button
                  @click="zoomModel('out')"
                  class="px-4 py-2 bg-blue-600 hover:bg-blue-700 rounded-lg text-white text-sm"
                >
                  - 缩小
                </button>
                <button
                  @click="rotateModel('right')"
                  class="px-4 py-2 bg-blue-600 hover:bg-blue-700 rounded-lg text-white text-sm"
                >
                  旋转 →
                </button>
              </div>
            </div>
          </div>
          
          <!-- 模型信息 -->
          <div class="absolute top-4 left-4 bg-black bg-opacity-70 text-white text-sm px-3 py-2 rounded">
            <div>模型: {{ viewing3DModel.toolName }}</div>
            <div>面数: {{ getFaceCountLabel(viewing3DModel.faceCount) }}</div>
            <div>格式: {{ viewing3DModel.modelFormat?.toUpperCase() || 'GLB' }}</div>
          </div>
        </div>
        
        <!-- 模型详细信息 -->
        <div class="p-4 bg-gray-50">
          <h3 class="font-medium text-gray-900 mb-2">{{ viewing3DModel.prompt }}</h3>
          <div class="grid grid-cols-2 gap-4 text-sm text-gray-600">
            <div>
              <span class="font-medium">生成模式:</span> {{ viewing3DModel.mode === 'text2three' ? '文生3D' : '图生3D' }}
            </div>
            <div>
              <span class="font-medium">模型类型:</span> {{ viewing3DModel.model }}
            </div>
            <div>
              <span class="font-medium">风格:</span> {{ viewing3DModel.style || '未指定' }}
            </div>
            <div>
              <span class="font-medium">包含纹理:</span> {{ viewing3DModel.includeTextures ? '是' : '否' }}
            </div>
          </div>
        </div>
        
        <button
          @click="viewing3DModel = null"
          class="absolute top-4 right-4 p-2 bg-black bg-opacity-50 text-white rounded-full hover:bg-opacity-70"
        >
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
          </svg>
        </button>
        
        <!-- 底部操作按钮 -->
        <div class="p-4 border-t border-gray-200 flex justify-between">
          <button
            @click="downloadModel(viewing3DModel)"
            class="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 flex items-center"
          >
            <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
            </svg>
            下载模型
          </button>
          <button
            @click="viewing3DModel = null"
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
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import Navbar from '@/components/layout/Navbar.vue'
import Footer from '@/components/layout/Footer.vue'
import ThreeDGenerate from '@/components/aitools/tools/ThreeDGenerate.vue'

const route = useRoute()

// 数据
const activeCategory = ref('all')
const viewing3DModel = ref(null)
const creations = ref([])

// 从路由参数获取当前选中的工具
const currentToolId = computed(() => route.params.toolId || '3d-generate')
const currentToolName = computed(() => route.query.toolName || '')
const currentToolDescription = computed(() => route.query.toolDescription || '')

// 创作分类
const creationCategories = [
  { id: 'all', name: '全部' },
  { id: '3d', name: '3D模型' },
  { id: 'image', name: '图片' },
  { id: 'video', name: '视频' },
  { id: 'music', name: '音乐' }
]

// 过滤创作记录
const filteredCreations = computed(() => {
  if (activeCategory.value === 'all') {
    return creations.value
  }
  return creations.value.filter(item => item.type === activeCategory.value)
})

// 获取面数标签
const getFaceCountLabel = (faceCount) => {
  const map = {
    '1.5m': '1.5M',
    '1m': '1M',
    '500k': '500K',
    '50k': '50K'
  }
  return map[faceCount] || faceCount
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

// 查看3D模型
const view3DModel = (creation) => {
  viewing3DModel.value = creation
}

// 旋转模型（模拟）
const rotateModel = (direction) => {
  console.log(`旋转模型: ${direction}`)
  alert(`模型正在${direction === 'left' ? '向左' : '向右'}旋转`)
}

// 缩放模型（模拟）
const zoomModel = (direction) => {
  console.log(`缩放模型: ${direction}`)
  alert(`模型正在${direction === 'in' ? '放大' : '缩小'}`)
}

// 下载模型
const downloadModel = (creation) => {
  // 模拟下载链接
  const link = document.createElement('a')
  link.href = '#'
  link.download = `3D模型_${creation.toolName}_${Date.now()}.${creation.modelFormat || 'glb'}`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
  alert('3D模型下载开始（模拟）')
}

// 删除创作
const deleteCreation = (id) => {
  if (confirm('确定要删除这条创作记录吗？')) {
    creations.value = creations.value.filter(item => item.id !== id)
    viewing3DModel.value = null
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
  const newCreation = {
    id: Date.now().toString(),
    toolName: data.toolName,
    tool: data.tool,
    model: data.model,
    version: data.version,
    prompt: data.prompt,
    mode: data.mode,
    faceCount: data.faceCount,
    style: data.style,
    modelFormat: data.modelFormat,
    includeTextures: data.includeTextures,
    content: '#', // 实际应该是模型文件URL
    thumbnail: 'https://images.unsplash.com/photo-1581094794329-c8112a89af12?w=400&h=300&fit=crop',
    type: '3d',
    referenceImages: data.uploadedImages || [],
    createdAt: new Date().toISOString(),
    powerCost: data.powerCost
  }
  
  creations.value.unshift(newCreation)
  console.log('3D生成完成:', data)
}

// 初始化加载示例数据
onMounted(() => {
  // 加载示例创作记录
  creations.value = [
    {
      id: '1',
      toolName: '3D生成',
      tool: '3d-generate',
      model: 'shap-e',
      version: 'v1',
      prompt: '未来主义机器人，金属质感，蓝色发光线条',
      mode: 'text2three',
      faceCount: '500k',
      style: 'realistic',
      modelFormat: 'glb',
      includeTextures: true,
      content: '#',
      thumbnail: 'https://images.unsplash.com/photo-1581094794329-c8112a89af12?w=400&h=300&fit=crop',
      type: '3d',
      referenceImages: [],
      createdAt: new Date(Date.now() - 3600000).toISOString(),
      powerCost: 65
    },
    {
      id: '2',
      toolName: '3D生成',
      tool: '3d-generate',
      model: 'dreamfusion',
      version: 'v2',
      prompt: '卡通风格的小猫模型',
      mode: 'img2three',
      faceCount: '1m',
      modelFormat: 'fbx',
      includeTextures: true,
      content: '#',
      thumbnail: 'https://images.unsplash.com/photo-1573865526739-10659fec78a5?w=400&h=300&fit=crop',
      type: '3d',
      referenceImages: [
        { url: 'https://picsum.photos/100/100?random=1', viewType: 'front' },
        { url: 'https://picsum.photos/100/100?random=2', viewType: 'side' }
      ],
      createdAt: new Date(Date.now() - 7200000).toISOString(),
      powerCost: 85
    }
  ]
})
</script>

<style scoped>
.three-d-generate-view {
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