<template>
    <div class="page-container p-6">
        <!-- 页面头部 -->
        <div class="flex justify-between items-center mb-6">
            <h3 class="text-xl font-semibold text-gray-800">
                {{ activeTab === 'list' ? '待考考试' : (currentExam === 'mid' ? 'AI绘画中期实操考试' : 'AI绘画结课创作考试') }}
            </h3>
            <button v-if="activeTab === 'list'"
                class="px-4 py-2 bg-blue-600 text-white rounded-lg text-base hover:bg-blue-700 transition-colors"
                @click="activeTab = 'select'">
                参与考试
            </button>
            <button v-else
                class="px-4 py-2 bg-gray-200 text-gray-700 rounded-lg text-base hover:bg-gray-300 transition-colors"
                @click="activeTab = 'list'">
                返回待考列表
            </button>
        </div>

        <!-- 1. 待考列表页 -->
        <div v-if="activeTab === 'list'">
            <div class="bg-white rounded-xl shadow-sm border border-gray-100 overflow-hidden">
                <!-- 固定表格列宽，解决换行问题 -->
                <table class="w-full table-fixed">
                    <thead>
                        <tr class="bg-gray-50 border-b border-gray-200">
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[180px]">考试名称</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[120px]">考试类型</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[180px]">考试时间</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[100px]">考试时长</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[80px]">参与人数</th>
                            <th class="px-6 py-3 text-left text-base font-medium text-gray-600 w-[100px]">操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr class="border-b border-gray-100 hover:bg-gray-50 transition-colors">
                            <td class="px-6 py-4 text-base text-gray-700">AI绘画中期实操考试</td>
                            <td class="px-6 py-4">
                                <span
                                    class="inline-block px-2 py-1 bg-blue-100 text-blue-600 rounded text-base whitespace-nowrap">中期考试</span>
                            </td>
                            <td class="px-6 py-4 text-base text-gray-700">2025-11-05 14:00-16:00</td>
                            <td class="px-6 py-4 text-base text-gray-700">120分钟</td>
                            <td class="px-6 py-4 text-base text-gray-700">118</td>
                            <td class="px-6 py-4">
                                <button
                                    class="px-4 py-1 bg-blue-600 text-white rounded text-base hover:bg-blue-700 transition-colors whitespace-nowrap">
                                    查看详情
                                </button>
                            </td>
                        </tr>
                        <tr class="hover:bg-gray-50 transition-colors">
                            <td class="px-6 py-4 text-base text-gray-700">AI绘画结课创作考试</td>
                            <td class="px-6 py-4">
                                <span
                                    class="inline-block px-2 py-1 bg-red-100 text-red-600 rounded text-base whitespace-nowrap">结课考试</span>
                            </td>
                            <td class="px-6 py-4 text-base text-gray-700">2025-12-15 09:00-12:00</td>
                            <td class="px-6 py-4 text-base text-gray-700">180分钟</td>
                            <td class="px-6 py-4 text-base text-gray-700">115</td>
                            <td class="px-6 py-4">
                                <button
                                    class="px-4 py-1 bg-blue-600 text-white rounded text-sm hover:bg-blue-700 transition-colors whitespace-nowrap">
                                    查看详情
                                </button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>

        <!-- 2. 考试选择页 -->
        <div v-if="activeTab === 'select'" class="bg-white rounded-xl shadow-sm border border-gray-100 p-6">
            <h4 class="text-lg font-medium text-gray-800 mb-4">选择要参与的考试</h4>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                <div class="border border-gray-200 rounded-lg p-5 hover:border-blue-500 hover:shadow-sm transition-all cursor-pointer"
                    @click="enterExam('mid')">
                    <div class="flex justify-between items-start mb-3">
                        <h5 class="font-medium text-gray-800">AI绘画中期实操考试</h5>
                        <span class="px-2 py-1 bg-blue-100 text-blue-600 rounded text-base">中期考试</span>
                    </div>
                    <div class="space-y-2 text-base text-gray-600">
                        <div class="flex items-center gap-2">
                            <span>⏰ 考试时间：</span>
                            <span>2025-11-05 14:00-16:00</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>⌛ 考试时长：</span>
                            <span>120分钟</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>👥 参与人数：</span>
                            <span>118人</span>
                        </div>
                    </div>
                    <button
                        class="mt-4 w-full py-2 bg-blue-600 text-white rounded text-base hover:bg-blue-700 transition-colors">
                        进入考试
                    </button>
                </div>

                <div class="border border-gray-200 rounded-lg p-5 hover:border-blue-500 hover:shadow-sm transition-all cursor-pointer"
                    @click="enterExam('final')">
                    <div class="flex justify-between items-start mb-3">
                        <h5 class="font-medium text-gray-800">AI绘画结课创作考试</h5>
                        <span class="px-2 py-1 bg-red-100 text-red-600 rounded text-base">结课考试</span>
                    </div>
                    <div class="space-y-2 text-base text-gray-600">
                        <div class="flex items-center gap-2">
                            <span>⏰ 考试时间：</span>
                            <span>2025-12-15 09:00-12:00</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>⌛ 考试时长：</span>
                            <span>180分钟</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>👥 参与人数：</span>
                            <span>115人</span>
                        </div>
                    </div>
                    <button
                        class="mt-4 w-full py-2 bg-blue-600 text-white rounded text-base hover:bg-blue-700 transition-colors">
                        进入考试
                    </button>
                </div>
            </div>
        </div>

        <!-- 3. 考试答题页 -->
        <div v-if="activeTab === 'exam'">
            <div class="bg-white rounded-xl shadow-sm border border-gray-100 p-6 mb-6">
                <!-- 考试信息头部 -->
                <div class="border-b border-gray-200 pb-4 mb-4">
                    <div class="flex flex-wrap justify-between items-center gap-3 mb-3">
                        <h4 class="text-lg font-medium text-gray-800">
                            {{ currentExam === 'mid' ? 'AI绘画中期实操考试' : 'AI绘画结课创作考试' }}
                        </h4>
                        <span class="px-2 py-1 text-base rounded"
                            :class="currentExam === 'mid' ? 'bg-blue-100 text-blue-600' : 'bg-red-100 text-red-600'">
                            {{ currentExam === 'mid' ? '中期考试' : '结课考试' }}
                        </span>
                    </div>
                    <div class="flex flex-wrap gap-4 text-base text-gray-600">
                        <div class="flex items-center gap-2">
                            <span>⏰ 考试时间：</span>
                            <span>{{ currentExam === 'mid' ? '2025-11-05 14:00-16:00' : '2025-12-15 09:00-12:00'
                            }}</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>⌛ 考试时长：</span>
                            <span>{{ currentExam === 'mid' ? '120分钟' : '180分钟' }}</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>📝 题目数量：</span>
                            <span>{{ currentExam === 'mid' ? '3道实操题' : '2道创作题' }}</span>
                        </div>
                        <div class="flex items-center gap-2">
                            <span>💯 总分：</span>
                            <span>100分</span>
                        </div>
                    </div>
                </div>

                <!-- 考试须知 -->
                <div class="mb-6 bg-gray-50 p-4 rounded-lg">
                    <h5 class="font-medium text-gray-800 mb-2">考试须知</h5>
                    <ul class="text-base text-gray-600 list-disc pl-5 space-y-1">
                        <li>请在规定时间内完成所有题目，超时系统将自动提交答卷；</li>
                        <li>实操题需上传AI生成的作品图片，图片格式支持PNG/JPG，大小不超过5MB；</li>
                        <li>创作题需附带50字以上的创作思路说明；</li>
                        <li>考试过程中请勿刷新页面，否则可能导致答题数据丢失；</li>
                        <li>上传文件后可点击文件名查看，支持重新上传覆盖原有文件。</li>
                    </ul>
                </div>

                <!-- 答题区域 -->
                <div class="space-y-6">
                    <!-- 中期考试题目 -->
                    <div v-if="currentExam === 'mid'">
                        <!-- 题目1 -->
                        <div class="border border-gray-200 rounded-lg p-4">
                            <div class="flex justify-between items-start mb-3">
                                <h5 class="font-medium text-gray-800">1. 实操题：风格迁移练习</h5>
                                <span class="px-2 py-1 bg-gray-100 text-gray-700 rounded text-sm">30分</span>
                            </div>
                            <p class="text-base text-gray-600 mb-4">
                                使用MidJourney将下方参考图（<a href="#"
                                    class="text-blue-600 hover:underline">点击下载参考图</a>）迁移为“赛博朋克风格”，要求保留原图主体元素，上传生成的作品图片。
                            </p>
                            <!-- 文件上传区域 -->
                            <div class="mb-3">
                                <label class="block text-base font-medium text-gray-700 mb-2">作品上传</label>
                                <div class="flex flex-col">
                                    <!-- 隐藏的文件输入 -->
                                    <input type="file" ref="fileInput1" accept=".png,.jpg,.jpeg"
                                        @change="handleFileUpload($event, 1)" class="hidden">
                                    <!-- 上传按钮/已上传文件展示 -->
                                    <div v-if="!uploadedFiles[1]"
                                        class="border border-dashed border-gray-300 rounded-lg p-6 text-center hover:border-blue-500 transition-colors cursor-pointer"
                                        @click="fileInput1.click()">
                                        <span class="text-blue-600 hover:text-blue-700">📎 点击上传作品图片</span>
                                        <p class="text-sm text-gray-500 mt-1">支持PNG/JPG格式，不超过5MB</p>
                                    </div>
                                    <div v-else
                                        class="border border-gray-200 rounded-lg p-3 bg-gray-50 flex justify-between items-center">
                                        <div class="flex items-center gap-2">
                                            <span class="text-green-500">✅</span>
                                            <span class="text-base text-gray-700 truncate max-w-[400px]">{{
                                                uploadedFiles[1].name }}</span>
                                        </div>
                                        <button class="text-sm text-blue-600 hover:text-blue-700"
                                            @click="fileInput1.click()">
                                            重新上传
                                        </button>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- 题目2 -->
                        <div class="border border-gray-200 rounded-lg p-4">
                            <div class="flex justify-between items-start mb-3">
                                <h5 class="font-medium text-gray-800">2. 实操题：提示词优化</h5>
                                <span class="px-2 py-1 bg-gray-100 text-gray-700 rounded text-xs">30分</span>
                            </div>
                            <p class="text-sm text-gray-600 mb-4">
                                原始提示词：“a cat”，请优化提示词使其生成“一只在太空舱内玩耍的机械猫，未来科技风格，细节丰富，8K分辨率”的效果，将优化后的提示词填写在下方，并上传生成的作品图片。
                            </p>
                            <div class="mb-4">
                                <label class="block text-base font-medium text-gray-700 mb-2">优化后的提示词</label>
                                <textarea v-model="answerContent.midQ2"
                                    class="w-full border border-gray-200 rounded-lg p-3 text-base focus:ring-1 focus:ring-blue-500 focus:border-blue-500 outline-none"
                                    placeholder="输入优化后的提示词..." rows="2"></textarea>
                            </div>
                            <!-- 文件上传区域 -->
                            <div>
                                <label class="block text-sm font-medium text-gray-700 mb-2">作品上传</label>
                                <div class="flex flex-col">
                                    <input type="file" ref="fileInput2" accept=".png,.jpg,.jpeg"
                                        @change="handleFileUpload($event, 2)" class="hidden">
                                    <div v-if="!uploadedFiles[2]"
                                        class="border border-dashed border-gray-300 rounded-lg p-6 text-center hover:border-blue-500 transition-colors cursor-pointer"
                                        @click="fileInput2.click()">
                                        <span class="text-blue-600 hover:text-blue-700">📎 点击上传作品图片</span>
                                        <p class="text-xs text-gray-500 mt-1">支持PNG/JPG格式，不超过5MB</p>
                                    </div>
                                    <div v-else
                                        class="border border-gray-200 rounded-lg p-3 bg-gray-50 flex justify-between items-center">
                                        <div class="flex items-center gap-2">
                                            <span class="text-green-500">✅</span>
                                            <span class="text-sm text-gray-700 truncate max-w-[400px]">{{
                                                uploadedFiles[2].name }}</span>
                                        </div>
                                        <button class="text-xs text-blue-600 hover:text-blue-700"
                                            @click="fileInput2.click()">
                                            重新上传
                                        </button>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- 题目3 -->
                        <div class="border border-gray-200 rounded-lg p-4">
                            <div class="flex justify-between items-start mb-3">
                                <h5 class="font-medium text-gray-800">3. 实操题：参数调试</h5>
                                <span class="px-2 py-1 bg-gray-100 text-gray-700 rounded text-xs">40分</span>
                            </div>
                            <p class="text-sm text-gray-600 mb-4">
                                使用Stable Diffusion生成“古风汉服美女”，调整CFG
                                Scale、采样步数等参数，使作品达到“面部清晰、服饰细节完整、背景氛围感强”的效果，上传作品图片并说明关键参数设置。
                            </p>
                            <!-- 文件上传区域 -->
                            <div class="mb-4">
                                <label class="block text-sm font-medium text-gray-700 mb-2">作品上传</label>
                                <div class="flex flex-col">
                                    <input type="file" ref="fileInput3" accept=".png,.jpg,.jpeg"
                                        @change="handleFileUpload($event, 3)" class="hidden">
                                    <div v-if="!uploadedFiles[3]"
                                        class="border border-dashed border-gray-300 rounded-lg p-6 text-center hover:border-blue-500 transition-colors cursor-pointer"
                                        @click="fileInput3.click()">
                                        <span class="text-blue-600 hover:text-blue-700">📎 点击上传作品图片</span>
                                        <p class="text-xs text-gray-500 mt-1">支持PNG/JPG格式，不超过5MB</p>
                                    </div>
                                    <div v-else
                                        class="border border-gray-200 rounded-lg p-3 bg-gray-50 flex justify-between items-center">
                                        <div class="flex items-center gap-2">
                                            <span class="text-green-500">✅</span>
                                            <span class="text-sm text-gray-700 truncate max-w-[400px]">{{
                                                uploadedFiles[3].name }}</span>
                                        </div>
                                        <button class="text-xs text-blue-600 hover:text-blue-700"
                                            @click="fileInput3.click()">
                                            重新上传
                                        </button>
                                    </div>
                                </div>
                            </div>
                            <div>
                                <label class="block text-base font-medium text-gray-700 mb-2">关键参数说明</label>
                                <textarea v-model="answerContent.midQ3"
                                    class="w-full border border-gray-200 rounded-lg p-3 text-sm focus:ring-1 focus:ring-blue-500 focus:border-blue-500 outline-none"
                                    placeholder="输入关键参数说明..." rows="2"></textarea>
                            </div>
                        </div>
                    </div>

                    <!-- 结课考试题目 -->
                    <div v-if="currentExam === 'final'">
                        <!-- 题目1 -->
                        <div class="border border-gray-200 rounded-lg p-4">
                            <div class="flex justify-between items-start mb-3">
                                <h5 class="font-medium text-gray-800">1. 创作题：电商海报设计</h5>
                                <span class="px-2 py-1 bg-gray-100 text-gray-700 rounded text-sm">50分</span>
                            </div>
                            <p class="text-sm text-gray-600 mb-4">
                                为“秋季新品咖啡”设计一张电商宣传海报，要求包含产品主体、促销信息（“满300减50”），风格为“温暖治愈系”，上传作品图片并附带创作思路说明。
                            </p>
                            <!-- 文件上传区域 -->
                            <div class="mb-4">
                                <label class="block text-sm font-medium text-gray-700 mb-2">作品上传</label>
                                <div class="flex flex-col">
                                    <input type="file" ref="fileInput4" accept=".png,.jpg,.jpeg"
                                        @change="handleFileUpload($event, 4)" class="hidden">
                                    <div v-if="!uploadedFiles[4]"
                                        class="border border-dashed border-gray-300 rounded-lg p-6 text-center hover:border-blue-500 transition-colors cursor-pointer"
                                        @click="fileInput4.click()">
                                        <span class="text-blue-600 hover:text-blue-700">📎 点击上传作品图片</span>
                                        <p class="text-xs text-gray-500 mt-1">支持PNG/JPG格式，不超过5MB</p>
                                    </div>
                                    <div v-else
                                        class="border border-gray-200 rounded-lg p-3 bg-gray-50 flex justify-between items-center">
                                        <div class="flex items-center gap-2">
                                            <span class="text-green-500">✅</span>
                                            <span class="text-sm text-gray-700 truncate max-w-[400px]">{{
                                                uploadedFiles[4].name }}</span>
                                        </div>
                                        <button class="text-xs text-blue-600 hover:text-blue-700"
                                            @click="fileInput4.click()">
                                            重新上传
                                        </button>
                                    </div>
                                </div>
                            </div>
                            <div>
                                <label class="block text-base font-medium text-gray-700 mb-2">创作思路（50字以上）</label>
                                <textarea v-model="answerContent.finalQ1"
                                    class="w-full border border-gray-200 rounded-lg p-3 text-sm focus:ring-1 focus:ring-blue-500 focus:border-blue-500 outline-none"
                                    placeholder="输入创作思路..." rows="3"></textarea>
                            </div>
                        </div>

                        <!-- 题目2 -->
                        <div class="border border-gray-200 rounded-lg p-4">
                            <div class="flex justify-between items-start mb-3">
                                <h5 class="font-medium text-gray-800">2. 创作题：角色原画设计</h5>
                                <span class="px-2 py-1 bg-gray-100 text-gray-700 rounded text-xs">50分</span>
                            </div>
                            <p class="text-sm text-gray-600 mb-4">
                                设计一个“未来都市中的AI助手”角色，要求包含角色形象、核心功能设定，风格为“科技感+亲和力”，上传角色原画图片并说明设计理念。
                            </p>
                            <!-- 文件上传区域 -->
                            <div class="mb-4">
                                <label class="block text-sm font-medium text-gray-700 mb-2">作品上传</label>
                                <div class="flex flex-col">
                                    <input type="file" ref="fileInput5" accept=".png,.jpg,.jpeg"
                                        @change="handleFileUpload($event, 5)" class="hidden">
                                    <div v-if="!uploadedFiles[5]"
                                        class="border border-dashed border-gray-300 rounded-lg p-6 text-center hover:border-blue-500 transition-colors cursor-pointer"
                                        @click="fileInput5.click()">
                                        <span class="text-blue-600 hover:text-blue-700">📎 点击上传作品图片</span>
                                        <p class="text-xs text-gray-500 mt-1">支持PNG/JPG格式，不超过5MB</p>
                                    </div>
                                    <div v-else
                                        class="border border-gray-200 rounded-lg p-3 bg-gray-50 flex justify-between items-center">
                                        <div class="flex items-center gap-2">
                                            <span class="text-green-500">✅</span>
                                            <span class="text-sm text-gray-700 truncate max-w-[400px]">{{
                                                uploadedFiles[5].name }}</span>
                                        </div>
                                        <button class="text-xs text-blue-600 hover:text-blue-700"
                                            @click="fileInput5.click()">
                                            重新上传
                                        </button>
                                    </div>
                                </div>
                            </div>
                            <div>
                                <label class="block text-base font-medium text-gray-700 mb-2">设计理念（50字以上）</label>
                                <textarea v-model="answerContent.finalQ2"
                                    class="w-full border border-gray-200 rounded-lg p-3 text-sm focus:ring-1 focus:ring-blue-500 focus:border-blue-500 outline-none"
                                    placeholder="输入设计理念..." rows="3"></textarea>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- 交卷按钮 -->
                <div class="mt-8 flex justify-end">
                    <button
                        class="px-6 py-2 bg-red-600 text-white rounded-lg text-base hover:bg-red-700 transition-colors"
                        @click="showSubmitConfirm = true">
                        提交答卷
                    </button>
                </div>
            </div>
        </div>

        <!-- 交卷确认弹窗 -->
        <div v-if="showSubmitConfirm"
            class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
            <div class="bg-white rounded-lg p-6 w-full max-w-md">
                <div class="text-center mb-4">
                    <h5 class="text-lg font-medium text-gray-800">确认提交答卷？</h5>
                    <p class="text-base text-gray-500 mt-2">提交后将无法修改答案，考试正式结束</p>
                </div>
                <div class="flex gap-3 justify-center">
                    <button
                        class="px-6 py-2 border border-gray-200 rounded-lg text-base text-gray-700 hover:bg-gray-50 transition-colors w-1/2"
                        @click="showSubmitConfirm = false">
                        取消
                    </button>
                    <button
                        class="px-6 py-2 bg-red-600 text-white rounded-lg text-base hover:bg-red-700 transition-colors w-1/2"
                        @click="submitExam()">
                        确定结束考试
                    </button>
                </div>
            </div>
        </div>

        <!-- 交卷成功提示 -->
        <div v-if="showSubmitSuccess"
            class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
            <div class="bg-white rounded-lg p-6 w-full max-w-md text-center">
                <div class="text-green-500 text-3xl mb-3">✓</div>
                <h5 class="text-lg font-medium text-gray-800 mb-2">交卷成功！</h5>
                <p class="text-base text-gray-500 mb-4">你的答卷已提交，成绩将在3个工作日内公布</p>
                <button
                    class="px-6 py-2 bg-blue-600 text-white rounded-lg text-base hover:bg-blue-700 transition-colors w-full"
                    @click="resetExamState()">
                    返回待考列表
                </button>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref } from 'vue'

// 页面状态：list（待考列表）、select（考试选择）、exam（考试答题）
const activeTab = ref('list')
// 当前选择的考试：mid（中期）、final（结课）
const currentExam = ref('')
// 已上传文件存储
const uploadedFiles = ref({})
// 答题内容存储
const answerContent = ref({
    midQ2: '',
    midQ3: '',
    finalQ1: '',
    finalQ2: ''
})
// 交卷确认弹窗状态
const showSubmitConfirm = ref(false)
// 交卷成功弹窗状态
const showSubmitSuccess = ref(false)

// 查看考试详情
const viewExamDetail = (examType) => {
    currentExam.value = examType
    activeTab.value = 'exam'
}

// 进入考试
const enterExam = (examType) => {
    currentExam.value = examType
    activeTab.value = 'exam'
}

// 处理文件上传
const handleFileUpload = (e, fileKey) => {
    const file = e.target.files[0]
    if (file) {
        // 简单校验文件大小（5MB）
        const maxSize = 5 * 1024 * 1024
        if (file.size > maxSize) {
            alert('文件大小超过5MB，请重新选择！')
            return
        }
        // 存储文件信息
        uploadedFiles.value[fileKey] = file
        // 清空input值，支持重新上传同文件名
        e.target.value = ''
    }
}

// 提交考试
const submitExam = () => {
    // 模拟提交逻辑（可对接后端接口）
    showSubmitConfirm.value = false
    // 模拟接口请求延迟
    setTimeout(() => {
        showSubmitSuccess.value = true
    }, 800)
}

// 重置考试状态（交卷成功后返回列表）
const resetExamState = () => {
    showSubmitSuccess.value = false
    activeTab.value = 'list'
    // 清空答题数据和上传文件
    uploadedFiles.value = {}
    answerContent.value = {
        midQ2: '',
        midQ3: '',
        finalQ1: '',
        finalQ2: ''
    }
}

// 定义文件输入引用
const fileInput1 = ref(null)
const fileInput2 = ref(null)
const fileInput3 = ref(null)
const fileInput4 = ref(null)
const fileInput5 = ref(null)
</script>

<style scoped>
.page-container {
    max-width: 1200px;
    margin: 0 auto;
}

/* 弹窗动画优化 */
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

/* 输入框聚焦样式优化 */
textarea:focus {
    border-color: #3b82f6 !important;
    box-shadow: 0 0 0 1px #3b82f6 !important;
}
</style>