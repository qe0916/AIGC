/*
npm install
npm run dev
*/
<template>
  <div class="course-detail-page">
    <!-- 课程头部区域 -->
    <div class="course-header">
      <CourseBasicInfo v-bind="{ course }" />
    </div>

    <!-- 主内容区域 -->
    <div class="course-main-content">
      <!-- 左侧主要内容 - 固定导航 -->
      <div class="course-left-panel">
        <!-- 导航标签页 - 固定定位 -->
        <div class="course-tabs fixed-tabs">
          <div
            v-for="tab in tabList"
            :key="tab.name"
            class="tab-item"
            :class="{ active: activeTab === tab.name }"
            @click="handleTabClick(tab.name)"
          >
            {{ tab.label }}
          </div>
        </div>

        <!-- 左侧内容区域 -->
        <div class="tab-content">
          <div v-if="activeTab === 'introduction'">
            <h2>课程介绍</h2>
          </div>
          <div v-if="activeTab === 'teachers'">
            <h2>教学团队</h2>
          </div>
          <div v-if="activeTab === 'content'">
            <h2>课程内容</h2>
          </div>
          <div v-if="activeTab === 'knowledge-graph'">
            <h2>课程图谱</h2>
          </div>
          <div v-if="activeTab === 'resources'">
            <h2>课程资源</h2>
          </div>
          <div v-if="activeTab === 'assignments'">
            <h2>作业考试</h2>
          </div>
          <div v-if="activeTab === 'interaction'">
            <h2>教学互动</h2>
          </div>
          <div v-if="activeTab === 'statistics'">
            <h2>数据统计</h2>
          </div>
        </div>
      </div>

      <!-- 右侧侧边栏 -->
      <div class="course-right-sidebar" ref="sidebarRef">
        <!-- 课程入口按钮 -->
        <CourseEntryButton v-bind="{}" />

        <!-- 各区域内容 - 可展开 -->
        <div id="introduction" class="content-section">
          <h3 class="section-title">课程介绍</h3>
          <div class="section-content">
            <CourseIntroduction v-bind="{ sections }" />
          </div>
        </div>

        <div id="teachers" class="content-section">
          <h3 class="section-title">教学团队</h3>
          <div class="section-content">
            <TeachingTeam v-bind="{ teachers }" />
          </div>
        </div>

        <div id="content" class="content-section">
          <h3 class="section-title">课程内容</h3>
          <div class="section-content">
            <CourseContent v-bind="{ learningProgress, chapters, getStatusClass, getStatusText }" />
          </div>
        </div>

        <div id="knowledge-graph" class="content-section">
          <h3 class="section-title">课程图谱</h3>
          <div class="section-content">
            <CourseKnowledgeGraph v-bind="{ activeTab }" />
          </div>
        </div>

        <div id="resources" class="content-section">
          <h3 class="section-title">课程资源</h3>
          <div class="section-content">
            <CourseResources v-bind="{ resources }" />
          </div>
        </div>

        <div id="assignments" class="content-section">
          <h3 class="section-title">作业考试</h3>
          <div class="section-content">
            <AssignmentsExams v-bind="{ activeTab, tasks }" />
          </div>
        </div>

        <div id="interaction" class="content-section">
          <h3 class="section-title">教学互动</h3>
          <div class="section-content">
            <TeachingInteraction v-bind="{ teacherTasks, questions }" />
          </div>
        </div>

        <div id="statistics" class="content-section">
          <h3 class="section-title">数据统计</h3>
          <div class="section-content">
            <CourseStatistics v-bind="{ activeTab, basicData }" />
          </div>
        </div>

        <!-- 相关推荐 -->
        <RelatedCourses v-bind="{ relatedCourses }" />

        <!-- 学习进度 -->
        <LearningProgress v-bind="{
          overallProgress,
          completedChapters,
          totalChapters,
          completedLessons,
          totalLessons,
          learningTime,
          lastStudyTime
        }" />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, nextTick, watch } from 'vue'
import type { Chapter, Course, Question, Resource, Section, Task, Teacher } from '@/types'

// 组件导入（保持不变）
import CourseBasicInfo from '@/components/CourseBasicInfo.vue'
import CourseIntroduction from '@/components/CourseIntroduction.vue'
import TeachingTeam from '@/components/TeachingTeam.vue'
import CourseContent from '@/components/CourseContent.vue'
import CourseKnowledgeGraph from '@/components/CourseKnowledgeGraph.vue'
import CourseResources from '@/components/CourseResources.vue'
import AssignmentsExams from '@/components/AssignmentsExams.vue'
import TeachingInteraction from '@/components/TeachingInteraction.vue'
import CourseStatistics from '@/components/CourseStatistics.vue'
import RelatedCourses from '@/components/RelatedCourses.vue'
import CourseEntryButton from '@/components/CourseEntryButton.vue'
import LearningProgress from '@/components/LearningProgress.vue'

// 标签列表（保持不变）
const tabList = ref([
  { label: '课程介绍', name: 'introduction' },
  { label: '教学团队', name: 'teachers' },
  { label: '课程内容', name: 'content' },
  { label: '课程图谱', name: 'knowledge-graph' },
  { label: '课程资源', name: 'resources' },
  { label: '作业考试', name: 'assignments' },
  { label: '教学互动', name: 'interaction' },
  { label: '数据统计', name: 'statistics' }
])

const activeTab = ref('introduction')
const sidebarRef = ref<HTMLElement | null>(null)

// 模拟数据（保持不变）
const course = ref({
  id: 0,
  title: 'unknown',
  cover: '/src/assets/logo.svg',
  category: 'unknown',
  instructor: 'unknown',
  semester: 'unknown',
  credits: 'unknown',
  hours: 0,
  likes: 0,
  collections: 0,
  views: 0,
  enrollments: 0,
  interactions: 0,
  objectives: 0,
  questions: 0,
  knowledgePoints: 0,
  resources: 0,
  rating: 0
})

const basicData = ref({
  startTime: 'unknown',
  duration: 'unknown'
})

const sections = ref<Section[]>([])
const teachers = ref<Teacher[]>([])
const chapters = ref<Chapter[]>([])
const resources = ref<Resource[]>([])
const tasks = ref<Task[]>([])
const teacherTasks = ref<Task[]>([])
const questions = ref<Question[]>([])
const relatedCourses = ref<Course[]>([])

const learningProgress = ref(0)
const overallProgress = ref(0)
const completedChapters = ref(0)
const totalChapters = ref(0)
const completedLessons = ref(0)
const totalLessons = ref(0)
const learningTime = ref(0)
const lastStudyTime = ref(0)

function getStatusClass(status: string): string {
  return status
}

function getStatusText(status: string): string {
  return status
}

// 处理标签点击（保持不变）
const handleTabClick = (tabName: string) => {
  activeTab.value = tabName
  scrollToSection(tabName)
}

// 【核心修复】滚动到指定区域 - 计算相对于滚动容器的偏移
const scrollToSection = (sectionId: string) => {
  nextTick(() => {
    if (!sidebarRef.value) return

    const section = document.getElementById(sectionId)
    if (!section) return

    // 计算元素相对于滚动容器的偏移（关键修复）
    const containerRect = sidebarRef.value.getBoundingClientRect()
    const sectionRect = section.getBoundingClientRect()
    // 目标滚动位置 = 元素相对容器的top + 容器已滚动的距离 - 容器内边距（如果有）
    const targetTop = sectionRect.top - containerRect.top + sidebarRef.value.scrollTop

    // 平滑滚动到目标位置（精准定位到顶部）
    sidebarRef.value.scrollTo({
      top: targetTop,
      behavior: 'smooth'
    })

    highlightActiveSection(sectionId)
  })
}

// 高亮当前区域（保持不变）
const highlightActiveSection = (sectionId: string) => {
  document.querySelectorAll('.content-section').forEach(el => {
    el.classList.remove('active')
  })
  const activeSection = document.getElementById(sectionId)
  if (activeSection) {
    activeSection.classList.add('active')
  }
}

// 【优化】滚动监听 - 调整判定阈值，精准匹配
const handleScroll = () => {
  if (!sidebarRef.value) return

  const scrollTop = sidebarRef.value.scrollTop
  const sections = document.querySelectorAll('.content-section')

  sections.forEach(section => {
    const element = section as HTMLElement
    const id = element.id
    const containerRect = sidebarRef.value.getBoundingClientRect()
    const sectionRect = element.getBoundingClientRect()
    // 计算元素相对于容器的top（无偏移）
    const relativeTop = sectionRect.top - containerRect.top

    // 判定条件：元素顶部进入容器可视区域（0~元素高度）
    if (relativeTop <= 10 && relativeTop > -sectionRect.height + 10) {
      activeTab.value = id
      highlightActiveSection(id)
    }
  })
}

// 监听activeTab变化（保持不变）
watch(activeTab, (newVal) => {
  highlightActiveSection(newVal)
})

// 【修复】挂载时延迟执行，确保DOM完全渲染
onMounted(() => {
  nextTick(() => {
    if (sidebarRef.value) {
      sidebarRef.value.removeEventListener('scroll', handleScroll)
      sidebarRef.value.addEventListener('scroll', handleScroll)
    }
    // 初始滚动到默认区域
    scrollToSection(activeTab.value)
  })
})
</script>


<style scoped>
.course-detail-page {
  min-height: 100vh;
  background-color: #f5f7fa;
}

.course-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 24px;
  margin-bottom: 20px;
}

.course-main-content {
  display: flex;
  max-width: 1200px;
  margin: 0 auto;
  gap: 20px;
  padding: 0 20px;
}

/* 左侧面板样式优化 */
.course-left-panel {
  flex: 0 0 260px; /* 固定宽度，确保导航完整显示 */
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  max-height: calc(100vh - 120px);
  overflow-y: auto;
  position: sticky; /* 整个左侧面板固定 */
  top: 20px;
  align-self: flex-start;
}

/* 自定义固定导航样式 - 确保所有标题显示 */
.fixed-tabs {
  width: 1200px;
  margin-bottom: 20px;
}

.tab-item {
  display: block; /* 块级显示，确保每个标题占一行 */
  width: 100%;
  padding: 12px 15px;
  margin-bottom: 5px;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.2s ease;
  color: #333;
  font-size: 14px;
  border-bottom: 2px solid transparent;
  box-sizing: border-box;
}

/* 激活状态样式 */
.tab-item.active {
  background-color: #e8f4ff;
  color: #409eff;
  border-bottom: 2px solid #409eff;
  font-weight: 500;
}

/* 悬停效果 */
.tab-item:hover:not(.active) {
  background-color: #f5f7fa;
  color: #409eff;
}

.tab-content {
  padding-top: 20px;
}

/* 右侧侧边栏样式 */
.course-right-sidebar {
  flex: 1;
  min-width: 0;
  max-width: 880px;
  display: flex;
  flex-direction: column;
  /* gap: 20px; 移除gap */
  max-height: calc(100vh - 120px);
  overflow-y: auto;
  padding-bottom: 20px;
}

/* 右侧内容区域样式 */
.content-section {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
  margin-bottom: 20px; /* 替代gap */
}

/* 激活状态的右侧区域 */
.content-section.active {
  border: 1px solid #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.1);
}

.section-title {
  margin: 0 0 15px 0;
  padding-bottom: 10px;
  border-bottom: 2px solid #eee;
  cursor: pointer;
  transition: all 0.2s;
  font-size: 16px;
  font-weight: 600;
}

/* 激活状态的标题样式 */
.content-section:last-of-type {
  margin-bottom: 0;
}

.section-content {
  overflow: hidden;
  transition: max-height 0.3s ease;
  max-height: none; /* 确保内容完整显示 */
}

/* 滚动条美化 */
:deep(.course-right-sidebar::-webkit-scrollbar),
:deep(.course-left-panel::-webkit-scrollbar) {
  width: 6px;
}

:deep(.course-right-sidebar::-webkit-scrollbar-thumb),
:deep(.course-left-panel::-webkit-scrollbar-thumb) {
  background-color: #ddd;
  border-radius: 3px;
}

:deep(.course-right-sidebar::-webkit-scrollbar-thumb:hover),
:deep(.course-left-panel::-webkit-scrollbar-thumb:hover) {
  background-color: #409eff;
}

/* 相关推荐和学习进度也加margin-bottom */
:deep(.content-section + .related-courses),
:deep(.content-section + .learning-progress) {
  margin-top: 20px;
}
</style>
