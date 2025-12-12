<template>
  <div class="relative w-full h-[400px] overflow-hidden rounded-lg shadow-xl">
    <!-- 轮播图容器：使用定位叠加所有轮播项 -->
    <div class="relative h-full">
      <!-- 轮播项：通过v-show和透明度控制显示/隐藏 -->
      <div 
        v-for="(item, index) in banners" 
        :key="`banner-${index}`"
        class="absolute inset-0 transition-opacity duration-1000 ease-in-out"
        :style="{ 
          opacity: currentIndex === index ? 1 : 0,
          zIndex: currentIndex === index ? 10 : 1
        }"
      >
        <!-- 内容保持不变（与原轮播项内容一致） -->
        <div class="w-full h-full flex flex-col items-center justify-center text-white relative"
          :class="item.bgColor">
          <div class="absolute inset-0 overflow-hidden">
            <div class="absolute -top-1/2 -right-1/2 w-full h-full opacity-10"
              :class="item.decorateColor"></div>
          </div>
          <div class="relative z-10 text-center px-8">
            <div class="flex items-center justify-center gap-2 mb-4">
              <div class="w-3 h-3 rounded-full bg-white"></div>
              <span class="text-sm font-medium uppercase tracking-wider">{{ item.category }}</span>
            </div>
            <h2 class="text-4xl md:text-5xl font-bold mb-6 leading-tight">{{ item.title }}</h2>
            <p class="text-lg md:text-xl opacity-90 mb-8 max-w-2xl">{{ item.description }}</p>
            <button v-if="item.buttonText"
              class="px-8 py-3 text-gray-900 font-semibold rounded-lg hover: duration-300 hover:scale-10 active:scale-95 shadow-lg hover:shadow-xl focus:outline-none "
              @click="handleAction(item.action)">
              {{ item.text }}
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- 左右渐变遮罩（保留） -->
    <div class="absolute inset-y-0 left-0 w-32 bg-gradient-to-r from-gray-900/30 to-transparent pointer-events-none z-20"></div>
    <div class="absolute inset-y-0 right-0 w-32 bg-gradient-to-l from-gray-900/30 to-transparent pointer-events-none z-20"></div>

    <!-- 轮播指示器（保留，样式适配渐变效果） -->
    <div class="absolute bottom-6 left-1/2 -translate-x-1/2 flex items-center space-x-3 z-30">
      <button v-for="(_, index) in banners" :key="`indicator-${index}`" 
              class="relative group focus:outline-none"
              @click="goToSlide(index)">
        <div class="w-12 h-1.5 rounded-full overflow-hidden bg-white/30">
          <div class="h-full rounded-full transition-all duration-300 origin-left"
            :class="currentIndex === index ? 'bg-white w-full' : 'bg-white/30 w-0'"
            :style="currentIndex === index ? { animation: `progress 5s linear` } : {}"></div>
        </div>
      </button>
    </div>

    <!-- 左右切换按钮 -->
    <button 
      class="absolute left-6 top-1/2 -translate-y-1/2 w-12 h-12 rounded-full bg-black/20 backdrop-blur-sm flex items-center justify-center text-white 
      hover:bg-black/40 transition-all duration-300 group focus:outline-none   focus:ring-offset-2 z-30"
      @click="prev()" 
      @mouseenter="pauseAutoPlay()" 
      @mouseleave="resumeAutoPlay()">
      <svg class="w-6 h-6 transform group-hover:-translate-x-1 transition-transform" fill="none" stroke="currentColor"
        viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7" />
      </svg>
    </button>

    <button 
      class="absolute right-6 top-1/2 -translate-y-1/2 w-12 h-12 rounded-full bg-black/20 backdrop-blur-sm flex items-center justify-center text-white hover:bg-black/40 transition-all duration-300 group focus:outline-none  focus:ring-offset-2 z-30"
      @click="next()" 
      @mouseenter="pauseAutoPlay()" 
      @mouseleave="resumeAutoPlay()">
      <svg class="w-6 h-6 transform group-hover:translate-x-1 transition-transform" fill="none" stroke="currentColor"
        viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
      </svg>
    </button>

    <!-- 页码显示（保留） -->
    <div class="absolute top-6 right-6 px-3 py-1.5 rounded-full bg-black/30 backdrop-blur-sm text-white text-sm font-medium z-30">
      {{ currentIndex + 1 }} / {{ banners.length }}
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'

// 轮播数据
const banners = [
  {
    title: '热门 AI 课程推荐',
    description: '掌握最新的人工智能技术，从入门到精通，打造你的AI技能树',
    category: '课程学习',
    text: '立即学习',
    action: 'learn',
    bgColor: 'bg-gradient-to-br from-blue-600 to-purple-600',
    decorateColor: 'bg-blue-300'
  },
  {
    title: 'LoRA 训练大赛开启',
    description: '参与我们的模型训练比赛，赢取丰厚奖金和专家指导机会',
    category: '赛事活动',
    text: '立即报名',
    action: 'register',
    bgColor: 'bg-gradient-to-br from-green-600 to-teal-600',
    decorateColor: 'bg-green-300'
  },
  {
    title: 'AI 创作作品精选',
    description: '探索社区中最具创意的AI生成作品，获取灵感并参与创作',
    category: '作品展示',
    text: '浏览作品',
    action: 'browse',
    bgColor: 'bg-gradient-to-br from-purple-600 to-pink-600',
    decorateColor: 'bg-purple-300'
  }
]

// 轮播状态
const currentIndex = ref(0)
const autoPlay = ref(true)

// 定时器
let timer = null

// 处理按钮点击
const handleAction = (action) => {
  console.log('Action:', action)
  // 根据action执行相应操作
}

// 跳转到指定幻灯片
const goToSlide = (index) => {
  currentIndex.value = index
  resetAutoPlay()
}

// 上一张 - 简化逻辑，使用渐变过渡
const prev = () => {
  currentIndex.value = (currentIndex.value - 1 + banners.length) % banners.length
  resetAutoPlay()
}

// 下一张 - 简化逻辑，使用渐变过渡
const next = () => {
  currentIndex.value = (currentIndex.value + 1) % banners.length
  resetAutoPlay()
}

// 暂停自动播放
const pauseAutoPlay = () => {
  if (timer) {
    clearInterval(timer)
    timer = null
  }
}

// 恢复自动播放
const resumeAutoPlay = () => {
  if (autoPlay.value) {
    startAutoPlay()
  }
}

// 重置自动播放
const resetAutoPlay = () => {
  pauseAutoPlay()
  if (autoPlay.value) {
    startAutoPlay()
  }
}

// 开始自动播放
const startAutoPlay = () => {
  // 主切换定时器
  timer = setInterval(() => {
    next()
  }, 5000)
}

// 生命周期
onMounted(() => {
  if (autoPlay.value) {
    startAutoPlay()
  }
})

onUnmounted(() => {
  pauseAutoPlay()
})
</script>

<style scoped>
/* 进度条动画 */
@keyframes progress {
  0% {
    width: 0%;
  }
  100% {
    width: 100%;
  }
}

/* 平滑过渡效果 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.7s ease;
}
.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

/* 悬停效果 */
button:hover {
  transform: translateY(-1px);
}

/* 响应式调整 */
@media (max-width: 768px) {
  h2 {
    font-size: 2rem;
  }
  
  p {
    font-size: 1rem;
  }
  
  /* 缩小渐变遮罩 */
  .absolute.inset-y-0.left-0,
  .absolute.inset-y-0.right-0 {
    width: 16px;
  }
}
</style>