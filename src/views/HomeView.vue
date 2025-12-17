<!-- src/views/HomeView.vue -->
<template>
  <div class="home-view">
    <!-- 移动端菜单 -->
    <MobileMenu 
      :is-open="isMobileMenuOpen" 
      @close="closeMobileMenu"
      @nav-click="handleNavClick"
    />
    
    <!-- 页面内容 -->
    <div class="home-container">
      <!-- 英雄区域 -->
      <section class="hero-section">
        <div class="container">
          <div class="hero-content">
            <div class="hero-text">
              <h1 class="hero-title">工业仿真<br>课程平台</h1>
              <p class="hero-description">
                这里提供最专业的工业仿真课程与实训资源，通过虚拟仿真技术助力智能制造人才培养。覆盖机器人技术、自动化控制、数字孪生等前沿领域。
              </p>
              <div class="hero-buttons">
                <button class="btn btn-primary" @click="goToCourseCenter">
                  <i class="fas fa-search"></i>
                  探索课程
                </button>
                <button class="btn btn-secondary" @click="handleStartLearning">
                  <i class="fas fa-play-circle"></i>
                  开始学习
                </button>
              </div>
            </div>
            <div class="hero-image">
              <div class="image-container">
                <img src="https://images.unsplash.com/photo-1581094794329-c8112a89af12?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80" alt="工业机器人仿真" />
                <div class="image-badge">
                  <i class="fas fa-robot"></i>
                  <span>工业4.0仿真</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>
      
      <!-- 特色功能 -->
      <section class="features-section">
        <div class="container">
          <div class="section-header">
            <h2 class="section-title">平台特色</h2>
            <p class="section-description">一站式仿真教学解决方案，助力教学质量提升</p>
          </div>
          <div class="features-grid">
            <div class="feature-card">
              <div class="feature-icon">
                <i class="fas fa-vr-cardboard"></i>
              </div>
              <h3 class="feature-title">虚拟仿真</h3>
              <p class="feature-description">提供逼真的虚拟仿真环境，支持多设备访问，随时随地开展实验教学。</p>
            </div>
            <div class="feature-card">
              <div class="feature-icon">
                <i class="fas fa-chart-line"></i>
              </div>
              <h3 class="feature-title">学情分析</h3>
              <p class="feature-description">智能分析学习数据，提供个性化学习建议，帮助教师精准教学。</p>
            </div>
            <div class="feature-card">
              <div class="feature-icon">
                <i class="fas fa-users"></i>
              </div>
              <h3 class="feature-title">协作学习</h3>
              <p class="feature-description">支持多人协作实训，团队项目开发，培养团队协作与沟通能力。</p>
            </div>
            <div class="feature-card">
              <div class="feature-icon">
                <i class="fas fa-certificate"></i>
              </div>
              <h3 class="feature-title">认证体系</h3>
              <p class="feature-description">完善的技能认证体系，对接行业标准，提升就业竞争力。</p>
            </div>
          </div>
        </div>
      </section>
      
      <!-- 推荐课程 -->
     <section class="courses-section">
      <div class="container">
        <div class="section-header">
          <div class="section-title-wrapper">
            <h2 class="section-title">热门课程</h2>
            <p class="section-description">精选优质仿真课程，助力技能提升</p>
          </div>
          <button class="btn btn-outline" @click="goToCourseCenter">
            查看全部
            <i class="fas fa-arrow-right"></i>
          </button>
        </div>
        
        <div class="courses-grid">
          <CourseCard 
            v-for="course in courses" 
            :key="course.id"
            :course="course"
            @click="goToCourseDetail(course)"
            @detail-click="goToCourseDetail(course)"
          />
        </div>
      </div>
    </section>
      
      <!-- 近期活动 -->
      <section class="activities-section">
        <div class="container">
          <div class="section-header">
            <h2 class="section-title">近期活动</h2>
            <p class="section-description">关注最新行业动态和学习活动</p>
          </div>
          <div class="activities-grid">
            <div class="activity-card">
              <div class="activity-header">
                <span class="activity-badge activity-badge-new">NEW</span>
                <span class="activity-date">03-20</span>
              </div>
              <div class="activity-content">
                <h3 class="activity-title">工业机器人编程竞赛</h3>
                <p class="activity-description">面向全国高校的工业机器人编程竞赛，展示你的编程技能。</p>
              </div>
              <div class="activity-footer">
                <span class="activity-status">报名进行中</span>
                <button class="btn btn-small" @click="handleActivityClick('竞赛')">立即参加</button>
              </div>
            </div>
            
            <div class="activity-card">
              <div class="activity-header">
                <span class="activity-badge activity-badge-hot">HOT</span>
                <span class="activity-date">03-15</span>
              </div>
              <div class="activity-content">
                <h3 class="activity-title">智能制造技术讲座</h3>
                <p class="activity-description">行业专家分享智能制造最新发展趋势和应用案例。</p>
              </div>
              <div class="activity-footer">
                <span class="activity-status">即将开始</span>
                <button class="btn btn-small" @click="handleActivityClick('讲座')">预约参加</button>
              </div>
            </div>
            
            <div class="activity-card">
              <div class="activity-header">
                <span class="activity-badge activity-badge-upcoming">UPCOMING</span>
                <span class="activity-date">03-25</span>
              </div>
              <div class="activity-content">
                <h3 class="activity-title">仿真软件培训会</h3>
                <p class="activity-description">最新仿真软件使用培训，提升你的仿真技能。</p>
              </div>
              <div class="activity-footer">
                <span class="activity-status">即将开始</span>
                <button class="btn btn-small" @click="handleActivityClick('培训')">查看详情</button>
              </div>
            </div>
          </div>
        </div>
      </section>
      
      <!-- 合作伙伴 -->
      <section class="partners-section">
        <div class="container">
          <div class="section-header">
            <h2 class="section-title">合作伙伴</h2>
            <p class="section-description">与行业领先企业合作，共同推动智能制造教育发展</p>
          </div>
          <div class="partners-grid">
            <div class="partner-item">
              <div class="partner-logo">
                <i class="fas fa-industry"></i>
              </div>
              <span class="partner-name">ABB机器人</span>
            </div>
            <div class="partner-item">
              <div class="partner-logo">
                <i class="fas fa-cogs"></i>
              </div>
              <span class="partner-name">西门子</span>
            </div>
            <div class="partner-item">
              <div class="partner-logo">
                <i class="fas fa-robot"></i>
              </div>
              <span class="partner-name">发那科</span>
            </div>
            <div class="partner-item">
              <div class="partner-logo">
                <i class="fas fa-microchip"></i>
              </div>
              <span class="partner-name">三菱电机</span>
            </div>
            <div class="partner-item">
              <div class="partner-logo">
                <i class="fas fa-tools"></i>
              </div>
              <span class="partner-name">库卡机器人</span>
            </div>
          </div>
        </div>
      </section>
      
      <!-- CTA区域 -->
      <section class="cta-section">
        <div class="container">
          <div class="cta-content">
            <h2 class="cta-title">立即开始您的仿真学习之旅</h2>
            <p class="cta-description">
              加入数千名学员的行列，掌握工业4.0时代的核心技能。我们提供从入门到精通的完整学习路径。
            </p>
            <div class="cta-buttons">
              <button class="btn btn-primary btn-large" @click="handleFreeTrial">
                免费注册体验
                <i class="fas fa-arrow-right"></i>
              </button>
              <button class="btn btn-outline btn-large" @click="handleContactUs">
                联系我们
              </button>
            </div>
          </div>
        </div>
      </section>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import MobileMenu from '@/components/layout/MobileMenu.vue'
import CourseCard from '@/components/common/CourseCard.vue'

const router = useRouter()

// 响应式数据
const isMobileMenuOpen = ref(false)

// 课程数据
const courses = ref([
  {
    id: 1,
    title: '工业机器人仿真与编程',
    category: '智能制造',
    image: 'https://images.unsplash.com/photo-1581094794329-c8112a89af12?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '学习工业机器人基础操作、轨迹规划与编程技术，通过虚拟仿真环境进行实践训练。',
    hours: 48,
    students: 356,
    rating: 4.8,
    instructor: '张教授',
    level: '中级'
  },
  {
    id: 2,
    title: '自动化生产线仿真',
    category: '自动化',
    image: 'https://images.unsplash.com/photo-1563013544-824ae1b704d3?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '掌握自动化生产线设计与仿真技术，学习PLC编程与系统集成方法。',
    hours: 36,
    students: 289,
    rating: 4.7,
    instructor: '李副教授',
    level: '中级'
  },
  {
    id: 3,
    title: '数字孪生技术应用',
    category: '数字孪生',
    image: 'https://images.unsplash.com/photo-1620712943543-bcc4688e7485?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '学习数字孪生技术的原理与应用，掌握虚拟工厂建模与仿真分析方法。',
    hours: 40,
    students: 215,
    rating: 4.9,
    instructor: '王工程师',
    level: '高级'
  },
  {
    id: 4,
    title: 'PLC编程与应用',
    category: '自动化',
    image: 'https://images.unsplash.com/photo-1629654291660-3c98113a0438?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '全面学习PLC编程技术，掌握工业自动化控制系统的设计与调试。',
    hours: 32,
    students: 412,
    rating: 4.6,
    instructor: '赵工程师',
    level: '初级'
  },
  {
    id: 5,
    title: '机器视觉技术',
    category: '人工智能',
    image: 'https://images.unsplash.com/photo-1555255707-c07966088b7b?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '学习机器视觉系统的原理与应用，掌握图像处理和识别技术。',
    hours: 44,
    students: 198,
    rating: 4.7,
    instructor: '钱教授',
    level: '中级'
  },
  {
    id: 6,
    title: '虚拟调试技术',
    category: '智能制造',
    image: 'https://images.unsplash.com/photo-1581092335397-9583efc430a9?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '掌握虚拟调试技术在智能制造中的应用，减少现场调试时间和成本。',
    hours: 38,
    students: 156,
    rating: 4.8,
    instructor: '孙教授',
    level: '高级'
  }
])

// 方法
const openMobileMenu = () => {
  isMobileMenuOpen.value = true
  document.body.style.overflow = 'hidden'
}

const closeMobileMenu = () => {
  isMobileMenuOpen.value = false
  document.body.style.overflow = 'auto'
}

const handleNavClick = (item) => {
  if (item.id === 'courses') {
    goToCourseCenter()
  } else {
    alert(`跳转到: ${item.label}`)
  }
}

const goToCourseCenter = () => {
  // 确保滚动到顶部
  window.scrollTo({
    top: 0,
    behavior: 'smooth'
  });
  
  // 延迟跳转，确保滚动完成
  setTimeout(() => {
    router.push('/course-center')
  }, 100)
}

const goToCourseDetail = (course) => {
  // 确保滚动到顶部
  window.scrollTo({
    top: 0,
    behavior: 'smooth'
  });
  
  // 延迟跳转到课程详情页面
  setTimeout(() => {
    // 使用新的路由方式，跳转到课程中心并显示课程详情
    router.push(`/course-center?courseId=${course.id}`)
  }, 100)
}

const handleStartLearning = () => {
  alert('开始学习')
}

const handleActivityClick = (type) => {
  alert(`查看${type}详情`)
}

const handleFreeTrial = () => {
  alert('免费注册体验')
}

const handleContactUs = () => {
  alert('联系我们')
}
</script>

<style scoped>
/* 全局样式 */
.home-view {
  min-height: 100vh;
}

/* 容器 */
.container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 24px;
  width: 100%;
}

/* 按钮样式 */
.btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 12px 24px;
  border-radius: 8px;
  font-weight: 600;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s ease;
  border: none;
  outline: none;
}

.btn-primary {
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  color: white;
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.3);
}

.btn-primary:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(59, 130, 246, 0.4);
}

.btn-secondary {
  background-color: white;
  color: #3b82f6;
  border: 1px solid #e2e8f0;
}

.btn-secondary:hover {
  background-color: #f8fafc;
  border-color: #3b82f6;
  transform: translateY(-2px);
}

.btn-outline {
  background-color: transparent;
  color: #3b82f6;
  border: 1px solid #3b82f6;
}

.btn-outline:hover {
  background-color: #eff6ff;
  transform: translateY(-2px);
}

.btn-small {
  padding: 8px 16px;
  font-size: 12px;
}

.btn-large {
  padding: 16px 32px;
  font-size: 16px;
}

/* 英雄区域 */
.hero-section {
  padding: 80px 0;
  background: linear-gradient(135deg, #f8fafc 0%, #e2e8f0 100%);
  position: relative;
  overflow: hidden;
}

.hero-section::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-image: url("data:image/svg+xml,%3Csvg width='100' height='100' viewBox='0 0 100 100' xmlns='http://www.w3.org/2000/svg'%3E%3Cpath d='M11 18c3.866 0 7-3.134 7-7s-3.134-7-7-7-7 3.134-7 7 3.134 7 7 7zm48 25c3.866 0 7-3.134 7-7s-3.134-7-7-7-7 3.134-7 7 3.134 7 7 7zm-43-7c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zm63 31c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zM34 90c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zm56-76c1.657 0 3-1.343 3-3s-1.343-3-3-3-3 1.343-3 3 1.343 3 3 3zM12 86c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm28-65c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm23-11c2.76 0 5-2.24 5-5s-2.24-5-5-5-5 2.24-5 5 2.24 5 5 5zm-6 60c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm29 22c2.76 0 5-2.24 5-5s-2.24-5-5-5-5 2.24-5 5 2.24 5 5 5zM32 63c2.76 0 5-2.24 5-5s-2.24-5-5-5-5 2.24-5 5 2.24 5 5 5zm57-13c2.76 0 5-2.24 5-5s-2.24-5-5-5-5 2.24-5 5 2.24 5 5 5zm-9-21c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zM60 91c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zM35 41c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2zM12 60c1.105 0 2-.895 2-2s-.895-2-2-2-2 .895-2 2 .895 2 2 2z' fill='%233b82f6' fill-opacity='0.05' fill-rule='evenodd'/%3E%3C/svg%3E");
  opacity: 0.5;
}

.hero-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 60px;
  align-items: center;
  position: relative;
  z-index: 1;
}

.hero-text {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.hero-title {
  font-size: 48px;
  font-weight: 800;
  color: #1e293b;
  line-height: 1.2;
  margin: 0;
}

.hero-description {
  font-size: 18px;
  color: #475569;
  line-height: 1.7;
  margin: 0;
}

.hero-buttons {
  display: flex;
  gap: 16px;
  flex-wrap: wrap;
}

.hero-image {
  display: flex;
  justify-content: center;
  align-items: center;
}

.image-container {
  position: relative;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.image-container:hover {
  transform: translateY(-8px);
}

.image-container img {
  width: 100%;
  height: 400px;
  object-fit: cover;
  display: block;
}

.image-badge {
  position: absolute;
  top: 20px;
  right: 20px;
  background: rgba(59, 130, 246, 0.9);
  color: white;
  padding: 8px 16px;
  border-radius: 20px;
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 600;
  font-size: 14px;
  backdrop-filter: blur(4px);
}

/* 特色功能区域 */
.features-section {
  padding: 80px 0;
  background-color: white;
}

.section-header {
  text-align: center;
  margin-bottom: 60px;
}

.section-title {
  font-size: 36px;
  font-weight: 700;
  color: #1e293b;
  margin: 0 0 12px 0;
}

.section-description {
  font-size: 18px;
  color: #64748b;
  margin: 0;
  max-width: 600px;
  margin: 0 auto;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 30px;
}

.feature-card {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 32px;
  text-align: center;
  transition: all 0.3s ease;
  border: 1px solid #e2e8f0;
}

.feature-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 24px rgba(0, 0, 0, 0.08);
  border-color: #3b82f6;
}

.feature-icon {
  width: 64px;
  height: 64px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 24px;
  margin: 0 auto 20px;
}

.feature-title {
  font-size: 20px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 12px 0;
}

.feature-description {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin: 0;
}

/* 课程区域 */
.courses-section {
  padding: 80px 0;
  background-color: #f8fafc;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  margin-bottom: 40px;
  text-align: left;
}

.section-title-wrapper {
  flex: 1;
}

.courses-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(360px, 1fr));
  gap: 30px;
}

/* 近期活动区域 */
.activities-section {
  padding: 80px 0;
  background-color: white;
}

.activities-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 30px;
}

.activity-card {
  background-color: #f8fafc;
  border-radius: 12px;
  overflow: hidden;
  border: 1px solid #e2e8f0;
  transition: all 0.3s ease;
}

.activity-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
}

.activity-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  background-color: white;
  border-bottom: 1px solid #e2e8f0;
}

.activity-badge {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 11px;
  font-weight: 700;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.activity-badge-new {
  background-color: #3b82f6;
  color: white;
}

.activity-badge-hot {
  background-color: #ef4444;
  color: white;
}

.activity-badge-upcoming {
  background-color: #10b981;
  color: white;
}

.activity-date {
  font-size: 14px;
  color: #64748b;
  font-weight: 500;
}

.activity-content {
  padding: 20px;
}

.activity-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 12px 0;
}

.activity-description {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin: 0;
}

.activity-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  background-color: white;
  border-top: 1px solid #e2e8f0;
}

.activity-status {
  font-size: 13px;
  color: #10b981;
  font-weight: 500;
}

/* 合作伙伴区域 */
.partners-section {
  padding: 80px 0;
  background-color: #f8fafc;
}

.partners-grid {
  display: flex;
  justify-content: center;
  flex-wrap: wrap;
  gap: 40px;
  max-width: 800px;
  margin: 0 auto;
}

.partner-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  transition: transform 0.3s ease;
}

.partner-item:hover {
  transform: translateY(-4px);
}

.partner-logo {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #1e293b, #334155);
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 32px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.partner-name {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
}

/* CTA区域 */
.cta-section {
  padding: 80px 0;
  background: linear-gradient(135deg, #1e293b 0%, #0f172a 100%);
  color: white;
  text-align: center;
}

.cta-content {
  max-width: 800px;
  margin: 0 auto;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 24px;
}

.cta-title {
  font-size: 36px;
  font-weight: 700;
  margin: 0;
  line-height: 1.2;
}

.cta-description {
  font-size: 18px;
  color: #cbd5e1;
  line-height: 1.7;
  margin: 0;
  max-width: 600px;
}

.cta-buttons {
  display: flex;
  gap: 20px;
  margin-top: 20px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .container {
    padding: 0 20px;
  }
  
  .hero-content {
    gap: 40px;
  }
  
  .hero-title {
    font-size: 42px;
  }
  
  .courses-grid {
    grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  }
}

@media (max-width: 992px) {
  .hero-content {
    grid-template-columns: 1fr;
    gap: 40px;
  }
  
  .hero-text {
    text-align: center;
  }
  
  .hero-buttons {
    justify-content: center;
  }
  
  .image-container img {
    height: 350px;
  }
  
  .section-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 20px;
  }
  
  .section-title-wrapper {
    width: 100%;
  }
  
  .activities-grid {
    grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  }
}

@media (max-width: 768px) {
  .hero-section {
    padding: 60px 0;
  }
  
  .hero-title {
    font-size: 36px;
  }
  
  .hero-description {
    font-size: 16px;
  }
  
  .features-section,
  .courses-section,
  .activities-section,
  .partners-section,
  .cta-section {
    padding: 60px 0;
  }
  
  .section-title {
    font-size: 28px;
  }
  
  .section-description {
    font-size: 16px;
  }
  
  .courses-grid {
    grid-template-columns: 1fr;
  }
  
  .activities-grid {
    grid-template-columns: 1fr;
  }
  
  .partners-grid {
    gap: 30px;
  }
  
  .partner-logo {
    width: 70px;
    height: 70px;
    font-size: 28px;
  }
  
  .cta-title {
    font-size: 28px;
  }
  
  .cta-description {
    font-size: 16px;
  }
  
  .cta-buttons {
    flex-direction: column;
    width: 100%;
  }
  
  .cta-buttons .btn {
    width: 100%;
  }
}

@media (max-width: 576px) {
  .container {
    padding: 0 16px;
  }
  
  .hero-section {
    padding: 40px 0;
  }
  
  .hero-title {
    font-size: 32px;
  }
  
  .hero-buttons {
    flex-direction: column;
  }
  
  .btn {
    width: 100%;
  }
  
  .image-container img {
    height: 280px;
  }
  
  .feature-card {
    padding: 24px;
  }
  
  .activities-grid {
    gap: 20px;
  }
  
  .partner-logo {
    width: 60px;
    height: 60px;
    font-size: 24px;
  }
  
  .partner-name {
    font-size: 14px;
  }
}
</style>