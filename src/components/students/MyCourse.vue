<template>
    <div class="my-course max-w-7xl mx-auto px-4 py-6">
        <div class="flex justify-between items-center mb-6">
            <h4 class="font-medium text-gray-800 text-lg">我的课堂</h4>
            <select v-model="sortType" @change="sortCoursesManual"
                class="border border-gray-200 rounded px-3 py-1.5 text-base focus:outline-none focus:ring-1 focus:ring-blue-500">
                <option value="latest">最新排序</option>
                <option value="hottest">最热排序</option>
            </select>
        </div>

        <div class="relative">
            <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4 md:gap-6">
                <!-- 课程1：AI绘画（带路由跳转） -->
                <div v-show="sortedOrder[0] === 1"
                    class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100 cursor-pointer"
                    @click="$router.push({ name: 'AiPaintingDetail' })">
                    <div class="relative">
                        <img src="@/assets/images/course-cover1.png" alt="AI绘画实战进阶课程" class="w-full h-40 object-cover">
                        <span
                            class="absolute top-2 left-2 bg-green-50 text-green-600 text-sm px-2 py-1 rounded">进行中</span>
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-1">AI绘画实战进阶课程</h5>
                        <div class="flex items-center text-base text-gray-500 mb-2">
                            <span>李老师</span>
                            <span class="mx-2">•</span>
                            <span>120人学习</span>
                        </div>
                        <div class="flex justify-between items-center">
                            <div class="flex text-yellow-400">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1">0</span>
                            </div>
                            <span class="text-base text-gray-500">2025-10-01</span>
                        </div>
                    </div>
                </div>

                <!-- 课程2：数字媒体交互设计 -->
                <div v-show="sortedOrder[1] === 2"
                    class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100">
                    <div class="relative">
                        <img src="@/assets/images/course-cover2.png" alt="数字媒体交互设计" class="w-full h-40 object-cover">
                        <span
                            class="absolute top-2 left-2 bg-green-50 text-green-600 text-sm px-2 py-1 rounded">进行中</span>
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-1">数字媒体交互设计</h5>
                        <div class="flex items-center text-base text-gray-500 mb-2">
                            <span>李老师</span>
                            <span class="mx-2">•</span>
                            <span>95人学习</span>
                        </div>
                        <div class="flex justify-between items-center">
                            <div class="flex text-yellow-400">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1">0</span>
                            </div>
                            <span class="text-sm text-gray-500">2025-09-15</span>
                        </div>
                    </div>
                </div>

                <!-- 课程3：Unity游戏场景开发 -->
                <div v-show="sortedOrder[2] === 3"
                    class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100">
                    <div class="relative">
                        <img src="@/assets/images/course-cover3.png" alt="Unity游戏场景开发" class="w-full h-40 object-cover">
                        <span
                            class="absolute top-2 left-2 bg-green-50 text-green-600 text-xs px-2 py-1 rounded">进行中</span>
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-1">Unity游戏场景开发</h5>
                        <div class="flex items-center text-sm text-gray-500 mb-2">
                            <span>李老师</span>
                            <span class="mx-2">•</span>
                            <span>80人学习</span>
                        </div>
                        <div class="flex justify-between items-center">
                            <div class="flex text-yellow-400">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1">0</span>
                            </div>
                            <span class="text-sm text-gray-500">2025-08-20</span>
                        </div>
                    </div>
                </div>

                <!-- 课程4：数字媒体后期特效 -->
                <div v-show="sortedOrder[3] === 4"
                    class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100">
                    <div class="relative">
                        <img src="@/assets/images/course-cover4.png" alt="数字媒体后期特效" class="w-full h-40 object-cover">
                        <span
                            class="absolute top-2 left-2 bg-green-50 text-green-600 text-xs px-2 py-1 rounded">进行中</span>
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-1">数字媒体后期特效</h5>
                        <div class="flex items-center text-sm text-gray-500 mb-2">
                            <span>李老师</span>
                            <span class="mx-2">•</span>
                            <span>105人学习</span>
                        </div>
                        <div class="flex justify-between items-center">
                            <div class="flex text-yellow-400">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1">0</span>
                            </div>
                            <span class="text-sm text-gray-500">2025-07-10</span>
                        </div>
                    </div>
                </div>

                <!-- 课程5：3D建模与渲染 -->
                <div v-show="sortedOrder[4] === 5"
                    class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100">
                    <div class="relative">
                        <img src="@/assets/images/course-cover5.png" alt="3D建模与渲染" class="w-full h-40 object-cover">
                        <span
                            class="absolute top-2 left-2 bg-blue-50 text-blue-600 text-base px-2 py-1 rounded">已完成</span>
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-1">3D建模与渲染</h5>
                        <div class="flex items-center text-sm text-gray-500 mb-2">
                            <span>李老师</span>
                            <span class="mx-2">•</span>
                            <span>75人学习</span>
                        </div>
                        <div class="flex justify-between items-center">
                            <div class="flex text-yellow-400">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1">0</span>
                            </div>
                            <span class="text-sm text-gray-500">2025-06-05</span>
                        </div>
                    </div>
                </div>

                <!-- 最热排序占位卡片 -->
                <div v-show="sortedOrder[1] === 4"
                    class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100">
                    <div class="relative">
                        <img src="@/assets/images/course-cover4.png" alt="数字媒体后期特效" class="w-full h-40 object-cover">
                        <span
                            class="absolute top-2 left-2 bg-green-50 text-green-600 text-xs px-2 py-1 rounded">进行中</span>
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-1">数字媒体后期特效</h5>
                        <div class="flex items-center text-sm text-gray-500 mb-2">
                            <span>李老师</span>
                            <span class="mx-2">•</span>
                            <span>105人学习</span>
                        </div>
                        <div class="flex justify-between items-center">
                            <div class="flex text-yellow-400">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1">0</span>
                            </div>
                            <span class="text-xs text-gray-500">2025-07-10</span>
                        </div>
                    </div>
                </div>
                <div v-show="sortedOrder[2] === 2"
                    class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100">
                    <div class="relative">
                        <img src="@/assets/images/course-cover2.png" alt="数字媒体交互设计" class="w-full h-40 object-cover">
                        <span
                            class="absolute top-2 left-2 bg-green-50 text-green-600 text-xs px-2 py-1 rounded">进行中</span>
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-1">数字媒体交互设计</h5>
                        <div class="flex items-center text-sm text-gray-500 mb-2">
                            <span>李老师</span>
                            <span class="mx-2">•</span>
                            <span>95人学习</span>
                        </div>
                        <div class="flex justify-between items-center">
                            <div class="flex text-yellow-400">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1">0</span>
                            </div>
                            <span class="text-xs text-gray-500">2025-09-15</span>
                        </div>
                    </div>
                </div>
                <div v-show="sortedOrder[3] === 3"
                    class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100">
                    <div class="relative">
                        <img src="@/assets/images/course-cover3.png" alt="Unity游戏场景开发" class="w-full h-40 object-cover">
                        <span
                            class="absolute top-2 left-2 bg-green-50 text-green-600 text-xs px-2 py-1 rounded">进行中</span>
                    </div>
                    <div class="p-4">
                        <h5 class="font-medium text-gray-800 mb-1">Unity游戏场景开发</h5>
                        <div class="flex items-center text-sm text-gray-500 mb-2">
                            <span>李老师</span>
                            <span class="mx-2">•</span>
                            <span>80人学习</span>
                        </div>
                        <div class="flex justify-between items-center">
                            <div class="flex text-yellow-400">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1">0</span>
                            </div>
                            <span class="text-xs text-gray-500">2025-08-20</span>
                        </div>
                    </div>
                </div>
            </div>

            <!-- 左右切换按钮 -->
            <button
                class="absolute left-0 top-1/2 -translate-y-1/2 -translate-x-4 w-8 h-8 rounded-full bg-white/80 shadow flex items-center justify-center text-gray-500 hover:bg-white z-10">
                ◀
            </button>
            <button
                class="absolute right-0 top-1/2 -translate-y-1/2 translate-x-4 w-8 h-8 rounded-full bg-white/80 shadow flex items-center justify-center text-gray-500 hover:bg-white z-10">
                ▶
            </button>
        </div>
    </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router' // 可选：也可直接用$router

const router = useRouter() // 若需要在方法内跳转，可声明router变量

// 排序类型，默认最新
const sortType = ref('latest')
// 排序顺序控制
const sortedOrder = ref([1, 2, 3, 4, 5])

// 手动排序函数
const sortCoursesManual = () => {
    if (sortType.value === 'latest') {
        sortedOrder.value = [1, 2, 3, 4, 5]
    } else if (sortType.value === 'hottest') {
        sortedOrder.value = [1, 4, 2, 3, 5]
    }
}

// 初始化执行排序
sortCoursesManual()
</script>

<style scoped>
.course-card {
    transition: transform 0.2s ease;
}

.course-card:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

/* 小屏图片高度修正 */
@media (max-width: 640px) {
    .course-card img {
        height: 120px;
    }
}
</style>