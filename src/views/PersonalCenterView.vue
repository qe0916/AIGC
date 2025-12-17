<template>
    <MainLayout>
        <div class="personal-center container mx-auto px-4 max-w-4xl">
            <!-- 顶部用户信息栏 -->
            <div class="bg-gradient-to-r from-blue-600 to-purple-600 text-white rounded-lg shadow-sm p-6 mb-6">
                <div class="flex flex-col md:flex-row justify-between items-start md:items-center gap-4">
                    <div class="flex items-center gap-4">
                        <div
                            class="w-16 h-16 rounded-full bg-white/20 border border-white/30 flex items-center justify-center overflow-hidden">
                            <span class="text-white text-lg">头像</span>
                        </div>
                        <div>
                            <h3 class="text-xl font-semibold">用户名</h3>
                            <p class="text-white/80 text-sm">ID: 4145010959597226</p>
                            <span class="inline-block px-2 py-0.5 bg-white/20 text-white text-xs rounded mt-1">学生</span>
                        </div>
                    </div>
                    <div class="flex gap-6 text-center">
                        <div>
                            <p class="text-white/90 font-medium">关注</p>
                            <p class="text-white">100</p>
                        </div>
                        <div>
                            <p class="text-white/90 font-medium">粉丝</p>
                            <p class="text-white">1220</p>
                        </div>
                        <div>
                            <p class="text-white/90 font-medium">作品</p>
                            <p class="text-white">2</p>
                        </div>
                        <div>
                            <p class="text-white/90 font-medium">获赞</p>
                            <p class="text-white">5000</p>
                        </div>
                    </div>
                </div>
            </div>

            <!-- 标签页切换（绑定点击事件） -->
            <div class="border-b border-gray-200 mb-6">
                <ul class="flex gap-8 text-sm">
                    <li @click="activeTab = 'data'"
                        :class="activeTab === 'data' ? 'pb-2 border-b-2 border-blue-600 text-blue-600 font-medium' : 'pb-2 text-gray-500 hover:text-blue-600'"
                        class="cursor-pointer">数据概览</li>
                    <li @click="activeTab = 'course'"
                        :class="activeTab === 'course' ? 'pb-2 border-b-2 border-blue-600 text-blue-600 font-medium' : 'pb-2 text-gray-500 hover:text-blue-600'"
                        class="cursor-pointer">我的课堂</li>
                    <li @click="activeTab = 'publish'"
                        :class="activeTab === 'publish' ? 'pb-2 border-b-2 border-blue-600 text-blue-600 font-medium' : 'pb-2 text-gray-500 hover:text-blue-600'"
                        class="cursor-pointer">我的发布</li>
                    <li @click="activeTab = 'create'"
                        :class="activeTab === 'create' ? 'pb-2 border-b-2 border-blue-600 text-blue-600 font-medium' : 'pb-2 text-gray-500 hover:text-blue-600'"
                        class="cursor-pointer">我的创作</li>
                    <li @click="activeTab = 'collect'"
                        :class="activeTab === 'collect' ? 'pb-2 border-b-2 border-blue-600 text-blue-600 font-medium' : 'pb-2 text-gray-500 hover:text-blue-600'"
                        class="cursor-pointer">我的收藏</li>
                </ul>
            </div>

            <!-- 内容区域：根据活跃标签切换 -->
            <div class="bg-white rounded-lg shadow-sm border p-6">
                <!-- 1. 数据概览 -->
                <div v-if="activeTab === 'data'">
                    <h4 class="font-medium text-gray-800 mb-4">数据概览</h4>
                    <div class="grid grid-cols-2 md:grid-cols-4 gap-4">
                        <div class="p-3 border border-gray-100 rounded flex items-center justify-between">
                            <span class="text-gray-500 text-sm flex items-center gap-2">
                                <span class="text-blue-500">📝</span>待考作业
                            </span>
                            <p class="text-gray-800 font-medium">0</p>
                        </div>
                        <div class="p-3 border border-gray-100 rounded flex items-center justify-between">
                            <span class="text-gray-500 text-sm flex items-center gap-2">
                                <span class="text-purple-500">📚</span>待考考试
                            </span>
                            <p class="text-gray-800 font-medium">0</p>
                        </div>
                        <div class="p-3 border border-gray-100 rounded flex items-center justify-between">
                            <span class="text-gray-500 text-sm flex items-center gap-2">
                                <span class="text-green-500">🎨</span>发布作品
                            </span>
                            <p class="text-gray-800 font-medium">2</p>
                        </div>
                        <div class="p-3 border border-gray-100 rounded flex items-center justify-between">
                            <span class="text-gray-500 text-sm flex items-center gap-2">
                                <span class="text-orange-500">🤖</span>发布模型
                            </span>
                            <p class="text-gray-800 font-medium">0</p>
                        </div>
                        <div class="p-3 border border-gray-100 rounded flex items-center justify-between">
                            <span class="text-gray-500 text-sm flex items-center gap-2">
                                <span class="text-red-500">🔧</span>发布工作流
                            </span>
                            <p class="text-gray-800 font-medium">0</p>
                        </div>
                        <div class="p-3 border border-gray-100 rounded flex items-center justify-between">
                            <span class="text-gray-500 text-sm flex items-center gap-2">
                                <span class="text-yellow-500">📓</span>发布笔记
                            </span>
                            <p class="text-gray-800 font-medium">0</p>
                        </div>
                    </div>
                </div>

                <!-- 2. 我的课堂 -->
                <div v-if="activeTab === 'course'">
                    <div class="flex justify-between items-center mb-4">
                        <h4 class="font-medium text-gray-800">我的课堂</h4>
                        <!-- 排序下拉 -->
                        <select class="border border-gray-200 rounded px-2 py-1 text-sm">
                            <option>最新排序</option>
                            <option>最热排序</option>
                        </select>
                    </div>
                    <!-- 课程占位 -->
                    <div class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">
                        暂无参与的课程
                    </div>
                </div>

                <!-- 3. 我的发布 -->
                <div v-if="activeTab === 'publish'">
                    <MyPublish />
                </div>

                <!-- 4. 我的创作 -->
                <div v-if="activeTab === 'create'">
                    <!-- 创作子导航 + 右侧按钮 -->
                    <div class="flex justify-between items-center mb-4">
                        <div class="flex gap-3 text-sm">
                            <!-- 作品分支：根据activeCreateBranch判断活跃状态 -->
                            <span @click="switchCreateBranch('create-work')"
                                :class="activeCreateBranch === 'create-work' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">作品</span>
                            <!-- 模型分支 -->
                            <span @click="switchCreateBranch('create-model')"
                                :class="activeCreateBranch === 'create-model' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">模型</span>
                            <!-- 工作流分支 -->
                            <span @click="switchCreateBranch('create-workflow')"
                                :class="activeCreateBranch === 'create-workflow' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">工作流</span>
                            <!-- 笔记分支 -->
                            <span @click="switchCreateBranch('create-note')"
                                :class="activeCreateBranch === 'create-note' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">笔记</span>
                        </div>
                        <div class="flex gap-2">
                            <!-- 去创作按钮（带悬浮菜单） -->
                            <div class="relative group">
                                <button
                                    class="px-3 py-1 bg-blue-600 text-white rounded text-sm hover:bg-blue-700 transition-colors">
                                    去创作
                                </button>
                                <!-- 悬浮菜单 -->
                                <div
                                    class="absolute top-full right-0 mt-1 w-40 bg-white rounded shadow-md border py-1 hidden group-hover:block z-50">
                                    <div @click="goToPage('ai-tool')"
                                        class="px-3 py-1.5 text-sm text-gray-700 hover:bg-gray-100 cursor-pointer">作品
                                    </div>
                                    <div @click="goToPage('lora-train')"
                                        class="px-3 py-1.5 text-sm text-gray-700 hover:bg-gray-100 cursor-pointer">模型
                                    </div>
                                    <div @click="goToPage('comfyui')"
                                        class="px-3 py-1.5 text-sm text-gray-700 hover:bg-gray-100 cursor-pointer">工作流
                                    </div>
                                    <div @click="goToPage('note-create')"
                                        class="px-3 py-1.5 text-sm text-gray-700 hover:bg-gray-100 cursor-pointer">笔记
                                    </div>
                                </div>
                            </div>
                            <!-- 历史上传按钮（触发弹窗） -->
                            <button @click="showHistoryModal = true"
                                class="px-3 py-1 bg-gray-100 text-gray-700 rounded text-sm hover:bg-gray-200 transition-colors">
                                历史上传
                            </button>
                        </div>
                    </div>
                    <!-- 创作子内容占位（根据分支显示） -->
                    <div class="border border-dashed border-gray-200 rounded p-8 text-center text-gray-500 mb-4">
                        <div v-if="activeCreateBranch === 'create-work'">
                            作品详情页（占位）
                        </div>
                        <div v-if="activeCreateBranch === 'create-model'">
                            模型详情页（占位）
                        </div>
                        <div v-if="activeCreateBranch === 'create-workflow'">
                            工作流详情页（占位）
                        </div>
                        <div v-if="activeCreateBranch === 'create-note'">
                            笔记详情页（占位）
                        </div>
                    </div>
                    <!-- 创作内容占位 -->
                    <div class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">
                        暂无创作内容
                    </div>
                </div>

                <!-- 5. 我的收藏 -->
                <div v-if="activeTab === 'collect'">
                    <!-- 收藏分类标签 -->
                    <div class="flex gap-3 mb-4 text-sm">
                        <!-- 全部收藏 -->
                        <span @click="switchCollectBranch('all')"
                            :class="activeCollectBranch === 'all' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">全部收藏</span>
                        <!-- 课程收藏 -->
                        <span @click="switchCollectBranch('course')"
                            :class="activeCollectBranch === 'course' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">课程</span>
                        <!-- 资源收藏 -->
                        <span @click="switchCollectBranch('resource')"
                            :class="activeCollectBranch === 'resource' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">资源</span>
                        <!-- 作品收藏 -->
                        <span @click="switchCollectBranch('work')"
                            :class="activeCollectBranch === 'work' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">作品</span>
                    </div>
                    <!-- 收藏项列表（根据分支显示） -->
                    <div class="space-y-4">
                        <!-- 全部收藏 -->
                        <div v-if="activeCollectBranch === 'all'">
                            <div v-for="item in collectList" :key="item.id"
                                class="p-3 border border-gray-100 rounded flex justify-between items-center">
                                <div class="flex items-center gap-3">
                                    <div class="w-10 h-10 bg-gray-100 rounded flex items-center justify-center">
                                        <span class="text-gray-500">{{ item.icon }}</span>
                                    </div>
                                    <div>
                                        <p class="text-gray-800 text-sm font-medium">{{ item.name }}</p>
                                        <p class="text-gray-500 text-xs">收藏于 {{ item.collectTime }}</p>
                                    </div>
                                </div>
                                <button @click="cancelCollect(item.id)"
                                    class="text-red-500 text-sm hover:text-red-600 transition-colors">
                                    取消收藏
                                </button>
                            </div>
                            <div v-if="collectList.length === 0"
                                class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">
                                暂无收藏内容
                            </div>
                        </div>
                        <!-- 课程收藏占位 -->
                        <div v-if="activeCollectBranch === 'course'"
                            class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">
                            课程收藏列表（占位）
                        </div>
                        <!-- 资源收藏占位 -->
                        <div v-if="activeCollectBranch === 'resource'"
                            class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">
                            资源收藏列表（占位）
                        </div>
                        <!-- 作品收藏占位 -->
                        <div v-if="activeCollectBranch === 'work'"
                            class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">
                            作品收藏列表（占位）
                        </div>
                    </div>
                </div>
            </div>

            <!-- 历史上传弹窗 -->
            <teleport to="body">
                <div v-if="showHistoryModal" class="fixed inset-0 bg-black/50 flex items-center justify-center z-50">
                    <div class="bg-white rounded-lg w-full max-w-2xl max-h-[80vh] overflow-auto">
                        <!-- 弹窗头部 -->
                        <div class="p-4 border-b flex justify-between items-center">
                            <h3 class="font-medium text-gray-800">历史上传文件</h3>
                            <button @click="showHistoryModal = false"
                                class="text-gray-500 hover:text-gray-700">✕</button>
                        </div>
                        <!-- 弹窗内容 -->
                        <div class="p-4">
                            <div v-if="historyFiles.length === 0" class="text-gray-500 text-center py-8">
                                暂无历史上传文件
                            </div>
                            <div v-else class="grid grid-cols-3 sm:grid-cols-4 md:grid-cols-6 gap-4">
                                <!-- 单个文件项 -->
                                <div v-for="file in historyFiles" :key="file.id" class="relative group">
                                    <!-- 图片预览 -->
                                    <div class="aspect-square bg-gray-100 rounded overflow-hidden">
                                        <img :src="file.url" alt="上传文件" class="w-full h-full object-cover">
                                    </div>
                                    <!-- 操作按钮（悬浮显示） -->
                                    <div
                                        class="absolute inset-0 bg-black/40 flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity">
                                        <button @click="previewFile(file)" class="text-white p-1 mr-2">👁️</button>
                                        <button @click="deleteFile(file.id)" class="text-white p-1">🗑️</button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- 图片预览弹窗 -->
                <div v-if="showPreviewModal" class="fixed inset-0 bg-black/80 flex items-center justify-center z-60">
                    <div class="max-w-4xl max-h-[90vh]">
                        <img :src="previewFileUrl" alt="预览图片" class="w-full h-auto max-h-[80vh]">
                        <button @click="showPreviewModal = false"
                            class="mt-4 px-4 py-2 bg-white text-gray-800 rounded">关闭预览</button>
                    </div>
                </div>
            </teleport>
        </div>
    </MainLayout>
</template>

<script setup>
import MainLayout from '@/components/layout/MainLayout.vue'
import MyPublish from '@/components/students/MyPublish.vue'
import { ref } from 'vue'
import { useRouter } from 'vue-router'

// 初始化路由
const router = useRouter()

// 活跃标签（默认数据概览）
const activeTab = ref('data')

// 我的创作-活跃分支（默认作品）
const activeCreateBranch = ref('create-work')
// 我的收藏-活跃分支（默认全部）
const activeCollectBranch = ref('all')

// 我的收藏模拟数据
const collectList = ref([
    { id: 1, icon: '📚', name: 'AI绘画入门课程', collectTime: '2025-01-01' },
    { id: 2, icon: '🎨', name: 'Midjourney创作模板', collectTime: '2025-01-10' }
])

// 取消收藏方法
const cancelCollect = (id) => {
    collectList.value = collectList.value.filter(item => item.id !== id)
}

// ========== 核心修复：创作分支切换（更新活跃状态） ==========
const switchCreateBranch = (branch) => {
    // 更新活跃分支状态
    activeCreateBranch.value = branch
    // 可选：如果需要跳转到对应页面，取消下面注释并修改路由
    // switch (branch) {
    //     case 'create-work':
    //         router.push('/create-work')
    //         break
    //     case 'create-model':
    //         router.push('/create-model')
    //         break
    //     case 'create-workflow':
    //         router.push('/create-workflow')
    //         break
    //     case 'create-note':
    //         router.push('/create-note')
    //         break
    // }
}

// ========== 收藏分支切换（更新活跃状态） ==========
const switchCollectBranch = (branch) => {
    // 更新活跃分支状态
    activeCollectBranch.value = branch
}

// 去创作 页面跳转逻辑
const goToPage = (type) => {
    switch (type) {
        case 'ai-tool':
            router.push('/ai-toolbox') // AI工具箱页面路由
            break
        case 'lora-train':
            router.push('/train-lora') // 训练LoRA页面路由
            break
        case 'comfyui':
            router.push('/comfyui') // ComfyUI页面路由
            break
        case 'note-create':
            router.push('/note-create') // 笔记创建页面路由
            break
    }
}

// 历史上传 弹窗逻辑
const showHistoryModal = ref(false)
const showPreviewModal = ref(false)
const previewFileUrl = ref('')
const historyFiles = ref([
    { id: 1, url: 'https://picsum.photos/200/200?random=1', name: '创作素材1.jpg' },
    { id: 2, url: 'https://picsum.photos/200/200?random=2', name: '创作素材2.jpg' },
    { id: 3, url: 'https://picsum.photos/200/200?random=3', name: '创作素材3.jpg' }
])

// 预览文件
const previewFile = (file) => {
    previewFileUrl.value = file.url
    showPreviewModal.value = true
}

// 删除文件
const deleteFile = (id) => {
    historyFiles.value = historyFiles.value.filter(file => file.id !== id)
}
</script>

<style scoped>
.personal-center {
    padding: 20px 0;
    min-height: 100%;
}

@media (max-width: 768px) {
    .personal-center {
        padding: 10px 0;
    }

    .grid-cols-2.md\:grid-cols-4 {
        grid-template-columns: 1fr 1fr;
    }

    .flex.gap-8 {
        gap: 4px;
    }
}

/* 修复aspect-square样式 */
:deep(.aspect-square) {
    aspect-ratio: 1/1;
}
</style>