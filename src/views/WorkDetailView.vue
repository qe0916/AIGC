<template>
  <div class="work-detail">
    <!-- 面包屑导航 -->
    <div class="breadcrumb mb-4">
      <span class="text-gray-500 hover:text-blue-600 cursor-pointer" @click="router.push('/')">首页</span>
      <span class="text-gray-400 mx-2">/</span>
      <span class="text-gray-500 hover:text-blue-600 cursor-pointer"
        @click="router.push('/personal-center?tab=publish')">我的发布</span>
      <span class="text-gray-400 mx-2">/</span>
      <span class="text-gray-800">{{ work.title }}</span>
    </div>

    <!-- 作品详情内容 -->
    <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
      <!-- 左侧：作品展示 -->
      <div class="md:col-span-2">
        <!-- 作品预览 -->
        <div class="bg-gray-100 rounded-lg overflow-hidden mb-4 relative">
          <!-- 加载动画 -->
          <div v-if="imageLoading" class="absolute inset-0 flex items-center justify-center bg-gray-100">
            <div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-600"></div>
          </div>
          <!-- 主图片 -->
          <img v-if="work.thumbnail" :src="work.thumbnail" :alt="work.title"
            class="w-full h-auto object-cover transition-opacity duration-300" :class="{ 'opacity-0': imageLoading }"
            @load="imageLoading = false">
          <!-- 无图片时的占位 -->
          <div v-else-if="!imageLoading" class="w-full h-96 bg-gray-200 flex items-center justify-center">
            <span class="text-gray-500">暂无预览图</span>
          </div>
        </div>

        <!-- 作品标题和描述 -->
        <div class="mb-6">
          <h1 class="text-2xl font-bold text-gray-800 mb-3">{{ work.title }}</h1>
          <p class="text-gray-600 leading-relaxed mb-4">{{ work.description }}</p>

          <!-- 作品信息标签 -->
          <div class="flex flex-wrap gap-2 mb-4">
            <span class="px-3 py-1 bg-blue-100 text-blue-600 rounded-full text-sm">{{ getCategoryLabel(work.category)
            }}</span>
            <span class="px-3 py-1 bg-gray-100 text-gray-600 rounded-full text-sm">{{ formatDate(work.createTime)
            }}</span>
          </div>

          <!-- 作品统计和操作按钮 -->
          <div class="flex flex-col md:flex-row md:items-center gap-4 mb-6">
            <!-- 作品统计 -->
            <div class="flex items-center gap-6 text-gray-500">
              <div class="flex items-center gap-1">
                <span>👁️</span>
                <span>{{ work.views }}</span>
              </div>
              <div class="flex items-center gap-1">
                <span>❤️</span>
                <span>{{ work.likes }}</span>
              </div>
              <div class="flex items-center gap-1">
                <span>💬</span>
                <span>{{ work.comments }}</span>
              </div>
            </div>
            <!-- 作品操作按钮 -->
            <div class="flex gap-3">
              <button @click="handleLike"
                class="flex items-center gap-2 px-4 py-2 rounded-full text-sm font-medium transition-all duration-200 shadow-sm hover:shadow-md"
                :class="{
                  'bg-red-100 text-red-600 hover:bg-red-200': isLiked,
                  'bg-gray-100 text-gray-600 hover:bg-gray-200': !isLiked
                }">
                <span>{{ isLiked ? '❤️' : '🤍' }}</span>
                <span>{{ isLiked ? '已点赞' : '点赞' }}</span>
              </button>
              <button @click="handleCollect"
                class="flex items-center gap-2 px-4 py-2 rounded-full text-sm font-medium transition-all duration-200 shadow-sm hover:shadow-md"
                :class="{
                  'bg-yellow-100 text-yellow-600 hover:bg-yellow-200': isCollected,
                  'bg-gray-100 text-gray-600 hover:bg-gray-200': !isCollected
                }">
                <span>{{ isCollected ? '⭐' : '☆' }}</span>
                <span>{{ isCollected ? '已收藏' : '收藏' }}</span>
              </button>
              <button @click="handleShare"
                class="flex items-center gap-2 px-4 py-2 bg-gray-100 text-gray-600 rounded-full text-sm font-medium transition-all duration-200 shadow-sm hover:shadow-md hover:bg-gray-200">
                <span>📤</span>
                <span>分享</span>
              </button>
            </div>
          </div>
        </div>

        <!-- 评论区 -->
        <div class="mt-8">
          <h3 class="text-xl font-semibold text-gray-800 mb-4">评论区</h3>

          <!-- 评论输入框 -->
          <div class="mb-6">
            <textarea v-model="commentText" placeholder="写下你的评论..."
              class="w-full border border-gray-200 rounded-lg p-3 focus:outline-none focus:ring-2 focus:ring-blue-500"
              rows="3"></textarea>
            <div class="flex justify-end mt-2">
              <button @click="submitComment"
                class="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 transition-colors">
                发布评论
              </button>
            </div>
          </div>

          <!-- 评论列表 -->
          <div class="comments-list">
            <div v-if="comments.length === 0" class="text-center text-gray-500 py-6">
              暂无评论
            </div>
            <div v-else class="space-y-4">
              <div v-for="comment in comments" :key="comment.id" class="border-b border-gray-100 pb-4">
                <div class="flex gap-3">
                  <div class="w-8 h-8 rounded-full bg-gray-200 flex items-center justify-center text-gray-600">
                    {{ comment.author.charAt(0) }}
                  </div>
                  <div class="flex-1">
                    <div class="flex justify-between items-center">
                      <span class="font-medium text-gray-800">{{ comment.author }}</span>
                      <span class="text-xs text-gray-500">{{ formatDate(comment.createTime) }}</span>
                    </div>
                    <p class="text-gray-600 mt-1">{{ comment.content }}</p>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧：作者信息和相关作品 -->
      <div class="md:col-span-1">
        <!-- 作者信息 -->
        <div
          class="bg-white border border-gray-100 rounded-lg p-5 mb-6 shadow-sm transition-all duration-200 hover:shadow-md">
          <div class="flex items-center gap-4">
            <!-- 作者头像 -->
            <div class="relative w-16 h-16 flex-shrink-0">
              <div
                class="w-full h-full rounded-full bg-gradient-to-br from-blue-400 to-purple-500 flex items-center justify-center text-white font-medium text-xl shadow-md">
                {{ work.author ? work.author.charAt(0).toUpperCase() : 'A' }}
              </div>
              <!-- 认证标识 -->
              <div
                class="absolute -bottom-1 -right-1 w-5 h-5 bg-green-500 rounded-full flex items-center justify-center">
                <div class="w-3 h-3 bg-white rounded-full"></div>
              </div>
            </div>

            <div class="flex-1 min-w-0">
              <div class="flex items-center gap-2 mb-1">
                <h4 class="font-semibold text-gray-800">{{ work.author || '未知作者' }}</h4>
                <span class="text-xs bg-blue-100 text-blue-600 px-2 py-0.5 rounded-full">创作者</span>
              </div>
              <p class="text-xs text-gray-500 mb-2">发布于 {{ formatDate(work.createTime) }}</p>

              <!-- 作者统计信息 -->
              <div class="flex gap-4 text-xs">
                <div class="flex items-center gap-1">
                  <span class="text-gray-500">作品:</span>
                  <span class="text-gray-800 font-medium">12</span>
                </div>
                <div class="flex items-center gap-1">
                  <span class="text-gray-500">粉丝:</span>
                  <span class="text-gray-800 font-medium">2.5k</span>
                </div>
                <div class="flex items-center gap-1">
                  <span class="text-gray-500">获赞:</span>
                  <span class="text-gray-800 font-medium">12.8k</span>
                </div>
              </div>
            </div>

            <!-- 关注按钮 -->
            <button
              class="px-4 py-2 border border-blue-500 text-blue-500 rounded-full text-sm font-medium hover:bg-blue-50 transition-all duration-200 shadow-sm hover:shadow-md whitespace-nowrap">
              关注
            </button>
          </div>

          <!-- 作者简介 -->
          <div class="mt-4 pt-4 border-t border-gray-100">
            <p class="text-sm text-gray-600 line-clamp-2">专注于AI艺术创作，分享高质量的生成作品和创作技巧。</p>
          </div>
        </div>

        <!-- 相关作品 -->
        <div class="bg-white border border-gray-100 rounded-lg p-4">
          <h4 class="font-medium text-gray-800 mb-3">相关作品</h4>
          <div class="grid grid-cols-1 gap-3">
            <div v-for="relatedWork in relatedWorks" :key="relatedWork.id"
              @click="router.push(`/works/${relatedWork.id}`)"
              class="flex gap-3 items-center cursor-pointer hover:bg-gray-50 p-3 rounded-lg transition-all duration-200 shadow-sm hover:shadow-md">
              <!-- 相关作品图片 -->
              <div class="relative w-20 h-20 flex-shrink-0">
                <div v-if="relatedImageLoading[relatedWork.id]"
                  class="absolute inset-0 flex items-center justify-center bg-gray-100 rounded">
                  <div class="animate-spin rounded-full h-8 w-8 border-t-2 border-b-2 border-blue-600"></div>
                </div>
                <img :src="relatedWork.thumbnail" :alt="relatedWork.title"
                  class="w-full h-full object-cover rounded transition-opacity duration-300"
                  :class="{ 'opacity-0': relatedImageLoading[relatedWork.id] }"
                  @load="relatedImageLoading[relatedWork.id] = false"
                  @error="relatedImageLoading[relatedWork.id] = false">
              </div>
              <div class="flex-1 min-w-0">
                <h5 class="text-sm font-medium text-gray-800 line-clamp-2">{{ relatedWork.title }}</h5>
                <div class="flex items-center gap-4 mt-1 text-xs text-gray-500">
                  <span>{{ relatedWork.likes }} 赞</span>
                  <span>{{ relatedWork.views }} 浏览</span>
                </div>
              </div>
            </div>
            <div v-if="relatedWorks.length === 0" class="text-center text-gray-500 py-6">
              暂无相关作品
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Navbar from '@/components/layout/Navbar.vue'
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

// 获取作品ID
const workId = computed(() => route.params.id)

// 作品数据
const work = ref({
  id: '',
  title: '加载中...',
  description: '',
  thumbnail: '',
  category: '',
  views: 0,
  likes: 0,
  comments: 0,
  createTime: new Date(),
  author: ''
})

// 图片加载状态
const imageLoading = ref(true)
const relatedImageLoading = ref({})

// 评论数据
const commentText = ref('')
const comments = ref([])

// 相关作品
const relatedWorks = ref([])

// 作品操作状态
const isLiked = ref(false)
const isCollected = ref(false)

// 分类列表
const categories = [
  { label: '作品(全部)', value: 'all' },
  { label: '图片', value: 'image' },
  { label: '视频', value: 'video' },
  { label: '音乐', value: 'music' },
  { label: '3D', value: '3d' },
  { label: '模型', value: 'model' },
  { label: '工作流', value: 'workflow' },
  { label: '笔记', value: 'note' }
]

// 模拟作品数据
const mockWorks = [
  {
    id: '1',
    title: '美丽的风景图片',
    description: '这是一张使用AI生成的美丽风景图片，展示了大自然的壮丽景色。',
    thumbnail: 'https://picsum.photos/800/400?random=1',
    category: 'image',
    views: 1234,
    likes: 89,
    comments: 12,
    createTime: new Date('2024-01-15'),
    author: 'AI创作者'
  },
  {
    id: '2',
    title: '创意视频作品',
    description: 'AI生成的创意视频，展示未来城市的景象，充满科技感和想象力。',
    thumbnail: 'https://picsum.photos/800/400?random=2',
    category: 'video',
    views: 5678,
    likes: 234,
    comments: 45,
    createTime: new Date('2024-01-14'),
    author: '创意达人'
  },
  {
    id: '3',
    title: '轻松背景音乐',
    description: 'AI创作的轻松背景音乐，适合工作学习时播放，能够帮助提高注意力。',
    thumbnail: 'https://picsum.photos/800/400?random=3',
    category: 'music',
    views: 3456,
    likes: 156,
    comments: 23,
    createTime: new Date('2024-01-13'),
    author: '音乐制作人'
  },
  {
    id: '4',
    title: '3D模型展示',
    description: 'AI生成的3D模型，精细的细节展示，可用于游戏开发和动画制作。',
    thumbnail: 'https://picsum.photos/800/400?random=4',
    category: '3d',
    views: 7890,
    likes: 345,
    comments: 67,
    createTime: new Date('2024-01-12'),
    author: '3D设计师'
  },
  // 图片分类作品
  {
    id: '5',
    title: '城市夜景',
    description: 'AI生成的城市夜景图片，灯光璀璨，充满都市魅力。',
    thumbnail: 'https://picsum.photos/800/400?random=5',
    category: 'image',
    views: 2345,
    likes: 156,
    comments: 34,
    createTime: new Date('2024-01-11'),
    author: '摄影爱好者'
  },
  {
    id: '6',
    title: '动漫角色设计',
    description: 'AI生成的动漫角色设计，精致的五官和独特的风格。',
    thumbnail: 'https://picsum.photos/800/400?random=6',
    category: 'image',
    views: 5678,
    likes: 456,
    comments: 89,
    createTime: new Date('2024-01-10'),
    author: '动漫设计师'
  },
  {
    id: '7',
    title: '抽象艺术',
    description: 'AI生成的抽象艺术作品，色彩丰富，富有表现力。',
    thumbnail: 'https://picsum.photos/800/400?random=7',
    category: 'image',
    views: 1890,
    likes: 123,
    comments: 23,
    createTime: new Date('2024-01-09'),
    author: '抽象艺术家'
  },
  // 视频分类作品
  {
    id: '8',
    title: '科技产品展示',
    description: 'AI生成的科技产品展示视频，流畅的动画和专业的效果。',
    thumbnail: 'https://picsum.photos/800/400?random=8',
    category: 'video',
    views: 8901,
    likes: 678,
    comments: 123,
    createTime: new Date('2024-01-08'),
    author: '视频制作人'
  },
  {
    id: '9',
    title: '动画短片',
    description: 'AI生成的动画短片，精彩的剧情和精美的画面。',
    thumbnail: 'https://picsum.photos/800/400?random=9',
    category: 'video',
    views: 6543,
    likes: 345,
    comments: 78,
    createTime: new Date('2024-01-07'),
    author: '动画师'
  },
  // 音乐分类作品
  {
    id: '10',
    title: '电子音乐',
    description: 'AI生成的电子音乐，动感的节奏和丰富的音效。',
    thumbnail: 'https://picsum.photos/800/400?random=10',
    category: 'music',
    views: 4567,
    likes: 234,
    comments: 56,
    createTime: new Date('2024-01-06'),
    author: '音乐制作人'
  },
  {
    id: '11',
    title: '古典音乐',
    description: 'AI生成的古典音乐，优雅的旋律和和谐的和声。',
    thumbnail: 'https://picsum.photos/800/400?random=11',
    category: 'music',
    views: 3456,
    likes: 189,
    comments: 45,
    createTime: new Date('2024-01-05'),
    author: '古典音乐家'
  },
  // 3D分类作品
  {
    id: '12',
    title: '角色模型',
    description: 'AI生成的3D角色模型，精细的细节和生动的表情。',
    thumbnail: 'https://picsum.photos/800/400?random=12',
    category: '3d',
    views: 9876,
    likes: 567,
    comments: 90,
    createTime: new Date('2024-01-04'),
    author: '3D设计师'
  },
  {
    id: '13',
    title: '场景模型',
    description: 'AI生成的3D场景模型，逼真的环境和丰富的细节。',
    thumbnail: 'https://picsum.photos/800/400?random=13',
    category: '3d',
    views: 7654,
    likes: 432,
    comments: 78,
    createTime: new Date('2024-01-03'),
    author: '场景艺术家'
  }
]

// 模拟评论数据
const mockComments = [
  {
    id: 1,
    author: '用户A',
    content: '这张图片真的太美了！',
    createTime: new Date('2024-01-15T10:00:00')
  },
  {
    id: 2,
    author: '用户B',
    content: '请问这是用什么模型生成的？',
    createTime: new Date('2024-01-15T11:30:00')
  },
  {
    id: 3,
    author: '用户C',
    content: '色彩搭配非常棒，学习了！',
    createTime: new Date('2024-01-15T14:45:00')
  }
]

// 获取作品详情
const getWorkDetail = () => {
  // 模拟API请求
  setTimeout(() => {
    const foundWork = mockWorks.find(w => w.id === workId.value)
    if (foundWork) {
      work.value = foundWork
      // 获取相关作品
      relatedWorks.value = mockWorks.filter(w => w.category === foundWork.category && w.id !== foundWork.id).slice(0, 3)
      // 初始化相关作品图片加载状态
      relatedWorks.value.forEach(work => {
        relatedImageLoading.value[work.id] = true
      })
      // 获取评论
      comments.value = mockComments
    } else {
      // 如果找不到作品，显示错误信息
      work.value.title = '作品不存在'
      work.value.description = '抱歉，您访问的作品不存在或已被删除。'
    }
  }, 500)
}

// 提交评论
const submitComment = () => {
  if (!commentText.value.trim()) return

  // 模拟提交评论
  const newComment = {
    id: comments.value.length + 1,
    author: '当前用户',
    content: commentText.value.trim(),
    createTime: new Date()
  }

  comments.value.unshift(newComment)
  commentText.value = ''
  work.value.comments++
}

// 点赞功能
const handleLike = () => {
  isLiked.value = !isLiked.value
  if (isLiked.value) {
    work.value.likes++
  } else {
    work.value.likes--
  }
  // 这里可以添加实际的API调用
  console.log('点赞状态:', isLiked.value)
}

// 收藏功能
const handleCollect = () => {
  isCollected.value = !isCollected.value
  // 这里可以添加实际的API调用
  console.log('收藏状态:', isCollected.value)
}

// 分享功能
const handleShare = () => {
  // 模拟分享功能
  alert('分享功能已触发！')
  // 这里可以添加实际的分享逻辑，如复制链接等
  console.log('分享作品:', work.value.id)
}

// 格式化日期
const formatDate = (date) => {
  if (!(date instanceof Date)) {
    date = new Date(date)
  }
  return date.toLocaleDateString('zh-CN')
}

// 获取分类标签
const getCategoryLabel = (categoryValue) => {
  const category = categories.find(c => c.value === categoryValue)
  return category ? category.label : categoryValue
}

// 组件挂载时获取作品详情
onMounted(() => {
  getWorkDetail()
})
</script>

<style scoped>
.work-detail {
  max-width: 1200px;
  margin: 0px auto;
  padding: 16px;
}
</style>