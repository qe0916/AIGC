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

    <!-- 2. 学习课程列表 (保持不变) -->
    <div v-if="activeTab === 'courses'">
      <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
        <div v-for="course in courseList" :key="course.id" class="bg-white rounded-xl shadow-sm hover:shadow-md transition-all duration-300 overflow-hidden border border-gray-100 flex flex-col h-full group">
          <div class="relative aspect-video w-full bg-gray-200 overflow-hidden shrink-0">
            <el-image :src="course.cover" fit="cover" class="w-full h-full transition-transform duration-700 group-hover:scale-110" loading="lazy" />
            <div class="absolute top-2 right-2 z-10">
              <el-tag v-if="course.progress === 100" type="success" effect="dark" size="small" class="shadow-sm border-none">已结课</el-tag>
              <el-tag v-else-if="course.progress > 0" type="primary" effect="dark" size="small" class="shadow-sm border-none">学习中</el-tag>
              <el-tag v-else type="info" effect="dark" size="small" class="shadow-sm border-none">未开始</el-tag>
            </div>
            <div class="absolute bottom-0 left-0 right-0 bg-gradient-to-t from-black/70 to-transparent p-3 pt-8 flex items-end">
               <span class="text-white text-xs bg-white/20 backdrop-blur-md px-2 py-0.5 rounded border border-white/30">{{ course.term }}</span>
            </div>
          </div>
          <div class="p-5 flex flex-col flex-1">
            <h3 class="font-bold text-lg text-gray-800 mb-3 line-clamp-2 min-h-[3.5rem] leading-snug" :title="course.title">{{ course.title }}</h3>
            <div class="mb-4">
              <div class="flex justify-between text-xs text-gray-500 mb-1.5">
                <span class="font-medium">学习进度</span>
                <span class="font-bold text-blue-600">{{ course.progress }}%</span>
              </div>
              <el-progress :percentage="course.progress" :show-text="false" :stroke-width="8" :color="customColors" class="rounded-full overflow-hidden" />
            </div>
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

    <!-- 3. 学习计划 -->
    <div v-else-if="activeTab === 'plan'">
      <!-- 3.1 计划列表 (如果有数据) -->
      <div v-if="myPlans.length > 0" class="space-y-4">
        <!-- 创建按钮 -->
        <div class="flex justify-end mb-4">
          <el-button type="primary" @click="dialogVisible = true">
            <el-icon class="mr-1"><Plus /></el-icon> 新建计划
          </el-button>
        </div>

        <!-- 计划卡片 -->
        <div v-for="(plan, index) in myPlans" :key="index" class="bg-white p-5 rounded-xl border border-gray-100 shadow-sm flex items-center justify-between hover:shadow-md transition-shadow">
          <div class="flex items-center gap-4">
            <!-- 日历图标 -->
            <div class="w-14 h-14 bg-blue-50 text-blue-600 rounded-lg flex flex-col items-center justify-center border border-blue-100">
              <span class="text-xs font-bold uppercase">{{ plan.frequency.length }}天</span>
              <span class="text-xs scale-75 text-gray-400">/周</span>
            </div>
            <div>
              <h3 class="font-bold text-gray-800 text-lg flex items-center gap-2">
                {{ plan.name }}
                <el-tag v-if="plan.aiGenerated" type="warning" size="small" effect="plain" round>AI 规划</el-tag>
              </h3>
              <div class="text-sm text-gray-500 mt-1 flex items-center gap-3">
                <span class="flex items-center"><el-icon class="mr-1"><Reading /></el-icon> 关联课程: {{ getCourseName(plan.courseId) }}</span>
                <span class="w-px h-3 bg-gray-300"></span>
                <span class="flex items-center"><el-icon class="mr-1"><Timer /></el-icon> {{ plan.dateRange[0] }} 至 {{ plan.dateRange[1] }}</span>
              </div>
            </div>
          </div>
          
          <!-- 右侧状态 -->
          <div class="flex items-center gap-6">
            <div class="text-right">
              <div class="text-xs text-gray-400 mb-1">今日任务</div>
              <div class="font-medium text-gray-800">{{ plan.todayTask ? '✅ 已完成' : '⭕ 待学习' }}</div>
            </div>
            <el-button circle plain type="danger" @click="deletePlan(index)"><el-icon><Delete /></el-icon></el-button>
          </div>
        </div>
      </div>

      <!-- 3.2 空状态 (如果没有数据) -->
      <div v-else class="flex flex-col items-center justify-center py-24 bg-white rounded-xl border border-dashed border-gray-200">
        <el-empty description="暂无学习计划，制定目标更容易坚持哦！" :image-size="140" />
        <el-button type="primary" plain round class="mt-4" @click="dialogVisible = true">
          <el-icon class="mr-1"><Plus /></el-icon> 创建新计划
        </el-button>
      </div>
    </div>

    <!-- 4. 创建计划弹窗 (核心新增功能) -->
    <el-dialog 
      v-model="dialogVisible" 
      title="创建学习计划" 
      width="500px" 
      align-center
      destroy-on-close
      class="rounded-xl"
    >
      <el-form :model="form" label-position="top" class="mt-2">
        <!-- AI 辅助按钮 -->
        <div class="mb-5 p-3 bg-blue-50 rounded-lg border border-blue-100 flex items-center justify-between">
          <div class="flex items-center gap-2 text-blue-700 text-sm">
            <el-icon class="text-lg"><MagicStick /></el-icon>
            <span>不知道怎么定计划？让 AI 帮你生成</span>
          </div>
          <el-button type="primary" link size="small" @click="aiGeneratePlan">一键生成</el-button>
        </div>

        <el-form-item label="计划名称">
          <el-input v-model="form.name" placeholder="例如：一个月精通 Stable Diffusion" />
        </el-form-item>

        <el-form-item label="关联课程">
          <el-select v-model="form.courseId" placeholder="选择在学的课程" class="w-full">
            <el-option v-for="course in courseList" :key="course.id" :label="course.title" :value="course.id" />
          </el-select>
        </el-form-item>

        <el-form-item label="计划周期">
          <el-date-picker
            v-model="form.dateRange"
            type="daterange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
            value-format="YYYY-MM-DD"
            class="w-full"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="每周学习频率 (用于发送提醒)">
          <el-checkbox-group v-model="form.frequency">
            <el-checkbox-button v-for="day in weekDays" :key="day" :label="day">{{ day }}</el-checkbox-button>
          </el-checkbox-group>
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitPlan" :loading="submitting">确认创建</el-button>
        </span>
      </template>
    </el-dialog>

  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { Clock, Plus, Picture, MagicStick, Reading, Timer, Delete } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { courseList } from '@/mock/academyData.js'

const activeTab = ref('courses')
const customColors = [
  { color: '#909399', percentage: 20 },
  { color: '#e6a23c', percentage: 40 },
  { color: '#409eff', percentage: 80 },
  { color: '#67c23a', percentage: 100 },
]

// --- 学习计划逻辑 ---
const dialogVisible = ref(false)
const submitting = ref(false)
const myPlans = ref([]) // 存储已创建的计划
const weekDays = ['周一', '周二', '周三', '周四', '周五', '周六', '周日']

// 表单数据
const form = reactive({
  name: '',
  courseId: '',
  dateRange: [],
  frequency: [],
  aiGenerated: false
})

// 辅助函数：根据ID获取课程名
const getCourseName = (id) => {
  const c = courseList.find(i => i.id === id)
  return c ? c.title : '未知课程'
}

// AI 智能生成逻辑 (模拟)
const aiGeneratePlan = () => {
  if (!form.courseId) {
    ElMessage.warning('请先选择一门课程，AI 才能为您规划')
    return
  }
  const course = courseList.find(c => c.id === form.courseId)
  
  ElMessage.success('AI 已根据课程大纲为您生成学习计划！')
  
  form.name = `【AI规划】${course.title} 速成计划`
  // 模拟时间：从今天开始，持续30天
  const start = new Date()
  const end = new Date()
  end.setDate(end.getDate() + 30)
  form.dateRange = [start.toISOString().split('T')[0], end.toISOString().split('T')[0]]
  // 模拟频率：一三五六
  form.frequency = ['周一', '周三', '周五', '周六']
  form.aiGenerated = true
}

// 提交计划
const submitPlan = () => {
  if (!form.name || !form.courseId || form.dateRange.length < 2 || form.frequency.length === 0) {
    ElMessage.error('请填写完整的计划信息')
    return
  }

  submitting.value = true
  // 模拟网络请求
  setTimeout(() => {
    myPlans.value.push({ ...form, todayTask: false }) // 添加到列表
    submitting.value = false
    dialogVisible.value = false
    ElMessage.success('学习计划创建成功！')
    
    // 重置表单
    form.name = ''
    form.courseId = ''
    form.dateRange = []
    form.frequency = []
    form.aiGenerated = false
  }, 800)
}

const deletePlan = (index) => {
  myPlans.value.splice(index, 1)
  ElMessage.success('计划已删除')
}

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
/* 复写 checkbox 按钮样式，使其更柔和 */
:deep(.el-checkbox-button__inner) {
  border: 1px solid #dcdfe6;
  border-radius: 4px !important;
  margin-right: 5px;
  border-left: 1px solid #dcdfe6;
  padding: 8px 12px;
}
:deep(.el-checkbox-button.is-checked .el-checkbox-button__inner) {
  background-color: #409eff;
  border-color: #409eff;
  box-shadow: none;
}
:deep(.el-checkbox-button:first-child .el-checkbox-button__inner) {
  border-left: 1px solid #dcdfe6;
}
</style>