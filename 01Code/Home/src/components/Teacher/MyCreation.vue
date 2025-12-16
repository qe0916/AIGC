<template>
  <div class="p-6 bg-gray-50 min-h-screen">
    <!-- 1. 顶部 Header -->
    <div class="flex justify-between items-center mb-6">
      <h2 class="text-2xl font-bold text-gray-800">我的创作</h2>
      
      <div class="flex gap-4">
        <!-- 历史上传按钮 -->
        <el-button @click="handleHistoryUpload" plain size="large" class="shadow-sm bg-white border-gray-200 hover:text-blue-600 hover:border-blue-600">
          <el-icon class="mr-2"><Upload /></el-icon>
          历史上传
        </el-button>

        <!-- 修复点 1：去创作按钮交互优化 -->
        <!-- 改用整体 dropdown，悬停即显示菜单 -->
        <el-dropdown @command="goToCreate" placement="bottom-end">
          <el-button type="primary" size="large" class="shadow-sm px-6">
            <el-icon class="mr-2"><EditPen /></el-icon> 
            <span class="text-base">去创作</span>
            <el-icon class="el-icon--right"><ArrowDown /></el-icon>
          </el-button>
          <template #dropdown>
            <el-dropdown-menu class="min-w-[140px]">
              <el-dropdown-item command="works">作品 (AI工具箱)</el-dropdown-item>
              <el-dropdown-item command="model">模型 (训练LoRA)</el-dropdown-item>
              <el-dropdown-item command="workflow">工作流 (ComfyUI)</el-dropdown-item>
              <el-dropdown-item command="note">笔记</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>

    <!-- 2. 筛选区域 -->
    <div class="bg-white p-4 rounded-xl shadow-sm border border-gray-100 mb-6">
      <!-- 一级 Tab -->
      <el-tabs v-model="activeTab" class="creation-tabs">
        <el-tab-pane label="作品" name="works"></el-tab-pane>
        <el-tab-pane label="模型" name="model"></el-tab-pane>
        <el-tab-pane label="工作流" name="workflow"></el-tab-pane>
        <el-tab-pane label="笔记" name="note"></el-tab-pane>
      </el-tabs>

      <!-- 二级 Filter (仅在“作品”下显示) -->
      <transition name="el-fade-in">
        <div v-if="activeTab === 'works'" class="flex gap-3 mt-4 pt-2 border-t border-gray-50">
          <button 
            v-for="filter in workFilters" 
            :key="filter.key"
            @click="activeFilter = filter.key"
            :class="[
              'px-4 py-1.5 text-sm rounded-full transition-all duration-200 border',
              activeFilter === filter.key 
                ? 'bg-blue-50 border-blue-200 text-blue-600 font-medium shadow-sm' 
                : 'bg-white border-transparent text-gray-500 hover:bg-gray-100'
            ]"
          >
            {{ filter.label }}
          </button>
        </div>
      </transition>
    </div>

    <!-- 3. 内容列表 (Grid 布局) -->
    <div v-loading="loading" element-loading-text="加载创作中...">
      <div v-if="filteredList.length > 0" class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
        <div 
          v-for="item in filteredList" 
          :key="item.id" 
          @click="openDetail(item)"
          class="group bg-white rounded-xl overflow-hidden shadow-sm hover:shadow-lg hover:-translate-y-1 transition-all duration-300 border border-gray-100 cursor-pointer flex flex-col"
        >
          <!-- 封面区 -->
          <div class="relative aspect-[4/3] bg-gray-100 overflow-hidden">
            <el-image 
              :src="item.cover" 
              class="w-full h-full object-cover transition-transform duration-700 group-hover:scale-110"
              loading="lazy"
            >
              <template #error>
                <div class="flex items-center justify-center w-full h-full text-gray-300 bg-gray-50">
                  <el-icon class="text-3xl"><Picture /></el-icon>
                </div>
              </template>
            </el-image>
            
            <!-- 左上角：类型标签 -->
            <div class="absolute top-2 left-2 bg-black/60 backdrop-blur-md text-white text-xs px-2.5 py-1 rounded-md font-medium">
              {{ getTypeLabel(item.type) }}
            </div>

            <!-- 右上角：状态标签 -->
            <div class="absolute top-2 right-2">
              <el-tag :type="statusMap[item.status]?.type" effect="dark" size="small" class="border-none shadow-sm">
                {{ statusMap[item.status]?.label }}
              </el-tag>
            </div>

            <!-- 悬停遮罩 (功能入口) -->
            <div class="absolute inset-0 bg-black/40 opacity-0 group-hover:opacity-100 transition-opacity duration-300 flex items-center justify-center gap-4 backdrop-blur-[2px]" @click.stop>
              <el-tooltip content="发布到广场" placement="top">
                <button @click="handlePublish(item)" class="w-10 h-10 rounded-full bg-white text-gray-700 hover:text-blue-600 hover:scale-110 transition-all flex items-center justify-center shadow-lg">
                  <el-icon class="text-lg"><Promotion /></el-icon>
                </button>
              </el-tooltip>
              
              <el-tooltip content="下载资源" placement="top">
                <button @click="handleDownload(item)" class="w-10 h-10 rounded-full bg-white text-gray-700 hover:text-green-600 hover:scale-110 transition-all flex items-center justify-center shadow-lg">
                  <el-icon class="text-lg"><Download /></el-icon>
                </button>
              </el-tooltip>

              <el-tooltip content="删除" placement="top">
                <button @click="handleDelete(item)" class="w-10 h-10 rounded-full bg-white text-gray-700 hover:text-red-600 hover:scale-110 transition-all flex items-center justify-center shadow-lg">
                  <el-icon class="text-lg"><Delete /></el-icon>
                </button>
              </el-tooltip>
            </div>
          </div>

          <!-- 信息区 -->
          <div class="p-4 flex-1 flex flex-col">
            <h3 class="font-bold text-gray-900 truncate mb-1.5" :title="item.title">{{ item.title }}</h3>
            <div class="flex justify-between items-center text-xs text-gray-400 mb-3">
              <span class="bg-gray-100 px-2 py-0.5 rounded">{{ item.tool }}</span>
              <span>{{ item.createTime.split(' ')[0] }}</span>
            </div>
            <!-- 底部统计 -->
            <div class="flex items-center gap-4 text-xs text-gray-500 border-t border-gray-50 pt-2 mt-auto">
              <span class="flex items-center gap-1 hover:text-blue-500 transition-colors">
                <el-icon><View /></el-icon> {{ item.stats.likes }}
              </span>
              <span class="flex items-center gap-1 hover:text-blue-500 transition-colors">
                <el-icon><Download /></el-icon> {{ item.stats.downloads }}
              </span>
            </div>
          </div>
        </div>
      </div>

      <!-- 空状态 -->
      <div v-else class="flex flex-col items-center justify-center py-24 bg-white rounded-xl border border-dashed border-gray-200">
        <el-empty description="暂无创作内容" :image-size="160" />
        <el-button type="primary" round class="mt-4 px-8" @click="goToCreate('default')">立即去创作</el-button>
      </div>
    </div>

    <!-- 4. 详情弹窗 (保持不变) -->
    <el-dialog v-model="detailVisible" width="900px" align-center destroy-on-close class="rounded-xl overflow-hidden">
      <template #header>
        <div class="flex items-center gap-2">
          <span class="font-bold text-lg">作品详情</span>
          <el-tag v-if="currentItem" size="small" effect="plain">{{ getTypeLabel(currentItem.type) }}</el-tag>
        </div>
      </template>

      <div v-if="currentItem" class="flex flex-col md:flex-row gap-6 h-[600px]">
        <div class="w-full md:w-2/3 bg-gray-900 rounded-lg flex items-center justify-center overflow-hidden">
          <el-image v-if="currentItem.type !== 'video'" :src="currentItem.cover" fit="contain" class="w-full h-full" :preview-src-list="[currentItem.cover]" />
          <video v-else :src="currentItem.cover" controls class="w-full h-full object-contain"></video>
        </div>
        <div class="w-full md:w-1/3 flex flex-col h-full">
          <div class="mb-4">
            <h3 class="text-xl font-bold text-gray-900 mb-2 leading-tight">{{ currentItem.title }}</h3>
            <div class="flex items-center justify-between text-sm text-gray-500">
              <span>{{ currentItem.createTime }}</span>
              <span class="text-blue-600 font-medium">{{ currentItem.tool }}</span>
            </div>
          </div>
          <el-scrollbar class="flex-1 bg-gray-50 rounded-lg p-4 mb-4 border border-gray-100">
            <div class="mb-4" v-if="currentItem.detail?.prompt">
              <div class="text-xs font-bold text-gray-500 mb-1 flex items-center justify-between">正向提示词<el-button link type="primary" size="small">复制</el-button></div>
              <p class="text-sm text-gray-700 bg-white p-2 rounded border border-gray-200 break-words">{{ currentItem.detail.prompt }}</p>
            </div>
            <div class="mb-4" v-if="currentItem.detail?.negativePrompt">
              <div class="text-xs font-bold text-gray-500 mb-1">负向提示词</div>
              <p class="text-sm text-gray-500 bg-white p-2 rounded border border-gray-200 break-words">{{ currentItem.detail.negativePrompt }}</p>
            </div>
            <div class="grid grid-cols-2 gap-4 mt-2">
              <div v-for="(value, key) in formatDetailParams(currentItem.detail)" :key="key">
                <div class="text-xs text-gray-400 capitalize">{{ key }}</div>
                <div class="text-sm font-medium text-gray-800 truncate" :title="value">{{ value }}</div>
              </div>
            </div>
          </el-scrollbar>
          <div class="flex flex-col gap-3 mt-auto">
            <el-button type="primary" size="large" class="w-full"><el-icon class="mr-2"><MagicStick /></el-icon> 一键同款</el-button>
            <div class="flex gap-3">
              <el-button class="flex-1" plain @click="handleDownload(currentItem)"><el-icon class="mr-1"><Download /></el-icon> 下载</el-button>
              <el-button class="flex-1" type="success" plain @click="handlePublish(currentItem)"><el-icon class="mr-1"><Promotion /></el-icon> 发布</el-button>
            </div>
          </div>
        </div>
      </div>
    </el-dialog>

    <!-- 5. 历史上传弹窗 (保持不变) -->
    <el-dialog v-model="uploadVisible" title="历史上传素材库" width="700px" align-center>
      <div class="grid grid-cols-4 gap-4 max-h-[400px] overflow-y-auto p-1">
        <div class="aspect-square border-2 border-dashed border-gray-300 rounded-lg flex flex-col items-center justify-center text-gray-400 hover:border-blue-500 hover:text-blue-500 hover:bg-blue-50 cursor-pointer transition-all">
          <el-icon class="text-3xl mb-2"><Plus /></el-icon>
          <span class="text-sm">点击上传</span>
        </div>
        <div v-for="i in 8" :key="i" class="relative group aspect-square bg-gray-100 rounded-lg overflow-hidden border cursor-pointer">
           <el-image :src="`https://picsum.photos/300?random=${i}`" class="w-full h-full object-cover" loading="lazy" />
           <div class="absolute inset-0 bg-black/50 hidden group-hover:flex items-center justify-center gap-2 transition-all">
             <el-button circle size="small" type="primary" :icon="View" />
             <el-button circle size="small" type="danger" :icon="Delete" />
           </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { 
  Upload, EditPen, Download, Delete, View, Promotion, MagicStick, Plus, Picture, ArrowDown 
} from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { creationList } from '@/mock/creationData.js'

// 状态
const activeTab = ref('works')
const activeFilter = ref('all')
const detailVisible = ref(false)
const uploadVisible = ref(false)
const loading = ref(true)
const currentItem = ref(null)

onMounted(() => { setTimeout(() => { loading.value = false }, 600) })

const workFilters = [
  { key: 'all', label: '全部' },
  { key: 'image', label: '图片' },
  { key: 'video', label: '视频' },
  { key: 'audio', label: '音乐' },
  { key: '3d', label: '3D模型' }
]

const statusMap = {
  published: { label: '已发布', type: 'success' },
  auditing: { label: '审核中', type: 'warning' },
  draft: { label: '草稿', type: 'info' }
}

const getTypeLabel = (type) => {
  const map = { image: '图片', video: '视频', audio: '音乐', '3d': '3D', model: '模型', workflow: '工作流', note: '笔记' }
  return map[type] || '未知'
}

const formatDetailParams = (detail) => {
  if (!detail) return {}
  const { prompt, negativePrompt, ...rest } = detail
  return rest
}

const filteredList = computed(() => {
  return creationList.filter(item => {
    let matchTab = false
    if (activeTab.value === 'works') matchTab = ['image', 'video', 'audio', '3d'].includes(item.type)
    else matchTab = item.type === activeTab.value

    let matchFilter = true
    if (activeTab.value === 'works' && activeFilter.value !== 'all') {
      matchFilter = item.type === activeFilter.value
    }
    return matchTab && matchFilter
  })
})

const openDetail = (item) => { currentItem.value = item; detailVisible.value = true }
const handleHistoryUpload = () => { uploadVisible.value = true }
const handleDelete = (item) => {
  ElMessageBox.confirm(`确定要删除 "${item.title}" 吗？`, '删除确认', { type: 'warning' })
    .then(() => { ElMessage.success('删除成功'); detailVisible.value = false })
    .catch(() => {})
}
const handlePublish = (item) => ElMessage.success(`已跳转发布流程：${item.title}`)
const handleDownload = (item) => ElMessage.info(`开始下载...`)
const goToCreate = (command) => {
  if (command === 'default') ElMessage.primary('跳转到默认创作工具')
  else ElMessage.primary(`跳转到：${command}`)
}
</script>

<style scoped>
.creation-tabs :deep(.el-tabs__nav-wrap::after) { height: 1px; background-color: #f3f4f6; }
.creation-tabs :deep(.el-tabs__item) { font-size: 16px; font-weight: 500; }
</style>