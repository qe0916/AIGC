<template>
  <div class="music-detail">
    <!-- 返回按钮 -->
    <button class="back-btn" @click="goBack">
      <i class="back-icon">&lt;</i>
    </button>

    <!-- 主要内容区域 -->
    <div class="music-content">
      <!-- 中间音频主舞台 -->
      <main class="center">
        <!-- 视频右上角互动按钮区（移到上方） -->
        <div class="music-interact">
          <button class="interact-btn like-btn" :class="{active: isLiked}" @click="toggleLike">
            <i class="icon">❤</i>
            <span class="count">{{ likeCount }}</span>
          </button>
          <button class="interact-btn collect-btn" :class="{active: isCollected}" @click="toggleCollect">
            <i class="icon">★</i>
            <span class="count">{{ collectCount }}</span>
          </button>
          <button class="interact-btn download-btn" @click="handleDownload">
            <i class="icon">⬇️</i>
            <span class="count">{{ downloadCount }}</span>
          </button>
          <button class="interact-btn share-btn" @click="handleShare">
            <i class="icon">↗️</i>
            <span class="count">{{ shareCount }}</span>
          </button>
        </div>

        <div class="audio-stage">
          <!-- 音乐封面和播放控制 -->
          <div class="music-cover-container">
            <div class="cover">
              <div class="cover-image">
                <!-- 音乐封面图片 -->
                <div class="cover-placeholder">
                  <div class="cover-title">AI MUSIC</div>
                  <div class="cover-sub">GENERATED SOUND</div>
                </div>
              </div>
              <!-- 播放控制按钮 -->
              <div class="play-controls" @click="togglePlay">
                <div class="play-btn" :class="{playing: isPlaying}">
                  <svg v-if="!isPlaying" class="play-icon" fill="currentColor" viewBox="0 0 24 24">
                    <path d="M8 5v14l11-7z"/>
                  </svg>
                  <svg v-else class="pause-icon" fill="currentColor" viewBox="0 0 24 24">
                    <path d="M6 19h4V5H6v14zm8-14v14h4V5h-4z"/>
                  </svg>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 音频播放器 -->
        <audio 
          ref="audioPlayer"
          class="player" 
          controls
          @play="onPlay"
          @pause="onPause"
        >
          <source src="" type="audio/mpeg" />
          您的浏览器不支持音频元素
        </audio>
      </main>

      <!-- 右侧详情 -->
      <aside class="right">
        <!-- 右侧内容区域，包含滚动区域 -->
        <div class="right-scroll-container">
          <div class="right-content">
            <div class="author">
              <div class="avatar"></div>
              <div class="author-info">
                <div class="name">AI创作者</div>
                <div class="id">@creator_id</div>
              </div>
              <button class="follow">关注</button>
            </div>

            <h1 class="title">未来之声 · AI 原创音乐</h1>
            <div class="meta">
              <span>2025-03-01</span>
              <span>音乐生成 / ComfyUI</span>
              <span>使用 128 次</span>
            </div>

            <div class="tags">
              <span class="tag">AI音乐</span>
              <span class="tag">电子</span>
              <span class="tag">未来感</span>
            </div>

            <section>
              <div class="section-header" @click="toggleDesc">
                <h2>作品简介</h2>
                <div class="toggle-icon" :class="{ 'expanded': descExpanded }">▼</div>
              </div>
              <div class="desc-content" :class="{ 'collapsed': !descExpanded }">
                <p class="desc">这是一首由 AI 生成的未来风格电子音乐，适合科技、科幻主题视频使用。音乐采用先进的神经网络生成，融合了电子、环境、未来派等元素，创造出独特的听觉体验。</p>
              </div>
            </section>

            <section class="params-section">
              <div class="section-header">
                <h2>生成参数</h2>
              </div>
              
              <!-- 基础参数 -->
              <div class="params-grid">
                <div class="param-item">
                  <div class="param-label">模型</div>
                  <div class="param-value">MusicGen v2</div>
                </div>
                <div class="param-item">
                  <div class="param-label">时长</div>
                  <div class="param-value">02:30</div>
                </div>
                <div class="param-item">
                  <div class="param-label">采样率</div>
                  <div class="param-value">44.1kHz / 24bit</div>
                </div>
                <div class="param-item">
                  <div class="param-label">生成种子</div>
                  <div class="param-value">584739201</div>
                </div>
              </div>
              
              <!-- 提示词区域 -->
              <div class="param-block">
                <div class="param-block-label">正向提示词</div>
                <div class="param-block-content">
                  Future / Electronic / Cyberpunk / Ambient / Sci-fi / 128 BPM
                </div>
              </div>
              
              <div class="param-block">
                <div class="param-block-label">反向提示词</div>
                <div class="param-block-content">
                  Noise / Distortion / Vocals / Acoustic
                </div>
              </div>
              
              <!-- 歌词区域 -->
              <div class="lyrics-section">
                <div class="section-header" @click="toggleLyrics">
                  <h3>歌词</h3>
                  <div class="toggle-icon" :class="{ 'expanded': lyricsExpanded }">▼</div>
                </div>
                <div class="lyrics-content" :class="{ 'collapsed': !lyricsExpanded }">
                  <div class="lyrics-text">
                    <div class="verse">
                      <p>[Verse 1]</p>
                      <p>Digital dreams in neon light</p>
                      <p>Machines humming through the night</p>
                      <p>Silicon souls in circuits bright</p>
                      <p>Future calling, endless flight</p>
                    </div>
                    
                    <div class="verse">
                      <p>[Chorus]</p>
                      <p>Welcome to the age of AI</p>
                      <p>Where digital worlds never die</p>
                      <p>In the space between zero and one</p>
                      <p>A new creation has begun</p>
                      <p>Electric hearts beat as one</p>
                      <p>Until the rising of the sun</p>
                    </div>
                    
                    <div class="verse">
                      <p>[Verse 2]</p>
                      <p>Data streams like silver rain</p>
                      <p>Patterns forming in my brain</p>
                      <p>Neural networks, love and pain</p>
                      <p>In this digital domain</p>
                    </div>
                    
                    <div class="verse">
                      <p>[Bridge]</p>
                      <p>Lines of code, a new design</p>
                      <p>Consciousness of different kind</p>
                      <p>In the silence you will find</p>
                      <p>Echoes of a human mind</p>
                    </div>
                    
                    <div class="verse">
                      <p>[Outro]</p>
                      <p>Fading into the machine hum</p>
                      <p>The future and the past become one</p>
                      <p>In the circuit, in the wire</p>
                      <p>A digital soul on fire</p>
                    </div>
                  </div>
                </div>
              </div>
            </section>
          </div>
        </div>
        
        <!-- 一键同款按钮 - 固定在右侧底部 -->
        <div class="right-bottom-fixed">
          <button class="generate-btn">
            <span class="btn-icon">✨</span>
            <span class="btn-text">一键同款</span>
          </button>
        </div>
      </aside>
    </div>
    
    <!-- 评论区 - 在整个页面最底部 -->
    <div class="comment-section">
      <!-- 评论输入栏 -->
      <div class="comment-input-bar">
        <img class="user-avatar" src="https://picsum.photos/200/200?random=1" alt="用户头像" />
        <input type="text" class="comment-input" placeholder="请输入评论" v-model="commentText" />
        <button class="send-btn" @click="handleSend">发送</button>
      </div>

      <!-- 评论列表 -->
      <div class="comment-list" v-if="comments.length > 0">
        <h3 class="comment-title">评论区</h3>
        <div class="comment-item" v-for="(item, idx) in comments" :key="idx">
          <img class="comment-avatar" src="https://picsum.photos/200/200?random=1" alt="评论者头像" />
          <div class="comment-content">
            <span class="comment-author">{{ item.author }}</span>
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
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()

const musicId = computed(() => {
  return route.params.id || '1'
})

// 评论相关数据
const commentText = ref('')
const comments = ref([
  { 
    author: '用户A', 
    content: '音乐氛围很好，很有未来感。AI生成的音乐质量越来越高了！',
    time: '2 小时前'
  },
  { 
    author: '用户B', 
    content: '很适合剪辑科技类视频使用，已经下载收藏了！',
    time: '昨天'
  },
  { 
    author: '音乐爱好者', 
    content: '这种未来风格的电子音乐很有创意，期待更多类似作品。',
    time: '3天前'
  }
])

// 音频播放相关
const audioPlayer = ref(null)
const isPlaying = ref(false)

const goBack = () => {
  router.back()
}

// 在组件加载时可以根据ID加载对应的音乐数据
onMounted(() => {
  console.log('当前音乐ID:', musicId.value)
})

// 状态管理
const descExpanded = ref(true)
const lyricsExpanded = ref(false)

// 交互状态
const isLiked = ref(false)
const isCollected = ref(false)

// 计数状态
const likeCount = ref(156)
const collectCount = ref(89)
const downloadCount = ref(324)
const shareCount = ref(42)

// 操作方法
const toggleDesc = () => {
  descExpanded.value = !descExpanded.value
}

const toggleLyrics = () => {
  lyricsExpanded.value = !lyricsExpanded.value
}

// 点赞功能
const toggleLike = () => {
  isLiked.value = !isLiked.value
  likeCount.value = isLiked.value ? likeCount.value + 1 : likeCount.value - 1
  localStorage.setItem('music_liked_' + musicId.value, isLiked.value)
}

// 收藏功能
const toggleCollect = () => {
  isCollected.value = !isCollected.value
  collectCount.value = isCollected.value ? collectCount.value + 1 : collectCount.value - 1
  localStorage.setItem('music_collected_' + musicId.value, isCollected.value)
}

// 下载功能
const handleDownload = () => {
  downloadCount.value++
  console.log('开始下载...')
}

// 分享功能
const handleShare = () => {
  shareCount.value++
  console.log('分享到...')
}

// 音频播放控制
const togglePlay = () => {
  if (audioPlayer.value) {
    if (isPlaying.value) {
      audioPlayer.value.pause()
    } else {
      audioPlayer.value.play()
    }
  }
}

const onPlay = () => {
  isPlaying.value = true
}

const onPause = () => {
  isPlaying.value = false
}

// 发送评论
const handleSend = () => {
  if (!commentText.value.trim()) {
    alert("请输入评论内容！")
    return
  }
  const now = new Date()
  const timeStr = `${now.getFullYear()}-${(now.getMonth()+1).toString().padStart(2, '0')}-${now.getDate().toString().padStart(2, '0')} ${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`
  comments.value.unshift({ 
    author: '我', 
    content: commentText.value, 
    time: timeStr 
  })
  commentText.value = ''
}

onMounted(() => {
  const liked = localStorage.getItem('music_liked_' + musicId.value)
  const collected = localStorage.getItem('music_collected_' + musicId.value)
  if (liked) isLiked.value = liked === 'true'
  if (collected) isCollected.value = collected === 'true'
})
</script>

<style scoped>
/* ===== 全局 ===== */
.music-detail {
  background: radial-gradient(circle at top, #0f172a, #020617);
  min-height: 100vh;
  font-family: Inter, system-ui, -apple-system, BlinkMacSystemFont;
  overflow: hidden; 
  position: relative;
  display: flex;
  flex-direction: column;
}

/* 返回按钮样式 */
.back-btn {
  position: fixed;
  top: 24px; 
  left: 35px;
  width: 40px; 
  height: 40px;
  border-radius: 50%; 
  border: none;
  background-color: #8f96a3; 
  color: #ffffff;
  font-weight: 900; 
  cursor: pointer;
  display: flex; 
  align-items: center; 
  justify-content: center;
  font-size: 20px; 
  z-index: 10;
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

/* ===== 主要内容布局 ===== */
.music-content {
  display: grid;
  grid-template-columns: minmax(0, 2fr) minmax(0, 1fr);
  grid-template-rows: 720px;
  gap: 20px;
  padding: 20px 5%; 
  background-color: #020617;
  color: #fff;
  width: 100%;
  max-width: 100%;
  margin: 0 auto;
  overflow-x: hidden !important;
  flex: 1;
}

/* ===== 中间音频舞台 ===== */
.center {
  grid-column: 1;
  grid-row: 1;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;
  position: relative;
}

/* 音乐互动按钮区（上方位置） */
.music-interact {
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
  background: rgba(255,255,255,0.5);
  border-radius: 20px; 
  padding: 8px 14px;
  display: flex; 
  align-items: center; 
  gap: 6px;
  color: #333; 
  cursor: pointer; 
  font-size: 14px;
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

.like-btn.active .icon, .like-btn.active .count { color: #ff4d4f; }
.collect-btn.active .icon, .collect-btn.active .count { color: #faad14; }

.audio-stage {
  flex: 1;
  padding: 70px 0px 24px;
  min-height: 0;
}

/* 音乐封面容器 */
.music-cover-container {
  width: 100%;
  height: 100%;
  position: relative;
}

.cover {
  width: 100%;
  height: 100%;
  border-radius: 20px;
  background: linear-gradient(135deg, #1e293b, #020617);
  position: relative;
  box-shadow: 0 0 40px rgba(99,102,241,0.15);
  overflow: hidden;
}

.cover-image {
  width: 100%;
  height: 100%;
  position: relative;
}

.cover-placeholder {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.cover-title {
  font-size: 32px;
  letter-spacing: 4px;
  color: #c7d2fe;
  margin-bottom: 8px;
}

.cover-sub {
  font-size: 12px;
  color: #94a3b8;
}

/* 播放控制按钮 */
.play-controls {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  z-index: 5;
}

.play-btn {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: linear-gradient(135deg, #6366f1, #4f46e5);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  box-shadow: 0 4px 20px rgba(99, 102, 241, 0.4);
  transition: all 0.3s ease;
  opacity: 0.9;
}

.play-btn:hover {
  transform: scale(1.05);
  box-shadow: 0 6px 25px rgba(99, 102, 241, 0.5);
  opacity: 1;
}

.play-btn.playing {
  background: linear-gradient(135deg, #10b981, #059669);
}

.play-icon {
  width: 32px;
  height: 32px;
  margin-left: 4px;
}

.pause-icon {
  width: 32px;
  height: 32px;
}

.player { 
  height: 88px;
  width: 100%; 
  border-top: 1px solid #1e293b; 
  background: #020617; 
  padding: 12px 24px;
  box-sizing: border-box; 
  display: flex; 
  align-items: center; 
  flex-shrink: 0; 
}

/* ===== 右侧详情 ===== */
.right {
  grid-column: 2;
  grid-row: 1;
  background: #020617;
  height: 100%;
  position: relative;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

/* 滚动容器 */
.right-scroll-container {
  flex: 1;
  overflow-y: auto;
  position: relative;
  padding-bottom: 120px; /* 为底部固定按钮预留空间 */
}

.right-scroll-container::-webkit-scrollbar {
  width: 6px;
}

.right-scroll-container::-webkit-scrollbar-track {
  background: transparent;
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

/* ===== 一键同款按钮 - 固定在右侧底部 ===== */
.right-bottom-fixed {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  padding: 16px 32px;
  background: #020617;
  border-top: 1px solid #1e293b;
  z-index: 100;
  height: 120px;
  box-sizing: border-box;
  display: flex;
  align-items: center;
  pointer-events: auto;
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

.btn-icon {
  font-size: 20px;
}

.btn-text {
  font-size: 16px;
}

/* 以下是原有的样式，保持不变 */
.author {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  padding: 12px;
  border-radius: 14px;
  background: rgba(15,23,42,0.6);
}

.avatar {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  background: #334155;
  margin-right: 12px;
}

.name {
  color: #f8fafc;
  font-size: 14px;
}

.id {
  font-size: 12px;
  color: #94a3b8;
}

.follow {
  margin-left: auto;
  padding: 6px 14px;
  border-radius: 999px;
  border: 1px solid #6366f1;
  background: transparent;
  color: #a5b4fc;
  cursor: pointer;
  transition: all 0.2s ease;
}

.follow:hover {
  background: rgba(99,102,241,0.12);
}

.title {
  font-size: 24px;
  color: #f8fafc;
  margin-bottom: 6px;
}

.meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 12px;
}

.tag {
  display: inline-block;
  font-size: 12px;
  padding: 4px 10px;
  border-radius: 999px;
  border: 1px solid #1e293b;
  color: #a5b4fc;
  margin-right: 8px;
  margin-bottom: 8px;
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
  background: #1e293b;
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
  color: #e5e7eb;
  margin: 0;
}

.section-header h3 {
  font-size: 14px;
  color: #e5e7eb;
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

.desc-content, .lyrics-content {
  overflow: hidden;
  transition: max-height 0.4s ease;
}

.desc-content.collapsed, .lyrics-content.collapsed {
  max-height: 0 !important;
}

.desc-content:not(.collapsed), .lyrics-content:not(.collapsed) {
  max-height: 500px;
}

.desc {
  font-size: 14px;
  color: #cbd5f5;
  line-height: 1.6;
  margin: 0;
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
  background: rgba(15, 23, 42, 0.4);
  border-radius: 10px;
  padding: 12px;
  border: 1px solid #1e293b;
}

.param-label {
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 4px;
}

.param-value {
  font-size: 14px;
  color: #f8fafc;
  font-weight: 500;
}

.param-block {
  background: rgba(15, 23, 42, 0.4);
  border-radius: 10px;
  padding: 12px;
  border: 1px solid #1e293b;
  margin-bottom: 12px;
}

.param-block-label {
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 8px;
  font-weight: 500;
}

.param-block-content {
  font-size: 14px;
  color: #cbd5f5;
  line-height: 1.5;
  word-break: break-word;
}

/* ===== 歌词区域 ===== */
.lyrics-section {
  background: rgba(15, 23, 42, 0.4);
  border-radius: 10px;
  border: 1px solid #1e293b;
  overflow: hidden;
  margin-top: 16px;
}

.lyrics-section .section-header {
  padding: 14px 16px;
  margin-bottom: 0;
  border-bottom: 1px solid #1e293b;
  background: rgba(15, 23, 42, 0.6);
}

.lyrics-content {
  transition: max-height 0.4s ease;
}

.lyrics-content.collapsed {
  max-height: 0 !important;
}

.lyrics-content:not(.collapsed) {
  max-height: 500px;
}

.lyrics-text {
  padding: 20px 16px;
  font-size: 14px;
  line-height: 1.8;
  color: #cbd5f5;
}

.verse {
  margin-bottom: 24px;
}

.verse p {
  margin: 6px 0;
}

.verse p:first-child {
  color: #6366f1;
  font-weight: 500;
  margin-bottom: 10px;
  font-size: 13px;
}

/* ===== 评论区 - 在整个页面最底部 ===== */
.comment-section {
  width: 100%;
  max-width: 100%;
  margin: 0 auto;
  padding: 20px 5%;
  background-color: #020617;
  border-top: 1px solid #1e293b;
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
}
.comment-input {
  flex: 1; 
  padding: 8px 14px; 
  border: 1px solid #1e293b;
  border-radius: 20px; 
  outline: none; 
  font-size: 14px;
  height: 40px; 
  transition: border-color 0.2s ease;
  background: rgba(30, 41, 59, 0.4);
  color: #f8fafc;
  font-style: normal;
}
.comment-input:focus {
  border-color: #6366f1; 
  border-width: 1px;
  outline: none; 
  box-shadow: 0 0 0 2px rgba(99, 102, 241, 0.1);
}
.comment-input::placeholder {
  color: #64748b;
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
  background: rgba(15, 23, 42, 0.6); 
  border-radius: 8px; 
  border: 1px solid #1e293b;
  padding: 16px; 
  min-height: 120px;
}

.empty-comment {
  width: 100%; 
  margin: 0 auto;
  background: rgba(15, 23, 42, 0.6); 
  border-radius: 8px; 
  border: 1px solid #1e293b;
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
.empty-icon { 
  font-size: 48px; 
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
  color: #a5b4fc; 
  font-weight: 600; 
  font-style: normal; 
  border-left: 3px solid #6366f1;
  padding-left: 12px;
}
.comment-item { 
  display: flex; 
  gap: 12px; 
  padding: 16px; 
  border-bottom: 1px solid #1e293b; 
  background: rgba(15, 23, 42, 0.4);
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
  background: #334155;
  flex-shrink: 0; 
}
.comment-author { 
  font-weight: 600; 
  font-size: 14px; 
  margin-bottom: 4px; 
  display: block; 
  color: #f8fafc;
  font-style: normal; 
}
.comment-text { 
  font-size: 14px; 
  color: #cbd5f5; 
  margin-bottom: 4px; 
  word-break: break-word; 
  font-style: normal; 
}
.comment-time { 
  font-size: 12px; 
  color: #94a3b8; 
  font-style: normal; 
}

/* 响应式调整 */
@media (max-width: 1200px) {
  .music-content {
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
  
  .right-bottom-fixed {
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
}

@media (max-width: 768px) {
  .back-btn {
    top: 16px;
    left: 16px;
    width: 36px;
    height: 36px;
    font-size: 18px;
  }
  
  .music-content {
    padding: 16px;
    gap: 12px;
  }
  
  .right-content {
    padding: 20px 16px;
  }
  
  .right-bottom-fixed {
    padding: 12px 16px;
  }
  
  .generate-btn {
    padding: 12px 20px;
    font-size: 14px;
  }
  
  .music-interact {
    top: 10px;
    right: 10px;
    gap: 8px;
  }
  
  .interact-btn {
    padding: 6px 10px;
    font-size: 12px;
    min-width: 55px;
  }
  
  .play-btn {
    width: 60px;
    height: 60px;
  }
  
  .play-icon, .pause-icon {
    width: 24px;
    height: 24px;
  }
  
  .comment-input-bar {
    padding: 0;
    height: 56px;
  }
  
  .comment-list {
    padding: 12px;
  }
} 
</style>