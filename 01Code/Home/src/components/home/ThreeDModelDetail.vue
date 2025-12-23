<template>
  <div class="model-detail light-theme">
    <!-- 返回按钮 - 更新为与音乐详情页完全一致 -->
    <button class="back-btn" @click="goBack">
      <svg class="back-icon-svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
        <path d="M19 12H5M12 19l-7-7 7-7"/>
      </svg>
      <span class="back-text">返回</span>
    </button>

    <!-- 主要内容区域 -->
    <div class="model-content">
      <!-- 中间3D模型主舞台 -->
      <main class="center">
        <!-- 模型右上角互动按钮区 -->
        <div class="model-interact">
          <button class="interact-btn like-btn" :class="{active: isLiked}" @click="toggleLike">
            <i class="icon">❤</i>
            <span class="count">{{ likeCount }}</span>
          </button>
          <button class="interact-btn collect-btn" :class="{active: isCollected}" @click="toggleCollect">
            <i class="icon">★</i>
            <span class="count">{{ collectCount }}</span>
          </button>
          <button class="interact-btn download-btn" @click="handleDownload">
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

        <div class="model-stage">
          <!-- 3D模型展示容器 -->
          <div class="model-viewer-container">
            <div class="model-viewer">
              <!-- 3D模型占位图 -->
              <div class="model-placeholder">
                <div class="model-icon">
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
                    <path d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"/>
                  </svg>
                </div>
                <div class="model-title">3D MODEL</div>
                <div class="model-sub">AI GENERATED</div>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 模型控制栏 -->
        <div class="model-controls">
          <button class="control-btn rotate-btn" @click="toggleAutoRotate">
            <svg class="rotate-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M23 4v6h-6M1 20v-6h6M3.51 9a9 9 0 0114.85-3.36L23 10M1 14l4.64 4.36A9 9 0 0020.49 15"/>
            </svg>
            <span>{{ isAutoRotate ? '停止旋转' : '自动旋转' }}</span>
          </button>
          <button class="control-btn view-btn" @click="toggleViewMode">
            <svg class="view-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"/>
              <circle cx="12" cy="12" r="3"/>
            </svg>
            <span>{{ isWireframe ? '实体模式' : '线框模式' }}</span>
          </button>
          <button class="control-btn fullscreen-btn" @click="toggleFullscreen">
            <svg class="fullscreen-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M8 3H5a2 2 0 00-2 2v3m18 0V5a2 2 0 00-2-2h-3m0 18h3a2 2 0 002-2v-3M3 16v3a2 2 0 002 2h3"/>
            </svg>
          </button>
        </div>
      </main>

      <!-- 右侧详情 -->
      <aside class="right">
        <!-- 右侧内容区域，包含滚动区域 -->
        <div class="right-scroll-container">
          <div class="right-content">
            <div class="author">
              <img class="avatar" :src="authorAvatarUrl" alt="作者头像" />
              <div class="author-info">
                <div class="name">{{ author.nickname }}</div>
                <div class="id">@model_creator</div>
              </div>
              <button class="follow" :class="{followed: isFollowed}" @click="handleFollow">
                {{ isFollowed ? '已关注' : '关注' }}
              </button>
            </div>

            <h1 class="title">{{ model.title }}</h1>
            <div class="meta">
              <span>{{ model.publishTime }}</span>
              <span>{{ model.tool }}</span>
              <span>使用 {{ model.useCount }} 次</span>
            </div>

            <div class="tags">
              <span class="tag" v-for="tag in model.tags" :key="tag">{{ tag }}</span>
            </div>

            <section>
              <div class="section-header" @click="toggleDesc">
                <h2>作品简介</h2>
                <div class="toggle-icon" :class="{ 'expanded': descExpanded }">▼</div>
              </div>
              <div class="desc-content" :class="{ 'collapsed': !descExpanded }">
                <p class="desc">{{ model.description }}</p>
              </div>
            </section>

            <section class="params-section">
              <div class="section-header">
                <h2>生成参数</h2>
              </div>
              
              <!-- 基础参数 -->
              <div class="params-grid">
                <div class="param-item" v-if="params.model && params.model !== '未公开'">
                  <div class="param-label">模型</div>
                  <div class="param-value">{{ params.model }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">格式</div>
                  <div class="param-value">{{ params.format }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">顶点数</div>
                  <div class="param-value">{{ params.vertices }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">多边形</div>
                  <div class="param-value">{{ params.polygons }}</div>
                </div>
              </div>
              
              <!-- 提示词区域 -->
              <div class="param-block">
                <div class="param-block-header">
                  <span class="param-block-label">正向提示词</span>
                  <button class="copy-btn" @click="copyPrompt(params.positive)">
                    <svg class="copy-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <path d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z"/>
                    </svg>
                    <span>复制</span>
                  </button>
                </div>
                <div class="param-block-content">
                  {{ params.positive }}
                </div>
              </div>
              
              <!-- 参考图区域 -->
              <div class="ref-images-section" v-if="params.refImages && params.refImages.length > 0">
                <div class="section-header">
                  <h3>参考图</h3>
                  <span class="ref-size">{{ params.refSize }}</span>
                </div>
                <div class="ref-images-grid" :class="{single: params.refImages.length === 1}">
                  <img 
                    v-for="(img, idx) in params.refImages" 
                    :key="idx" 
                    :src="img" 
                    alt="参考图" 
                    class="ref-image"
                  />
                </div>
              </div>
              
              <!-- ComfyUI工作流区域 -->
              <div class="workflow-section" v-if="model.tool === 'ComfyUI' && model.workflowPublic">
                <div class="section-header">
                  <h3>工作流</h3>
                </div>
                <button class="view-workflow-btn" @click="viewWorkflow">
                  <svg class="workflow-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <path d="M9 17v-2m3 2v-4m3 4v-6m2 10H5a2 2 0 01-2-2V7a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z"/>
                  </svg>
                  <span>查看工作流</span>
                </button>
              </div>
            </section>
          </div>
        </div>
        
        <!-- 一键同款按钮 - 位置调整到与播放器相同高度 -->
        <div class="action-container">
          <button class="generate-btn" @click="handleSameStyle">
            <svg class="btn-icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M13 10V3L4 14h7v7l9-11h-7z"/>
            </svg>
            <span class="btn-text">一键同款</span>
          </button>
          <button v-if="model.tool === 'ComfyUI' && model.workflowPublic" 
                  class="comfyui-btn" 
                  @click="handleComfyUI">
            <svg class="comfyui-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M10 20l4-16m4 4l4 4-4 4M6 16l-4-4 4-4"/>
            </svg>
            <span class="btn-text">ComfyUI做同款</span>
          </button>
        </div>
      </aside>
    </div>
    
    <!-- 评论区 - 在整个页面最底部 -->
    <div class="comment-section">
      <!-- 评论输入栏 -->
      <div class="comment-input-bar">
        <img class="user-avatar" :src="userAvatarUrl" alt="用户头像" />
        <input type="text" class="comment-input" placeholder="请输入评论" v-model="commentText" />
        <button class="send-btn" @click="handleSend">
          <svg class="send-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M22 2L11 13M22 2l-7 20-4-9-9-4 20-7z"/>
          </svg>
          <span class="send-text">发送</span>
        </button>
      </div>

      <!-- 评论列表 -->
      <div class="comment-list" v-if="comments.length > 0">
        <h3 class="comment-title">评论区</h3>
        <div class="comment-item" v-for="(item, idx) in comments" :key="idx">
          <img class="comment-avatar" :src="getCommentAvatar(idx)" alt="评论者头像" />
          <div class="comment-content">
            <span class="comment-author">{{ item.author || '用户' + (idx + 1) }}</span>
            <p class="comment-text">{{ item.content }}</p>
            <div class="comment-footer">
              <span class="comment-time">{{ item.time }}</span>
              <!-- 添加评论喜欢按钮 -->
              <button class="comment-like-btn" :class="{active: item.liked}" @click="toggleCommentLike(item.id)">
                <svg class="w-4 h-4" :class="item.liked ? 'text-red-500' : 'text-gray-400'" fill="currentColor" viewBox="0 0 24 24">
                  <path d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"/>
                </svg>
                <span>{{ item.likes || 0 }}</span>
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
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

// 获取模型ID
const modelId = ref(route.params.id || '1')

// 响应式数据
const userAvatarUrl = ref("https://picsum.photos/200/200?random=1")
const authorAvatarUrl = ref("https://picsum.photos/200/200?random=2")
const isFollowed = ref(false)
const isLiked = ref(false)
const isCollected = ref(false)
const likeCount = ref(156)
const collectCount = ref(89)
const downloadCount = ref(324)
const shareCount = ref(42)
const descExpanded = ref(true)
const commentText = ref('')
const comments = ref([])
const isAutoRotate = ref(true)
const isWireframe = ref(false)

// 模型数据
const author = ref({ nickname: "3D创作者" })
const model = ref({
  title: "未来城市建筑 - 3D模型",
  publishTime: "2025-03-15 14:30:22",
  tool: "3D生成",
  useCount: 56,
  tags: ["建筑", "未来", "科幻", "城市"],
  description: "这是一个由AI生成的未来风格城市建筑3D模型，包含复杂的几何结构和未来感的设计元素。适合用于游戏开发、影视制作和虚拟现实场景。",
  workflowPublic: false // 假设这是一个3D生成作品，没有ComfyUI工作流
})

// 参数数据
const params = ref({
  positive: "Futuristic city building / Cyberpunk architecture / Clean lines / Geometric shapes / Minimalist design / Metallic surfaces / Glass windows / Neon accents / Night scene / 4K resolution",
  refImages: [
    "https://picsum.photos/120/120?image=200",
    "https://picsum.photos/120/120?image=201",
    "https://picsum.photos/120/120?image=202"
  ],
  refSize: "1024×1024 (3张)",
  model: "Shape-E v2.1",
  format: "GLB / FBX / OBJ",
  vertices: "125,430",
  polygons: "248,760"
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

// 辅助函数：获取评论头像
const getCommentAvatar = (index) => {
  return `https://picsum.photos/200/200?random=${index + 3}`
}

const toggleDesc = () => {
  descExpanded.value = !descExpanded.value
}

const handleFollow = () => { 
  isFollowed.value = !isFollowed.value 
}

const handleSameStyle = () => { 
  alert("正在生成同款模型...") 
}

const handleComfyUI = () => {
  alert("在ComfyUI中打开工作流...")
}

const viewWorkflow = () => {
  alert("查看ComfyUI工作流详情...")
}

const handleSend = () => {
  if (!commentText.value.trim()) {
    alert("请输入评论内容！")
    return
  }
  const now = new Date()
  const timeStr = `${now.getFullYear()}-${(now.getMonth()+1).toString().padStart(2, '0')}-${now.getDate().toString().padStart(2, '0')} ${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`
  comments.value.unshift({ 
    id: Date.now() + Math.random(),
    author: '我', 
    content: commentText.value, 
    time: timeStr,
    likes: 0,
    liked: false
  })
  commentText.value = ''
}

// 评论点赞功能
const toggleCommentLike = (commentId) => {
  const comment = comments.value.find(c => c.id === commentId)
  if (comment) {
    comment.liked = !comment.liked
    comment.likes = comment.liked ? (comment.likes || 0) + 1 : (comment.likes || 0) - 1
  }
}

const toggleLike = () => {
  isLiked.value = !isLiked.value
  likeCount.value = isLiked.value ? likeCount.value + 1 : likeCount.value - 1
  localStorage.setItem('model_liked_' + model.value.title, isLiked.value)
}

const toggleCollect = () => {
  isCollected.value = !isCollected.value
  collectCount.value = isCollected.value ? collectCount.value + 1 : collectCount.value - 1
  localStorage.setItem('model_collected_' + model.value.title, isCollected.value)
}

const handleDownload = () => {
  downloadCount.value++
  alert("开始下载3D模型文件...")
  console.log('开始下载3D模型...')
}

const handleShare = () => {
  shareCount.value++
  const shareUrl = window.location.href
  navigator.clipboard.writeText(shareUrl).then(() => {
    alert("分享链接已复制到剪贴板！")
  }).catch(() => {
    alert("复制链接失败，请手动复制地址栏链接！")
  })
}

// 复制提示词
const copyPrompt = (text) => {
  navigator.clipboard.writeText(text).then(() => {
    alert("提示词已复制！")
  }).catch(() => {
    alert("复制失败，请手动复制")
  })
}

// 模型控制
const toggleAutoRotate = () => {
  isAutoRotate.value = !isAutoRotate.value
  console.log('自动旋转:', isAutoRotate.value ? '开启' : '关闭')
}

const toggleViewMode = () => {
  isWireframe.value = !isWireframe.value
  console.log('视图模式:', isWireframe.value ? '线框模式' : '实体模式')
}

const toggleFullscreen = () => {
  const viewerElement = document.querySelector('.model-viewer-container')
  if (!document.fullscreenElement) {
    viewerElement.requestFullscreen().catch(err => {
      console.log(`全屏请求失败: ${err.message}`)
    })
  } else {
    document.exitFullscreen()
  }
}

// 模拟从API加载数据
const loadModelData = () => {
  // 根据模型ID从API加载数据
  console.log('加载3D模型详情，ID:', modelId.value)
  
  // 这里可以根据 modelId 从API加载数据
  // 模拟不同创作工具的情况
  if (modelId.value === '2') {
    // ComfyUI创作的作品
    model.value.tool = "ComfyUI"
    model.value.workflowPublic = true
    params.value.model = "未公开" // 未公开发布的模型
    params.value.refImages = ["https://picsum.photos/120/120?image=203"]
    params.value.refSize = "512×512 (1张)"
  } else if (modelId.value === '3') {
    // 3D生成的作品
    model.value.tool = "3D生成"
    model.value.workflowPublic = false
  }
  
  // 添加一些测试评论数据
  const now = new Date()
  const oneDayAgo = new Date(now.getTime() - 24 * 60 * 60 * 1000)
  const twoDaysAgo = new Date(now.getTime() - 2 * 24 * 60 * 60 * 1000)
  
  comments.value = [
    {
      id: 1,
      author: '3D爱好者',
      content: '这个未来城市建筑的几何结构太棒了！特别喜欢玻璃窗的设计细节。',
      time: formatTime(twoDaysAgo),
      likes: 8,
      liked: false
    },
    {
      id: 2,
      author: '游戏开发者',
      content: '请问这个模型支持Unity导入吗？我正好在做科幻游戏项目。',
      time: formatTime(oneDayAgo),
      likes: 5,
      liked: false
    },
    {
      id: 3,
      author: 'AI艺术探索者',
      content: '用Shape-E v2.1生成的3D模型质量越来越高了，期待更多作品！',
      time: formatTime(now),
      likes: 12,
      liked: true
    }
  ]
}

// 格式化时间函数
const formatTime = (date) => {
  const now = new Date()
  const diffMs = now - date
  const diffMins = Math.floor(diffMs / (1000 * 60))
  const diffHours = Math.floor(diffMs / (1000 * 60 * 60))
  const diffDays = Math.floor(diffMs / (1000 * 60 * 60 * 24))
  
  if (diffMins < 60) {
    return `${diffMins}分钟前`
  } else if (diffHours < 24) {
    return `${diffHours}小时前`
  } else if (diffDays < 7) {
    return `${diffDays}天前`
  } else {
    return `${date.getFullYear()}-${(date.getMonth()+1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}`
  }
}

// 生命周期
onMounted(() => {
  loadModelData()
  
  const liked = localStorage.getItem('model_liked_' + model.value.title)
  const collected = localStorage.getItem('model_collected_' + model.value.title)
  if (liked) isLiked.value = liked === 'true'
  if (collected) isCollected.value = collected === 'true'
  
  setTimeout(() => window.scrollTo({ top: 0, behavior: 'instant' }), 0)
})
</script>

<style scoped>
/* ===== 全局白色主题 - 与音乐详情页完全一样 ===== */
.model-detail.light-theme {
  background: linear-gradient(135deg, #f8fafc 0%, #f1f5f9 100%);
  min-height: 100vh;
  font-family: Inter, system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  overflow: hidden; 
  position: relative;
  display: flex;
  flex-direction: column;
}

/* ===== 返回按钮样式 - 与音乐详情页完全一致 ===== */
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
.model-content {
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

/* ===== 中间模型舞台 ===== */
.center {
  grid-column: 1;
  grid-row: 1;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;
  position: relative;
}

/* 模型互动按钮区 */
.model-interact {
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
  background: rgba(255, 255, 255, 0.9);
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
  border: 1px solid #e5e7eb;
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

.model-stage {
  flex: 1;
  padding: 70px 0px 0px;
  min-height: 0;
}

/* 3D模型查看器容器 */
.model-viewer-container {
  width: 100%;
  height: 100%;
  position: relative;
}

.model-viewer {
  width: 100%;
  height: 100%;
  border-radius: 20px;
  background: linear-gradient(135deg, #ffffff, #f8fafc);
  position: relative;
  box-shadow: 0 8px 30px rgba(99, 102, 241, 0.1);
  overflow: hidden;
  border: 1px solid #e5e7eb;
  display: flex;
  align-items: center;
  justify-content: center;
}

.model-placeholder {
  text-align: center;
}

.model-icon {
  width: 80px;
  height: 80px;
  margin: 0 auto 20px;
  color: #4f46e5;
}

.model-title {
  font-size: 32px;
  letter-spacing: 4px;
  color: #4f46e5;
  margin-bottom: 8px;
  font-weight: 700;
}

.model-sub {
  font-size: 12px;
  color: #6b7280;
  letter-spacing: 2px;
  font-weight: 500;
}

/* 模型控制栏 */
.model-controls {
  flex-shrink: 0;
  height: 88px;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 24px;
  background: #ffffff;
  border-top: 1px solid #e5e7eb;
  border-radius: 0 0 12px 12px;
  box-sizing: border-box;
}

.control-btn {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 12px;
  background: transparent;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  color: #4f46e5;
  cursor: pointer;
  transition: all 0.2s ease;
  font-size: 14px;
}

.control-btn:hover {
  background: rgba(99, 102, 241, 0.1);
  border-color: #c7d2fe;
}

.rotate-icon, .view-icon, .fullscreen-icon {
  width: 18px;
  height: 18px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.fullscreen-btn {
  margin-left: auto;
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
  overflow-y: auto;
  position: relative;
  padding-bottom: 20px;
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

/* ===== 一键同款按钮 - 新位置（与模型控制栏高度相同）===== */
.action-container {
  flex-shrink: 0;
  height: 88px;
  padding: 12px 32px;
  background: #ffffff;
  border-top: 1px solid #e5e7eb;
  box-sizing: border-box;
  display: flex;
  flex-direction: column;
  gap: 8px;
  border-radius: 0 0 16px 16px;
}

.generate-btn, .comfyui-btn {
  flex: 1;
  width: 100%;
  padding: 8px 24px;
  border: none;
  border-radius: 12px;
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
}

.generate-btn {
  background: linear-gradient(135deg, #8b5cf6, #7c3aed);
  color: white;
  box-shadow: 0 4px 15px rgba(139, 92, 246, 0.3);
}

.generate-btn:hover {
  transform: translateY(-1px);
  box-shadow: 0 6px 20px rgba(139, 92, 246, 0.4);
}

.comfyui-btn {
  background: linear-gradient(135deg, #10b981, #059669);
  color: white;
  box-shadow: 0 4px 15px rgba(16, 185, 129, 0.3);
}

.comfyui-btn:hover {
  transform: translateY(-1px);
  box-shadow: 0 6px 20px rgba(16, 185, 129, 0.4);
}

.btn-icon-linear, .comfyui-icon {
  width: 18px;
  height: 18px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.btn-text {
  font-size: 14px;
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
}

.avatar {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  object-fit: cover;
  margin-right: 12px;
  border: 2px solid #e5e7eb;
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
}

.follow:hover {
  background: rgba(99, 102, 241, 0.1);
}

.follow.followed {
  background: #6366f1;
  color: white;
}

.follow.followed:hover {
  background: #4f46e5;
}

.title {
  font-size: 24px;
  color: #1e293b;
  margin-bottom: 6px;
  font-weight: 700;
}

.meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #64748b;
  margin-bottom: 12px;
}

.tag {
  display: inline-block;
  font-size: 12px;
  padding: 4px 10px;
  border-radius: 999px;
  border: 1px solid #e5e7eb;
  color: #6366f1;
  margin-right: 8px;
  margin-bottom: 8px;
  background: rgba(99, 102, 241, 0.05);
  font-weight: 500;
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

.section-header h3 {
  font-size: 14px;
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

.desc-content {
  overflow: hidden;
  transition: max-height 0.4s ease;
}

.desc-content.collapsed {
  max-height: 0 !important;
}

.desc-content:not(.collapsed) {
  max-height: 500px;
}

.desc {
  font-size: 14px;
  color: #475569;
  line-height: 1.6;
  margin: 0;
}

/* 复制按钮 */
.copy-btn {
  display: flex;
  align-items: center;
  gap: 4px;
  padding: 4px 8px;
  background: transparent;
  border: 1px solid #e5e7eb;
  border-radius: 4px;
  color: #64748b;
  font-size: 11px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.copy-btn:hover {
  background: #f8fafc;
  color: #4f46e5;
  border-color: #c7d2fe;
}

.copy-icon {
  width: 12px;
  height: 12px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
}

/* ===== 生成参数区域 ===== */
.params-section {
  margin-top: 26px;
}

.params-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
  margin-bottom: 20px;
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

.param-block-content {
  font-size: 14px;
  color: #475569;
  line-height: 1.5;
  word-break: break-word;
}

/* ===== 参考图区域 ===== */
.ref-images-section {
  background: #f8fafc;
  border-radius: 10px;
  border: 1px solid #e5e7eb;
  overflow: hidden;
  margin-top: 16px;
}

.ref-images-section .section-header {
  padding: 14px 16px;
  margin-bottom: 0;
  border-bottom: 1px solid #e5e7eb;
  background: #f1f5f9;
}

.ref-size {
  font-size: 12px;
  color: #64748b;
}

.ref-images-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 12px;
  padding: 20px 16px;
}

.ref-images-grid.single {
  grid-template-columns: 1fr;
}

.ref-image {
  width: 100%;
  height: auto;
  border-radius: 8px;
  border: 1px solid #e5e7eb;
  object-fit: cover;
  aspect-ratio: 1/1;
}

/* ===== 工作流区域 ===== */
.workflow-section {
  background: #f8fafc;
  border-radius: 10px;
  border: 1px solid #e5e7eb;
  overflow: hidden;
  margin-top: 16px;
}

.workflow-section .section-header {
  padding: 14px 16px;
  margin-bottom: 0;
  border-bottom: 1px solid #e5e7eb;
  background: #f1f5f9;
}

.view-workflow-btn {
  width: 100%;
  padding: 16px;
  background: transparent;
  border: none;
  color: #6366f1;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  transition: all 0.2s ease;
}

.view-workflow-btn:hover {
  background: rgba(99, 102, 241, 0.05);
}

.workflow-icon {
  width: 18px;
  height: 18px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
}

/* ===== 评论区 - 在整个页面最底部 ===== */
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
.comment-content {
  flex: 1;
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
.comment-like-btn .w-4.h-4 {
  width: 16px;
  height: 16px;
}

/* 响应式调整 */
@media (max-width: 1200px) {
  .model-content {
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
  
  .action-container {
    position: sticky;
    bottom: 0;
    height: auto;
    padding: 12px 16px;
  }
  
  .generate-btn, .comfyui-btn {
    padding: 10px 20px;
    font-size: 14px;
  }
  
  .comment-section {
    padding: 16px;
  }
  
  .back-btn {
    top: 80px;
    left: 20px;
  }
}

@media (max-width: 768px) {
  .model-content {
    padding: 12px;
    gap: 12px;
  }
  
  .right-content {
    padding: 20px 16px;
  }
  
  .action-container {
    padding: 12px 16px;
  }
  
  .generate-btn, .comfyui-btn {
    padding: 10px 16px;
    font-size: 13px;
  }
  
  .model-interact {
    top: 10px;
    right: 10px;
    gap: 8px;
  }
  
  .interact-btn {
    padding: 6px 10px;
    font-size: 12px;
    min-width: 55px;
  }
  
  .icon-linear {
    width: 14px;
    height: 14px;
  }
  
  .model-controls {
    padding: 10px 16px;
    gap: 8px;
    flex-wrap: wrap;
    height: auto;
    min-height: 88px;
  }
  
  .control-btn {
    padding: 6px 10px;
    font-size: 13px;
  }
  
  .rotate-icon, .view-icon, .fullscreen-icon {
    width: 16px;
    height: 16px;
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
  
  .comment-list {
    padding: 12px;
  }
  
  .ref-images-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .ref-images-grid.single {
    grid-template-columns: 1fr;
  }
  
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
}

@media (max-width: 480px) {
  .params-grid {
    grid-template-columns: 1fr;
  }
  
  .ref-images-grid {
    grid-template-columns: 1fr;
  }
  
  .action-container {
    padding: 10px 12px;
  }
  
  .generate-btn, .comfyui-btn {
    padding: 8px 14px;
    font-size: 12px;
  }
  
  .btn-icon-linear, .comfyui-icon {
    width: 16px;
    height: 16px;
  }
  
  .back-btn {
    top: 60px;
    left: 12px;
    padding: 5px 10px;
    height: 34px;
  }
  
  .back-text {
    display: none; /* 在小屏幕上只显示图标 */
  }
}
</style>