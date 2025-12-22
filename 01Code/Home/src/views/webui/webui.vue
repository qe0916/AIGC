<template>
  <div class="min-h-screen bg-gray-100">
    <!-- 使用专门的 WebUI 导航栏，监听选项卡变化 -->
    <WebUINavbar @tab-change="handleTabChange" />
    
    <!-- 为内容添加与导航栏等高的顶部间距 -->
    <div class="pt-16">
      <div class="container mx-auto px-4 py-6">
        <div class="flex gap-6">
          <!-- 左侧参数面板 - 根据当前选项卡显示不同参数 -->
          <div class="w-80 bg-white rounded-lg shadow-sm p-4">
            <LeftParams :active-tab="currentTab" />
          </div>
          <!-- 中间主内容区 - 根据选项卡切换内容 -->
          <div class="flex-1 bg-white rounded-lg shadow-sm p-6">
            <!-- 文生图内容 -->
            <div v-if="currentTab === 'text2img'">
              <div class="mb-6">
                <h2 class="text-lg font-medium text-gray-900 mb-3">生成特定氛围图片</h2>
                <p class="text-base text-gray-700 mb-4 whitespace-pre-line">
                  蓝色人形剪影,轮廓模糊,如幽灵般透明,散发出柔和的蓝色光芒,与周围黑暗形成强烈对比。人物静静地坐在座位上,仿佛在沉思或等待, 营造出超现实、灵异的氛围。整体画面色调以深蓝和黑色为主,光影细腻,充满孤独感与未知感,带有梦境般的视觉效果。
                </p>
                <p class="text-base text-gray-800">我将为你生成一张符合要求的电影院或剧院内部图片。</p>
              </div>
              <!-- 4宫格图片区域 -->
              <div class="grid grid-cols-2 gap-4 mb-6">
                <div class="relative" v-for="i in 4" :key="i">
                  <img :src="`https://picsum.photos/300/300?${i}`" class="w-full h-40 object-cover rounded-lg" />
                  <div class="absolute top-2 left-2 bg-black/60 text-white text-xs px-2 py-1 rounded">
                    含引人不适的内容
                  </div>
                </div>
              </div>
              <!-- 底部操作按钮 -->
              <div class="flex items-center space-x-4">
                <button class="flex items-center text-sm text-gray-600 hover:text-gray-900">
                  <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7H5a2 2 0 00-2 2v9a2 2 0 002 2h14a2 2 0 002-2V9a2 2 0 00-2-2h-3m-1 4l-3 3m0 0l-3-3m3 3V4" />
                  </svg>
                  下载
                </button>
                <button class="flex items-center text-sm text-gray-600 hover:text-gray-900">
                  <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8.684 13.342C8.886 12.938 9 12.482 9 12c0-.482-.114-.938-.316-1.342m0 2.684a3 3 0 110-2.684m0 2.684l6.632 3.316m-6.632-6l6.632-3.316m0 0a3 3 0 105.367-2.684 3 3 0 00-5.367 2.684zm0 9.316a3 3 0 105.367 2.684 3 3 0 00-5.367-2.684z" />
                  </svg>
                  分享
                </button>
              </div>
            </div>
            <!-- 图生图内容 -->
            <div v-else-if="currentTab === 'img2img'">
              <div class="mb-6">
                <h2 class="text-lg font-medium text-gray-900 mb-3">图生图功能</h2>
                <p class="text-base text-gray-700 mb-4">
                  上传一张图片，AI会根据您的描述对图片进行修改和优化。
                </p>
                
                <!-- 图片上传区域 -->
                <div class="border-2 border-dashed border-gray-300 rounded-lg p-8 text-center mb-6">
                  <svg class="w-12 h-12 mx-auto text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                  </svg>
                  <p class="mt-2 text-sm text-gray-500">点击上传图片，或将图片拖拽到此处</p>
                  <button class="mt-4 px-4 py-2 bg-blue-500 text-white rounded hover:bg-blue-600 transition">
                    选择图片
                  </button>
                </div>
              </div>
            </div>
            <!-- 超清放大内容 -->
            <div v-else-if="currentTab === 'upscale'">
              <div class="mb-6">
                <h2 class="text-lg font-medium text-gray-900 mb-3">超清放大功能</h2>
                <p class="text-base text-gray-700 mb-4">
                  将低分辨率图片放大并增强细节，获得高质量的超清图像。
                </p>
                
                <!-- 对比展示 -->
                <div class="grid grid-cols-2 gap-6 mb-6">
                  <div>
                    <h3 class="text-md font-medium mb-2">原图</h3>
                    <img src="https://picsum.photos/200/200?5" class="w-full h-40 object-cover rounded-lg" />
                  </div>
                  <div>
                    <h3 class="text-md font-medium mb-2">放大后</h3>
                    <img src="https://picsum.photos/400/400?5" class="w-full h-40 object-cover rounded-lg" />
                  </div>
                </div>
              </div>
            </div>
            <!-- 后期处理内容（增强版） -->
            <div v-else-if="currentTab === 'postProcess'">
              <div class="mb-6">
                <h2 class="text-lg font-medium text-gray-900 mb-3">后期处理功能</h2>
                <p class="text-base text-gray-700 mb-4">
                  多维度图片优化，支持特效叠加、色彩调整、细节增强，打造专业级视觉效果
                </p>
                
                <!-- 图片上传区域 -->
                <div class="border-2 border-dashed border-gray-300 rounded-lg p-6 text-center mb-6">
                  <svg class="w-10 h-10 mx-auto text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                  </svg>
                  <p class="mt-2 text-sm text-gray-500">上传需要处理的图片（支持JPG/PNG/WEBP格式）</p>
                  <button class="mt-3 px-4 py-2 bg-blue-500 text-white rounded hover:bg-blue-600 transition text-sm">
                    选择图片
                  </button>
                </div>
                
                <!-- 处理效果预览 -->
                <div class="grid grid-cols-2 gap-6 mb-8">
                  <div class="bg-gray-50 rounded-lg p-4">
                    <h3 class="text-md font-medium mb-3 flex items-center">
                      <span class="w-3 h-3 bg-gray-400 rounded-full mr-2"></span>
                      原图预览
                    </h3>
                    <div class="aspect-video bg-gray-100 rounded-lg flex items-center justify-center overflow-hidden">
                      <img src="https://picsum.photos/600/400?30" class="w-full h-full object-contain" alt="原图" />
                    </div>
                    <div class="mt-3 text-sm text-gray-500 text-center">
                      尺寸: 1280×720 | 大小: 1.2MB
                    </div>
                  </div>
                  <div class="bg-gray-50 rounded-lg p-4">
                    <h3 class="text-md font-medium mb-3 flex items-center">
                      <span class="w-3 h-3 bg-blue-500 rounded-full mr-2"></span>
                      处理后预览
                    </h3>
                    <div class="aspect-video bg-gray-100 rounded-lg flex items-center justify-center overflow-hidden">
                      <img src="https://picsum.photos/600/400?31" class="w-full h-full object-contain" alt="处理后图片" />
                    </div>
                    <div class="mt-3 text-sm text-gray-500 text-center">
                      已应用: 丁达尔效应 + 电影级调色 + 细节增强
                    </div>
                  </div>
                </div>
                
                <!-- 批量处理队列 -->
                <div class="mb-6 border rounded-lg overflow-hidden">
                  <div class="bg-gray-50 px-4 py-3 border-b flex justify-between items-center">
                    <h3 class="text-sm font-medium text-gray-700">处理队列 (1/5)</h3>
                    <button class="text-xs text-blue-500 hover:underline">清空队列</button>
                  </div>
                  <div class="p-4">
                    <div class="flex items-center gap-3">
                      <img src="https://picsum.photos/80/80?32" class="w-12 h-12 object-cover rounded" alt="队列图片" />
                      <div class="flex-1 min-w-0">
                        <p class="text-sm font-medium text-gray-900 truncate">IMG_20250512.jpg</p>
                        <p class="text-xs text-gray-500">等待处理 · 丁达尔效应 + 细节增强</p>
                      </div>
                      <button class="text-xs text-red-500 hover:text-red-700">删除</button>
                    </div>
                  </div>
                </div>
                
                <!-- 底部操作按钮 -->
                <div class="flex justify-end space-x-3">
                  <button class="px-4 py-2 border border-gray-300 rounded text-sm text-gray-700 hover:bg-gray-50 transition">
                    预览全部
                  </button>
                  <button class="px-4 py-2 bg-gray-800 text-white rounded text-sm hover:bg-gray-700 transition">
                    开始处理
                  </button>
                  <button class="px-4 py-2 bg-blue-500 text-white rounded text-sm hover:bg-blue-600 transition">
                    批量导出
                  </button>
                </div>
              </div>
            </div>
            <!-- 模型库内容 -->
            <div v-else-if="currentTab === 'model'">
              <div class="mb-6">
                <h2 class="text-lg font-medium text-gray-900 mb-3">模型库</h2>
                <p class="text-base text-gray-700 mb-6">
                  热门AI模型推荐，点击模型可直接使用对应的风格参数
                </p>
                
                <!-- 模型筛选栏 -->
                <div class="flex flex-wrap gap-4 mb-6">
                  <select class="px-3 py-2 border rounded text-sm focus:outline-none focus:ring-1 focus:ring-blue-500">
                    <option value="">全部风格</option>
                    <option value="anime">二次元</option>
                    <option value="ancient">古风</option>
                    <option value="cyberpunk">赛博朋克</option>
                    <option value="realistic">写实</option>
                    <option value="sci-fi">科幻</option>
                  </select>
                  <select class="px-3 py-2 border rounded text-sm focus:outline-none focus:ring-1 focus:ring-blue-500">
                    <option value="">全部类型</option>
                    <option value="character">角色生成</option>
                    <option value="scene">场景生成</option>
                    <option value="illustration">插画创作</option>
                    <option value="photography">照片生成</option>
                  </select>
                  <select class="px-3 py-2 border rounded text-sm focus:outline-none focus:ring-1 focus:ring-blue-500">
                    <option value="">排序方式</option>
                    <option value="hot">热度优先</option>
                    <option value="new">最新上线</option>
                    <option value="rating">评分最高</option>
                  </select>
                  <div class="flex-1 max-w-md relative">
                    <input 
                      type="text" 
                      placeholder="搜索模型名称或描述" 
                      class="w-full px-3 py-2 pl-10 border rounded text-sm focus:outline-none focus:ring-1 focus:ring-blue-500"
                    >
                    <svg class="w-4 h-4 absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
                    </svg>
                  </div>
                </div>
                
                <!-- 热门模型展示（网格布局） -->
                <div class="grid grid-cols-3 gap-6">
                  <div v-for="(model, index) in hotModels" :key="index" class="model-card border rounded-lg overflow-hidden hover:shadow-md transition-all duration-300">
                    <div class="relative">
                      <img :src="model.imgUrl" class="w-full h-48 object-cover" :alt="model.name" />
                      <div class="absolute top-3 left-3">
                        <span class="bg-blue-500 text-white text-xs px-2 py-1 rounded-full">{{ model.style }}</span>
                      </div>
                      <div class="absolute top-3 right-3">
                        <span class="bg-white/80 text-gray-800 text-xs px-2 py-1 rounded-full flex items-center">
                          <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.364 1.118l1.518 4.674c.3.921-.755 1.688-1.54 1.118l-3.976-2.888a1 1 0 00-1.175 0l-3.976 2.888c-.784.57-1.838-.197-1.539-1.118l1.518-4.674a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z" />
                          </svg>
                          {{ model.rating }}
                        </span>
                      </div>
                    </div>
                    <div class="p-4">
                      <h3 class="font-medium text-gray-900 mb-1">{{ model.name }}</h3>
                      <p class="text-sm text-gray-500 mb-3 line-clamp-2">{{ model.desc }}</p>
                      <div class="flex justify-between items-center">
                        <div class="flex items-center text-xs text-gray-400">
                          <span class="flex items-center mr-3">
                            <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
                              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z" />
                            </svg>
                            {{ model.useCount }}
                          </span>
                          <span class="flex items-center">
                            <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
                            </svg>
                            {{ model.updateTime }}
                          </span>
                        </div>
                        <button class="px-3 py-1 text-sm bg-blue-500 text-white rounded hover:bg-blue-600 transition">
                          立即使用
                        </button>
                      </div>
                    </div>
                  </div>
                </div>
                
                <!-- 分页 -->
                <div class="flex justify-center mt-8">
                  <div class="flex items-center gap-2">
                    <button class="w-8 h-8 flex items-center justify-center border rounded text-sm text-gray-700 hover:bg-gray-50 disabled:opacity-50" disabled>
                      <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7" />
                      </svg>
                    </button>
                    <button class="w-8 h-8 flex items-center justify-center border bg-blue-500 text-white rounded text-sm">1</button>
                    <button class="w-8 h-8 flex items-center justify-center border rounded text-sm text-gray-700 hover:bg-gray-50">2</button>
                    <button class="w-8 h-8 flex items-center justify-center border rounded text-sm text-gray-700 hover:bg-gray-50">3</button>
                    <button class="w-8 h-8 flex items-center justify-center border rounded text-sm text-gray-700 hover:bg-gray-50">
                      <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
                      </svg>
                    </button>
                  </div>
                </div>
              </div>
            </div>
            <!-- 其他选项卡内容占位 -->
            <div v-else>
              <div class="mb-6">
                <h2 class="text-lg font-medium text-gray-900 mb-3">{{ getTabTitle(currentTab) }}</h2>
                <p class="text-base text-gray-700 mb-4">
                  此功能正在开发中...
                </p>
                <div class="bg-gray-100 rounded-lg p-8 text-center">
                  <p class="text-gray-500">功能即将上线，敬请期待</p>
                </div>
              </div>
            </div>
          </div>
          <!-- 右侧灵感库/历史记录 -->
          <div class="w-80">
            <RightInspiration />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>
<script setup>
import { ref } from 'vue'
import WebUINavbar from '@/components/layout/WebUINavbar.vue'
import LeftParams from '@/components/WebUI/left-params.vue'
import RightInspiration from '@/components/WebUI/right.vue'

const currentTab = ref('text2img') // 当前激活的选项卡

// 热门模型数据（增强版）
const hotModels = ref([
  {
    id: 1,
    name: "二次元风格模型 V3.2",
    desc: "萌系二次元角色生成，支持多种画风切换，色彩鲜艳，细节丰富，支持自定义表情和动作",
    imgUrl: "https://picsum.photos/400/300?20",
    style: "二次元",
    type: "角色生成",
    rating: 4.9,
    useCount: "125.8W",
    updateTime: "2025-12-01"
  },
  {
    id: 2,
    name: "古风写实模型 Pro",
    desc: "传统水墨风格与现代写实结合，意境悠远，支持山水、人物、建筑等多种古风场景生成",
    imgUrl: "https://picsum.photos/400/300?21",
    style: "古风",
    type: "场景生成",
    rating: 4.8,
    useCount: "98.6W",
    updateTime: "2025-11-28"
  },
  {
    id: 3,
    name: "赛博朋克霓虹模型",
    desc: "未来科技感十足，霓虹色调鲜明，支持城市夜景、机械改造、科幻场景等生成",
    imgUrl: "https://picsum.photos/400/300?22",
    style: "赛博朋克",
    type: "场景生成",
    rating: 4.7,
    useCount: "89.3W",
    updateTime: "2025-11-25"
  },
  {
    id: 4,
    name: "治愈系插画模型",
    desc: "柔和色调，温暖氛围，支持动物、风景、生活场景等治愈系插画生成，笔触细腻",
    imgUrl: "https://picsum.photos/400/300?23",
    style: "治愈系",
    type: "插画创作",
    rating: 4.9,
    useCount: "76.5W",
    updateTime: "2025-11-20"
  },
  {
    id: 5,
    name: "科幻机甲模型 X",
    desc: "硬核机械设计，细节丰富，支持机甲角色、武器、载具等生成，金属质感逼真",
    imgUrl: "https://picsum.photos/400/300?24",
    style: "科幻",
    type: "角色生成",
    rating: 4.6,
    useCount: "68.2W",
    updateTime: "2025-11-18"
  },
  {
    id: 6,
    name: "照片级写实模型 Ultra",
    desc: "超高清质感，真假难辨，支持人像、风景、产品等照片生成，支持8K分辨率输出",
    imgUrl: "https://picsum.photos/400/300?25",
    style: "写实",
    type: "照片生成",
    rating: 4.9,
    useCount: "112.4W",
    updateTime: "2025-11-15"
  }
])

// 处理选项卡变化
const handleTabChange = (tabName) => {
  currentTab.value = tabName
  console.log('切换到选项卡:', tabName)
}

// 获取选项卡标题
const getTabTitle = (tab) => {
  const titles = {
    'text2img': '文生图',
    'img2img': '图生图',
    'upscale': '超清放大',
    'postProcess': '后期处理',
    'model': '模型库',
    'inpaint': 'Inpaint'
  }
  return titles[tab] || tab
}
</script>
<style scoped>
/* 基础样式 */
button {
  cursor: pointer;
}
input[type="number"]::-webkit-outer-spin-button,
input[type="number"]::-webkit-inner-spin-button {
  -webkit-appearance: none;
  margin: 0;
}
/* 适配4宫格图片布局 */
.grid-cols-2 {
  grid-template-columns: repeat(2, 1fr);
}
/* 模型库网格布局 */
.grid-cols-3 {
  grid-template-columns: repeat(3, 1fr);
}
/* 适配RightInspiration组件内部样式 */
:deep(.grid-cols-2) {
  grid-template-columns: repeat(2, 1fr);
}
:deep(.btn) {
  background-color: #409eff;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.2s;
}
:deep(.btn:hover) {
  background-color: #337ecc;
}
:deep(.btn.bg-gray-500) {
  background-color: #666;
}
:deep(.btn.bg-gray-500:hover) {
  background-color: #555;
}
:deep(.btn.bg-red-500) {
  background-color: #f56c6c;
}
:deep(.btn.bg-red-500:hover) {
  background-color: #e64949;
}
/* 模型卡片样式 */
.model-card {
  transition: all 0.3s ease;
}
.model-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 10px 20px rgba(0,0,0,0.08);
}
/* 后期处理样式 */
.aspect-video {
  aspect-ratio: 16 / 9;
}

.line-clamp-2 {
  display: -webkit-box;
  display: -moz-box;
  display: -ms-box;
  display: box;
  -webkit-line-clamp: 2;
  -moz-line-clamp: 2;
  -ms-line-clamp: 2;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  -moz-box-orient: vertical;
  -ms-box-orient: vertical;
  box-orient: vertical;
  overflow: hidden;
}
/* 响应式调整 */
@media (max-width: 1024px) {
  .grid-cols-3 {
    grid-template-columns: repeat(2, 1fr);
  }
}
@media (max-width: 768px) {
  .grid-cols-3, .grid-cols-2 {
    grid-template-columns: 1fr;
  }
}
</style>