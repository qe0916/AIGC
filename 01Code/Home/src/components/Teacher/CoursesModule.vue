<template>
  <div class="bg-white rounded-lg shadow-sm border border-gray-100 min-h-[600px]">
    <!-- 课程列表视图 -->
    <div v-if="!showDetail">
      <!-- 顶部操作区 -->
      <div class="p-6 border-b border-gray-100">
        <div class="flex flex-col md:flex-row md:items-center md:justify-between gap-4">
          <h3 class="text-xl font-semibold text-gray-800">我的课程</h3>
          <el-button 
            type="primary" 
            icon="el-icon-plus" 
            size="large" 
            @click="isCreateCourseOpen = true"
            class="w-[180px]"
          >
            新建教学课堂
          </el-button>
        </div>
        
        <!-- 筛选栏 -->
        <div class="mt-6 grid grid-cols-1 md:grid-cols-3 gap-4">
          <el-select
            v-model="filterStatus"
            placeholder="课程状态"
            class="w-full"
          >
            <el-option label="全部状态" value=""></el-option>
            <el-option label="进行中" value="ongoing"></el-option>
            <el-option label="已结束" value="ended"></el-option>
          </el-select>
          
          <el-select
            v-model="filterType"
            placeholder="课程类型"
            class="w-full"
          >
            <el-option label="全部类型" value=""></el-option>
            <el-option label="视频课程" value="video"></el-option>
            <el-option label="仿真课程" value="simulation"></el-option>
          </el-select>
          
          <el-input
            v-model="searchKeyword"
            placeholder="搜索课程名称"
            prefix="el-icon-search"
            class="w-full"
          ></el-input>
        </div>
      </div>
      
      <!-- 课程列表 -->
      <div class="p-6">
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          <el-card
            v-for="course in filteredCourses"
            :key="course.id"
            class="overflow-hidden hover:shadow-lg transition-all duration-300 cursor-pointer"
            @click="$emit('open-detail', course)"
          >
            <div class="relative h-48">
              <img :src="course.coverImage" alt="课程封面" class="w-full h-full object-cover">
              <el-tag :type="course.type === 'video' ? 'primary' : 'success'" class="absolute top-3 left-3">
                {{ course.type === 'video' ? '视频课程' : '仿真课程' }}
              </el-tag>
              <el-tag :type="course.status === 'ongoing' ? 'success' : 'info'" class="absolute top-3 right-3">
                {{ course.status === 'ongoing' ? '进行中' : '已结束' }}
              </el-tag>
            </div>
            
            <div class="p-4">
              <h4 class="text-lg font-semibold mb-2 line-clamp-1">{{ course.name }}</h4>
              <div class="flex text-sm text-gray-500 mb-3">
                <span class="mr-4">{{ course.teacher }}</span>
                <span>{{ course.studentCount }}人学习</span>
              </div>
              <div class="flex justify-between items-center">
                <div class="flex items-center">
                  <el-rate :value="course.rating" disabled :max="5" show-score text-color="#666" score-template="{value}"></el-rate>
                </div>
                <span class="text-sm text-gray-500">{{ course.createTime }}</span>
              </div>
            </div>
          </el-card>
        </div>
        
        <div v-if="filteredCourses.length === 0" class="flex flex-col items-center justify-center py-12">
          <el-empty description="暂无课程数据" />
          <el-button 
            type="primary" 
            icon="el-icon-plus" 
            size="small" 
            @click="isCreateCourseOpen = true"
            class="mt-4"
          >
            立即创建课程
          </el-button>
        </div>
      </div>
    </div>
    
    <!-- 课程详情视图 -->
    <div v-if="showDetail">
      <!-- 顶部操作栏 -->
      <div class="p-6 border-b border-gray-100 flex justify-between items-center">
        <el-button 
          type="default" 
          icon="el-icon-arrow-left" 
          @click="$emit('back-list')"
          class="mr-4"
        >
          返回课程列表
        </el-button>
        <div>
          <el-button type="primary" @click="isEditing = true" v-if="!isEditing">
            编辑课程信息
          </el-button>
          <el-button type="success" @click="saveCourseInfo" v-if="isEditing">
            保存
          </el-button>
          <el-button @click="cancelEdit" v-if="isEditing" class="ml-2">
            取消
          </el-button>
        </div>
      </div>
      
      <!-- 课程详情内容 -->
      <div class="p-6">
        <el-tabs v-model="activeDetailTab" type="card" class="mb-6">
          <el-tab-pane label="课程信息" name="info"></el-tab-pane>
          <el-tab-pane label="课程介绍" name="introduction"></el-tab-pane>
          <el-tab-pane label="课程内容" name="content"></el-tab-pane>
          <el-tab-pane label="教学团队" name="team"></el-tab-pane>
          <el-tab-pane label="课程资源" name="resources"></el-tab-pane>
          <el-tab-pane label="作业考试" name="exams"></el-tab-pane>
          <el-tab-pane label="数据统计" name="stats"></el-tab-pane>
          <el-tab-pane v-if="currentCourse.type === 'video'" label="课程图谱" name="graph"></el-tab-pane>
          <el-tab-pane v-if="currentCourse.type === 'video'" label="教学互动" name="interaction"></el-tab-pane>
        </el-tabs>
        
        <!-- 1. 课程信息 -->
        <div v-if="activeDetailTab === 'info'">
          <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
            <div class="md:col-span-1">
              <el-upload
                class="cover-upload"
                action="#"
                :file-list="coverFileList"
                :before-upload="handleCoverUpload"
                list-type="picture-card"
                :disabled="!isEditing"
              >
                <img v-if="currentCourse.coverImage" :src="currentCourse.coverImage" class="w-full h-64 object-cover rounded-lg shadow-sm" alt="课程封面">
                <div v-else class="w-full h-64 flex items-center justify-center border-dashed border-gray-300 rounded-lg">
                  <i class="el-icon-plus text-3xl text-gray-400"></i>
                </div>
              </el-upload>
              <div class="text-sm text-gray-500 mt-2">支持JPG/PNG，建议尺寸800x400</div>
            </div>
            
            <div class="md:col-span-2 space-y-4">
              <el-form :model="courseForm" label-width="120px" label-position="left" class="bg-gray-50 p-4 rounded-lg">
                <el-form-item label="课程名称">
                  <el-input v-model="courseForm.name" :disabled="!isEditing" class="rounded-lg"></el-input>
                </el-form-item>
                <el-form-item label="课程类型">
                  <el-select v-model="courseForm.type" :disabled="!isEditing" class="rounded-lg">
                    <el-option label="视频课程" value="video"></el-option>
                    <el-option label="仿真课程" value="simulation"></el-option>
                  </el-select>
                </el-form-item>
                <el-form-item label="所属学院">
                  <el-input v-model="courseForm.college" :disabled="!isEditing" class="rounded-lg"></el-input>
                </el-form-item>
                <el-form-item label="所属专业">
                  <el-input v-model="courseForm.major" :disabled="!isEditing" class="rounded-lg"></el-input>
                </el-form-item>
                <el-form-item label="课程负责人">
                  <el-input v-model="courseForm.teacher" :disabled="!isEditing" class="rounded-lg"></el-input>
                </el-form-item>
                <el-form-item label="学生人数">
                  <el-input v-model="courseForm.studentCount" disabled class="rounded-lg"></el-input>
                </el-form-item>
                <el-form-item label="邀请码">
                  <div class="flex items-center">
                    <el-input v-model="courseForm.inviteCode" disabled class="flex-1 rounded-lg"></el-input>
                    <el-button type="primary" icon="el-icon-copy-document" @click="copyInviteCode" class="ml-2 rounded-lg">复制</el-button>
                  </div>
                </el-form-item>
              </el-form>
            </div>
          </div>
        </div>
        
        <!-- 2. 课程介绍 -->
        <div v-if="activeDetailTab === 'introduction'">
          <div v-if="!isEditing" class="space-y-8 p-6 bg-gray-50 rounded-lg">
            <div>
              <h3 class="text-xl font-bold text-gray-800 flex items-center mb-4">
                <i class="el-icon-info text-primary mr-2"></i>课程简介
              </h3>
              <p class="text-gray-700 leading-relaxed">
                {{ currentCourse.introduction || '本课程聚焦人工智能生成内容（AIGC）的核心技术与实践应用，涵盖文本生成、图像生成、视频生成等全流程技术栈，帮助学习者掌握AIGC领域的基础理论与实战能力。' }}
              </p>
            </div>

            <div>
              <h3 class="text-xl font-bold text-gray-800 flex items-center mb-4">
                <i class="el-icon-target text-primary mr-2"></i>课程目标
              </h3>
              <ul class="space-y-3">
                <li class="flex items-start gap-2">
                  <span class="inline-flex items-center justify-center w-6 h-6 rounded-full bg-primary text-white text-sm mt-0.5">1</span>
                  <span>掌握{{ currentCourse.name }}的核心概念、技术原理与行业应用场景</span>
                </li>
                <li class="flex items-start gap-2">
                  <span class="inline-flex items-center justify-center w-6 h-6 rounded-full bg-primary text-white text-sm mt-0.5">2</span>
                  <span>能够独立完成相关实践项目，具备实际应用能力</span>
                </li>
                <li class="flex items-start gap-2">
                  <span class="inline-flex items-center justify-center w-6 h-6 rounded-full bg-primary text-white text-sm mt-0.5">3</span>
                  <span>了解领域最新技术动态与产业发展趋势，具备技术选型与创新应用能力</span>
                </li>
              </ul>
            </div>

            <div>
              <h3 class="text-xl font-bold text-gray-800 flex items-center mb-4">
                <i class="el-icon-calendar text-primary mr-2"></i>教学计划
              </h3>
              <div class="bg-white p-4 rounded-lg border border-gray-200">
                <p class="mb-2">本课程共计16周，每周2课时理论教学+1课时实践操作，具体安排如下：</p>
                <div class="grid grid-cols-1 md:grid-cols-2 gap-3 mt-3">
                  <div class="flex items-center gap-2 p-2 bg-blue-50 rounded">
                    <i class="el-icon-time text-primary"></i>
                    <span>总课时：{{ currentCourse.chapters?.reduce((sum, item) => sum + item.lessons, 0) || 0 }}课时</span>
                  </div>
                  <div class="flex items-center gap-2 p-2 bg-green-50 rounded">
                    <i class="el-icon-menu text-green-600"></i>
                    <span>章节数：{{ currentCourse.chapters?.length || 0 }}章</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
          
          <div v-if="isEditing">
            <el-input
              v-model="courseForm.introduction"
              type="textarea"
              :rows="10"
              placeholder="请输入课程介绍"
              class="w-full rounded-lg mb-6"
            ></el-input>
            
            <div class="mt-6">
              <h4 class="font-medium mb-2 flex items-center">
                <i class="el-icon-menu text-primary mr-2"></i>课程子栏目设置
              </h4>
              <el-button type="primary" icon="el-icon-plus" @click="addIntroductionSection" class="mb-4">
                添加子栏目
              </el-button>
              
              <div v-for="(section, index) in courseForm.introductionSections" :key="index" class="mt-4 p-4 border border-gray-200 rounded-lg bg-white">
                <el-input
                  v-model="section.title"
                  placeholder="子栏目标题"
                  class="mb-2 rounded-lg"
                ></el-input>
                <el-input
                  v-model="section.content"
                  type="textarea"
                  :rows="5"
                  placeholder="子栏目内容"
                  class="rounded-lg"
                ></el-input>
                <el-button 
                  type="danger" 
                  icon="el-icon-delete" 
                  @click="removeIntroductionSection(index)" 
                  class="mt-2"
                >
                  删除
                </el-button>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 3. 课程内容（章节目录） -->
        <div v-if="activeDetailTab === 'content'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="font-semibold text-lg">章节目录</h4>
            <el-button type="primary" icon="el-icon-plus" size="small" @click="addChapter">
              添加章节
            </el-button>
          </div>
          
          <div class="space-y-4">
            <div 
              v-for="(chapter, chapterIndex) in courseForm.chapters" 
              :key="chapter.id"
              class="border border-gray-200 rounded-lg overflow-hidden hover:shadow-sm transition-shadow"
            >
              <div class="flex justify-between items-center p-4 bg-gray-50">
                <div class="flex items-center">
                  <span class="font-medium text-primary">第{{ chapterIndex + 1 }}章：{{ chapter.name }}</span>
                  <span class="ml-4 text-sm text-gray-500 bg-blue-50 px-2 py-1 rounded">{{ chapter.lessons }}课时</span>
                  <el-progress 
                    :percentage="chapter.progress" 
                    stroke-width="6" 
                    class="ml-4 w-32"
                    :status="chapter.progress === 100 ? 'success' : ''"
                  ></el-progress>
                </div>
                <div>
                  <el-button type="primary" size="small" @click="editChapter(chapterIndex)" class="mr-2">编辑</el-button>
                  <el-button type="default" size="small" @click="addLesson(chapterIndex)" class="mr-2">添加课时</el-button>
                  <el-button type="danger" size="small" @click="removeChapter(chapterIndex)">删除</el-button>
                </div>
              </div>
              
              <div class="p-4 pl-8 border-t border-gray-200">
                <div 
                  v-for="(lesson, lessonIndex) in chapter.lessonsList" 
                  :key="lessonIndex"
                  class="flex justify-between items-center py-2 border-b border-gray-100 last:border-0 hover:bg-gray-50 rounded"
                >
                  <div class="flex items-center">
                    <i class="el-icon-video-play mr-2 text-primary"></i>
                    <span>2.{{ lessonIndex + 1 }} {{ lesson.name || '未命名课时' }}</span>
                  </div>
                  <div class="text-sm text-gray-500">
                    {{ lesson.duration || '0' }}分钟
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 4. 教学团队 -->
        <div v-if="activeDetailTab === 'team'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="font-semibold text-lg">教学团队</h4>
            <el-button type="primary" icon="el-icon-plus" size="small" @click="openAddTeamMember">
              添加成员
            </el-button>
          </div>

          <div class="space-y-6">
            <!-- 团队负责人 -->
            <div class="bg-white p-5 rounded-lg border border-gray-200 shadow-sm">
              <h5 class="font-medium mb-4 flex items-center">
                <i class="el-icon-user-solid text-primary mr-2"></i>团队负责人
              </h5>
              <div class="flex items-center gap-4">
                <el-avatar :size="60" :src="`https://picsum.photos/200/200?random=${currentCourse.id}00`" class="border-2 border-primary"></el-avatar>
                <div class="flex-1">
                  <h6 class="text-lg font-medium">{{ currentCourse.teacher }}</h6>
                  <p class="text-gray-500">{{ currentCourse.college }} | {{ currentCourse.major }}</p>
                  <p class="text-gray-500 mt-1">主讲教师 | 负责课程整体设计与核心教学</p>
                </div>
              </div>
            </div>

            <!-- 其他成员 -->
            <div class="bg-white p-5 rounded-lg border border-gray-200 shadow-sm">
              <h5 class="font-medium mb-4 flex items-center">
                <i class="el-icon-users text-primary mr-2"></i>其他团队成员
              </h5>
              
              <div v-if="courseForm.teamMembers.length === 0" class="py-8 text-center text-gray-500">
                <el-empty description="暂无团队成员" />
              </div>
              
              <div v-else class="grid grid-cols-1 md:grid-cols-2 gap-4">
                <div 
                  v-for="(member, index) in courseForm.teamMembers" 
                  :key="index"
                  class="flex items-center gap-3 p-3 border border-gray-100 rounded-lg hover:bg-gray-50"
                >
                  <el-avatar :size="50" :src="`https://picsum.photos/200/200?random=${currentCourse.id}${index+1}`"></el-avatar>
                  <div class="flex-1">
                    <h6 class="font-medium">{{ member.name }}</h6>
                    <p class="text-sm text-gray-500">{{ member.role }} | {{ member.department }}</p>
                  </div>
                  <el-button 
                    type="danger" 
                    size="small" 
                    icon="el-icon-delete"
                    @click="removeTeamMember(index)"
                  >
                    删除
                  </el-button>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 5. 课程资源 -->
        <div v-if="activeDetailTab === 'resources'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="font-semibold text-lg">课程资源管理</h4>
            <el-button type="primary" icon="el-icon-upload" size="small">
              上传资源
            </el-button>
          </div>

          <el-table 
            :data="courseForm.resourceStats" 
            border 
            style="width: 100%"
            :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
          >
            <el-table-column prop="name" label="资源名称" min-width="200"></el-table-column>
            <el-table-column prop="type" label="资源类型" width="100">
              <template #default="scope">
                <el-tag :type="scope.row.type === 'document' ? 'primary' : 'success'">
                  {{ scope.row.type === 'document' ? '文档' : '视频' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="size" label="大小" width="100"></el-table-column>
            <el-table-column prop="viewCount" label="浏览次数" width="100"></el-table-column>
            <el-table-column prop="downloadCount" label="下载次数" width="100"></el-table-column>
            <el-table-column prop="lastViewTime" label="最后访问时间" width="180"></el-table-column>
            <el-table-column label="操作" width="180">
              <template #default>
                <el-button type="primary" size="small">预览</el-button>
                <el-button type="default" size="small">下载</el-button>
                <el-button type="danger" size="small">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <!-- 6. 作业考试 -->
        <div v-if="activeDetailTab === 'exams'">
          <el-tabs v-model="examTab" type="card" class="mb-6">
            <el-tab-pane label="作业管理" name="homework"></el-tab-pane>
            <el-tab-pane label="考试管理" name="exam"></el-tab-pane>
          </el-tabs>

          <!-- 作业管理 -->
          <div v-if="examTab === 'homework'">
            <div class="flex justify-between items-center mb-6">
              <h4 class="font-semibold text-lg">作业列表</h4>
              <el-button type="primary" icon="el-icon-plus" size="small">发布作业</el-button>
            </div>

            <el-table 
              :data="courseForm.homeworkList" 
              border 
              style="width: 100%"
              :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
            >
              <el-table-column prop="title" label="作业标题" min-width="200"></el-table-column>
              <el-table-column prop="chapter" label="所属章节" width="180"></el-table-column>
              <el-table-column prop="deadline" label="截止时间" width="180"></el-table-column>
              <el-table-column prop="status" label="状态" width="100">
                <template #default="scope">
                  <el-tag :type="scope.row.status === 'ongoing' ? 'success' : 'info'">
                    {{ scope.row.status === 'ongoing' ? '进行中' : '已结束' }}
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="submitCount" label="提交人数" width="100"></el-table-column>
              <el-table-column label="操作" width="200">
                <template #default>
                  <el-button type="primary" size="small">查看详情</el-button>
                  <el-button type="success" size="small">批改</el-button>
                  <el-button type="danger" size="small">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>

          <!-- 考试管理 -->
          <div v-if="examTab === 'exam'">
            <div class="flex justify-between items-center mb-6">
              <h4 class="font-semibold text-lg">考试列表</h4>
              <el-button type="primary" icon="el-icon-plus" size="small">创建考试</el-button>
            </div>

            <el-table 
              :data="courseForm.examList" 
              border 
              style="width: 100%"
              :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
            >
              <el-table-column prop="title" label="考试名称" min-width="200"></el-table-column>
              <el-table-column prop="type" label="考试类型" width="100">
                <template #default="scope">
                  <el-tag :type="scope.row.type === 'mid' ? 'primary' : 'danger'">
                    {{ scope.row.type === 'mid' ? '中期考试' : '结课考试' }}
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="time" label="考试时间" width="180"></el-table-column>
              <el-table-column prop="duration" label="考试时长" width="120"></el-table-column>
              <el-table-column prop="participantCount" label="参与人数" width="100"></el-table-column>
              <el-table-column label="操作" width="200">
                <template #default>
                  <el-button type="primary" size="small">查看详情</el-button>
                  <el-button type="success" size="small">成绩分析</el-button>
                  <el-button type="danger" size="small">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>

        <!-- 7. 数据统计（移除echarts，替换为静态文本） -->
        <div v-if="activeDetailTab === 'stats'">
          <div class="grid grid-cols-1 md:grid-cols-4 gap-4 mb-6">
            <div class="bg-primary/10 p-4 rounded-lg text-center">
              <h5 class="text-gray-500 text-sm mb-1">总学习人数</h5>
              <p class="text-2xl font-bold text-primary">{{ currentCourse.studentCount }}</p>
            </div>
            <div class="bg-success/10 p-4 rounded-lg text-center">
              <h5 class="text-gray-500 text-sm mb-1">课程完成率</h5>
              <p class="text-2xl font-bold text-success">78%</p>
            </div>
            <div class="bg-warning/10 p-4 rounded-lg text-center">
              <h5 class="text-gray-500 text-sm mb-1">作业提交率</h5>
              <p class="text-2xl font-bold text-warning">89%</p>
            </div>
            <div class="bg-info/10 p-4 rounded-lg text-center">
              <h5 class="text-gray-500 text-sm mb-1">平均评分</h5>
              <p class="text-2xl font-bold text-info">{{ currentCourse.rating }}</p>
            </div>
          </div>

          <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
            <div class="bg-white p-4 rounded-lg border border-gray-200">
              <h5 class="font-medium mb-4">学习进度分布</h5>
              <div class="h-[300px] flex items-center justify-center text-gray-500">
                <p class="text-center">0-30%：30人 | 30-60%：50人 | 60-90%：80人 | 90-100%：40人</p>
              </div>
            </div>
            <div class="bg-white p-4 rounded-lg border border-gray-200">
              <h5 class="font-medium mb-4">资源访问统计</h5>
              <div class="h-[300px] flex items-center justify-center text-gray-500">
                <p class="text-center">文档：210次 | 视频：192次 | 图片：150次 | 仿真资源：80次</p>
              </div>
            </div>
          </div>
        </div>

        <!-- 8. 课程图谱（仅视频课程） -->
        <div v-if="activeDetailTab === 'graph'">
          <div class="bg-white p-6 rounded-lg border border-gray-200">
            <h4 class="font-medium mb-4">课程知识图谱</h4>
            <div class="h-[500px] flex items-center justify-center text-gray-500">
              <el-empty description="课程图谱数据加载中..." />
            </div>
          </div>
        </div>

        <!-- 9. 教学互动（仅视频课程） -->
        <div v-if="activeDetailTab === 'interaction'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="font-semibold text-lg">教学互动统计</h4>
            <el-select v-model="interactionTime" class="w-48">
              <el-option label="近7天" value="7"></el-option>
              <el-option label="近30天" value="30"></el-option>
              <el-option label="全部" value="all"></el-option>
            </el-select>
          </div>

          <el-table 
            :data="interactionList" 
            border 
            style="width: 100%"
            :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
          >
            <el-table-column prop="type" label="互动类型" width="120">
              <template #default="scope">
                <el-tag :type="scope.row.type === 'comment' ? 'primary' : 'success'">
                  {{ scope.row.type === 'comment' ? '评论' : '问答' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="content" label="互动内容" min-width="200"></el-table-column>
            <el-table-column prop="user" label="互动用户" width="120"></el-table-column>
            <el-table-column prop="time" label="互动时间" width="180"></el-table-column>
            <el-table-column label="操作" width="120">
              <template #default>
                <el-button type="text" size="small">回复</el-button>
                <el-button type="text" size="small" text-color="#ff4d4f">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </div>

    <!-- 新建课程弹窗 -->
    <el-dialog
      v-model="isCreateCourseOpen"
      title="新建教学课堂"
      width="700px"
      :border-radius="12"
    >
      <el-form :model="createCourseForm" label-width="100px" label-position="left">
        <el-form-item label="课程名称" prop="name">
          <el-input v-model="createCourseForm.name" placeholder="请输入课程名称"></el-input>
        </el-form-item>
        <el-form-item label="课程类型" prop="type">
          <el-select v-model="createCourseForm.type" placeholder="请选择课程类型">
            <el-option label="视频课程" value="video"></el-option>
            <el-option label="仿真课程" value="simulation"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="所属学院" prop="college">
          <el-input v-model="createCourseForm.college" placeholder="请输入所属学院"></el-input>
        </el-form-item>
        <el-form-item label="所属专业" prop="major">
          <el-input v-model="createCourseForm.major" placeholder="请输入所属专业"></el-input>
        </el-form-item>
        <el-form-item label="课程简介">
          <el-input v-model="createCourseForm.introduction" type="textarea" :rows="4"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="isCreateCourseOpen = false">取消</el-button>
        <el-button type="primary" @click="createCourse">创建</el-button>
      </template>
    </el-dialog>

    <!-- 添加团队成员弹窗 -->
    <el-dialog
      v-model="isAddTeamMemberOpen"
      title="添加团队成员"
      width="500px"
    >
      <el-form :model="teamMemberForm" label-width="100px" label-position="left">
        <el-form-item label="姓名">
          <el-input v-model="teamMemberForm.name" placeholder="请输入成员姓名"></el-input>
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="teamMemberForm.role">
            <el-option label="主讲教师" value="主讲教师"></el-option>
            <el-option label="助教" value="助教"></el-option>
            <el-option label="技术指导" value="技术指导"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="所属部门">
          <el-input v-model="teamMemberForm.department" placeholder="请输入所属部门"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="isAddTeamMemberOpen = false">取消</el-button>
        <el-button type="primary" @click="addTeamMember">确认添加</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';

// 接收父组件参数
const props = defineProps({
  courses: {
    type: Array,
    required: true
  },
  showDetail: {
    type: Boolean,
    default: false
  },
  currentCourse: {
    type: Object,
    default: null
  }
});

// 定义事件
const emit = defineEmits(['open-detail', 'back-list']);

// 基础状态
const filterStatus = ref('');
const filterType = ref('');
const searchKeyword = ref('');
const isCreateCourseOpen = ref(false);
const isEditing = ref(false);
const activeDetailTab = ref('info');
const examTab = ref('homework');
const interactionTime = ref('7');
const isAddTeamMemberOpen = ref(false);

// 筛选后的课程列表
const filteredCourses = computed(() => {
  return props.courses.filter(course => {
    // 状态筛选
    if (filterStatus.value && course.status !== filterStatus.value) return false;
    // 类型筛选
    if (filterType.value && course.type !== filterType.value) return false;
    // 关键词筛选
    if (searchKeyword.value && !course.name.includes(searchKeyword.value)) return false;
    return true;
  });
});

// 新建课程表单
const createCourseForm = ref({
  name: '',
  type: '',
  college: '',
  major: '',
  introduction: ''
});

// 课程表单（编辑用）
const courseForm = ref({
  name: '',
  type: '',
  college: '',
  major: '',
  teacher: '',
  studentCount: 0,
  inviteCode: '',
  introduction: '',
  introductionSections: [],
  chapters: [],
  teamMembers: [],
  resourceStats: [],
  homeworkList: [],
  examList: []
});

// 团队成员表单
const teamMemberForm = ref({
  name: '',
  role: '',
  department: ''
});

// 封面上传
const coverFileList = ref([]);
const handleCoverUpload = (file) => {
  // 模拟上传
  const reader = new FileReader();
  reader.readAsDataURL(file);
  reader.onload = () => {
    props.currentCourse.coverImage = reader.result;
    coverFileList.value = [{ url: reader.result }];
  };
  return false; // 阻止默认上传
};

// 互动列表（模拟数据）
const interactionList = ref([
  {
    type: 'comment',
    content: '老师，这个知识点能再详细讲讲吗？',
    user: '学生A',
    time: '2025-12-15 10:20'
  },
  {
    type: 'question',
    content: '作业的提交格式有要求吗？',
    user: '学生B',
    time: '2025-12-16 14:30'
  }
]);

// 监听当前课程变化，初始化表单
watch(() => props.currentCourse, (newVal) => {
  if (newVal) {
    courseForm.value = {
      ...newVal,
      introductionSections: []
    };
    coverFileList.value = newVal.coverImage ? [{ url: newVal.coverImage }] : [];
  }
}, { deep: true, immediate: true });

// 复制邀请码
const copyInviteCode = () => {
  navigator.clipboard.writeText(courseForm.value.inviteCode).then(() => {
    ElMessage.success('邀请码复制成功');
  });
};

// 编辑相关
const saveCourseInfo = () => {
  // 保存逻辑
  isEditing.value = false;
  ElMessage.success('课程信息保存成功');
};

const cancelEdit = () => {
  isEditing.value = false;
  // 重置表单
  courseForm.value = { ...props.currentCourse, introductionSections: [] };
};

// 章节管理
const addChapter = () => {
  const newChapter = {
    id: courseForm.value.chapters.length + 1,
    name: '新章节',
    lessons: 0,
    progress: 0,
    lessonsList: []
  };
  courseForm.value.chapters.push(newChapter);
};

const editChapter = (index) => {
  ElMessageBox.prompt('请输入章节名称', '编辑章节', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    inputValue: courseForm.value.chapters[index].name
  }).then(({ value }) => {
    courseForm.value.chapters[index].name = value;
  });
};

const addLesson = (chapterIndex) => {
  const newLesson = {
    name: '新课时',
    duration: 45
  };
  courseForm.value.chapters[chapterIndex].lessonsList.push(newLesson);
  // 更新课时数
  courseForm.value.chapters[chapterIndex].lessons = courseForm.value.chapters[chapterIndex].lessonsList.length;
};

const removeChapter = (index) => {
  ElMessageBox.confirm('确定要删除该章节吗？', '提示', {
    type: 'warning'
  }).then(() => {
    courseForm.value.chapters.splice(index, 1);
    ElMessage.success('章节删除成功');
  });
};

// 课程介绍子栏目
const addIntroductionSection = () => {
  courseForm.value.introductionSections.push({
    title: '',
    content: ''
  });
};

const removeIntroductionSection = (index) => {
  courseForm.value.introductionSections.splice(index, 1);
};

// 教学团队管理
const openAddTeamMember = () => {
  isAddTeamMemberOpen.value = true;
  // 重置表单
  teamMemberForm.value = {
    name: '',
    role: '',
    department: ''
  };
};

const addTeamMember = () => {
  if (!teamMemberForm.value.name) {
    ElMessage.warning('请输入成员姓名');
    return;
  }
  courseForm.value.teamMembers.push({ ...teamMemberForm.value });
  isAddTeamMemberOpen.value = false;
  ElMessage.success('团队成员添加成功');
};

const removeTeamMember = (index) => {
  ElMessageBox.confirm('确定要删除该成员吗？', '提示', {
    type: 'warning'
  }).then(() => {
    courseForm.value.teamMembers.splice(index, 1);
    ElMessage.success('成员删除成功');
  });
};

// 新建课程
const createCourse = () => {
  if (!createCourseForm.value.name) {
    ElMessage.warning('请输入课程名称');
    return;
  }
  if (!createCourseForm.value.type) {
    ElMessage.warning('请选择课程类型');
    return;
  }

  // 生成新课程数据
  const newCourse = {
    id: props.courses.length + 1 + '',
    name: createCourseForm.value.name,
    type: createCourseForm.value.type,
    coverImage: `https://picsum.photos/800/400?random=${props.courses.length + 1}`,
    teacher: '当前登录教师',
    studentCount: 0,
    rating: 5.0,
    status: 'ongoing',
    approvalStatus: 'approved',
    college: createCourseForm.value.college || '未填写',
    major: createCourseForm.value.major || '未填写',
    createTime: new Date().toLocaleDateString(),
    inviteCode: Math.random().toString(36).substr(2, 6).toUpperCase(),
    introduction: createCourseForm.value.introduction || '暂无介绍',
    chapters: [],
    teamMembers: [],
    homeworkList: [],
    examList: [],
    resourceStats: []
  };

  // 通知父组件添加课程（实际项目中调用接口）
  props.courses.push(newCourse);
  isCreateCourseOpen.value = false;
  ElMessage.success('课程创建成功');
  
  // 重置表单
  createCourseForm.value = {
    name: '',
    type: '',
    college: '',
    major: '',
    introduction: ''
  };
};
</script>

<style scoped>
/* 卡片悬停效果 */
:deep(.el-card) {
  transition: all 0.3s ease;
}

:deep(.el-card:hover) {
  transform: translateY(-5px);
}

/* 表单样式优化 */
:deep(.el-form-item) {
  margin-bottom: 20px;
}

/* 表格样式优化 */
:deep(.el-table) {
  --el-table-border-color: #e5e7eb;
  --el-table-row-hover-bg-color: #f8f9fa;
  border-radius: 8px;
  overflow: hidden;
}

:deep(.el-table th) {
  color: #374151;
  font-weight: 600;
}

/* 弹窗样式优化 */
:deep(.el-dialog) {
  border-radius: 12px;
}

:deep(.el-dialog__header) {
  padding: 20px 24px 16px;
  border-bottom: 1px solid #f0f0f0;
}

:deep(.el-dialog__body) {
  padding: 20px 24px;
}

:deep(.el-dialog__footer) {
  padding: 16px 24px 20px;
  border-top: 1px solid #f0f0f0;
}

/* 响应式适配 */
@media (max-width: 768px) {
  .grid-cols-3 {
    grid-template-columns: repeat(1, minmax(0, 1fr)) !important;
  }
  
  .grid-cols-4 {
    grid-template-columns: repeat(2, minmax(0, 1fr)) !important;
  }
}

/* 封面上传样式 */
.cover-upload :deep(.el-upload) {
  width: 100%;
  height: 100%;
}

.cover-upload :deep(.el-upload-dragger) {
  width: 100%;
  height: 100%;
  padding: 0;
  border: none;
}
</style>