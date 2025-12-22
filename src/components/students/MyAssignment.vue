<template>
    <div class="assignment-container">
        <!-- 作业列表头部 -->
        <div class="flex justify-between items-center mb-4">
            <h3 class="text-lg font-semibold text-gray-800">
                {{ activeTab === 'list' ? '作业列表' : (currentAssignment === 'style' ? 'AI绘画风格仿写作业' : 'Prompt指令优化作业') }}
            </h3>
            <!-- 仅在列表页且有进行中的作业时显示“参加作业”按钮 -->
            <button v-if="activeTab === 'list'"
                class="px-4 py-2 bg-blue-600 text-white rounded-lg text-base hover:bg-blue-700 transition-colors"
                @click="activeTab = 'select'" :disabled="!hasOngoingAssignment">
                参加作业
            </button>
            <!-- 作业页显示“返回列表”按钮 -->
            <button v-else
                class="px-4 py-2 bg-gray-200 text-gray-700 rounded-lg text-base hover:bg-gray-300 transition-colors"
                @click="activeTab = 'list'">
                返回作业列表
            </button>
        </div>

        <!-- 1. 作业列表页（默认）- 核心优化表格布局 -->
        <div v-if="activeTab === 'list'">
            <div class="overflow-x-auto">
                <!-- 添加table-fixed固定列宽，解决换行问题 -->
                <table class="w-full border-collapse bg-white rounded-lg shadow-sm border border-gray-100 table-fixed">
                    <thead>
                        <tr class="bg-gray-50 border-b border-gray-200">
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[180px]">作业标题</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[200px]">所属章节</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[140px]">截止时间</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[100px]">状态</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[80px]">提交人数</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[100px]">操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <!-- 作业1 -->
                        <tr class="border-b border-gray-100 hover:bg-gray-50 transition-colors">
                            <td class="px-6 py-4 text-base text-gray-700 whitespace-nowrap">AI绘画风格仿写作业</td>
                            <td class="px-6 py-4 text-base text-gray-700 whitespace-nowrap">第二章：风格化绘画技巧</td>
                            <td class="px-6 py-4 text-base text-gray-700 whitespace-nowrap">2025-12-20 23:59</td>
                            <td class="px-6 py-4">
                                <span
                                    class="inline-block px-2 py-1 bg-green-100 text-green-600 rounded text-base whitespace-nowrap">进行中</span>
                            </td>
                            <td class="px-6 py-4 text-base text-gray-700 whitespace-nowrap">98</td>
                            <td class="px-6 py-4">
                                <button
                                    class="px-3 py-1 bg-blue-600 text-white rounded text-base hover:bg-blue-700 transition-colors whitespace-nowrap"
                                    @click="viewAssignmentDetail('style')">
                                    查看详情
                                </button>
                            </td>
                        </tr>
                        <!-- 作业2 -->
                        <tr class="hover:bg-gray-50 transition-colors">
                            <td class="px-6 py-4 text-base text-gray-700 whitespace-nowrap">Prompt指令优化作业</td>
                            <td class="px-6 py-4 text-base text-gray-700 whitespace-nowrap">第一章：AI绘画工具基础</td>
                            <td class="px-6 py-4 text-base text-gray-700 whitespace-nowrap">2025-12-10 23:59</td>
                            <td class="px-6 py-4">
                                <span
                                    class="inline-block px-2 py-1 bg-gray-100 text-gray-600 rounded text-base whitespace-nowrap">已结束</span>
                            </td>
                            <td class="px-6 py-4 text-sm text-gray-700 whitespace-nowrap">115</td>
                            <td class="px-6 py-4">
                                <button
                                    class="px-3 py-1 bg-blue-600 text-white rounded text-sm hover:bg-blue-700 transition-colors whitespace-nowrap"
                                    @click="viewAssignmentDetail('prompt')">
                                    查看详情
                                </button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>

        <!-- 2. 作业选择页 -->
        <div v-if="activeTab === 'select'" class="bg-white rounded-xl shadow-sm border border-gray-100 p-6">
            <h4 class="text-lg font-medium text-gray-800 mb-4">选择要完成的作业</h4>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                <!-- 风格仿写作业卡片 -->
                <div class="border border-gray-200 rounded-lg p-5 hover:border-blue-500 hover:shadow-sm transition-all cursor-pointer"
                    @click="enterAssignment('style')">
                    <div class="flex justify-between items-start mb-3">
                        <h5 class="font-medium text-gray-800">AI绘画风格仿写作业</h5>
                        <span class="px-2 py-1 bg-green-100 text-green-600 rounded text-base">进行中</span>
                    </div>
                    <div class="space-y-2 text-base text-gray-600">
                        <div class="flex items-center gap-2">
                            <span>📚 所属章节：</span>
                            <span>第二章：风格化绘画技巧</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>⏰ 截止时间：</span>
                            <span>2025-12-20 23:59</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>👥 提交人数：</span>
                            <span>98人</span>
                        </div>
                    </div>
                    <button
                        class="mt-4 w-full py-2 bg-blue-600 text-white rounded text-base hover:bg-blue-700 transition-colors">
                        开始作业
                    </button>
                </div>

                <!-- Prompt优化作业卡片（已结束禁用） -->
                <div class="border border-gray-200 rounded-lg p-5 bg-gray-50 cursor-not-allowed opacity-70">
                    <div class="flex justify-between items-start mb-3">
                        <h5 class="font-medium text-gray-800">Prompt指令优化作业</h5>
                        <span class="px-2 py-1 bg-gray-100 text-gray-600 rounded text-base">已结束</span>
                    </div>
                    <div class="space-y-2 text-base text-gray-600">
                        <div class="flex items-center gap-2">
                            <span>📚 所属章节：</span>
                            <span>第一章：AI绘画工具基础</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>⏰ 截止时间：</span>
                            <span>2025-12-10 23:59</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>👥 提交人数：</span>
                            <span>115人</span>
                        </div>
                    </div>
                    <button class="mt-4 w-full py-2 bg-gray-400 text-white rounded text-base cursor-not-allowed"
                        disabled>
                        作业已结束
                    </button>
                </div>
            </div>
        </div>

        <!-- 3. 作业详情/提交页 -->
        <div v-if="activeTab === 'assignment'">
            <div class="bg-white rounded-xl shadow-sm border border-gray-100 p-6 mb-6">
                <!-- 作业信息头部 -->
                <div class="border-b border-gray-200 pb-4 mb-4">
                    <div class="flex flex-wrap justify-between items-center gap-3 mb-3">
                        <h4 class="text-lg font-medium text-gray-800">
                            {{ currentAssignment === 'style' ? 'AI绘画风格仿写作业' : 'Prompt指令优化作业' }}
                        </h4>
                        <span class="px-2 py-1 text-base rounded"
                            :class="currentAssignment === 'style' ? 'bg-green-100 text-green-600' : 'bg-gray-100 text-gray-600'">
                            {{ currentAssignment === 'style' ? '进行中' : '已结束' }}
                        </span>
                    </div>
                    <div class="flex flex-wrap gap-4 text-base text-gray-600">
                        <div class="flex items-center gap-2">
                            <span>📚 所属章节：</span>
                            <span>{{ currentAssignment === 'style' ? '第二章：风格化绘画技巧' : '第一章：AI绘画工具基础' }}</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>⏰ 截止时间：</span>
                            <span>{{ currentAssignment === 'style' ? '2025-12-20 23:59' : '2025-12-10 23:59' }}</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>👥 提交人数：</span>
                            <span>{{ currentAssignment === 'style' ? '98人' : '115人' }}</span>
                        </div>
                    </div>
                </div>

                <!-- 作业要求 -->
                <div class="mb-6 bg-gray-50 p-4 rounded-lg">
                    <h5 class="font-medium text-gray-800 mb-2">作业要求</h5>
                    <div v-if="currentAssignment === 'style'" class="text-base text-gray-600 space-y-2">
                        <p>1. 选择一种艺术风格（如：赛博朋克、国风、二次元、油画）；</p>
                        <p>2. 参考示例作品，使用MidJourney/Stable Diffusion仿写该风格的作品；</p>
                        <p>3. 上传仿写作品图片（PNG/JPG格式，大小不超过5MB）；</p>
                        <p>4. 附上200字以上的风格分析与仿写思路说明。</p>
                    </div>
                    <div v-if="currentAssignment === 'prompt'" class="text-base text-gray-600 space-y-2">
                        <p>1. 针对基础Prompt："a beautiful landscape" 进行优化；</p>
                        <p>2. 要求包含风格、细节、分辨率、光影等关键参数；</p>
                        <p>3. 上传优化后生成的作品图片；</p>
                        <p>4. 分析优化前后的效果差异（150字以上）。</p>
                    </div>
                </div>

                <!-- 作业提交区域（已结束作业禁用） -->
                <div v-if="currentAssignment === 'style'" class="space-y-6">
                    <!-- 风格选择 -->
                    <div class="border border-gray-200 rounded-lg p-4">
                        <label class="block text-base font-medium text-gray-700 mb-2">选择仿写风格</label>
                        <select v-model="assignmentContent.styleType"
                            class="w-full border border-gray-200 rounded-lg p-2 text-base focus:ring-1 focus:ring-blue-500 focus:border-blue-500 outline-none">
                            <option value="">请选择风格</option>
                            <option value="cyberpunk">赛博朋克</option>
                            <option value="chinese">国风/水墨</option>
                            <option value="anime">二次元/动漫</option>
                            <option value="oil">油画/印象派</option>
                            <option value="realistic">超写实</option>
                        </select>
                    </div>

                    <!-- 作品上传 -->
                    <div class="border border-gray-200 rounded-lg p-4">
                        <label class="block text-base font-medium text-gray-700 mb-2">仿写作品上传</label>
                        <div class="flex flex-col">
                            <!-- 隐藏的文件输入 -->
                            <input type="file" ref="assignmentFileInput" accept=".png,.jpg,.jpeg"
                                @change="handleAssignmentFileUpload" class="hidden">
                            <!-- 上传按钮/已上传文件展示 -->
                            <div v-if="!uploadedAssignmentFile"
                                class="border border-dashed border-gray-300 rounded-lg p-6 text-center hover:border-blue-500 transition-colors cursor-pointer"
                                @click="assignmentFileInput.click()">
                                <span class="text-blue-600 hover:text-blue-700">📎 点击上传作品图片</span>
                                <p class="text-base text-gray-500 mt-1">支持PNG/JPG格式，不超过5MB</p>
                            </div>
                            <div v-else
                                class="border border-gray-200 rounded-lg p-3 bg-gray-50 flex justify-between items-center">
                                <div class="flex items-center gap-2">
                                    <span class="text-green-500">✅</span>
                                    <span class="text-base text-gray-700 truncate max-w-[400px]">{
                                        uploadedAssignmentFile.name }}</span>
                                </div>
                                <button class="text-base text-blue-600 hover:text-blue-700"
                                    @click="assignmentFileInput.click()">
                                    重新上传
                                </button>
                            </div>
                        </div>
                    </div>

                    <!-- 思路说明 -->
                    <div class="border border-gray-200 rounded-lg p-4">
                        <label class="block text-base font-medium text-gray-700 mb-2">风格分析与仿写思路（200字以上）</label>
                        <textarea v-model="assignmentContent.thoughts"
                            class="w-full border border-gray-200 rounded-lg p-3 text-base focus:ring-1 focus:ring-blue-500 focus:border-blue-500 outline-none"
                            placeholder="请详细说明你选择的风格特点、仿写思路、参数调整等内容..." rows="6"></textarea>
                    </div>

                    <!-- 提交按钮 -->
                    <div class="mt-4 flex justify-end">
                        <button
                            class="px-6 py-2 bg-blue-600 text-white rounded-lg text-base hover:bg-blue-700 transition-colors"
                            @click="showSubmitConfirm = true"
                            :disabled="!assignmentContent.styleType || !uploadedAssignmentFile || !assignmentContent.thoughts">
                            提交作业
                        </button>
                    </div>
                </div>

                <!-- 已结束作业提示 -->
                <div v-if="currentAssignment === 'prompt'" class="text-center py-8">
                    <div class="text-gray-400 text-4xl mb-3">📅</div>
                    <h5 class="text-lg font-medium text-gray-800 mb-2">作业已结束</h5>
                    <p class="text-base text-gray-500">该作业提交时间已截止，你可以查看作业要求但无法提交</p>
                    <button
                        class="mt-4 px-6 py-2 bg-gray-200 text-gray-700 rounded-lg text-base hover:bg-gray-300 transition-colors"
                        @click="activeTab = 'list'">
                        返回作业列表
                    </button>
                </div>
            </div>
        </div>

        <!-- 提交作业确认弹窗 -->
        <div v-if="showSubmitConfirm"
            class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
            <div class="bg-white rounded-lg p-6 w-full max-w-md">
                <div class="text-center mb-4">
                    <h5 class="text-lg font-medium text-gray-800">确认提交作业？</h5>
                    <p class="text-base text-gray-500 mt-2">提交后将无法修改，可在截止日期前重新提交</p>
                </div>
                <div class="flex gap-3 justify-center">
                    <button
                        class="px-6 py-2 border border-gray-200 rounded-lg text-base text-gray-700 hover:bg-gray-50 transition-colors w-1/2"
                        @click="showSubmitConfirm = false">
                        取消
                    </button>
                    <button
                        class="px-6 py-2 bg-blue-600 text-white rounded-lg text-base hover:bg-blue-700 transition-colors w-1/2"
                        @click="submitAssignment()">
                        确定提交
                    </button>
                </div>
            </div>
        </div>

        <!-- 提交作业成功提示 -->
        <div v-if="showSubmitSuccess"
            class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
            <div class="bg-white rounded-lg p-6 w-full max-w-md text-center">
                <div class="text-green-500 text-3xl mb-3">✓</div>
                <h5 class="text-lg font-medium text-gray-800 mb-2">作业提交成功！</h5>
                <p class="text-base text-gray-500 mb-4">
                    {{ currentAssignment === 'style' ? '你的风格仿写作业已提交，老师将在3个工作日内批改' : '' }}
                </p>
                <button
                    class="px-6 py-2 bg-blue-600 text-white rounded-lg text-base hover:bg-blue-700 transition-colors w-full"
                    @click="resetAssignmentState()">
                    返回作业列表
                </button>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, computed } from 'vue'

// 页面状态：list（作业列表）、select（作业选择）、assignment（作业详情/提交）
const activeTab = ref('list')
// 当前选择的作业：style（风格仿写）、prompt（Prompt优化）
const currentAssignment = ref('')
// 已上传的作业文件
const uploadedAssignmentFile = ref(null)
// 作业答题内容
const assignmentContent = ref({
    styleType: '',
    thoughts: ''
})
// 提交确认弹窗状态
const showSubmitConfirm = ref(false)
// 提交成功弹窗状态
const showSubmitSuccess = ref(false)

// 判断是否有进行中的作业（控制参加作业按钮状态）
const hasOngoingAssignment = computed(() => {
    return true // 风格仿写作业是进行中的
})

// 查看作业详情
const viewAssignmentDetail = (assignmentType) => {
    currentAssignment.value = assignmentType
    activeTab.value = 'assignment'
}

// 进入作业（从选择页）
const enterAssignment = (assignmentType) => {
    currentAssignment.value = assignmentType
    activeTab.value = 'assignment'
}

// 处理作业文件上传
const handleAssignmentFileUpload = (e) => {
    const file = e.target.files[0]
    if (file) {
        // 校验文件大小（5MB）
        const maxSize = 5 * 1024 * 1024
        if (file.size > maxSize) {
            alert('文件大小超过5MB，请重新选择！')
            return
        }
        // 存储文件信息
        uploadedAssignmentFile.value = file
        // 清空input值，支持重新上传同文件名
        e.target.value = ''
    }
}

// 提交作业
const submitAssignment = () => {
    // 模拟提交逻辑
    showSubmitConfirm.value = false
    // 模拟接口请求延迟
    setTimeout(() => {
        showSubmitSuccess.value = true
    }, 800)
}

// 重置作业状态（提交成功后）
const resetAssignmentState = () => {
    showSubmitSuccess.value = false
    activeTab.value = 'list'
    // 清空作业数据和上传文件
    uploadedAssignmentFile.value = null
    assignmentContent.value = {
        styleType: '',
        thoughts: ''
    }
}

// 定义文件输入引用
const assignmentFileInput = ref(null)
</script>

<style scoped>
.assignment-container {
    font-family: system-ui, -apple-system, sans-serif;
    padding: 0 4px;
    max-width: 1200px;
    margin: 0 auto;
}

/* 弹窗动画 */
.fixed {
    animation: fadeIn 0.2s ease-in-out;
}

@keyframes fadeIn {
    from {
        opacity: 0;
    }

    to {
        opacity: 1;
    }
}

/* 输入框/下拉框聚焦样式 */
textarea:focus,
select:focus {
    border-color: #3b82f6 !important;
    box-shadow: 0 0 0 1px #3b82f6 !important;
}

/* 禁用按钮样式 */
button:disabled {
    background-color: #94a3b8 !important;
    cursor: not-allowed !important;
}
</style>