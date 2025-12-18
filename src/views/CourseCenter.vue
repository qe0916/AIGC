<!-- src/views/CourseCenter.vue -->
<template>
  <div class="course-center">
    <!-- 移动端菜单 -->
    <MobileMenu 
      :is-open="isMobileMenuOpen" 
      @close="closeMobileMenu"
      @nav-click="handleNavClick"
    />
    
    <!-- 页面内容 -->
    <div class="course-container">
      <!-- 顶部面包屑导航 -->
      <div class="breadcrumb">
        <div class="container">
          <nav class="breadcrumb-nav">
            <a href="#" @click.prevent="goHome">首页</a>
            <i class="fas fa-chevron-right"></i>
            <span class="current">课程中心</span>
            <span v-if="!showCourseList" class="current">
              <i class="fas fa-chevron-right"></i>
              {{ currentCourse.title }}
            </span>
          </nav>
        </div>
      </div>
      
      <!-- 主体内容 -->
      <div class="container">
        <!-- 课程列表模式 -->
        <div v-if="showCourseList" class="course-list-mode">
          <div class="section-header">
            <div class="section-title-wrapper">
              <h2 class="section-title">所有课程</h2>
              <p class="section-description">探索所有仿真课程，找到适合您的学习路径</p>
            </div>
            <div class="course-filter">
              <select v-model="selectedCategory" class="filter-select">
                <option value="">所有分类</option>
                <option value="智能制造">智能制造</option>
                <option value="自动化">自动化</option>
                <option value="数字孪生">数字孪生</option>
                <option value="人工智能">人工智能</option>
              </select>
              <select v-model="selectedLevel" class="filter-select">
                <option value="">所有级别</option>
                <option value="初级">初级</option>
                <option value="中级">中级</option>
                <option value="高级">高级</option>
              </select>
              <div class="filter-stats">
                共 {{ filteredCourses.length }} 门课程
              </div>
            </div>
          </div>
          
          <div class="courses-grid">
            <CourseCard 
              v-for="course in filteredCourses" 
              :key="course.id"
              :course="course"
              @click="showCourseDetail(course)"
              @detail-click="showCourseDetail(course)"
            />
          </div>
        </div>
        
        <!-- 课程详情模式 -->
        <div v-else class="course-detail-mode">
          <div class="course-layout">
            <!-- 左侧二级导航 -->
            <aside class="course-sidebar">
              <div class="sidebar-header">
                <h3 class="sidebar-title">课程导航</h3>
                <button class="btn-back-to-list" @click="goBackToList">
                  <i class="fas fa-arrow-left"></i>
                  返回列表
                </button>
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
              
              <!-- 课程操作面板 -->
              <div class="course-actions">
                <button class="action-btn action-primary" @click="handleStartCourse">
                  <i class="fas fa-play-circle"></i>
                  开始学习
                </button>
                <button class="action-btn action-secondary" @click="handleEnterPractice">
                  <i class="fas fa-laptop-code"></i>
                  进入实训
                </button>
                <button class="action-btn action-outline" @click="handleDownloadMaterials">
                  <i class="fas fa-download"></i>
                  资料下载
                </button>
              </div>
              
              <!-- 课程进度 -->
              <div class="course-progress">
                <h4 class="progress-title">学习进度</h4>
                <div class="progress-bar">
                  <div 
                    class="progress-fill" 
                    :style="{ width: `${courseProgress}%` }"
                  ></div>
                </div>
                <div class="progress-info">
                  <span class="progress-percent">{{ courseProgress }}%</span>
                  <span class="progress-text">已学习 {{ completedLessons }}/{{ totalLessons }} 课时</span>
                </div>
              </div>
              
              <!-- 相关课程 -->
              <div class="related-courses">
                <h4 class="related-title">相关课程</h4>
                <div class="related-list">
                  <div 
                    v-for="course in relatedCourses" 
                    :key="course.id"
                    class="related-item"
                    @click="showCourseDetail(course)"
                  >
                    <div class="related-image">
                      <img :src="course.image" :alt="course.title" />
                    </div>
                    <div class="related-info">
                      <h5 class="related-course-title">{{ course.title }}</h5>
                      <div class="related-meta">
                        <span class="related-category">{{ course.category }}</span>
                        <span class="related-rating">
                          <i class="fas fa-star"></i>
                          {{ course.rating }}
                        </span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </aside>
            
            <!-- 右侧主要内容 -->
            <main class="course-main">
              <!-- 课程信息区域 -->
              <section v-if="activeNav === 'info'" class="course-info-section">
                <div class="course-header">
                  <div class="course-cover">
                    <img :src="currentCourse.cover" :alt="currentCourse.title" />
                    <button class="play-video-btn" @click="playIntroVideo">
                      <i class="fas fa-play"></i>
                    </button>
                    <div class="course-status">
                      <span class="status-badge status-ongoing">进行中</span>
                    </div>
                  </div>
                  <div class="course-header-info">
                    <div class="course-title-row">
                      <h1 class="course-title">{{ currentCourse.title }}</h1>
                      <div class="course-actions-row">
                        <button class="action-like" @click="handleLike">
                          <i class="far fa-thumbs-up"></i>
                          <span>{{ currentCourse.likes }}</span>
                        </button>
                        <button class="action-favorite" @click="handleFavorite">
                          <i class="far fa-star"></i>
                          <span>{{ currentCourse.favorites }}</span>
                        </button>
                        <button class="action-share" @click="handleShare">
                          <i class="fas fa-share-alt"></i>
                          分享
                        </button>
                      </div>
                    </div>
                    
                    <p class="course-subtitle">{{ currentCourse.subtitle }}</p>
                    
                    <div class="course-meta-grid">
                      <div class="meta-item">
                        <i class="fas fa-layer-group"></i>
                        <div class="meta-content">
                          <span class="meta-label">所属分类</span>
                          <span class="meta-value">{{ currentCourse.category }}</span>
                        </div>
                      </div>
                      <div class="meta-item">
                        <i class="fas fa-user-tie"></i>
                        <div class="meta-content">
                          <span class="meta-label">负责人</span>
                          <span class="meta-value">{{ currentCourse.principal }}</span>
                        </div>
                      </div>
                      <div class="meta-item">
                        <i class="fas fa-calendar-alt"></i>
                        <div class="meta-content">
                          <span class="meta-label">开课学期</span>
                          <span class="meta-value">{{ currentCourse.semester }}</span>
                        </div>
                      </div>
                      <div class="meta-item">
                        <i class="fas fa-clock"></i>
                        <div class="meta-content">
                          <span class="meta-label">学时</span>
                          <span class="meta-value">{{ currentCourse.hours }} 课时</span>
                        </div>
                      </div>
                    </div>
                    
                    <div class="course-software">
                      <span class="software-label">使用软件：</span>
                      <div class="software-tags">
                        <span class="software-tag" v-for="software in currentCourse.software" :key="software">
                          {{ software }}
                        </span>
                      </div>
                    </div>
                  </div>
                </div>
                
                <!-- 课程入口 -->
                <div class="course-entrance">
                  <h3 class="entrance-title">课程入口</h3>
                  <div class="entrance-grid">
                    <div class="entrance-card" @click="handleStartCourse">
                      <div class="entrance-icon">
                        <i class="fas fa-play-circle"></i>
                      </div>
                      <div class="entrance-content">
                        <h4>开始学习</h4>
                        <p>进入课程学习页面，开始系统学习</p>
                      </div>
                    </div>
                    <div class="entrance-card" @click="handleEnterPractice">
                      <div class="entrance-icon">
                        <i class="fas fa-laptop-code"></i>
                      </div>
                      <div class="entrance-content">
                        <h4>仿真实训</h4>
                        <p>进入虚拟实验室，进行实践操作</p>
                      </div>
                    </div>
                    <div class="entrance-card" @click="handleEnterDiscussion">
                      <div class="entrance-icon">
                        <i class="fas fa-comments"></i>
                      </div>
                      <div class="entrance-content">
                        <h4>课程讨论</h4>
                        <p>与老师和同学交流学习问题</p>
                      </div>
                    </div>
                    <div class="entrance-card" @click="handleDownloadMaterials">
                      <div class="entrance-icon">
                        <i class="fas fa-download"></i>
                      </div>
                      <div class="entrance-content">
                        <h4>资料下载</h4>
                        <p>下载课程相关文档和软件</p>
                      </div>
                    </div>
                  </div>
                </div>
                
                <!-- 教学团队 -->
                <div class="teaching-team">
                  <h3 class="team-title">教学团队</h3>
                  <div class="team-grid">
                    <div 
                      v-for="teacher in currentCourse.teachers" 
                      :key="teacher.id"
                      class="teacher-card"
                    >
                      <div class="teacher-avatar">
                        <img :src="teacher.avatar" :alt="teacher.name" />
                      </div>
                      <div class="teacher-info">
                        <h4 class="teacher-name">{{ teacher.name }}</h4>
                        <p class="teacher-title">{{ teacher.title }}</p>
                        <p class="teacher-department">{{ teacher.department }}</p>
                        <div class="teacher-expertise">
                          <span class="expertise-tag" v-for="exp in teacher.expertise" :key="exp">
                            {{ exp }}
                          </span>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </section>
              
              <!-- 课程介绍区域 -->
              <section v-if="activeNav === 'intro'" class="course-intro-section">
                <div class="intro-header">
                  <h2 class="intro-title">课程介绍</h2>
                  <div class="intro-actions">
                    <button 
                      class="btn btn-outline" 
                      @click="toggleEditMode"
                      v-if="!isEditMode"
                    >
                      <i class="fas fa-edit"></i>
                      编辑内容
                    </button>
                    <div class="edit-mode-actions" v-if="isEditMode">
                      <button class="btn btn-success" @click="saveContent">
                        <i class="fas fa-save"></i>
                        保存
                      </button>
                      <button class="btn btn-secondary" @click="previewContent">
                        <i class="fas fa-eye"></i>
                        预览
                      </button>
                      <button class="btn btn-danger" @click="cancelEdit">
                        <i class="fas fa-times"></i>
                        取消
                      </button>
                    </div>
                  </div>
                </div>
                
                <!-- 子栏目导航 -->
                <div class="intro-subnav">
                  <button 
                    v-for="section in introSections" 
                    :key="section.id"
                    :class="['subnav-item', { 'active': activeSection === section.id }]"
                    @click="setActiveSection(section.id)"
                  >
                    <i class="fas fa-file-alt" style="margin-right: 8px;"></i>
                    {{ section.title }}
                  </button>
                  <button 
                    class="subnav-item subnav-add" 
                    @click="addNewSection"
                    v-if="isEditMode"
                  >
                    <i class="fas fa-plus"></i>
                    添加栏目
                  </button>
                </div>
                
                <!-- 内容区域 -->
                <div class="intro-content">
                  <!-- 富文本编辑器（编辑模式） -->
                  <div v-if="isEditMode" class="editor-container">
                    <RichTextEditor 
                      v-model="activeSectionContent"
                      :placeholder="'请输入' + getActiveSectionTitle() + '内容...'"
                      @blur="handleEditorBlur"
                      ref="richTextEditor"
                    />
                  </div>
                  
                  <!-- 内容展示（预览模式） -->
                  <div v-else class="preview-container">
                    <div class="preview-header">
                      <h3 class="preview-title">{{ getActiveSectionTitle() }}</h3>
                      <button 
                        class="btn btn-sm btn-outline" 
                        @click="isEditMode = true"
                        v-if="!isEditMode"
                      >
                        <i class="fas fa-edit"></i>
                        编辑
                      </button>
                    </div>
                    <div 
                        class="preview-content" 
                         v-html='activeSectionContent || "<div class=\"empty-content\"><i class=\"fas fa-edit\"></i><p>暂无内容，点击编辑按钮开始编写</p></div>"'
                    ></div>
                  </div>
                </div>
                
                <!-- 自定义子栏目管理 -->
                <div class="custom-sections" v-if="isEditMode">
                  <h4 class="sections-title">
                    <i class="fas fa-cog" style="margin-right: 8px;"></i>
                    自定义子栏目管理
                  </h4>
                  <p class="sections-description">
                    您可以在这里添加、删除或调整子栏目的顺序。每个子栏目都可以独立编辑内容。
                  </p>
                  <div class="sections-list">
                    <div 
                      v-for="section in introSections" 
                      :key="section.id"
                      class="section-item"
                      :class="{ 'active-section': activeSection === section.id }"
                    >
                      <div class="section-info">
                        <div class="section-order">{{ section.order }}</div>
                        <div class="section-content">
                          <input 
                            type="text" 
                            v-model="section.title"
                            class="section-title-input"
                            placeholder="栏目名称"
                            @keyup.enter="saveContent"
                          />
                          <div class="section-stats">
                            <span class="section-stat">
                              <i class="fas fa-font"></i>
                              {{ getContentLength(section.content) }} 字
                            </span>
                            <span class="section-stat">
                              <i class="fas fa-history"></i>
                              {{ formatDate(section.updatedAt || section.createdAt) }}
                            </span>
                          </div>
                        </div>
                      </div>
                      <div class="section-actions">
                        <button 
                          class="section-btn section-btn-edit"
                          @click="setActiveSection(section.id)"
                          :title="'编辑 ' + section.title"
                        >
                          <i class="fas fa-edit"></i>
                        </button>
                        <button 
                          class="section-btn section-btn-up"
                          @click="moveSectionUp(section.id)"
                          :disabled="section.order === 1"
                          title="上移"
                        >
                          <i class="fas fa-arrow-up"></i>
                        </button>
                        <button 
                          class="section-btn section-btn-down"
                          @click="moveSectionDown(section.id)"
                          :disabled="section.order === introSections.length"
                          title="下移"
                        >
                          <i class="fas fa-arrow-down"></i>
                        </button>
                        <button 
                          class="section-btn section-btn-delete"
                          @click="deleteSection(section.id)"
                          v-if="introSections.length > 1"
                          title="删除"
                        >
                          <i class="fas fa-trash"></i>
                        </button>
                      </div>
                    </div>
                  </div>
                  <div class="sections-footer">
                    <button class="btn btn-outline" @click="addNewSection">
                      <i class="fas fa-plus"></i>
                      添加新栏目
                    </button>
                    <div class="sections-tips">
                      <i class="fas fa-lightbulb"></i>
                      提示：建议将课程介绍分为多个子栏目，便于学生阅读和理解
                    </div>
                  </div>
                </div>
              </section>
              
              <!-- 实训资源区域 -->
              <section v-if="activeNav === 'practice'" class="course-practice-section">
                <div class="section-header">
                  <h2 class="section-title">实训资源</h2>
                  <p class="section-description">虚拟仿真实验资源，支持在线操作和练习</p>
                </div>
                <div class="practice-grid">
                  <div class="practice-card" v-for="resource in practiceResources" :key="resource.id">
                    <div class="practice-icon">
                      <i :class="resource.icon"></i>
                    </div>
                    <div class="practice-content">
                      <h3>{{ resource.title }}</h3>
                      <p>{{ resource.description }}</p>
                      <div class="practice-meta">
                        <span class="meta-item">
                          <i class="fas fa-clock"></i>
                          {{ resource.duration }}
                        </span>
                        <span class="meta-item">
                          <i class="fas fa-download"></i>
                          {{ resource.downloads }} 次下载
                        </span>
                      </div>
                      <button class="btn btn-primary" @click="handlePracticeResourceClick(resource)">
                        开始实训
                      </button>
                    </div>
                  </div>
                </div>
              </section>
              
              <!-- 课件资源区域 -->
              <section v-if="activeNav === 'materials'" class="course-materials-section">
                <div class="section-header">
                  <h2 class="section-title">课件资源</h2>
                  <p class="section-description">课程相关文档、PPT、视频等学习资料</p>
                </div>
                <div class="materials-list">
                  <div class="material-item" v-for="material in courseMaterials" :key="material.id">
                    <div class="material-icon">
                      <i :class="material.icon"></i>
                    </div>
                    <div class="material-info">
                      <h3>{{ material.title }}</h3>
                      <p>{{ material.description }}</p>
                      <div class="material-meta">
                        <span class="meta-item">
                          <i class="fas fa-file-alt"></i>
                          {{ material.format }}
                        </span>
                        <span class="meta-item">
                          <i class="fas fa-weight"></i>
                          {{ material.size }}
                        </span>
                        <span class="meta-item">
                          <i class="fas fa-calendar"></i>
                          {{ material.date }}
                        </span>
                      </div>
                    </div>
                    <div class="material-actions">
                      <button class="btn btn-outline" @click="handlePreviewMaterial(material)">
                        <i class="fas fa-eye"></i>
                        预览
                      </button>
                      <button class="btn btn-primary" @click="handleDownloadMaterial(material)">
                        <i class="fas fa-download"></i>
                        下载
                      </button>
                    </div>
                  </div>
                </div>
              </section>

              <!-- 作业考试区域 -->
<section v-if="activeNav === 'assignments'" class="course-assignments-section">
  <div class="section-header">
    <div>
      <h2 class="section-title">作业考试</h2>
      <p class="section-description">查看教师发布的作业任务与考试任务，记录完成情况与成绩（静态示例）</p>
    </div>
    <div class="section-actions">
      <div class="filter-tabs">
        <button
          v-for="tab in assignmentTabs"
          :key="tab.id"
          :class="['tab-btn', { active: activeAssignmentTab === tab.id }]"
          @click="setAssignmentTab(tab.id)"
        >
          {{ tab.label }}
        </button>
      </div>

      <select v-model="assignmentTypeFilter" class="filter-select">
        <option value="">全部类型</option>
        <option value="homework">作业</option>
        <option value="exam">考试</option>
      </select>

      <select v-model="assignmentStatusFilter" class="filter-select">
        <option value="">全部状态</option>
        <option value="not_started">未开始</option>
        <option value="ongoing">进行中</option>
        <option value="submitted">已提交</option>
        <option value="graded">已评分</option>
        <option value="expired">已截止</option>
      </select>

      <button class="btn btn-outline" @click="refreshAssignments">
        <i class="fas fa-sync-alt"></i>
        刷新
      </button>
    </div>
  </div>

  <!-- 概览卡片 -->
  <div class="assignment-overview">
    <div class="overview-card">
      <div class="overview-icon icon-blue"><i class="fas fa-clipboard-list"></i></div>
      <div class="overview-info">
        <div class="overview-value">{{ assignmentOverview.total }}</div>
        <div class="overview-label">全部任务</div>
      </div>
    </div>
    <div class="overview-card">
      <div class="overview-icon icon-orange"><i class="fas fa-hourglass-half"></i></div>
      <div class="overview-info">
        <div class="overview-value">{{ assignmentOverview.ongoing }}</div>
        <div class="overview-label">进行中</div>
      </div>
    </div>
    <div class="overview-card">
      <div class="overview-icon icon-green"><i class="fas fa-check-circle"></i></div>
      <div class="overview-info">
        <div class="overview-value">{{ assignmentOverview.graded }}</div>
        <div class="overview-label">已评分</div>
      </div>
    </div>
    <div class="overview-card">
      <div class="overview-icon icon-red"><i class="fas fa-exclamation-circle"></i></div>
      <div class="overview-info">
        <div class="overview-value">{{ assignmentOverview.expiringSoon }}</div>
        <div class="overview-label">临近截止</div>
      </div>
    </div>
  </div>

  <!-- 列表 -->
  <div class="assignment-list">
    <div v-for="a in filteredAssignments" :key="a.id" class="assignment-card">
      <div class="assignment-left">
        <div class="assignment-type" :class="a.type">
          <i :class="a.type === 'homework' ? 'fas fa-tasks' : 'fas fa-pen-nib'"></i>
          {{ a.type === 'homework' ? '作业' : '考试' }}
        </div>

        <div class="assignment-main">
          <h3 class="assignment-title">{{ a.title }}</h3>
          <p class="assignment-desc">{{ a.desc }}</p>

          <div class="assignment-meta">
            <span class="meta-item"><i class="far fa-calendar"></i> 发布：{{ a.publishAt }}</span>
            <span class="meta-item"><i class="fas fa-stopwatch"></i> 截止：{{ a.deadline }}</span>
            <span class="meta-item"><i class="fas fa-layer-group"></i> 权重：{{ a.weight }}%</span>
            <span class="meta-item"><i class="far fa-file-alt"></i> 提交：{{ a.submitType }}</span>
          </div>

          <div class="assignment-tags">
            <span v-for="t in a.tags" :key="t" class="tag-chip small">
              <i class="fas fa-tag"></i>{{ t }}
            </span>
          </div>
        </div>
      </div>

      <div class="assignment-right">
        <div class="assignment-status" :class="a.status">
          {{ getAssignmentStatusText(a.status) }}
        </div>

        <div class="score-box" v-if="a.status === 'graded'">
          <div class="score-value">{{ a.score }}</div>
          <div class="score-label">得分 / {{ a.fullScore }}</div>
        </div>

        <div class="score-box pending" v-else>
          <div class="score-value">--</div>
          <div class="score-label">暂无成绩</div>
        </div>

        <div class="assignment-actions">
          <button class="btn btn-outline" @click="viewAssignment(a)">
            <i class="fas fa-eye"></i> 查看
          </button>
          <button class="btn btn-primary" @click="doAssignmentAction(a)">
            <i class="fas fa-paper-plane"></i>
            {{ getAssignmentActionText(a.status) }}
          </button>
        </div>
      </div>
    </div>

    <div v-if="filteredAssignments.length === 0" class="empty-state">
      <div class="empty-icon"><i class="fas fa-tasks"></i></div>
      <h3 class="empty-title">暂无匹配任务</h3>
      <p class="empty-description">请调整类型/状态筛选后再试。</p>
    </div>
  </div>
</section>

<!-- 课程评论区域 -->
<section v-if="activeNav === 'comments'" class="course-comments-section">
  <div class="section-header">
    <div>
      <h2 class="section-title">课程评论</h2>
      <p class="section-description">发表评论或提问，与老师同学交流（静态示例）</p>
    </div>
    <div class="section-actions">
      <div class="search-box">
        <i class="fas fa-search"></i>
        <input v-model="commentSearch" type="text" placeholder="搜索评论内容/用户名/标签..." />
      </div>

      <select v-model="commentFilter" class="filter-select">
        <option value="all">全部</option>
        <option value="review">评价</option>
        <option value="question">提问</option>
        <option value="answered">已回复</option>
      </select>

      <button class="btn btn-primary" @click="openCommentComposer">
        <i class="fas fa-plus"></i>
        发表
      </button>
    </div>
  </div>

  <!-- 评分概览 -->
  <div class="comment-overview">
    <div class="rating-card">
      <div class="rating-left">
        <div class="rating-score">{{ ratingOverview.avg }}</div>
        <div class="rating-stars">
          <i v-for="i in 5" :key="i" :class="i <= Math.round(ratingOverview.avg) ? 'fas fa-star' : 'far fa-star'"></i>
        </div>
        <div class="rating-meta">
          共 {{ ratingOverview.total }} 条 · 好评率 {{ ratingOverview.goodRate }}%
        </div>
      </div>
      <div class="rating-right">
        <div class="bar-row" v-for="row in ratingOverview.distribution" :key="row.star">
          <span class="bar-label">{{ row.star }}星</span>
          <div class="bar">
            <div class="bar-fill" :style="{ width: row.percent + '%' }"></div>
          </div>
          <span class="bar-percent">{{ row.percent }}%</span>
        </div>
      </div>
    </div>

    <div class="qa-tip-card">
      <div class="qa-tip-title"><i class="fas fa-lightbulb"></i> 提问建议</div>
      <ul class="tips">
        <li>描述包含：章节/现象/复现步骤</li>
        <li>可附：截图/日志/关键参数</li>
        <li>解决后可标记“已解决”</li>
      </ul>
    </div>
  </div>

  <!-- 评论列表 -->
  <div class="comment-list">
    <div v-for="c in filteredComments" :key="c.id" class="comment-card">
      <div class="comment-avatar">
        <img :src="c.avatar" :alt="c.user" />
      </div>

      <div class="comment-body">
        <div class="comment-header">
          <div class="comment-user">
            <span class="user-name">{{ c.user }}</span>
            <span class="user-badge" v-if="c.role">{{ c.role }}</span>
            <span class="dot">·</span>
            <span class="comment-time">{{ c.time }}</span>
          </div>

          <div class="comment-type" :class="c.type">
            <i :class="c.type === 'review' ? 'fas fa-star' : 'fas fa-question-circle'"></i>
            {{ c.type === 'review' ? '评价' : '提问' }}
          </div>
        </div>

        <div class="comment-rating" v-if="c.type === 'review'">
          <i v-for="i in 5" :key="i" :class="i <= c.star ? 'fas fa-star' : 'far fa-star'"></i>
          <span class="rating-text">{{ c.star }}.0</span>
        </div>

        <p class="comment-content">{{ c.content }}</p>

        <div class="comment-tags">
          <span v-for="t in c.tags" :key="t" class="tag-chip small">
            <i class="fas fa-hashtag"></i>{{ t }}
          </span>
        </div>

        <!-- 回复区（静态） -->
        <div v-if="c.reply" class="comment-reply">
          <div class="reply-title"><i class="fas fa-reply"></i> 回复</div>
          <div class="reply-box">
            <div class="reply-meta">
              <span class="reply-user">{{ c.reply.user }}</span>
              <span class="dot">·</span>
              <span class="reply-time">{{ c.reply.time }}</span>
            </div>
            <div class="reply-content">{{ c.reply.content }}</div>
          </div>
        </div>

        <div class="comment-actions">
          <button class="btn btn-outline" @click="likeComment(c)">
            <i class="far fa-thumbs-up"></i> 赞同 ({{ c.likes }})
          </button>
          <button class="btn btn-outline" @click="replyComment(c)">
            <i class="far fa-comment-dots"></i> 回复
          </button>
          <button class="btn btn-primary" v-if="c.type === 'question'" @click="markSolved(c)">
            <i class="fas fa-check"></i> 标记解决
          </button>
        </div>
      </div>
    </div>

    <div v-if="filteredComments.length === 0" class="empty-state">
      <div class="empty-icon"><i class="fas fa-comments"></i></div>
      <h3 class="empty-title">暂无匹配评论</h3>
      <p class="empty-description">请调整筛选条件或关键词。</p>
    </div>
  </div>
</section>

<!-- 数据统计区域 -->
<section v-if="activeNav === 'statistics'" class="course-statistics-section">
  <div class="section-header">
    <div>
      <h2 class="section-title">数据统计</h2>
      <p class="section-description">学习行为与成绩概览，帮助了解学习情况（静态示例）</p>
    </div>
    <div class="section-actions">
      <select v-model="statsRange" class="filter-select">
        <option value="7">近 7 天</option>
        <option value="30">近 30 天</option>
        <option value="90">近 90 天</option>
      </select>
      <button class="btn btn-outline" @click="exportStats">
        <i class="fas fa-file-export"></i>
        导出
      </button>
    </div>
  </div>

  <!-- 顶部指标 -->
  <div class="stats-kpi-grid">
    <div class="kpi-card">
      <div class="kpi-icon icon-blue"><i class="fas fa-user-graduate"></i></div>
      <div class="kpi-main">
        <div class="kpi-value">{{ statsKpi.learners }}</div>
        <div class="kpi-label">学习人数</div>
      </div>
      <div class="kpi-trend up"><i class="fas fa-arrow-up"></i> {{ statsKpi.learnersTrend }}%</div>
    </div>

    <div class="kpi-card">
      <div class="kpi-icon icon-green"><i class="fas fa-chart-line"></i></div>
      <div class="kpi-main">
        <div class="kpi-value">{{ statsKpi.avgProgress }}%</div>
        <div class="kpi-label">平均进度</div>
      </div>
      <div class="kpi-trend up"><i class="fas fa-arrow-up"></i> {{ statsKpi.progressTrend }}%</div>
    </div>

    <div class="kpi-card">
      <div class="kpi-icon icon-orange"><i class="fas fa-award"></i></div>
      <div class="kpi-main">
        <div class="kpi-value">{{ statsKpi.avgScore }}</div>
        <div class="kpi-label">平均成绩</div>
      </div>
      <div class="kpi-trend down"><i class="fas fa-arrow-down"></i> {{ statsKpi.scoreTrend }}%</div>
    </div>

    <div class="kpi-card">
      <div class="kpi-icon icon-purple"><i class="fas fa-stopwatch"></i></div>
      <div class="kpi-main">
        <div class="kpi-value">{{ statsKpi.studyHours }}</div>
        <div class="kpi-label">学习时长（小时）</div>
      </div>
      <div class="kpi-trend up"><i class="fas fa-arrow-up"></i> {{ statsKpi.hoursTrend }}%</div>
    </div>
  </div>

  <!-- 中间：学习节奏 + 能力画像（静态条形/进度） -->
  <div class="stats-mid-grid">
    <div class="stats-card">
      <div class="stats-card-title"><i class="fas fa-calendar-week"></i> 学习节奏</div>
      <div class="week-bars">
        <div v-for="d in weeklyStudy" :key="d.day" class="week-bar-item">
          <div class="wb-top">
            <span class="wb-day">{{ d.day }}</span>
            <span class="wb-val">{{ d.minutes }} min</span>
          </div>
          <div class="wb-bar">
            <div class="wb-fill" :style="{ width: d.percent + '%' }"></div>
          </div>
        </div>
      </div>
    </div>

    <div class="stats-card">
      <div class="stats-card-title"><i class="fas fa-bullseye"></i> 能力画像</div>
      <div class="skill-list">
        <div v-for="s in skillRadar" :key="s.name" class="skill-item">
          <div class="skill-head">
            <span class="skill-name">{{ s.name }}</span>
            <span class="skill-score">{{ s.score }}/100</span>
          </div>
          <div class="skill-bar">
            <div class="skill-fill" :style="{ width: s.score + '%' }"></div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <!-- 底部：成绩分布 + 热门资源（静态） -->
  <div class="stats-bottom-grid">
    <div class="stats-card">
      <div class="stats-card-title"><i class="fas fa-chart-pie"></i> 成绩分布</div>
      <div class="dist-list">
        <div v-for="g in scoreDistribution" :key="g.range" class="dist-item">
          <div class="dist-left">
            <span class="dist-range">{{ g.range }}</span>
            <span class="dist-count">{{ g.count }} 人</span>
          </div>
          <div class="dist-bar">
            <div class="dist-fill" :style="{ width: g.percent + '%' }"></div>
          </div>
          <div class="dist-percent">{{ g.percent }}%</div>
        </div>
      </div>
    </div>

    <div class="stats-card">
      <div class="stats-card-title"><i class="fas fa-fire"></i> 热门资源</div>
      <div class="hot-resource-list">
        <div v-for="r in hotResources" :key="r.id" class="hot-resource-item">
          <div class="hot-resource-icon"><i :class="r.icon"></i></div>
          <div class="hot-resource-info">
            <div class="hot-resource-title">{{ r.title }}</div>
            <div class="hot-resource-meta">{{ r.type }} · {{ r.views }} 次查看</div>
          </div>
          <button class="btn btn-outline" @click="openHotResource(r)">
            <i class="fas fa-eye"></i> 查看
          </button>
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
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import MobileMenu from '@/components/layout/MobileMenu.vue'
import CourseCard from '@/components/common/CourseCard.vue'
import RichTextEditor from '@/components/common/RichTextEditor.vue'

const router = useRouter()
const route = useRoute()

// 响应式数据
const isMobileMenuOpen = ref(false)
const activeNav = ref('info') // 'info' 或 'intro' 或 'practice' 或 'materials'
const activeSection = ref('background')
const isEditMode = ref(false)
const courseProgress = ref(65)
const completedLessons = ref(26)
const totalLessons = ref(40)
const showCourseList = ref(true) // 默认显示课程列表
const selectedCategory = ref('')
const selectedLevel = ref('')
const richTextEditor = ref(null)

// 从路由props获取参数
const props = defineProps({
  showCourseList: {
    type: Boolean,
    default: true
  },
  courseId: {
    type: String,
    default: null
  }
})

// 所有课程数据
const allCourses = ref([
  {
    id: 1,
    title: '工业机器人仿真与编程',
    subtitle: '掌握工业机器人仿真与编程的核心技术，通过虚拟仿真环境进行实践训练',
    category: '智能制造',
    level: '中级',
    cover: 'https://images.unsplash.com/photo-1581094794329-c8112a89af12?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80',
    image: 'https://images.unsplash.com/photo-1581094794329-c8112a89af12?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '学习工业机器人基础操作、轨迹规划与编程技术，通过虚拟仿真环境进行实践训练。',
    hours: 48,
    students: 356,
    rating: 4.8,
    instructor: '张教授',
    principal: '张教授',
    semester: '2024年春季学期',
    likes: 256,
    favorites: 189,
    software: ['RobotStudio', 'ABB Robot', 'Fanuc Roboguide', 'Digital Twin'],
    teachers: [
      {
        id: 1,
        name: '张教授',
        title: '课程负责人',
        department: '机械工程学院',
        avatar: 'https://randomuser.me/api/portraits/men/32.jpg',
        expertise: ['工业机器人', '智能制造', '运动控制']
      },
      {
        id: 2,
        name: '李副教授',
        title: '主讲教师',
        department: '自动化学院',
        avatar: 'https://randomuser.me/api/portraits/women/44.jpg',
        expertise: ['机器人控制', '运动规划', '仿真技术']
      },
      {
        id: 3,
        name: '王工程师',
        title: '企业导师',
        department: 'ABB机器人公司',
        avatar: 'https://randomuser.me/api/portraits/men/67.jpg',
        expertise: ['机器人应用', '系统集成', '现场调试']
      }
    ]
  },
  {
    id: 2,
    title: '自动化生产线仿真',
    subtitle: '掌握自动化生产线设计与仿真技术',
    category: '自动化',
    level: '中级',
    cover: 'https://images.unsplash.com/photo-1563013544-824ae1b704d3?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80',
    image: 'https://images.unsplash.com/photo-1563013544-824ae1b704d3?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '掌握自动化生产线设计与仿真技术，学习PLC编程与系统集成方法。',
    hours: 36,
    students: 289,
    rating: 4.7,
    instructor: '李副教授',
    principal: '李副教授',
    semester: '2024年春季学期',
    likes: 189,
    favorites: 124,
    software: ['PLC编程', '工业网络', 'SCADA'],
    teachers: [
      {
        id: 1,
        name: '李副教授',
        title: '课程负责人',
        department: '自动化学院',
        avatar: 'https://randomuser.me/api/portraits/women/44.jpg',
        expertise: ['自动化控制', 'PLC编程', '系统集成']
      }
    ]
  },
  {
    id: 3,
    title: '数字孪生技术应用',
    subtitle: '学习数字孪生技术的原理与应用',
    category: '数字孪生',
    level: '高级',
    cover: 'https://images.unsplash.com/photo-1620712943543-bcc4688e7485?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80',
    image: 'https://images.unsplash.com/photo-1620712943543-bcc4688e7485?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '学习数字孪生技术的原理与应用，掌握虚拟工厂建模与仿真分析方法。',
    hours: 40,
    students: 215,
    rating: 4.9,
    instructor: '王工程师',
    principal: '王工程师',
    semester: '2024年春季学期',
    likes: 312,
    favorites: 201,
    software: ['TwinCAT', 'Unity', '工业互联网'],
    teachers: [
      {
        id: 1,
        name: '王工程师',
        title: '课程负责人',
        department: '数字孪生研究院',
        avatar: 'https://randomuser.me/api/portraits/men/67.jpg',
        expertise: ['数字孪生', '虚拟仿真', '数据分析']
      }
    ]
  },
  {
    id: 4,
    title: 'PLC编程与应用',
    subtitle: '全面学习PLC编程技术',
    category: '自动化',
    level: '初级',
    cover: 'https://images.unsplash.com/photo-1629654291660-3c98113a0438?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80',
    image: 'https://images.unsplash.com/photo-1629654291660-3c98113a0438?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '全面学习PLC编程技术，掌握工业自动化控制系统的设计与调试。',
    hours: 32,
    students: 412,
    rating: 4.6,
    instructor: '赵工程师',
    principal: '赵工程师',
    semester: '2024年春季学期',
    likes: 178,
    favorites: 95,
    software: ['西门子STEP7', '三菱GX Works'],
    teachers: [
      {
        id: 1,
        name: '赵工程师',
        title: '课程负责人',
        department: '电气工程学院',
        avatar: 'https://randomuser.me/api/portraits/men/45.jpg',
        expertise: ['PLC编程', '电气控制', '自动化系统']
      }
    ]
  },
  {
    id: 5,
    title: '机器视觉技术',
    subtitle: '学习机器视觉系统的原理与应用',
    category: '人工智能',
    level: '中级',
    cover: 'https://images.unsplash.com/photo-1555255707-c07966088b7b?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80',
    image: 'https://images.unsplash.com/photo-1555255707-c07966088b7b?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '学习机器视觉系统的原理与应用，掌握图像处理和识别技术。',
    hours: 44,
    students: 198,
    rating: 4.7,
    instructor: '钱教授',
    principal: '钱教授',
    semester: '2024年春季学期',
    likes: 234,
    favorites: 167,
    software: ['OpenCV', 'Halcon', 'VisionPro'],
    teachers: [
      {
        id: 1,
        name: '钱教授',
        title: '课程负责人',
        department: '计算机学院',
        avatar: 'https://randomuser.me/api/portraits/men/28.jpg',
        expertise: ['机器视觉', '图像处理', '模式识别']
      }
    ]
  },
  {
    id: 6,
    title: '虚拟调试技术',
    subtitle: '掌握虚拟调试技术在智能制造中的应用',
    category: '智能制造',
    level: '高级',
    cover: 'https://images.unsplash.com/photo-1581092335397-9583efc430a9?ixlib=rb-4.0.3&auto=format&fit=crop&w=1200&q=80',
    image: 'https://images.unsplash.com/photo-1581092335397-9583efc430a9?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
    description: '掌握虚拟调试技术在智能制造中的应用，减少现场调试时间和成本。',
    hours: 38,
    students: 156,
    rating: 4.8,
    instructor: '孙教授',
    principal: '孙教授',
    semester: '2024年春季学期',
    likes: 198,
    favorites: 132,
    software: ['Process Simulate', 'Tecnomatix', 'VR调试工具'],
    teachers: [
      {
        id: 1,
        name: '孙教授',
        title: '课程负责人',
        department: '制造工程学院',
        avatar: 'https://randomuser.me/api/portraits/men/52.jpg',
        expertise: ['虚拟调试', '智能制造', '工业仿真']
      }
    ]
  }
])

// 当前显示的课程
const currentCourse = ref(allCourses.value[0])

// 侧边导航
const sideNav = ref([
  { id: 'info', label: '课程信息', icon: 'fas fa-info-circle', badge: null },
  { id: 'intro', label: '课程介绍', icon: 'fas fa-book-open', badge: null },
  { id: 'practice', label: '实训资源', icon: 'fas fa-laptop-code', badge: 3 },
  { id: 'materials', label: '课件资源', icon: 'fas fa-folder-open', badge: 12 },
  { id: 'assignments', label: '作业考试', icon: 'fas fa-tasks', badge: 2 },
  { id: 'comments', label: '课程评论', icon: 'fas fa-comments', badge: 15 },
  { id: 'statistics', label: '数据统计', icon: 'fas fa-chart-bar', badge: null }
])

// 课程介绍子栏目
const introSections = ref([
  { 
    id: 'background', 
    title: '课程背景', 
    order: 1,
    content: `<h1>课程背景</h1>
<p>随着工业4.0和智能制造的快速发展，工业机器人在现代制造业中的应用越来越广泛。本课程旨在帮助学生掌握工业机器人的仿真与编程技术，为未来智能制造领域培养专业人才。</p>
<h2>行业发展需求</h2>
<p>近年来，随着技术的进步和产业升级，工业机器人行业呈现出以下发展趋势：</p>
<ul>
<li><strong>自动化程度提高</strong>：越来越多的制造企业开始引入自动化生产线</li>
<li><strong>智能化发展</strong>：人工智能技术与机器人技术深度融合</li>
<li><strong>应用场景扩展</strong>：从传统汽车制造向更多行业扩展</li>
</ul>
<h2>教学目标</h2>
<p>通过本课程的学习，学生将能够：</p>
<ol>
<li>理解工业机器人的基本原理和结构组成</li>
<li>掌握主流仿真软件的使用方法</li>
<li>独立完成简单的机器人工作站搭建与编程</li>
<li>了解机器人在智能制造中的应用场景</li>
</ol>`,
    createdAt: '2024-01-15',
    updatedAt: '2024-03-10'
  },
  { 
    id: 'objectives', 
    title: '课程目标', 
    order: 2,
    content: `<h1>课程目标</h1>
<h2>知识与技能目标</h2>
<p>通过本课程的学习，学生将掌握以下知识与技能：</p>
<ul>
<li><strong>工业机器人基础知识</strong>：了解机器人的分类、结构和工作原理</li>
<li><strong>仿真软件操作</strong>：熟练使用RobotStudio等主流仿真软件</li>
<li><strong>编程能力</strong>：掌握机器人轨迹规划和编程方法</li>
<li><strong>系统集成</strong>：了解机器人工作站的系统集成技术</li>
</ul>
<h2>能力培养目标</h2>
<p>本课程注重学生以下能力的培养：</p>
<ol>
<li><strong>实践操作能力</strong>：通过大量实践训练，提升动手能力</li>
<li><strong>问题解决能力</strong>：培养分析和解决实际工程问题的能力</li>
<li><strong>创新能力</strong>：鼓励学生在项目中提出创新解决方案</li>
<li><strong>团队协作能力</strong>：通过团队项目培养协作精神</li>
</ol>
<h2>职业素养目标</h2>
<p>培养学生具备以下职业素养：</p>
<ul>
<li>严谨的科学态度</li>
<li>良好的工程伦理</li>
<li>持续学习的能力</li>
<li>安全意识与规范意识</li>
</ul>`,
    createdAt: '2024-01-15',
    updatedAt: '2024-03-10'
  },
  { 
    id: 'features', 
    title: '课程特色', 
    order: 3,
    content: `<h1>课程特色</h1>
<h2>理论与实践相结合</h2>
<p>本课程采用"理论讲授 + 实践操作"的教学模式，确保学生既能理解理论知识，又能掌握实践技能。</p>
<h2>项目驱动式教学</h2>
<p>通过实际项目案例，让学生在实践中学习，提升问题解决能力。</p>
<h2>虚拟实验室</h2>
<p>提供在线虚拟实验环境，学生可以随时随地开展实验，突破时间和空间限制。</p>
<h2>行业专家授课</h2>
<p>邀请企业工程师参与教学，确保教学内容紧贴实际需求。</p>
<h2>技能认证体系</h2>
<p>完成课程学习并通过考核，可获得行业认可的技能证书。</p>`,
    createdAt: '2024-01-15',
    updatedAt: '2024-03-10'
  },
  { 
    id: 'audience', 
    title: '适用对象', 
    order: 4,
    content: `<h1>适用对象</h1>
<p>本课程适用于以下人群：</p>
<h2>在校学生</h2>
<ul>
<li>机械工程、自动化、智能制造等相关专业的本科生</li>
<li>相关专业的研究生</li>
<li>对机器人技术感兴趣的其他专业学生</li>
</ul>
<h2>在职人员</h2>
<ul>
<li>从事机器人相关工作的工程师和技术人员</li>
<li>希望转行到智能制造领域的职场人士</li>
<li>需要提升技能的企业管理人员</li>
</ul>
<h2>其他人员</h2>
<ul>
<li>对工业机器人技术感兴趣的爱好者</li>
<li>职业培训机构的学员</li>
<li>希望了解机器人技术的创业者</li>
</ul>`,
    createdAt: '2024-01-15',
    updatedAt: '2024-03-10'
  }
])

// 实训资源
const practiceResources = ref([
  {
    id: 1,
    title: '机器人基本操作实训',
    description: '学习工业机器人的基本操作方法和安全规范，掌握示教器使用技巧。',
    icon: 'fas fa-robot',
    duration: '2小时',
    downloads: 156
  },
  {
    id: 2,
    title: '轨迹规划仿真实验',
    description: '通过仿真软件进行机器人轨迹规划练习，掌握路径优化方法。',
    icon: 'fas fa-route',
    duration: '3小时',
    downloads: 89
  },
  {
    id: 3,
    title: '虚拟工作站搭建',
    description: '学习在虚拟环境中搭建完整的机器人工作站，包括布局设计和系统集成。',
    icon: 'fas fa-cubes',
    duration: '4小时',
    downloads: 67
  },
  {
    id: 4,
    title: '编程调试实战',
    description: '通过实际案例进行机器人编程调试练习，掌握故障排查方法。',
    icon: 'fas fa-code',
    duration: '3小时',
    downloads: 112
  }
])

// 课件资源
const courseMaterials = ref([
  {
    id: 1,
    title: '工业机器人基础课件',
    description: '包含工业机器人基本原理、结构组成和分类的详细讲解。',
    icon: 'fas fa-file-powerpoint',
    format: 'PPT',
    size: '25.3 MB',
    date: '2024-03-01'
  },
  {
    id: 2,
    title: 'RobotStudio操作手册',
    description: 'ABB RobotStudio仿真软件的详细操作指南和使用技巧。',
    icon: 'fas fa-file-pdf',
    format: 'PDF',
    size: '18.7 MB',
    date: '2024-02-28'
  },
  {
    id: 3,
    title: '编程实例视频教程',
    description: '包含10个实际编程案例的视频教程，涵盖常见应用场景。',
    icon: 'fas fa-file-video',
    format: 'MP4',
    size: '356 MB',
    date: '2024-03-05'
  },
  {
    id: 4,
    title: '实验指导书',
    description: '8个实验项目的详细指导书，包含实验步骤和考核要求。',
    icon: 'fas fa-file-word',
    format: 'DOC',
    size: '12.4 MB',
    date: '2024-02-25'
  },
  {
    id: 5,
    title: '习题集与答案',
    description: '包含各章节习题和详细答案解析，供学生练习和自测。',
    icon: 'fas fa-file-alt',
    format: 'PDF',
    size: '8.9 MB',
    date: '2024-03-02'
  }
])

// 相关课程
const relatedCourses = ref([
  {
    id: 2,
    title: '自动化生产线仿真',
    category: '自动化',
    image: 'https://images.unsplash.com/photo-1563013544-824ae1b704d3?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80',
    rating: 4.7
  },
  {
    id: 3,
    title: '数字孪生技术应用',
    category: '数字孪生',
    image: 'https://images.unsplash.com/photo-1620712943543-bcc4688e7485?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80',
    rating: 4.9
  },
  {
    id: 4,
    title: 'PLC编程与应用',
    category: '自动化',
    image: 'https://images.unsplash.com/photo-1629654291660-3c98113a0438?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80',
    rating: 4.6
  }
])

// =========================
// 作业考试（静态）
// =========================
const activeAssignmentTab = ref('all') // all / todo / done
const assignmentTypeFilter = ref('')
const assignmentStatusFilter = ref('')

const assignmentTabs = ref([
  { id: 'all', label: '全部' },
  { id: 'todo', label: '待完成' },
  { id: 'done', label: '已完成' }
])

const assignments = ref([
  {
    id: 1,
    type: 'homework',
    status: 'ongoing',
    title: '作业 1：机器人基本操作与安全规范',
    desc: '完成示教器基础操作，提交操作过程截图与关键步骤说明。',
    publishAt: '2024-03-10',
    deadline: '2024-03-24 23:59',
    weight: 15,
    submitType: '文档 + 截图',
    tags: ['安全', '示教器', '入门'],
    score: null,
    fullScore: 100
  },
  {
    id: 2,
    type: 'exam',
    status: 'graded',
    title: '阶段测验：轨迹规划基础',
    desc: '覆盖目标点、速度参数、过渡区设置与碰撞检查基础知识。',
    publishAt: '2024-03-12',
    deadline: '2024-03-18 21:00',
    weight: 20,
    submitType: '在线答题',
    tags: ['轨迹规划', '测验'],
    score: 86,
    fullScore: 100
  },
  {
    id: 3,
    type: 'homework',
    status: 'submitted',
    title: '作业 2：轨迹平滑与节拍优化',
    desc: '完成一条 Pick&Place 轨迹并进行平滑优化，提交仿真文件与说明。',
    publishAt: '2024-03-15',
    deadline: '2024-03-28 23:59',
    weight: 25,
    submitType: '文件 + 说明',
    tags: ['平滑', '节拍', '优化'],
    score: null,
    fullScore: 100
  },
  {
    id: 4,
    type: 'exam',
    status: 'not_started',
    title: '期中考试：工作站搭建与系统集成（模拟）',
    desc: '静态示例：考察工作站布局、工具/工件坐标、I/O 逻辑理解。',
    publishAt: '2024-03-20',
    deadline: '2024-04-02 20:00',
    weight: 40,
    submitType: '在线答题',
    tags: ['工作站', '系统集成'],
    score: null,
    fullScore: 100
  }
])

const assignmentOverview = computed(() => {
  const total = assignments.value.length
  const ongoing = assignments.value.filter(a => a.status === 'ongoing').length
  const graded = assignments.value.filter(a => a.status === 'graded').length
  // 简单静态：用 not_started + ongoing 里的一部分当“临近截止”
  const expiringSoon = assignments.value.filter(a => ['ongoing', 'not_started'].includes(a.status)).length >= 2 ? 2 : 1
  return { total, ongoing, graded, expiringSoon }
})

const filteredAssignments = computed(() => {
  let list = [...assignments.value]

  // tab
  if (activeAssignmentTab.value === 'todo') {
    list = list.filter(a => !['graded'].includes(a.status))
  } else if (activeAssignmentTab.value === 'done') {
    list = list.filter(a => ['submitted', 'graded'].includes(a.status))
  }

  // type
  if (assignmentTypeFilter.value) {
    list = list.filter(a => a.type === assignmentTypeFilter.value)
  }

  // status
  if (assignmentStatusFilter.value) {
    list = list.filter(a => a.status === assignmentStatusFilter.value)
  }

  // 排序：进行中/未开始在前
  const order = { ongoing: 1, not_started: 2, submitted: 3, graded: 4, expired: 5 }
  list.sort((a, b) => (order[a.status] || 99) - (order[b.status] || 99))

  return list
})

const setAssignmentTab = (tabId) => {
  activeAssignmentTab.value = tabId
}

const getAssignmentStatusText = (status) => {
  const map = {
    not_started: '未开始',
    ongoing: '进行中',
    submitted: '已提交',
    graded: '已评分',
    expired: '已截止'
  }
  return map[status] || '未知'
}

const getAssignmentActionText = (status) => {
  if (status === 'not_started') return '开始'
  if (status === 'ongoing') return '提交'
  if (status === 'submitted') return '查看提交'
  if (status === 'graded') return '查看详情'
  return '查看'
}

const refreshAssignments = () => {
  alert('刷新作业/考试列表（静态示例）')
}

const viewAssignment = (a) => {
  alert(`查看任务（静态示例）：${a.title}`)
}

const doAssignmentAction = (a) => {
  alert(`操作（静态示例）：${getAssignmentActionText(a.status)} - ${a.title}`)
}

// =========================
// 课程评论（静态）
// =========================
const commentSearch = ref('')
const commentFilter = ref('all') // all / review / question / answered

const ratingOverview = ref({
  avg: 4.8,
  total: 15,
  goodRate: 92,
  distribution: [
    { star: 5, percent: 78 },
    { star: 4, percent: 16 },
    { star: 3, percent: 4 },
    { star: 2, percent: 1 },
    { star: 1, percent: 1 }
  ]
})

const comments = ref([
  {
    id: 1,
    type: 'review',
    user: '张同学',
    role: '学生',
    avatar: 'https://randomuser.me/api/portraits/men/22.jpg',
    time: '2024-03-22 19:10',
    star: 5,
    content: '课程节奏很清晰，实训案例贴近工程实际，RobotStudio 的讲解很细。',
    tags: ['案例', '实训', '清晰'],
    likes: 12,
    reply: {
      user: '张教授',
      time: '2024-03-22 20:05',
      content: '谢谢反馈！后续会继续补充更多行业案例与常见错误排查。'
    }
  },
  {
    id: 2,
    type: 'question',
    user: '李同学',
    role: '学生',
    avatar: 'https://randomuser.me/api/portraits/women/18.jpg',
    time: '2024-03-21 10:02',
    star: null,
    content: '轨迹拐点处抖动明显，zone/圆弧参数该怎么设置比较合理？',
    tags: ['轨迹', '平滑', 'zone'],
    likes: 6,
    reply: {
      user: '李副教授',
      time: '2024-03-21 11:20',
      content: '先确保关键点姿态一致，再逐步增大 zone 值观察轨迹过渡效果，避免过大导致越界。'
    }
  },
  {
    id: 3,
    type: 'review',
    user: '王同学',
    role: '学生',
    avatar: 'https://randomuser.me/api/portraits/men/45.jpg',
    time: '2024-03-18 16:30',
    star: 4,
    content: '内容很实用，建议增加更多“碰撞检查”案例与常见坑的汇总。',
    tags: ['建议', '碰撞检查'],
    likes: 8,
    reply: null
  }
])

const filteredComments = computed(() => {
  let list = [...comments.value]

  // filter
  if (commentFilter.value === 'review') list = list.filter(c => c.type === 'review')
  if (commentFilter.value === 'question') list = list.filter(c => c.type === 'question')
  if (commentFilter.value === 'answered') list = list.filter(c => !!c.reply)

  // search
  if (commentSearch.value) {
    const q = commentSearch.value.toLowerCase()
    list = list.filter(c =>
      c.content.toLowerCase().includes(q) ||
      c.user.toLowerCase().includes(q) ||
      c.tags.some(t => t.toLowerCase().includes(q))
    )
  }

  // 简单排序：有回复优先 + 点赞高优先
  list.sort((a, b) => {
    if (!!a.reply !== !!b.reply) return a.reply ? -1 : 1
    return (b.likes || 0) - (a.likes || 0)
  })

  return list
})

const openCommentComposer = () => {
  alert('发表评论/提问（静态示例）')
}

const likeComment = (c) => {
  c.likes++
}

const replyComment = (c) => {
  alert(`回复（静态示例）：${c.user}`)
}

const markSolved = (c) => {
  alert('标记解决（静态示例）')
}

// =========================
// 数据统计（静态）
// =========================
const statsRange = ref('30')

const statsKpi = computed(() => {
  // 不同区间给一点不同数据（纯展示）
  if (statsRange.value === '7') {
    return { learners: 86, learnersTrend: 6, avgProgress: 42, progressTrend: 4, avgScore: 84, scoreTrend: 1, studyHours: 268, hoursTrend: 8 }
  }
  if (statsRange.value === '90') {
    return { learners: 356, learnersTrend: 12, avgProgress: 67, progressTrend: 9, avgScore: 86, scoreTrend: 2, studyHours: 1830, hoursTrend: 15 }
  }
  return { learners: 256, learnersTrend: 9, avgProgress: 65, progressTrend: 6, avgScore: 85, scoreTrend: 3, studyHours: 980, hoursTrend: 11 }
})

const weeklyStudy = computed(() => {
  const base = statsRange.value === '7' ? [40, 55, 35, 60, 45, 70, 50] : [30, 46, 38, 52, 44, 58, 41]
  const max = Math.max(...base)
  const days = ['周一', '周二', '周三', '周四', '周五', '周六', '周日']
  return base.map((m, i) => ({
    day: days[i],
    minutes: m,
    percent: Math.round((m / max) * 100)
  }))
})

const skillRadar = computed(() => {
  // 静态画像
  if (statsRange.value === '7') {
    return [
      { name: '基础操作', score: 72 },
      { name: '轨迹规划', score: 66 },
      { name: '工作站搭建', score: 58 },
      { name: '碰撞检查', score: 61 },
      { name: '编程调试', score: 63 }
    ]
  }
  if (statsRange.value === '90') {
    return [
      { name: '基础操作', score: 86 },
      { name: '轨迹规划', score: 82 },
      { name: '工作站搭建', score: 78 },
      { name: '碰撞检查', score: 80 },
      { name: '编程调试', score: 79 }
    ]
  }
  return [
    { name: '基础操作', score: 80 },
    { name: '轨迹规划', score: 76 },
    { name: '工作站搭建', score: 70 },
    { name: '碰撞检查', score: 73 },
    { name: '编程调试', score: 72 }
  ]
})

const scoreDistribution = computed(() => {
  // 静态分布
  const dist = statsRange.value === '7'
    ? [
        { range: '90-100', count: 18, percent: 21 },
        { range: '80-89', count: 34, percent: 40 },
        { range: '70-79', count: 22, percent: 26 },
        { range: '60-69', count: 9, percent: 11 },
        { range: '<60', count: 3, percent: 2 }
      ]
    : [
        { range: '90-100', count: 72, percent: 28 },
        { range: '80-89', count: 118, percent: 46 },
        { range: '70-79', count: 48, percent: 19 },
        { range: '60-69', count: 14, percent: 6 },
        { range: '<60', count: 4, percent: 1 }
      ]
  return dist
})

const hotResources = ref([
  { id: 1, title: 'RobotStudio操作手册', type: 'PDF', views: 824, icon: 'fas fa-file-pdf' },
  { id: 2, title: '编程实例视频教程', type: 'MP4', views: 690, icon: 'fas fa-file-video' },
  { id: 3, title: '实验指导书', type: 'DOC', views: 502, icon: 'fas fa-file-word' }
])

const exportStats = () => {
  alert('导出统计数据（静态示例）')
}

const openHotResource = (r) => {
  alert(`打开热门资源（静态示例）：${r.title}`)
}


// 计算属性
const filteredCourses = computed(() => {
  return allCourses.value.filter(course => {
    const categoryMatch = !selectedCategory.value || course.category === selectedCategory.value
    const levelMatch = !selectedLevel.value || course.level === selectedLevel.value
    return categoryMatch && levelMatch
  })
})

const activeSectionContent = computed({
  get() {
    const section = introSections.value.find(s => s.id === activeSection.value)
    return section ? section.content : ''
  },
  set(value) {
    const section = introSections.value.find(s => s.id === activeSection.value)
    if (section) {
      section.content = value
      section.updatedAt = new Date().toISOString().split('T')[0] // 更新日期
    }
  }
})

// 监听路由变化
watch(() => route.query.courseId, (newCourseId) => {
  if (newCourseId) {
    // 如果有课程ID查询参数，显示该课程详情
    showCourseList.value = false
    const course = allCourses.value.find(c => c.id.toString() === newCourseId)
    if (course) {
      currentCourse.value = course
    }
  } else if (route.path === '/course-center') {
    // 如果没有课程ID且是课程中心路径，显示课程列表
    showCourseList.value = true
  }
})

// 初始化
onMounted(() => {
  // 根据props设置初始显示模式
  showCourseList.value = props.showCourseList
  
  // 如果有课程ID，查找并显示该课程
  if (props.courseId) {
    const course = allCourses.value.find(c => c.id.toString() === props.courseId)
    if (course) {
      currentCourse.value = course
      showCourseList.value = false
    }
  }
})

// 方法
const goHome = () => {
  router.push('/')
}

const setActiveNav = (navId) => {
  activeNav.value = navId
}

const setActiveSection = (sectionId) => {
  activeSection.value = sectionId
}

const toggleEditMode = () => {
  isEditMode.value = !isEditMode.value
  if (isEditMode.value && richTextEditor.value) {
    // 切换到编辑模式时，让编辑器获得焦点
    setTimeout(() => {
      richTextEditor.value.focus()
    }, 100)
  }
}

const saveContent = () => {
  alert('课程介绍内容已保存')
  isEditMode.value = false
  
  // 记录保存时间
  const section = introSections.value.find(s => s.id === activeSection.value)
  if (section) {
    section.updatedAt = new Date().toISOString().split('T')[0]
  }
}

const previewContent = () => {
  isEditMode.value = false
}

const cancelEdit = () => {
  isEditMode.value = false
}

const addNewSection = () => {
  const newId = `section-${Date.now()}`
  const newOrder = introSections.value.length + 1
  
  introSections.value.push({
    id: newId,
    title: '新栏目',
    order: newOrder,
    content: '<h1>新栏目</h1><p>请输入内容...</p>',
    createdAt: new Date().toISOString().split('T')[0],
    updatedAt: new Date().toISOString().split('T')[0]
  })
  
  activeSection.value = newId
}

const deleteSection = (sectionId) => {
  if (introSections.value.length <= 1) {
    alert('至少需要保留一个栏目')
    return
  }
  
  const index = introSections.value.findIndex(s => s.id === sectionId)
  if (index > -1) {
    introSections.value.splice(index, 1)
    
    // 重新排序
    introSections.value.forEach((section, idx) => {
      section.order = idx + 1
    })
    
    // 设置第一个栏目为活动栏目
    if (introSections.value.length > 0) {
      activeSection.value = introSections.value[0].id
    }
  }
}

const moveSectionUp = (sectionId) => {
  const index = introSections.value.findIndex(s => s.id === sectionId)
  if (index > 0) {
    // 交换位置
    const temp = introSections.value[index]
    introSections.value[index] = introSections.value[index - 1]
    introSections.value[index - 1] = temp
    
    // 更新order
    introSections.value[index].order = index + 1
    introSections.value[index - 1].order = index
  }
}

const moveSectionDown = (sectionId) => {
  const index = introSections.value.findIndex(s => s.id === sectionId)
  if (index < introSections.value.length - 1) {
    // 交换位置
    const temp = introSections.value[index]
    introSections.value[index] = introSections.value[index + 1]
    introSections.value[index + 1] = temp
    
    // 更新order
    introSections.value[index].order = index + 1
    introSections.value[index + 1].order = index + 2
  }
}

const getActiveSectionTitle = () => {
  const section = introSections.value.find(s => s.id === activeSection.value)
  return section ? section.title : '未知栏目'
}

const handleEditorBlur = () => {
  // 编辑器失去焦点时的处理
  console.log('编辑器失去焦点')
}

const getContentLength = (content) => {
  // 去除HTML标签，计算纯文本长度
  const text = content.replace(/<[^>]*>/g, '')
  return text.length
}

const formatDate = (dateString) => {
  if (!dateString) return '未知时间'
  const date = new Date(dateString)
  return date.toLocaleDateString('zh-CN')
}

// 课程操作
const handleStartCourse = () => {
  alert('开始学习课程')
}

const handleEnterPractice = () => {
  alert('进入仿真实训')
}

const handleEnterDiscussion = () => {
  alert('进入课程讨论')
}

const handleDownloadMaterials = () => {
  alert('下载课程资料')
}

const playIntroVideo = () => {
  alert('播放介绍视频')
}

const handleLike = () => {
  currentCourse.value.likes++
  alert('点赞成功')
}

const handleFavorite = () => {
  currentCourse.value.favorites++
  alert('收藏成功')
}

const handleShare = () => {
  alert('分享课程')
}

// 显示课程详情
const showCourseDetail = (course) => {
  // 确保滚动到顶部
  window.scrollTo({
    top: 0,
    behavior: 'smooth'
  });
  
  // 延迟设置课程并切换到详情模式
  setTimeout(() => {
    currentCourse.value = course
    showCourseList.value = false
    activeNav.value = 'info' // 默认显示课程信息
    isEditMode.value = false // 确保退出编辑模式
    
    // 更新URL，但不刷新页面
    router.push(`/course-center?courseId=${course.id}`)
  }, 100)
}

// 返回课程列表
const goBackToList = () => {
  showCourseList.value = true
  router.push('/course-center')
}

// 实训资源操作
const handlePracticeResourceClick = (resource) => {
  alert(`开始实训: ${resource.title}`)
}

// 课件资源操作
const handlePreviewMaterial = (material) => {
  alert(`预览课件: ${material.title}`)
}

const handleDownloadMaterial = (material) => {
  alert(`下载课件: ${material.title}`)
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
  if (item.id === 'courses') {
    // 如果是课程中心链接，确保显示课程列表
    showCourseList.value = true
    router.push('/course-center')
  } else {
    alert(`跳转到: ${item.label}`)
  }
}
</script>

<style scoped>
/* 课程中心页面样式 */
.course-center {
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

/* 课程列表模式 */
.course-list-mode {
  padding: 30px 0 60px;
}

.course-list-mode .section-header {
  margin-bottom: 40px;
}

.course-list-mode .section-title-wrapper {
  margin-bottom: 20px;
}

.course-list-mode .section-title {
  font-size: 36px;
  font-weight: 700;
  color: #1e293b;
  margin: 0 0 12px 0;
}

.course-list-mode .section-description {
  font-size: 18px;
  color: #64748b;
  margin: 0;
}

.course-filter {
  display: flex;
  align-items: center;
  gap: 16px;
  background-color: #f8fafc;
  padding: 20px;
  border-radius: 12px;
  border: 1px solid #e2e8f0;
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

.filter-stats {
  margin-left: auto;
  font-size: 14px;
  color: #64748b;
  font-weight: 500;
}

.courses-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(360px, 1fr));
  gap: 30px;
}

/* 课程详情模式 - 保持原有的样式 */
.course-detail-mode .course-layout {
  display: grid;
  grid-template-columns: 280px 1fr;
  gap: 30px;
  padding: 30px 0 60px;
}

/* 侧边栏样式 */
.course-sidebar {
  position: sticky;
  top: 100px;
  height: fit-content;
}

.sidebar-header {
  padding: 0 0 16px;
  border-bottom: 1px solid #e2e8f0;
  margin-bottom: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.sidebar-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
}

.btn-back-to-list {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 12px;
  border-radius: 6px;
  background-color: #f1f5f9;
  color: #475569;
  border: 1px solid #e2e8f0;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s;
}

.btn-back-to-list:hover {
  background-color: #e2e8f0;
  color: #3b82f6;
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

/* 课程操作面板 */
.course-actions {
  display: flex;
  flex-direction: column;
  gap: 12px;
  margin-bottom: 30px;
}

.action-btn {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  padding: 14px;
  border-radius: 8px;
  font-weight: 500;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
  border: none;
  outline: none;
}

.action-primary {
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  color: white;
}

.action-primary:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(59, 130, 246, 0.3);
}

.action-secondary {
  background-color: #10b981;
  color: white;
}

.action-secondary:hover {
  background-color: #059669;
  transform: translateY(-2px);
}

.action-outline {
  background-color: white;
  color: #475569;
  border: 1px solid #e2e8f0;
}

.action-outline:hover {
  background-color: #f8fafc;
  border-color: #3b82f6;
  color: #3b82f6;
  transform: translateY(-2px);
}

/* 课程进度 */
.course-progress {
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

/* 相关课程 */
.related-courses {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e2e8f0;
}

.related-title {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 16px 0;
}

.related-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.related-item {
  display: flex;
  gap: 12px;
  cursor: pointer;
  transition: transform 0.2s;
}

.related-item:hover {
  transform: translateX(4px);
}

.related-image {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  overflow: hidden;
  flex-shrink: 0;
}

.related-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.related-info {
  flex: 1;
}

.related-course-title {
  font-size: 14px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 6px 0;
  line-height: 1.3;
}

.related-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.related-category {
  font-size: 12px;
  color: #64748b;
  background-color: #f1f5f9;
  padding: 2px 8px;
  border-radius: 12px;
}

.related-rating {
  font-size: 12px;
  color: #f59e0b;
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 课程主要内容 */
.course-main {
  background-color: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

/* 课程信息区域 */
.course-info-section {
  padding: 30px;
}

.course-header {
  display: grid;
  grid-template-columns: 300px 1fr;
  gap: 30px;
  margin-bottom: 40px;
}

.course-cover {
  position: relative;
  border-radius: 12px;
  overflow: hidden;
  height: 200px;
}

.course-cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.play-video-btn {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 60px;
  height: 60px;
  background-color: rgba(255, 255, 255, 0.9);
  border-radius: 50%;
  border: none;
  color: #3b82f6;
  font-size: 24px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s;
}

.play-video-btn:hover {
  background-color: white;
  transform: translate(-50%, -50%) scale(1.1);
}

.course-status {
  position: absolute;
  top: 12px;
  left: 12px;
}

.status-badge {
  padding: 6px 12px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: 600;
}

.status-ongoing {
  background-color: #3b82f6;
  color: white;
}

.course-header-info {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.course-title-row {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.course-title {
  font-size: 28px;
  font-weight: 700;
  color: #1e293b;
  margin: 0;
  line-height: 1.2;
}

.course-actions-row {
  display: flex;
  gap: 12px;
}

.action-like,
.action-favorite,
.action-share {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 12px;
  border-radius: 6px;
  border: 1px solid #e2e8f0;
  background-color: white;
  color: #64748b;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}

.action-like:hover,
.action-favorite:hover,
.action-share:hover {
  background-color: #f8fafc;
  transform: translateY(-1px);
}

.action-like {
  color: #3b82f6;
}

.action-favorite {
  color: #f59e0b;
}

.course-subtitle {
  font-size: 16px;
  color: #64748b;
  line-height: 1.6;
  margin: 0;
}

.course-meta-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.meta-item i {
  width: 20px;
  color: #3b82f6;
  font-size: 16px;
  text-align: center;
}

.meta-content {
  display: flex;
  flex-direction: column;
}

.meta-label {
  font-size: 12px;
  color: #64748b;
}

.meta-value {
  font-size: 14px;
  font-weight: 500;
  color: #1e293b;
}

.course-software {
  display: flex;
  align-items: center;
  gap: 12px;
}

.software-label {
  font-size: 14px;
  color: #64748b;
  white-space: nowrap;
}

.software-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.software-tag {
  background-color: #f1f5f9;
  color: #475569;
  padding: 6px 12px;
  border-radius: 6px;
  font-size: 12px;
  font-weight: 500;
}

/* 课程入口 */
.course-entrance {
  margin-bottom: 40px;
}

.entrance-title {
  font-size: 20px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 20px 0;
}

.entrance-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.entrance-card {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  cursor: pointer;
  transition: all 0.3s;
  border: 1px solid #e2e8f0;
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
}

.entrance-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
  border-color: #3b82f6;
}

.entrance-icon {
  width: 50px;
  height: 50px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 20px;
  margin-bottom: 12px;
}

.entrance-content h4 {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 8px 0;
}

.entrance-content p {
  font-size: 12px;
  color: #64748b;
  margin: 0;
  line-height: 1.4;
}

/* 教学团队 */
.teaching-team {
  margin-top: 40px;
}

.team-title {
  font-size: 20px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 20px 0;
}

.team-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.teacher-card {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e2e8f0;
  transition: transform 0.3s;
}

.teacher-card:hover {
  transform: translateY(-4px);
}

.teacher-avatar {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  overflow: hidden;
  margin-bottom: 12px;
}

.teacher-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.teacher-info {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.teacher-name {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
}

.teacher-title {
  font-size: 14px;
  color: #3b82f6;
  margin: 0;
}

.teacher-department {
  font-size: 12px;
  color: #64748b;
  margin: 0;
}

.teacher-expertise {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  margin-top: 8px;
}

.expertise-tag {
  background-color: #e2e8f0;
  color: #475569;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 10px;
}

/* 课程介绍区域 */
.course-intro-section {
  padding: 30px;
}

.intro-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 2px solid #e2e8f0;
}

.intro-title {
  font-size: 28px;
  font-weight: 700;
  color: #1e293b;
  margin: 0;
  display: flex;
  align-items: center;
  gap: 12px;
}

.intro-title::before {
  content: '';
  width: 6px;
  height: 28px;
  background: linear-gradient(to bottom, #3b82f6, #8b5cf6);
  border-radius: 3px;
}

.intro-actions {
  display: flex;
  gap: 12px;
}

.edit-mode-actions {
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

.btn-outline {
  background-color: white;
  color: #3b82f6;
  border: 1px solid #3b82f6;
}

.btn-outline:hover {
  background-color: #eff6ff;
  transform: translateY(-2px);
}

.btn-success {
  background-color: #10b981;
  color: white;
}

.btn-success:hover {
  background-color: #059669;
  transform: translateY(-2px);
}

.btn-secondary {
  background-color: #64748b;
  color: white;
}

.btn-secondary:hover {
  background-color: #475569;
  transform: translateY(-2px);
}

.btn-danger {
  background-color: #ef4444;
  color: white;
}

.btn-danger:hover {
  background-color: #dc2626;
  transform: translateY(-2px);
}

.btn-sm {
  padding: 6px 12px;
  font-size: 12px;
}

/* 子栏目导航样式增强 */
.intro-subnav {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 32px;
  padding: 20px;
  background-color: #f8fafc;
  border-radius: 12px;
  border: 1px solid #e2e8f0;
}

.subnav-item {
  display: flex;
  align-items: center;
  padding: 12px 24px;
  border-radius: 8px;
  background-color: white;
  color: #475569;
  border: 1px solid #e2e8f0;
  font-size: 15px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
}

.subnav-item:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
  border-color: #cbd5e1;
  transform: translateY(-2px);
}

.subnav-item.active {
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  color: white;
  border-color: #3b82f6;
  font-weight: 600;
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.3);
}

.subnav-add {
  background-color: white;
  border: 2px dashed #cbd5e1;
  color: #64748b;
}

.subnav-add:hover {
  background-color: #f8fafc;
  border-color: #3b82f6;
  color: #3b82f6;
}

/* 内容区域样式增强 */
.intro-content {
  margin-bottom: 40px;
}

.editor-container {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

.preview-container {
  background-color: white;
  border-radius: 12px;
  padding: 30px;
  border: 1px solid #e2e8f0;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

.preview-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #e2e8f0;
}

.preview-title {
  font-size: 24px;
  font-weight: 600;
  color: #1e293b;
  margin: 0;
}

.preview-content {
  font-size: 15px;
  line-height: 1.8;
  color: #334155;
}

.preview-content h1,
.preview-content h2,
.preview-content h3 {
  color: #1e293b;
  margin-top: 1.5em;
  margin-bottom: 0.8em;
  font-weight: 600;
}

.preview-content h1 {
  font-size: 24px;
  padding-bottom: 12px;
  border-bottom: 2px solid #e2e8f0;
}

.preview-content h2 {
  font-size: 20px;
  padding-left: 8px;
  border-left: 4px solid #3b82f6;
}

.preview-content h3 {
  font-size: 18px;
  color: #475569;
}

.preview-content p {
  margin-bottom: 1.2em;
  text-align: justify;
}

.preview-content ul,
.preview-content ol {
  margin-bottom: 1.5em;
  padding-left: 28px;
}

.preview-content li {
  margin-bottom: 0.6em;
  position: relative;
}

.preview-content ul li::before {
  content: '•';
  color: #3b82f6;
  font-weight: bold;
  position: absolute;
  left: -20px;
}

.preview-content ol {
  counter-reset: list-counter;
}

.preview-content ol li {
  counter-increment: list-counter;
}

.preview-content ol li::before {
  content: counter(list-counter) '.';
  color: #3b82f6;
  font-weight: bold;
  position: absolute;
  left: -25px;
}

.preview-content strong {
  font-weight: 600;
  color: #1e293b;
}

.preview-content a {
  color: #3b82f6;
  text-decoration: none;
  border-bottom: 1px solid transparent;
  transition: all 0.2s;
}

.preview-content a:hover {
  border-bottom-color: #3b82f6;
}

.preview-content img {
  max-width: 100%;
  height: auto;
  border-radius: 8px;
  margin: 20px 0;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.preview-content blockquote {
  border-left: 4px solid #3b82f6;
  padding: 16px 20px;
  margin: 24px 0;
  background-color: #f8fafc;
  border-radius: 0 8px 8px 0;
  font-style: italic;
  color: #475569;
}

.preview-content table {
  width: 100%;
  border-collapse: collapse;
  margin: 24px 0;
  font-size: 14px;
}

.preview-content table th,
.preview-content table td {
  border: 1px solid #e2e8f0;
  padding: 12px 16px;
  text-align: left;
}

.preview-content table th {
  background-color: #f8fafc;
  font-weight: 600;
  color: #1e293b;
}

.preview-content table tr:nth-child(even) {
  background-color: #f8fafc;
}

.empty-content {
  text-align: center;
  padding: 60px 20px;
  color: #94a3b8;
  background-color: #f8fafc;
  border-radius: 8px;
  border: 2px dashed #cbd5e1;
}

.empty-content i {
  font-size: 48px;
  margin-bottom: 20px;
  opacity: 0.5;
}

.empty-content p {
  margin: 0;
  font-size: 16px;
  max-width: 300px;
  margin: 0 auto;
}

/* 自定义子栏目管理样式增强 */
.custom-sections {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 30px;
  border: 1px solid #e2e8f0;
  margin-top: 40px;
}

.sections-title {
  font-size: 20px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 12px 0;
  display: flex;
  align-items: center;
}

.sections-description {
  font-size: 14px;
  color: #64748b;
  margin: 0 0 24px 0;
  line-height: 1.6;
}

.sections-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
  margin-bottom: 24px;
}

.section-item {
  display: flex;
  align-items: center;
  gap: 16px;
  background-color: white;
  border-radius: 10px;
  padding: 16px;
  border: 2px solid #e2e8f0;
  transition: all 0.3s;
}

.section-item:hover {
  border-color: #cbd5e1;
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.08);
}

.section-item.active-section {
  border-color: #3b82f6;
  background-color: #eff6ff;
}

.section-info {
  display: flex;
  align-items: center;
  gap: 16px;
  flex: 1;
}

.section-order {
  width: 36px;
  height: 36px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 600;
  font-size: 16px;
  flex-shrink: 0;
}

.section-content {
  flex: 1;
}

.section-title-input {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  font-size: 16px;
  font-weight: 500;
  color: #1e293b;
  outline: none;
  transition: all 0.2s;
  margin-bottom: 8px;
}

.section-title-input:focus {
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.section-stats {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #64748b;
}

.section-stat {
  display: flex;
  align-items: center;
  gap: 4px;
}

.section-actions {
  display: flex;
  gap: 8px;
}

.section-btn {
  width: 36px;
  height: 36px;
  border-radius: 6px;
  border: 1px solid #e2e8f0;
  background-color: white;
  color: #64748b;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s;
}

.section-btn:hover {
  transform: translateY(-2px);
}

.section-btn-edit:hover {
  background-color: #eff6ff;
  color: #3b82f6;
  border-color: #3b82f6;
}

.section-btn-up:hover {
  background-color: #f0f9ff;
  color: #0ea5e9;
  border-color: #0ea5e9;
}

.section-btn-down:hover {
  background-color: #f0fdf4;
  color: #10b981;
  border-color: #10b981;
}

.section-btn-delete:hover {
  background-color: #fef2f2;
  color: #ef4444;
  border-color: #ef4444;
}

.section-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
  transform: none;
}

.sections-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 20px;
  border-top: 1px solid #e2e8f0;
}

.sections-tips {
  font-size: 13px;
  color: #64748b;
  display: flex;
  align-items: center;
  gap: 8px;
}

.sections-tips i {
  color: #f59e0b;
}

/* 实训资源区域 */
.course-practice-section {
  padding: 30px;
}

.course-practice-section .section-header {
  margin-bottom: 30px;
}

.course-practice-section .section-title {
  font-size: 24px;
  font-weight: 700;
  color: #1e293b;
  margin: 0 0 8px 0;
}

.course-practice-section .section-description {
  font-size: 16px;
  color: #64748b;
  margin: 0;
}

.practice-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 24px;
}

.practice-card {
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 24px;
  border: 1px solid #e2e8f0;
  transition: all 0.3s;
  display: flex;
  flex-direction: column;
}

.practice-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
  border-color: #3b82f6;
}

.practice-icon {
  width: 50px;
  height: 50px;
  background: linear-gradient(135deg, #10b981, #34d399);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 20px;
  margin-bottom: 16px;
}

.practice-content {
  flex: 1;
}

.practice-content h3 {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 12px 0;
}

.practice-content p {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin: 0 0 16px 0;
}

.practice-meta {
  display: flex;
  gap: 16px;
  margin-bottom: 20px;
  font-size: 13px;
  color: #64748b;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 课件资源区域 */
.course-materials-section {
  padding: 30px;
}

.course-materials-section .section-header {
  margin-bottom: 30px;
}

.course-materials-section .section-title {
  font-size: 24px;
  font-weight: 700;
  color: #1e293b;
  margin: 0 0 8px 0;
}

.course-materials-section .section-description {
  font-size: 16px;
  color: #64748b;
  margin: 0;
}

.materials-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.material-item {
  display: flex;
  align-items: center;
  gap: 20px;
  background-color: #f8fafc;
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e2e8f0;
  transition: all 0.3s;
}

.material-item:hover {
  border-color: #3b82f6;
  transform: translateY(-2px);
}

.material-icon {
  width: 50px;
  height: 50px;
  background: linear-gradient(135deg, #8b5cf6, #a78bfa);
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 20px;
  flex-shrink: 0;
}

.material-info {
  flex: 1;
}

.material-info h3 {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin: 0 0 8px 0;
}

.material-info p {
  font-size: 14px;
  color: #64748b;
  margin: 0 0 12px 0;
  line-height: 1.5;
}

.material-meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #64748b;
}

.material-actions {
  display: flex;
  gap: 12px;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .course-detail-mode .course-layout {
    grid-template-columns: 240px 1fr;
    gap: 24px;
  }
  
  .course-header {
    grid-template-columns: 250px 1fr;
  }
  
  .entrance-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .team-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .courses-grid {
    grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  }
  
  .practice-grid {
    grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  }
}

@media (max-width: 992px) {
  .course-detail-mode .course-layout {
    grid-template-columns: 1fr;
  }
  
  .course-sidebar {
    position: static;
  }
  
  .course-header {
    grid-template-columns: 1fr;
  }
  
  .course-cover {
    height: 300px;
  }
  
  .course-list-mode .section-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 20px;
  }
  
  .course-filter {
    flex-direction: column;
    align-items: stretch;
  }
  
  .filter-select {
    width: 100%;
  }
  
  .filter-stats {
    margin-left: 0;
    text-align: center;
  }
  
  .intro-subnav {
    gap: 10px;
  }
  
  .subnav-item {
    padding: 10px 16px;
    font-size: 14px;
  }
  
  .material-item {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .material-actions {
    width: 100%;
    justify-content: flex-end;
  }
}

@media (max-width: 768px) {
  .course-detail-mode .course-layout {
    padding: 20px 0 40px;
  }
  
  .course-info-section,
  .course-intro-section,
  .course-practice-section,
  .course-materials-section {
    padding: 20px;
  }
  
  .course-title {
    font-size: 24px;
  }
  
  .entrance-grid {
    grid-template-columns: 1fr;
  }
  
  .team-grid {
    grid-template-columns: 1fr;
  }
  
  .intro-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }
  
  .intro-actions {
    width: 100%;
  }
  
  .edit-mode-actions {
    width: 100%;
    flex-direction: column;
  }
  
  .btn {
    width: 100%;
  }
  
  .intro-subnav {
    flex-direction: column;
  }
  
  .subnav-item {
    width: 100%;
  }
  
  .course-list-mode {
    padding: 20px 0 40px;
  }
  
  .course-list-mode .section-title {
    font-size: 28px;
  }
  
  .course-list-mode .section-description {
    font-size: 16px;
  }
  
  .courses-grid {
    grid-template-columns: 1fr;
  }
  
  .practice-grid {
    grid-template-columns: 1fr;
  }
  
  .section-item {
    flex-direction: column;
    align-items: stretch;
  }
  
  .section-actions {
    justify-content: center;
  }
  
  .sections-footer {
    flex-direction: column;
    gap: 16px;
  }
}

@media (max-width: 576px) {
  .container {
    padding: 0 16px;
  }
  
  .course-cover {
    height: 200px;
  }
  
  .course-title-row {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
  
  .course-actions-row {
    width: 100%;
    justify-content: flex-start;
  }
  
  .course-meta-grid {
    grid-template-columns: 1fr;
  }
  
  .software-tags {
    flex-wrap: wrap;
  }
  
  .edit-mode-actions .btn {
    flex: 1;
  }
  
  .course-filter {
    padding: 16px;
  }
  
  .material-actions {
    flex-direction: column;
  }
  
  .material-actions .btn {
    width: 100%;
  }
}

/* =======================
   公共：tabs / search（复用你已有btn体系）
======================= */
.section-actions {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.filter-tabs {
  display: flex;
  gap: 8px;
  background-color: #f8fafc;
  border: 1px solid #e2e8f0;
  padding: 6px;
  border-radius: 10px;
}

.tab-btn {
  padding: 8px 14px;
  border-radius: 8px;
  border: 1px solid transparent;
  background-color: transparent;
  color: #475569;
  font-size: 13px;
  font-weight: 600;
  cursor: pointer;
  transition: all .2s;
}

.tab-btn:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
}

.tab-btn.active {
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  color: #fff;
  box-shadow: 0 4px 12px rgba(59, 130, 246, .25);
}

.search-box {
  display: flex;
  align-items: center;
  gap: 10px;
  background-color: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 10px;
  padding: 10px 12px;
  min-width: 260px;
}

.search-box i {
  color: #94a3b8;
}

.search-box input {
  border: none;
  outline: none;
  width: 100%;
  font-size: 14px;
  color: #334155;
}

/* =======================
   作业考试
======================= */
.course-assignments-section {
  padding: 30px;
}

.assignment-overview {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 14px;
  margin: 16px 0 22px;
}

.overview-card {
  display: flex;
  align-items: center;
  gap: 12px;
  background-color: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 16px;
}

.overview-icon {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 18px;
  flex-shrink: 0;
}

.icon-blue { background: linear-gradient(135deg, #3b82f6, #60a5fa); }
.icon-green { background: linear-gradient(135deg, #10b981, #34d399); }
.icon-orange { background: linear-gradient(135deg, #f59e0b, #fbbf24); }
.icon-red { background: linear-gradient(135deg, #ef4444, #fb7185); }
.icon-purple { background: linear-gradient(135deg, #8b5cf6, #a78bfa); }

.overview-value {
  font-size: 22px;
  font-weight: 800;
  color: #1e293b;
  line-height: 1.1;
}

.overview-label {
  margin-top: 4px;
  font-size: 12px;
  color: #64748b;
}

.assignment-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.assignment-card {
  display: grid;
  grid-template-columns: 1fr 320px;
  gap: 18px;
  background-color: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 18px;
  transition: all .2s;
}

.assignment-card:hover {
  border-color: #3b82f6;
  transform: translateY(-2px);
  box-shadow: 0 8px 18px rgba(0,0,0,.06);
}

.assignment-left {
  display: flex;
  gap: 16px;
}

.assignment-type {
  width: 64px;
  height: 64px;
  border-radius: 14px;
  display: flex;
  flex-direction: column;
  gap: 6px;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-weight: 800;
  font-size: 12px;
  flex-shrink: 0;
}

.assignment-type.homework { background: linear-gradient(135deg, #3b82f6, #8b5cf6); }
.assignment-type.exam { background: linear-gradient(135deg, #10b981, #34d399); }

.assignment-main {
  flex: 1;
  min-width: 0;
}

.assignment-title {
  margin: 0 0 8px;
  font-size: 16px;
  font-weight: 800;
  color: #1e293b;
}

.assignment-desc {
  margin: 0 0 10px;
  font-size: 13px;
  color: #64748b;
  line-height: 1.7;
}

.assignment-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 14px;
  font-size: 12px;
  color: #64748b;
  margin-bottom: 10px;
}

.assignment-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-chip.small {
  padding: 5px 9px;
  font-size: 11px;
}

.assignment-right {
  background-color: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 14px;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.assignment-status {
  font-size: 12px;
  font-weight: 800;
  padding: 6px 10px;
  border-radius: 999px;
  border: 1px solid #e2e8f0;
  color: #475569;
  background-color: #f8fafc;
  width: fit-content;
}

.assignment-status.ongoing { background-color: #eff6ff; border-color: #dbeafe; color: #1e40af; }
.assignment-status.not_started { background-color: #f1f5f9; border-color: #e2e8f0; color: #334155; }
.assignment-status.submitted { background-color: #fff7ed; border-color: #fed7aa; color: #9a3412; }
.assignment-status.graded { background-color: #dcfce7; border-color: #bbf7d0; color: #166534; }
.assignment-status.expired { background-color: #fef2f2; border-color: #fecaca; color: #991b1b; }

.score-box {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 12px;
  background-color: #f8fafc;
}

.score-box.pending {
  background-color: #f1f5f9;
}

.score-value {
  font-size: 22px;
  font-weight: 900;
  color: #1e293b;
  line-height: 1.1;
}

.score-label {
  margin-top: 4px;
  font-size: 12px;
  color: #64748b;
}

.assignment-actions {
  display: flex;
  gap: 10px;
  justify-content: flex-end;
}

.assignment-actions .btn {
  padding: 8px 12px;
  font-size: 13px;
}

/* =======================
   课程评论
======================= */
.course-comments-section {
  padding: 30px;
}

.comment-overview {
  display: grid;
  grid-template-columns: 1fr 320px;
  gap: 16px;
  margin: 16px 0 22px;
}

.rating-card {
  display: grid;
  grid-template-columns: 220px 1fr;
  gap: 16px;
  background-color: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 18px;
}

.rating-score {
  font-size: 36px;
  font-weight: 900;
  color: #1e293b;
  line-height: 1;
}

.rating-stars {
  margin-top: 10px;
  color: #f59e0b;
  display: flex;
  gap: 6px;
}

.rating-meta {
  margin-top: 10px;
  font-size: 13px;
  color: #64748b;
}

.bar-row {
  display: grid;
  grid-template-columns: 40px 1fr 46px;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
}

.bar {
  height: 10px;
  background-color: #e2e8f0;
  border-radius: 999px;
  overflow: hidden;
}

.bar-fill {
  height: 100%;
  background: linear-gradient(90deg, #3b82f6, #8b5cf6);
  border-radius: 999px;
}

.bar-label, .bar-percent {
  font-size: 12px;
  color: #64748b;
}

.qa-tip-card {
  background-color: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 16px;
}

.qa-tip-title {
  font-size: 14px;
  font-weight: 900;
  color: #1e293b;
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 10px;
}

.comment-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.comment-card {
  display: flex;
  gap: 14px;
  background-color: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 18px;
  transition: all .2s;
}

.comment-card:hover {
  border-color: #3b82f6;
  transform: translateY(-2px);
  box-shadow: 0 8px 18px rgba(0,0,0,.06);
}

.comment-avatar {
  width: 46px;
  height: 46px;
  border-radius: 999px;
  overflow: hidden;
  flex-shrink: 0;
}

.comment-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.comment-body {
  flex: 1;
  min-width: 0;
}

.comment-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.comment-user {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}

.user-name {
  font-weight: 900;
  color: #1e293b;
}

.user-badge {
  font-size: 12px;
  padding: 3px 8px;
  border-radius: 999px;
  background-color: #eff6ff;
  border: 1px solid #dbeafe;
  color: #1e40af;
  font-weight: 800;
}

.comment-time {
  font-size: 12px;
  color: #64748b;
}

.comment-type {
  font-size: 12px;
  font-weight: 900;
  padding: 6px 10px;
  border-radius: 999px;
  border: 1px solid #e2e8f0;
  background-color: #fff;
  color: #475569;
  display: flex;
  align-items: center;
  gap: 6px;
}

.comment-type.review { background-color: #fff7ed; border-color: #fed7aa; color: #9a3412; }
.comment-type.question { background-color: #eff6ff; border-color: #dbeafe; color: #1e40af; }

.comment-rating {
  color: #f59e0b;
  display: flex;
  gap: 6px;
  align-items: center;
  margin-bottom: 10px;
}

.rating-text {
  font-size: 12px;
  color: #64748b;
  font-weight: 800;
}

.comment-content {
  margin: 0 0 10px;
  color: #475569;
  line-height: 1.8;
  font-size: 14px;
}

.comment-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
}

.comment-reply {
  margin-top: 10px;
  border-left: 4px solid #3b82f6;
  padding-left: 12px;
}

.reply-title {
  font-size: 12px;
  color: #3b82f6;
  font-weight: 900;
  display: flex;
  align-items: center;
  gap: 6px;
  margin-bottom: 8px;
}

.reply-box {
  background-color: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 12px;
}

.reply-meta {
  font-size: 12px;
  color: #64748b;
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 8px;
}

.reply-user {
  font-weight: 900;
  color: #1e293b;
}

.reply-content {
  font-size: 13px;
  color: #475569;
  line-height: 1.7;
}

.comment-actions {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
}

/* =======================
   数据统计
======================= */
.course-statistics-section {
  padding: 30px;
}

.stats-kpi-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 14px;
  margin: 16px 0 22px;
}

.kpi-card {
  background-color: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 16px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.kpi-icon {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 18px;
  flex-shrink: 0;
}

.kpi-main {
  flex: 1;
}

.kpi-value {
  font-size: 22px;
  font-weight: 900;
  color: #1e293b;
  line-height: 1.1;
}

.kpi-label {
  margin-top: 4px;
  font-size: 12px;
  color: #64748b;
}

.kpi-trend {
  font-size: 12px;
  font-weight: 900;
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 6px 10px;
  border-radius: 999px;
  border: 1px solid #e2e8f0;
  background-color: #fff;
}

.kpi-trend.up { color: #166534; background-color: #dcfce7; border-color: #bbf7d0; }
.kpi-trend.down { color: #991b1b; background-color: #fef2f2; border-color: #fecaca; }

.stats-mid-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
  margin-bottom: 16px;
}

.stats-bottom-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.stats-card {
  background-color: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 16px;
}

.stats-card-title {
  font-size: 14px;
  font-weight: 900;
  color: #1e293b;
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}

.week-bars {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.week-bar-item .wb-top {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #64748b;
  margin-bottom: 6px;
}

.wb-bar {
  height: 10px;
  background-color: #e2e8f0;
  border-radius: 999px;
  overflow: hidden;
}

.wb-fill {
  height: 100%;
  background: linear-gradient(90deg, #3b82f6, #8b5cf6);
  border-radius: 999px;
}

.skill-item {
  margin-bottom: 12px;
}

.skill-head {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #64748b;
  margin-bottom: 6px;
}

.skill-name {
  font-weight: 900;
  color: #334155;
}

.skill-bar {
  height: 10px;
  background-color: #e2e8f0;
  border-radius: 999px;
  overflow: hidden;
}

.skill-fill {
  height: 100%;
  background: linear-gradient(90deg, #10b981, #34d399);
  border-radius: 999px;
}

.dist-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.dist-item {
  display: grid;
  grid-template-columns: 120px 1fr 50px;
  gap: 10px;
  align-items: center;
}

.dist-left {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.dist-range {
  font-weight: 900;
  color: #334155;
  font-size: 12px;
}

.dist-count {
  font-size: 12px;
  color: #64748b;
}

.dist-bar {
  height: 10px;
  background-color: #e2e8f0;
  border-radius: 999px;
  overflow: hidden;
}

.dist-fill {
  height: 100%;
  background: linear-gradient(90deg, #f59e0b, #fbbf24);
  border-radius: 999px;
}

.dist-percent {
  font-size: 12px;
  color: #64748b;
  text-align: right;
  font-weight: 800;
}

.hot-resource-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.hot-resource-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  background-color: #fff;
}

.hot-resource-icon {
  width: 40px;
  height: 40px;
  border-radius: 12px;
  background: linear-gradient(135deg, #8b5cf6, #a78bfa);
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.hot-resource-info {
  flex: 1;
  min-width: 0;
}

.hot-resource-title {
  font-weight: 900;
  color: #1e293b;
  font-size: 13px;
  margin-bottom: 4px;
}

.hot-resource-meta {
  font-size: 12px;
  color: #64748b;
}

/* =======================
   响应式
======================= */
@media (max-width: 1200px) {
  .assignment-overview,
  .stats-kpi-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  .assignment-card {
    grid-template-columns: 1fr;
  }
  .comment-overview {
    grid-template-columns: 1fr;
  }
  .stats-mid-grid,
  .stats-bottom-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .search-box {
    min-width: 100%;
  }
  .assignment-actions {
    justify-content: flex-start;
    flex-wrap: wrap;
  }
  .rating-card {
    grid-template-columns: 1fr;
  }
}

</style>