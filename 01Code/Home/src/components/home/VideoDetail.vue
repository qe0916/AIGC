<<<<<<< HEAD
<template>
  <div class="video-detail light-theme">
    <!-- 返回按钮 - 更新为与其他页面完全一致 -->
    <button class="back-btn" @click="goBack">
      <svg class="back-icon-svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
        <path d="M19 12H5M12 19l-7-7 7-7"/>
      </svg>
      <span class="back-text">返回</span>
    </button>

    <!-- 主要内容区域 -->
    <div class="video-content">
      <!-- 中间视频主舞台 -->
      <main class="center">
        <!-- 视频右上角互动按钮区 -->
        <div class="video-interact">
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

        <div class="video-stage">
          <!-- 视频播放器 -->
          <div class="video-player-container">
            <div class="video-player">
              <video 
                ref="videoRef"
                class="video-element"
                :src="videoSrc"
                controls
                preload="auto"
                @play="onVideoPlay"
                @pause="onVideoPause"
              ></video>
            </div>
          </div>
        </div>
        
        <!-- 视频播放器控制栏 -->
        <div class="player-controls">
          <button class="control-btn play-pause-btn" @click="toggleVideoPlay">
            <svg v-if="!isVideoPlaying" class="play-icon" fill="currentColor" viewBox="0 0 24 24">
              <path d="M8 5v14l11-7z"/>
            </svg>
            <svg v-else class="pause-icon" fill="currentColor" viewBox="0 0 24 24">
              <path d="M6 19h4V5H6v14zm8-14v14h4V5h-4z"/>
            </svg>
          </button>
          <div class="time-display">
            <span class="current-time">0:00</span> / <span class="duration">0:05</span>
          </div>
          <div class="progress-bar">
            <div class="progress-fill"></div>
          </div>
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
                <div class="id">@video_creator</div>
              </div>
              <button class="follow" :class="{followed: isFollowed}" @click="handleFollow">
                {{ isFollowed ? '已关注' : '关注' }}
              </button>
            </div>

            <h1 class="title">{{ work.title }}</h1>
            <div class="meta">
              <span>{{ work.publishTime }}</span>
              <span>{{ work.tool }}</span>
              <span>使用 {{ work.useCount }} 次</span>
            </div>

            <div class="tags">
              <span class="tag">{{ work.tag }}</span>
            </div>

            <section>
              <div class="section-header" @click="toggleIntro">
                <h2>作品简介</h2>
                <div class="toggle-icon" :class="{ 'expanded': !isIntroCollapsed }">▼</div>
              </div>
              <div class="desc-content" :class="{ 'collapsed': isIntroCollapsed }">
                <p class="desc">{{ work.intro }}</p>
              </div>
            </section>

            <section class="params-section">
              <div class="section-header">
                <h2>生成参数</h2>
                <button class="copy-all-btn" @click="copyAllParams">
                  <svg class="copy-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <path d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z"/>
                  </svg>
                  <span>复制全部</span>
                </button>
              </div>
              
              <!-- 基础参数 -->
              <div class="params-grid">
                <div class="param-item">
                  <div class="param-label">模型</div>
                  <div class="param-value">{{ params.model }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">视频尺寸</div>
                  <div class="param-value">{{ params.videoSize }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">时长</div>
                  <div class="param-value">{{ params.duration }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">参考图尺寸</div>
                  <div class="param-value">{{ params.refSize }}</div>
                </div>
              </div>
              
              <!-- 提示词区域 -->
              <div class="param-block">
                <div class="param-block-label">正向提示词</div>
                <div class="param-block-content">
                  {{ params.positive }}
                </div>
              </div>
              
              <div class="param-block">
                <div class="param-block-label">反向提示词</div>
                <div class="param-block-content">
                  {{ params.negative }}
                </div>
              </div>
              
              <!-- 参考图区域 -->
              <div class="ref-images-section">
                <div class="section-header">
                  <h3>参考图</h3>
                </div>
                <div class="ref-images-grid">
                  <img 
                    v-for="(img, idx) in params.refImgs" 
                    :key="idx" 
                    :src="img" 
                    alt="参考图" 
                    class="ref-image"
                  />
                </div>
              </div>
            </section>
          </div>
        </div>
        
        <!-- 一键同款按钮 - 位置调整到与播放器控制栏相同高度 -->
        <div class="generate-container">
          <button class="generate-btn" @click="handleSameStyle">
            <svg class="btn-icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M13 10V3L4 14h7v7l9-11h-7z"/>
            </svg>
            <span class="btn-text">一键同款</span>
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
      <div class="comment-list" v-if="sortedComments.length > 0">
        <h3 class="comment-title">评论区</h3>
        <div class="comment-item" v-for="(item, idx) in sortedComments" :key="item.id">
          <img class="comment-avatar" :src="item.avatar || getCommentAvatar(idx)" alt="评论者头像" />
          <div class="comment-content">
            <span class="comment-author">{{ item.author || '用户' + (idx + 1) }}</span>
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
=======
<!-- src/Components/home/VideoDetail.vue -->
<template>
  <div class="work-detail-page">
    <!-- 返回按钮 -->
    <button class="back-btn" @click="goBack">
      <i class="back-icon">&lt;</i>
    </button>

    <!-- 视频区域-->
    <div class="video-area">
      <div class="video-player">
        <!-- 主视频 -->
        <video 
          ref="videoRef"
          class="video-content"
          :src="videoSrc"
          controls
          preload="auto"
        ></video>
      </div>
      
      <!-- 视频右上角互动按钮区 -->
      <div class="video-interact">
        <button class="interact-btn like-btn" :class="{active: isLiked}" @click="toggleLike">
          <i class="icon">❤</i>
          <span class="count">{{ likeCount }}</span>
        </button>
        <button class="interact-btn collect-btn" :class="{active: isCollected}" @click="toggleCollect">
          <i class="icon">★</i>
          <span class="count">{{ collectCount }}</span>
        </button>
        <button class="interact-btn share-btn" @click="handleShare">
          <i class="icon">🔗</i>
          <span class="count">分享</span>
        </button>
      </div>
    </div>

    <!-- 右侧信息+按钮 -->
    <div class="info-wrap">
      <div class="info-header">
        <div class="user-info">
          <img class="author-avatar" :src="authorAvatarUrl" alt="作者头像" />
          <span class="author-nickname">{{ author.nickname }}</span>
          <button class="follow-btn" :class="{followed: isFollowed}" @click="handleFollow">
            {{ isFollowed ? '已关注' : '+ 关注' }}
          </button>
        </div>
      </div>

      <div class="info-area">
        <div class="work-base">
          <h2 class="work-title">{{ work.title }}</h2>
          <p class="work-meta">{{ work.publishTime }} | {{ work.tool }} | 已被使用{{ work.useCount }}次</p>
          <span class="work-tag">{{ work.tag }}</span>
        </div>

        <div class="intro-section">
          <div class="section-header">
            <h3>简介</h3>
            <button class="toggle-btn" @click="toggleIntro">
              {{ isIntroCollapsed ? '展开 ▼' : '收起 ▲' }}
            </button>
          </div>
          <p class="intro-content" v-show="!isIntroCollapsed">{{ work.intro }}</p>
        </div>

        <div class="params-section">
          <div class="section-header">
            <h3>生成参数</h3>
            <div class="header-actions">
              <button class="copy-btn" @click="copyAllParams">复制全部</button>
              <button class="toggle-btn" @click="toggleParams">
                {{ isParamsCollapsed ? '展开 ▼' : '收起 ▲' }}
              </button>
            </div>
          </div>
          <div class="params-content-wrapper" v-show="!isParamsCollapsed">
            <div class="params-content">
              <div class="param-item">
                <span class="param-label">正向提示词:</span>
                <span class="param-value">{{ params.positive }}</span>
              </div>
              <div class="param-item">
                <span class="param-label">负向提示词:</span>
                <span class="param-value">{{ params.negative }}</span>
              </div>
              <div class="param-item">
                <span class="param-label">参考图:</span>
                <div class="ref-imgs">
                  <img v-for="(img, idx) in params.refImgs" :key="idx" :src="img" alt="参考图" class="ref-img" />
                </div>
              </div>
              <div class="param-item">
                <span class="param-label">参考图尺寸:</span>
                <span class="param-value">{{ params.refSize }}</span>
              </div>
              <div class="param-item">
                <span class="param-label">模型:</span>
                <span class="param-value">{{ params.model }}</span>
              </div>
              <div class="param-item">
                <span class="param-label">视频尺寸:</span>
                <span class="param-value">{{ params.videoSize }}</span>
              </div>
              <div class="param-item">
                <span class="param-label">视频时长:</span>
                <span class="param-value">{{ params.duration }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <button class="same-style-btn" @click="handleSameStyle">一键同款</button>
    </div>

    <!-- 评论输入栏 -->
    <div class="comment-input-bar">
      <img class="user-avatar" :src="userAvatarUrl" alt="用户头像" />
      <input type="text" class="comment-input" placeholder="请输入评论" v-model="commentText" />
      <button class="send-btn" @click="handleSend">发送</button>
    </div>

    <!-- 评论列表 -->
    <div class="comment-list" v-if="comments.length > 0">
      <h3 class="comment-title">评论区</h3>
      <div class="comment-item" v-for="(item, idx) in comments" :key="idx">
        <img class="comment-avatar" :src="userAvatarUrl" alt="评论者头像" />
        <div class="comment-content">
          <span class="comment-author">我</span>
          <p class="comment-text">{{ item.content }}</p>
          <span class="comment-time">{{ item.time }}</span>
        </div>
      </div>
    </div>
    
    <!-- 评论为空时的提示 -->
    <div class="empty-comment" v-else>
      <div class="empty-content">
        <span class="empty-icon">💬</span>
        <p class="empty-text">还没有评论，快来抢沙发吧~</p>
      </div>
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
    </div>
  </div>
</template>

<script setup>
<<<<<<< HEAD
import { ref, computed, onMounted } from 'vue'
=======
import { ref, onMounted } from 'vue'
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

// 获取视频ID
<<<<<<< HEAD
const videoId = computed(() => {
  return route.params.id || '1'
})
=======
const videoId = ref(route.params.id || '1')
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63

// 响应式数据
const videoSrc = ref("https://test-videos.co.uk/vids/bigbuckbunny/mp4/h264/720/Big_Buck_Bunny_720_10s_1MB.mp4")
const userAvatarUrl = ref("https://picsum.photos/200/200?random=1")
const authorAvatarUrl = ref("https://picsum.photos/200/200?random=2")
const isIntroCollapsed = ref(false)
<<<<<<< HEAD
=======
const isParamsCollapsed = ref(false)
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
const isFollowed = ref(false)
const isLiked = ref(false)
const isCollected = ref(false)
const likeCount = ref(299)
const collectCount = ref(156)
<<<<<<< HEAD
const downloadCount = ref(128)
const shareCount = ref(86)
const isVideoPlaying = ref(false)
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
const commentText = ref('')
const comments = ref([])
const author = ref({ nickname: "樱井川奈" })
const work = ref({
  title: "山",
  publishTime: "2025-09-28 13:25:44",
  tool: "视频生成",
  useCount: 2,
  tag: "影视制作",
<<<<<<< HEAD
  intro: "清隐居山间茶舍，阳光透缝树叶洒落在青巷地面，一条小溪缓缓流淌，鸟儿飞翔穿越树林，镜头缓慢向前推进，带有微风吹动树叶的细节，画面色彩柔和，质感写实"
=======
  intro: "无"
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
})
const params = ref({
  positive: "清隐居山间茶舍，阳光透缝树叶洒落在青巷地面，一条小溪缓缓流淌，鸟儿飞翔穿越树林，镜头缓慢向前推进，带有微风吹动树叶的细节，画面色彩柔和，质感写实",
  negative: "模糊,低分辨率,人物,建筑,文字,水印,失真,过曝,欠曝",
  refImgs: [
    "https://picsum.photos/80/80?image=100",
    "https://picsum.photos/80/80?image=101"
  ],
  refSize: "首尾帧（1024×768）",
  model: "jrmeng_12v_340_pro",
  videoSize: "1920×1080",
  duration: "0:05"
})

<<<<<<< HEAD
// 计算属性 - 用于排序评论
const sortedComments = computed(() => {
  const sorted = [...comments.value]
  return sorted.sort((a, b) => b.id - a.id)
})

// ================== 返回按钮逻辑 - 与其他页面完全一样 ==================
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

=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
// 方法
const toggleIntro = () => { 
  isIntroCollapsed.value = !isIntroCollapsed.value 
}

<<<<<<< HEAD
=======
const toggleParams = () => { 
  isParamsCollapsed.value = !isParamsCollapsed.value 
}

>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
const copyAllParams = () => {
  const paramsText = `正向提示词: ${params.value.positive}\n负向提示词: ${params.value.negative}\n参考图尺寸: ${params.value.refSize}\n模型: ${params.value.model}\n视频尺寸: ${params.value.videoSize}\n视频时长: ${params.value.duration}`
  navigator.clipboard.writeText(paramsText).then(() => {
    alert("参数已复制！")
  }).catch(() => {
    alert("复制失败，请手动复制")
  })
}

<<<<<<< HEAD
=======
const goBack = () => { 
  router.go(-1) 
}

>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
const handleFollow = () => { 
  isFollowed.value = !isFollowed.value 
}

const handleSameStyle = () => { 
  alert("正在生成同款视频...") 
}

const handleSend = () => {
  if (!commentText.value.trim()) {
    alert("请输入评论内容！")
    return
  }
  const now = new Date()
<<<<<<< HEAD
  const timeStr = `${now.getMonth()+1}月${now.getDate()}日 ${now.getHours()}:${now.getMinutes().toString().padStart(2, '0')}`
  comments.value.unshift({ 
    id: comments.value.length + 1,
    author: '我',
    avatar: userAvatarUrl.value,
    content: commentText.value, 
    time: timeStr,
    likes: 0,
    liked: false
  })
=======
  const timeStr = `${now.getFullYear()}-${(now.getMonth()+1).toString().padStart(2, '0')}-${now.getDate().toString().padStart(2, '0')} ${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`
  comments.value.unshift({ content: commentText.value, time: timeStr })
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
  commentText.value = ''
}

const toggleLike = () => {
  isLiked.value = !isLiked.value
  likeCount.value = isLiked.value ? likeCount.value + 1 : likeCount.value - 1
  localStorage.setItem('work_liked_' + work.value.title, isLiked.value)
}

const toggleCollect = () => {
  isCollected.value = !isCollected.value
  collectCount.value = isCollected.value ? collectCount.value + 1 : collectCount.value - 1
  localStorage.setItem('work_collected_' + work.value.title, isCollected.value)
}

<<<<<<< HEAD
const handleDownload = () => {
  downloadCount.value++
  alert("开始下载视频文件...")
  console.log('开始下载视频...')
}

const handleShare = () => {
  shareCount.value++
=======
const handleShare = () => {
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
  const shareUrl = window.location.href
  navigator.clipboard.writeText(shareUrl).then(() => {
    alert("分享链接已复制到剪贴板！")
  }).catch(() => {
    alert("复制链接失败，请手动复制地址栏链接！")
  })
}

<<<<<<< HEAD
// 评论点赞功能
const toggleCommentLike = (commentId) => {
  const comment = comments.value.find(c => c.id === commentId)
  if (comment) {
    comment.liked = !comment.liked
    comment.likes = comment.liked ? comment.likes + 1 : comment.likes - 1
  }
}

// 视频控制
const videoRef = ref(null)

const toggleVideoPlay = () => {
  if (videoRef.value) {
    if (isVideoPlaying.value) {
      videoRef.value.pause()
    } else {
      videoRef.value.play()
    }
  }
}

const onVideoPlay = () => {
  isVideoPlaying.value = true
}

const onVideoPause = () => {
  isVideoPlaying.value = false
}

const toggleFullscreen = () => {
  const videoElement = videoRef.value
  if (!document.fullscreenElement) {
    videoElement.requestFullscreen().catch(err => {
      console.log(`全屏请求失败: ${err.message}`)
    })
  } else {
    document.exitFullscreen()
  }
}

// 生命周期
onMounted(() => {
  console.log('加载视频详情，ID:', videoId.value)
  console.log('路由参数:', route.params)
  console.log('查询参数:', route.query)
=======
// 生命周期
onMounted(() => {
  console.log('加载视频详情，ID:', videoId.value)
  // 这里可以根据 videoId 从API加载数据
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
  
  const liked = localStorage.getItem('work_liked_' + work.value.title)
  const collected = localStorage.getItem('work_collected_' + work.value.title)
  if (liked) isLiked.value = liked === 'true'
  if (collected) isCollected.value = collected === 'true'
  
<<<<<<< HEAD
  // 添加一些示例评论数据
  comments.value = [
    {
      id: 1,
      author: '视频爱好者',
      avatar: getCommentAvatar(1),
      content: '这个视频效果太棒了！光影处理得特别好',
      time: '2025-10-01 14:30',
      likes: 12,
      liked: false
    },
    {
      id: 2,
      author: 'AI艺术家',
      avatar: getCommentAvatar(2),
      content: '参考图的选择很有创意，学习了！',
      time: '2025-10-01 10:15',
      likes: 8,
      liked: false
    },
    {
      id: 3,
      author: '影视制作人',
      avatar: getCommentAvatar(3),
      content: '这个转场效果是怎么实现的？求教程！',
      time: '2025-09-30 18:45',
      likes: 15,
      liked: false
    }
  ]
  
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
  setTimeout(() => window.scrollTo({ top: 0, behavior: 'instant' }), 0)
})
</script>

<style scoped>
<<<<<<< HEAD
/* ===== 全局白色主题 ===== */
.video-detail.light-theme {
  background: linear-gradient(135deg, #f8fafc 0%, #f1f5f9 100%);
  min-height: 100vh;
  font-family: Inter, system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  overflow: hidden; 
  position: relative;
  display: flex;
  flex-direction: column;
}

/* ===== 返回按钮样式 - 与其他页面完全一致 ===== */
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
.video-content {
  display: grid;
  grid-template-columns: minmax(0, 2fr) minmax(0, 1fr);
  grid-template-rows: 720px;
  gap: 20px;
  padding: 20px 5%; 
  background-color: transparent;
  color: #1e293b;
=======
/* 全局样式 */
* { margin: 0; padding: 0; box-sizing: border-box; }
body { overflow-x: hidden !important; }

.work-detail-page {
  display: grid;
  grid-template-columns: minmax(0, 2fr) minmax(0, 1fr);
  grid-template-rows: 720px auto auto;
  gap: 20px;
  padding: 20px 5%; 
  background-color: #f5f5f5;
  min-height: 100vh;
  color: #333;
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
  width: 100%;
  max-width: 100%;
  margin: 0 auto;
  overflow-x: hidden !important;
<<<<<<< HEAD
  flex: 1;
}

/* ===== 中间视频舞台 ===== */
.center {
  grid-column: 1;
  grid-row: 1;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;
  position: relative;
}

/* 视频互动按钮区 */
=======
}

/* 返回按钮 */
.back-btn {
  position: absolute;
  top: 24px; left: 35px;
  width: 40px; height: 40px;
  border-radius: 50%; border: none;
  background-color: #8f96a3; color: #ffffff;
  font-weight: 900; cursor: pointer;
  display: flex; align-items: center; justify-content: center;
  font-size: 20px; z-index: 10;
  transition: all 0.2s ease;
  font-style: normal !important;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.2);
}
.back-btn:hover { 
  background-color: #707c8f;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.25);
}
.back-btn:active { 
  transform: scale(0.95);
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.2);
}
.back-icon {
  font-style: normal;
  display: block;
  line-height: 1;
  font-weight: bold;
}

/* 视频区域 */
.video-area {
  width: 100%; 
  height: 100%;
  position: relative;
}

.video-player {
  width: 100%; 
  height: 100%; 
  border-radius: 12px; overflow: hidden;
  background: #f5f5f5; position: relative;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
  border: 1px solid rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center; 
  justify-content: center; 
  padding-top: 25px;
}

.video-content {
  width: 100%; 
  height: 100%;
  object-fit: contain; 
}

/* 视频互动按钮*/
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
.video-interact {
  position: absolute;
  top: 15px;
  right: 15px;
<<<<<<< HEAD
  display: flex; 
  gap: 12px; 
  z-index: 2;
=======
  display: flex; gap: 12px; z-index: 2;
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
  align-items: center;
}

.interact-btn {
<<<<<<< HEAD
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
=======
  border: none; background: rgba(255,255,255,0.9);
  border-radius: 20px; padding: 8px 14px;
  display: flex; align-items: center; gap: 6px;
  color: #333; cursor: pointer; font-size: 14px;
  transition: all 0.2s ease;
  backdrop-filter: blur(5px);
  box-shadow: 0 3px 10px rgba(0, 0, 0, 0.15);
  font-style: normal !important;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  min-width: 65px;
}

.interact-btn:hover {
  background: rgba(255,255,255,1);
  transform: translateY(-1px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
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

<<<<<<< HEAD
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

.video-stage {
  flex: 1;
  padding: 70px 0px 0px;
  min-height: 0;
}

/* 视频播放器容器 */
.video-player-container {
  width: 100%;
  height: 100%;
  position: relative;
}

.video-player {
  width: 100%;
  height: 100%;
  border-radius: 20px;
  background: linear-gradient(135deg, #ffffff, #f8fafc);
  position: relative;
  box-shadow: 0 8px 30px rgba(99, 102, 241, 0.1);
  overflow: hidden;
  border: 1px solid #e5e7eb;
}

.video-element {
  width: 100%;
  height: 100%;
  object-fit: contain;
  background-color: #000;
}

/* 自定义播放器控制栏 */
.player-controls {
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
  background: transparent;
  border: none;
  color: #4f46e5;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 8px;
  border-radius: 8px;
  transition: all 0.2s ease;
  flex-shrink: 0;
}

.control-btn:hover {
  background: rgba(99, 102, 241, 0.1);
}

.play-icon, .pause-icon {
  width: 24px;
  height: 24px;
  flex-shrink: 0;
}

.fullscreen-icon {
  width: 20px;
  height: 20px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
  flex-shrink: 0;
}

.time-display {
  font-size: 14px;
  color: #64748b;
  font-family: 'Courier New', monospace;
  min-width: 80px;
  flex-shrink: 0;
}

.progress-bar {
  flex: 1;
  height: 4px;
  background: #e5e7eb;
  border-radius: 2px;
  overflow: hidden;
}

.progress-fill {
  width: 30%;
  height: 100%;
  background: #4f46e5;
  border-radius: 2px;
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

/* ===== 一键同款按钮 - 新位置（与播放器控制栏高度相同）===== */
.generate-container {
  flex-shrink: 0;
  height: 88px;
  padding: 12px 32px;
  background: #ffffff;
  border-top: 1px solid #e5e7eb;
  box-sizing: border-box;
  display: flex;
  align-items: center;
  border-radius: 0 0 16px 16px;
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

.btn-icon-linear {
  width: 20px;
  height: 20px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.btn-text {
  font-size: 16px;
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

/* 复制全部按钮 */
.copy-all-btn {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 6px 12px;
  background: transparent;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  color: #64748b;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.copy-all-btn:hover {
  background: #f8fafc;
  color: #4f46e5;
  border-color: #c7d2fe;
}

.copy-icon {
  width: 14px;
  height: 14px;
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

.param-block-label {
  font-size: 12px;
  color: #64748b;
  margin-bottom: 8px;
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

.ref-images-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
  padding: 20px 16px;
}

.ref-image {
  width: 100%;
  height: auto;
  border-radius: 8px;
  border: 1px solid #e5e7eb;
  object-fit: cover;
  aspect-ratio: 1/1;
}

/* ===== 评论区 - 在整个页面最底部 ===== */
.comment-section {
  width: 100%;
  max-width: 100%;
  margin: 0 auto;
  padding: 20px 5%;
  background-color: #ffffff;
  border-top: 1px solid #e5e7eb;
=======
.like-btn.active .icon, .like-btn.active .count { color: #ff4d4f; }
.collect-btn.active .icon, .collect-btn.active .count { color: #faad14; }

/* 右侧容器 */
.info-wrap {
  display: flex; 
  flex-direction: column; 
  gap: 12px; 
  height: 100%; 
}

.info-header {
  background: #fff; border-radius: 8px;
  border: 1px solid #e5e7eb; padding: 10px;
  position: sticky; top: 0; z-index: 5;
}

.info-area {
  display: flex; flex-direction: column; gap: 16px; flex: 1;
  padding-right: 8px; overflow-y: auto;
}

.info-area::-webkit-scrollbar { width: 6px; }
.info-area::-webkit-scrollbar-track { background: #f8f9fa; border-radius: 4px; }
.info-area::-webkit-scrollbar-thumb { background: #c1c5cb; border-radius: 4px; }
.info-area::-webkit-scrollbar-thumb:hover { background: #a8adb5; }

/* 用户信息 */
.user-info {
  display: flex; align-items: center; gap: 10px; width: 100%;
}
.author-avatar {
  width: 50px; height: 50px;
  border-radius: 50%; object-fit: cover; flex-shrink: 0;
}
.author-nickname {
  font-weight: 600; font-size: 16px;
  white-space: nowrap; overflow: hidden; text-overflow: ellipsis;
  font-style: normal;
}
.follow-btn {
  margin-left: auto; padding: 6px 16px; border: none;
  background-color: #0ea5e9; color: #fff; border-radius: 6px;
  cursor: pointer; font-size: 14px; white-space: nowrap;
  transition: all 0.2s ease; font-style: normal;
}
.follow-btn:hover { background-color: #38bdf8; }
.follow-btn:active { background-color: #0284c7; transform: scale(0.98); }

/* 内容区域 */
.work-base, .intro-section, .params-section {
  padding: 10px; background: #fff;
  border-radius: 8px; border: 1px solid #e5e7eb;
  width: 100%;
}

.work-title { margin: 0 0 6px 0; font-size: 18px; font-style: normal; }
.work-meta { margin: 0 0 6px 0; color: #6b7280; font-size: 14px; font-style: normal; }
.work-tag {
  display: inline-block; padding: 2px 8px;
  background: #f3f4f6; border-radius: 4px;
  font-size: 12px; color: #6b7280; font-style: normal;
}

.section-header {
  display: flex; align-items: center;
  justify-content: space-between; margin-bottom: 6px;
}
.section-header h3 { margin: 0; font-size: 16px; font-style: normal; }
.header-actions { display: flex; gap: 4px; align-items: center; }

.toggle-btn, .copy-btn {
  border: none; background: transparent; color: #6b7280;
  font-size: 12px; cursor: pointer; padding: 2px 6px;
  display: flex; align-items: center; gap: 2px;
  border-radius: 4px; transition: all 0.2s ease;
  font-style: normal;
}
.toggle-btn:hover, .copy-btn:hover { background-color: #f3f4f6; color: #374151; }

.param-item { margin-bottom: 8px; font-size: 14px; font-style: normal; }
.param-label { display: inline-block; width: 80px; font-weight: 500; font-style: normal; }
.param-value { color: #6b7280; word-break: break-all; font-style: normal; }

.ref-imgs { display: flex; gap: 12px; margin-top: 4px; flex-wrap: wrap; }
.ref-img { width: 80px; height: auto; border-radius: 4px; border: 1px solid #e5e7eb; }

/* 一键同款按钮 */
.same-style-btn {
  padding: 12px 0; border: none; background-color: #52c41a;
  color: #fff; border-radius: 6px; font-size: 16px; cursor: pointer;
  transition: all 0.2s ease; width: 100%; 
  font-style: normal;
  box-shadow: 0 3px 10px rgba(82, 196, 26, 0.3);
  margin-top: auto; 
}
.same-style-btn:hover { 
  background-color: #73d13d;
  box-shadow: 0 5px 15px rgba(82, 196, 26, 0.4);
}
.same-style-btn:active { 
  background-color: #389e0d; 
  transform: scale(0.98);
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
}

/* 评论输入栏 */
.comment-input-bar {
<<<<<<< HEAD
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

/* 响应式调整 */
@media (max-width: 1200px) {
  .video-content {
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
  
  .generate-container {
    position: sticky;
    bottom: 0;
    height: auto;
    padding: 12px 16px;
  }
  
  .generate-btn {
    padding: 14px 24px;
    font-size: 15px;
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
  .video-content {
    padding: 12px;
    gap: 12px;
  }
  
  .right-content {
    padding: 20px 16px;
  }
  
  .generate-container {
    padding: 12px 16px;
  }
  
  .generate-btn {
    padding: 12px 20px;
    font-size: 14px;
  }
  
  .video-interact {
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
  
  .player-controls {
    padding: 12px 16px;
    gap: 8px;
    height: auto;
    min-height: 88px;
  }
  
  .time-display {
    font-size: 12px;
    min-width: 70px;
  }
  
  .play-icon, .pause-icon {
    width: 20px;
    height: 20px;
  }
  
  .fullscreen-icon {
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
=======
  grid-column: 1 / -1;
  display: flex; align-items: center; gap: 12px;
  padding: 0 20px; border: 1px solid #e5e7eb;
  border-radius: 8px; background: #fff; width: 100%;
  height: 64px; margin: 0 auto 0; overflow: hidden;
}
.user-avatar { width: 40px; height: 40px; border-radius: 50%; object-fit: cover; }
.comment-input {
  flex: 1; padding: 8px 14px; border: 1px solid #8798b2;
  border-radius: 20px; outline: none; font-size: 14px;
  height: 40px; transition: border-color 0.2s ease;
  font-style: normal;
}
.comment-input:focus {
  border-color: #1677ff; border-width: 1px;
  outline: none; box-shadow: 0 0 0 2px rgba(22, 119, 255, 0.1);
}
.send-btn {
  padding: 8px 20px; border: none; background-color: #0ea5e9;
  color: #fff; border-radius: 20px; cursor: pointer; font-size: 14px;
  height: 40px; transition: all 0.2s ease; font-style: normal;
}
.send-btn:hover { background-color: #38bdf8; }
.send-btn:active { background-color: #0284c7; transform: scale(0.98); }

/* 评论列表 */
.comment-list {
  grid-column: 1 / -1; width: 100%; margin: 0 auto 20px;
  background: #fff; border-radius: 8px; border: 1px solid #e5e7eb;
  padding: 16px; min-height: 120px;
}
.empty-comment {
  grid-column: 1 / -1; width: 100%; margin: 0 auto 20px;
  background: #fff; border-radius: 8px; border: 1px solid #e5e7eb;
  padding: 40px 20px; min-height: 120px;
  display: flex; align-items: center; justify-content: center;
  color: #9ca3af;
}
.empty-content { display: flex; flex-direction: column; align-items: center; gap: 12px; }
.empty-icon { font-size: 48px; opacity: 0.5; }
.empty-text { font-size: 14px; color: #9ca3af; margin: 0; font-style: normal; }

.comment-title { font-size: 16px; margin-bottom: 12px; color: #333; font-style: normal; }
.comment-item { display: flex; gap: 12px; padding: 8px 0; border-bottom: 1px solid #f3f4f6; }
.comment-avatar { width: 36px; height: 36px; border-radius: 50%; object-fit: cover; }
.comment-author { font-weight: 600; font-size: 14px; margin-bottom: 4px; display: block; font-style: normal; }
.comment-text { font-size: 14px; color: #333; margin-bottom: 4px; word-break: break-word; font-style: normal; }
.comment-time { font-size: 12px; color: #9ca3af; font-style: normal; }
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
</style>