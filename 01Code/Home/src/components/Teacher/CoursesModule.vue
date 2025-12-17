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
        
        <!-- 课程信息（优化：仅展示一张封面） -->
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
        
        <!-- 课程介绍（优化：丰富排版） -->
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
                  <span>能够独立完成AIGC相关实践项目（如文本生成、图像生成工具开发）</span>
                </li>
                <li class="flex items-start gap-2">
                  <span class="inline-flex items-center justify-center w-6 h-6 rounded-full bg-primary text-white text-sm mt-0.5">3</span>
                  <span>了解AIGC领域最新技术动态与产业发展趋势，具备技术选型与创新应用能力</span>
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
                    <span>总课时：48课时</span>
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
        
        <!-- 课程内容 -->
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

        <!-- 教学团队（完善框架） -->
        <div v-if="activeDetailTab === 'team'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="font-semibold text-lg">教学团队</h4>
            <el-button type="primary" icon="el-icon-plus" size="small">添加成员</el-button>
          </div>

          <div class="space-y-6">
            <!-- 团队负责人 -->
            <div class="bg-white p-5 rounded-lg border border-gray-200 shadow-sm">
              <h5 class="font-medium mb-4 flex items-center">
                <i class="el-icon-user-solid text-primary mr-2"></i>团队负责人
              </h5>
              <div class="flex items-center gap-4">
                <el-avatar :size="60" src="https://picsum.photos/200/200?random=100" class="border-2 border-primary"></el-avatar>
                <div class="flex-1">
                  <h6 class="text-lg font-medium">{{ currentCourse.teacher }}</h6>
                  <p class="text-gray-500">{{ currentCourse.college }} · 课程负责人</p>
                </div>
                <div>
                  <el-button type="default" size="small" icon="el-icon-edit">编辑</el-button>
                </div>
              </div>
            </div>

            <!-- 团队成员 -->
            <div>
              <h5 class="font-medium mb-4 flex items-center">
                <i class="el-icon-users text-primary mr-2"></i>团队成员
              </h5>
              <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
                <div class="p-4 bg-white rounded-lg border border-gray-200 shadow-sm hover:shadow-md transition-shadow">
                  <div class="flex items-center gap-3">
                    <el-avatar :size="50" src="https://picsum.photos/200/200?random=101"></el-avatar>
                    <div class="flex-1">
                      <h6 class="font-medium">李四</h6>
                      <p class="text-sm text-gray-500">主讲教师 · 人工智能系</p>
                    </div>
                    <div class="flex gap-1">
                      <el-button type="text" icon="el-icon-edit" size="mini"></el-button>
                      <el-button type="text" icon="el-icon-delete" size="mini" text-color="#ff4d4f"></el-button>
                    </div>
                  </div>
                </div>
                <div class="p-4 bg-white rounded-lg border border-gray-200 shadow-sm hover:shadow-md transition-shadow">
                  <div class="flex items-center gap-3">
                    <el-avatar :size="50" src="https://picsum.photos/200/200?random=102"></el-avatar>
                    <div class="flex-1">
                      <h6 class="font-medium">王五</h6>
                      <p class="text-sm text-gray-500">助教 · 数字媒体技术系</p>
                    </div>
                    <div class="flex gap-1">
                      <el-button type="text" icon="el-icon-edit" size="mini"></el-button>
                      <el-button type="text" icon="el-icon-delete" size="mini" text-color="#ff4d4f"></el-button>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 作业考试（完善内容） -->
        <div v-if="activeDetailTab === 'exams'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="font-semibold text-lg">作业考试管理</h4>
            <el-button type="primary" icon="el-icon-plus" size="small">新建作业/考试</el-button>
          </div>

          <div class="space-y-6">
            <!-- 作业列表 -->
            <div>
              <h5 class="font-medium mb-4 flex items-center">
                <i class="el-icon-document-text text-blue-500 mr-2"></i>近期作业
              </h5>
              <el-table 
                :data="homeworkList" 
                border 
                style="width: 100%"
                :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
                class="rounded-lg"
              >
                <el-table-column prop="title" label="作业名称" min-width="200"></el-table-column>
                <el-table-column prop="chapter" label="所属章节" width="150"></el-table-column>
                <el-table-column prop="deadline" label="截止日期" width="180"></el-table-column>
                <el-table-column prop="status" label="状态" width="120">
                  <template #default="scope">
                    <el-tag :type="scope.row.status === 'ongoing' ? 'success' : 'info'">
                      {{ scope.row.status === 'ongoing' ? '进行中' : '已截止' }}
                    </el-tag>
                  </template>
                </el-table-column>
                <el-table-column prop="submitCount" label="提交人数" width="120"></el-table-column>
                <el-table-column label="操作" width="150">
                  <template #default>
                    <el-button type="primary" size="small" class="mr-2">查看</el-button>
                    <el-button type="default" size="small">批改</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>

            <!-- 考试列表 -->
            <div>
              <h5 class="font-medium mb-4 flex items-center">
                <i class="el-icon-s-data text-red-500 mr-2"></i>近期考试
              </h5>
              <el-table 
                :data="examList" 
                border 
                style="width: 100%"
                :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
                class="rounded-lg"
              >
                <el-table-column prop="title" label="考试名称" min-width="200"></el-table-column>
                <el-table-column prop="type" label="考试类型" width="150">
                  <template #default="scope">
                    <el-tag :type="scope.row.type === 'mid' ? 'warning' : 'danger'">
                      {{ scope.row.type === 'mid' ? '期中考试' : '期末考试' }}
                    </el-tag>
                  </template>
                </el-table-column>
                <el-table-column prop="time" label="考试时间" width="180"></el-table-column>
                <el-table-column prop="duration" label="考试时长" width="120"></el-table-column>
                <el-table-column prop="participantCount" label="参与人数" width="120"></el-table-column>
                <el-table-column label="操作" width="150">
                  <template #default>
                    <el-button type="primary" size="small" class="mr-2">查看</el-button>
                    <el-button type="default" size="small">批改</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>

        <!-- 数据统计（完善可视化） -->
        <div v-if="activeDetailTab === 'stats'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="font-semibold text-lg">数据统计分析</h4>
          </div>

          <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
            <!-- 学习进度统计 -->
            <div class="bg-white p-5 rounded-lg border border-gray-200 shadow-sm">
              <h5 class="font-medium mb-4">章节学习进度</h5>
              <div class="space-y-4">
                <div v-for="(chapter, index) in courseForm.chapters" :key="index" class="space-y-1">
                  <div class="flex justify-between text-sm">
                    <span>第{{ index + 1 }}章：{{ chapter.name }}</span>
                    <span class="font-medium">{{ chapter.progress }}%</span>
                  </div>
                  <el-progress :percentage="chapter.progress" :stroke-width="6" :text-inside="true" :status="chapter.progress === 100 ? 'success' : 'normal'"></el-progress>
                </div>
              </div>
            </div>

            <!-- 学生成绩分布 -->
            <div class="bg-white p-5 rounded-lg border border-gray-200 shadow-sm">
              <h5 class="font-medium mb-4">学生成绩分布</h5>
              <div class="h-64 flex items-center justify-center">
                <img src="https://picsum.photos/600/300?random=200" alt="成绩分布图表" class="rounded-lg max-h-full object-contain">
              </div>
              <div class="mt-4 grid grid-cols-3 gap-2 text-center">
                <div class="p-2 bg-blue-50 rounded">
                  <div class="text-sm text-gray-500">平均分</div>
                  <div class="text-lg font-bold text-primary">82.5</div>
                </div>
                <div class="p-2 bg-green-50 rounded">
                  <div class="text-sm text-gray-500">及格率</div>
                  <div class="text-lg font-bold text-green-500">92%</div>
                </div>
                <div class="p-2 bg-yellow-50 rounded">
                  <div class="text-sm text-gray-500">优秀率</div>
                  <div class="text-lg font-bold text-yellow-500">35%</div>
                </div>
              </div>
            </div>

            <!-- 资源访问统计 -->
            <div class="bg-white p-5 rounded-lg border border-gray-200 shadow-sm md:col-span-2">
              <h5 class="font-medium mb-4">课程资源访问量</h5>
              <el-table 
                :data="resourceStats" 
                border 
                style="width: 100%"
                :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
              >
                <el-table-column prop="name" label="资源名称" min-width="200"></el-table-column>
                <el-table-column prop="type" label="资源类型" width="120">
                  <template #default="scope">
                    <el-tag :type="scope.row.type === 'document' ? 'info' : 'success'">
                      {{ scope.row.type === 'document' ? '文档' : '视频' }}
                    </el-tag>
                  </template>
                </el-table-column>
                <el-table-column prop="size" label="资源大小" width="120"></el-table-column>
                <el-table-column prop="viewCount" label="访问次数" width="120"></el-table-column>
                <el-table-column prop="downloadCount" label="下载次数" width="120"></el-table-column>
                <el-table-column prop="lastViewTime" label="最后访问时间" width="180"></el-table-column>
              </el-table>
            </div>
          </div>
        </div>
        
        <!-- 其他标签页内容 -->
        <div v-else>
          <div class="flex items-center justify-center h-64">
            <el-empty description="该模块内容正在完善中" />
          </div>
        </div>
      </div>
    </div>
    
    <!-- 新建课程弹窗 -->
    <el-dialog
      v-model="isCreateCourseOpen"
      title="新建教学课堂"
      width="700px"
    >
      <el-form :model="createForm" :rules="createRules" ref="createFormRef" label-width="120px" label-position="left">
        <el-form-item label="课程名称" prop="name">
          <el-input v-model="createForm.name" placeholder="请输入课程名称"></el-input>
        </el-form-item>
        <el-form-item label="课程类型" prop="type">
          <el-select v-model="createForm.type" placeholder="请选择课程类型">
            <el-option label="视频课程" value="video"></el-option>
            <el-option label="仿真课程" value="simulation"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="所属学院" prop="college">
          <el-input v-model="createForm.college" placeholder="请输入所属学院"></el-input>
        </el-form-item>
        <el-form-item label="所属专业" prop="major">
          <el-input v-model="createForm.major" placeholder="请输入所属专业"></el-input>
        </el-form-item>
        <el-form-item label="课程负责人" prop="teacher">
          <el-input v-model="createForm.teacher" placeholder="请输入负责人姓名"></el-input>
        </el-form-item>
        <el-form-item label="课程封面">
          <el-upload
            class="avatar-uploader"
            action="#"
            :file-list="createFileList"
            :before-upload="handleCreateCoverUpload"
            list-type="picture-card"
          >
            <div class="w-full h-40 flex items-center justify-center border-dashed border-gray-300 rounded">
              <i class="el-icon-plus text-3xl text-gray-400"></i>
            </div>
          </el-upload>
          <div class="text-sm text-gray-500 mt-2">支持JPG/PNG，建议尺寸800x400</div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="isCreateCourseOpen = false">取消</el-button>
        <el-button type="primary" @click="submitCreateForm">提交</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, watch, reactive } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';

// 接收props
const props = defineProps({
  courses: {
    type: Array,
    default: () => []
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

//  emits
const emit = defineEmits(['open-detail', 'back-list']);

// 列表状态
const searchKeyword = ref('');
const filterStatus = ref('');
const filterType = ref('');
const isCreateCourseOpen = ref(false);

// 详情页状态
const activeDetailTab = ref('info');
const isEditing = ref(false);
const courseForm = ref({});
const coverFileList = ref([]);

// 作业/考试模拟数据
const homeworkList = ref([
  {
    id: 1,
    title: 'AIGC概述作业',
    chapter: '第一章：AIGC概述',
    deadline: '2025-04-10 23:59',
    status: 'ongoing',
    submitCount: 98
  },
  {
    id: 2,
    title: '文本生成技术作业',
    chapter: '第二章：文本生成技术',
    deadline: '2025-05-15 23:59',
    status: 'ongoing',
    submitCount: 72
  }
]);
const examList = ref([
  {
    id: 1,
    title: 'AIGC基础期中考试',
    type: 'mid',
    time: '2025-05-20 14:00-16:00',
    duration: '120分钟',
    participantCount: 115
  },
  {
    id: 2,
    title: 'AIGC基础期末考试',
    type: 'final',
    time: '2025-06-30 09:00-11:30',
    duration: '150分钟',
    participantCount: 118
  }
]);
// 资源统计模拟数据
const resourceStats = ref([
  {
    id: 1,
    name: '第2章 Android应用的界面编程(2.1~2.2).pdf',
    type: 'document',
    size: '3.2 MB',
    viewCount: 210,
    downloadCount: 185,
    lastViewTime: '2025-10-20 09:30'
  },
  {
    id: 2,
    name: '第3章 Android事件机制.mp4',
    type: 'video',
    size: '125.8 MB',
    viewCount: 192,
    downloadCount: 56,
    lastViewTime: '2025-10-21 14:20'
  }
]);

// 新建课程表单
const createFormRef = ref(null);
const createForm = reactive({
  name: '',
  type: 'video',
  college: '',
  major: '',
  teacher: '',
  coverImage: ''
});
const createRules = ref({
  name: [{ required: true, message: '请输入课程名称', trigger: 'blur' }],
  college: [{ required: true, message: '请输入所属学院', trigger: 'blur' }],
  major: [{ required: true, message: '请输入所属专业', trigger: 'blur' }],
  teacher: [{ required: true, message: '请输入负责人姓名', trigger: 'blur' }]
});
const createFileList = ref([]);

// 计算属性：筛选课程
const filteredCourses = computed(() => {
  return props.courses.filter(course => {
    if (searchKeyword.value && !course.name.includes(searchKeyword.value)) return false;
    if (filterStatus.value && course.status !== filterStatus.value) return false;
    if (filterType.value && course.type !== filterType.value) return false;
    return true;
  });
});

// 监听当前课程变化
watch(() => props.currentCourse, (course) => {
  if (course) {
    // 初始化表单数据
    courseForm.value = {
      ...course,
      introductionSections: [
        { title: '课程背景', content: '' },
        { title: '课程目标', content: '' },
        { title: '课程特色', content: '' }
      ],
      chapters: course.chapters.map(chapter => ({
        ...chapter,
        lessonsList: Array.from({ length: chapter.lessons }, (_, i) => ({
          name: `第${i + 1}课时`,
          duration: 45
        }))
      }))
    };
    coverFileList.value = course.coverImage ? [{ url: course.coverImage }] : [];
  }
}, { immediate: true });

// 方法：课程信息编辑
const saveCourseInfo = () => {
  isEditing.value = false;
  ElMessage.success('课程信息保存成功');
};

const cancelEdit = () => {
  if (props.currentCourse) {
    courseForm.value = { ...props.currentCourse };
  }
  isEditing.value = false;
};

// 方法：章节管理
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
    inputValue: courseForm.value.chapters[index].name
  }).then(({ value }) => {
    courseForm.value.chapters[index].name = value;
  });
};

const removeChapter = (index) => {
  ElMessageBox.confirm('确定要删除该章节吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    courseForm.value.chapters.splice(index, 1);
    ElMessage.success('章节已删除');
  });
};

const addLesson = (chapterIndex) => {
  const chapter = courseForm.value.chapters[chapterIndex];
  chapter.lessonsList.push({
    name: `新课时`,
    duration: 45
  });
  chapter.lessons = chapter.lessonsList.length;
};

// 方法：课程介绍管理
const addIntroductionSection = () => {
  courseForm.value.introductionSections.push({
    title: '新栏目',
    content: ''
  });
};

const removeIntroductionSection = (index) => {
  courseForm.value.introductionSections.splice(index, 1);
};

// 方法：邀请码复制
const copyInviteCode = () => {
  const inviteCode = courseForm.value.inviteCode || '';
  navigator.clipboard.writeText(inviteCode).then(() => {
    ElMessage.success('邀请码复制成功');
  }).catch(() => {
    ElMessage.error('复制失败，请手动复制');
  });
};

// 方法：文件上传
const handleCoverUpload = (file) => {
  const isImage = file.type.startsWith('image/');
  if (!isImage) {
    ElMessage.error('仅支持图片格式');
    return false;
  }
  return true;
};

const handleCreateCoverUpload = (file) => {
  const isImage = file.type.startsWith('image/');
  const isLt2M = file.size / 1024 / 1024 < 2;
  
  if (!isImage) {
    ElMessage.error('仅支持图片格式');
    return false;
  }
  if (!isLt2M) {
    ElMessage.error('图片大小不能超过2MB');
    return false;
  }
  
  createForm.coverImage = URL.createObjectURL(file);
  return true;
};

// 方法：提交新建课程
const submitCreateForm = () => {
  createFormRef.value.validate((valid) => {
    if (valid) {
      const newCourse = {
        id: props.courses.length + 1 + '',
        name: createForm.name,
        type: createForm.type,
        coverImage: createForm.coverImage || `https://picsum.photos/800/400?random=${props.courses.length + 1}`,
        teacher: createForm.teacher,
        studentCount: 0,
        rating: 0,
        status: 'ongoing',
        approvalStatus: 'approved',
        college: createForm.college,
        major: createForm.major,
        createTime: new Date().toLocaleDateString(),
        inviteCode: generateInviteCode(),
        introduction: '',
        chapters: []
      };
      
      // 实际项目中这里应该调用API添加课程
      props.courses.unshift(newCourse);
      isCreateCourseOpen.value = false;
      
      // 重置表单
      Object.keys(createForm).forEach(key => {
        createForm[key] = key === 'type' ? 'video' : '';
      });
      createFileList.value = [];
      
      ElMessage.success('课程创建成功');
    }
  });
};

// 生成邀请码
const generateInviteCode = () => {
  const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789';
  let code = '';
  for (let i = 0; i < 6; i++) {
    code += chars[Math.floor(Math.random() * chars.length)];
  }
  return code;
};
</script>

<style scoped>
.cover-upload :deep(.el-upload--picture-card) {
  width: 100%;
  height: auto;
  border: none;
}

:deep(.el-progress) {
  --el-progress-success-color: #52c41a;
}

:deep(.el-tabs__content) {
  padding-top: 20px;
}

:deep(.el-table) {
  border-radius: 8px;
  overflow: hidden;
}
</style>