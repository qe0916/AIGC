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
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

// 获取视频ID
const videoId = ref(route.params.id || '1')

// 响应式数据
const videoSrc = ref("https://test-videos.co.uk/vids/bigbuckbunny/mp4/h264/720/Big_Buck_Bunny_720_10s_1MB.mp4")
const userAvatarUrl = ref("https://picsum.photos/200/200?random=1")
const authorAvatarUrl = ref("https://picsum.photos/200/200?random=2")
const isIntroCollapsed = ref(false)
const isParamsCollapsed = ref(false)
const isFollowed = ref(false)
const isLiked = ref(false)
const isCollected = ref(false)
const likeCount = ref(299)
const collectCount = ref(156)
const commentText = ref('')
const comments = ref([])
const author = ref({ nickname: "樱井川奈" })
const work = ref({
  title: "山",
  publishTime: "2025-09-28 13:25:44",
  tool: "视频生成",
  useCount: 2,
  tag: "影视制作",
  intro: "无"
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

// 方法
const toggleIntro = () => { 
  isIntroCollapsed.value = !isIntroCollapsed.value 
}

const toggleParams = () => { 
  isParamsCollapsed.value = !isParamsCollapsed.value 
}

const copyAllParams = () => {
  const paramsText = `正向提示词: ${params.value.positive}\n负向提示词: ${params.value.negative}\n参考图尺寸: ${params.value.refSize}\n模型: ${params.value.model}\n视频尺寸: ${params.value.videoSize}\n视频时长: ${params.value.duration}`
  navigator.clipboard.writeText(paramsText).then(() => {
    alert("参数已复制！")
  }).catch(() => {
    alert("复制失败，请手动复制")
  })
}

const goBack = () => { 
  router.go(-1) 
}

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
  const timeStr = `${now.getFullYear()}-${(now.getMonth()+1).toString().padStart(2, '0')}-${now.getDate().toString().padStart(2, '0')} ${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`
  comments.value.unshift({ content: commentText.value, time: timeStr })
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

const handleShare = () => {
  const shareUrl = window.location.href
  navigator.clipboard.writeText(shareUrl).then(() => {
    alert("分享链接已复制到剪贴板！")
  }).catch(() => {
    alert("复制链接失败，请手动复制地址栏链接！")
  })
}

// 生命周期
onMounted(() => {
  console.log('加载视频详情，ID:', videoId.value)
  // 这里可以根据 videoId 从API加载数据
  
  const liked = localStorage.getItem('work_liked_' + work.value.title)
  const collected = localStorage.getItem('work_collected_' + work.value.title)
  if (liked) isLiked.value = liked === 'true'
  if (collected) isCollected.value = collected === 'true'
  
  setTimeout(() => window.scrollTo({ top: 0, behavior: 'instant' }), 0)
})
</script>

<style scoped>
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
  width: 100%;
  max-width: 100%;
  margin: 0 auto;
  overflow-x: hidden !important;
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
.video-interact {
  position: absolute;
  top: 15px;
  right: 15px;
  display: flex; gap: 12px; z-index: 2;
  align-items: center;
}

.interact-btn {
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
}

/* 评论输入栏 */
.comment-input-bar {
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
</style>