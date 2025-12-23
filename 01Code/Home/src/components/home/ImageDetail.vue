<template>
  <div class="image-detail light-theme">
    <!-- 返回按钮 - 与音乐详情页完全一样 -->
    <button class="back-btn" @click="goBack">
      <svg class="back-icon-svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
        <path d="M19 12H5M12 19l-7-7 7-7"/>
      </svg>
      <span class="back-text">返回</span>
    </button>

    <!-- 主要内容区域 -->
    <div class="image-content">
      <!-- 中间图片主舞台 -->
      <main class="center">
        <!-- 图片右上角互动按钮区 -->
        <div class="image-interact">
          <button class="interact-btn like-btn" :class="{active: isLiked}" @click="toggleLike">
            <i class="icon">❤</i>
            <span class="count">{{ likeCount }}</span>
          </button>
          <button class="interact-btn collect-btn" :class="{active: isCollected}" @click="toggleCollect">
            <i class="icon">★</i>
            <span class="count">{{ collectCount }}</span>
          </button>
          <button v-if="allowDownload" class="interact-btn download-btn" @click="handleDownload">
            <svg class="icon-linear download-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M12 2v12m0 0l-4-4m4 4l4-4M4 17v2a2 2 0 002 2h12a2 2 0 002-2v-2"/>
            </svg>
            <span class="count">{{ downloadCount }}</span>
          </button>
          <button class="interact-btn share-btn" @click="handleShare">
            <svg class="icon-linear share-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M18 8a3 3 0 100-6 3 3 0 000 6zM6 15a3 3 0 100-6 3 3 0 000 6zM18 22a3 3 0 100-6 3 3 0 000 6zM8.59 13.51l6.83 3.98M15.41 6.51l-6.82 3.98"/>
            </svg>
            <span class="count">{{ shareCount }}</span>
          </button>
        </div>

        <!-- 图片展示区域 -->
        <div class="image-stage">
          <!-- 图片容器 -->
          <div class="image-container">
            <!-- 左侧切换按钮 -->
            <button 
              v-if="images.length > 1"
              class="side-nav-btn left-nav-btn" 
              :disabled="currentImageIndex === 0" 
              @click="prevImage"
            >
              <svg class="nav-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M15 18l-6-6 6-6"/>
              </svg>
            </button>
            
            <div class="image-wrapper" :style="{ transform: `translateX(-${currentImageIndex * 100}%)` }">
              <div 
                v-for="(image, index) in images" 
                :key="index" 
                class="image-item"
                @click="toggleZoom"
              >
                <img 
                  :src="image.url" 
                  :alt="`作品图片 ${index + 1}`"
                  :class="{ 'zoomed': isZoomed }"
                  loading="lazy"
                />
                <!-- 放大/缩小提示 -->
                <div v-if="!isZoomed" class="zoom-hint">
                  <svg class="zoom-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <path d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0zM10 7v6m3-3H7"/>
                  </svg>
                  <span>点击放大</span>
                </div>
              </div>
            </div>
            
            <!-- 右侧切换按钮 -->
            <button 
              v-if="images.length > 1"
              class="side-nav-btn right-nav-btn" 
              :disabled="currentImageIndex === images.length - 1" 
              @click="nextImage"
            >
              <svg class="nav-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M9 18l6-6-6-6"/>
              </svg>
            </button>
          </div>

          <!-- 图片计数器 -->
          <div v-if="images.length > 1" class="image-counter-container">
            <div class="image-counter">
              {{ currentImageIndex + 1 }} / {{ images.length }}
            </div>
          </div>
        </div>
      </main>

      <!-- 右侧详情 -->
      <aside class="right">
        <!-- 右侧内容区域，包含滚动区域 -->
        <div class="right-scroll-container">
          <div class="right-content">
            <!-- 作者信息 -->
            <div class="author">
              <div class="avatar" @click="goToAuthorProfile">
                <img :src="authorAvatar" :alt="authorName" />
              </div>
              <div class="author-info">
                <div class="name">{{ authorName }}</div>
                <div class="id">@{{ authorId }}</div>
              </div>
              <button v-if="!isAuthorSelf" class="follow" @click="toggleFollow">
                {{ isFollowing ? '已关注' : '关注' }}
              </button>
            </div>

            <!-- 作品基本信息 -->
            <h1 class="title">{{ currentImageInfo.title }}</h1>
            <div class="meta">
              <span>{{ formatDate(currentImageInfo.createdAt) }}</span>
              <span>{{ creationTool }}</span>
              <span>使用 {{ currentImageInfo.usageCount }} 次</span>
            </div>

            <!-- 标签 -->
            <div class="tags">
              <span 
                v-for="tag in currentImageInfo.tags" 
                :key="tag" 
                class="tag"
                @click="searchByTag(tag)"
              >
                {{ tag }}
              </span>
            </div>

            <!-- 作品简介 -->
            <section>
              <div class="section-header" @click="toggleDesc">
                <h2>作品简介</h2>
                <div class="toggle-icon" :class="{ 'expanded': descExpanded }">▼</div>
              </div>
              <div class="desc-content" :class="{ 'collapsed': !descExpanded }">
                <p class="desc">{{ currentImageInfo.description }}</p>
              </div>
            </section>

            <!-- 生成参数 -->
            <section class="params-section">
              <div class="section-header" @click="toggleParams">
                <h2>生成参数</h2>
                <div class="toggle-icon" :class="{ 'expanded': paramsExpanded }">▼</div>
              </div>
              
              <div class="params-content" :class="{ 'collapsed': !paramsExpanded }">
                <!-- 基础参数网格 -->
                <div class="params-grid">
                  <div class="param-item">
                    <div class="param-label">创作工具</div>
                    <div class="param-value">{{ creationTool }}</div>
                  </div>
                  <div class="param-item">
                    <div class="param-label">图片尺寸</div>
                    <div class="param-value">{{ currentImageInfo.params.dimensions }}</div>
                  </div>
                  <div class="param-item">
                    <div class="param-label">采样方法</div>
                    <div class="param-value">{{ currentImageInfo.params.sampler }}</div>
                  </div>
                  <div class="param-item">
                    <div class="param-label">迭代步数</div>
                    <div class="param-value">{{ currentImageInfo.params.steps }}</div>
                  </div>
                  <div class="param-item">
                    <div class="param-label">提示词引导</div>
                    <div class="param-value">{{ currentImageInfo.params.cfgScale }}</div>
                  </div>
                  <div class="param-item">
                    <div class="param-label">随机种子</div>
                    <div class="param-value">{{ currentImageInfo.params.seed }}</div>
                  </div>
                </div>
                
                <!-- 模型信息 -->
                <div v-if="currentImageInfo.params.models.length > 0" class="param-block">
                  <div class="param-block-label">使用模型</div>
                  <div class="param-block-content models-list">
                    <div 
                      v-for="(model, index) in currentImageInfo.params.models" 
                      :key="index" 
                      class="model-item"
                    >
                      <span v-if="model.isPublic" class="model-name" @click="openModelDetail(model)">
                        {{ model.name }}
                        <span v-if="model.type" class="model-type">({{ model.type }})</span>
                      </span>
                      <span v-else class="model-private">模型未公开</span>
                    </div>
                  </div>
                </div>
                
                <!-- 正向提示词 -->
                <div class="param-block">
                  <div class="param-block-header">
                    <span class="param-block-label">正向提示词</span>
                    <button class="copy-btn" @click="copyPrompt('positive')">
                      <svg class="copy-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <path d="M8 5H6a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2v-1M8 5a2 2 0 002 2h2a2 2 0 002-2M8 5a2 2 0 012-2h2a2 2 0 012 2m0 0h2a2 2 0 012 2v3m2 4H10m0 0l3-3m-3 3l3 3"/>
                      </svg>
                      复制
                    </button>
                  </div>
                  <div class="param-block-content prompt-content">
                    {{ currentImageInfo.params.positivePrompt }}
                  </div>
                </div>
                
                <!-- 反向提示词 -->
                <div class="param-block">
                  <div class="param-block-header">
                    <span class="param-block-label">反向提示词</span>
                    <button class="copy-btn" @click="copyPrompt('negative')">
                      <svg class="copy-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <path d="M8 5H6a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2v-1M8 5a2 2 0 002 2h2a2 2 0 002-2M8 5a2 2 0 012-2h2a2 2 0 012 2m0 0h2a2 2 0 012 2v3m2 4H10m0 0l3-3m-3 3l3 3"/>
                      </svg>
                      复制
                    </button>
                  </div>
                  <div class="param-block-content prompt-content">
                    {{ currentImageInfo.params.negativePrompt || '无' }}
                  </div>
                </div>
                
                <!-- 参考图（如果有） -->
                <div v-if="currentImageInfo.params.referenceImage" class="param-block">
                  <div class="param-block-label">参考图</div>
                  <div class="reference-image">
                    <img 
                      :src="currentImageInfo.params.referenceImage" 
                      alt="参考图"
                      @click="previewReferenceImage"
                    />
                  </div>
                </div>
              </div>
            </section>
            
            <!-- ComfyUI工作流（如果适用） -->
            <section v-if="creationTool === 'ComfyUI' && currentImageInfo.workflowId" class="workflow-section">
              <div class="section-header">
                <h2>工作流</h2>
              </div>
              <div class="workflow-actions">
                <button class="workflow-btn" @click="viewWorkflow">
                  <svg class="workflow-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/>
                  </svg>
                  <span>查看工作流</span>
                </button>
              </div>
            </section>
          </div>
        </div>
        
        <!-- 一键同款按钮 -->
        <div class="action-container">
          <div 
            class="generate-wrapper"
            @mouseenter="showDropdown = true"
            @mouseleave="hideDropdown"
          >
            <button class="generate-btn">
              <svg class="btn-icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M13 10V3L4 14h7v7l9-11h-7z"/>
              </svg>
              <span class="btn-text">一键同款</span>
              <svg class="dropdown-arrow" :class="{ 'rotated': showDropdown }" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M6 9l6 6 6-6"/>
              </svg>
            </button>
            
            <!-- 下拉菜单 -->
            <transition name="dropdown">
              <div v-if="showDropdown" class="generate-dropdown-menu" @mouseenter="showDropdown = true" @mouseleave="hideDropdown">
                <button class="dropdown-item" @click="handleOneClickCopy('image')">
                  <div class="dropdown-item-icon">
                    <svg class="icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <path d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                    </svg>
                  </div>
                  <div class="dropdown-item-content">
                    <div class="dropdown-item-title">图片生成做同款</div>
                    <div class="dropdown-item-desc">使用在线图片生成工具</div>
                  </div>
                </button>
                
                <button class="dropdown-item" @click="handleOneClickCopy('webui')">
                  <div class="dropdown-item-icon">
                    <svg class="icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <path d="M10 20l4-16m4 4l4 4-4 4M6 16l-4-4 4-4"/>
                    </svg>
                  </div>
                  <div class="dropdown-item-content">
                    <div class="dropdown-item-title">WebUI做同款</div>
                    <div class="dropdown-item-desc">使用Stable Diffusion WebUI</div>
                  </div>
                </button>
                
                <button 
                  v-if="creationTool === 'ComfyUI' && currentImageInfo.workflowId" 
                  class="dropdown-item" 
                  @click="handleOneClickCopy('comfyui')"
                >
                  <div class="dropdown-item-icon">
                    <svg class="icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/>
                    </svg>
                  </div>
                  <div class="dropdown-item-content">
                    <div class="dropdown-item-title">ComfyUI做同款</div>
                    <div class="dropdown-item-desc">使用ComfyUI工作流</div>
                  </div>
                </button>
                
                <div v-else class="dropdown-item disabled">
                  <div class="dropdown-item-icon">
                    <svg class="icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/>
                    </svg>
                  </div>
                  <div class="dropdown-item-content">
                    <div class="dropdown-item-title">ComfyUI做同款</div>
                    <div class="dropdown-item-desc">该作品未公开工作流</div>
                  </div>
                </div>
              </div>
            </transition>
          </div>
        </div>
      </aside>
    </div>
    
    <!-- 评论区 - 添加喜欢按钮，与模型详情页相同 -->
    <div class="comment-section">
      <!-- 评论输入栏 -->
      <div class="comment-input-bar">
        <img class="user-avatar" :src="currentUserAvatar" alt="用户头像" />
        <input 
          type="text" 
          class="comment-input" 
          placeholder="请输入评论" 
          v-model="commentText"
          @keyup.enter="handleSend"
        />
        <button class="send-btn" @click="handleSend">
          <svg class="send-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M22 2L11 13M22 2l-7 20-4-9-9-4 20-7z"/>
          </svg>
          <span class="send-text">发送</span>
        </button>
      </div>

      <!-- 评论列表 -->
      <div class="comment-list" v-if="sortedComments.length > 0">
        <h3 class="comment-title">评论区</h3>
        <div class="comment-item" v-for="item in sortedComments" :key="item.id">
          <img class="comment-avatar" :src="item.avatar || getCommentAvatar(item.id)" alt="评论者头像" />
          <div class="comment-content">
            <span class="comment-author">{{ item.author }}</span>
            <p class="comment-text">{{ item.content }}</p>
            <div class="comment-footer">
              <span class="comment-time">{{ item.time }}</span>
              <button class="comment-like-btn" :class="{active: item.liked}" @click="toggleCommentLike(item.id)">
                <svg class="w-4 h-4" :class="item.liked ? 'text-red-500' : 'text-gray-400'" fill="currentColor" viewBox="0 0 24 24">
                  <path d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"/>
                </svg>
                <span>{{ item.likes }}</span>
              </button>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 评论为空时的提示 -->
      <div class="empty-comment" v-else>
        <div class="empty-content">
          <svg class="empty-icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
            <path d="M21 15a2 2 0 01-2 2H7l-4 4V5a2 2 0 012-2h14a2 2 0 012 2v10z"/>
          </svg>
          <p class="empty-text">还没有评论，快来抢沙发吧~</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()

const imageId = computed(() => {
  return route.params.id || '1'
})

// 图片相关状态
const images = ref([])
const currentImageIndex = ref(0)
const isZoomed = ref(false)
const allowDownload = ref(true)

// 作者信息
const authorName = ref('AI创作者')
const authorId = ref('creator_123')
const authorAvatar = ref('https://picsum.photos/200/200?random=10')
const isAuthorSelf = ref(false)
const isFollowing = ref(false)

// 作品信息
const creationTool = ref('图片生成')
const currentImageInfo = ref({
  title: '未来之城 · AI艺术创作',
  createdAt: '2025-03-01',
  usageCount: 128,
  description: '这是一幅由AI生成的未来城市景观，融合了赛博朋克元素和未来主义设计。作品通过先进的神经网络技术生成，展现了人工智能在艺术创作领域的无限可能。',
  tags: ['AI绘画', '赛博朋克', '未来城市', '数字艺术', '科幻'],
  params: {
    dimensions: '1024×1024',
    sampler: 'DPM++ 2M Karras',
    steps: 30,
    cfgScale: 7.5,
    seed: 584739201,
    models: [
      { name: 'SDXL 1.0', type: '基础模型', isPublic: true, url: '/models/sdxl-1.0' },
      { name: '未来城市风格LoRA', type: 'LoRA', isPublic: true, url: '/models/future-city-lora' }
    ],
    positivePrompt: 'masterpiece, best quality, futuristic cityscape, cyberpunk style, neon lights, rain, reflections, detailed architecture, skyscrapers, flying cars, cinematic lighting, 8k, ultra detailed',
    negativePrompt: 'worst quality, low quality, normal quality, blurry, deformed, ugly, disfigured, bad anatomy, watermark, signature',
    referenceImage: null
  },
  workflowId: 'workflow_123'
})

// 交互状态
const isLiked = ref(false)
const isCollected = ref(false)
const descExpanded = ref(true)
const paramsExpanded = ref(true)
const showDropdown = ref(false)
let hideTimeout = null

// 计数状态
const likeCount = ref(256)
const collectCount = ref(189)
const downloadCount = ref(524)
const shareCount = ref(142)

// 评论相关 - 添加带喜欢功能的评论数据
const commentText = ref('')
const comments = ref([
  {
    id: 1,
    author: 'AI艺术爱好者',
    avatar: 'https://picsum.photos/200/200?random=11',
    content: '这个未来城市的设计太棒了！光影效果处理得特别好，非常有科幻感！',
    time: '2025-03-15 14:30',
    likes: 24,
    liked: false
  },
  {
    id: 2,
    author: '数字艺术家',
    avatar: 'https://picsum.photos/200/200?random=12',
    content: '使用了什么LoRA模型？这个风格很独特，求分享！',
    time: '2025-03-15 13:45',
    likes: 18,
    liked: true
  },
  {
    id: 3,
    author: '科技迷',
    avatar: 'https://picsum.photos/200/200?random=13',
    content: '飞车和霓虹灯的设计很有赛博朋克的感觉，整体构图也很协调',
    time: '2025-03-14 20:15',
    likes: 12,
    liked: false
  }
])

// 排序评论
const sortedComments = computed(() => {
  const sorted = [...comments.value]
  return sorted.sort((a, b) => b.id - a.id)
})

// ================== 返回按钮逻辑 - 与音乐详情页完全一样 ==================
const goBack = () => {
  // 获取来源信息，如果没有则默认返回到视野首页
  const from = route.query.from || 'home'
  const tab = route.query.tab || 'works'
  const category = route.query.category || 'all'
  
  console.log('返回参数:', { from, tab, category })
  
  if (from === 'vision-featured') {
    // 返回到视野页面
    router.push({
      path: '/',  // 返回到首页
      query: { 
        tab: 'vision'  // 确保切换到视野标签
      }
    })
  } else {
    // 默认返回首页
    router.push('/')
  }
}
// ====================================================================

// 初始化图片数据
const initImages = () => {
  images.value = [
    { 
      url: 'https://picsum.photos/800/800?random=1', 
      title: '未来城市主视角',
      info: currentImageInfo.value
    },
    { 
      url: 'https://picsum.photos/800/800?random=2', 
      title: '局部细节展示',
      info: { ...currentImageInfo.value, description: '局部细节展示' }
    },
    { 
      url: 'https://picsum.photos/800/800?random=3', 
      title: '不同风格变体',
      info: { ...currentImageInfo.value, description: '不同风格变体' }
    }
  ]
}

// 计算属性
const currentUserAvatar = computed(() => {
  return 'https://picsum.photos/200/200?random=0'
})

// 辅助函数：获取评论头像
const getCommentAvatar = (id) => {
  return `https://picsum.photos/200/200?random=${id + 20}`
}

// 方法
const goToAuthorProfile = () => {
  router.push(`/user/${authorId.value}`)
}

const toggleFollow = () => {
  isFollowing.value = !isFollowing.value
}

const toggleLike = () => {
  isLiked.value = !isLiked.value
  likeCount.value = isLiked.value ? likeCount.value + 1 : likeCount.value - 1
  localStorage.setItem(`image_liked_${imageId.value}`, isLiked.value)
}

const toggleCollect = () => {
  isCollected.value = !isCollected.value
  collectCount.value = isCollected.value ? collectCount.value + 1 : collectCount.value - 1
  localStorage.setItem(`image_collected_${imageId.value}`, isCollected.value)
}

const handleDownload = () => {
  if (!allowDownload.value) return
  downloadCount.value++
  // 实际下载逻辑
  const link = document.createElement('a')
  link.href = images.value[currentImageIndex.value].url
  link.download = `AI绘画_${currentImageInfo.value.title}_${Date.now()}.jpg`
  document.body.appendChild(link)
  link.click()
  document.body.removeChild(link)
}

const handleShare = () => {
  shareCount.value++
  // 分享逻辑
  if (navigator.share) {
    navigator.share({
      title: currentImageInfo.value.title,
      text: '看看这个AI生成的图片作品！',
      url: window.location.href
    })
  } else {
    navigator.clipboard.writeText(window.location.href)
    alert('链接已复制到剪贴板！')
  }
}

const toggleDesc = () => {
  descExpanded.value = !descExpanded.value
}

const toggleParams = () => {
  paramsExpanded.value = !paramsExpanded.value
}

const toggleZoom = () => {
  isZoomed.value = !isZoomed.value
}

const prevImage = () => {
  if (currentImageIndex.value > 0) {
    currentImageIndex.value--
    updateCurrentImageInfo()
  }
}

const nextImage = () => {
  if (currentImageIndex.value < images.value.length - 1) {
    currentImageIndex.value++
    updateCurrentImageInfo()
  }
}

const updateCurrentImageInfo = () => {
  const currentImage = images.value[currentImageIndex.value]
  if (currentImage.info) {
    currentImageInfo.value = { ...currentImage.info }
  }
}

const searchByTag = (tag) => {
  router.push(`/search?q=${encodeURIComponent(tag)}&type=image`)
}

const copyPrompt = (type) => {
  const text = type === 'positive' 
    ? currentImageInfo.value.params.positivePrompt
    : currentImageInfo.value.params.negativePrompt
  
  navigator.clipboard.writeText(text)
  alert('提示词已复制到剪贴板！')
}

const openModelDetail = (model) => {
  if (model.isPublic && model.url) {
    window.open(model.url, '_blank')
  }
}

const previewReferenceImage = () => {
  if (currentImageInfo.value.params.referenceImage) {
    window.open(currentImageInfo.value.params.referenceImage, '_blank')
  }
}

const viewWorkflow = () => {
  if (currentImageInfo.value.workflowId) {
    router.push(`/workflow/${currentImageInfo.value.workflowId}`)
  }
}

// 隐藏下拉菜单（带延迟防止误触）
const hideDropdown = () => {
  hideTimeout = setTimeout(() => {
    showDropdown.value = false
  }, 150)
}

// 一键同款处理函数
const handleOneClickCopy = (type = 'image') => {
  showDropdown.value = false
  
  const params = {
    prompt: currentImageInfo.value.params.positivePrompt,
    negativePrompt: currentImageInfo.value.params.negativePrompt,
    seed: currentImageInfo.value.params.seed,
    steps: currentImageInfo.value.params.steps,
    cfgScale: currentImageInfo.value.params.cfgScale,
    dimensions: currentImageInfo.value.params.dimensions
  }
  
  switch(type) {
    case 'image':
      router.push({
        path: '/image-generate',
        query: params
      })
      break
    case 'webui':
      console.log('跳转到WebUI同款生成', params)
      router.push({
        path: '/webui-generate',
        query: params
      })
      break
    case 'comfyui':
      console.log('跳转到ComfyUI工作流', params)
      if (currentImageInfo.value.workflowId) {
        router.push({
          path: '/comfyui-workflow',
          query: { 
            ...params,
            workflowId: currentImageInfo.value.workflowId 
          }
        })
      }
      break
  }
}

const handleSend = () => {
  if (!commentText.value.trim()) {
    alert("请输入评论内容！")
    return
  }
  const now = new Date()
  const timeStr = `${now.getFullYear()}-${(now.getMonth()+1).toString().padStart(2, '0')}-${now.getDate().toString().padStart(2, '0')} ${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`
  comments.value.unshift({ 
    id: comments.value.length + 1,
    author: '我',
    avatar: currentUserAvatar.value,
    content: commentText.value, 
    time: timeStr,
    likes: 0,
    liked: false
  })
  commentText.value = ''
}

// 评论点赞功能 - 与模型详情页相同
const toggleCommentLike = (commentId) => {
  const comment = comments.value.find(c => c.id === commentId)
  if (comment) {
    comment.liked = !comment.liked
    comment.likes = comment.liked ? comment.likes + 1 : comment.likes - 1
  }
}

const formatDate = (dateStr) => {
  return dateStr
}

// 生命周期
onMounted(() => {
  initImages()
  
  // 从本地存储加载状态
  const liked = localStorage.getItem(`image_liked_${imageId.value}`)
  const collected = localStorage.getItem(`image_collected_${imageId.value}`)
  
  if (liked) isLiked.value = liked === 'true'
  if (collected) isCollected.value = collected === 'true'
  
  console.log('当前图片ID:', imageId.value)
  console.log('路由参数:', route.params)
  console.log('查询参数:', route.query)
})

// 监听图片切换
watch(currentImageIndex, () => {
  console.log('切换到图片:', currentImageIndex.value)
})
</script>

<style scoped>
/* ===== 全局白色主题 ===== */
.image-detail.light-theme {
  background: linear-gradient(135deg, #f8fafc 0%, #f1f5f9 100%);
  min-height: 100vh;
  font-family: Inter, system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  overflow: hidden; 
  position: relative;
  display: flex;
  flex-direction: column;
}

/* ===== 返回按钮样式 - 与音乐详情页完全一样 ===== */
.back-btn {
  position: absolute;
  top: 30px; 
  left: 35px;
  width: auto;
  height: 40px;
  border-radius: 20px; 
  border: none;
  background-color: rgba(255, 255, 255, 0.95);
  color: #475569;
  font-weight: 600; 
  cursor: pointer;
  display: flex; 
  align-items: center; 
  justify-content: center;
  gap: 8px;
  padding: 8px 16px;
  font-size: 14px;
  transition: all 0.2s ease;
  z-index: 10;
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.08);
  backdrop-filter: blur(5px);
  border: 1px solid rgba(229, 231, 235, 0.8);
}

.back-btn:hover { 
  background-color: rgba(255, 255, 255, 1);
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.12);
}

.back-btn:active { 
  transform: translateY(0);
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
}

.back-icon-svg {
  width: 18px;
  height: 18px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
  flex-shrink: 0;
}

.back-text {
  font-size: 14px;
  font-weight: 500;
}

/* ===== 主要内容布局 ===== */
.image-content {
  display: grid;
  grid-template-columns: minmax(0, 2fr) minmax(0, 1fr);
  grid-template-rows: 720px;
  gap: 20px;
  padding: 20px 5%; 
  background-color: transparent;
  color: #1e293b;
  width: 100%;
  max-width: 100%;
  margin: 0 auto;
  overflow-x: hidden !important;
  flex: 1;
}

/* ===== 中间图片舞台 ===== */
.center {
  grid-column: 1;
  grid-row: 1;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;
  position: relative;
}

/* 图片互动按钮区 */
.image-interact {
  position: absolute;
  top: 15px;
  right: 15px;
  display: flex; 
  gap: 12px; 
  z-index: 2;
  align-items: center;
}

.interact-btn {
  border: none; 
  background: rgba(255, 255, 255, 0.95);
  border-radius: 20px; 
  padding: 8px 14px;
  display: flex; 
  align-items: center; 
  gap: 6px;
  color: #475569; 
  cursor: pointer; 
  font-size: 14px;
  transition: all 0.2s ease;
  backdrop-filter: blur(5px);
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.08);
  font-style: normal !important;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  min-width: 65px;
  border: 1px solid rgba(229, 231, 235, 0.8);
}

.interact-btn:hover {
  background: rgba(255, 255, 255, 1);
  transform: translateY(-1px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.interact-btn .icon {
  font-style: normal;
  font-size: 16px;
  display: inline-block;
  line-height: 1;
}

.collect-btn .icon {
  font-size: 18px;
}

/* 线性图标样式 */
.icon-linear {
  width: 16px;
  height: 16px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.download-icon {
  width: 15px;
  height: 15px;
}

.share-icon {
  width: 16px;
  height: 16px;
}

.like-btn.active .icon, .like-btn.active .count { 
  color: #ef4444; 
}

.collect-btn.active .icon, .collect-btn.active .count { 
  color: #f59e0b; 
}

.image-stage {
  flex: 1;
  padding: 70px 0px 0px;
  min-height: 0;
  display: flex;
  flex-direction: column;
  gap: 0;
}

/* 图片容器 */
.image-container {
  flex: 1;
  overflow: hidden;
  border-radius: 20px;
  background: linear-gradient(135deg, #ffffff, #f8fafc);
  box-shadow: 0 8px 30px rgba(99, 102, 241, 0.1);
  position: relative;
  border: 1px solid #e5e7eb;
  display: flex;
  align-items: center;
}

/* 图片两侧切换按钮 */
.side-nav-btn {
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  width: 48px;
  height: 48px;
  border-radius: 50%;
  border: none;
  background: rgba(255, 255, 255, 0.9);
  color: #4f46e5;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s ease;
  backdrop-filter: blur(10px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  z-index: 2;
}

.side-nav-btn:hover:not(:disabled) {
  background: #4f46e5;
  color: white;
  transform: translateY(-50%) scale(1.1);
}

.side-nav-btn:disabled {
  opacity: 0.3;
  cursor: not-allowed;
}

.left-nav-btn {
  left: 20px;
}

.right-nav-btn {
  right: 20px;
}

.nav-icon {
  width: 24px;
  height: 24px;
}

.image-wrapper {
  display: flex;
  width: 100%;
  height: 100%;
  transition: transform 0.3s ease;
}

.image-item {
  flex: 0 0 100%;
  height: 100%;
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: zoom-in;
  overflow: hidden;
}

.image-item img {
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
  transition: transform 0.3s ease;
}

.image-item img.zoomed {
  transform: scale(1.5);
  cursor: zoom-out;
}

.zoom-hint {
  position: absolute;
  bottom: 20px;
  right: 20px;
  background: rgba(0, 0, 0, 0.6);
  color: white;
  padding: 8px 12px;
  border-radius: 20px;
  font-size: 12px;
  display: flex;
  align-items: center;
  gap: 6px;
  backdrop-filter: blur(5px);
  opacity: 0.8;
  transition: opacity 0.3s ease;
}

.image-item:hover .zoom-hint {
  opacity: 1;
}

.zoom-icon {
  width: 14px;
  height: 14px;
}

/* 图片计数器 */
.image-counter-container {
  flex-shrink: 0;
  height: 88px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #ffffff;
  border-top: 1px solid #e5e7eb;
  border-radius: 0 0 12px 12px;
  box-sizing: border-box;
}

.image-counter {
  font-size: 14px;
  font-weight: 500;
  color: #475569;
  padding: 4px 12px;
  background: rgba(255, 255, 255, 0.9);
  border-radius: 20px;
  backdrop-filter: blur(10px);
  border: 1px solid rgba(0, 0, 0, 0.1);
}

/* ===== 右侧详情 ===== */
.right {
  grid-column: 2;
  grid-row: 1;
  background: #ffffff;
  height: 100%;
  position: relative;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
  border: 1px solid #e5e7eb;
}

/* 滚动容器 */
.right-scroll-container {
  flex: 1;
  min-height: 0; /* 关键修复：允许内容收缩 */
  overflow-y: auto;
  position: relative;
}

.right-scroll-container::-webkit-scrollbar {
  width: 6px;
}

.right-scroll-container::-webkit-scrollbar-track {
  background: #f8fafc;
  border-radius: 3px;
}

.right-scroll-container::-webkit-scrollbar-thumb {
  background: rgba(99, 102, 241, 0.3);
  border-radius: 3px;
}

.right-scroll-container::-webkit-scrollbar-thumb:hover {
  background: rgba(99, 102, 241, 0.5);
}

.right-content {
  padding: 28px 32px 20px;
}

/* ===== 一键同款按钮 ===== */
.action-container {
  flex-shrink: 0;
  height: auto;
  padding: 16px 32px;
  background: #ffffff;
  border-top: 1px solid #e5e7eb;
  box-sizing: border-box;
  display: flex;
  align-items: center;
  border-radius: 0 0 16px 16px;
  position: relative;
  z-index: 2;
}

.generate-wrapper {
  position: relative;
  width: 100%;
}

.generate-btn {
  width: 100%;
  padding: 16px 24px;
  background: linear-gradient(135deg, #8b5cf6, #7c3aed);
  color: white;
  border: none;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  box-shadow: 0 8px 25px rgba(139, 92, 246, 0.3);
}

.generate-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 12px 30px rgba(139, 92, 246, 0.4);
}

.generate-btn .dropdown-arrow {
  width: 16px;
  height: 16px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
  transition: transform 0.3s ease;
  margin-left: 4px;
}

.generate-btn .dropdown-arrow.rotated {
  transform: rotate(180deg);
}

.btn-icon-linear {
  width: 20px;
  height: 20px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
}

/* 下拉菜单样式 */
.generate-dropdown-menu {
  position: absolute;
  bottom: calc(100% + 10px);
  left: 0;
  right: 0;
  background: white;
  border-radius: 12px;
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.15);
  border: 1px solid #e5e7eb;
  overflow: hidden;
  z-index: 101;
  animation: dropdownFadeIn 0.2s ease;
}

@keyframes dropdownFadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.dropdown-item {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  width: 100%;
  border: none;
  background: transparent;
  cursor: pointer;
  transition: all 0.2s ease;
  text-align: left;
  border-bottom: 1px solid #f1f5f9;
}

.dropdown-item:last-child {
  border-bottom: none;
}

.dropdown-item:hover:not(.disabled) {
  background: #f8fafc;
}

.dropdown-item.disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.dropdown-item-icon {
  width: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 12px;
  flex-shrink: 0;
}

.dropdown-item-icon .icon-linear {
  width: 18px;
  height: 18px;
  stroke: #6366f1;
}

.dropdown-item-content {
  flex: 1;
}

.dropdown-item-title {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 2px;
}

.dropdown-item-desc {
  font-size: 12px;
  color: #64748b;
}

.dropdown-enter-active,
.dropdown-leave-active {
  transition: opacity 0.2s ease, transform 0.2s ease;
}

.dropdown-enter-from,
.dropdown-leave-to {
  opacity: 0;
  transform: translateY(-10px);
}

/* 以下是白色主题的样式修改 */
.author {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  padding: 12px;
  border-radius: 14px;
  background: #f8fafc;
  border: 1px solid #e5e7eb;
  cursor: pointer;
  transition: background 0.2s ease;
}

.author:hover {
  background: #f1f5f9;
}

.avatar {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  margin-right: 12px;
  overflow: hidden;
}

.avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.name {
  color: #1e293b;
  font-size: 14px;
  font-weight: 600;
}

.id {
  font-size: 12px;
  color: #64748b;
}

.follow {
  margin-left: auto;
  padding: 6px 14px;
  border-radius: 999px;
  border: 1px solid #6366f1;
  background: transparent;
  color: #6366f1;
  cursor: pointer;
  transition: all 0.2s ease;
  font-weight: 500;
  font-size: 13px;
  min-width: 60px;
}

.follow:hover {
  background: rgba(99, 102, 241, 0.1);
}

.title {
  font-size: 24px;
  color: #1e293b;
  margin-bottom: 6px;
  font-weight: 700;
  line-height: 1.3;
}

.meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #64748b;
  margin-bottom: 12px;
}

.tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 24px;
}

.tag {
  display: inline-block;
  font-size: 12px;
  padding: 4px 10px;
  border-radius: 999px;
  border: 1px solid #e5e7eb;
  color: #6366f1;
  background: rgba(99, 102, 241, 0.05);
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.tag:hover {
  background: rgba(99, 102, 241, 0.1);
  transform: translateY(-1px);
}

section {
  margin-top: 26px;
  position: relative;
}

section::before {
  content: "";
  position: absolute;
  top: -12px;
  left: 0;
  width: 32px;
  height: 1px;
  background: #e5e7eb;
}

.section-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
  cursor: pointer;
}

.section-header h2 {
  font-size: 15px;
  color: #1e293b;
  margin: 0;
  font-weight: 600;
}

.toggle-icon {
  font-size: 12px;
  color: #94a3b8;
  transition: transform 0.3s ease;
  width: 16px;
  height: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.toggle-icon.expanded {
  transform: rotate(180deg);
}

.desc-content, .params-content {
  overflow: hidden;
  transition: max-height 0.4s ease;
}

.desc-content.collapsed, .params-content.collapsed {
  max-height: 0 !important;
}

.desc-content:not(.collapsed), .params-content:not(.collapsed) {
  max-height: 1000px;
}

.desc {
  font-size: 14px;
  color: #475569;
  line-height: 1.6;
  margin: 0;
}

/* ===== 生成参数区域 ===== */
.params-content {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.params-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

.param-item {
  background: #f8fafc;
  border-radius: 10px;
  padding: 12px;
  border: 1px solid #e5e7eb;
}

.param-label {
  font-size: 12px;
  color: #64748b;
  margin-bottom: 4px;
}

.param-value {
  font-size: 14px;
  color: #1e293b;
  font-weight: 500;
}

.param-block {
  background: #f8fafc;
  border-radius: 10px;
  padding: 12px;
  border: 1px solid #e5e7eb;
  margin-bottom: 12px;
}

.param-block-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 8px;
}

.param-block-label {
  font-size: 12px;
  color: #64748b;
  font-weight: 500;
}

.copy-btn {
  display: flex;
  align-items: center;
  gap: 4px;
  background: transparent;
  border: none;
  color: #6366f1;
  font-size: 12px;
  cursor: pointer;
  padding: 4px 8px;
  border-radius: 4px;
  transition: all 0.2s ease;
}

.copy-btn:hover {
  background: rgba(99, 102, 241, 0.1);
}

.copy-icon {
  width: 12px;
  height: 12px;
}

.param-block-content {
  font-size: 14px;
  color: #475569;
  line-height: 1.5;
  word-break: break-word;
}

.prompt-content {
  white-space: pre-line;
  line-height: 1.6;
}

.models-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.model-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.model-name {
  color: #4f46e5;
  cursor: pointer;
  text-decoration: none;
  transition: color 0.2s ease;
}

.model-name:hover {
  color: #6366f1;
  text-decoration: underline;
}

.model-type {
  font-size: 12px;
  color: #94a3b8;
  margin-left: 4px;
}

.model-private {
  color: #94a3b8;
  font-style: italic;
}

.reference-image {
  margin-top: 8px;
}

.reference-image img {
  max-width: 100%;
  max-height: 200px;
  border-radius: 8px;
  cursor: pointer;
  border: 1px solid #e5e7eb;
  transition: transform 0.2s ease;
}

.reference-image img:hover {
  transform: scale(1.02);
}

.workflow-section {
  margin-top: 26px;
}

.workflow-actions {
  display: flex;
  gap: 12px;
}

.workflow-btn {
  padding: 10px 16px;
  background: #f8fafc;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  color: #4f46e5;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
  display: flex;
  align-items: center;
  gap: 8px;
}

.workflow-btn:hover {
  background: #f1f5f9;
  transform: translateY(-1px);
}

.workflow-icon {
  width: 16px;
  height: 16px;
}

/* ===== 评论区 - 添加喜欢按钮 ===== */
.comment-section {
  width: 100%;
  max-width: 100%;
  margin: 0 auto;
  padding: 20px 5%;
  background-color: #ffffff;
  border-top: 1px solid #e5e7eb;
}

/* 评论输入栏 */
.comment-input-bar {
  display: flex; 
  align-items: center; 
  gap: 12px;
  padding: 0; 
  width: 100%;
  height: 64px; 
  margin: 0 auto 20px; 
  overflow: hidden;
}

.user-avatar { 
  width: 40px; 
  height: 40px; 
  border-radius: 50%; 
  object-fit: cover; 
  flex-shrink: 0;
  border: 2px solid #f1f5f9;
}

.comment-input {
  flex: 1; 
  padding: 8px 14px; 
  border: 1px solid #e5e7eb;
  border-radius: 20px; 
  outline: none; 
  font-size: 14px;
  height: 40px; 
  transition: border-color 0.2s ease;
  background: #ffffff;
  color: #1e293b;
  font-style: normal;
}

.comment-input:focus {
  border-color: #6366f1; 
  border-width: 1px;
  outline: none; 
  box-shadow: 0 0 0 3px rgba(99, 102, 241, 0.1);
}

.comment-input::placeholder {
  color: #94a3b8;
}

.send-btn {
  padding: 8px 20px; 
  border: none; 
  background: linear-gradient(135deg, #6366f1, #4f46e5);
  color: #fff; 
  border-radius: 20px; 
  cursor: pointer; 
  font-size: 14px;
  height: 40px; 
  transition: all 0.2s ease; 
  font-style: normal;
  font-weight: 500;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
  min-width: 80px;
}

.send-icon {
  width: 16px;
  height: 16px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.send-text {
  font-size: 14px;
  font-weight: 500;
}

.send-btn:hover { 
  background: linear-gradient(135deg, #4f46e5, #4338ca); 
}

.send-btn:active { 
  transform: scale(0.98);
}

/* 评论列表 */
.comment-list {
  width: 100%; 
  margin: 0 auto;
  background: #f8fafc; 
  border-radius: 12px; 
  border: 1px solid #e5e7eb;
  padding: 16px; 
  min-height: 120px;
}

.comment-title { 
  font-size: 18px; 
  margin-bottom: 20px; 
  color: #4f46e5; 
  font-weight: 600; 
  font-style: normal; 
  border-left: 3px solid #6366f1;
  padding-left: 12px;
}

.comment-item { 
  display: flex; 
  gap: 12px; 
  padding: 16px; 
  border-bottom: 1px solid #e5e7eb; 
  background: #ffffff;
  border-radius: 8px;
  margin-bottom: 12px;
}

.comment-item:last-child {
  border-bottom: none;
  margin-bottom: 0;
}

.comment-avatar { 
  width: 36px; 
  height: 36px; 
  border-radius: 50%; 
  object-fit: cover;
  flex-shrink: 0; 
}

.comment-author { 
  font-weight: 600; 
  font-size: 14px; 
  margin-bottom: 4px; 
  display: block; 
  color: #1e293b;
  font-style: normal; 
}

.comment-text { 
  font-size: 14px; 
  color: #475569; 
  margin-bottom: 4px; 
  word-break: break-word; 
  font-style: normal; 
  line-height: 1.5;
}

.comment-footer {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-top: 8px;
}

.comment-time { 
  font-size: 12px; 
  color: #94a3b8; 
  font-style: normal; 
}

.comment-like-btn {
  display: flex;
  align-items: center;
  gap: 4px;
  background: none;
  border: none;
  color: #9ca3af;
  font-size: 12px;
  cursor: pointer;
  padding: 2px 0;
  transition: color 0.2s ease;
}

.comment-like-btn:hover {
  color: #ff4d4f;
}

.comment-like-btn.active {
  color: #ff4d4f;
}

/* 评论为空时的提示 */
.empty-comment {
  width: 100%; 
  margin: 0 auto;
  background: #f8fafc; 
  border-radius: 12px; 
  border: 1px solid #e5e7eb;
  padding: 40px 20px; 
  min-height: 120px;
  display: flex; 
  align-items: center; 
  justify-content: center;
  color: #94a3b8;
}

.empty-content { 
  display: flex; 
  flex-direction: column; 
  align-items: center; 
  gap: 12px; 
}

.empty-icon-linear { 
  width: 48px;
  height: 48px;
  stroke: currentColor;
  stroke-width: 1.5;
  stroke-linecap: round;
  stroke-linejoin: round;
  opacity: 0.5;
}

.empty-text { 
  font-size: 14px; 
  color: #94a3b8; 
  margin: 0; 
  font-style: normal; 
}

/* 响应式调整 */
@media (max-width: 1200px) {
  .image-content {
    grid-template-columns: 1fr;
    grid-template-rows: auto;
    gap: 16px;
    padding: 16px;
  }
  
  .center {
    grid-column: 1;
    grid-row: 1;
    height: 60vh;
  }
  
  .right {
    grid-column: 1;
    grid-row: 2;
    height: auto;
    min-height: 40vh;
  }
  
  .back-btn {
    top: 80px;
    left: 20px;
  }
  
  .action-container {
    position: sticky;
    bottom: 0;
    height: auto;
    padding: 12px 16px;
  }
  
  .generate-btn {
    padding: 14px 24px;
    font-size: 15px;
  }
  
  .side-nav-btn {
    width: 40px;
    height: 40px;
  }
  
  .left-nav-btn {
    left: 10px;
  }
  
  .right-nav-btn {
    right: 10px;
  }
  
  .comment-section {
    padding: 16px;
  }
}

@media (max-width: 768px) {
  .back-btn {
    top: 70px;
    left: 16px;
    height: 36px;
    padding: 6px 12px;
    font-size: 13px;
  }
  
  .back-icon-svg {
    width: 16px;
    height: 16px;
  }
  
  .back-text {
    font-size: 13px;
  }
  
  .image-content {
    padding: 12px;
    gap: 12px;
  }
  
  .right-content {
    padding: 20px 16px;
  }
  
  .action-container {
    padding: 12px 16px;
  }
  
  .generate-btn {
    padding: 12px 20px;
    font-size: 14px;
  }
  
  .image-interact {
    top: 10px;
    right: 10px;
    gap: 8px;
  }
  
  .interact-btn {
    padding: 6px 10px;
    font-size: 12px;
    min-width: auto;
  }
  
  .icon-linear {
    width: 14px;
    height: 14px;
  }
  
  .side-nav-btn {
    width: 36px;
    height: 36px;
  }
  
  .nav-icon {
    width: 20px;
    height: 20px;
  }
  
  .params-grid {
    grid-template-columns: 1fr;
  }
  
  .generate-dropdown-menu {
    position: fixed;
    bottom: 80px;
    left: 16px;
    right: 16px;
    box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
  }
  
  .comment-input-bar {
    padding: 0;
    height: 56px;
  }
  
  .send-btn {
    padding: 8px 16px;
    min-width: 70px;
  }
  
  .send-icon {
    width: 14px;
    height: 14px;
  }
  
  .send-text {
    font-size: 13px;
  }
  
  .image-counter-container {
    padding: 10px 16px;
  }
}

/* 图片缩放过渡动画 */
.image-item img {
  transition: transform 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

/* 图片两侧按钮悬浮效果 */
.side-nav-btn::after {
  content: '';
  position: absolute;
  top: -4px;
  left: -4px;
  right: -4px;
  bottom: -4px;
  border-radius: 50%;
  background: linear-gradient(135deg, rgba(99, 102, 241, 0.1), rgba(79, 70, 229, 0.1));
  opacity: 0;
  transition: opacity 0.3s ease;
  z-index: -1;
}

.side-nav-btn:hover::after {
  opacity: 1;
}

@media (max-width: 480px) {
  .back-btn {
    top: 60px;
    left: 12px;
    padding: 5px 10px;
    height: 34px;
  }
  
  .back-text {
    display: none; /* 在小屏幕上只显示图标 */
  }
  
  .generate-btn {
    padding: 10px 16px;
    font-size: 13px;
  }
  
  .btn-icon-linear {
    width: 16px;
    height: 16px;
  }
  
  .image-counter-container {
    height: auto;
    min-height: 88px;
  }
}
</style>