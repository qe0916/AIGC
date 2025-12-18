<template>
  <div class="min-h-screen bg-gray-50">
    <!-- 顶部导航栏（布局优化：统一间距+选中态+图标对齐） -->
    <div class="bg-white border-b border-gray-200 sticky top-0 z-10">
      <div class="container mx-auto px-6 py-2">
        <el-tabs 
          v-model="activeNav" 
          type="card" 
          class="nav-tabs w-full"
          @tab-change="handleNavChange"
          style="--el-tabs-card-border-radius: 8px; --el-tabs-item-margin: 0 8px;"
        >
          <el-tab-pane label="开设课程" name="courses">
            <template #label>
              <div class="flex items-center gap-2 py-1">
                <i class="el-icon-menu text-base"></i>
                <span class="font-medium">开设课程</span>
              </div>
            </template>
          </el-tab-pane>
          <el-tab-pane label="教学团队" name="team">
            <template #label>
              <div class="flex items-center gap-2 py-1">
                <i class="el-icon-user-solid text-base"></i>
                <span class="font-medium">教学团队</span>
              </div>
            </template>
          </el-tab-pane>
          <el-tab-pane label="教学班" name="classes">
            <template #label>
              <div class="flex items-center gap-2 py-1">
                <i class="el-icon-s-tools text-base"></i>
                <span class="font-medium">教学班</span>
              </div>
            </template>
          </el-tab-pane>
          <el-tab-pane label="试题库" name="questionBank">
            <template #label>
              <div class="flex items-center gap-2 py-1">
                <i class="el-icon-edit-outline text-base"></i>
                <span class="font-medium">试题库</span>
              </div>
            </template>
          </el-tab-pane>
          <el-tab-pane label="教学资源" name="resources">
            <template #label>
              <div class="flex items-center gap-2 py-1">
                <i class="el-icon-folder-opened text-base"></i>
                <span class="font-medium">教学资源</span>
              </div>
            </template>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>

    <!-- 主内容区（布局优化：统一卡片样式+间距） -->
    <div class="container mx-auto px-6 py-6">
      <!-- 开设课程模块 -->
      <CoursesModule 
        v-if="activeNav === 'courses'" 
        :courses="courses"
        @open-detail="handleOpenCourseDetail"
        @back-list="handleBackToList"
        :show-detail="showCourseDetail"
        :current-course="currentCourse"
        class="rounded-xl shadow-sm overflow-hidden"
      />

      <!-- 教学资源模块 -->
      <ResourcesModule 
        v-if="activeNav === 'resources'" 
        :course-resources="courseResources"
        :resource-types="resourceTypes"
        class="rounded-xl shadow-sm overflow-hidden"
      />

      <!-- 教学团队模块（优化：按钮样式+布局间距） -->
      <div v-if="activeNav === 'team'" class="bg-white rounded-xl shadow-sm border border-gray-100 p-6 min-h-[600px]">
        <div class="flex justify-between items-center mb-6 pb-4 border-b border-gray-100">
          <h3 class="text-xl font-semibold text-gray-800">教学团队管理</h3>
          <el-button type="primary" icon="el-icon-plus" size="medium" class="rounded-lg px-4 py-2">
            添加团队成员
          </el-button>
        </div>
        
        <el-tabs v-model="teamTab" type="border-card" class="mb-6" style="--el-tabs-border-card-border-radius: 8px; width: fit-content;">
          <el-tab-pane label="我创建的团队" name="created"></el-tab-pane>
          <el-tab-pane label="我加入的团队" name="joined"></el-tab-pane>
        </el-tabs>
        
        <el-table 
          :data="teacherTeams" 
          border 
          style="width: 100%; border-radius: 8px; overflow: hidden;"
          :header-cell-style="{background: '#f8f9fa', fontWeight: '600', padding: '12px 8px'}"
          :row-style="{cursor: 'pointer', height: '70px'}"
          @row-mouse-enter="(row) => row.hover = true"
          @row-mouse-leave="(row) => row.hover = false"
          :cell-style="({row}) => row.hover ? {background: '#f8f9fa', padding: '12px 8px'} : {padding: '12px 8px'}"
        >
          <el-table-column prop="name" label="团队名称" min-width="180"></el-table-column>
          <el-table-column prop="leader" label="团队负责人" width="150"></el-table-column>
          <el-table-column prop="memberCount" label="成员数量" width="120">
            <template #default="scope">
              <span class="inline-flex items-center justify-center w-8 h-8 rounded-full bg-blue-50 text-primary text-sm font-medium">
                {{ scope.row.memberCount }}
              </span>
            </template>
          </el-table-column>
          <el-table-column prop="courseCount" label="负责课程" width="120">
            <template #default="scope">
              <span class="inline-flex items-center justify-center w-8 h-8 rounded-full bg-green-50 text-green-600 text-sm font-medium">
                {{ scope.row.courseCount }}
              </span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="220">
            <template #default>
              <div class="flex gap-3">
                <el-button type="primary" size="small" class="rounded-lg px-3 py-1">查看详情</el-button>
                <el-button type="default" size="small" class="rounded-lg px-3 py-1">编辑</el-button>
                <el-button type="danger" size="small" class="rounded-lg px-3 py-1">解散</el-button>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <!-- 教学班模块（优化：布局+按钮+美观度） -->
      <div v-if="activeNav === 'classes'" class="bg-white rounded-xl shadow-sm border border-gray-100 p-6 min-h-[600px]">
        <div class="flex flex-col md:flex-row md:items-center md:justify-between gap-4 mb-6 pb-4 border-b border-gray-100">
          <h3 class="text-xl font-semibold text-gray-800">教学班管理</h3>
          <div class="flex gap-4">
            <el-input
              v-model="classSearch"
              placeholder="搜索班级名称"
              prefix="el-icon-search"
              class="w-64 rounded-lg"
            ></el-input>
            <el-button type="primary" icon="el-icon-plus" size="medium" class="rounded-lg px-4 py-2">
              创建教学班
            </el-button>
          </div>
        </div>
        
        <el-table 
          :data="teachingClasses" 
          border 
          style="width: 100%; border-radius: 8px; overflow: hidden;"
          :header-cell-style="{background: '#f8f9fa', fontWeight: '600', padding: '12px 8px'}"
          :row-style="{cursor: 'pointer', height: '70px'}"
          @row-mouse-enter="(row) => row.hover = true"
          @row-mouse-leave="(row) => row.hover = false"
          :cell-style="({row}) => row.hover ? {background: '#f8f9fa', padding: '12px 8px'} : {padding: '12px 8px'}"
        >
          <el-table-column prop="className" label="班级名称" min-width="180"></el-table-column>
          <el-table-column prop="courseName" label="所属课程" min-width="180"></el-table-column>
          <el-table-column prop="studentCount" label="学生人数" width="120">
            <template #default="scope">
              <span class="inline-flex items-center justify-center w-8 h-8 rounded-full bg-purple-50 text-purple-600 text-sm font-medium">
                {{ scope.row.studentCount }}
              </span>
            </template>
          </el-table-column>
          <el-table-column prop="startDate" label="开课日期" width="180"></el-table-column>
          <el-table-column prop="endDate" label="结课日期" width="180"></el-table-column>
          <el-table-column prop="status" label="状态" width="120">
            <template #default="scope">
              <el-tag 
                :type="scope.row.status === 'ongoing' ? 'success' : 'info'"
                class="rounded-full px-4 py-1"
              >
                {{ scope.row.status === 'ongoing' ? '进行中' : '已结束' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="240">
            <template #default>
              <div class="flex gap-3">
                <el-button type="primary" size="small" class="rounded-lg px-3 py-1">查看详情</el-button>
                <el-button type="default" size="small" class="rounded-lg px-3 py-1">管理学生</el-button>
                <el-button type="success" size="small" class="rounded-lg px-3 py-1">成绩分析</el-button>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <!-- 试题库模块（样式优化） -->
      <div v-if="activeNav === 'questionBank'" class="bg-white rounded-xl shadow-sm border border-gray-100 p-6 min-h-[600px]">
        <div class="flex justify-between items-center mb-6 pb-3 border-b border-gray-100">
          <h3 class="text-xl font-semibold text-gray-800">试题库管理</h3>
          <el-button 
            type="primary" 
            icon="el-icon-plus" 
            size="large" 
            @click="isAddQuestionOpen = true"
            class="rounded-lg"
          >
            新增试题
          </el-button>
        </div>
        
        <div class="flex flex-wrap gap-4 mb-6 items-center">
          <el-input
            v-model="questionSearch"
            placeholder="搜索题目"
            prefix="el-icon-search"
            class="w-64 rounded-lg"
          ></el-input>
          <el-select
            v-model="questionType"
            placeholder="选择题型"
            class="w-48 rounded-lg"
          >
            <el-option label="全部" value=""></el-option>
            <el-option label="单选题" value="single"></el-option>
            <el-option label="多选题" value="multiple"></el-option>
            <el-option label="判断题" value="judge"></el-option>
            <el-option label="简答题" value="essay"></el-option>
            <el-option label="填空题" value="fill"></el-option>
          </el-select>
          <el-select
            v-model="questionCourse"
            placeholder="所属课程"
            class="w-48 rounded-lg"
          >
            <el-option label="全部课程" value=""></el-option>
            <el-option v-for="course in courses" :key="course.id" :label="course.name" :value="course.id"></el-option>
          </el-select>
          <el-button type="default" @click="resetQuestionFilter" class="rounded-lg">
            重置
          </el-button>
        </div>
        
        <el-table 
          :data="filteredQuestions" 
          border 
          style="width: 100%"
          :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
          :row-style="{cursor: 'pointer'}"
          @row-mouse-enter="(row) => row.hover = true"
          @row-mouse-leave="(row) => row.hover = false"
          :cell-style="({row}) => row.hover ? {background: '#f8f9fa'} : {}"
        >
          <el-table-column type="selection" width="55"></el-table-column>
          <el-table-column label="序号" type="index" width="60"></el-table-column>
          <el-table-column prop="title" label="题目内容" min-width="200"></el-table-column>
          <el-table-column prop="type" label="题型" width="120">
            <template #default="scope">
              <el-tag class="rounded-full px-2">
                {{ formatQuestionType(scope.row.type) }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="courseName" label="所属课程" width="180"></el-table-column>
          <el-table-column prop="difficulty" label="难度" width="100">
            <template #default="scope">
              <el-rate :value="scope.row.difficulty" disabled show-text text-color="#666"></el-rate>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="200">
            <template #default>
              <el-button type="text" size="small" class="text-blue-600 hover:text-blue-500">编辑</el-button>
              <el-button type="text" size="small" class="text-primary hover:text-primary/80">预览</el-button>
              <el-button type="text" size="small" class="text-red-600 hover:text-red-500">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <!-- 新增试题弹窗（样式优化） -->
      <el-dialog 
        v-model="isAddQuestionOpen" 
        title="新增试题" 
        width="700px"
        :border-radius="12"
        :shadow="'md'"
      >
        <el-form 
          :model="questionForm" 
          label-width="90px" 
          class="space-y-4"
          :label-position="'top'"
        >
          <el-form-item label="题型" prop="type" class="mb-3">
            <el-select v-model="questionForm.type" required class="w-full rounded-lg">
              <el-option label="单选题" value="single"></el-option>
              <el-option label="多选题" value="multiple"></el-option>
              <el-option label="判断题" value="judge"></el-option>
              <el-option label="简答题" value="essay"></el-option>
              <el-option label="填空题" value="fill"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="题目" prop="title" class="mb-3">
            <el-input 
              v-model="questionForm.title" 
              type="textarea" 
              :rows="3" 
              required
              class="rounded-lg"
              placeholder="请输入题目内容"
            ></el-input>
          </el-form-item>
          <el-form-item label="选项" v-if="['single', 'multiple', 'judge'].includes(questionForm.type)" class="mb-3">
            <div v-for="(option, index) in questionForm.options" :key="index" class="flex gap-2 mb-2">
              <el-input 
                v-model="option.content" 
                placeholder="选项内容" 
                class="flex-1 rounded-lg"
              ></el-input>
              <el-checkbox v-if="questionForm.type === 'multiple'" v-model="option.isCorrect">正确</el-checkbox>
              <el-radio v-if="questionForm.type === 'single'" v-model="questionForm.correctAnswer" :label="index">正确</el-radio>
              <el-button 
                type="text" 
                icon="el-icon-delete" 
                @click="removeOption(index)" 
                text-color="#ff4d4f"
              ></el-button>
            </div>
            <el-button type="text" icon="el-icon-plus" @click="addOption" class="text-primary">添加选项</el-button>
          </el-form-item>
          <el-form-item label="正确答案" v-if="questionForm.type === 'judge'" class="mb-3">
            <el-radio-group v-model="questionForm.correctAnswer">
              <el-radio label="true" class="mr-4">正确</el-radio>
              <el-radio label="false">错误</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="难度" class="mb-3">
            <el-rate v-model="questionForm.difficulty" :max="5" show-text class="ml-2"></el-rate>
          </el-form-item>
          <el-form-item label="所属课程" class="mb-3">
            <el-select v-model="questionForm.courseId" class="w-full rounded-lg">
              <el-option label="请选择课程" value=""></el-option>
              <el-option v-for="course in courses" :key="course.id" :label="course.name" :value="course.id"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="解析" class="mb-3">
            <el-input 
              v-model="questionForm.analysis" 
              type="textarea" 
              :rows="3"
              class="rounded-lg"
              placeholder="请输入题目解析（选填）"
            ></el-input>
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="isAddQuestionOpen = false" class="rounded-lg">取消</el-button>
          <el-button type="primary" @click="saveQuestion" class="rounded-lg">保存</el-button>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';
import { ElMessage } from 'element-plus';
// 导入子组件
import CoursesModule from './CoursesModule.vue';
import ResourcesModule from './ResourcesModule.vue';

// 导航状态
const activeNav = ref('courses');
const showCourseDetail = ref(false);
const currentCourse = ref(null);

// 完整课程数据（包含5门课程+作业/考试关联）
const courses = ref([
  {
    id: '1',
    name: 'AI 绘画实战进阶课程',
    type: 'video',
    coverImage: '/src/assets/images/teacher/course-cover1.png',
    teacher: '李老师',
    studentCount: 120,
    rating: 4.8,
    status: 'ongoing',
    approvalStatus: 'approved',
    college: '艺术与设计学院',
    major: '数字媒体技术',
    createTime: '2025-10-01',
    inviteCode: 'A8B7C9',
    introduction: '本课程聚焦 AI 绘画核心技术，从 Midjourney 基础操作到 Stable Diffusion 进阶调参，结合实战案例讲解不同风格绘画技巧，帮助学员快速掌握 AI 绘画全流程，适配电商设计、艺术创作等多场景应用。',
    chapters: [
      { id: 1, name: 'AI绘画工具基础', lessons: 3, progress: 85, lessonsList: [
        { name: 'Midjourney注册与基础指令', duration: 45 },
        { name: 'Stable Diffusion本地部署', duration: 60 },
        { name: 'Prompt基础语法', duration: 45 }
      ]},
      { id: 2, name: '风格化绘画技巧', lessons: 4, progress: 60, lessonsList: [
        { name: '赛博朋克风格调参', duration: 45 },
        { name: '国风插画生成', duration: 45 },
        { name: '二次元角色设计', duration: 60 },
        { name: '商业海报创作', duration: 60 }
      ]}
    ],
    teamMembers: [
      { name: '李老师', role: '主讲教师', department: '艺术与设计学院' },
      { name: '王助教', role: '助教', department: '数字媒体技术系' }
    ],
    homeworkList: [
      { id: 1, title: 'AI 绘画风格仿写作业', chapter: '第二章：风格化绘画技巧', deadline: '2025-12-20 23:59', status: 'ongoing', submitCount: 98 },
      { id: 2, title: 'Prompt 指令优化作业', chapter: '第一章：AI 绘画工具基础', deadline: '2025-12-10 23:59', status: 'ended', submitCount: 115 }
    ],
    examList: [
      { id: 1, title: 'AI 绘画中期实操考试', type: 'mid', time: '2025-11-05 14:00-16:00', duration: '120 分钟', participantCount: 118 },
      { id: 2, title: 'AI 绘画结课创作考试', type: 'final', time: '2025-12-15 09:00-12:00', duration: '180 分钟', participantCount: 115 }
    ],
    resourceStats: [
      { id: 1, name: 'Midjourney指令手册.pdf', type: 'document', size: '2.8 MB', viewCount: 210, downloadCount: 185, lastViewTime: '2025-12-15 09:30' },
      { id: 2, name: 'Stable Diffusion调参实战.mp4', type: 'video', size: '156.2 MB', viewCount: 192, downloadCount: 56, lastViewTime: '2025-12-18 14:20' }
    ]
  },
  {
    id: '2',
    name: '数字媒体交互设计',
    type: 'video',
    coverImage: '/src/assets/images/teacher/course-cover2.png',
    teacher: '张老师',
    studentCount: 95,
    rating: 4.7,
    status: 'ongoing',
    approvalStatus: 'approved',
    college: '艺术与设计学院',
    major: '数字媒体技术',
    createTime: '2025-09-15',
    inviteCode: 'D6E5F8',
    introduction: '本课程围绕数字媒体交互设计核心，讲解 UI/UX 设计原则、交互原型制作、动效设计等内容，结合 Figma、Principle 等工具，完成移动端 / 网页端交互项目实战，培养用户体验思维与设计落地能力。',
    chapters: [
      { id: 1, name: '交互设计基础', lessons: 3, progress: 90, lessonsList: [
        { name: 'UI/UX设计原则', duration: 45 },
        { name: '用户画像与需求分析', duration: 45 },
        { name: '信息架构设计', duration: 60 }
      ]},
      { id: 2, name: '原型与动效制作', lessons: 4, progress: 70, lessonsList: [
        { name: 'Figma原型基础', duration: 45 },
        { name: 'Principle动效设计', duration: 60 },
        { name: '响应式布局实战', duration: 45 },
        { name: '交互设计规范', duration: 45 }
      ]}
    ],
    teamMembers: [
      { name: '张老师', role: '主讲教师', department: '艺术与设计学院' },
      { name: '赵老师', role: '技术指导', department: '计算机学院' }
    ],
    homeworkList: [
      { id: 3, title: '用户画像分析作业', chapter: '第一章：交互设计基础', deadline: '2025-12-22 23:59', status: 'ongoing', submitCount: 88 },
      { id: 4, title: 'Figma 原型设计作业', chapter: '第二章：原型与动效制作', deadline: '2025-12-30 23:59', status: 'ongoing', submitCount: 72 }
    ],
    examList: [
      { id: 3, title: '交互设计中期考试', type: 'mid', time: '2025-11-18 14:00-16:00', duration: '120 分钟', participantCount: 92 },
      { id: 4, title: '交互设计结课项目', type: 'final', time: '2025-12-17 09:00-12:00', duration: '180 分钟', participantCount: 95 }
    ],
    resourceStats: [
      { id: 3, name: '交互设计规范手册.pdf', type: 'document', size: '3.5 MB', viewCount: 180, downloadCount: 150, lastViewTime: '2025-12-16 10:10' },
      { id: 4, name: 'Figma原型实战教程.mp4', type: 'video', size: '120.5 MB', viewCount: 165, downloadCount: 48, lastViewTime: '2025-12-19 15:40' }
    ]
  },
  {
    id: '3',
    name: 'Unity 游戏场景开发',
    type: 'simulation',
    coverImage: '/src/assets/images/teacher/course-cover3.png',
    teacher: '李老师',
    studentCount: 80,
    rating: 4.9,
    status: 'ongoing',
    approvalStatus: 'approved',
    college: '艺术与设计学院',
    major: '数字媒体技术',
    createTime: '2025-08-20',
    inviteCode: 'G4H3J7',
    introduction: '本课程以 Unity 引擎为核心，讲解 3D 游戏场景搭建、材质渲染、灯光系统、物理引擎等技术，结合数字媒体场景需求，完成虚拟展厅、游戏关卡等项目开发，掌握 3D 内容生产全流程。',
    chapters: [
      { id: 1, name: 'Unity基础入门', lessons: 3, progress: 85, lessonsList: [
        { name: 'Unity环境搭建', duration: 45 },
        { name: '场景对象与组件', duration: 45 },
        { name: '材质与纹理基础', duration: 60 }
      ]},
      { id: 2, name: '场景高级开发', lessons: 4, progress: 65, lessonsList: [
        { name: '灯光系统与烘焙', duration: 60 },
        { name: '物理引擎应用', duration: 45 },
        { name: '粒子特效制作', duration: 45 },
        { name: '场景优化技巧', duration: 60 }
      ]}
    ],
    teamMembers: [
      { name: '孙老师', role: '主讲教师', department: '计算机学院' },
      { name: '李助教', role: '助教', department: '数字媒体技术系' }
    ],
    homeworkList: [
      { id: 5, title: 'Unity 场景搭建作业', chapter: '第一章：Unity 基础入门', deadline: '2025-12-25 23:59', status: 'ongoing', submitCount: 75 },
      { id: 6, title: '灯光与材质优化作业', chapter: '第二章：场景高级开发', deadline: '2026-01-05 23:59', status: 'ongoing', submitCount: 68 }
    ],
    examList: [
      { id: 5, title: 'Unity 基础实操考试', type: 'mid', time: '2025-10-30 14:00-16:00', duration: '120 分钟', participantCount: 78 },
      { id: 6, title: 'Unity 场景开发结课项目', type: 'final', time: '2025-12-10 09:00-12:00', duration: '180 分钟', participantCount: 80 }
    ],
    resourceStats: [
      { id: 5, name: 'Unity材质库.zip', type: 'document', size: '12.8 MB', viewCount: 150, downloadCount: 130, lastViewTime: '2025-12-17 11:20' },
      { id: 6, name: 'Unity场景优化教程.mp4', type: 'video', size: '180.3 MB', viewCount: 142, downloadCount: 52, lastViewTime: '2025-12-20 16:30' }
    ]
  },
  {
    id: '4',
    name: '数字媒体后期特效',
    type: 'video',
    coverImage: '/src/assets/images/teacher/course-cover4.png',
    teacher: '王老师',
    studentCount: 105,
    rating: 4.6,
    status: 'ongoing',
    approvalStatus: 'approved',
    college: '艺术与设计学院',
    major: '数字媒体技术',
    createTime: '2025-07-10',
    inviteCode: 'K2L1M6',
    introduction: '本课程讲解 Premiere、After Effects 等后期软件操作，覆盖视频剪辑、特效合成、调色、字幕包装等内容，结合数字媒体作品需求，完成短视频、宣传片等项目的后期制作，提升作品视觉表现力。',
    chapters: [
      { id: 1, name: 'Premiere基础剪辑', lessons: 3, progress: 90, lessonsList: [
        { name: '剪辑流程与素材管理', duration: 45 },
        { name: '转场与字幕制作', duration: 45 },
        { name: '音频处理技巧', duration: 60 }
      ]},
      { id: 2, name: 'After Effects特效', lessons: 4, progress: 75, lessonsList: [
        { name: '图层与关键帧基础', duration: 45 },
        { name: '特效合成实战', duration: 60 },
        { name: '调色与视觉风格', duration: 45 },
        { name: '作品输出规范', duration: 45 }
      ]}
    ],
    teamMembers: [
      { name: '张老师', role: '主讲教师', department: '艺术与设计学院' },
      { name: '孙助教', role: '助教', department: '数字媒体技术系' }
    ],
    homeworkList: [
      { id: 7, title: '短视频剪辑作业', chapter: '第一章：Premiere 基础剪辑', deadline: '2025-12-28 23:59', status: 'ongoing', submitCount: 98 },
      { id: 8, title: 'AE 特效合成作业', chapter: '第二章：After Effects 特效', deadline: '2026-01-08 23:59', status: 'ongoing', submitCount: 92 }
    ],
    examList: [
      { id: 7, title: '后期基础中期考试', type: 'mid', time: '2025-10-05 14:00-16:00', duration: '120 分钟', participantCount: 102 },
      { id: 8, title: '后期特效结课作品', type: 'final', time: '2025-11-25 09:00-12:00', duration: '180 分钟', participantCount: 105 }
    ],
    resourceStats: [
      { id: 7, name: '后期特效素材包.zip', type: 'document', size: '25.6 MB', viewCount: 190, downloadCount: 175, lastViewTime: '2025-12-18 10:40' },
      { id: 8, name: 'AE特效实战教程.mp4', type: 'video', size: '160.8 MB', viewCount: 182, downloadCount: 65, lastViewTime: '2025-12-21 15:10' }
    ]
  },
  {
    id: '5',
    name: '3D 建模与渲染',
    type: 'simulation',
    coverImage: '/src/assets/images/teacher/course-cover5.png',
    teacher: '李老师',
    studentCount: 75,
    rating: 4.5,
    status: 'ended',
    approvalStatus: 'approved',
    college: '艺术与设计学院',
    major: '数字媒体技术',
    createTime: '2025-06-05',
    inviteCode: 'N9O8P5',
    introduction: '本课程以 Blender 为工具，讲解 3D 建模、材质贴图、灯光渲染、动画基础等内容，结合数字媒体场景需求，完成产品建模、角色建模等项目，掌握 3D 内容创作核心技能。',
    chapters: [
      { id: 1, name: 'Blender基础操作', lessons: 3, progress: 100, lessonsList: [
        { name: '软件界面与基础操作', duration: 45 },
        { name: '多边形建模基础', duration: 60 },
        { name: '材质与纹理基础', duration: 45 }
      ]},
      { id: 2, name: '渲染与动画', lessons: 4, progress: 100, lessonsList: [
        { name: '灯光系统与渲染设置', duration: 60 },
        { name: '关键帧动画基础', duration: 45 },
        { name: '渲染输出与格式设置', duration: 45 },
        { name: '作品优化与导出', duration: 60 }
      ]}
    ],
    teamMembers: [
      { name: '李老师', role: '主讲教师', department: '艺术与设计学院' },
      { name: '张助教', role: '助教', department: '数字媒体技术系' }
    ],
    homeworkList: [
      { id: 9, title: '产品建模作业', chapter: '第一章：Blender 基础操作', deadline: '2025-11-10 23:59', status: 'ended', submitCount: 72 },
      { id: 10, title: '渲染作品作业', chapter: '第二章：渲染与动画', deadline: '2025-11-25 23:59', status: 'ended', submitCount: 70 }
    ],
    examList: [
      { id: 9, title: '3D 建模中期考试', type: 'mid', time: '2025-10-10 14:00-16:00', duration: '120 分钟', participantCount: 75 },
      { id: 10, title: '3D 建模结课作品', type: 'final', time: '2025-11-15 09:00-12:00', duration: '180 分钟', participantCount: 75 }
    ],
    resourceStats: [
      { id: 9, name: 'Blender建模教程.pdf', type: 'document', size: '4.2 MB', viewCount: 160, downloadCount: 145, lastViewTime: '2025-11-12 09:20' },
      { id: 10, name: 'Blender渲染实战.mp4', type: 'video', size: '145.7 MB', viewCount: 155, downloadCount: 62, lastViewTime: '2025-11-18 16:10' }
    ]
  }
]);

// 教学资源数据
const resourceTypes = ref([
  { id: 'all', name: '全部资源' },
  { id: 'document', name: '文档' },
  { id: 'video', name: '视频' },
  { id: 'image', name: '图片' },
  { id: 'simulation', name: '仿真资源' },
  { id: '3d', name: '3D模型' }
]);

const courseResources = ref([
  {
    id: 1,
    name: 'Midjourney指令手册.pdf',
    type: 'document',
    format: 'pdf',
    size: '2.8 MB',
    uploadTime: '2025-10-15',
    status: 'published',
    courseId: '1',
    courseName: 'AI 绘画实战进阶课程',
    cover: 'https://picsum.photos/200/150?random=11'
  },
  {
    id: 2,
    name: 'Stable Diffusion调参实战.mp4',
    type: 'video',
    format: 'mp4',
    size: '156.2 MB',
    uploadTime: '2025-10-16',
    status: 'published',
    courseId: '1',
    courseName: 'AI 绘画实战进阶课程',
    cover: 'https://picsum.photos/200/150?random=12'
  },
  {
    id: 3,
    name: '交互设计规范手册.pdf',
    type: 'document',
    format: 'pdf',
    size: '3.5 MB',
    uploadTime: '2025-09-18',
    status: 'published',
    courseId: '2',
    courseName: '数字媒体交互设计',
    cover: 'https://picsum.photos/200/150?random=13'
  },
  {
    id: 4,
    name: 'Figma原型实战教程.mp4',
    type: 'video',
    format: 'mp4',
    size: '120.5 MB',
    uploadTime: '2025-09-20',
    status: 'published',
    courseId: '2',
    courseName: '数字媒体交互设计',
    cover: 'https://picsum.photos/200/150?random=14'
  },
  {
    id: 5,
    name: 'Unity材质库.zip',
    type: 'document',
    format: 'zip',
    size: '12.8 MB',
    uploadTime: '2025-08-25',
    status: 'published',
    courseId: '3',
    courseName: 'Unity 游戏场景开发',
    cover: 'https://picsum.photos/200/150?random=15'
  }
]);

// 教学团队数据
const teamTab = ref('created');
const teacherTeams = ref([
  {
    id: 1,
    name: '数字媒体教学团队',
    leader: '李老师',
    memberCount: 5,
    courseCount: 5,
    createTime: '2025-01-10',
    hover: false
  },
  {
    id: 2,
    name: '3D设计教学团队',
    leader: '张老师',
    memberCount: 3,
    courseCount: 2,
    createTime: '2025-02-15',
    hover: false
  }
]);

// 教学班数据
const classSearch = ref('');
const teachingClasses = ref([
  {
    id: 1,
    className: 'AI绘画实战班-01',
    courseName: 'AI 绘画实战进阶课程',
    studentCount: 45,
    startDate: '2025-10-08',
    endDate: '2026-01-15',
    status: 'ongoing',
    hover: false
  },
  {
    id: 2,
    className: '交互设计精品班-02',
    courseName: '数字媒体交互设计',
    studentCount: 38,
    startDate: '2025-09-20',
    endDate: '2026-01-20',
    status: 'ongoing',
    hover: false
  },
  {
    id: 3,
    className: '3D建模基础班-01',
    courseName: '3D 建模与渲染',
    studentCount: 30,
    startDate: '2025-06-10',
    endDate: '2025-12-10',
    status: 'ended',
    hover: false
  }
]);

// 试题库数据
const questionSearch = ref('');
const questionType = ref('');
const questionCourse = ref('');
const isAddQuestionOpen = ref(false);
const questionForm = ref({
  type: 'single',
  title: '',
  options: [{ content: '', isCorrect: false }],
  correctAnswer: '',
  difficulty: 3,
  courseId: '',
  analysis: ''
});

const questions = ref([
  {
    id: 1,
    title: '以下哪种工具不是AI绘画常用工具？',
    type: 'single',
    difficulty: 2,
    courseId: '1',
    courseName: 'AI 绘画实战进阶课程',
    createTime: '2025-12-16',
    hover: false
  },
  {
    id: 2,
    name: 'Figma中常用的交互原型组件有哪些？（多选）',
    type: 'multiple',
    difficulty: 3,
    courseId: '2',
    courseName: '数字媒体交互设计',
    createTime: '2025-12-18',
    hover: false
  },
  {
    id: 3,
    title: 'Unity中的物理引擎可以模拟重力效果。（判断）',
    type: 'judge',
    difficulty: 1,
    courseId: '3',
    courseName: 'Unity 游戏场景开发',
    createTime: '2025-12-20',
    hover: false
  }
]);

// 计算属性：筛选试题
const filteredQuestions = computed(() => {
  return questions.value.filter(question => {
    if (questionSearch.value && !question.title.includes(questionSearch.value)) return false;
    if (questionType.value && question.type !== questionType.value) return false;
    if (questionCourse.value && question.courseId !== questionCourse.value) return false;
    return true;
  });
});

// 方法：导航切换
const handleNavChange = (nav) => {
  activeNav.value = nav;
  showCourseDetail.value = false; // 切换导航时关闭课程详情
};

// 方法：课程详情相关
const handleOpenCourseDetail = (course) => {
  currentCourse.value = course;
  showCourseDetail.value = true;
};

const handleBackToList = () => {
  showCourseDetail.value = false;
};

// 方法：试题操作
const addOption = () => {
  questionForm.value.options.push({ content: '', isCorrect: false });
};

const removeOption = (index) => {
  questionForm.value.options.splice(index, 1);
};

const saveQuestion = () => {
  if (!questionForm.value.title) {
    ElMessage.warning('请输入题目内容');
    return;
  }
  
  const newQuestion = {
    id: questions.value.length + 1,
    title: questionForm.value.title,
    type: questionForm.value.type,
    difficulty: questionForm.value.difficulty,
    courseId: questionForm.value.courseId,
    courseName: courses.value.find(c => c.id === questionForm.value.courseId)?.name || '',
    createTime: new Date().toLocaleDateString(),
    hover: false
  };
  
  questions.value.unshift(newQuestion);
  isAddQuestionOpen.value = false;
  ElMessage.success('试题添加成功');
  
  // 重置表单
  questionForm.value = {
    type: 'single',
    title: '',
    options: [{ content: '', isCorrect: false }],
    correctAnswer: '',
    difficulty: 3,
    courseId: '',
    analysis: ''
  };
};

const resetQuestionFilter = () => {
  questionSearch.value = '';
  questionType.value = '';
  questionCourse.value = '';
};

// 格式化题型显示
const formatQuestionType = (type) => {
  const typeMap = {
    'single': '单选题',
    'multiple': '多选题',
    'judge': '判断题',
    'essay': '简答题',
    'fill': '填空题'
  };
  return typeMap[type] || type;
};
</script>

<style scoped>
/* 导航栏样式优化 */
.nav-tabs {
  --el-tabs-active-color: #1989fa;
  --el-tabs-item-font-size: 15px;
  --el-tabs-ink-bar-color: #1989fa;
}

.nav-tabs :deep(.el-tabs__item) {
  padding: 10px 16px;
  margin: 0 4px;
  border-radius: 6px !important;
  transition: all 0.2s ease;
}

.nav-tabs :deep(.el-tabs__item:hover) {
  color: #1989fa;
  background-color: #f0f7ff;
}

.nav-tabs :deep(.el-tabs__item.is-active) {
  color: white !important;
  background-color: #1989fa !important;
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

/* 按钮样式优化 */
:deep(.el-button) {
  transition: all 0.2s ease;
}

:deep(.el-button--primary) {
  background-color: #1989fa;
  border-color: #1989fa;
}

:deep(.el-button--primary:hover) {
  background-color: #0f7ae5;
  border-color: #0f7ae5;
}

/* 标签样式优化 */
:deep(.el-tag) {
  --el-tag-border-radius: 4px;
  font-size: 12px;
  padding: 2px 8px;
}

/* 输入框样式优化 */
:deep(.el-input__wrapper) {
  border-radius: 6px;
  box-shadow: none;
  border-color: #e5e7eb;
}

:deep(.el-input__wrapper:focus-within) {
  border-color: #1989fa;
  box-shadow: 0 0 0 2px rgba(25, 137, 250, 0.1);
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

/* 整体间距优化 */
.container {
  max-width: 1440px;
}

/* 响应式适配 */
@media (max-width: 768px) {
  .nav-tabs :deep(.el-tabs__item) {
    padding: 8px 12px;
    font-size: 14px;
  }
  
  :deep(.el-table) {
    font-size: 13px;
  }
}

/* 教学团队/教学班按钮优化 */
:deep(.el-button--small) {
  padding: 6px 12px !important;
  font-size: 13px !important;
  border-radius: 8px !important;
}
</style>