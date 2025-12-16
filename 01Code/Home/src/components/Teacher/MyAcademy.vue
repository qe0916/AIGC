<template>
  <div class="p-6 bg-gray-50 min-h-screen">
    <h2 class="text-2xl font-bold text-gray-800 mb-6">我的学堂</h2>

    <!-- 1. 顶部 Tab -->
    <div class="bg-white p-4 rounded-xl shadow-sm border border-gray-100 mb-6">
      <el-tabs v-model="activeTab" class="academy-tabs">
        <el-tab-pane label="学习课程" name="courses"></el-tab-pane>
        <el-tab-pane label="学习计划" name="plan"></el-tab-pane>
      </el-tabs>
    </div>

    <!-- 2. 学习课程列表 -->
    <div v-if="activeTab === 'courses'">
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
        <div 
          v-for="course in courseList" 
          :key="course.id" 
          class="bg-white rounded-xl shadow-sm hover:shadow-md hover:-translate-y-1 transition-all duration-300 overflow-hidden border border-gray-100 flex flex-col h-full group"
        >
          <!-- 修复核心：
               1. 使用 aspect-video (16:9) 替代固定高度，保证响应式比例统一
               2. el-image 添加 fit="cover" 属性，确保图片只裁剪不拉伸 
          -->
          <div class="relative aspect-video w-full bg-gray-200 overflow-hidden shrink-0">
            <el-image 
              :src="course.cover" 
              fit="cover"
              class="w-full h-full transition-transform duration-700 group-hover:scale-110"
              loading="lazy"
            >
              <!-- 图片加载失败占位 -->
              <template #error>
                <div class="flex items-center justify-center w-full h-full bg-gray-100 text-gray-300">
                  <el-icon class="text-3xl"><Picture /></el-icon>
                </div>
              </template>
            </el-image>
            
            <!-- 状态标签 -->
            <div class="absolute top-2 right-2 z-10">
              <el-tag v-if="course.progress === 100" type="success" effect="dark" size="small" class="shadow-sm border-none">已结课</el-tag>
              <el-tag v-else-if="course.progress > 0" type="primary" effect="dark" size="small" class="shadow-sm border-none">学习中</el-tag>
              <el-tag v-else type="info" effect="dark" size="small" class="shadow-sm border-none">未开始</el-tag>
            </div>

            <!-- 学期标签 (底部渐变遮罩) -->
            <div class="absolute bottom-0 left-0 right-0 bg-gradient-to-t from-black/70 to-transparent p-3 pt-8 flex items-end">
               <span class="text-white text-xs bg-white/20 backdrop-blur-md px-2 py-0.5 rounded border border-white/30">
                 {{ course.term }}
               </span>
            </div>
          </div>

          <!-- 课程内容 -->
          <div class="p-5 flex flex-col flex-1">
            <h3 class="font-bold text-lg text-gray-900 mb-3 line-clamp-2 min-h-[3.5rem] leading-snug" :title="course.title">{{ course.title }}</h3>
            
            <!-- 进度条 -->
            <div class="mb-4">
              <div class="flex justify-between text-xs text-gray-500 mb-1.5">
                <span class="font-medium">学习进度</span>
                <span class="font-bold text-blue-600">{{ course.progress }}%</span>
              </div>
              <el-progress 
                :percentage="course.progress" 
                :show-text="false" 
                :stroke-width="8" 
                :color="customColors" 
                class="rounded-full overflow-hidden"
              />
            </div>

            <!-- 底部信息 -->
            <div class="mt-auto flex justify-between items-center pt-4 border-t border-gray-50">
              <span class="text-xs text-gray-400 flex items-center">
                <el-icon class="mr-1"><Clock /></el-icon>
                {{ course.progress === 0 ? '从未开始' : `上次: ${course.lastStudy}` }}
              </span>
              <el-button type="primary" size="small" round @click="handleStudy(course)" class="px-4">
                {{ course.progress === 0 ? '开始学习' : '继续学习' }}
              </el-button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 3. 学习计划 (空状态) -->
    <div v-else class="flex flex-col items-center justify-center py-24 bg-white rounded-xl border border-dashed border-gray-200">
      <el-empty description="暂无学习计划" :image-size="140" />
      <el-button type="primary" plain round class="mt-4">
        <el-icon class="mr-1"><Plus /></el-icon> 创建新计划
      </el-button>
    </div>

  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Clock, Plus, Picture } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { courseList } from '@/mock/academyData.js'

const activeTab = ref('courses')

const customColors = [
  { color: '#909399', percentage: 20 },
  { color: '#e6a23c', percentage: 40 },
  { color: '#409eff', percentage: 80 },
  { color: '#67c23a', percentage: 100 },
]

const handleStudy = (course) => {
  ElMessage.primary(`进入课程学习：${course.title}`)
}
</script>

<style scoped>
.academy-tabs :deep(.el-tabs__nav-wrap::after) {
  height: 1px;
  background-color: #f3f4f6;
}
.academy-tabs :deep(.el-tabs__item) {
  font-size: 16px;
  font-weight: 500;
}
</style>