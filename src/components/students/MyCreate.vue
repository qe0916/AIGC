<template>
    <div class="my-create">
        <!-- 分类切换栏 -->
        <div class="flex flex-wrap justify-between items-center mb-6 gap-4">
            <div class="flex gap-3 text-base">
                <span @click="switchCreateBranch('create-work')"
                    :class="activeCreateBranch === 'create-work' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded cursor-pointer font-medium' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded cursor-pointer'">
                    作品
                </span>
                <span @click="switchCreateBranch('create-model')"
                    :class="activeCreateBranch === 'create-model' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded cursor-pointer font-medium' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded cursor-pointer'">
                    模型
                </span>
                <span @click="switchCreateBranch('create-workflow')"
                    :class="activeCreateBranch === 'create-workflow' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded cursor-pointer font-medium' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded cursor-pointer'">
                    工作流
                </span>
                <span @click="switchCreateBranch('create-note')"
                    :class="activeCreateBranch === 'create-note' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded cursor-pointer font-medium' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded cursor-pointer'">
                    笔记
                </span>
            </div>
            <div class="flex gap-3">
                <!-- 去创作按钮 + 二级菜单 -->
                <div class="relative">
                    <button @click="isMenuOpen = !isMenuOpen"
                        class="px-4 py-2 bg-blue-600 text-white rounded-lg text-base hover:bg-blue-700 transition-colors">
                        去创作
                    </button>
                    <!-- 二级菜单 -->
                    <div v-if="isMenuOpen"
                        class="absolute top-full left-0 mt-1 w-24 bg-white rounded-lg shadow-md border py-2 z-50">
                        <div @click="goToPage('ai-tool')"
                            class="px-4 py-2 text-base text-gray-700 hover:bg-gray-100 cursor-pointer transition-colors">
                            作品
                        </div>
                        <div @click="goToPage('lora-train')"
                            class="px-4 py-2 text-base text-gray-700 hover:bg-gray-100 cursor-pointer transition-colors">
                            模型
                        </div>
                        <div @click="goToPage('comfyui')"
                            class="px-4 py-2 text-base text-gray-700 hover:bg-gray-100 cursor-pointer transition-colors">
                            工作流
                        </div>
                        <div @click="goToPage('note-create')"
                            class="px-4 py-2 text-base text-gray-700 hover:bg-gray-100 cursor-pointer transition-colors">
                            笔记
                        </div>
                    </div>
                </div>
                <button @click="openHistoryModal = true"
                    class="px-4 py-2 bg-gray-100 text-gray-700 rounded-lg text-base hover:bg-gray-200 transition-colors">
                    历史上传
                </button>
            </div>
        </div>

        <!-- 作品分类内容（点击卡片打开详情弹窗） -->
        <div v-if="activeCreateBranch === 'create-work'" class="space-y-4">
            <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <!-- 作品卡片1：点击打开详情弹窗 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openWorkDetailModalFn(workList[0])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=1" alt="AI绘画作品"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">赛博朋克风格插画</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-blue-100 text-blue-600 text-base rounded">AI绘画</span>
                            <span class="px-2 py-1 bg-purple-100 text-purple-600 text-base rounded">插画</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-12-01</div>
                    </div>
                </div>
                <!-- 作品卡片2 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openWorkDetailModalFn(workList[1])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=2" alt="3D建模作品"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">卡通角色3D建模</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-green-100 text-green-600 text-base rounded">3D建模</span>
                            <span class="px-2 py-1 bg-yellow-100 text-yellow-600 text-base rounded">卡通</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-11-28</div>
                    </div>
                </div>
            </div>
            <div v-if="workList.length === 0"
                class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded-lg">
                暂无作品内容
            </div>
        </div>

        <!-- 模型分类内容（点击打开详情弹窗） -->
        <div v-if="activeCreateBranch === 'create-model'" class="space-y-4">
            <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <!-- 模型卡片1 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openModelDetailModalFn(modelList[0])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=3" alt="动漫风格模型"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">日系动漫Lora模型</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-red-100 text-red-600 text-base rounded">Lora</span>
                            <span class="px-2 py-1 bg-blue-100 text-blue-600 text-base rounded">动漫</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-11-20</div>
                    </div>
                </div>
                <!-- 模型卡片2 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openModelDetailModalFn(modelList[1])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=7" alt="写实风格模型"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">超写实人像Lora模型</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-red-100 text-red-600 text-sm rounded">Lora</span>
                            <span class="px-2 py-1 bg-green-100 text-green-600 text-base rounded">写实</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-11-18</div>
                    </div>
                </div>
            </div>
            <div v-if="modelList.length === 0"
                class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded-lg">
                暂无模型内容
            </div>
        </div>

        <!-- 工作流分类内容（点击打开详情弹窗） -->
        <div v-if="activeCreateBranch === 'create-workflow'" class="space-y-4">
            <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <!-- 工作流卡片1 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openWorkflowDetailModalFn(workflowList[0])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=4" alt="AI绘画工作流"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">超写实人像生成工作流</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-purple-100 text-purple-600 text-base rounded">ComfyUI</span>
                            <span class="px-2 py-1 bg-green-100 text-green-600 text-sm rounded">写实</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-11-15</div>
                    </div>
                </div>
                <!-- 工作流卡片2 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openWorkflowDetailModalFn(workflowList[1])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=8" alt="动漫风格工作流"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">二次元风格生成工作流</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-purple-100 text-purple-600 text-sm rounded">ComfyUI</span>
                            <span class="px-2 py-1 bg-blue-100 text-blue-600 text-sm rounded">二次元</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-11-12</div>
                    </div>
                </div>
            </div>
            <div v-if="workflowList.length === 0"
                class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded-lg">
                暂无工作流内容
            </div>
        </div>

        <!-- 笔记分类内容（点击打开详情弹窗） -->
        <div v-if="activeCreateBranch === 'create-note'" class="space-y-4">
            <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <!-- 笔记卡片1 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openNoteDetailModalFn(noteList[0])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=5" alt="AI绘画笔记"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">Prompt指令优化技巧</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-yellow-100 text-yellow-600 text-base rounded">Prompt</span>
                            <span class="px-2 py-1 bg-blue-100 text-blue-600 text-sm rounded">技巧</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-12-05</div>
                    </div>
                </div>
                <!-- 笔记卡片2 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openNoteDetailModalFn(noteList[1])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=6" alt="模型训练笔记"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">Lora模型训练参数总结</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-red-100 text-red-600 text-sm rounded">Lora</span>
                            <span class="px-2 py-1 bg-gray-100 text-gray-600 text-base rounded">参数</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-11-30</div>
                    </div>
                </div>
                <!-- 笔记卡片3 -->
                <div class="course-card rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                    @click="openNoteDetailModalFn(noteList[2])">
                    <div class="relative h-40">
                        <img src="https://picsum.photos/400/300?random=9" alt="工作流笔记"
                            class="w-full h-full object-cover">
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-2">ComfyUI节点组合技巧</h5>
                        <div class="flex flex-wrap gap-2 mb-3">
                            <span class="px-2 py-1 bg-purple-100 text-purple-600 text-sm rounded">ComfyUI</span>
                            <span class="px-2 py-1 bg-blue-100 text-blue-600 text-sm rounded">节点</span>
                        </div>
                        <div class="text-base text-gray-500">发布于 2025-12-02</div>
                    </div>
                </div>
            </div>
            <div v-if="noteList.length === 0"
                class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded-lg">
                暂无笔记内容
            </div>
        </div>

        <!-- 历史上传弹窗（分类对应+分页） -->
        <div v-if="openHistoryModal" class="fixed inset-0 bg-black/50 flex items-center justify-center z-50 p-4">
            <div class="bg-white rounded-lg w-full max-w-3xl max-h-[80vh] overflow-hidden">
                <!-- 弹窗头部 -->
                <div class="p-4 border-b flex justify-between items-center">
                    <h3 class="font-medium text-gray-800">历史上传</h3>
                    <button @click="openHistoryModal = false" class="text-gray-500 hover:text-gray-700">×</button>
                </div>
                <!-- 弹窗分类切换 -->
                <div class="p-4 border-b flex gap-2 overflow-x-auto">
                    <span @click="switchHistoryTab('all')"
                        :class="activeHistoryTab === 'all' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded whitespace-nowrap' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded whitespace-nowrap'">
                        全部
                    </span>
                    <span @click="switchHistoryTab('work')"
                        :class="activeHistoryTab === 'work' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded whitespace-nowrap' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded whitespace-nowrap'">
                        作品
                    </span>
                    <span @click="switchHistoryTab('model')"
                        :class="activeHistoryTab === 'model' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded whitespace-nowrap' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded whitespace-nowrap'">
                        模型
                    </span>
                    <span @click="switchHistoryTab('workflow')"
                        :class="activeHistoryTab === 'workflow' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded whitespace-nowrap' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded whitespace-nowrap'">
                        工作流
                    </span>
                    <span @click="switchHistoryTab('note')"
                        :class="activeHistoryTab === 'note' ? 'px-3 py-1.5 bg-blue-100 text-blue-600 rounded whitespace-nowrap' : 'px-3 py-1.5 text-gray-600 hover:bg-gray-100 rounded whitespace-nowrap'">
                        笔记
                    </span>
                </div>
                <!-- 弹窗内容（分类筛选） -->
                <div class="p-4 overflow-y-auto max-h-[calc(80vh-120px)]">
                    <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
                        <!-- 作品类历史记录 -->
                        <div v-for="item in filteredHistoryList.filter(i => i.type === 'work')" :key="item.id"
                            class="rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                            @click="openWorkDetailModalFn(item)">
                            <div class="relative h-32">
                                <img :src="item.cover" alt="历史作品" class="w-full h-full object-cover">
                            </div>
                            <div class="p-3">
                                <h5 class="font-medium text-gray-800 text-base mb-1">{{ item.title }}</h5>
                                <div class="flex flex-wrap gap-1 mb-2">
                                    <span v-for="tag in item.tags" :key="tag"
                                        class="px-2 py-0.5 bg-blue-100 text-blue-600 text-base rounded">{{ tag }}</span>
                                </div>
                                <div class="text-base text-gray-500">上传于 {{ item.time }}</div>
                            </div>
                        </div>
                        <!-- 模型类历史记录 -->
                        <div v-for="item in filteredHistoryList.filter(i => i.type === 'model')" :key="item.id"
                            class="rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                            @click="openModelDetailModalFn(item)">
                            <div class="relative h-32">
                                <img :src="item.cover" alt="历史模型" class="w-full h-full object-cover">
                            </div>
                            <div class="p-3">
                                <h5 class="font-medium text-gray-800 text-base mb-1">{{ item.title }}</h5>
                                <div class="flex flex-wrap gap-1 mb-2">
                                    <span v-for="tag in item.tags" :key="tag"
                                        class="px-2 py-0.5 bg-red-100 text-red-600 text-sm rounded">{{ tag
                                        }}</span>
                                </div>
                                <div class="text-sm text-gray-500">上传于 {{ item.time }}</div>
                            </div>
                        </div>
                        <!-- 工作流类历史记录 -->
                        <div v-for="item in filteredHistoryList.filter(i => i.type === 'workflow')" :key="item.id"
                            class="rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                            @click="openWorkflowDetailModalFn(item)">
                            <div class="relative h-32">
                                <img :src="item.cover" alt="历史工作流" class="w-full h-full object-cover">
                            </div>
                            <div class="p-3">
                                <h5 class="font-medium text-gray-800 text-base mb-1">{{ item.title }}</h5>
                                <div class="flex flex-wrap gap-1 mb-2">
                                    <span v-for="tag in item.tags" :key="tag"
                                        class="px-2 py-0.5 bg-purple-100 text-purple-600 text-sm rounded">{{ tag
                                        }}</span>
                                </div>
                                <div class="text-sm text-gray-500">上传于 {{ item.time }}</div>
                            </div>
                        </div>
                        <!-- 笔记类历史记录 -->
                        <div v-for="item in filteredHistoryList.filter(i => i.type === 'note')" :key="item.id"
                            class="rounded-lg overflow-hidden border border-gray-100 shadow-sm hover:shadow-md transition-all cursor-pointer"
                            @click="openNoteDetailModalFn(item)">
                            <div class="relative h-32">
                                <img :src="item.cover" alt="历史笔记" class="w-full h-full object-cover">
                            </div>
                            <div class="p-3">
                                <h5 class="font-medium text-gray-800 text-base mb-1">{{ item.title }}</h5>
                                <div class="flex flex-wrap gap-1 mb-2">
                                    <span v-for="tag in item.tags" :key="tag"
                                        class="px-2 py-0.5 bg-yellow-100 text-yellow-600 text-sm rounded">{{ tag
                                        }}</span>
                                </div>
                                <div class="text-sm text-gray-500">上传于 {{ item.time }}</div>
                            </div>
                        </div>
                    </div>
                    <!-- 无历史记录 -->
                    <div v-if="filteredHistoryList.length === 0"
                        class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded-lg">
                        暂无历史上传记录
                    </div>
                    <!-- 分页按钮 -->
                    <div class="flex justify-center mt-6">
                        <button
                            class="px-4 py-2 border border-gray-200 rounded text-base text-gray-700 hover:bg-gray-50 transition-colors">
                            加载更多
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- 作品详情弹窗组件 -->
        <WorkDetail :visible="workDetailVisible" :work-data="currentWorkData" @close="workDetailVisible = false" />

        <!-- 模型详情弹窗组件 -->
        <ModelDetail :visible="modelDetailVisible" :model-data="currentModelData" @close="modelDetailVisible = false" />

        <!-- 工作流详情弹窗组件 -->
        <WorkflowDetail :visible="workflowDetailVisible" :workflow-data="currentWorkflowData"
            @close="workflowDetailVisible = false" />

        <!-- 笔记详情弹窗组件 -->
        <NoteDetail :visible="noteDetailVisible" :note-data="currentNoteData" @close="noteDetailVisible = false" />
    </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
// 导入独立的详情组件（请确保文件路径正确）
import WorkDetail from '@/components/students/mycreateDetail/WorkDetail.vue'
import ModelDetail from '@/components/students/mycreateDetail/ModelDetail.vue'
import WorkflowDetail from '@/components/students/mycreateDetail/WorkflowDetail.vue'
import NoteDetail from '@/components/students/mycreateDetail/NoteDetail.vue'

const router = useRouter()
const emit = defineEmits(['openHistoryModal'])

// 我的创作 - 分类切换
const activeCreateBranch = ref('create-work')
const switchCreateBranch = (branch) => {
    activeCreateBranch.value = branch
}

// 去创作 - 二级菜单
const isMenuOpen = ref(false)

// 详情弹窗控制变量 - 作品
const workDetailVisible = ref(false)
const currentWorkData = ref({})
const openWorkDetailModalFn = (data) => {
    currentWorkData.value = data
    workDetailVisible.value = true
}

// 详情弹窗控制变量 - 模型
const modelDetailVisible = ref(false)
const currentModelData = ref({})
const openModelDetailModalFn = (data) => {
    currentModelData.value = data
    modelDetailVisible.value = true
}

// 详情弹窗控制变量 - 工作流
const workflowDetailVisible = ref(false)
const currentWorkflowData = ref({})
const openWorkflowDetailModalFn = (data) => {
    currentWorkflowData.value = data
    workflowDetailVisible.value = true
}

// 详情弹窗控制变量 - 笔记
const noteDetailVisible = ref(false)
const currentNoteData = ref({})
const openNoteDetailModalFn = (data) => {
    currentNoteData.value = data
    noteDetailVisible.value = true
}

// 历史上传 - 弹窗状态
const openHistoryModal = ref(false)
// 历史上传 - 分类标签
const activeHistoryTab = ref('all')
const switchHistoryTab = (tab) => {
    activeHistoryTab.value = tab
}

// 模拟数据：我的创作
const workList = ref([
    { id: 1, title: '赛博朋克风格插画', tags: ['AI绘画', '插画'], time: '2025-12-01', desc: '赛博朋克城市夜景插画，融合霓虹灯光、雨天氛围，AI生成～' },
    { id: 2, title: '卡通角色3D建模', tags: ['3D建模', '卡通'], time: '2025-11-28', desc: 'Q版卡通角色3D建模，低多边形风格，适合游戏使用～' }
])
const modelList = ref([
    { id: 1, title: '日系动漫Lora模型', tags: ['Lora', '动漫'], time: '2025-11-20', desc: '针对日系动漫风格训练的Lora模型，适配二次元人物生成～' },
    { id: 2, title: '超写实人像Lora模型', tags: ['Lora', '写实'], time: '2025-11-18', desc: '超写实人像Lora模型，支持皮肤纹理、光影细节精准生成～' }
])
const workflowList = ref([
    { id: 1, title: '超写实人像生成工作流', tags: ['ComfyUI', '写实'], time: '2025-11-15', desc: 'ComfyUI超写实人像生成工作流，包含人脸修复、光影增强节点～' },
    { id: 2, title: '二次元风格生成工作流', tags: ['ComfyUI', '二次元'], time: '2025-11-12', desc: '二次元风格生成工作流，适配日系动漫线稿+上色流程～' }
])
const noteList = ref([
    { id: 1, title: 'Prompt指令优化技巧', tags: ['Prompt', '技巧'], time: '2025-12-05', desc: 'Prompt指令优化技巧，包含关键词权重、风格描述、负面提示词配置～' },
    { id: 2, title: 'Lora模型训练参数总结', tags: ['Lora', '参数'], time: '2025-11-30', desc: 'Lora模型训练参数总结，学习率、迭代次数、数据集配置最佳实践～' },
    { id: 3, title: 'ComfyUI节点组合技巧', tags: ['ComfyUI', '节点'], time: '2025-12-02', desc: 'ComfyUI节点组合技巧，常用节点搭配、流程复用、性能优化～' }
])

// 模拟数据：历史上传（整合所有创作类型）
const historyList = ref([
    // 作品
    { id: 1, type: 'work', title: '赛博朋克风格插画', cover: 'https://picsum.photos/400/300?random=1', tags: ['AI绘画', '插画'], time: '2025-12-01', desc: '赛博朋克城市夜景插画，融合霓虹灯光、雨天氛围，AI生成～' },
    { id: 2, type: 'work', title: '卡通角色3D建模', cover: 'https://picsum.photos/400/300?random=2', tags: ['3D建模', '卡通'], time: '2025-11-28', desc: 'Q版卡通角色3D建模，低多边形风格，适合游戏使用～' },
    // 模型
    { id: 3, type: 'model', title: '日系动漫Lora模型', cover: 'https://picsum.photos/400/300?random=3', tags: ['Lora', '动漫'], time: '2025-11-20', desc: '针对日系动漫风格训练的Lora模型，适配二次元人物生成～' },
    { id: 4, type: 'model', title: '超写实人像Lora模型', cover: 'https://picsum.photos/400/300?random=7', tags: ['Lora', '写实'], time: '2025-11-18', desc: '超写实人像Lora模型，支持皮肤纹理、光影细节精准生成～' },
    // 工作流
    { id: 5, type: 'workflow', title: '超写实人像生成工作流', cover: 'https://picsum.photos/400/300?random=4', tags: ['ComfyUI', '写实'], time: '2025-11-15', desc: 'ComfyUI超写实人像生成工作流，包含人脸修复、光影增强节点～' },
    { id: 6, type: 'workflow', title: '二次元风格生成工作流', cover: 'https://picsum.photos/400/300?random=8', tags: ['ComfyUI', '二次元'], time: '2025-11-12', desc: '二次元风格生成工作流，适配日系动漫线稿+上色流程～' },
    // 笔记
    { id: 7, type: 'note', title: 'Prompt指令优化技巧', cover: 'https://picsum.photos/400/300?random=5', tags: ['Prompt', '技巧'], time: '2025-12-05', desc: 'Prompt指令优化技巧，包含关键词权重、风格描述、负面提示词配置～' },
    { id: 8, type: 'note', title: 'Lora模型训练参数总结', cover: 'https://picsum.photos/400/300?random=6', tags: ['Lora', '参数'], time: '2025-11-30', desc: 'Lora模型训练参数总结，学习率、迭代次数、数据集配置最佳实践～' },
    { id: 9, type: 'note', title: 'ComfyUI节点组合技巧', cover: 'https://picsum.photos/400/300?random=9', tags: ['ComfyUI', '节点'], time: '2025-12-02', desc: 'ComfyUI节点组合技巧，常用节点搭配、流程复用、性能优化～' }
])

// 历史上传 - 分类筛选
const filteredHistoryList = computed(() => {
    if (activeHistoryTab.value === 'all') return historyList.value
    return historyList.value.filter(item => item.type === activeHistoryTab.value)
})

// 跳转创作页面
const goToPage = (type) => {
    isMenuOpen.value = false
    switch (type) {
        case 'ai-tool':
            router.push('/ai-toolbox')
            break
        case 'lora-train':
            router.push('/train-lora')
            break
        case 'comfyui':
            router.push('/comfyui')
            break
        case 'note-create':
            router.push('/note-create')
            break
    }
}
</script>

<style scoped>
.my-create {
    font-family: system-ui, -apple-system, sans-serif;
}

.course-card {
    transition: all 0.2s ease;
}

.course-card:hover {
    transform: translateY(-2px);
}

/* 历史上传弹窗滚动条优化 */
::-webkit-scrollbar {
    width: 6px;
    height: 6px;
}

::-webkit-scrollbar-thumb {
    background-color: #e2e8f0;
    border-radius: 3px;
}
</style>