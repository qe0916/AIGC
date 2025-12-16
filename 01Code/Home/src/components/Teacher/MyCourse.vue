<template>
  <div class="container mx-auto p-6">
    <!-- 1. 课程列表页面 -->
    <div v-if="!currentCourseId" class="space-y-8">
      <!-- 顶部操作区 -->
      <div class="flex flex-col md:flex-row md:items-center md:justify-between gap-4">
        <h2 class="text-2xl font-bold text-gray-800">我的课堂</h2>
        <el-button 
          type="primary" 
          icon="Plus" 
          size="large" 
          @click="handleCreateCourse" 
          class="w-[180px] h-[48px] text-base rounded-lg"
        >
          新建教学课堂
        </el-button>
      </div>

      <!-- 筛选栏（解决按钮间距+输入框样式） -->
      <div class="bg-white p-5 rounded-lg shadow-sm border border-gray-100">
        <!-- 审核状态（增加按钮间距） -->
        <div class="flex items-center gap-4 mb-4">
          <span class="text-gray-700 font-medium text-base min-w-[80px]">审核状态：</span>
          <el-radio-group v-model="approvalStatus" size="large" class="flex gap-2">
            <el-radio-button label="" class="w-[80px] h-[40px] text-base rounded-md">全部</el-radio-button>
            <el-radio-button label="approved" class="w-[80px] h-[40px] text-base rounded-md">审核通过</el-radio-button>
            <el-radio-button label="rejected" class="w-[80px] h-[40px] text-base rounded-md">未通过</el-radio-button>
            <el-radio-button label="pending" class="w-[80px] h-[40px] text-base rounded-md">未审核</el-radio-button>
          </el-radio-group>
        </div>

        <!-- 课程状态（增加按钮间距） -->
        <div class="flex items-center gap-4 mb-4">
          <span class="text-gray-700 font-medium text-base min-w-[80px]">课程状态：</span>
          <el-radio-group v-model="courseStatus" size="large" class="flex gap-2">
            <el-radio-button label="" class="w-[80px] h-[40px] text-base rounded-md">全部</el-radio-button>
            <el-radio-button label="ongoing" class="w-[80px] h-[40px] text-base rounded-md">进行中</el-radio-button>
            <el-radio-button label="ended" class="w-[80px] h-[40px] text-base rounded-md">已结束</el-radio-button>
          </el-radio-group>
        </div>

        <!-- 课程名称搜索（输入框圆角+贴合边框） -->
        <div class="flex items-center gap-4">
          <span class="text-gray-700 font-medium text-base min-w-[80px]">课程名称：</span>
          <el-input
            v-model="searchKeyword"
            placeholder="请输入课程名称"
            size="large"
            class="w-[300px] h-[40px] text-base rounded-md border border-gray-300 focus:border-blue-500 focus:ring-1 focus:ring-blue-500"
            :style="{ '--el-input-focus-border-color': '#165dff', '--el-input-border-radius': '6px' }"
          />
          <el-button 
            type="default" 
            size="large" 
            @click="handleResetFilter" 
            class="w-[80px] h-[40px] text-base rounded-md"
          >
            重置
          </el-button>
        </div>
      </div>

      <!-- 课程类型选项卡 -->
      <div class="bg-white p-4 rounded-lg shadow-sm border border-gray-100">
        <el-radio-group v-model="activeTabType" size="large" class="flex gap-6">
          <el-radio-button label="all" class="border-0 rounded-none border-b-2 border-primary text-base font-medium px-0">全部课程</el-radio-button>
          <el-radio-button label="video" class="border-0 rounded-none text-base font-medium px-0">视频课程</el-radio-button>
          <el-radio-button label="simulation" class="border-0 rounded-none text-base font-medium px-0">仿真课程</el-radio-button>
        </el-radio-group>
      </div>

      <!-- 课程列表 -->
      <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
        <el-card
          v-for="course in filteredCourses"
          :key="course.id"
          class="overflow-hidden hover:shadow-xl transition-all duration-300 cursor-pointer border border-gray-100"
          @click="navigateToDetail(course.id)"
        >
          <!-- 课程封面 -->
          <div class="relative h-52 bg-gray-100">
            <img :src="course.coverImage" alt="课程封面" class="w-full h-full object-cover">
            <el-tag :type="course.type === 'video' ? 'primary' : 'success'" class="absolute top-3 left-3 text-base px-3 py-1">
              {{ course.type === 'video' ? '视频课程' : '仿真课程' }}
            </el-tag>
          </div>
          <!-- 课程信息 -->
          <div class="p-5">
            <h3 class="text-xl font-semibold mb-3 line-clamp-1">{{ course.name }}</h3>
            <div class="flex flex-wrap gap-2 text-sm text-gray-500 mb-4">
              <span>{{ course.college }} | {{ course.major }}</span>
              <span>{{ course.studentCount }}人学习</span>
              <span>★ {{ course.rating }}</span>
            </div>
            <div class="flex justify-between items-center">
              <el-tag :type="course.approvalStatus === 'approved' ? 'success' : 'warning'" size="large" class="text-base px-3">
                {{ course.approvalStatus === 'approved' ? '审核通过' : '未审核' }}
              </el-tag>
              <el-tag :type="course.status === 'ongoing' ? 'success' : 'info'" size="large" class="text-base px-3">
                {{ course.status === 'ongoing' ? '进行中' : '已结束' }}
              </el-tag>
            </div>
          </div>
        </el-card>
      </div>
    </div>

    <!-- 2. 课程详情页面（文字对齐+控件统一） -->
    <div v-else class="space-y-8">
      <!-- 详情页顶部 -->
      <div class="flex items-center gap-4">
        <el-button 
          type="default" 
          icon="ArrowLeft" 
          @click="navigateBack" 
          size="large" 
          class="w-[140px] h-[48px] text-base rounded-lg"
        >
          返回课程列表
        </el-button>
        <h2 class="text-2xl font-bold text-gray-800">
          {{ currentCourse?.name || '课程详情' }}
        </h2>
      </div>

      <!-- 课程基础信息（文字左对齐+控件统一） -->
      <div class="bg-white p-6 rounded-lg shadow-sm border border-gray-100 flex flex-col lg:flex-row gap-8">
        <!-- 左侧：封面+状态 -->
        <div class="w-full lg:w-1/4 flex flex-col gap-4">
          <!-- 课程封面（统一尺寸） -->
          <div class="w-full h-64 border border-gray-200 rounded overflow-hidden">
            <img :src="currentCourse?.coverImage" alt="课程封面" class="w-full h-full object-cover">
          </div>
          <!-- 课程状态标签 -->
          <div class="flex flex-col gap-3">
            <el-tag type="primary" size="large" class="w-fit text-base px-4 py-1.5 rounded-md">
              {{ currentCourse?.type === 'video' ? '视频课程' : '仿真课程' }}
            </el-tag>
            <el-tag type="success" size="large" class="w-fit text-base px-4 py-1.5 rounded-md">
              {{ currentCourse?.status === 'ongoing' ? '正在进行' : '已结束' }}
            </el-tag>
          </div>
        </div>

        <!-- 右侧：信息表单（文字左对齐） -->
        <div class="w-full lg:w-3/4">
          <!-- 课程ID+创建时间（左对齐） -->
          <div class="mb-6 text-gray-500 text-base">
            <p>课程ID：{{ currentCourse?.id }}</p>
            <p>创建时间：{{ currentCourse?.createTime }}</p>
          </div>

          <!-- 编辑按钮（固定位置） -->
          <div class="flex justify-end mb-6">
            <el-button 
              type="text" 
              @click="isEditing = true" 
              v-if="!isEditing" 
              class="text-blue-600 text-base w-[80px] text-center"
            >
              编辑
            </el-button>
          </div>

          <!-- 信息表单（标签左对齐+输入框统一宽度） -->
          <el-form :model="courseForm" label-width="120px" class="space-y-5" label-position="left">
            <el-form-item label="所属学院" class="text-base">
              <el-input 
                v-model="courseForm.college" 
                :disabled="!isEditing" 
                size="large" 
                class="w-full lg:w-3/4 h-[48px] text-base rounded-md" 
                :style="{ '--el-input-border-radius': '6px' }"
              />
            </el-form-item>
            <el-form-item label="所属专业" class="text-base">
              <el-input 
                v-model="courseForm.major" 
                :disabled="!isEditing" 
                size="large" 
                class="w-full lg:w-3/4 h-[48px] text-base rounded-md" 
                :style="{ '--el-input-border-radius': '6px' }"
              />
            </el-form-item>
            <el-form-item label="课程负责人" class="text-base">
              <el-input 
                v-model="courseForm.teacherTeam" 
                :disabled="!isEditing" 
                size="large" 
                class="w-full lg:w-3/4 h-[48px] text-base rounded-md" 
                :style="{ '--el-input-border-radius': '6px' }"
              />
            </el-form-item>
            <el-form-item label="课程简介" class="text-base">
              <el-input 
                v-model="courseForm.description" 
                type="textarea" 
                :rows="5" 
                :disabled="!isEditing" 
                size="large" 
                class="w-full lg:w-3/4 text-base rounded-md" 
                :style="{ '--el-input-border-radius': '6px' }"
              />
            </el-form-item>
          </el-form>

          <!-- 保存/取消按钮（统一尺寸） -->
          <div class="flex gap-4 mt-6" v-if="isEditing">
            <el-button 
              type="default" 
              size="large" 
              @click="cancelEdit" 
              class="w-[120px] h-[48px] text-base rounded-lg"
            >
              取消
            </el-button>
            <el-button 
              type="primary" 
              size="large" 
              @click="saveCourseInfo" 
              class="w-[120px] h-[48px] text-base rounded-lg"
            >
              保存
            </el-button>
          </div>
        </div>
      </div>

      <!-- 课程功能选项卡 -->
      <el-tabs v-model="activeDetailTab" type="border-card" class="bg-white" size="large">
        <el-tab-pane label="课程信息" name="info" class="text-base"></el-tab-pane>
        <el-tab-pane label="教学团队" name="team" class="text-base"></el-tab-pane>
        <el-tab-pane label="课程学员" name="students" class="text-base"></el-tab-pane>
        <el-tab-pane label="课程内容" name="content" class="text-base"></el-tab-pane>
        <el-tab-pane label="课程图谱" name="graph" v-if="currentCourse?.type === 'video'" class="text-base"></el-tab-pane>
        <el-tab-pane label="课程资源" name="resources" class="text-base"></el-tab-pane>
        <el-tab-pane label="实训资源" name="training" v-if="currentCourse?.type === 'simulation'" class="text-base"></el-tab-pane>
        <el-tab-pane label="作业考试" name="exams" class="text-base"></el-tab-pane>
        <el-tab-pane label="教学互动" name="interaction" v-if="currentCourse?.type === 'video'" class="text-base"></el-tab-pane>
        <el-tab-pane label="学生成绩" name="scores" class="text-base"></el-tab-pane>
        <el-tab-pane label="数据统计" name="stats" class="text-base"></el-tab-pane>
        <el-tab-pane label="试题库" name="questionBank" class="text-base"></el-tab-pane>
        <el-tab-pane label="更多功能" name="more" v-if="currentCourse?.type === 'video'" class="text-base"></el-tab-pane>
      </el-tabs>

      <!-- 选项卡内容区域 -->
      <div class="bg-white p-6 rounded-lg shadow-sm min-h-[400px]">
        <!-- 教学团队 -->
        <div v-if="activeDetailTab === 'team'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="text-xl font-semibold">教学团队管理</h4>
            <el-button 
              type="primary" 
              icon="Plus" 
              size="large" 
              class="w-[140px] h-[48px] text-base rounded-lg"
            >
              添加成员
            </el-button>
          </div>
          <el-tabs v-model="teamSubTab" type="card" class="mb-5" size="large">
            <el-tab-pane label="我创建的" name="created" class="text-base"></el-tab-pane>
            <el-tab-pane label="我加入的" name="joined" class="text-base"></el-tab-pane>
          </el-tabs>
          <el-table :data="teacherTeamList" border style="width: 100%" size="large">
            <el-table-column label="姓名" prop="name" width="120" class="text-base"></el-table-column>
            <el-table-column label="角色" prop="role" width="120" class="text-base"></el-table-column>
            <el-table-column label="所属单位" prop="organization" width="180" class="text-base"></el-table-column>
            <el-table-column label="简介" prop="intro" class="text-base"></el-table-column>
            <el-table-column label="操作" width="180" class="text-base">
              <template #default>
                <el-button type="text" size="large" class="text-base w-[60px]">编辑</el-button>
                <el-button type="text" size="large" text-color="#ff4d4f" class="text-base w-[60px]">移除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <!-- 课程资源 -->
        <div v-if="activeDetailTab === 'resources'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="text-xl font-semibold">教学资源管理</h4>
            <div class="flex gap-3">
              <el-button 
                type="primary" 
                icon="FolderAdd" 
                size="large" 
                class="w-[140px] h-[48px] text-base rounded-lg"
              >
                新建文件夹
              </el-button>
              <el-upload
                class="upload-demo"
                action="#"
                :file-list="resourceFileList"
                :before-upload="handleResourceUpload"
                multiple
              >
                <el-button 
                  type="primary" 
                  icon="Upload" 
                  size="large" 
                  class="w-[140px] h-[48px] text-base rounded-lg"
                >
                  上传文件
                </el-button>
              </el-upload>
            </div>
          </div>
          <el-input
            v-model="resourceSearch"
            placeholder="搜索文件名"
            prefix="Search"
            class="w-72 mb-5 text-base"
            size="large"
            :style="{ '--el-input-border-radius': '6px' }"
          ></el-input>
          <el-table :data="resourceList" border style="width: 100%" size="large">
            <el-table-column label="文件名" prop="name" class="text-base"></el-table-column>
            <el-table-column label="类型" prop="type" width="100" class="text-base"></el-table-column>
            <el-table-column label="大小" prop="size" width="100" class="text-base"></el-table-column>
            <el-table-column label="上传时间" prop="uploadTime" width="180" class="text-base"></el-table-column>
            <el-table-column label="引用次数" prop="referenceCount" width="100" class="text-base"></el-table-column>
            <el-table-column label="操作" width="220" class="text-base">
              <template #default>
                <el-button type="text" size="large" class="text-base w-[60px]">下载</el-button>
                <el-button type="text" size="large" class="text-base w-[60px]">预览</el-button>
                <el-button type="text" size="large" class="text-base w-[60px]">引用</el-button>
                <el-button type="text" size="large" text-color="#ff4d4f" class="text-base w-[60px]">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <!-- 试题库 -->
        <div v-if="activeDetailTab === 'questionBank'">
          <div class="flex justify-between items-center mb-6">
            <h4 class="text-xl font-semibold">试题库管理</h4>
            <el-button 
              type="primary" 
              icon="Plus" 
              size="large" 
              @click="isAddQuestionOpen = true" 
              class="w-[140px] h-[48px] text-base rounded-lg"
            >
              新增试题
            </el-button>
          </div>
          <div class="flex flex-wrap gap-4 mb-5">
            <el-input
              v-model="questionSearch"
              placeholder="搜索题目"
              prefix="Search"
              class="w-full md:w-72 text-base"
              size="large"
              :style="{ '--el-input-border-radius': '6px' }"
            ></el-input>
            <el-select
              v-model="questionType"
              placeholder="选择题型"
              class="w-full md:w-56 text-base"
              size="large"
              :style="{ '--el-select-border-radius': '6px' }"
            >
              <el-option label="全部" value=""></el-option>
              <el-option label="单选题" value="single"></el-option>
              <el-option label="多选题" value="multiple"></el-option>
              <el-option label="判断题" value="judge"></el-option>
              <el-option label="简答题" value="essay"></el-option>
              <el-option label="填空题" value="fill"></el-option>
            </el-select>
            <el-date-picker
              v-model="createTimeRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              class="w-full md:w-72 text-base"
              size="large"
              :style="{ '--el-date-picker-border-radius': '6px' }"
            ></el-date-picker>
            <el-button 
              type="default" 
              size="large" 
              @click="resetQuestionFilter" 
              class="w-[100px] h-[48px] text-base rounded-lg"
            >
              重置
            </el-button>
          </div>
          <el-table :data="questionList" border style="width: 100%" size="large">
            <el-table-column label="题目" prop="title" class="text-base"></el-table-column>
            <el-table-column label="题型" prop="type" width="120" class="text-base">
              <template #default="scope">
                <el-tag size="large" class="text-base rounded-md">
                  {{ 
                    scope.row.type === 'single' ? '单选题' :
                    scope.row.type === 'multiple' ? '多选题' :
                    scope.row.type === 'judge' ? '判断题' :
                    scope.row.type === 'essay' ? '简答题' : '填空题'
                  }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="创建时间" prop="createTime" width="180" class="text-base"></el-table-column>
            <el-table-column label="关联课程" prop="relatedCourse" width="180" class="text-base"></el-table-column>
            <el-table-column label="操作" width="220" class="text-base">
              <template #default>
                <el-button type="text" size="large" class="text-base w-[60px]">编辑</el-button>
                <el-button type="text" size="large" class="text-base w-[60px]">预览</el-button>
                <el-button type="text" size="large" class="text-base w-[60px]">关联</el-button>
                <el-button type="text" size="large" text-color="#ff4d4f" class="text-base w-[60px]">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>

        <!-- 更多功能 -->
        <div v-if="activeDetailTab === 'more'">
          <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
            <el-card class="hover:shadow-md transition-shadow border border-gray-100 rounded-lg">
              <div class="text-center p-8">
                <el-icon class="text-5xl text-primary mb-5"><Bell /></el-icon>
                <h5 class="text-lg font-semibold mb-3">课程通知</h5>
                <p class="text-gray-500 text-base mb-5">发布公告、作业提醒</p>
                <el-button 
                  type="primary" 
                  size="large" 
                  class="w-[140px] h-[48px] text-base rounded-lg"
                >
                  发布通知
                </el-button>
              </div>
            </el-card>
            <el-card class="hover:shadow-md transition-shadow border border-gray-100 rounded-lg">
              <div class="text-center p-8">
                <el-icon class="text-5xl text-success mb-5"><Check /></el-icon>
                <h5 class="text-lg font-semibold mb-3">课堂签到</h5>
                <p class="text-gray-500 text-base mb-5">发起签到、查看记录</p>
                <el-button 
                  type="primary" 
                  size="large" 
                  class="w-[140px] h-[48px] text-base rounded-lg"
                >
                  发起签到
                </el-button>
              </div>
            </el-card>
            <el-card class="hover:shadow-md transition-shadow border border-gray-100 rounded-lg">
              <div class="text-center p-8">
                <el-icon class="text-5xl text-warning mb-5"><HelpFilled /></el-icon>
                <h5 class="text-lg font-semibold mb-3">AI助手</h5>
                <p class="text-gray-500 text-base mb-5">智能答疑、课程辅助</p>
                <el-button 
                  type="primary" 
                  size="large" 
                  class="w-[140px] h-[48px] text-base rounded-lg"
                >
                  打开AI助手
                </el-button>
              </div>
            </el-card>
          </div>
        </div>

        <!-- 其他未完善模块 -->
        <div v-else class="flex items-center justify-center h-64">
          <el-empty description="该功能模块正在开发中" size="large"></el-empty>
        </div>
      </div>
    </div>

    <!-- 新建课程弹窗 -->
    <el-dialog
      v-model="isCreateCourseOpen"
      title="新建教学课堂"
      width="800px"
      size="large"
    >
      <el-form :model="createForm" :rules="createRules" ref="createFormRef" label-width="120px" class="space-y-5 text-base" label-position="left">
        <el-form-item label="课程名称" prop="name" class="text-base">
          <el-input v-model="createForm.name" placeholder="请输入课程名称" size="large" class="text-base h-12 rounded-md" :style="{ '--el-input-border-radius': '6px' }" />
        </el-form-item>
        <el-form-item label="课程类型" prop="type" class="text-base">
          <el-select v-model="createForm.type" placeholder="请选择课程类型" size="large" class="text-base h-12 rounded-md" :style="{ '--el-select-border-radius': '6px' }">
            <el-option label="视频课程" value="video"></el-option>
            <el-option label="仿真课程" value="simulation"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="所属学院" prop="college" class="text-base">
          <el-input v-model="createForm.college" placeholder="请输入所属学院" size="large" class="text-base h-12 rounded-md" :style="{ '--el-input-border-radius': '6px' }" />
        </el-form-item>
        <el-form-item label="所属专业" prop="major" class="text-base">
          <el-input v-model="createForm.major" placeholder="请输入所属专业" size="large" class="text-base h-12 rounded-md" :style="{ '--el-input-border-radius': '6px' }" />
        </el-form-item>
        <el-form-item label="课程负责人" prop="teacherTeam" class="text-base">
          <el-input v-model="createForm.teacherTeam" placeholder="请输入负责人姓名" size="large" class="text-base h-12 rounded-md" :style="{ '--el-input-border-radius': '6px' }" />
        </el-form-item>
        <el-form-item label="课程封面" class="text-base">
          <el-upload
            class="avatar-uploader"
            action="#"
            :file-list="createFileList"
            :before-upload="handleCreateCoverUpload"
            list-type="picture-card"
            accept="image/jpeg,image/png"
          >
            <div class="w-full h-40 flex items-center justify-center border-dashed border-gray-300 rounded-lg">
              <i class="el-icon-plus avatar-uploader-icon text-3xl text-gray-400"></i>
            </div>
          </el-upload>
          <div class="text-sm text-gray-500 mt-2">支持JPG/PNG，建议尺寸800x400</div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button 
          size="large" 
          @click="isCreateCourseOpen = false" 
          class="w-[120px] h-[48px] text-base rounded-lg"
        >
          取消
        </el-button>
        <el-button 
          type="primary" 
          size="large" 
          @click="submitCreateForm" 
          class="w-[120px] h-[48px] text-base rounded-lg"
        >
          提交
        </el-button>
      </template>
    </el-dialog>

    <!-- 新增试题弹窗 -->
    <el-dialog v-model="isAddQuestionOpen" title="新增试题" width="700px" size="large">
      <el-form :model="questionForm" label-width="90px" class="space-y-5 text-base" label-position="left">
        <el-form-item label="题型" class="text-base">
          <el-select v-model="questionForm.type" required size="large" class="text-base h-12 rounded-md" :style="{ '--el-select-border-radius': '6px' }">
            <el-option label="单选题" value="single"></el-option>
            <el-option label="多选题" value="multiple"></el-option>
            <el-option label="判断题" value="judge"></el-option>
            <el-option label="简答题" value="essay"></el-option>
            <el-option label="填空题" value="fill"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="题目" class="text-base">
          <el-input v-model="questionForm.title" type="textarea" :rows="4" required size="large" class="text-base rounded-md" :style="{ '--el-input-border-radius': '6px' }" />
        </el-form-item>
        <el-form-item label="选项" v-if="['single', 'multiple', 'judge'].includes(questionForm.type)" class="text-base">
          <div v-for="(option, index) in questionForm.options" :key="index" class="flex gap-3 mb-3">
            <el-input v-model="option.content" placeholder="选项内容" class="flex-1 text-base h-12 rounded-md" size="large" :style="{ '--el-input-border-radius': '6px' }" />
            <el-checkbox v-if="questionForm.type === 'multiple'" v-model="option.isCorrect" size="large" class="self-center text-base">正确</el-checkbox>
            <el-radio v-if="questionForm.type === 'single'" v-model="questionForm.correctAnswer" :label="index" size="large" class="self-center text-base">正确</el-radio>
            <el-button type="text" icon="Delete" size="large" @click="removeOption(index)" text-color="#ff4d4f" class="self-center text-base w-[80px] rounded-md">删除</el-button>
          </div>
          <el-button type="text" icon="Plus" size="large" @click="addOption" class="text-base w-[120px] rounded-md">添加选项</el-button>
        </el-form-item>
        <el-form-item label="正确答案" v-if="questionForm.type === 'judge'" class="text-base">
          <el-radio-group v-model="questionForm.correctAnswer" size="large" class="text-base">
            <el-radio label="true" class="text-base">正确</el-radio>
            <el-radio label="false" class="text-base">错误</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="解析" class="text-base">
          <el-input v-model="questionForm.analysis" type="textarea" :rows="3" size="large" class="text-base rounded-md" :style="{ '--el-input-border-radius': '6px' }" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button 
          size="large" 
          @click="isAddQuestionOpen = false" 
          class="w-[120px] h-[48px] text-base rounded-lg"
        >
          取消
        </el-button>
        <el-button 
          type="primary" 
          size="large" 
          @click="saveQuestion" 
          class="w-[120px] h-[48px] text-base rounded-lg"
        >
          保存
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { ElMessage, ElEmpty } from 'element-plus'
import { 
  Plus, ArrowLeft, Search, FolderAdd, Upload, Delete, 
  Bell, Check, HelpFilled 
} from '@element-plus/icons-vue'

// 核心状态：控制列表/详情页切换
const currentCourseId = ref('') // 为空显示列表，有值显示详情
const currentCourse = ref(null)

// 列表页状态
const searchKeyword = ref('')
const courseStatus = ref('')
const approvalStatus = ref('')
const activeTabType = ref('all')
const isCreateCourseOpen = ref(false)

// 详情页状态
const activeDetailTab = ref('info')
const isEditing = ref(false)
const courseForm = ref({})
const coverFileList = ref([])
const teamSubTab = ref('created')

// 资源管理状态
const resourceFileList = ref([])
const resourceSearch = ref('')
const resourceList = ref([
  {
    id: 1,
    name: '课程结题报告(人工智能应用-基于华为AI平台).doc',
    type: '文档',
    size: '7.82 MB',
    uploadTime: '2025-09-19 14:47',
    referenceCount: 3
  },
  {
    id: 2,
    name: 'AIGC基础课件.pptx',
    type: '演示文稿',
    size: '12.3 MB',
    uploadTime: '2025-08-25 09:15',
    referenceCount: 5
  }
])

// 试题库状态
const questionSearch = ref('')
const questionType = ref('')
const createTimeRange = ref([])
const isAddQuestionOpen = ref(false)
const questionForm = ref({
  type: 'single',
  title: '',
  options: [{ content: '', isCorrect: false }],
  correctAnswer: '',
  analysis: ''
})
const questionList = ref([
  {
    id: 1,
    title: '以下哪种不属于AIGC的主要应用场景？',
    type: 'single',
    createTime: '2025-12-16',
    relatedCourse: 'AIGC基础课程-第1期'
  }
])

// 教学团队数据
const teacherTeamList = ref([
  {
    id: 1,
    name: '张三',
    role: '课程负责人',
    organization: '某高校',
    intro: '国家万人计划教学名师，教育部新世纪优秀人才'
  },
  {
    id: 2,
    name: '李四',
    role: '讲师',
    organization: '某高校',
    intro: '计算机应用技术博士，研究方向：人工智能'
  }
])

// 新建课程表单
const createFormRef = ref(null)
const createForm = ref({
  name: '',
  type: 'video',
  college: '',
  major: '',
  teacherTeam: '',
  coverImage: ''
})
const createRules = ref({
  name: [{ required: true, message: '请输入课程名称', trigger: 'blur' }],
  college: [{ required: true, message: '请输入所属学院', trigger: 'blur' }],
  major: [{ required: true, message: '请输入所属专业', trigger: 'blur' }],
  teacherTeam: [{ required: true, message: '请输入负责人姓名', trigger: 'blur' }]
})
const createFileList = ref([])

// 模拟课程数据
const courses = ref([
  {
    id: '1',
    name: 'AIGC基础课程-第1期',
    type: 'video',
    coverImage: 'https://picsum.photos/800/400?random=1',
    teacherTeam: '张三',
    studentCount: 120,
    rating: 4.6,
    status: 'ongoing',
    approvalStatus: 'approved',
    college: '艺术与设计学院',
    major: '数字媒体技术',
    createTime: '2025-01-15'
  },
  {
    id: '2',
    name: 'AI视频创作指南',
    type: 'simulation',
    coverImage: 'https://picsum.photos/800/400?random=2',
    teacherTeam: '王五',
    studentCount: 220,
    rating: 4.8,
    status: 'ongoing',
    approvalStatus: 'approved',
    college: '数字媒体学院',
    major: '影视制作',
    createTime: '2025-03-05'
  },
  {
    id: '3',
    name: '程序设计与问题求解2',
    type: 'simulation',
    coverImage: 'https://picsum.photos/800/400?random=3',
    teacherTeam: '赵六',
    studentCount: 180,
    rating: 4.9,
    status: 'ended',
    approvalStatus: 'approved',
    college: '计算机学院',
    major: '计算机科学与技术',
    createTime: '2024-12-01'
  }
])

// 计算属性：筛选课程
const filteredCourses = computed(() => {
  return courses.value.filter(course => {
    // 课程类型筛选
    if (activeTabType.value !== 'all' && course.type !== activeTabType.value) return false
    // 关键词筛选
    if (searchKeyword.value && !course.name.includes(searchKeyword.value)) return false
    // 状态筛选
    if (courseStatus.value && course.status !== courseStatus.value) return false
    // 审核状态筛选
    if (approvalStatus.value && course.approvalStatus !== approvalStatus.value) return false
    return true
  })
})

// 监听课程ID变化，加载详情
watch(currentCourseId, (id) => {
  if (id) {
    const course = courses.value.find(item => item.id === id)
    if (course) {
      currentCourse.value = { ...course }
      courseForm.value = { ...course }
      coverFileList.value = course.coverImage ? [{ url: course.coverImage }] : []
    }
  }
}, { immediate: true })

// 列表页方法
const navigateToDetail = (id) => {
  currentCourseId.value = id
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

const navigateBack = () => {
  currentCourseId.value = ''
  activeDetailTab.value = 'info' // 重置详情页选项卡
}

const handleResetFilter = () => {
  searchKeyword.value = ''
  courseStatus.value = ''
  approvalStatus.value = ''
}

const handleCreateCourse = () => {
  isCreateCourseOpen.value = true
}

// 详情页方法
const cancelEdit = () => {
  isEditing.value = false
  courseForm.value = { ...currentCourse.value }
}

const saveCourseInfo = () => {
  isEditing.value = false
  const index = courses.value.findIndex(item => item.id === currentCourseId.value)
  if (index > -1) {
    courses.value[index] = { ...courseForm.value }
    currentCourse.value = { ...courseForm.value }
  }
  ElMessage.success('课程信息保存成功')
}

// 文件上传方法
const handleCoverUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  if (!isImage) {
    ElMessage.error('仅支持图片格式')
    return false
  }
  return true
}

const handleResourceUpload = (file) => {
  const allowedTypes = ['image/', 'video/', 'application/msword', 'application/pdf']
  const isAllowed = allowedTypes.some(type => file.type.startsWith(type))
  if (!isAllowed) {
    ElMessage.error('不支持该文件类型')
    return false
  }
  return true
}

const handleCreateCoverUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt2M = file.size / 1024 / 1024 < 2
  if (!isImage) {
    ElMessage.error('仅支持图片格式')
    return false
  }
  if (!isLt2M) {
    ElMessage.error('图片大小不能超过2MB')
    return false
  }
  createForm.coverImage = URL.createObjectURL(file)
  return true
}

// 试题库方法
const addOption = () => {
  questionForm.value.options.push({ content: '', isCorrect: false })
}

const removeOption = (index) => {
  questionForm.value.options.splice(index, 1)
}

const saveQuestion = () => {
  if (!questionForm.value.title) {
    ElMessage.warning('请输入题目内容')
    return
  }
  const newQuestion = {
    id: questionList.value.length + 1,
    title: questionForm.value.title,
    type: questionForm.value.type,
    createTime: new Date().toLocaleDateString(),
    relatedCourse: currentCourse?.name || ''
  }
  questionList.value.unshift(newQuestion)
  isAddQuestionOpen.value = false
  ElMessage.success('试题添加成功')
  questionForm.value = {
    type: 'single',
    title: '',
    options: [{ content: '', isCorrect: false }],
    correctAnswer: '',
    analysis: ''
  }
}

const resetQuestionFilter = () => {
  questionSearch.value = ''
  questionType.value = ''
  createTimeRange.value = []
}

// 新建课程提交
const submitCreateForm = () => {
  createFormRef.value.validate((isValid) => {
    if (isValid) {
      const newCourse = {
        id: courses.value.length + 1 + '',
        name: createForm.name,
        type: createForm.type,
        coverImage: createForm.coverImage || `https://picsum.photos/800/400?random=${courses.value.length + 1}`,
        teacherTeam: createForm.teacherTeam,
        studentCount: 0,
        rating: 0,
        status: 'pending',
        approvalStatus: 'pending',
        college: createForm.college,
        major: createForm.major,
        createTime: new Date().toLocaleDateString()
      }
      courses.value.unshift(newCourse)
      isCreateCourseOpen.value = false
      createForm.value = {
        name: '',
        type: 'video',
        college: '',
        major: '',
        teacherTeam: '',
        coverImage: ''
      }
      createFileList.value = []
      ElMessage.success('课程创建成功，等待审核')
    }
  })
}
</script>

<style scoped>
/* 基础样式 */
.line-clamp-1 {
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

/* 上传组件样式 */
.avatar-uploader .el-upload {
  border: 1px dashed #dcdfe6;
  border-radius: 8px;
  cursor: pointer;
  transition: border-color 0.3s;
  width: 100%;
}

.avatar-uploader .el-upload:hover {
  border-color: #409eff;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100%;
  height: 64px;
  line-height: 64px;
  text-align: center;
}

/* 选项卡样式优化 */
:deep(.el-tabs__content) {
  padding-top: 20px;
}

/* 表格样式 */
:deep(.el-table) {
  --el-table-header-text-color: #333;
  --el-table-row-hover-bg-color: #f8fafc;
}

/* 单选按钮组样式（统一间距+圆角） */
:deep(.el-radio-group) {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

:deep(.el-radio-button__inner) {
  padding: 6px 16px;
  border-radius: 6px !important;
  font-size: 14px;
}

:deep(.el-radio-button.is-active .el-radio-button__inner) {
  background-color: #165dff;
  color: #fff;
  border-color: #165dff;
}

/* 课程类型选项卡样式 */
:deep(.el-radio-button--default.is-active .el-radio-button__inner) {
  border-bottom: 2px solid #165dff !important;
  background-color: transparent;
  color: #165dff;
  font-size: 16px;
  padding: 8px 0;
}

/* 输入框聚焦样式优化（贴合边框+圆角） */
:deep(.el-input__wrapper) {
  border-radius: 6px !important;
}
:deep(.el-input__wrapper:focus-within) {
  box-shadow: 0 0 0 1px #165dff !important;
  border-color: #165dff !important;
}

/* 卡片阴影优化 */
:deep(.el-card) {
  border-radius: 8px;
}
</style>