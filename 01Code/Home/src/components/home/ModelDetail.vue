<template>
  <div class="work-detail-page light-theme">
    <!-- 返回按钮 - 与音乐页面完全相同的样式 -->
    <button class="back-btn" @click="goBack">
      <svg class="back-icon-svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
        <path d="M19 12H5M12 19l-7-7 7-7"/>
      </svg>
      <span class="back-text">返回</span>
    </button>

    <!-- 主要内容区域 -->
    <div class="main-content">
      <!-- 左侧图片展示区域 -->
      <div class="left">
        <!-- 右上角互动按钮区 - 与音乐页面相同的布局和样式 -->
        <div class="work-interact">
          <button class="interact-btn like-btn" :class="{active: isLiked}" @click="toggleLike">
            <i class="icon">❤</i>
            <span class="count">{{ likeCount }}</span>
          </button>
          <button class="interact-btn collect-btn" :class="{active: isCollected}" @click="toggleCollect">
            <i class="icon">★</i>
            <span class="count">{{ collectCount }}</span>
          </button>
          <button class="interact-btn download-btn" @click="vipDownload">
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
          <div class="image-gallery">
            <!-- 主图片展示区域 -->
            <div class="main-image-container" @mouseover="showParams = true" @mouseleave="showParams = false">
              <img 
                :src="mainImageSrc" 
                alt="模型示例图"
                class="main-image"
              />
              <!-- 悬停显示生成参数 -->
              <div class="image-hover-overlay" v-show="showParams">
                <div class="hover-content">
                  <h4>生成参数</h4>
                  <div class="param-item">
                    <span class="param-label">正向提示词:</span>
                    <span class="param-value">{{ activeVersion.positivePrompt }}</span>
                  </div>
                  <div class="param-item">
                    <span class="param-label">负向提示词:</span>
                    <span class="param-value">{{ activeVersion.negativePrompt }}</span>
                  </div>
                  <div class="param-item">
                    <span class="param-label">采样步数:</span>
                    <span class="param-value">{{ activeVersion.samplingSteps }} steps</span>
                  </div>
                  <div class="param-item">
                    <span class="param-label">CFG Scale:</span>
                    <span class="param-value">{{ activeVersion.cfgScale }}</span>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 版本切换 -->
            <div class="version-switcher">
              <div class="version-tabs">
                <button 
                  v-for="version in versions" 
                  :key="version.id"
                  class="version-tab"
                  :class="{ active: activeVersionId === version.id }"
                  @click="switchVersion(version.id)"
                >
                  {{ version.name }}
                </button>
              </div>
            </div>
          </div>
          
          <!-- 缩略图列表 -->
          <div class="thumbnail-list">
            <div 
              v-for="(img, idx) in exampleImages" 
              :key="idx"
              class="thumbnail-item"
              :class="{ active: activeImageIndex === idx }"
              @click="setActiveImage(idx)"
            >
              <img :src="img" alt="示例图" class="thumbnail-img" />
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧模型信息区域 -->
      <div class="right">
        <!-- 滚动容器 -->
        <div class="right-scroll-container">
          <div class="right-content">
            <!-- 作者信息 -->
            <div class="author">
              <img class="avatar" :src="authorAvatarUrl" alt="作者头像" />
              <div class="author-info">
                <div class="name">{{ author.nickname }}</div>
                <div class="id">{{ author.works }} 个作品</div>
              </div>
              <button class="follow-btn" :class="{followed: isFollowed}" @click="handleFollow">
                {{ isFollowed ? '已关注' : '+ 关注' }}
              </button>
            </div>

            <!-- 模型基本信息 -->
            <h1 class="title">{{ model.name }}</h1>
            <div class="meta">
              <span>{{ model.publishTime }} 发布</span>
              <span>使用 {{ model.useCount }} 次</span>
              <span>下载 {{ model.downloadCount }} 次</span>
            </div>

            <!-- 标签 -->
            <div class="tags">
              <span v-for="tag in model.tags" :key="tag" class="tag">
                {{ tag }}
              </span>
            </div>

            <!-- 模型简介 -->
            <section>
              <div class="section-header" @click="toggleIntro">
                <h2>模型简介</h2>
                <div class="toggle-icon" :class="{ 'expanded': !isIntroCollapsed }">▼</div>
              </div>
              <div class="desc-content" :class="{ 'collapsed': isIntroCollapsed }">
                <p class="desc">{{ model.description }}</p>
              </div>
            </section>

            <!-- 版本详情 -->
            <section class="params-section">
              <div class="section-header">
                <h2>版本详情</h2>
              </div>
              
              <!-- 基础参数 -->
              <div class="params-grid">
                <div class="param-item">
                  <div class="param-label">模型类型</div>
                  <div class="param-value">{{ activeVersion.modelType }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">是否原创</div>
                  <div class="param-value">{{ activeVersion.isOriginal ? '原创模型' : '微调模型' }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">基础模型</div>
                  <div class="param-value">{{ activeVersion.baseModel }}</div>
                </div>
                <div class="param-item">
                  <div class="param-label">建议权重</div>
                  <div class="param-value">{{ activeVersion.suggestedWeight }}</div>
                </div>
              </div>
              
              <!-- 触发词区域 -->
              <div class="param-block">
                <div class="param-block-label">触发词</div>
                <div class="trigger-words param-block-content">
                  <span v-for="(word, idx) in activeVersion.triggerWords" :key="idx" class="trigger-word">
                    {{ word }}
                  </span>
                </div>
              </div>
            </section>

            <!-- 相似推荐 -->
            <section>
              <div class="section-header" @click="toggleSimilar">
                <h2>相似推荐</h2>
                <div class="toggle-icon" :class="{ 'expanded': !isSimilarCollapsed }">▼</div>
              </div>
              <div class="similar-content-wrapper desc-content" :class="{ 'collapsed': isSimilarCollapsed }">
                <div class="similar-models">
                  <div 
                    v-for="similarModel in similarModels" 
                    :key="similarModel.id" 
                    class="similar-model-card"
                    @click="goToSimilarModel(similarModel.id)"
                  >
                    <div class="similar-model-image">
                      <img :src="similarModel.image" :alt="similarModel.name" />
                    </div>
                    <div class="similar-model-info">
                      <h4 class="similar-model-name">{{ similarModel.name }}</h4>
                      <div class="similar-model-bottom">
                        <span class="similar-model-author">by {{ similarModel.author }}</span>
                        <button class="similar-like-btn" :class="{active: similarModel.liked}" @click.stop="toggleSimilarLike(similarModel.id)">
                          <svg class="w-4 h-4" :class="similarModel.liked ? 'text-red-500' : 'text-gray-400'" fill="currentColor" viewBox="0 0 24 24">
                            <path d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"/>
                          </svg>
                          <span>{{ similarModel.likes }}</span>
                        </button>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </section>
          </div>
        </div>
        
        <!-- 四个操作按钮 - 固定在右侧底部 -->
        <div class="action-container">
          <div class="action-buttons">
            <button class="action-btn image-btn" @click="goToImageGenerate">
              <svg class="btn-icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path stroke-linecap="round" stroke-linejoin="round" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"/>
              </svg>
              <span class="btn-text">去图片生成</span>
            </button>
            <button class="action-btn webui-btn" @click="goToWebUI">
              <svg class="btn-icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path stroke-linecap="round" stroke-linejoin="round" d="M10 20l4-16m4 4l4 4-4 4M6 16l-4-4 4-4"/>
              </svg>
              <span class="btn-text">去WebUI</span>
            </button>
            <button class="action-btn library-btn" @click="addToModelLibrary">
              <svg class="btn-icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path stroke-linecap="round" stroke-linejoin="round" d="M5 5a2 2 0 012-2h10a2 2 0 012 2v16l-7-3.5L5 21V5z"/>
              </svg>
              <span class="btn-text">加入模型库</span>
            </button>
            <button class="action-btn vip-btn" @click="vipDownload">
              <svg class="btn-icon-linear" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path stroke-linecap="round" stroke-linejoin="round" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z"/>
              </svg>
              <span class="btn-text">会员下载</span>
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- 评论区 - 与音乐页面相同的样式 -->
    <div class="comment-section">
      <!-- 评论输入栏 -->
      <div class="comment-input-bar">
        <img class="user-avatar" src="https://picsum.photos/200/200?random=1" alt="用户头像" />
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
          <img class="comment-avatar" :src="item.avatar || userAvatarUrl" alt="评论者头像" />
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

    <!-- 返图区 -->
    <div class="feedback-section">
      <div class="section-header">
        <h3>用户返图（{{ feedbackImages.length }}）</h3>
        <div class="toggle-icon" :class="{ 'expanded': !isFeedbackCollapsed }" @click="toggleFeedback">▼</div>
        <div class="sort-options">
          <span class="sort-option" :class="{ active: feedbackSort === 'hot' }" @click.stop="changeFeedbackSort('hot')">最热</span>
          <span class="divider">|</span>
          <span class="sort-option" :class="{ active: feedbackSort === 'new' }" @click.stop="changeFeedbackSort('new')">最新</span>
        </div>
        <button class="upload-btn" @click.stop="showUploadModal = true">我要晒图</button>
      </div>
      <div class="feedback-content" v-show="!isFeedbackCollapsed">
        <div class="feedback-grid">
          <div 
            v-for="(img, idx) in sortedFeedbackImages" 
            :key="idx" 
            class="feedback-item"
            @click="openFeedbackLightbox(idx)"
          >
            <img :src="img.url" :alt="img.title" class="feedback-image" />
            <div class="feedback-overlay">
              <button class="feedback-like-btn" :class="{active: img.liked}" @click.stop="toggleFeedbackLike(img.id)">
                <svg class="w-4 h-4" :class="img.liked ? 'text-red-500' : 'text-gray-600'" fill="currentColor" viewBox="0 0 24 24">
                  <path d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"/>
                </svg>
                <span>{{ img.likes }}</span>
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 返图弹窗 -->
    <div class="feedback-lightbox" v-if="lightboxVisible" @click="closeLightbox">
      <div class="lightbox-content" @click.stop>
        <button class="close-btn" @click="closeLightbox">×</button>
        <img :src="currentFeedbackImage.url" :alt="currentFeedbackImage.title" />
      </div>
    </div>

    <!-- 上传弹窗 -->
    <div class="upload-modal" v-if="showUploadModal" @click="showUploadModal = false">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>我要晒图</h3>
          <button class="close-btn" @click="showUploadModal = false">×</button>
        </div>
        <div class="modal-body">
          <div class="upload-area" @click="triggerFileUpload">
            <div class="upload-icon">📁</div>
            <p>点击上传图片</p>
            <input type="file" ref="fileInput" @change="handleFileUpload" multiple accept="image/*" style="display: none;">
          </div>
          <div class="upload-preview" v-if="uploadedFiles.length > 0">
            <div v-for="(file, idx) in uploadedFiles" :key="idx" class="preview-item">
              <img :src="file.preview" alt="预览" />
              <button class="remove-btn" @click="removeFile(idx)">×</button>
            </div>
          </div>
          <textarea class="description-input" placeholder="添加描述..." v-model="uploadDescription"></textarea>
          <button class="submit-btn" @click="submitUpload">发布</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

// 获取模型ID
const modelId = ref(route.params.id || '1')

// 响应式数据
const showParams = ref(false)
const activeImageIndex = ref(0)
const activeVersionId = ref(1)
const isIntroCollapsed = ref(false)
const isSimilarCollapsed = ref(false)
const isFeedbackCollapsed = ref(false)
const lightboxVisible = ref(false)
const lightboxIndex = ref(0)
const showUploadModal = ref(false)
const isFollowed = ref(false)
const isLiked = ref(false)
const isCollected = ref(false)
const feedbackSort = ref('hot')
const likeCount = ref(1568)
const collectCount = ref(892)
const downloadCount = ref(3247)
const shareCount = ref(1289)
const commentText = ref('')
const uploadDescription = ref('')
const uploadedFiles = ref([])
const fileInput = ref(null)

// 使用简单的占位符图片，避免加载问题
const userAvatarUrl = ref("https://picsum.photos/200/200?random=1")
const authorAvatarUrl = ref("https://picsum.photos/200/200?random=2")

// 版本数据
const versions = ref([
  {
    id: 1,
    name: "v2.1",
    modelType: "LoRA模型",
    isOriginal: false,
    baseModel: "SDXL 1.0",
    triggerWords: ["chinese painting", "ink wash", "ancient style", "guohua"],
    suggestedWeight: "0.7-0.9",
    positivePrompt: "masterpiece, best quality, chinese painting style, ink wash painting, ancient landscape, mountains and rivers, traditional art, delicate brush strokes, atmospheric perspective",
    negativePrompt: "low quality, worst quality, modern style, photograph, digital art, 3d render, cartoon, anime",
    samplingSteps: 30,
    cfgScale: 7,
    images: [ 
      "https://images.unsplash.com/photo-1518780664697-55e3ad937233?w=800&h=600&fit=crop",
      "https://images.unsplash.com/photo-1470115636492-6d2b56f9146d", 
      "https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?w=800&h=600&fit=crop"
    ]
  },
  {
    id: 2,
    name: "v2.0",
    modelType: "LoRA模型",
    isOriginal: false,
    baseModel: "SD 1.5",
    triggerWords: ["traditional painting", "oriental art", "watercolor"],
    suggestedWeight: "0.6-0.8",
    positivePrompt: "traditional chinese painting, watercolor style, elegant composition, serene landscape, misty mountains",
    negativePrompt: "lowres, bad anatomy, text, error, extra digit, fewer digits",
    samplingSteps: 25,
    cfgScale: 6.5,
    images: [
      "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05",
      "https://images.unsplash.com/photo-1506905925346-21bda4d32df4",
      "https://images.unsplash.com/photo-1506260408121-e353d10b87c7",
      "https://images.unsplash.com/photo-1542273917363-3b1817f69a2d",
      "https://images.unsplash.com/photo-1418065460487-3e41a6c84dc5"       
    ]
  }
])

// 计算属性
const activeVersion = computed(() => {
  return versions.value.find(v => v.id === activeVersionId.value) || versions.value[0]
})

const mainImageSrc = computed(() => {
  return activeVersion.value.images[activeImageIndex.value]
})

const exampleImages = computed(() => {
  return activeVersion.value.images
})

// 作者数据
const author = ref({ 
  nickname: "水墨艺术家",
  works: 42
})

// 模型数据
const model = ref({
  name: "古风国画LoRA模型",
  publishTime: "2025-01-15",
  useCount: "12,890",
  downloadCount: "3,247",
  tags: ["古风", "国画", "水墨", "山水", "传统艺术", "LoRA", "SDXL"],
  description: "这是一个专门生成古风国画风格的LoRA模型，能够生成具有中国古典美学特征的画作。模型学习了大量传统国画作品的笔触、墨色和构图特点，适用于生成山水画、人物画、花鸟画等多种国画题材。"
})

// 相似推荐模型
const similarModels = ref([
  {
    id: 101,
    name: "水墨山水风格模型",
    image: "https://picsum.photos/400/300?random=20",
    author: "水墨艺术家",
    likes: 156,
    liked: false
  },
  {
    id: 102,
    name: "古风人物LoRA",
    image: "https://picsum.photos/400/300?random=21",
    author: "古风创作组",
    likes: 89,
    liked: false
  },
  {
    id: 103,
    name: "传统工笔画模型",
    image: "https://picsum.photos/400/300?random=22",
    author: "工笔画大师",
    likes: 134,
    liked: false
  },
  {
    id: 104,
    name: "敦煌壁画风格LoRA",
    image: "https://picsum.photos/400/300?random=23",
    author: "文化遗产保护",
    likes: 76,
    liked: false
  }
])

// 评论数据 - 清空默认评论
const comments = ref([])

const sortedComments = computed(() => {
  const sorted = [...comments.value]
  return sorted.sort((a, b) => b.id - a.id)
})

// 返图数据
const feedbackImages = ref([
  {
    id: 1,
    url: 'https://picsum.photos/600/600?random=40',
    title: '山居秋暝',
    author: '山水画家',
    likes: 156,
    liked: false,
    createTime: '2025-01-20'
  },
  {
    id: 2,
    url: 'https://picsum.photos/600/600?random=41',
    title: '水墨江南',
    author: '江南才子',
    likes: 89,
    liked: false,
    createTime: '2025-01-19'
  },
  {
    id: 3,
    url: 'https://picsum.photos/600/600?random=42',
    title: '竹林七贤',
    author: '古典艺术',
    likes: 134,
    liked: false,
    createTime: '2025-01-18'
  },
  {
    id: 4,
    url: 'https://picsum.photos/600/600?random=43',
    title: '云山雾绕',
    author: '云游诗人',
    likes: 76,
    liked: false,
    createTime: '2025-01-17'
  },
  {
    id: 5,
    url: 'https://picsum.photos/600/600?random=44',
    title: '溪山行旅',
    author: '旅行画家',
    likes: 112,
    liked: false,
    createTime: '2025-01-16'
  },
  {
    id: 6,
    url: 'https://picsum.photos/600/600?random=45',
    title: '松鹤延年',
    author: '传统艺术',
    likes: 98,
    liked: false,
    createTime: '2025-01-15'
  },
  {
    id: 7,
    url: 'https://picsum.photos/600/600?random=46',
    title: '春江花月夜',
    author: '诗人画家',
    likes: 145,
    liked: false,
    createTime: '2025-01-14'
  },
  {
    id: 8,
    url: 'https://picsum.photos/600/600?random=47',
    title: '深山古寺',
    author: '禅意艺术',
    likes: 67,
    liked: false,
    createTime: '2025-01-13'
  }
])

const sortedFeedbackImages = computed(() => {
  const sorted = [...feedbackImages.value]
  if (feedbackSort.value === 'hot') {
    return sorted.sort((a, b) => b.likes - a.likes)
  } else {
    return sorted.sort((a, b) => new Date(b.createTime) - new Date(a.createTime))
  }
})

const currentFeedbackImage = computed(() => {
  return sortedFeedbackImages.value[lightboxIndex.value] || sortedFeedbackImages.value[0]
})

// 方法
const switchVersion = (versionId) => {
  activeVersionId.value = versionId
  activeImageIndex.value = 0
}

const setActiveImage = (index) => {
  activeImageIndex.value = index
}

const goBack = () => { 
  router.go(-1) 
}

const goToSimilarModel = (modelId) => {
  alert(`跳转到模型 ${modelId} 详情页`)
}

const handleFollow = () => { 
  isFollowed.value = !isFollowed.value 
}

const goToImageGenerate = () => { 
  alert("正在跳转到图片生成页面...") 
}

const goToWebUI = () => { 
  alert("正在跳转到WebUI页面...") 
}

const addToModelLibrary = () => {
  alert("已添加到模型库")
}

const vipDownload = () => {
  downloadCount.value++
  alert("会员专享下载")
}

const toggleIntro = () => { 
  isIntroCollapsed.value = !isIntroCollapsed.value 
}

const toggleSimilar = () => { 
  isSimilarCollapsed.value = !isSimilarCollapsed.value 
}

const toggleFeedback = () => {
  isFeedbackCollapsed.value = !isFeedbackCollapsed.value
}

const changeFeedbackSort = (sort) => {
  feedbackSort.value = sort
}

const handleSend = () => {
  if (!commentText.value.trim()) {
    alert("请输入评论内容！")
    return
  }
  const now = new Date()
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
  commentText.value = ''
}

const toggleLike = () => {
  isLiked.value = !isLiked.value
  likeCount.value = isLiked.value ? likeCount.value + 1 : likeCount.value - 1
}

const toggleCollect = () => {
  isCollected.value = !isCollected.value
  collectCount.value = isCollected.value ? collectCount.value + 1 : collectCount.value - 1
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

const toggleSimilarLike = (modelId) => {
  const model = similarModels.value.find(m => m.id === modelId)
  if (model) {
    model.liked = !model.liked
    model.likes = model.liked ? model.likes + 1 : model.likes - 1
  }
}

const toggleCommentLike = (commentId) => {
  const comment = comments.value.find(c => c.id === commentId)
  if (comment) {
    comment.liked = !comment.liked
    comment.likes = comment.liked ? comment.likes + 1 : comment.likes - 1
  }
}

const toggleFeedbackLike = (imageId) => {
  const image = feedbackImages.value.find(img => img.id === imageId)
  if (image) {
    image.liked = !image.liked
    image.likes = image.liked ? image.likes + 1 : image.likes - 1
  }
}

const openFeedbackLightbox = (index) => {
  lightboxIndex.value = index
  lightboxVisible.value = true
}

const closeLightbox = () => {
  lightboxVisible.value = false
}

const triggerFileUpload = () => {
  fileInput.value.click()
}

const handleFileUpload = (event) => {
  const files = Array.from(event.target.files)
  files.forEach(file => {
    const reader = new FileReader()
    reader.onload = (e) => {
      uploadedFiles.value.push({
        file: file,
        preview: e.target.result,
        type: file.type
      })
    }
    reader.readAsDataURL(file)
  })
}

const removeFile = (index) => {
  uploadedFiles.value.splice(index, 1)
}

const submitUpload = () => {
  if (uploadedFiles.value.length === 0) {
    alert("请先上传图片")
    return
  }
  
  const now = new Date()
  const newImage = {
    id: feedbackImages.value.length + 1,
    url: uploadedFiles.value[0].preview || 'https://picsum.photos/600/600?random=99',
    title: uploadDescription.value || '我的作品',
    author: '我',
    likes: 0,
    liked: false,
    createTime: now.toISOString().split('T')[0]
  }
  
  feedbackImages.value.unshift(newImage)
  uploadedFiles.value = []
  uploadDescription.value = ''
  showUploadModal.value = false
  alert("返图发布成功！")
}

// 生命周期
onMounted(() => {
  console.log('加载模型详情，ID:', modelId.value)
  requestAnimationFrame(() => {
    // 立即滚动到顶部
    window.scrollTo({ top: 0, behavior: 'instant' })
    
    // 如果你需要处理某些异步加载的内容，可以再加一个保险
    setTimeout(() => {
      // 再次确认滚动位置（可选）
      if (window.scrollY !== 0) {
        window.scrollTo({ top: 0, behavior: 'smooth' })
      }
    }, 50)
  })
})
</script>

<style scoped>
/* ===== 全局白色主题 ===== */
.work-detail-page.light-theme {
  background: linear-gradient(135deg, #f8fafc 0%, #f1f5f9 100%);
  min-height: 100vh;
  font-family: Inter, system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  overflow: hidden; 
  position: relative;
  display: flex;
  flex-direction: column;
}

/* ===== 返回按钮样式 - 与音乐页面完全相同的样式 ===== */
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
.main-content {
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

/* ===== 左侧图片展示区域 ===== */
.left {
  grid-column: 1;
  grid-row: 1;
  display: flex;
  flex-direction: column;
  height: 100%;
  overflow: hidden;
  position: relative;
}

/* ===== 右上角互动按钮区 - 与音乐页面完全相同的布局和样式 ===== */
.work-interact {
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

/* 图片展示区域 */
.image-stage {
  flex: 1;
  padding: 70px 0px 24px;
  min-height: 0;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.image-gallery {
  flex: 1;
  position: relative;
  border-radius: 20px;
  background: linear-gradient(135deg, #ffffff, #f8fafc);
  position: relative;
  box-shadow: 0 8px 30px rgba(99, 102, 241, 0.1);
  overflow: hidden;
  border: 1px solid #e5e7eb;
}

.main-image-container {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  position: relative;
  background: #f5f5f5;
}

.main-image {
  width: 100%;
  height: 100%;
  object-fit: contain;
  transition: transform 0.3s ease;
}

.main-image-container:hover .main-image {
  transform: scale(1.02);
}

/* 悬停显示生成参数 */
.image-hover-overlay {
  position: absolute;
  bottom: 20px;
  right: 20px;
  width: 300px;
  z-index: 5;
  pointer-events: none;
}

.hover-content {
  background: rgba(0, 0, 0, 0.75);
  color: white;
  padding: 16px;
  border-radius: 8px;
  backdrop-filter: blur(5px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
  pointer-events: auto;
}

.hover-content h4 {
  margin: 0 0 12px 0;
  font-size: 14px;
  color: #fff;
  font-weight: 600;
}

.param-item {
  margin-bottom: 8px;
  font-size: 12px;
  display: flex;
}

.param-label {
  display: inline-block;
  width: 80px;
  color: #94a3b8;
  font-weight: 500;
  flex-shrink: 0;
}

.param-value {
  color: #e2e8f0;
  word-break: break-word;
  line-height: 1.4;
  flex: 1;
}

/* 版本切换 */
.version-switcher {
  position: absolute;
  top: 20px;
  left: 20px;
  z-index: 10;
}

.version-tabs {
  display: flex;
  gap: 8px;
  padding: 0 4px;
  background: rgba(255, 255, 255, 0.9);
  border-radius: 6px;
  padding: 8px;
  backdrop-filter: blur(5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.version-tab {
  padding: 6px 12px;
  background: transparent;
  border: none;
  border-radius: 0;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.2s ease;
  color: #6b7280;
  position: relative;
}

.version-tab:hover {
  color: #374151;
}

.version-tab.active {
  color: #3b82f6;
  font-weight: 500;
}

.version-tab.active::after {
  content: '';
  position: absolute;
  bottom: -4px;
  left: 0;
  right: 0;
  height: 2px;
  background-color: #3b82f6;
  border-radius: 1px;
}

/* 缩略图列表 */
.thumbnail-list {
  display: flex;
  gap: 12px;
  height: 100px;
  padding: 0;
  overflow-x: auto;
  flex-shrink: 0;
}

.thumbnail-item {
  flex-shrink: 0;
  width: 140px;
  height: 100px;
  border-radius: 8px;
  overflow: hidden;
  cursor: pointer;
  border: 2px solid transparent;
  transition: all 0.2s ease;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.thumbnail-item.active {
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.3);
}

.thumbnail-item:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.thumbnail-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* ===== 右侧模型信息区域 ===== */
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

/* 滚动容器 - 修复高度问题 */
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

/* ===== 作者信息 ===== */
.author {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  padding: 12px;
  border-radius: 14px;
  background: #f8fafc;
  border: 1px solid #e5e7eb;
}

.author .avatar {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  background: #e5e7eb;
  margin-right: 12px;
  object-fit: cover;
  border: 2px solid white;
}

.author-info {
  flex: 1;
}

.name {
  color: #1e293b;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 2px;
}

.id {
  font-size: 12px;
  color: #64748b;
}

.follow-btn {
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
  white-space: nowrap;
}

.follow-btn:hover {
  background: rgba(99, 102, 241, 0.1);
}

.follow-btn.followed {
  background: #94a3b8;
  color: white;
  border-color: #94a3b8;
}

/* ===== 模型基本信息 ===== */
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
  flex-wrap: wrap;
}

.tags {
  margin-bottom: 16px;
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
  transition: all 0.2s ease;
}

.tag:hover {
  background: rgba(99, 102, 241, 0.1);
  transform: translateY(-1px);
}

/* ===== 内容区域 ===== */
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

/* ===== 版本详情区域 ===== */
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

.trigger-words {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
}

.trigger-word {
  padding: 4px 8px;
  background: #eff6ff;
  border: 1px solid #dbeafe;
  border-radius: 4px;
  font-size: 12px;
  color: #1d4ed8;
  transition: all 0.2s ease;
}

.trigger-word:hover {
  background: #dbeafe;
  transform: translateY(-1px);
}

/* ===== 相似推荐 ===== */
.similar-content-wrapper {
  margin-top: 0;
}

.similar-models {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

.similar-model-card {
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  overflow: hidden;
  background: #fff;
  transition: all 0.2s ease;
  cursor: pointer;
}

.similar-model-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.similar-model-image {
  width: 100%;
  height: 120px;
  overflow: hidden;
  background: #f5f5f5;
}

.similar-model-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.similar-model-card:hover .similar-model-image img {
  transform: scale(1.05);
}

.similar-model-info {
  padding: 10px;
}

.similar-model-name {
  font-size: 14px;
  font-weight: 600;
  color: #111827;
  margin: 0 0 6px 0;
  line-height: 1.3;
  height: 20px;
  overflow: hidden;
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
}

.similar-model-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 0;
}

.similar-model-author {
  font-size: 12px;
  color: #6b7280;
  line-height: 1.2;
}

.similar-like-btn {
  display: flex;
  align-items: center;
  gap: 4px;
  background: none;
  border: none;
  color: #9ca3af;
  font-size: 12px;
  cursor: pointer;
  padding: 4px 8px;
  border-radius: 4px;
  transition: all 0.2s ease;
}

.similar-like-btn:hover {
  background: #f3f4f6;
}

.similar-like-btn.active {
  color: #ff4d4f;
}

/* ===== 四个操作按钮 - 固定在右侧底部 ===== */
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

.action-buttons {
  width: 100%;
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

.action-btn {
  padding: 14px 8px;
  border: none;
  border-radius: 8px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
  min-height: 48px;
  font-family: inherit;
}

.action-btn .btn-text {
  font-size: 13px;
  font-weight: 500;
}

.action-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.action-btn:active {
  transform: translateY(0);
}

.action-btn.image-btn {
  background: #4B7DFF;
  color: white;
}

.action-btn.webui-btn {
  background: #4B7DFF;
  color: white;
}

.action-btn.library-btn {
  background: #ECEEF5;
  color: #1e293b;
}

.action-btn.vip-btn {
  background: #FED578;
  color: #8B4502;
}

.btn-icon-linear {
  width: 18px;
  height: 18px;
  stroke: currentColor;
  stroke-linecap: round;
  stroke-linejoin: round;
  stroke-width: 2;
  flex-shrink: 0;
}

/* ===== 评论区 ===== */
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

/* 返图区 */
.feedback-section {
  width: 100%;
  max-width: 100%;
  margin: 0 auto;
  padding: 0 5% 40px;
  background-color: #ffffff;
}

.feedback-section .section-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  cursor: pointer;
  gap: 4px;
}

.feedback-section .toggle-icon {
  font-size: 12px;
  color: #6b7280;
  transition: transform 0.3s ease;
  width: 16px;
  height: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  margin-left: 4px;
}

.feedback-section .toggle-icon.expanded {
  transform: rotate(180deg);
}

.feedback-section .sort-options {
  display: flex;
  gap: 8px;
  align-items: center;
  margin-left: 12px;
}

.feedback-section .sort-option {
  color: #6b7280;
  font-size: 13px;
  cursor: pointer;
  padding: 2px 6px;
  border-radius: 4px;
  transition: all 0.2s ease;
}

.feedback-section .sort-option.active {
  color: #0ea5e9;
  font-weight: 500;
  background: #f0f9ff;
}

.feedback-section .sort-option:hover:not(.active) {
  color: #374151;
  background: #f3f4f6;
}

.feedback-section .divider {
  color: #d1d5db;
  font-size: 12px;
  user-select: none;
}

.upload-btn {
  padding: 6px 16px;
  background: #0ea5e9;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.2s ease;
  white-space: nowrap;
  margin-left: auto;
  font-weight: 500;
}

.upload-btn:hover {
  background: #38bdf8;
}

.feedback-content {
  transition: max-height 0.3s ease;
  overflow: hidden;
}

.feedback-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 12px;
}

.feedback-item {
  position: relative;
  border-radius: 8px;
  overflow: hidden;
  cursor: pointer;
  background: #f5f5f5;
  aspect-ratio: 1/1;
}

.feedback-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.feedback-item:hover .feedback-image {
  transform: scale(1.05);
}

.feedback-overlay {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  background: linear-gradient(transparent, rgba(0,0,0,0.3));
  padding: 8px;
  display: flex;
  justify-content: flex-end;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.feedback-item:hover .feedback-overlay {
  opacity: 1;
}

.feedback-like-btn {
  display: flex;
  align-items: center;
  gap: 4px;
  background: rgba(255,255,255,0.9);
  border: none;
  border-radius: 12px;
  padding: 4px 8px;
  color: #9ca3af;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.feedback-like-btn:hover {
  background: white;
}

.feedback-like-btn.active {
  color: #ff4d4f;
}

/* 返图弹窗 */
.feedback-lightbox {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.9);
  z-index: 1000;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.lightbox-content {
  position: relative;
  max-width: 90%;
  max-height: 90%;
}

.lightbox-content img {
  max-width: 100%;
  max-height: 90vh;
  border-radius: 8px;
}

.close-btn {
  position: absolute;
  top: -40px;
  right: 0;
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: rgba(255,255,255,0.2);
  color: white;
  border: none;
  font-size: 20px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
}

/* 上传弹窗 */
.upload-modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  z-index: 1000;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.modal-content {
  background: white;
  border-radius: 12px;
  width: 100%;
  max-width: 500px;
  max-height: 90vh;
  overflow: auto;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #e5e7eb;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
}

.modal-body {
  padding: 20px;
}

.upload-area {
  border: 2px dashed #d1d5db;
  border-radius: 8px;
  padding: 40px 20px;
  text-align: center;
  cursor: pointer;
  transition: all 0.2s ease;
  margin-bottom: 20px;
}

.upload-area:hover {
  border-color: #0ea5e9;
  background: #f0f9ff;
}

.upload-icon {
  font-size: 48px;
  margin-bottom: 12px;
  color: #6b7280;
}

.upload-preview {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 10px;
  margin-bottom: 20px;
}

.preview-item {
  position: relative;
  border-radius: 6px;
  overflow: hidden;
  aspect-ratio: 1/1;
}

.preview-item img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.remove-btn {
  position: absolute;
  top: 4px;
  right: 4px;
  width: 20px;
  height: 20px;
  border-radius: 50%;
  background: rgba(0,0,0,0.5);
  color: white;
  border: none;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
}

.description-input {
  width: 100%;
  padding: 12px;
  border: 1px solid #e5e7eb;
  border-radius: 6px;
  margin-bottom: 20px;
  min-height: 80px;
  resize: vertical;
}

.submit-btn {
  width: 100%;
  padding: 12px;
  background: #0ea5e9;
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.submit-btn:hover {
  background: #38bdf8;
}

/* 响应式调整 */
@media (max-width: 1200px) {
  .main-content {
    grid-template-columns: 1fr;
    grid-template-rows: auto;
    gap: 16px;
    padding: 16px;
  }
  
  .left {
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
  
  .action-buttons {
    grid-template-columns: repeat(4, 1fr);
  }
  
  .action-btn {
    padding: 10px 8px;
    min-height: 40px;
  }
  
  .btn-text {
    font-size: 12px;
  }
  
  .btn-icon-linear {
    width: 16px;
    height: 16px;
  }
  
  .feedback-grid {
    grid-template-columns: repeat(3, 1fr);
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
  
  .main-content {
    padding: 12px;
    gap: 12px;
  }
  
  .work-interact {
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
  
  .thumbnail-list {
    height: 80px;
  }
  
  .thumbnail-item {
    width: 100px;
    height: 70px;
  }
  
  .right-content {
    padding: 20px 16px;
  }
  
  .action-container {
    padding: 12px 16px;
  }
  
  .action-buttons {
    grid-template-columns: repeat(2, 1fr);
    gap: 8px;
  }
  
  .action-btn {
    padding: 12px 8px;
    min-height: 44px;
  }
  
  .btn-text {
    font-size: 12px;
  }
  
  .btn-icon-linear {
    width: 16px;
    height: 16px;
  }
  
  .similar-models {
    grid-template-columns: 1fr;
  }
  
  .feedback-grid {
    grid-template-columns: repeat(2, 1fr);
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
  
  .section-header {
    flex-direction: row;
    align-items: center;
    gap: 8px;
  }
  
  .sort-options {
    gap: 8px;
  }
  
  .upload-btn {
    margin-left: auto;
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
  
  .work-interact {
    gap: 6px;
  }
  
  .interact-btn {
    padding: 5px 8px;
    font-size: 11px;
  }
  
  .action-buttons {
    grid-template-columns: 1fr;
  }
  
  .action-btn {
    padding: 14px 8px;
  }
  
  .btn-text {
    font-size: 14px;
  }
  
  .feedback-grid {
    grid-template-columns: 1fr;
  }
  
  .section-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .upload-btn {
    align-self: flex-start;
    margin-left: 0;
  }
}
</style>