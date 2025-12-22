<template>
    <MainLayout>
        <div class="personal-center container mx-auto px-4 max-w-6xl">
            <!-- 顶部用户信息栏 -->
            <div class="bg-gradient-to-r from-blue-600 to-purple-600 text-white rounded-lg shadow-sm p-6 mb-6">
                <div class="flex flex-col md:flex-row justify-between items-start md:items-center gap-4">
                    <div class="flex items-center gap-4">
                        <!-- 静态头像 -->
                        <div
                            class="w-16 h-16 rounded-full bg-white/20 border border-white/30 flex items-center justify-center overflow-hidden">
                            <img src="@/assets/images/touxiang.png" alt="用户头像" class="w-full h-full object-cover">
                        </div>
                        <div>
                            <h3 class="text-xl font-semibold">棣棣道道</h3>
                            <p class="text-white/80 text-base">ID: 4145010959597226</p>
                            <span
                                class="inline-block px-2 py-0.5 bg-white/20 text-white text-base rounded mt-1">学生</span>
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
            <!-- 标签页切换：新增“待考作业”，并将原“数据概览”对应内容改为“待考考试” -->
            <div class="border-b border-gray-200 mb-6">
                <ul class="flex gap-8 text-base">
                    <!-- 原“数据概览”改为“待考考试” -->
                    <li @click="activeTab = 'exam'"
                        :class="activeTab === 'exam' ? 'pb-2 border-b-2 border-blue-600 text-blue-600 font-medium' : 'pb-2 text-gray-500 hover:text-blue-600'"
                        class="cursor-pointer">待考考试</li>
                    <!-- 新增“待考作业”标签 -->
                    <li @click="activeTab = 'assignment'"
                        :class="activeTab === 'assignment' ? 'pb-2 border-b-2 border-blue-600 text-blue-600 font-medium' : 'pb-2 text-gray-500 hover:text-blue-600'"
                        class="cursor-pointer">待考作业</li>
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

            <!-- 内容区域：替换为待考考试、待考作业组件 -->
            <div class="bg-white rounded-lg shadow-sm border p-6">
                <!-- 待考考试（原数据概览对应的内容） -->
                <MyExam v-if="activeTab === 'exam'" />
                <!-- 待考作业（新增） -->
                <MyAssignment v-if="activeTab === 'assignment'" />
                <!-- 原有标签对应组件 -->
                <MyCourse v-if="activeTab === 'course'" />
                <MyPublish v-if="activeTab === 'publish'" />
                <MyCreate v-if="activeTab === 'create'" @openHistoryModal="showHistoryModal = true" />
                <MyCollect v-if="activeTab === 'collect'" />
            </div>

            <!-- 历史上传弹窗（保留原有代码） -->
            <teleport to="body">
                <div v-if="showHistoryModal" class="fixed inset-0 bg-black/50 flex items-center justify-center z-50">
                    <div class="bg-white rounded-lg w-full max-w-2xl max-h-[80vh] overflow-auto">
                        <div class="p-4 border-b flex justify-between items-center">
                            <h3 class="font-medium text-gray-800">历史上传文件</h3>
                            <button @click="showHistoryModal = false"
                                class="text-gray-500 hover:text-gray-700">✕</button>
                        </div>
                        <div class="p-4">
                            <div v-if="historyFiles.length === 0" class="text-gray-500 text-center py-8">
                                暂无历史上传文件
                            </div>
                            <div v-else class="grid grid-cols-3 sm:grid-cols-4 md:grid-cols-6 gap-4">
                                <div v-for="file in historyFiles" :key="file.id" class="relative group">
                                    <div class="aspect-square bg-gray-100 rounded overflow-hidden">
                                        <img :src="file.url" alt="上传文件" class="w-full h-full object-cover">
                                    </div>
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
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
// 导入待考考试、待考作业组件（替换原DataOverview）
import MyExam from '@/components/students/MyExam.vue'
import MyAssignment from '@/components/students/MyAssignment.vue'
// 保留原有组件
import MyCourse from '@/components/students/MyCourse.vue'
import MyPublish from '@/components/students/MyPublish.vue'
import MyCreate from '@/components/students/MyCreate.vue'
import MyCollect from '@/components/students/MyCollect.vue'

// 初始化路由
const router = useRouter()
const route = useRoute()
// 调整activeTab默认值为“待考考试”
const activeTab = ref('exam')
const showHistoryModal = ref(false)
const showPreviewModal = ref(false)
const previewFileUrl = ref('')
// 组件挂载时检查URL参数
onMounted(() => {
    const tabParam = route.query.tab
    if (tabParam) {
        activeTab.value = tabParam
    }
})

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

:deep(.aspect-square) {
    aspect-ratio: 1/1;
}

.rounded-full {
    border-radius: 50%;
}
</style>