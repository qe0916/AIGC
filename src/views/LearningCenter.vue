<!-- src/views/LearningCenter.vue -->
<template>
  <div class="learning-center">
    <!-- 移动端菜单 -->
    <MobileMenu 
      :is-open="isMobileMenuOpen" 
      @close="closeMobileMenu"
      @nav-click="handleNavClick"
    />
    
    <!-- 页面内容 -->
    <div class="learning-container">
      <!-- 顶部面包屑导航 -->
      <div class="breadcrumb">
        <div class="container">
          <nav class="breadcrumb-nav">
            <a href="#" @click.prevent="goHome">首页</a>
            <i class="fas fa-chevron-right"></i>
            <span class="current">我的学习</span>
          </nav>
        </div>
      </div>
      
      <!-- 主体内容 -->
      <div class="container">
        <div class="learning-layout">
          <!-- 左侧导航 -->
          <aside class="learning-sidebar">
            <div class="sidebar-header">
              <h3 class="sidebar-title">学习中心</h3>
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
            
            <!-- 学习统计 -->
            <div class="learning-stats">
              <h4 class="stats-title">学习统计</h4>
              <div class="stats-grid">
                <div class="stat-item">
                  <div class="stat-icon">
                    <i class="fas fa-book-open"></i>
                  </div>
                  <div class="stat-content">
                    <div class="stat-value">{{ completedCourses }}</div>
                    <div class="stat-label">已完成课程</div>
                  </div>
                </div>
                <div class="stat-item">
                  <div class="stat-icon">
                    <i class="fas fa-clock"></i>
                  </div>
                  <div class="stat-content">
                    <div class="stat-value">{{ totalLearningTime }}</div>
                    <div class="stat-label">学习时长</div>
                  </div>
                </div>
                <div class="stat-item">
                  <div class="stat-icon">
                    <i class="fas fa-check-circle"></i>
                  </div>
                  <div class="stat-content">
                    <div class="stat-value">{{ assignmentCompletionRate }}%</div>
                    <div class="stat-label">作业完成率</div>
                  </div>
                </div>
                <div class="stat-item">
                  <div class="stat-icon">
                    <i class="fas fa-star"></i>
                  </div>
                  <div class="stat-content">
                    <div class="stat-value">{{ averageScore }}</div>
                    <div class="stat-label">平均成绩</div>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 正在进行的学习 -->
            <div class="ongoing-learning">
              <h4 class="ongoing-title">正在进行</h4>
              <div class="ongoing-list">
                <div 
                  v-for="course in ongoingCourses" 
                  :key="course.id"
                  class="ongoing-item"
                  @click="goToCourse(course)"
                >
                  <div class="course-progress">
                    <div class="progress-circle" :style="{ '--progress': course.progress + '%' }">
                      <span class="progress-text">{{ course.progress }}%</span>
                    </div>
                  </div>
                  <div class="course-info">
                    <h5 class="course-name">{{ course.name }}</h5>
                    <p class="course-desc">{{ course.description }}</p>
                  </div>
                </div>
              </div>
            </div>
          </aside>
          
          <!-- 右侧主要内容 -->
          <main class="learning-main">
            <!-- 作业考试区域 -->
            <section v-if="activeNav === 'assignments'" class="assignments-section">
              <div class="section-header">
                <h2 class="section-title">作业与考试</h2>
                <div class="section-actions">
                  <div class="filter-tabs">
                    <button 
                      v-for="tab in assignmentTabs" 
                      :key="tab.id"
                      :class="['tab-btn', { 'active': activeAssignmentTab === tab.id }]"
                      @click="setAssignmentTab(tab.id)"
                    >
                      {{ tab.label }}
                    </button>
                  </div>
                  <select v-model="selectedCourseFilter" class="filter-select">
                    <option value="">所有课程</option>
                    <option v-for="course in enrolledCourses" :key="course.id" :value="course.id">
                      {{ course.name }}
                    </option>
                  </select>
                </div>
              </div>
              
              <!-- 作业列表 -->
              <div v-if="activeAssignmentTab === 'assignments'" class="assignments-list">
                <div class="assignment-item" v-for="assignment in filteredAssignments" :key="assignment.id">
                  <div class="assignment-header">
                    <div class="assignment-type">
                      <span class="type-badge" :class="getAssignmentTypeClass(assignment.type)">
                        {{ getAssignmentTypeText(assignment.type) }}
                      </span>
                      <span class="course-name">{{ assignment.courseName }}</span>
                    </div>
                    <div class="assignment-status">
                      <span class="status-badge" :class="getAssignmentStatusClass(assignment.status)">
                        {{ getAssignmentStatusText(assignment.status) }}
                      </span>
                    </div>
                  </div>
                  <div class="assignment-content">
                    <h3 class="assignment-title">{{ assignment.title }}</h3>
                    <p class="assignment-description">{{ assignment.description }}</p>
                    <div class="assignment-meta">
                      <div class="meta-item">
                        <i class="far fa-calendar-alt"></i>
                        <span>发布时间: {{ assignment.publishDate }}</span>
                      </div>
                      <div class="meta-item">
                        <i class="far fa-clock"></i>
                        <span>截止时间: {{ assignment.deadline }}</span>
                      </div>
                      <div class="meta-item">
                        <i class="fas fa-file-alt"></i>
                        <span>总分: {{ assignment.totalScore }}分</span>
                      </div>
                    </div>
                  </div>
                  <div class="assignment-footer">
                    <div class="assignment-progress" v-if="assignment.progress > 0">
                      <div class="progress-info">
                        <span class="progress-label">完成进度</span>
                        <span class="progress-value">{{ assignment.progress }}%</span>
                      </div>
                      <div class="progress-bar">
                        <div class="progress-fill" :style="{ width: assignment.progress + '%' }"></div>
                      </div>
                    </div>
                    <div class="assignment-actions">
                      <button 
                        class="btn btn-outline" 
                        @click="viewAssignmentDetails(assignment)"
                        :disabled="assignment.status === 'not_started'"
                      >
                        <i class="fas fa-eye"></i>
                        查看详情
                      </button>
                      <button 
                        class="btn btn-primary" 
                        @click="startAssignment(assignment)"
                        :disabled="assignment.status === 'completed' || assignment.status === 'submitted'"
                      >
                        <i class="fas fa-pen"></i>
                        {{ getAssignmentButtonText(assignment.status) }}
                      </button>
                    </div>
                  </div>
                </div>
              </div>
              
              <!-- 考试列表 -->
              <div v-else-if="activeAssignmentTab === 'exams'" class="exams-list">
                <div class="exam-item" v-for="exam in filteredExams" :key="exam.id">
                  <div class="exam-header">
                    <div class="exam-type">
                      <span class="type-badge type-exam">
                        <i class="fas fa-graduation-cap"></i>
                        考试
                      </span>
                      <span class="course-name">{{ exam.courseName }}</span>
                    </div>
                    <div class="exam-status">
                      <span class="status-badge" :class="getExamStatusClass(exam.status)">
                        {{ getExamStatusText(exam.status) }}
                      </span>
                    </div>
                  </div>
                  <div class="exam-content">
                    <h3 class="exam-title">{{ exam.title }}</h3>
                    <p class="exam-description">{{ exam.description }}</p>
                    <div class="exam-meta">
                      <div class="meta-item">
                        <i class="far fa-calendar-alt"></i>
                        <span>考试时间: {{ exam.examDate }}</span>
                      </div>
                      <div class="meta-item">
                        <i class="far fa-clock"></i>
                        <span>考试时长: {{ exam.duration }}分钟</span>
                      </div>
                      <div class="meta-item">
                        <i class="fas fa-percentage"></i>
                        <span>成绩占比: {{ exam.weight }}%</span>
                      </div>
                      <div class="meta-item" v-if="exam.score">
                        <i class="fas fa-star"></i>
                        <span>我的成绩: {{ exam.score }}分</span>
                      </div>
                    </div>
                  </div>
                  <div class="exam-footer">
                    <div class="exam-actions">
                      <button 
                        class="btn btn-outline" 
                        @click="viewExamDetails(exam)"
                      >
                        <i class="fas fa-info-circle"></i>
                        查看详情
                      </button>
                      <button 
                        class="btn btn-primary" 
                        @click="enterExam(exam)"
                        :disabled="exam.status === 'completed' || exam.status === 'graded'"
                      >
                        <i class="fas fa-pencil-alt"></i>
                        {{ getExamButtonText(exam.status) }}
                      </button>
                    </div>
                  </div>
                </div>
              </div>
              
              <!-- 成绩记录 -->
              <div v-else class="grades-section">
                <div class="grades-table">
                  <table>
                    <thead>
                      <tr>
                        <th>课程名称</th>
                        <th>作业成绩</th>
                        <th>考试成绩</th>
                        <th>平时成绩</th>
                        <th>总成绩</th>
                        <th>等级</th>
                      </tr>
                    </thead>
                    <tbody>
                      <tr v-for="grade in grades" :key="grade.courseId">
                        <td>{{ grade.courseName }}</td>
                        <td>{{ grade.assignmentScore || '-' }}</td>
                        <td>{{ grade.examScore || '-' }}</td>
                        <td>{{ grade.dailyScore || '-' }}</td>
                        <td class="total-score">{{ grade.totalScore }}</td>
                        <td>
                          <span class="grade-level" :class="getGradeLevelClass(grade.gradeLevel)">
                            {{ grade.gradeLevel }}
                          </span>
                        </td>
                      </tr>
                    </tbody>
                  </table>
                </div>
                <div class="grade-summary">
                  <div class="summary-card">
                    <div class="summary-icon">
                      <i class="fas fa-chart-line"></i>
                    </div>
                    <div class="summary-content">
                      <div class="summary-value">{{ overallAverage }}分</div>
                      <div class="summary-label">平均成绩</div>
                    </div>
                  </div>
                  <div class="summary-card">
                    <div class="summary-icon">
                      <i class="fas fa-sort-amount-up"></i>
                    </div>
                    <div class="summary-content">
                      <div class="summary-value">{{ ranking }}</div>
                      <div class="summary-label">班级排名</div>
                    </div>
                  </div>
                  <div class="summary-card">
                    <div class="summary-icon">
                      <i class="fas fa-medal"></i>
                    </div>
                    <div class="summary-content">
                      <div class="summary-value">{{ highestScore }}分</div>
                      <div class="summary-label">最高成绩</div>
                    </div>
                  </div>
                </div>
              </div>
            </section>
            
            <!-- 课件资源区域 -->
            <section v-if="activeNav === 'materials'" class="materials-section">
              <div class="section-header">
                <h2 class="section-title">课件资源</h2>
                <div class="section-actions">
                  <div class="search-box">
                    <i class="fas fa-search"></i>
                    <input 
                      type="text" 
                      v-model="materialSearch" 
                      placeholder="搜索课件资源..." 
                      @input="filterMaterials"
                    />
                  </div>
                  <div class="filter-buttons">
                    <button 
                      v-for="filter in materialFilters" 
                      :key="filter.id"
                      :class="['filter-btn', { 'active': activeMaterialFilter === filter.id }]"
                      @click="setMaterialFilter(filter.id)"
                    >
                      <i :class="filter.icon"></i>
                      {{ filter.label }}
                    </button>
                  </div>
                </div>
              </div>
              
              <!-- 课件资源列表 -->
              <div class="materials-grid">
                <div class="material-card" v-for="material in filteredMaterials" :key="material.id">
                  <div class="material-header">
                    <div class="material-icon" :class="getMaterialIconClass(material.type)">
                      <i :class="getMaterialIcon(material.type)"></i>
                    </div>
                    <div class="material-info">
                      <h3 class="material-title">{{ material.title }}</h3>
                      <p class="material-subtitle">{{ material.courseName }}</p>
                    </div>
                    <div class="material-actions">
                      <button class="action-btn" @click="toggleFavorite(material)" :title="material.isFavorite ? '取消收藏' : '收藏'">
                        <i :class="material.isFavorite ? 'fas fa-star' : 'far fa-star'"></i>
                      </button>
                    </div>
                  </div>
                  <div class="material-content">
                    <p class="material-description">{{ material.description }}</p>
                    <div class="material-meta">
                      <div class="meta-item">
                        <i class="fas fa-file-alt"></i>
                        <span>{{ getMaterialTypeText(material.type) }}</span>
                      </div>
                      <div class="meta-item">
                        <i class="fas fa-weight"></i>
                        <span>{{ material.size }}</span>
                      </div>
                      <div class="meta-item">
                        <i class="far fa-clock"></i>
                        <span>上传时间: {{ material.uploadDate }}</span>
                      </div>
                      <div class="meta-item" v-if="material.downloadCount !== undefined">
                        <i class="fas fa-download"></i>
                        <span>{{ material.downloadCount }}次下载</span>
                      </div>
                    </div>
                  </div>
                  <div class="material-footer">
                    <div class="material-stats" v-if="material.progress > 0">
                      <div class="progress-bar">
                        <div class="progress-fill" :style="{ width: material.progress + '%' }"></div>
                      </div>
                      <span class="progress-text">已学习 {{ material.progress }}%</span>
                    </div>
                    <div class="material-buttons">
                      <button class="btn btn-outline" @click="previewMaterial(material)">
                        <i class="fas fa-eye"></i>
                        预览
                      </button>
                      <button class="btn btn-primary" @click="downloadMaterial(material)">
                        <i class="fas fa-download"></i>
                        下载
                      </button>
                    </div>
                  </div>
                </div>
              </div>
              
              <!-- 空状态 -->
              <div v-if="filteredMaterials.length === 0" class="empty-state">
                <div class="empty-icon">
                  <i class="fas fa-folder-open"></i>
                </div>
                <h3 class="empty-title">暂无课件资源</h3>
                <p class="empty-description">当前筛选条件下没有找到课件资源，请尝试其他筛选条件。</p>
              </div>
            </section>
            
            <!-- 学习记录区域 -->
            <section v-if="activeNav === 'records'" class="learning-records-section">
              <div class="section-header">
                <h2 class="section-title">学习记录</h2>
                <p class="section-description">记录您的学习轨迹和活动历史</p>
              </div>
              
              <div class="timeline">
                <div class="timeline-item" v-for="record in learningRecords" :key="record.id">
                  <div class="timeline-marker" :class="getRecordTypeClass(record.type)">
                    <i :class="getRecordTypeIcon(record.type)"></i>
                  </div>
                  <div class="timeline-content">
                    <div class="timeline-header">
                      <h4 class="timeline-title">{{ record.title }}</h4>
                      <span class="timeline-time">{{ record.time }}</span>
                    </div>
                    <p class="timeline-description">{{ record.description }}</p>
                    <div class="timeline-meta">
                      <span class="meta-item">
                        <i class="fas fa-book"></i>
                        {{ record.courseName }}
                      </span>
                      <span class="meta-item" v-if="record.duration">
                        <i class="fas fa-clock"></i>
                        {{ record.duration }}
                      </span>
                    </div>
                  </div>
                </div>
              </div>
            </section>
            
            <!-- 学习计划区域 -->
            <section v-if="activeNav === 'plan'" class="learning-plan-section">
              <div class="section-header">
                <h2 class="section-title">学习计划</h2>
                <button class="btn btn-primary" @click="createNewPlan">
                  <i class="fas fa-plus"></i>
                  创建新计划
                </button>
              </div>
              
              <div class="plans-grid">
                <div class="plan-card" v-for="plan in learningPlans" :key="plan.id">
                  <div class="plan-header">
                    <h3 class="plan-title">{{ plan.title }}</h3>
                    <span class="plan-status" :class="getPlanStatusClass(plan.status)">
                      {{ getPlanStatusText(plan.status) }}
                    </span>
                  </div>
                  <div class="plan-content">
                    <p class="plan-description">{{ plan.description }}</p>
                    <div class="plan-progress">
                      <div class="progress-info">
                        <span class="progress-label">完成进度</span>
                        <span class="progress-value">{{ plan.progress }}%</span>
                      </div>
                      <div class="progress-bar">
                        <div class="progress-fill" :style="{ width: plan.progress + '%' }"></div>
                      </div>
                    </div>
                    <div class="plan-dates">
                      <div class="date-item">
                        <i class="far fa-calendar-alt"></i>
                        <span>开始: {{ plan.startDate }}</span>
                      </div>
                      <div class="date-item">
                        <i class="far fa-calendar-check"></i>
                        <span>截止: {{ plan.endDate }}</span>
                      </div>
                    </div>
                  </div>
                  <div class="plan-footer">
                    <button class="btn btn-outline" @click="viewPlanDetails(plan)">
                      <i class="fas fa-eye"></i>
                      查看详情
                    </button>
                    <button class="btn btn-primary" @click="continuePlan(plan)" v-if="plan.status === 'in_progress'">
                      <i class="fas fa-play"></i>
                      继续学习
                    </button>
                  </div>
                </div>
              </div>
            </section>

            <!-- 学习笔记区域 -->
<section v-if="activeNav === 'notes'" class="learning-notes-section">
  <div class="section-header">
    <div>
      <h2 class="section-title">学习笔记</h2>
      <p class="section-description">沉淀你的学习要点，支持按课程、标签、关键词快速检索</p>
    </div>
    <div class="section-actions">
      <div class="search-box">
        <i class="fas fa-search"></i>
        <input
          type="text"
          v-model="noteSearch"
          placeholder="搜索笔记标题/内容/标签..."
        />
      </div>
      <select v-model="noteCourseFilter" class="filter-select">
        <option value="">全部课程</option>
        <option v-for="course in enrolledCourses" :key="course.id" :value="course.id">
          {{ course.name }}
        </option>
      </select>
      <button class="btn btn-primary" @click="createNote">
        <i class="fas fa-plus"></i>
        新建笔记
      </button>
    </div>
  </div>

  <div class="notes-layout">
    <!-- 左侧：笔记列表 -->
    <div class="notes-list">
      <div
        v-for="n in filteredNotes"
        :key="n.id"
        class="note-card"
        :class="{ active: selectedNoteId === n.id }"
        @click="selectNote(n)"
      >
        <div class="note-card-header">
          <div class="note-title-wrap">
            <h3 class="note-title">{{ n.title }}</h3>
            <div class="note-sub">
              <span class="note-course">{{ n.courseName }}</span>
              <span class="dot">·</span>
              <span class="note-time">{{ n.updatedAt }}</span>
            </div>
          </div>
          <span class="note-status" :class="n.isPinned ? 'pinned' : ''" :title="n.isPinned ? '置顶' : ''">
            <i class="fas fa-thumbtack" v-if="n.isPinned"></i>
          </span>
        </div>

        <p class="note-preview">{{ n.preview }}</p>

        <div class="note-tags">
          <span v-for="t in n.tags" :key="t" class="tag-chip">
            <i class="fas fa-tag"></i>{{ t }}
          </span>
        </div>

        <div class="note-card-actions">
          <button class="icon-btn" @click.stop="toggleNoteFavorite(n)" :title="n.isFavorite ? '取消收藏' : '收藏'">
            <i :class="n.isFavorite ? 'fas fa-star' : 'far fa-star'"></i>
          </button>
          <button class="icon-btn" @click.stop="pinNote(n)" :title="n.isPinned ? '取消置顶' : '置顶'">
            <i class="fas fa-thumbtack"></i>
          </button>
          <button class="icon-btn danger" @click.stop="deleteNote(n)" title="删除">
            <i class="far fa-trash-alt"></i>
          </button>
        </div>
      </div>

      <div v-if="filteredNotes.length === 0" class="empty-state mini">
        <div class="empty-icon"><i class="fas fa-sticky-note"></i></div>
        <h3 class="empty-title">暂无匹配的笔记</h3>
        <p class="empty-description">试试更换关键词或课程筛选。</p>
      </div>
    </div>

    <!-- 右侧：笔记详情（静态展示，不做富文本） -->
    <div class="note-detail">
      <div v-if="currentNote" class="detail-card">
        <div class="detail-header">
          <div>
            <h3 class="detail-title">{{ currentNote.title }}</h3>
            <div class="detail-meta">
              <span><i class="fas fa-book"></i> {{ currentNote.courseName }}</span>
              <span class="dot">·</span>
              <span><i class="far fa-clock"></i> 更新于 {{ currentNote.updatedAt }}</span>
            </div>
          </div>
          <div class="detail-actions">
            <button class="btn btn-outline" @click="exportNote(currentNote)">
              <i class="fas fa-file-export"></i> 导出
            </button>
            <button class="btn btn-primary" @click="editNote(currentNote)">
              <i class="fas fa-pen"></i> 编辑
            </button>
          </div>
        </div>

        <div class="detail-body">
          <div class="detail-section">
            <h4 class="detail-h4">关键要点</h4>
            <ul class="bullet-list">
              <li v-for="(p, idx) in currentNote.points" :key="idx">{{ p }}</li>
            </ul>
          </div>

          <div class="detail-section">
            <h4 class="detail-h4">正文</h4>
            <div class="note-content">
              <p v-for="(para, idx) in currentNote.content" :key="idx">{{ para }}</p>
            </div>
          </div>

          <div class="detail-section">
            <h4 class="detail-h4">关联资源</h4>
            <div class="resource-links">
              <a v-for="r in currentNote.resources" :key="r.name" href="#" class="resource-link" @click.prevent="openResource(r)">
                <i :class="r.icon"></i>
                <span class="resource-name">{{ r.name }}</span>
                <span class="resource-desc">{{ r.desc }}</span>
              </a>
            </div>
          </div>
        </div>
      </div>

      <div v-else class="empty-state">
        <div class="empty-icon"><i class="fas fa-book-reader"></i></div>
        <h3 class="empty-title">请选择一条笔记</h3>
        <p class="empty-description">左侧选择笔记后，这里展示详情与要点。</p>
      </div>
    </div>
  </div>
</section>

<!-- 学习讨论区域 -->
<section v-if="activeNav === 'discussions'" class="learning-discussions-section">
  <div class="section-header">
    <div>
      <h2 class="section-title">学习讨论</h2>
      <p class="section-description">围绕课程内容提问、交流与答疑（静态示例）</p>
    </div>
    <div class="section-actions">
      <div class="filter-tabs">
        <button
          v-for="tab in discussionTabs"
          :key="tab.id"
          :class="['tab-btn', { active: activeDiscussionTab === tab.id }]"
          @click="setDiscussionTab(tab.id)"
        >
          {{ tab.label }}
        </button>
      </div>
      <select v-model="discussionCourseFilter" class="filter-select">
        <option value="">全部课程</option>
        <option v-for="course in enrolledCourses" :key="course.id" :value="course.id">
          {{ course.name }}
        </option>
      </select>
      <button class="btn btn-primary" @click="createPost">
        <i class="fas fa-plus"></i>
        发起讨论
      </button>
    </div>
  </div>

  <div class="discussions-layout">
    <!-- 左侧：帖子列表 -->
    <div class="posts-list">
      <div class="post-card" v-for="p in filteredPosts" :key="p.id">
        <div class="post-header">
          <div class="post-badges">
            <span class="type-badge" :class="getPostTypeClass(p.type)">
              <i :class="getPostTypeIcon(p.type)"></i>
              {{ getPostTypeText(p.type) }}
            </span>
            <span class="post-course">{{ p.courseName }}</span>
          </div>
          <span class="post-status" :class="p.status">
            {{ getPostStatusText(p.status) }}
          </span>
        </div>

        <h3 class="post-title">{{ p.title }}</h3>
        <p class="post-desc">{{ p.contentPreview }}</p>

        <div class="post-meta">
          <span class="meta-item"><i class="fas fa-user"></i>{{ p.author }}</span>
          <span class="meta-item"><i class="far fa-clock"></i>{{ p.time }}</span>
          <span class="meta-item"><i class="far fa-comment-dots"></i>{{ p.replyCount }} 回复</span>
          <span class="meta-item"><i class="far fa-eye"></i>{{ p.viewCount }} 浏览</span>
        </div>

        <div class="post-footer">
          <div class="post-tags">
            <span v-for="t in p.tags" :key="t" class="tag-chip small">
              <i class="fas fa-hashtag"></i>{{ t }}
            </span>
          </div>
          <div class="post-actions">
            <button class="btn btn-outline" @click="viewPost(p)">
              <i class="fas fa-eye"></i> 查看
            </button>
            <button class="btn btn-primary" @click="replyPost(p)">
              <i class="fas fa-reply"></i> 回复
            </button>
          </div>
        </div>
      </div>

      <div v-if="filteredPosts.length === 0" class="empty-state">
        <div class="empty-icon"><i class="fas fa-comments"></i></div>
        <h3 class="empty-title">暂无讨论内容</h3>
        <p class="empty-description">换个筛选条件或发起一个新话题吧。</p>
      </div>
    </div>

    <!-- 右侧：热门话题 / 讨论概览 -->
    <aside class="discussion-side">
      <div class="side-card">
        <div class="side-card-title">
          <i class="fas fa-fire"></i> 热门话题
        </div>
        <div class="hot-list">
          <a v-for="h in hotTopics" :key="h.id" href="#" class="hot-item" @click.prevent="openTopic(h)">
            <div class="hot-main">
              <div class="hot-title">{{ h.title }}</div>
              <div class="hot-sub">{{ h.courseName }} · {{ h.time }}</div>
            </div>
            <div class="hot-num">{{ h.replyCount }}</div>
          </a>
        </div>
      </div>

      <div class="side-card">
        <div class="side-card-title">
          <i class="fas fa-chart-bar"></i> 本周讨论概览
        </div>
        <div class="mini-stats">
          <div class="mini-stat">
            <div class="mini-value">{{ discussionStats.posts }}</div>
            <div class="mini-label">新话题</div>
          </div>
          <div class="mini-stat">
            <div class="mini-value">{{ discussionStats.replies }}</div>
            <div class="mini-label">新增回复</div>
          </div>
          <div class="mini-stat">
            <div class="mini-value">{{ discussionStats.solved }}</div>
            <div class="mini-label">已解决</div>
          </div>
        </div>
      </div>

      <div class="side-card">
        <div class="side-card-title">
          <i class="fas fa-lightbulb"></i> 发帖小贴士
        </div>
        <ul class="tips">
          <li>标题写清楚：软件/章节/现象</li>
          <li>描述包含：复现步骤 + 截图/日志</li>
          <li>解决后记得标记“已解决”</li>
        </ul>
      </div>
    </aside>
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
const activeNav = ref('assignments') // 'assignments' 或 'materials' 或 'records' 或 'plan'
const activeAssignmentTab = ref('assignments') // 'assignments' 或 'exams' 或 'grades'
const selectedCourseFilter = ref('')
const materialSearch = ref('')
const activeMaterialFilter = ref('all')

// 学习统计数据
const completedCourses = ref(4)
const totalLearningTime = ref('128小时')
const assignmentCompletionRate = ref(85)
const averageScore = ref(88)
const overallAverage = ref(86.5)
const ranking = ref('12/56')
const highestScore = ref(96)

// 侧边导航
const sideNav = ref([
  { id: 'assignments', label: '作业考试', icon: 'fas fa-tasks', badge: 3 },
  { id: 'materials', label: '课件资源', icon: 'fas fa-folder-open', badge: 24 },
  { id: 'records', label: '学习记录', icon: 'fas fa-history', badge: null },
  { id: 'plan', label: '学习计划', icon: 'fas fa-calendar-alt', badge: 2 },
  { id: 'notes', label: '学习笔记', icon: 'fas fa-sticky-note', badge: 15 },
  { id: 'discussions', label: '学习讨论', icon: 'fas fa-comments', badge: 8 }
])

// 正在进行的学习课程
const ongoingCourses = ref([
  {
    id: 1,
    name: '工业机器人仿真与编程',
    description: '机器人编程技术学习',
    progress: 65
  },
  {
    id: 2,
    name: '数字孪生技术应用',
    description: '数字孪生建模与仿真',
    progress: 30
  },
  {
    id: 3,
    name: 'PLC编程与应用',
    description: '自动化控制系统设计',
    progress: 80
  }
])

// 已注册课程
const enrolledCourses = ref([
  { id: 1, name: '工业机器人仿真与编程' },
  { id: 2, name: '数字孪生技术应用' },
  { id: 3, name: 'PLC编程与应用' },
  { id: 4, name: '自动化生产线仿真' },
  { id: 5, name: '机器视觉技术' }
])

// 作业标签
const assignmentTabs = ref([
  { id: 'assignments', label: '作业任务' },
  { id: 'exams', label: '考试任务' },
  { id: 'grades', label: '成绩记录' }
])

// 作业数据
const assignments = ref([
  {
    id: 1,
    title: '机器人轨迹规划编程作业',
    description: '使用RobotStudio完成工业机器人轨迹规划编程任务',
    courseId: 1,
    courseName: '工业机器人仿真与编程',
    type: 'programming',
    publishDate: '2024-03-15',
    deadline: '2024-03-25',
    totalScore: 100,
    status: 'submitted',
    progress: 100,
    score: 92
  },
  {
    id: 2,
    title: '自动化生产线设计报告',
    description: '完成自动化生产线设计方案及仿真验证报告',
    courseId: 4,
    courseName: '自动化生产线仿真',
    type: 'report',
    publishDate: '2024-03-18',
    deadline: '2024-03-28',
    totalScore: 100,
    status: 'in_progress',
    progress: 60,
    score: null
  },
  {
    id: 3,
    title: 'PLC控制程序编写',
    description: '根据给定的控制要求编写PLC梯形图程序',
    courseId: 3,
    courseName: 'PLC编程与应用',
    type: 'programming',
    publishDate: '2024-03-20',
    deadline: '2024-03-30',
    totalScore: 100,
    status: 'not_started',
    progress: 0,
    score: null
  },
  {
    id: 4,
    title: '数字孪生模型创建',
    description: '使用Tecnomatix创建简单的数字孪生模型',
    courseId: 2,
    courseName: '数字孪生技术应用',
    type: 'project',
    publishDate: '2024-03-10',
    deadline: '2024-03-20',
    totalScore: 100,
    status: 'completed',
    progress: 100,
    score: 88
  }
])

// 考试数据
const exams = ref([
  {
    id: 1,
    title: '工业机器人技术期中考试',
    description: '涵盖工业机器人基础知识和编程技术的期中考试',
    courseId: 1,
    courseName: '工业机器人仿真与编程',
    examDate: '2024-04-10 09:00',
    duration: 120,
    weight: 30,
    status: 'upcoming',
    score: null
  },
  {
    id: 2,
    title: '自动化控制理论考试',
    description: '自动化控制理论基础概念和原理考试',
    courseId: 4,
    courseName: '自动化生产线仿真',
    examDate: '2024-04-15 14:00',
    duration: 90,
    weight: 25,
    status: 'upcoming',
    score: null
  },
  {
    id: 3,
    title: 'PLC编程期末考试',
    description: 'PLC编程技术综合应用考试',
    courseId: 3,
    courseName: 'PLC编程与应用',
    examDate: '2024-03-05 10:00',
    duration: 150,
    weight: 40,
    status: 'graded',
    score: 85
  },
  {
    id: 4,
    title: '数字孪生技术测验',
    description: '数字孪生基础概念和应用场景测验',
    courseId: 2,
    courseName: '数字孪生技术应用',
    examDate: '2024-03-12 16:00',
    duration: 60,
    weight: 15,
    status: 'completed',
    score: 92
  }
])

// 成绩数据
const grades = ref([
  {
    courseId: 1,
    courseName: '工业机器人仿真与编程',
    assignmentScore: 92,
    examScore: 85,
    dailyScore: 90,
    totalScore: 88,
    gradeLevel: 'A-'
  },
  {
    courseId: 2,
    courseName: '数字孪生技术应用',
    assignmentScore: 88,
    examScore: 92,
    dailyScore: 95,
    totalScore: 91,
    gradeLevel: 'A'
  },
  {
    courseId: 3,
    courseName: 'PLC编程与应用',
    assignmentScore: 85,
    examScore: 85,
    dailyScore: 88,
    totalScore: 86,
    gradeLevel: 'B+'
  },
  {
    courseId: 4,
    courseName: '自动化生产线仿真',
    assignmentScore: 78,
    examScore: 82,
    dailyScore: 85,
    totalScore: 81,
    gradeLevel: 'B'
  },
  {
    courseId: 5,
    courseName: '机器视觉技术',
    assignmentScore: 90,
    examScore: 88,
    dailyScore: 92,
    totalScore: 90,
    gradeLevel: 'A-'
  }
])

// 课件资源筛选
const materialFilters = ref([
  { id: 'all', label: '全部', icon: 'fas fa-layer-group' },
  { id: 'document', label: '文档', icon: 'fas fa-file-alt' },
  { id: 'video', label: '视频', icon: 'fas fa-video' },
  { id: 'audio', label: '音频', icon: 'fas fa-headphones' },
  { id: 'image', label: '图片', icon: 'fas fa-image' },
  { id: 'presentation', label: '演示文稿', icon: 'fas fa-file-powerpoint' }
])

// 课件资源数据
const materials = ref([
  {
    id: 1,
    title: '工业机器人基础原理讲义',
    description: '详细讲解工业机器人的基本结构、工作原理和分类',
    courseId: 1,
    courseName: '工业机器人仿真与编程',
    type: 'document',
    size: '12.5 MB',
    uploadDate: '2024-03-01',
    downloadCount: 156,
    progress: 80,
    isFavorite: true
  },
  {
    id: 2,
    title: 'RobotStudio操作教程视频',
    description: 'ABB RobotStudio软件的基本操作和常用功能演示',
    courseId: 1,
    courseName: '工业机器人仿真与编程',
    type: 'video',
    size: '245 MB',
    uploadDate: '2024-03-05',
    downloadCount: 89,
    progress: 60,
    isFavorite: false
  },
  {
    id: 3,
    title: 'PLC编程实例讲解',
    description: '常见PLC控制程序的编写方法和调试技巧',
    courseId: 3,
    courseName: 'PLC编程与应用',
    type: 'presentation',
    size: '18.7 MB',
    uploadDate: '2024-03-10',
    downloadCount: 112,
    progress: 100,
    isFavorite: true
  },
  {
    id: 4,
    title: '数字孪生建模案例分析',
    description: '典型工业场景的数字孪生模型构建实例分析',
    courseId: 2,
    courseName: '数字孪生技术应用',
    type: 'document',
    size: '9.3 MB',
    uploadDate: '2024-03-08',
    downloadCount: 67,
    progress: 30,
    isFavorite: false
  },
  {
    id: 5,
    title: '自动化生产线仿真演示',
    description: '自动化生产线的虚拟仿真操作演示视频',
    courseId: 4,
    courseName: '自动化生产线仿真',
    type: 'video',
    size: '356 MB',
    uploadDate: '2024-03-12',
    downloadCount: 45,
    progress: 0,
    isFavorite: true
  },
  {
    id: 6,
    title: '机器视觉技术讲座录音',
    description: '行业专家关于机器视觉技术发展趋势的讲座录音',
    courseId: 5,
    courseName: '机器视觉技术',
    type: 'audio',
    size: '56.2 MB',
    uploadDate: '2024-03-15',
    downloadCount: 78,
    progress: 45,
    isFavorite: false
  },
  {
    id: 7,
    title: '虚拟调试技术图解',
    description: '虚拟调试技术的原理和应用场景图解说明',
    courseId: 2,
    courseName: '数字孪生技术应用',
    type: 'image',
    size: '5.8 MB',
    uploadDate: '2024-03-18',
    downloadCount: 91,
    progress: 75,
    isFavorite: false
  }
])

// 学习记录数据
const learningRecords = ref([
  {
    id: 1,
    title: '完成机器人轨迹规划作业',
    description: '提交了工业机器人轨迹规划编程作业，获得了92分的好成绩',
    type: 'assignment',
    courseName: '工业机器人仿真与编程',
    time: '2024-03-22 16:30',
    duration: '2小时'
  },
  {
    id: 2,
    title: '观看PLC编程视频教程',
    description: '学习了PLC编程实例讲解视频，掌握了新的编程技巧',
    type: 'video',
    courseName: 'PLC编程与应用',
    time: '2024-03-21 10:15',
    duration: '45分钟'
  },
  {
    id: 3,
    title: '参加数字孪生在线测验',
    description: '完成了数字孪生技术测验，取得了92分的优异成绩',
    type: 'exam',
    courseName: '数字孪生技术应用',
    time: '2024-03-12 16:00',
    duration: '1小时'
  },
  {
    id: 4,
    title: '下载自动化生产线资料',
    description: '下载了自动化生产线仿真演示视频和相关文档',
    type: 'download',
    courseName: '自动化生产线仿真',
    time: '2024-03-20 14:20',
    duration: null
  },
  {
    id: 5,
    title: '参与课程讨论',
    description: '在工业机器人课程讨论区提出了关于轨迹优化的问题',
    type: 'discussion',
    courseName: '工业机器人仿真与编程',
    time: '2024-03-19 09:45',
    duration: '30分钟'
  }
])

// 学习计划数据
const learningPlans = ref([
  {
    id: 1,
    title: '工业机器人技术学习计划',
    description: '系统学习工业机器人基础知识和编程技术，完成所有作业和项目',
    startDate: '2024-03-01',
    endDate: '2024-06-30',
    status: 'in_progress',
    progress: 65
  },
  {
    id: 2,
    title: '自动化控制技能提升',
    description: '掌握PLC编程和自动化系统设计，完成相关实践项目',
    startDate: '2024-03-15',
    endDate: '2024-05-15',
    status: 'in_progress',
    progress: 40
  },
  {
    id: 3,
    title: '数字孪生技术入门',
    description: '学习数字孪生基础概念和建模方法，完成简单模型构建',
    startDate: '2024-02-01',
    endDate: '2024-03-31',
    status: 'completed',
    progress: 100
  }
])

// =========================
// 学习笔记（静态数据）
// =========================
const noteSearch = ref('')
const noteCourseFilter = ref('')
const selectedNoteId = ref(null)

const notes = ref([
  {
    id: 1,
    title: 'RobotStudio 轨迹规划要点整理',
    courseId: 1,
    courseName: '工业机器人仿真与编程',
    updatedAt: '2024-03-22 20:10',
    isFavorite: true,
    isPinned: true,
    tags: ['轨迹规划', 'RobotStudio', '作业'],
    preview: '重点记录：目标点定义、速度/加速度、过渡圆弧与碰撞检查...',
    points: [
      '目标点用统一命名规则，避免后续路径引用混乱',
      '先做粗路径，再用 zone/圆弧做平滑',
      '碰撞检查要覆盖夹具、工件与安全区'
    ],
    content: [
      '1）路径规划：先以关键点（Pick/Place/Approach）搭骨架，保证可达。',
      '2）速度参数：速度过高会导致仿真抖动，建议先用中速调通后再提高。',
      '3）常见错误：目标点姿态不一致、工具坐标系未校准导致偏移。'
    ],
    resources: [
      { name: 'RobotStudio 操作教程', desc: '视频 · 12min', icon: 'fas fa-video' },
      { name: '轨迹规划讲义', desc: 'PDF · 2.4MB', icon: 'fas fa-file-pdf' }
    ]
  },
  {
    id: 2,
    title: 'PLC 梯形图：定时器/计数器速记',
    courseId: 3,
    courseName: 'PLC编程与应用',
    updatedAt: '2024-03-21 09:30',
    isFavorite: false,
    isPinned: false,
    tags: ['PLC', '梯形图', '定时器'],
    preview: 'TON/TOF、上升沿、复位条件写法以及常见调试技巧...',
    points: [
      'TON：到时置位；TOF：断电延时',
      '用上升沿触发避免重复计数',
      '复位条件独立一行更清晰'
    ],
    content: [
      'TON/TOF 的关键是理解触发条件与输出线圈的关系。',
      '调试时先用强制变量验证逻辑，再接真实输入。'
    ],
    resources: [
      { name: 'PLC编程实例讲解', desc: 'PPT · 18.7MB', icon: 'fas fa-file-powerpoint' }
    ]
  },
  {
    id: 3,
    title: '数字孪生建模：流程与注意事项',
    courseId: 2,
    courseName: '数字孪生技术应用',
    updatedAt: '2024-03-18 15:05',
    isFavorite: false,
    isPinned: false,
    tags: ['数字孪生', '建模', 'Tecnomatix'],
    preview: '从场景拆解到数据映射：对象层级、事件驱动与指标面板...',
    points: [
      '先拆流程：设备-物料-工位-节拍',
      '指标先定义口径再做可视化',
      '命名/层级规范决定后期维护成本'
    ],
    content: [
      '建模先做“可跑通”的最小闭环，再逐步增加细节。',
      '数据映射建议保留原始字段与转换字段，便于追溯。'
    ],
    resources: [
      { name: '建模案例分析', desc: 'PDF · 9.3MB', icon: 'fas fa-file-pdf' }
    ]
  }
])

const filteredNotes = computed(() => {
  let list = [...notes.value]

  // 课程筛选
  if (noteCourseFilter.value) {
    list = list.filter(n => n.courseId == noteCourseFilter.value)
  }

  // 搜索
  if (noteSearch.value) {
    const q = noteSearch.value.toLowerCase()
    list = list.filter(n =>
      n.title.toLowerCase().includes(q) ||
      n.preview.toLowerCase().includes(q) ||
      n.tags.some(t => t.toLowerCase().includes(q))
    )
  }

  // 置顶优先 + 更新时间（简单按字符串展示，不做真实日期排序）
  list.sort((a, b) => {
    if (a.isPinned !== b.isPinned) return a.isPinned ? -1 : 1
    if (a.isFavorite !== b.isFavorite) return a.isFavorite ? -1 : 1
    return 0
  })

  return list
})

const currentNote = computed(() => {
  const id = selectedNoteId.value
  if (!id) return null
  return notes.value.find(n => n.id === id) || null
})

const selectNote = (n) => {
  selectedNoteId.value = n.id
}

const createNote = () => {
  alert('新建笔记（静态示例）')
}

const editNote = (note) => {
  alert(`编辑笔记（静态示例）：${note.title}`)
}

const exportNote = (note) => {
  alert(`导出笔记（静态示例）：${note.title}`)
}

const openResource = (r) => {
  alert(`打开资源（静态示例）：${r.name}`)
}

const toggleNoteFavorite = (n) => {
  n.isFavorite = !n.isFavorite
}

const pinNote = (n) => {
  n.isPinned = !n.isPinned
}

const deleteNote = (n) => {
  alert(`删除笔记（静态示例）：${n.title}`)
}

// =========================
// 学习讨论（静态数据）
// =========================
const activeDiscussionTab = ref('all') // all / qa / share / solved
const discussionCourseFilter = ref('')

const discussionTabs = ref([
  { id: 'all', label: '全部' },
  { id: 'qa', label: '提问' },
  { id: 'share', label: '经验分享' },
  { id: 'solved', label: '已解决' }
])

const posts = ref([
  {
    id: 1,
    type: 'qa',
    status: 'solved',
    title: 'RobotStudio 中轨迹过渡不平滑怎么处理？',
    contentPreview: '我在做轨迹规划作业时，路径拐点处有明显抖动，zone/圆弧怎么设置更合理？',
    courseId: 1,
    courseName: '工业机器人仿真与编程',
    author: '张同学',
    time: '2024-03-22 18:20',
    replyCount: 6,
    viewCount: 128,
    tags: ['轨迹', '平滑', 'zone']
  },
  {
    id: 2,
    type: 'qa',
    status: 'open',
    title: 'PLC 梯形图计数器复位时机建议？',
    contentPreview: '计数到 N 后要复位，放在同一网络还是独立网络更清晰？有没有常见坑？',
    courseId: 3,
    courseName: 'PLC编程与应用',
    author: '李同学',
    time: '2024-03-21 09:10',
    replyCount: 3,
    viewCount: 74,
    tags: ['计数器', '复位', '梯形图']
  },
  {
    id: 3,
    type: 'share',
    status: 'open',
    title: '数字孪生建模：从流程拆解到指标看板的做法分享',
    contentPreview: '分享一个我做的建模步骤：对象层级、事件驱动、节拍统计，以及指标口径怎么定。',
    courseId: 2,
    courseName: '数字孪生技术应用',
    author: '王同学',
    time: '2024-03-19 14:35',
    replyCount: 5,
    viewCount: 102,
    tags: ['建模', '指标', '流程']
  }
])

const hotTopics = ref([
  { id: 101, title: 'RobotStudio：碰撞检查范围怎么设置？', courseName: '工业机器人仿真与编程', time: '本周', replyCount: 12 },
  { id: 102, title: 'PLC：上升沿触发的常见写法', courseName: 'PLC编程与应用', time: '本周', replyCount: 9 },
  { id: 103, title: '数字孪生：节拍统计口径如何统一', courseName: '数字孪生技术应用', time: '本周', replyCount: 7 }
])

const discussionStats = ref({
  posts: 8,
  replies: 26,
  solved: 5
})

const filteredPosts = computed(() => {
  let list = [...posts.value]

  if (discussionCourseFilter.value) {
    list = list.filter(p => p.courseId == discussionCourseFilter.value)
  }

  if (activeDiscussionTab.value === 'qa') {
    list = list.filter(p => p.type === 'qa')
  } else if (activeDiscussionTab.value === 'share') {
    list = list.filter(p => p.type === 'share')
  } else if (activeDiscussionTab.value === 'solved') {
    list = list.filter(p => p.status === 'solved')
  }

  return list
})

const setDiscussionTab = (tabId) => {
  activeDiscussionTab.value = tabId
}

const getPostTypeClass = (type) => {
  const map = {
    qa: 'type-quiz',     // 复用你现有 badge 风格（紫）
    share: 'type-project'
  }
  return map[type] || 'type-default'
}

const getPostTypeIcon = (type) => {
  const map = {
    qa: 'fas fa-question-circle',
    share: 'fas fa-share-alt'
  }
  return map[type] || 'fas fa-comment'
}

const getPostTypeText = (type) => {
  const map = { qa: '提问', share: '经验分享' }
  return map[type] || '讨论'
}

const getPostStatusText = (status) => {
  const map = { open: '进行中', solved: '已解决' }
  return map[status] || '未知'
}

const createPost = () => {
  alert('发起讨论（静态示例）')
}

const viewPost = (p) => {
  alert(`查看讨论（静态示例）：${p.title}`)
}

const replyPost = (p) => {
  alert(`回复讨论（静态示例）：${p.title}`)
}

const openTopic = (h) => {
  alert(`打开热门话题（静态示例）：${h.title}`)
}


// 计算属性
const filteredAssignments = computed(() => {
  let filtered = assignments.value
  
  if (selectedCourseFilter.value) {
    filtered = filtered.filter(assignment => assignment.courseId == selectedCourseFilter.value)
  }
  
  return filtered
})

const filteredExams = computed(() => {
  let filtered = exams.value
  
  if (selectedCourseFilter.value) {
    filtered = filtered.filter(exam => exam.courseId == selectedCourseFilter.value)
  }
  
  return filtered
})

const filteredMaterials = computed(() => {
  let filtered = materials.value
  
  // 搜索过滤
  if (materialSearch.value) {
    const query = materialSearch.value.toLowerCase()
    filtered = filtered.filter(material => 
      material.title.toLowerCase().includes(query) || 
      material.description.toLowerCase().includes(query) ||
      material.courseName.toLowerCase().includes(query)
    )
  }
  
  // 类型过滤
  if (activeMaterialFilter.value !== 'all') {
    filtered = filtered.filter(material => material.type === activeMaterialFilter.value)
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

const setAssignmentTab = (tabId) => {
  activeAssignmentTab.value = tabId
}

const setMaterialFilter = (filterId) => {
  activeMaterialFilter.value = filterId
}

const goToCourse = (course) => {
  router.push(`/course-center?courseId=${course.id}`)
}

// 作业类型相关方法
const getAssignmentTypeClass = (type) => {
  const classes = {
    programming: 'type-programming',
    report: 'type-report',
    project: 'type-project',
    quiz: 'type-quiz'
  }
  return classes[type] || 'type-default'
}

const getAssignmentTypeText = (type) => {
  const texts = {
    programming: '编程作业',
    report: '报告作业',
    project: '项目作业',
    quiz: '测验'
  }
  return texts[type] || '作业'
}

const getAssignmentStatusClass = (status) => {
  const classes = {
    not_started: 'status-not-started',
    in_progress: 'status-in-progress',
    submitted: 'status-submitted',
    completed: 'status-completed'
  }
  return classes[status] || 'status-default'
}

const getAssignmentStatusText = (status) => {
  const texts = {
    not_started: '未开始',
    in_progress: '进行中',
    submitted: '已提交',
    completed: '已批改'
  }
  return texts[status] || '未知'
}

const getAssignmentButtonText = (status) => {
  const texts = {
    not_started: '开始作业',
    in_progress: '继续作业',
    submitted: '已提交',
    completed: '已批改'
  }
  return texts[status] || '开始作业'
}

// 考试状态相关方法
const getExamStatusClass = (status) => {
  const classes = {
    upcoming: 'status-upcoming',
    ongoing: 'status-ongoing',
    completed: 'status-completed',
    graded: 'status-graded'
  }
  return classes[status] || 'status-default'
}

const getExamStatusText = (status) => {
  const texts = {
    upcoming: '即将开始',
    ongoing: '进行中',
    completed: '已完成',
    graded: '已批改'
  }
  return texts[status] || '未知'
}

const getExamButtonText = (status) => {
  const texts = {
    upcoming: '准备考试',
    ongoing: '进入考试',
    completed: '已完成',
    graded: '查看成绩'
  }
  return texts[status] || '进入考试'
}

// 成绩等级相关方法
const getGradeLevelClass = (level) => {
  const classes = {
    'A': 'grade-a',
    'A-': 'grade-a-minus',
    'B+': 'grade-b-plus',
    'B': 'grade-b',
    'B-': 'grade-b-minus',
    'C+': 'grade-c-plus',
    'C': 'grade-c',
    'D': 'grade-d',
    'F': 'grade-f'
  }
  return classes[level] || 'grade-default'
}

// 课件资源相关方法
const getMaterialIcon = (type) => {
  const icons = {
    document: 'fas fa-file-pdf',
    video: 'fas fa-video',
    audio: 'fas fa-headphones',
    image: 'fas fa-image',
    presentation: 'fas fa-file-powerpoint'
  }
  return icons[type] || 'fas fa-file'
}

const getMaterialIconClass = (type) => {
  const classes = {
    document: 'icon-document',
    video: 'icon-video',
    audio: 'icon-audio',
    image: 'icon-image',
    presentation: 'icon-presentation'
  }
  return classes[type] || 'icon-default'
}

const getMaterialTypeText = (type) => {
  const texts = {
    document: 'PDF文档',
    video: '视频文件',
    audio: '音频文件',
    image: '图片文件',
    presentation: '演示文稿'
  }
  return texts[type] || '文件'
}

// 学习记录相关方法
const getRecordTypeClass = (type) => {
  const classes = {
    assignment: 'marker-assignment',
    video: 'marker-video',
    exam: 'marker-exam',
    download: 'marker-download',
    discussion: 'marker-discussion'
  }
  return classes[type] || 'marker-default'
}

const getRecordTypeIcon = (type) => {
  const icons = {
    assignment: 'fas fa-pen',
    video: 'fas fa-video',
    exam: 'fas fa-graduation-cap',
    download: 'fas fa-download',
    discussion: 'fas fa-comments'
  }
  return icons[type] || 'fas fa-circle'
}

// 学习计划相关方法
const getPlanStatusClass = (status) => {
  const classes = {
    not_started: 'status-not-started',
    in_progress: 'status-in-progress',
    completed: 'status-completed',
    overdue: 'status-overdue'
  }
  return classes[status] || 'status-default'
}

const getPlanStatusText = (status) => {
  const texts = {
    not_started: '未开始',
    in_progress: '进行中',
    completed: '已完成',
    overdue: '已过期'
  }
  return texts[status] || '未知'
}

// 业务方法
const viewAssignmentDetails = (assignment) => {
  alert(`查看作业详情: ${assignment.title}`)
}

const startAssignment = (assignment) => {
  alert(`开始作业: ${assignment.title}`)
}

const viewExamDetails = (exam) => {
  alert(`查看考试详情: ${exam.title}`)
}

const enterExam = (exam) => {
  alert(`进入考试: ${exam.title}`)
}

const toggleFavorite = (material) => {
  material.isFavorite = !material.isFavorite
  alert(`${material.isFavorite ? '已收藏' : '已取消收藏'}: ${material.title}`)
}

const previewMaterial = (material) => {
  alert(`预览课件: ${material.title}`)
}

const downloadMaterial = (material) => {
  alert(`下载课件: ${material.title}`)
}

const filterMaterials = () => {
  // 过滤已在计算属性中处理
}

const createNewPlan = () => {
  alert('创建新的学习计划')
}

const viewPlanDetails = (plan) => {
  alert(`查看学习计划详情: ${plan.title}`)
}

const continuePlan = (plan) => {
  alert(`继续学习计划: ${plan.title}`)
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
  if (item.id === 'learning') {
    // 如果已经是我的学习页面，不做跳转
    if (router.currentRoute.value.path === '/learning-center') {
      return
    }
    router.push('/learning-center')
  } else {
    alert(`跳转到: ${item.label}`)
  }
}

onMounted(() => {
  // 初始化代码
})
</script>

<style scoped>
/* 我的学习页面样式 */
.learning-center {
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

/* 学习布局 */
.learning-layout {
  display: grid;
  grid-template-columns: 280px 1fr;
  gap: 30px;
  padding: 30px 0 60px;
}

/* 侧边栏样式 */
.learning-sidebar {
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

/* 学习统计 */
.learning-stats {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 30px;
  border: 1px solid #e2e8f0;
}

.stats-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 16px 0;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px;
  background-color: white;
  border-radius: 8px;
  border: 1px solid #e2e8f0;
}

.stat-icon {
  width: 36px;
  height: 36px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 16px;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 18px;
  font-weight: 700;
  color: #1e293b;
  line-height: 1.2;
}

.stat-label {
  font-size: 12px;
  color: #64748b;
  margin-top: 2px;
}

/* 正在进行的学习 */
.ongoing-learning {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e2e8f0;
}

.ongoing-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 16px 0;
}

.ongoing-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.ongoing-item {
  display: flex;
  gap: 12px;
  cursor: pointer;
  transition: transform 0.2s;
}

.ongoing-item:hover {
  transform: translateX(4px);
}

.course-progress {
  position: relative;
  width: 48px;
  height: 48px;
  flex-shrink: 0;
}

.progress-circle {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  background: conic-gradient(#3b82f6 calc(var(--progress) * 3.6deg), #e2e8f0 0deg);
  display: flex;
  align-items: center;
  justify-content: center;
}

.progress-circle::before {
  content: '';
  position: absolute;
  width: 36px;
  height: 36px;
  background-color: white;
  border-radius: 50%;
  top: 6px;
  left: 6px;
}

.progress-text {
  position: relative;
  font-size: 12px;
  font-weight: 600;
  color: #3b82f6;
  z-index: 1;
}

.course-info {
  flex: 1;
}

.course-name {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 4px 0;
  line-height: 1.3;
}

.course-desc {
  font-size: 12px;
  color: #64748b;
  margin: 0;
  line-height: 1.4;
}

/* 主要内容区域 */
.learning-main {
  background-color: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

/* 作业考试区域 */
.assignments-section {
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

.filter-tabs {
  display: flex;
  background-color: #f1f5f9;
  border-radius: 8px;
  padding: 4px;
}

.tab-btn {
  padding: 8px 16px;
  border-radius: 6px;
  border: none;
  background: none;
  color: #64748b;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.tab-btn:hover {
  color: #3b82f6;
}

.tab-btn.active {
  background-color: white;
  color: #3b82f6;
  font-weight: 600;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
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

/* 作业列表 */
.assignments-list, .exams-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.assignment-item, .exam-item {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.assignment-item:hover, .exam-item:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
}

.assignment-header, .exam-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  background-color: #f8fafc;
  border-bottom: 1px solid #e2e8f0;
}

.assignment-type, .exam-type {
  display: flex;
  align-items: center;
  gap: 12px;
}

.type-badge {
  padding: 4px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

.type-programming {
  background-color: #dbeafe;
  color: #1e40af;
}

.type-report {
  background-color: #dcfce7;
  color: #166534;
}

.type-project {
  background-color: #fef3c7;
  color: #92400e;
}

.type-quiz {
  background-color: #f3e8ff;
  color: #6b21a8;
}

.type-exam {
  background-color: #fee2e2;
  color: #991b1b;
}

.type-default {
  background-color: #f1f5f9;
  color: #475569;
}

.course-name {
  font-size: 14px;
  color: #64748b;
}

.assignment-status, .exam-status {
  display: flex;
  align-items: center;
}

.status-badge {
  padding: 4px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
}

.status-not-started {
  background-color: #f1f5f9;
  color: #64748b;
}

.status-in-progress {
  background-color: #dbeafe;
  color: #1e40af;
}

.status-submitted {
  background-color: #fef3c7;
  color: #92400e;
}

.status-completed {
  background-color: #dcfce7;
  color: #166534;
}

.status-upcoming {
  background-color: #fef3c7;
  color: #92400e;
}

.status-ongoing {
  background-color: #fee2e2;
  color: #991b1b;
}

.status-graded {
  background-color: #dcfce7;
  color: #166534;
}

.assignment-content, .exam-content {
  padding: 20px;
}

.assignment-title, .exam-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 12px 0;
}

.assignment-description, .exam-description {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin-bottom: 16px;
}

.assignment-meta, .exam-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  font-size: 13px;
  color: #64748b;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 6px;
}

.assignment-footer, .exam-footer {
  padding: 20px;
  border-top: 1px solid #e2e8f0;
}

.assignment-progress {
  margin-bottom: 16px;
}

.progress-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
  font-size: 14px;
}

.progress-label {
  color: #64748b;
}

.progress-value {
  color: #3b82f6;
  font-weight: 600;
}

.progress-bar {
  height: 6px;
  background-color: #e2e8f0;
  border-radius: 3px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #3b82f6, #8b5cf6);
  border-radius: 3px;
  transition: width 0.3s;
}

.assignment-actions, .exam-actions {
  display: flex;
  gap: 12px;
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

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
  transform: none !important;
  box-shadow: none !important;
}

/* 成绩记录区域 */
.grades-section {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.grades-table {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  overflow: hidden;
}

.grades-table table {
  width: 100%;
  border-collapse: collapse;
}

.grades-table th {
  background-color: #f8fafc;
  padding: 16px;
  text-align: left;
  font-weight: 600;
  color: #1e293b;
  border-bottom: 1px solid #e2e8f0;
}

.grades-table td {
  padding: 16px;
  border-bottom: 1px solid #e2e8f0;
  color: #475569;
}

.grades-table tbody tr:hover {
  background-color: #f8fafc;
}

.grades-table .total-score {
  font-weight: 600;
  color: #1e293b;
}

.grade-level {
  display: inline-block;
  padding: 4px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
}

.grade-a {
  background-color: #dcfce7;
  color: #166534;
}

.grade-a-minus {
  background-color: #bbf7d0;
  color: #15803d;
}

.grade-b-plus {
  background-color: #dbeafe;
  color: #1e40af;
}

.grade-b {
  background-color: #bfdbfe;
  color: #1e3a8a;
}

.grade-b-minus {
  background-color: #93c5fd;
  color: #1e40af;
}

.grade-c-plus {
  background-color: #fef3c7;
  color: #92400e;
}

.grade-c {
  background-color: #fde68a;
  color: #92400e;
}

.grade-d {
  background-color: #fecaca;
  color: #991b1b;
}

.grade-f {
  background-color: #fca5a5;
  color: #dc2626;
}

.grade-summary {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
}

.summary-card {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 24px;
  border: 1px solid #e2e8f0;
  display: flex;
  align-items: center;
  gap: 16px;
}

.summary-icon {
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

.summary-content {
  flex: 1;
}

.summary-value {
  font-size: 28px;
  font-weight: 700;
  color: #1e293b;
  line-height: 1.2;
}

.summary-label {
  font-size: 14px;
  color: #64748b;
  margin-top: 4px;
}

/* 课件资源区域 */
.materials-section {
  padding: 30px;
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

.filter-buttons {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.filter-btn {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 12px;
  border-radius: 8px;
  border: 1px solid #e2e8f0;
  background-color: white;
  color: #475569;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}

.filter-btn:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
  border-color: #cbd5e1;
}

.filter-btn.active {
  background-color: #eff6ff;
  color: #3b82f6;
  border-color: #3b82f6;
  font-weight: 600;
}

/* 课件资源网格 */
.materials-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 24px;
  margin-top: 24px;
}

.material-card {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.material-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
}

.material-header {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 20px 20px 0 20px;
}

.material-icon {
  width: 50px;
  height: 50px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  flex-shrink: 0;
}

.icon-document {
  background: linear-gradient(135deg, #ef4444, #f87171);
  color: white;
}

.icon-video {
  background: linear-gradient(135deg, #3b82f6, #60a5fa);
  color: white;
}

.icon-audio {
  background: linear-gradient(135deg, #8b5cf6, #a78bfa);
  color: white;
}

.icon-image {
  background: linear-gradient(135deg, #10b981, #34d399);
  color: white;
}

.icon-presentation {
  background: linear-gradient(135deg, #f59e0b, #fbbf24);
  color: white;
}

.icon-default {
  background: linear-gradient(135deg, #64748b, #94a3b8);
  color: white;
}

.material-info {
  flex: 1;
  min-width: 0;
}

.material-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 4px 0;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.material-subtitle {
  font-size: 12px;
  color: #64748b;
  margin: 0;
}

.material-actions {
  flex-shrink: 0;
}

.action-btn {
  width: 32px;
  height: 32px;
  border-radius: 6px;
  border: 1px solid #e2e8f0;
  background-color: white;
  color: #f59e0b;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s;
}

.action-btn:hover {
  background-color: #fef3c7;
  border-color: #fbbf24;
  color: #d97706;
}

.material-content {
  padding: 16px 20px;
}

.material-description {
  font-size: 14px;
  color: #64748b;
  line-height: 1.5;
  margin-bottom: 16px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.material-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  font-size: 12px;
  color: #64748b;
}

.material-meta .meta-item {
  display: flex;
  align-items: center;
  gap: 4px;
}

.material-footer {
  padding: 0 20px 20px 20px;
}

.material-stats {
  margin-bottom: 16px;
}

.material-stats .progress-bar {
  height: 6px;
  margin-bottom: 8px;
}

.material-stats .progress-text {
  font-size: 12px;
  color: #3b82f6;
  font-weight: 600;
  display: block;
  text-align: right;
}

.material-buttons {
  display: flex;
  gap: 12px;
}

/* 空状态 */
.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: #94a3b8;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 20px;
  opacity: 0.5;
}

.empty-title {
  font-size: 18px;
  font-weight: 600;
  color: #64748b;
  margin: 0 0 8px 0;
}

.empty-description {
  font-size: 14px;
  margin: 0;
  max-width: 400px;
  margin: 0 auto;
}

/* 学习记录区域 */
.learning-records-section {
  padding: 30px;
}

.timeline {
  position: relative;
  padding-left: 40px;
}

.timeline::before {
  content: '';
  position: absolute;
  left: 20px;
  top: 0;
  bottom: 0;
  width: 2px;
  background-color: #e2e8f0;
}

.timeline-item {
  position: relative;
  margin-bottom: 30px;
}

.timeline-marker {
  position: absolute;
  left: -40px;
  top: 0;
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 16px;
  color: white;
}

.marker-assignment {
  background: linear-gradient(135deg, #3b82f6, #60a5fa);
}

.marker-video {
  background: linear-gradient(135deg, #ef4444, #f87171);
}

.marker-exam {
  background: linear-gradient(135deg, #8b5cf6, #a78bfa);
}

.marker-download {
  background: linear-gradient(135deg, #10b981, #34d399);
}

.marker-discussion {
  background: linear-gradient(135deg, #f59e0b, #fbbf24);
}

.marker-default {
  background: linear-gradient(135deg, #64748b, #94a3b8);
}

.timeline-content {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e2e8f0;
}

.timeline-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.timeline-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
}

.timeline-time {
  font-size: 12px;
  color: #64748b;
}

.timeline-description {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin-bottom: 12px;
}

.timeline-meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #64748b;
}

/* 学习计划区域 */
.learning-plan-section {
  padding: 30px;
}

.plans-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 24px;
  margin-top: 24px;
}

.plan-card {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.plan-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
}

.plan-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  background-color: #f8fafc;
  border-bottom: 1px solid #e2e8f0;
}

.plan-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
}

.plan-status {
  padding: 4px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
}

.plan-content {
  padding: 20px;
}

.plan-description {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin-bottom: 16px;
}

.plan-progress {
  margin-bottom: 16px;
}

.plan-dates {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.date-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #64748b;
}

.plan-footer {
  padding: 20px;
  border-top: 1px solid #e2e8f0;
  display: flex;
  gap: 12px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .learning-layout {
    grid-template-columns: 240px 1fr;
    gap: 24px;
  }
  
  .materials-grid {
    grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  }
  
  .plans-grid {
    grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  }
}

@media (max-width: 992px) {
  .learning-layout {
    grid-template-columns: 1fr;
  }
  
  .learning-sidebar {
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
  
  .filter-buttons {
    width: 100%;
    justify-content: center;
  }
  
  .materials-grid {
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  }
  
  .stats-grid {
    grid-template-columns: repeat(4, 1fr);
  }
}

@media (max-width: 768px) {
  .learning-layout {
    padding: 20px 0 40px;
  }
  
  .assignments-section,
  .materials-section,
  .learning-records-section,
  .learning-plan-section {
    padding: 20px;
  }
  
  .section-title {
    font-size: 20px;
  }
  
  .materials-grid {
    grid-template-columns: 1fr;
  }
  
  .plans-grid {
    grid-template-columns: 1fr;
  }
  
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .grade-summary {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .timeline {
    padding-left: 30px;
  }
  
  .timeline::before {
    left: 15px;
  }
  
  .timeline-marker {
    left: -30px;
    width: 30px;
    height: 30px;
    font-size: 14px;
  }
}

@media (max-width: 576px) {
  .container {
    padding: 0 16px;
  }
  
  .section-header {
    gap: 12px;
  }
  
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .grade-summary {
    grid-template-columns: 1fr;
  }
  
  .material-buttons {
    flex-direction: column;
  }
  
  .assignment-actions,
  .exam-actions,
  .plan-footer {
    flex-direction: column;
  }
  
  .btn {
    width: 100%;
  }
  
  .timeline {
    padding-left: 20px;
  }
  
  .timeline::before {
    left: 10px;
  }
  
  .timeline-marker {
    left: -20px;
    width: 20px;
    height: 20px;
    font-size: 12px;
  }
}

/* =======================
   学习笔记
======================= */
.learning-notes-section {
  padding: 30px;
}

.notes-layout {
  display: grid;
  grid-template-columns: 380px 1fr;
  gap: 24px;
}

.notes-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.note-card {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 16px;
  cursor: pointer;
  transition: transform .2s, box-shadow .2s, border-color .2s;
  background-color: #fff;
}

.note-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 18px rgba(0,0,0,.06);
}

.note-card.active {
  border-color: #3b82f6;
  box-shadow: 0 10px 22px rgba(59,130,246,.12);
}

.note-card-header {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 10px;
  margin-bottom: 10px;
}

.note-title {
  font-size: 16px;
  font-weight: 700;
  color: #1e293b;
  margin: 0 0 6px 0;
  line-height: 1.3;
}

.note-sub {
  font-size: 12px;
  color: #64748b;
  display: flex;
  align-items: center;
  gap: 8px;
}

.dot {
  color: #cbd5e1;
}

.note-preview {
  font-size: 13px;
  color: #64748b;
  line-height: 1.6;
  margin: 0 0 12px 0;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.note-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
}

.tag-chip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 6px 10px;
  border-radius: 999px;
  border: 1px solid #e2e8f0;
  background-color: #f8fafc;
  color: #475569;
  font-size: 12px;
  font-weight: 600;
}

.tag-chip.small {
  padding: 5px 9px;
  font-size: 11px;
}

.note-card-actions {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
}

.icon-btn {
  width: 34px;
  height: 34px;
  border-radius: 10px;
  border: 1px solid #e2e8f0;
  background-color: #fff;
  color: #64748b;
  cursor: pointer;
  transition: all .2s;
  display: inline-flex;
  align-items: center;
  justify-content: center;
}

.icon-btn:hover {
  background-color: #f8fafc;
  color: #3b82f6;
  border-color: #cbd5e1;
}

.icon-btn.danger:hover {
  color: #ef4444;
}

.note-status {
  width: 28px;
  height: 28px;
  border-radius: 10px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  color: #94a3b8;
}

.note-status.pinned {
  color: #3b82f6;
}

.note-detail .detail-card {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  overflow: hidden;
  background-color: #fff;
}

.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 16px;
  padding: 20px;
  background-color: #f8fafc;
  border-bottom: 1px solid #e2e8f0;
}

.detail-title {
  font-size: 18px;
  font-weight: 800;
  color: #1e293b;
  margin: 0 0 8px 0;
}

.detail-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  font-size: 12px;
  color: #64748b;
}

.detail-actions {
  display: flex;
  gap: 12px;
  flex-shrink: 0;
}

.detail-body {
  padding: 20px;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.detail-section {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 16px;
  background-color: #fff;
}

.detail-h4 {
  margin: 0 0 12px 0;
  font-size: 14px;
  font-weight: 800;
  color: #1e293b;
}

.bullet-list {
  margin: 0;
  padding-left: 18px;
  color: #475569;
  line-height: 1.8;
  font-size: 13px;
}

.note-content p {
  margin: 0 0 10px 0;
  color: #475569;
  line-height: 1.8;
  font-size: 13px;
}

.resource-links {
  display: grid;
  grid-template-columns: 1fr;
  gap: 10px;
}

.resource-link {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 12px 14px;
  border-radius: 12px;
  border: 1px solid #e2e8f0;
  text-decoration: none;
  color: #475569;
  transition: all .2s;
  background-color: #f8fafc;
}

.resource-link:hover {
  border-color: #3b82f6;
  color: #3b82f6;
  transform: translateY(-1px);
}

.resource-name {
  font-weight: 700;
  color: #1e293b;
}

.resource-desc {
  margin-left: auto;
  font-size: 12px;
  color: #64748b;
}

/* =======================
   学习讨论
======================= */
.learning-discussions-section {
  padding: 30px;
}

.discussions-layout {
  display: grid;
  grid-template-columns: 1fr 320px;
  gap: 24px;
}

.posts-list {
  display: flex;
  flex-direction: column;
  gap: 18px;
}

.post-card {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 18px;
  background-color: #fff;
  transition: transform .2s, box-shadow .2s;
}

.post-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 18px rgba(0,0,0,.06);
}

.post-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  margin-bottom: 10px;
}

.post-badges {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}

.post-course {
  font-size: 13px;
  color: #64748b;
}

.post-status {
  font-size: 12px;
  font-weight: 700;
  padding: 4px 10px;
  border-radius: 999px;
  border: 1px solid #e2e8f0;
  color: #475569;
  background-color: #f8fafc;
}

.post-status.solved {
  background-color: #dcfce7;
  border-color: #bbf7d0;
  color: #166534;
}

.post-title {
  margin: 0 0 8px 0;
  font-size: 16px;
  font-weight: 800;
  color: #1e293b;
  line-height: 1.3;
}

.post-desc {
  margin: 0 0 12px 0;
  font-size: 13px;
  color: #64748b;
  line-height: 1.7;
}

.post-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 14px;
  font-size: 12px;
  color: #64748b;
  margin-bottom: 14px;
}

.post-footer {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  align-items: center;
  flex-wrap: wrap;
}

.post-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.post-actions {
  display: flex;
  gap: 12px;
}

/* 右侧侧栏 */
.discussion-side {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.side-card {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  background-color: #fff;
  padding: 16px;
}

.side-card-title {
  font-size: 14px;
  font-weight: 800;
  color: #1e293b;
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}

.hot-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.hot-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  text-decoration: none;
  padding: 12px 12px;
  border-radius: 12px;
  background-color: #f8fafc;
  border: 1px solid #e2e8f0;
  color: #475569;
  transition: all .2s;
}

.hot-item:hover {
  border-color: #3b82f6;
  color: #3b82f6;
  transform: translateY(-1px);
}

.hot-title {
  font-size: 13px;
  font-weight: 800;
  color: #1e293b;
  line-height: 1.3;
}

.hot-sub {
  margin-top: 4px;
  font-size: 12px;
  color: #64748b;
}

.hot-num {
  min-width: 34px;
  height: 28px;
  border-radius: 10px;
  background-color: #eff6ff;
  border: 1px solid #dbeafe;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #1e40af;
  font-weight: 800;
  font-size: 12px;
}

.mini-stats {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 10px;
}

.mini-stat {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 12px;
  background-color: #f8fafc;
  text-align: center;
}

.mini-value {
  font-size: 18px;
  font-weight: 900;
  color: #1e293b;
  line-height: 1.2;
}

.mini-label {
  font-size: 12px;
  color: #64748b;
  margin-top: 4px;
}

.tips {
  margin: 0;
  padding-left: 18px;
  color: #475569;
  line-height: 1.8;
  font-size: 13px;
}

/* 空状态（复用你的 empty-state，补一个小尺寸） */
.empty-state.mini {
  padding: 30px 16px;
}

/* 响应式：笔记两栏/讨论侧栏折叠 */
@media (max-width: 1200px) {
  .notes-layout {
    grid-template-columns: 1fr;
  }
  .discussions-layout {
    grid-template-columns: 1fr;
  }
}

</style>