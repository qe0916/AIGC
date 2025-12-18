<!-- src/views/PracticeCenter.vue -->
<template>
  <div class="practice-center">
    <!-- 移动端菜单 -->
    <MobileMenu 
      :is-open="isMobileMenuOpen" 
      @close="closeMobileMenu"
      @nav-click="handleNavClick"
    />
    
    <!-- 页面内容 -->
    <div class="practice-container">
      <!-- 顶部面包屑导航 -->
      <div class="breadcrumb">
        <div class="container">
          <nav class="breadcrumb-nav">
            <a href="#" @click.prevent="goHome">首页</a>
            <i class="fas fa-chevron-right"></i>
            <span class="current">仿真实训</span>
          </nav>
        </div>
      </div>
      
      <!-- 主体内容 -->
      <div class="container">
        <div class="practice-layout">
          <!-- 左侧导航 -->
          <aside class="practice-sidebar">
            <div class="sidebar-header">
              <h3 class="sidebar-title">实训导航</h3>
            </div>
            <nav class="sidebar-nav">
              <a 
                v-for="nav in sideNav" 
                :key="nav.id"
                href="#"
                :class="['nav-link', { 'active': activeNav === nav.id }]"
                @click.prevent="setActiveNav(nav.id)"
              >
                <i :class="nav.icon"></i>
                <span class="nav-text">{{ nav.label }}</span>
                <span v-if="nav.badge" class="nav-badge">{{ nav.badge }}</span>
              </a>
            </nav>
            
            <!-- 学习进度 -->
            <div class="learning-progress">
              <h4 class="progress-title">学习进度</h4>
              <div class="progress-bar">
                <div 
                  class="progress-fill" 
                  :style="{ width: `${learningProgress}%` }"
                ></div>
              </div>
              <div class="progress-info">
                <span class="progress-percent">{{ learningProgress }}%</span>
                <span class="progress-text">已完成 {{ completedSoftware }}/{{ totalSoftware }} 个软件实训</span>
              </div>
            </div>
            
            <!-- 热门软件 -->
            <div class="popular-software">
              <h4 class="software-title">热门软件</h4>
              <div class="software-list">
                <div 
                  v-for="software in popularSoftware" 
                  :key="software.id"
                  class="software-item"
                  @click="goToSoftware(software)"
                >
                  <div class="software-icon">
                    <i :class="software.icon"></i>
                  </div>
                  <div class="software-info">
                    <h5 class="software-name">{{ software.name }}</h5>
                    <div class="software-meta">
                      <span class="software-users">
                        <i class="fas fa-users"></i>
                        {{ software.users }}人学习
                      </span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </aside>
          
          <!-- 右侧主要内容 -->
          <main class="practice-main">
            <!-- 实训资源区域 -->
            <section v-if="activeNav === 'resources'" class="software-resources-section">
              <div class="section-header">
                <h2 class="section-title">实训软件资源</h2>
                <div class="section-actions">
                  <div class="search-box">
                    <i class="fas fa-search"></i>
                    <input 
                      type="text" 
                      v-model="searchQuery" 
                      placeholder="搜索仿真软件..." 
                      @input="filterSoftware"
                    />
                  </div>
                  <select v-model="selectedCategory" class="filter-select" @change="filterSoftware">
                    <option value="">所有分类</option>
                    <option value="工业机器人">工业机器人</option>
                    <option value="自动化">自动化</option>
                    <option value="数字孪生">数字孪生</option>
                    <option value="智能制造">智能制造</option>
                    <option value="虚拟调试">虚拟调试</option>
                  </select>
                </div>
              </div>
              
              <div class="software-grid">
                <div 
                  v-for="software in filteredSoftware" 
                  :key="software.id"
                  class="software-card"
                  @click="goToSoftwareDetail(software)"
                >
                  <div class="software-card-header">
                    <div class="software-icon-wrapper">
                      <i :class="software.icon"></i>
                    </div>
                    <div class="software-badges">
                      <span class="category-badge">{{ software.category }}</span>
                      <span v-if="software.isNew" class="new-badge">NEW</span>
                    </div>
                  </div>
                  <div class="software-card-body">
                    <h3 class="software-name">{{ software.name }}</h3>
                    <p class="software-description">{{ software.description }}</p>
                    <div class="software-features">
                      <span class="feature" v-for="feature in software.features" :key="feature">
                        {{ feature }}
                      </span>
                    </div>
                  </div>
                  <div class="software-card-footer">
                    <div class="software-stats">
                      <div class="stat">
                        <i class="fas fa-users"></i>
                        <span>{{ software.users }}人学习</span>
                      </div>
                      <div class="stat">
                        <i class="fas fa-clock"></i>
                        <span>{{ software.duration }}</span>
                      </div>
                    </div>
                    <div class="software-progress" v-if="software.progress > 0">
                      <div class="progress-bar">
                        <div class="progress-fill" :style="{ width: `${software.progress}%` }"></div>
                      </div>
                      <span class="progress-text">{{ software.progress }}%</span>
                    </div>
                    <button class="btn btn-primary" @click.stop="startPractice(software)">
                      <i class="fas fa-play-circle"></i>
                      {{ software.progress > 0 ? '继续实训' : '开始实训' }}
                    </button>
                  </div>
                </div>
              </div>
            </section>
            
            <!-- 学习进度区域 -->
            <section v-if="activeNav === 'progress'" class="learning-progress-section">
              <div class="section-header">
                <h2 class="section-title">学习进度与统计</h2>
                <p class="section-description">查看您的学习进度和实训完成情况</p>
              </div>
              
              <div class="progress-overview">
                <div class="overview-cards">
                  <div class="overview-card">
                    <div class="overview-icon">
                      <i class="fas fa-check-circle"></i>
                    </div>
                    <div class="overview-content">
                      <h3 class="overview-value">{{ completedSoftware }}</h3>
                      <p class="overview-label">已实训软件数</p>
                    </div>
                  </div>
                  <div class="overview-card">
                    <div class="overview-icon">
                      <i class="fas fa-clock"></i>
                    </div>
                    <div class="overview-content">
                      <h3 class="overview-value">{{ totalLearningTime }}</h3>
                      <p class="overview-label">总学习时长</p>
                    </div>
                  </div>
                  <div class="overview-card">
                    <div class="overview-icon">
                      <i class="fas fa-certificate"></i>
                    </div>
                    <div class="overview-content">
                      <h3 class="overview-value">{{ completedProjects }}</h3>
                      <p class="overview-label">完成项目数</p>
                    </div>
                  </div>
                  <div class="overview-card">
                    <div class="overview-icon">
                      <i class="fas fa-chart-line"></i>
                    </div>
                    <div class="overview-content">
                      <h3 class="overview-value">{{ averageScore }}分</h3>
                      <p class="overview-label">平均得分</p>
                    </div>
                  </div>
                </div>
              </div>
              
              <div class="progress-details">
                <div class="detail-section">
                  <h3 class="detail-title">软件学习进度</h3>
                  <div class="software-progress-list">
                    <div 
                      v-for="item in softwareProgress" 
                      :key="item.id"
                      class="software-progress-item"
                    >
                      <div class="software-info">
                        <div class="software-icon-small">
                          <i :class="item.icon"></i>
                        </div>
                        <div class="software-details">
                          <h4>{{ item.name }}</h4>
                          <p>{{ item.category }}</p>
                        </div>
                      </div>
                      <div class="progress-container">
                        <div class="progress-bar">
                          <div class="progress-fill" :style="{ width: `${item.progress}%` }"></div>
                        </div>
                        <span class="progress-percent">{{ item.progress }}%</span>
                      </div>
                      <button 
                        class="btn btn-outline" 
                        @click="continuePractice(item)"
                        :disabled="item.progress === 100"
                      >
                        {{ item.progress === 100 ? '已完成' : '继续学习' }}
                      </button>
                    </div>
                  </div>
                </div>
                
                <div class="detail-section">
                  <h3 class="detail-title">近期学习记录</h3>
                  <div class="learning-records">
                    <div class="record-item" v-for="record in recentRecords" :key="record.id">
                      <div class="record-icon">
                        <i :class="record.icon"></i>
                      </div>
                      <div class="record-content">
                        <h4>{{ record.title }}</h4>
                        <p>{{ record.description }}</p>
                        <div class="record-meta">
                          <span class="record-time">
                            <i class="far fa-clock"></i>
                            {{ record.time }}
                          </span>
                          <span class="record-duration">
                            <i class="fas fa-hourglass-half"></i>
                            {{ record.duration }}
                          </span>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </section>
            
            <!-- 学情分析区域 -->
            <section v-if="activeNav === 'analytics'" class="learning-analytics-section">
              <div class="section-header">
                <h2 class="section-title">学情分析</h2>
                <p class="section-description">智能分析您的学习情况，提供个性化建议</p>
              </div>
              
              <div class="analytics-content">
                <div class="analytics-row">
                  <div class="analytics-card">
                    <div class="card-header">
                      <h3 class="card-title">学习时间分布</h3>
                      <div class="time-filter">
                        <select v-model="timeFilter" class="filter-select">
                          <option value="week">本周</option>
                          <option value="month">本月</option>
                          <option value="quarter">本季度</option>
                        </select>
                      </div>
                    </div>
                    <div class="chart-container">
                      <!-- 这里可以放置图表组件 -->
                      <div class="chart-placeholder">
                        <i class="fas fa-chart-bar"></i>
                        <p>学习时间分布图</p>
                      </div>
                    </div>
                  </div>
                  
                  <div class="analytics-card">
                    <div class="card-header">
                      <h3 class="card-title">技能掌握情况</h3>
                    </div>
                    <div class="skills-list">
                      <div class="skill-item" v-for="skill in skills" :key="skill.id">
                        <div class="skill-info">
                          <span class="skill-name">{{ skill.name }}</span>
                          <span class="skill-level">{{ skill.level }}</span>
                        </div>
                        <div class="skill-progress">
                          <div class="progress-bar">
                            <div class="progress-fill" :style="{ width: `${skill.progress}%` }"></div>
                          </div>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
                
                <div class="analytics-row">
                  <div class="analytics-card">
                    <div class="card-header">
                      <h3 class="card-title">学习建议</h3>
                    </div>
                    <div class="suggestions-list">
                      <div class="suggestion-item" v-for="suggestion in suggestions" :key="suggestion.id">
                        <div class="suggestion-icon">
                          <i :class="suggestion.icon"></i>
                        </div>
                        <div class="suggestion-content">
                          <h4>{{ suggestion.title }}</h4>
                          <p>{{ suggestion.description }}</p>
                          <div class="suggestion-tags">
                            <span class="tag" v-for="tag in suggestion.tags" :key="tag">{{ tag }}</span>
                          </div>
                        </div>
                        <button class="btn btn-sm btn-outline" @click="viewSuggestion(suggestion)">
                          查看
                        </button>
                      </div>
                    </div>
                  </div>
                  
                  <div class="analytics-card">
                    <div class="card-header">
                      <h3 class="card-title">实训项目完成率</h3>
                    </div>
                    <div class="project-completion">
                      <div class="completion-chart">
                        <div class="circular-chart">
                          <div class="circular-progress" :style="{ '--progress': `${projectCompletionRate}%` }">
                            <div class="inner-circle">
                              <span class="percentage">{{ projectCompletionRate }}%</span>
                            </div>
                          </div>
                        </div>
                        <div class="completion-stats">
                          <div class="stat-item">
                            <span class="stat-label">已完成</span>
                            <span class="stat-value">{{ completedProjects }}</span>
                          </div>
                          <div class="stat-item">
                            <span class="stat-label">进行中</span>
                            <span class="stat-value">{{ ongoingProjects }}</span>
                          </div>
                          <div class="stat-item">
                            <span class="stat-label">未开始</span>
                            <span class="stat-value">{{ notStartedProjects }}</span>
                          </div>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </section>

            <!-- 实训项目区域 -->
<section v-if="activeNav === 'projects'" class="practice-projects-section">
  <div class="section-header">
    <div>
      <h2 class="section-title">实训项目</h2>
      <p class="section-description">基于真实工业场景的综合实训任务与里程碑</p>
    </div>

    <div class="section-actions">
      <select v-model="projectFilter" class="filter-select">
        <option value="all">全部</option>
        <option value="ongoing">进行中</option>
        <option value="done">已完成</option>
        <option value="todo">未开始</option>
      </select>
    </div>
  </div>

  <!-- 概览卡片（复用你学习进度那套） -->
  <div class="progress-overview">
    <div class="overview-cards">
      <div class="overview-card">
        <div class="overview-icon"><i class="fas fa-project-diagram"></i></div>
        <div class="overview-content">
          <h3 class="overview-value">{{ projectStats.total }}</h3>
          <p class="overview-label">项目总数</p>
        </div>
      </div>

      <div class="overview-card">
        <div class="overview-icon"><i class="fas fa-spinner"></i></div>
        <div class="overview-content">
          <h3 class="overview-value">{{ projectStats.ongoing }}</h3>
          <p class="overview-label">进行中</p>
        </div>
      </div>

      <div class="overview-card">
        <div class="overview-icon"><i class="fas fa-check-circle"></i></div>
        <div class="overview-content">
          <h3 class="overview-value">{{ projectStats.done }}</h3>
          <p class="overview-label">已完成</p>
        </div>
      </div>

      <div class="overview-card">
        <div class="overview-icon"><i class="fas fa-hourglass-start"></i></div>
        <div class="overview-content">
          <h3 class="overview-value">{{ projectStats.todo }}</h3>
          <p class="overview-label">未开始</p>
        </div>
      </div>
    </div>
  </div>

  <!-- 项目列表：用一个大卡片包住（关键：不贴边 + 有框） -->
  <div class="detail-section">
    <h3 class="detail-title">项目列表</h3>

    <div class="project-list">
      <div v-for="p in filteredProjects" :key="p.id" class="project-item">
        <div class="project-left">
          <div class="project-title-row">
            <h4 class="project-name">{{ p.title }}</h4>
            <div class="project-tags">
              <span class="tag-pill">{{ p.level }}</span>
              <span class="tag-pill tag-muted">{{ p.category }}</span>
              <span class="tag-pill" :class="statusPillClass(p.status)">{{ statusText(p.status) }}</span>
            </div>
          </div>

          <p class="project-desc">{{ p.description }}</p>

          <div class="project-meta">
            <span><i class="fas fa-clock"></i> {{ p.duration }}</span>
            <span><i class="fas fa-tasks"></i> {{ p.tasks }} 个任务</span>
            <span><i class="fas fa-star"></i> 难度 {{ p.difficulty }}/5</span>
          </div>

          <div class="project-progress-row">
            <div class="progress-bar">
              <div class="progress-fill" :style="{ width: `${p.progress}%` }"></div>
            </div>
            <span class="progress-percent">{{ p.progress }}%</span>
          </div>
        </div>

        <div class="project-right">
          <button class="btn btn-primary" @click.stop="fakeAction(`项目：${p.title}`)">
            <i class="fas fa-play-circle"></i>
            {{ p.progress === 0 ? '开始项目' : (p.progress === 100 ? '查看成果' : '继续项目') }}
          </button>
          <button class="btn btn-outline" @click.stop="fakeAction(`任务清单：${p.title}`)">
            <i class="fas fa-list-ul"></i>
            任务清单
          </button>
        </div>
      </div>
    </div>
  </div>
</section>



<!-- 技能证书区域 -->
<section v-if="activeNav === 'certificates'" class="practice-certificates-section">
  <div class="section-header">
    <div>
      <h2 class="section-title">技能证书</h2>
      <p class="section-description">您在实训过程中已获得的技能认证与能力标签</p>
    </div>

    <div class="section-actions">
      <button class="btn btn-outline" @click="fakeAction('导出证书列表')">
        <i class="fas fa-download"></i>
        导出列表
      </button>
    </div>
  </div>

  <div class="progress-overview">
    <div class="overview-cards">
      <div class="overview-card">
        <div class="overview-icon"><i class="fas fa-certificate"></i></div>
        <div class="overview-content">
          <h3 class="overview-value">{{ certificates.length }}</h3>
          <p class="overview-label">已获得证书</p>
        </div>
      </div>

      <div class="overview-card">
        <div class="overview-icon"><i class="fas fa-award"></i></div>
        <div class="overview-content">
          <h3 class="overview-value">{{ certificateTopLevel }}</h3>
          <p class="overview-label">最高等级</p>
        </div>
      </div>

      <div class="overview-card">
        <div class="overview-icon"><i class="fas fa-tags"></i></div>
        <div class="overview-content">
          <h3 class="overview-value">{{ certificateSkillCount }}</h3>
          <p class="overview-label">技能标签数</p>
        </div>
      </div>

      <div class="overview-card">
        <div class="overview-icon"><i class="fas fa-calendar-check"></i></div>
        <div class="overview-content">
          <h3 class="overview-value">{{ certificateLatestDate }}</h3>
          <p class="overview-label">最近获证</p>
        </div>
      </div>
    </div>
  </div>

  <!-- 用一个大卡片包住整个证书区（关键） -->
  <div class="detail-section">
    <h3 class="detail-title">已获得证书</h3>

    <div class="cert-grid">
      <div v-for="c in certificates" :key="c.id" class="cert-card">
        <div class="cert-head">
          <div class="cert-icon"><i class="fas fa-certificate"></i></div>
          <div class="cert-info">
            <h4 class="cert-name">{{ c.name }}</h4>
            <p class="cert-org">{{ c.organization }}</p>
          </div>
          <span class="tag-pill">{{ c.level }}</span>
        </div>

        <div class="cert-meta">
          <span><i class="far fa-calendar"></i> {{ c.date }}</span>
          <span><i class="fas fa-id-badge"></i> {{ c.code }}</span>
        </div>

        <div class="cert-tags">
          <span class="skill-tag" v-for="t in c.tags" :key="t">{{ t }}</span>
        </div>

        <div class="cert-actions">
          <button class="btn btn-primary" @click.stop="fakeAction(`查看证书：${c.name}`)">查看</button>
          <button class="btn btn-outline" @click.stop="fakeAction(`下载证书：${c.name}`)">下载</button>
        </div>
      </div>
    </div>
  </div>
</section>


<!-- 实训帮助区域 -->
<section v-if="activeNav === 'help'" class="practice-help-section">
  <div class="section-header">
    <div>
      <h2 class="section-title">实训帮助</h2>
      <p class="section-description">FAQ、安装指南与常见错误处理，帮助你快速进入实训状态</p>
    </div>

    <div class="section-actions">
      <button class="btn btn-outline" @click="fakeAction('提交反馈')">
        <i class="fas fa-comment-dots"></i>
        提交反馈
      </button>
    </div>
  </div>

  <!-- 三列卡片布局（关键：每块都有框+内边距+间距） -->
  <div class="help-grid">
    <div class="detail-section">
      <h3 class="detail-title">常见问题（FAQ）</h3>
      <div class="faq-list">
        <div v-for="f in faqs" :key="f.id" class="faq-card" @click="toggleFaq(f.id)">
          <div class="faq-q">
            <span>{{ f.question }}</span>
            <i :class="['fas', openFaqId === f.id ? 'fa-chevron-up' : 'fa-chevron-down']"></i>
          </div>
          <div v-if="openFaqId === f.id" class="faq-a">{{ f.answer }}</div>
        </div>
      </div>
    </div>

    <div class="detail-section">
      <h3 class="detail-title">软件下载与安装指南</h3>
      <ol class="step-list">
        <li v-for="(s, idx) in installGuides" :key="s" class="step-item">
          <span class="step-num">{{ idx + 1 }}</span>
          <span class="step-text">{{ s }}</span>
        </li>
      </ol>
      <button class="btn btn-primary" style="margin-top:12px" @click="fakeAction('查看安装说明')">查看说明</button>
    </div>

    <div class="detail-section">
      <h3 class="detail-title">常见错误与解决</h3>
      <div class="error-list">
        <div v-for="e in commonErrors" :key="e.id" class="error-card">
          <div class="error-title"><i class="fas fa-bug"></i> {{ e.title }}</div>
          <div class="error-solution">{{ e.solution }}</div>
        </div>
      </div>
    </div>
  </div>
</section>



          </main>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import MobileMenu from '@/components/layout/MobileMenu.vue'

const router = useRouter()

// 响应式数据
const isMobileMenuOpen = ref(false)
const activeNav = ref('resources') // 'resources' 或 'progress' 或 'analytics'
const searchQuery = ref('')
const selectedCategory = ref('')
const timeFilter = ref('week')

// 学习进度数据
const learningProgress = ref(65)
const completedSoftware = ref(8)
const totalSoftware = ref(12)
const totalLearningTime = ref('48小时')
const completedProjects = ref(6)
const averageScore = ref(85)
const projectCompletionRate = ref(75)
const ongoingProjects = ref(3)
const notStartedProjects = ref(2)

// 侧边导航
const sideNav = ref([
  { id: 'resources', label: '实训资源', icon: 'fas fa-laptop-code', badge: null },
  { id: 'progress', label: '学习进度', icon: 'fas fa-chart-line', badge: 3 },
  { id: 'analytics', label: '学情分析', icon: 'fas fa-chart-pie', badge: null },
  { id: 'projects', label: '实训项目', icon: 'fas fa-project-diagram', badge: 5 },
  { id: 'certificates', label: '技能证书', icon: 'fas fa-certificate', badge: 2 },
  { id: 'help', label: '实训帮助', icon: 'fas fa-question-circle', badge: null }
])

// 实训软件数据
const softwareList = ref([
  {
    id: 1,
    name: 'RobotStudio',
    description: 'ABB工业机器人仿真与编程软件，支持虚拟调试和离线编程',
    category: '工业机器人',
    icon: 'fas fa-robot',
    users: 1560,
    duration: '24小时',
    progress: 75,
    features: ['离线编程', '虚拟调试', '路径规划', '碰撞检测'],
    isNew: false
  },
  {
    id: 2,
    name: 'Tecnomatix',
    description: '西门子数字孪生与制造过程仿真平台',
    category: '数字孪生',
    icon: 'fas fa-industry',
    users: 890,
    duration: '32小时',
    progress: 30,
    features: ['数字孪生', '过程仿真', '工厂布局', '物流分析'],
    isNew: true
  },
  {
    id: 3,
    name: 'PLC SIM',
    description: '西门子PLC仿真软件，支持梯形图和SCL语言编程',
    category: '自动化',
    icon: 'fas fa-cogs',
    users: 2345,
    duration: '20小时',
    progress: 90,
    features: ['梯形图编程', 'SCL语言', '仿真调试', '故障诊断'],
    isNew: false
  },
  {
    id: 4,
    name: 'Fanuc Roboguide',
    description: '发那科机器人仿真软件，支持机器人工作站建模和轨迹规划',
    category: '工业机器人',
    icon: 'fas fa-robot',
    users: 1230,
    duration: '28小时',
    progress: 50,
    features: ['工作站建模', '轨迹规划', '干涉检查', '程序验证'],
    isNew: false
  },
  {
    id: 5,
    name: 'Process Simulate',
    description: '制造过程仿真软件，支持人机工程学和物流仿真',
    category: '智能制造',
    icon: 'fas fa-microchip',
    users: 780,
    duration: '36小时',
    progress: 20,
    features: ['人机工程', '物流仿真', '工时分析', '产能优化'],
    isNew: true
  },
  {
    id: 6,
    name: 'Unity Industrial',
    description: '基于Unity的工业虚拟现实仿真平台',
    category: '虚拟调试',
    icon: 'fas fa-vr-cardboard',
    users: 560,
    duration: '40小时',
    progress: 10,
    features: ['VR仿真', '沉浸式培训', '交互操作', '虚拟装配'],
    isNew: true
  },
  {
    id: 7,
    name: 'TwinCAT',
    description: '倍福自动化软件，支持PLC和运动控制',
    category: '自动化',
    icon: 'fas fa-server',
    users: 1450,
    duration: '18小时',
    progress: 60,
    features: ['PLC控制', '运动控制', '实时系统', '远程诊断'],
    isNew: false
  },
  {
    id: 8,
    name: 'Visual Components',
    description: '3D制造仿真软件，支持工厂布局和物流仿真',
    category: '数字孪生',
    icon: 'fas fa-cube',
    users: 670,
    duration: '30小时',
    progress: 40,
    features: ['3D仿真', '工厂布局', '物流分析', '产能评估'],
    isNew: false
  }
])

// 热门软件
const popularSoftware = computed(() => {
  return [...softwareList.value]
    .sort((a, b) => b.users - a.users)
    .slice(0, 3)
})

// 软件进度列表
const softwareProgress = computed(() => {
  return softwareList.value.map(software => ({
    id: software.id,
    name: software.name,
    category: software.category,
    icon: software.icon,
    progress: software.progress
  })).sort((a, b) => b.progress - a.progress)
})

// 近期学习记录
const recentRecords = ref([
  {
    id: 1,
    title: 'RobotStudio基础操作',
    description: '完成机器人基本操作和轨迹规划练习',
    icon: 'fas fa-robot',
    time: '2024-03-20 14:30',
    duration: '2小时'
  },
  {
    id: 2,
    title: 'PLC编程实训',
    description: '完成自动化生产线PLC控制程序编写',
    icon: 'fas fa-cogs',
    time: '2024-03-19 10:15',
    duration: '3小时'
  },
  {
    id: 3,
    title: '数字孪生建模',
    description: '完成虚拟工厂基础建模练习',
    icon: 'fas fa-industry',
    time: '2024-03-18 16:45',
    duration: '2.5小时'
  },
  {
    id: 4,
    title: 'VR仿真体验',
    description: '虚拟现实环境下的设备操作训练',
    icon: 'fas fa-vr-cardboard',
    time: '2024-03-17 09:30',
    duration: '1.5小时'
  }
])

// 技能掌握情况
const skills = ref([
  { id: 1, name: '工业机器人编程', level: '熟练', progress: 75 },
  { id: 2, name: 'PLC编程', level: '熟练', progress: 80 },
  { id: 3, name: '数字孪生建模', level: '一般', progress: 50 },
  { id: 4, name: '虚拟调试', level: '入门', progress: 30 },
  { id: 5, name: '3D仿真', level: '一般', progress: 45 },
  { id: 6, name: '自动化控制', level: '熟练', progress: 70 }
])

// 学习建议
const suggestions = ref([
  {
    id: 1,
    title: '加强数字孪生技能',
    description: '建议完成Tecnomatix高级仿真模块的学习',
    icon: 'fas fa-lightbulb',
    tags: ['数字孪生', '高级技能']
  },
  {
    id: 2,
    title: '参与团队项目',
    description: '建议加入智能制造团队项目，提升协作能力',
    icon: 'fas fa-users',
    tags: ['团队协作', '项目实战']
  },
  {
    id: 3,
    title: '参加线上竞赛',
    description: '参加工业机器人编程竞赛，检验学习成果',
    icon: 'fas fa-trophy',
    tags: ['竞赛', '技能认证']
  }
])

// 计算属性 - 过滤软件
const filteredSoftware = computed(() => {
  let filtered = softwareList.value
  
  if (selectedCategory.value) {
    filtered = filtered.filter(software => software.category === selectedCategory.value)
  }
  
  if (searchQuery.value) {
    const query = searchQuery.value.toLowerCase()
    filtered = filtered.filter(software => 
      software.name.toLowerCase().includes(query) || 
      software.description.toLowerCase().includes(query)
    )
  }
  
  return filtered
})

// 方法
const goHome = () => {
  router.push('/')
}

const setActiveNav = (navId) => {
  activeNav.value = navId
}

const goToSoftware = (software) => {
  // 跳转到软件详情
  router.push(`/practice-center?softwareId=${software.id}`)
}

const goToSoftwareDetail = (software) => {
  // 跳转到软件详情页
  router.push(`/practice/${software.id}`)
}

const startPractice = (software) => {
  alert(`开始实训: ${software.name}`)
  // 实际应用中，这里会跳转到具体的实训页面
  // window.open(`/practice/${software.id}/start`, '_blank')
}

const continuePractice = (software) => {
  alert(`继续实训: ${software.name}`)
}

const filterSoftware = () => {
  // 过滤已在计算属性中处理
}

const viewSuggestion = (suggestion) => {
  alert(`查看建议: ${suggestion.title}`)
}

// 移动菜单方法
const openMobileMenu = () => {
  isMobileMenuOpen.value = true
  document.body.style.overflow = 'hidden'
}

const closeMobileMenu = () => {
  isMobileMenuOpen.value = false
  document.body.style.overflow = 'auto'
}

const handleNavClick = (item) => {
  if (item.id === 'practice') {
    // 如果已经是仿真实训页面，不做跳转
    if (router.currentRoute.value.path === '/practice-center') {
      return
    }
    router.push('/practice-center')
  } else {
    alert(`跳转到: ${item.label}`)
  }
}

// ========== 新增：实训项目 / 证书 / 帮助（深色UI版） ==========
const projectFilter = ref('all')

// 实训项目（写死数据）
const practiceProjects = ref([
  {
    id: 1,
    title: '工业机器人装配线仿真',
    description: '完成装配线建模、机器人轨迹规划与虚拟调试',
    duration: '12小时',
    tasks: 6,
    progress: 70,
    level: '中级',
    category: '工业机器人',
    difficulty: 3,
    status: 'ongoing'
  },
  {
    id: 2,
    title: '自动化生产线PLC控制',
    description: '编写PLC逻辑并完成生产线联动调试与故障排查',
    duration: '10小时',
    tasks: 5,
    progress: 40,
    level: '初级',
    category: '自动化',
    difficulty: 2,
    status: 'ongoing'
  },
  {
    id: 3,
    title: '数字孪生工厂建模与分析',
    description: '构建虚拟工厂布局，进行物流与产能评估分析',
    duration: '15小时',
    tasks: 8,
    progress: 0,
    level: '高级',
    category: '数字孪生',
    difficulty: 4,
    status: 'todo'
  },
  {
    id: 4,
    title: '虚拟调试与安全联锁验证',
    description: '仿真环境下验证互锁逻辑、急停策略与安全流程',
    duration: '8小时',
    tasks: 4,
    progress: 100,
    level: '中级',
    category: '虚拟调试',
    difficulty: 3,
    status: 'done'
  }
])

const filteredProjects = computed(() => {
  if (projectFilter.value === 'all') return practiceProjects.value
  if (projectFilter.value === 'ongoing') return practiceProjects.value.filter(p => p.status === 'ongoing')
  if (projectFilter.value === 'done') return practiceProjects.value.filter(p => p.status === 'done')
  if (projectFilter.value === 'todo') return practiceProjects.value.filter(p => p.status === 'todo')
  return practiceProjects.value
})

const projectStats = computed(() => {
  const total = practiceProjects.value.length
  const ongoing = practiceProjects.value.filter(p => p.status === 'ongoing').length
  const done = practiceProjects.value.filter(p => p.status === 'done').length
  const todo = practiceProjects.value.filter(p => p.status === 'todo').length
  return { total, ongoing, done, todo }
})

const statusText = (s) => {
  if (s === 'ongoing') return '进行中'
  if (s === 'done') return '已完成'
  return '未开始'
}
const statusPillClass = (s) => {
  if (s === 'ongoing') return 'tag-ongoing'
  if (s === 'done') return 'tag-done'
  return 'tag-todo'
}


// 已获得证书（写死数据）
const certificates = ref([
  {
    id: 1,
    name: '工业机器人基础操作证书',
    organization: '仿真实训平台',
    date: '2024-03-10',
    level: '初级',
    code: 'CERT-RB-20240310-018',
    tags: ['机器人编程', '轨迹规划', '碰撞检测']
  },
  {
    id: 2,
    name: 'PLC 自动化控制能力认证',
    organization: '仿真实训平台',
    date: '2024-03-18',
    level: '中级',
    code: 'CERT-PLC-20240318-022',
    tags: ['梯形图', '故障诊断', '联动控制']
  }
])

const certificateTopLevel = computed(() => {
  const levels = certificates.value.map(c => c.level)
  if (levels.includes('高级')) return '高级'
  if (levels.includes('中级')) return '中级'
  return '初级'
})

const certificateSkillCount = computed(() => {
  const set = new Set()
  certificates.value.forEach(c => c.tags.forEach(t => set.add(t)))
  return set.size
})

const certificateLatestDate = computed(() => {
  if (!certificates.value.length) return '-'
  const sorted = [...certificates.value].sort((a, b) => (a.date < b.date ? 1 : -1))
  return sorted[0].date
})

// 帮助：FAQ / 安装指南 / 常见错误（写死）
const openFaqId = ref(null)
const toggleFaq = (id) => {
  openFaqId.value = openFaqId.value === id ? null : id
}

const faqs = ref([
  { id: 1, question: '实训软件无法启动怎么办？', answer: '检查显卡驱动与运行库是否齐全，尝试“管理员身份运行”，并关闭占用资源的软件后重试。' },
  { id: 2, question: '实训进度为什么没保存？', answer: '建议通过页面按钮正常退出；避免直接关闭浏览器或强制刷新。' },
  { id: 3, question: '仿真画面卡顿怎么处理？', answer: '降低渲染质量/分辨率，更新显卡驱动，关闭后台录屏与高负载程序。' }
])

const installGuides = ref([
  '下载对应实训软件安装包（建议保存到非系统盘）',
  '安装前关闭杀毒/管家类软件的实时防护（安装完可再打开）',
  '按向导完成安装，路径尽量避免中文与空格',
  '安装完成后重启计算机，首次运行使用管理员权限',
  '进入平台后在“实训资源”中选择软件开始实训'
])

const commonErrors = ref([
  { id: 1, title: '提示缺少运行库/无法找到 dll', solution: '安装 VC++ 运行库（x64/x86），重启后再运行。' },
  { id: 2, title: '启动即闪退或黑屏', solution: '更新显卡驱动，降低画质设置；检查是否为集显模式。' },
  { id: 3, title: '仿真连接失败/端口占用', solution: '关闭占用端口的软件或更换端口配置后重试。' }
])

// 统一的假动作（不接接口）
const fakeAction = (msg) => {
  alert(msg)
}


onMounted(() => {
  // 初始化代码
})
</script>

<style scoped>
/* 仿真实训页面样式 */
.practice-center {
  min-height: 100vh;
}

/* 面包屑导航 */
.breadcrumb {
  background-color: #f8fafc;
  border-bottom: 1px solid #e2e8f0;
  padding: 16px 0;
}

.breadcrumb-nav {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 14px;
}

.breadcrumb-nav a {
  color: #64748b;
  text-decoration: none;
  transition: color 0.2s;
}

.breadcrumb-nav a:hover {
  color: #3b82f6;
}

.breadcrumb-nav i {
  font-size: 12px;
  color: #94a3b8;
}

.breadcrumb-nav .current {
  color: #1e293b;
  font-weight: 500;
}

/* 主容器 */
.container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 24px;
  width: 100%;
}

/* 实训布局 */
.practice-layout {
  display: grid;
  grid-template-columns: 280px 1fr;
  gap: 30px;
  padding: 30px 0 60px;
}

/* 侧边栏样式 */
.practice-sidebar {
  position: sticky;
  top: 100px;
  height: fit-content;
}

.sidebar-header {
  padding: 0 0 16px;
  border-bottom: 1px solid #e2e8f0;
  margin-bottom: 20px;
}

.sidebar-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
}

.sidebar-nav {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 30px;
}

.nav-link {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px 16px;
  border-radius: 8px;
  color: #475569;
  text-decoration: none;
  font-weight: 500;
  transition: all 0.2s;
  position: relative;
}

.nav-link:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
}

.nav-link.active {
  background-color: #eff6ff;
  color: #3b82f6;
  font-weight: 600;
}

.nav-link.active::before {
  content: '';
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 4px;
  height: 20px;
  background-color: #3b82f6;
  border-radius: 0 2px 2px 0;
}

.nav-icon {
  font-size: 16px;
  width: 20px;
  text-align: center;
}

.nav-text {
  flex: 1;
}

.nav-badge {
  background-color: #ef4444;
  color: white;
  font-size: 11px;
  font-weight: 600;
  min-width: 20px;
  height: 20px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 6px;
}

/* 学习进度 */
.learning-progress {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 30px;
  border: 1px solid #e2e8f0;
}

.progress-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 12px 0;
}

.progress-bar {
  height: 8px;
  background-color: #e2e8f0;
  border-radius: 4px;
  overflow: hidden;
  margin-bottom: 12px;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #3b82f6, #8b5cf6);
  border-radius: 4px;
  transition: width 0.3s;
}

.progress-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.progress-percent {
  font-size: 18px;
  font-weight: 700;
  color: #3b82f6;
}

.progress-text {
  font-size: 14px;
  color: #64748b;
}

/* 热门软件 */
.popular-software {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e2e8f0;
}

.software-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 16px 0;
}

.software-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.software-item {
  display: flex;
  gap: 12px;
  cursor: pointer;
  transition: transform 0.2s;
}

.software-item:hover {
  transform: translateX(4px);
}

.software-icon {
  width: 40px;
  height: 40px;
  background: linear-gradient(135deg, #10b981, #34d399);
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 18px;
  flex-shrink: 0;
}

.software-info {
  flex: 1;
}

.software-name {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 6px 0;
  line-height: 1.3;
}

.software-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.software-users {
  font-size: 12px;
  color: #64748b;
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 主要内容区域 */
.practice-main {
  background-color: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

/* 实训资源区域 */
.software-resources-section {
  padding: 30px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.section-title {
  font-size: 24px;
  font-weight: 700;
  color: #1e293b;
  margin: 0;
}

.section-description {
  font-size: 16px;
  color: #64748b;
  margin: 8px 0 0 0;
}

.section-actions {
  display: flex;
  align-items: center;
  gap: 16px;
}

.search-box {
  position: relative;
  display: flex;
  align-items: center;
}

.search-box i {
  position: absolute;
  left: 12px;
  color: #94a3b8;
}

.search-box input {
  padding: 10px 12px 10px 36px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  width: 250px;
  font-size: 14px;
  transition: all 0.2s;
}

.search-box input:focus {
  outline: none;
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.filter-select {
  padding: 10px 16px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background-color: white;
  color: #475569;
  font-size: 14px;
  outline: none;
  transition: all 0.2s;
  min-width: 150px;
}

.filter-select:focus {
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

/* 软件网格 */
.software-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 24px;
}

.software-card {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  overflow: hidden;
  transition: all 0.3s;
}

.software-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
  border-color: #3b82f6;
}

.software-card-header {
  background: linear-gradient(135deg, #f8fafc, #e2e8f0);
  padding: 20px;
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.software-icon-wrapper {
  width: 60px;
  height: 60px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 24px;
}

.software-badges {
  display: flex;
  gap: 8px;
}

.category-badge {
  background-color: #e2e8f0;
  color: #475569;
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 11px;
  font-weight: 600;
}

.new-badge {
  background-color: #ef4444;
  color: white;
  padding: 4px 8px;
  border-radius: 12px;
  font-size: 11px;
  font-weight: 600;
}

.software-card-body {
  padding: 20px;
}

.software-name {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 12px 0;
}

.software-description {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin-bottom: 16px;
}

.software-features {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.feature {
  background-color: #f1f5f9;
  color: #475569;
  padding: 4px 8px;
  border-radius: 6px;
  font-size: 12px;
}

.software-card-footer {
  padding: 20px;
  border-top: 1px solid #e2e8f0;
}

.software-stats {
  display: flex;
  justify-content: space-between;
  margin-bottom: 12px;
  font-size: 13px;
  color: #64748b;
}

.stat {
  display: flex;
  align-items: center;
  gap: 4px;
}

.software-progress {
  margin-bottom: 16px;
}

.software-progress .progress-bar {
  height: 6px;
  margin-bottom: 8px;
}

.software-progress .progress-text {
  font-size: 12px;
  font-weight: 600;
  color: #3b82f6;
}

.btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 10px 20px;
  border-radius: 8px;
  font-weight: 500;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
  border: none;
  outline: none;
  width: 100%;
}

.btn-primary {
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  color: white;
}

.btn-primary:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(59, 130, 246, 0.3);
}

.btn-outline {
  background-color: white;
  color: #475569;
  border: 1px solid #e2e8f0;
}

.btn-outline:hover {
  background-color: #f8fafc;
  border-color: #3b82f6;
  color: #3b82f6;
  transform: translateY(-2px);
}

.btn-sm {
  padding: 6px 12px;
  font-size: 12px;
}

/* 学习进度区域 */
.learning-progress-section {
  padding: 30px;
}

.progress-overview {
  margin-bottom: 40px;
}

.overview-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
}

.overview-card {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 24px;
  border: 1px solid #e2e8f0;
  display: flex;
  align-items: center;
  gap: 16px;
}

.overview-icon {
  width: 50px;
  height: 50px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 20px;
}

.overview-content {
  flex: 1;
}

.overview-value {
  font-size: 28px;
  font-weight: 700;
  color: #1e293b;
  margin: 0;
}

.overview-label {
  font-size: 14px;
  color: #64748b;
  margin: 4px 0 0 0;
}

/* 进度详情 */
.progress-details {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 30px;
}

.detail-section {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 24px;
  border: 1px solid #e2e8f0;
}

.detail-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 20px 0;
}

.software-progress-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.software-progress-item {
  display: flex;
  align-items: center;
  gap: 16px;
}

.software-info {
  flex: 1;
  display: flex;
  align-items: center;
  gap: 12px;
}

.software-icon-small {
  width: 36px;
  height: 36px;
  background: linear-gradient(135deg, #10b981, #34d399);
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 16px;
}

.software-details h4 {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
}

.software-details p {
  font-size: 12px;
  color: #64748b;
  margin: 4px 0 0 0;
}

.progress-container {
  flex: 1;
  display: flex;
  align-items: center;
  gap: 12px;
}

.progress-container .progress-bar {
  flex: 1;
  height: 6px;
}

.progress-container .progress-percent {
  font-size: 14px;
  font-weight: 600;
  color: #3b82f6;
  min-width: 40px;
  text-align: right;
}

/* 学习记录 */
.learning-records {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.record-item {
  display: flex;
  gap: 16px;
  padding: 16px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background-color: white;
  transition: transform 0.2s;
}

.record-item:hover {
  transform: translateY(-2px);
}

.record-icon {
  width: 40px;
  height: 40px;
  background: linear-gradient(135deg, #8b5cf6, #a78bfa);
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 18px;
  flex-shrink: 0;
}

.record-content {
  flex: 1;
}

.record-content h4 {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 8px 0;
}

.record-content p {
  font-size: 13px;
  color: #64748b;
  margin: 0 0 8px 0;
  line-height: 1.4;
}

.record-meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #64748b;
}

.record-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 学情分析区域 */
.learning-analytics-section {
  padding: 30px;
}

.analytics-content {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.analytics-row {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
}

.analytics-card {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 24px;
  border: 1px solid #e2e8f0;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.card-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
}

.chart-container {
  height: 200px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.chart-placeholder {
  text-align: center;
  color: #94a3b8;
}

.chart-placeholder i {
  font-size: 48px;
  margin-bottom: 12px;
}

/* 技能列表 */
.skills-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.skill-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.skill-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.skill-name {
  font-size: 14px;
  font-weight: 500;
  color: #475569;
}

.skill-level {
  font-size: 12px;
  font-weight: 600;
  color: #3b82f6;
  background-color: #eff6ff;
  padding: 2px 8px;
  border-radius: 12px;
}

.skill-progress .progress-bar {
  height: 6px;
}

/* 建议列表 */
.suggestions-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.suggestion-item {
  display: flex;
  align-items: flex-start;
  gap: 16px;
  padding: 16px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background-color: white;
}

.suggestion-icon {
  width: 36px;
  height: 36px;
  background: linear-gradient(135deg, #f59e0b, #fbbf24);
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 16px;
  flex-shrink: 0;
}

.suggestion-content {
  flex: 1;
}

.suggestion-content h4 {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 8px 0;
}

.suggestion-content p {
  font-size: 13px;
  color: #64748b;
  margin: 0 0 8px 0;
  line-height: 1.4;
}

.suggestion-tags {
  display: flex;
  gap: 8px;
}

.tag {
  font-size: 11px;
  color: #3b82f6;
  background-color: #eff6ff;
  padding: 2px 8px;
  border-radius: 12px;
}

/* 项目完成率 */
.project-completion {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 200px;
}

.completion-chart {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 20px;
}

.circular-chart {
  width: 120px;
  height: 120px;
}

.circular-progress {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  background: conic-gradient(#3b82f6 calc(var(--progress) * 3.6deg), #e2e8f0 0deg);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}

.inner-circle {
  width: 80px;
  height: 80px;
  background-color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.percentage {
  font-size: 24px;
  font-weight: 700;
  color: #1e293b;
}

.completion-stats {
  display: flex;
  gap: 20px;
}

.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.stat-label {
  font-size: 12px;
  color: #64748b;
  margin-bottom: 4px;
}

.stat-value {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .practice-layout {
    grid-template-columns: 240px 1fr;
    gap: 24px;
  }
  
  .software-grid {
    grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  }
  
  .progress-details {
    grid-template-columns: 1fr;
  }
  
  .analytics-row {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 992px) {
  .practice-layout {
    grid-template-columns: 1fr;
  }
  
  .practice-sidebar {
    position: static;
  }
  
  .section-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }
  
  .section-actions {
    width: 100%;
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-box input {
    width: 100%;
  }
  
  .filter-select {
    width: 100%;
  }
  
  .software-grid {
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  }
  
  .overview-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .practice-layout {
    padding: 20px 0 40px;
  }
  
  .software-resources-section,
  .learning-progress-section,
  .learning-analytics-section {
    padding: 20px;
  }
  
  .section-title {
    font-size: 20px;
  }
  
  .software-grid {
    grid-template-columns: 1fr;
  }
  
  .overview-cards {
    grid-template-columns: 1fr;
  }
  
  .software-progress-item {
    flex-direction: column;
    align-items: stretch;
    gap: 12px;
  }
  
  .progress-container {
    flex-direction: row;
  }
}

@media (max-width: 576px) {
  .container {
    padding: 0 16px;
  }
  
  .section-header {
    gap: 12px;
  }
  
  .analytics-card {
    padding: 16px;
  }
  
  .card-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
  
  .time-filter {
    width: 100%;
  }
  
  .time-filter .filter-select {
    width: 100%;
  }
}

/* 让三个新模块的内部结构更像“学习进度”那页：有卡片、有间距、不贴边 */
.practice-projects-section,
.practice-certificates-section,
.practice-help-section {
  padding: 30px;
}

/* 实训项目：列表卡片 */
.project-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.project-item {
  background-color: white;
  border: 1px solid #e2e8f0;
  border-radius: 10px;
  padding: 16px;
  display: grid;
  grid-template-columns: 1fr 220px;
  gap: 16px;
}

.project-title-row {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  align-items: flex-start;
}

.project-name {
  margin: 0;
  font-size: 15px;
  font-weight: 700;
  color: #1e293b;
}

.project-desc {
  margin: 8px 0 10px;
  font-size: 13px;
  color: #64748b;
  line-height: 1.5;
}

.project-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 14px;
  font-size: 12px;
  color: #64748b;
  margin-bottom: 10px;
}

.project-progress-row {
  display: flex;
  align-items: center;
  gap: 12px;
}

/* tags（复用你已有 tag 风格的感觉） */
.project-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  justify-content: flex-end;
}

.tag-pill {
  font-size: 11px;
  font-weight: 600;
  padding: 2px 10px;
  border-radius: 999px;
  background-color: #eff6ff;
  color: #3b82f6;
  border: 1px solid #dbeafe;
}

.tag-muted {
  background-color: #f1f5f9;
  color: #475569;
  border-color: #e2e8f0;
}

.tag-done { background-color: #ecfdf5; color: #10b981; border-color: #d1fae5; }
.tag-ongoing { background-color: #eff6ff; color: #3b82f6; border-color: #dbeafe; }
.tag-todo { background-color: #f8fafc; color: #64748b; border-color: #e2e8f0; }

.project-right {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

/* 证书：大卡片里再排小卡片 */
.cert-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 16px;
}

.cert-card {
  background-color: white;
  border: 1px solid #e2e8f0;
  border-radius: 10px;
  padding: 16px;
}

.cert-head {
  display: flex;
  align-items: center;
  gap: 12px;
}

.cert-icon {
  width: 42px;
  height: 42px;
  border-radius: 10px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.cert-info { flex: 1; }
.cert-name { margin: 0; font-size: 14px; font-weight: 700; color: #1e293b; }
.cert-org { margin: 6px 0 0; font-size: 12px; color: #64748b; }

.cert-meta {
  display: flex;
  justify-content: space-between;
  margin-top: 12px;
  font-size: 12px;
  color: #64748b;
}

.cert-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-top: 12px;
}

.skill-tag {
  font-size: 11px;
  padding: 2px 10px;
  border-radius: 999px;
  background-color: #f1f5f9;
  color: #475569;
}

.cert-actions {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
  margin-top: 14px;
}

/* 帮助：三列卡片布局 + 每个小条目也有框 */
.help-grid {
  display: grid;
  grid-template-columns: 1.2fr 1fr 1fr;
  gap: 20px;
}

.faq-card {
  background-color: white;
  border: 1px solid #e2e8f0;
  border-radius: 10px;
  padding: 12px 14px;
  margin-bottom: 10px;
  cursor: pointer;
}

.faq-q {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  color: #1e293b;
  font-weight: 600;
}

.faq-a {
  margin-top: 10px;
  font-size: 13px;
  color: #64748b;
  line-height: 1.6;
}

.step-list { list-style: none; padding: 0; margin: 0; }
.step-item {
  display: flex;
  gap: 10px;
  padding: 10px 0;
  border-bottom: 1px dashed #e2e8f0;
}

.step-num {
  width: 24px;
  height: 24px;
  border-radius: 8px;
  background-color: #eff6ff;
  color: #3b82f6;
  font-weight: 700;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.step-text { font-size: 13px; color: #475569; line-height: 1.5; }

.error-card {
  background-color: white;
  border: 1px solid #fee2e2;
  border-radius: 10px;
  padding: 12px 14px;
  margin-bottom: 10px;
}

.error-title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-weight: 700;
  color: #991b1b;
}

.error-solution {
  margin-top: 8px;
  font-size: 13px;
  color: #64748b;
  line-height: 1.6;
}

/* 响应式 */
@media (max-width: 1200px) {
  .help-grid { grid-template-columns: 1fr; }
  .project-item { grid-template-columns: 1fr; }
  .cert-actions { grid-template-columns: 1fr; }
}

</style>