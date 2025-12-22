<template>
    <div class="my-collect">
        <div class="flex gap-3 mb-4 text-base">
            <span @click="switchCollectBranch('all')"
                :class="activeCollectBranch === 'all' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">全部收藏</span>
            <span @click="switchCollectBranch('course')"
                :class="activeCollectBranch === 'course' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">课程</span>
            <span @click="switchCollectBranch('resource')"
                :class="activeCollectBranch === 'resource' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">资源</span>
            <span @click="switchCollectBranch('work')"
                :class="activeCollectBranch === 'work' ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer' : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">作品</span>
        </div>
        <div class="space-y-4">
            <!-- 全部收藏 -->
            <div v-if="activeCollectBranch === 'all'">
                <!-- 课程：仅第一个可点击（弹窗已删除，点击无跳转） -->
                <div v-for="(item, index) in collectCourseList" :key="item.id"
                    class="p-3 border border-gray-100 rounded flex justify-between items-center hover:shadow-sm transition-shadow mb-3"
                    :class="index === 0 ? 'cursor-pointer' : ''" @click="index === 0 ? openCourseDetail(item) : ''">
                    <div class="flex items-center gap-3">
                        <div class="w-16 h-16 rounded overflow-hidden">
                            <img :src="item.cover" alt="课程封面" class="w-full h-full object-cover">
                        </div>
                        <div>
                            <p class="text-gray-800 text-base font-medium">{{ item.name }}</p>
                            <p class="text-gray-500 text-base">{{ item.teacher }} • {{ item.studentCount }}人学习</p>
                            <p class="text-gray-500 text-base">收藏于 {{ item.collectTime }}</p>
                        </div>
                    </div>
                    <button @click.stop="cancelCollect('course', item.id)"
                        class="text-red-500 text-base hover:text-red-600 transition-colors">取消收藏</button>
                </div>

                <!-- 作品：仅第一个可点击（弹窗已删除，点击无跳转） -->
                <div v-for="(item, index) in collectWorkList" :key="item.id"
                    class="p-3 border border-gray-100 rounded flex justify-between items-center hover:shadow-sm transition-shadow"
                    :class="index === 0 ? 'cursor-pointer' : ''" @click="index === 0 ? openWorkDetail(item) : ''">
                    <div class="flex items-center gap-3">
                        <div class="w-16 h-16 rounded overflow-hidden">
                            <img :src="item.cover" alt="作品封面" class="w-full h-full object-cover">
                        </div>
                        <div>
                            <p class="text-gray-800 text-base font-medium">{{ item.title }}</p>
                            <p class="text-gray-500 text-base">{{ item.tags.join(' • ') }}</p>
                            <p class="text-gray-500 text-base">收藏于 {{ item.collectTime }}</p>
                        </div>
                    </div>
                    <button @click.stop="cancelCollect('work', item.id)"
                        class="text-red-500 text-base hover:text-red-600 transition-colors">取消收藏</button>
                </div>

                <div v-if="collectCourseList.length === 0 && collectWorkList.length === 0"
                    class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">暂无收藏内容</div>
            </div>

            <!-- 课程标签页 -->
            <div v-if="activeCollectBranch === 'course'">
                <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4">
                    <div v-for="(item, index) in collectCourseList" :key="item.id"
                        class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100 hover:shadow-md transition-shadow"
                        :class="index === 0 ? 'cursor-pointer' : ''" @click="index === 0 ? openCourseDetail(item) : ''">
                        <div class="relative">
                            <img :src="item.cover" alt="课程封面" class="w-full h-40 object-cover">
                            <span class="absolute top-2 left-2 text-base px-2 py-1 rounded"
                                :class="item.status === '进行中' ? 'bg-green-50 text-green-600' : 'bg-blue-50 text-blue-600'">{{
                                    item.status }}</span>
                        </div>
                        <div class="p-4">
                            <h5 class="font-medium text-gray-800 mb-1">{{ item.name }}</h5>
                            <div class="flex items-center text-base text-gray-500 mb-2">
                                <span>{{ item.teacher }}</span>
                                <span class="mx-2">•</span>
                                <span>{{ item.studentCount }}人学习</span>
                            </div>
                            <div class="flex justify-between items-center">
                                <div class="flex text-yellow-400">
                                    <span>★★★★★</span>
                                    <span class="text-gray-400 ml-1">{{ item.score }}</span>
                                </div>
                                <div class="flex items-center gap-2">
                                    <span class="text-base text-gray-500">{{ item.date }}</span>
                                    <button @click.stop="cancelCollect('course', item.id)"
                                        class="text-red-500 text-base hover:text-red-600 transition-colors">取消收藏</button>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div v-if="collectCourseList.length === 0"
                    class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">暂无收藏的课程</div>
            </div>

            <!-- 资源标签页 -->
            <div v-if="activeCollectBranch === 'resource'"
                class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">暂无收藏的资源</div>

            <!-- 作品标签页 -->
            <div v-if="activeCollectBranch === 'work'">
                <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-5">
                    <div v-for="(item, index) in collectWorkList" :key="item.id"
                        class="course-card bg-white rounded-lg overflow-hidden shadow-sm border border-gray-100 hover:shadow-md transition-shadow"
                        :class="index === 0 ? 'cursor-pointer' : ''" @click="index === 0 ? openWorkDetail(item) : ''">
                        <div class="relative h-48">
                            <img :src="item.cover" alt="作品封面" class="w-full h-full object-cover">
                        </div>
                        <div class="p-4">
                            <h5 class="font-medium text-gray-800 mb-2 line-clamp-1">{{ item.title }}</h5>
                            <div class="flex flex-wrap gap-1 mb-3">
                                <span v-for="tag in item.tags" :key="tag"
                                    class="px-2 py-0.5 bg-blue-100 text-blue-600 text-base rounded">{{ tag }}</span>
                            </div>
                            <div class="flex justify-between items-center">
                                <div class="text-base text-gray-500 flex-1">发布于 {{ item.time }}</div>
                                <button @click.stop="cancelCollect('work', item.id)"
                                    class="text-red-500 text-base hover:text-red-600 transition-colors whitespace-nowrap ml-2">取消收藏</button>
                            </div>
                        </div>
                    </div>
                </div>
                <div v-if="collectWorkList.length === 0"
                    class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">暂无收藏的作品</div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref } from 'vue'

// 课程收藏数据（你的“数字媒体交互设计”课程）
const collectCourseList = ref([
    {
        id: 2,
        cover: new URL('../../assets/images/course-cover2.png', import.meta.url).href,
        name: "数字媒体交互设计",
        teacher: "李老师",
        studentCount: 95,
        status: "进行中",
        date: "2025-09-15",
        score: 0,
        collectTime: "2025-09-16"
    },
    {
        id: 5,
        cover: new URL('../../assets/images/course-cover5.png', import.meta.url).href,
        name: "3D建模与渲染",
        teacher: "李老师",
        studentCount: 75,
        status: "已完成",
        date: "2025-06-05",
        score: 0,
        collectTime: "2025-06-06"
    }
])

// 作品收藏数据
const collectWorkList = ref([
    {
        id: 1,
        cover: "https://picsum.photos/400/300?random=1",
        title: "赛博朋克风格插画",
        tags: ["AI绘画", "插画"],
        time: "2025-12-01",
        collectTime: "2025-12-02"
    },
    {
        id: 2,
        cover: "https://picsum.photos/400/300?random=2",
        title: "卡通角色3D建模",
        tags: ["3D建模", "卡通"],
        time: "2025-11-28",
        collectTime: "2025-11-29"
    }
])

const activeCollectBranch = ref('course')
const switchCollectBranch = (branch) => {
    activeCollectBranch.value = branch
}

// 取消收藏
const cancelCollect = (type, id) => {
    if (type === 'course') {
        collectCourseList.value = collectCourseList.value.filter(item => item.id !== id)
    } else if (type === 'work') {
        collectWorkList.value = collectWorkList.value.filter(item => item.id !== id)
    }
}

// 保留空方法（避免点击报错，若不需要可直接删除）
const openCourseDetail = (item) => {
    // 可在此补充后续跳转逻辑，当前为空
}
const openWorkDetail = (item) => {
    // 可在此补充后续跳转逻辑，当前为空
}
</script>

<script>
export default {
    components: {
        // 弹窗组件已删除
    }
}
</script>

<style scoped>
.course-card {
    transition: transform 0.2s ease;
}

.course-card:hover {
    transform: translateY(-2px);
}

.line-clamp-1 {
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
}

.whitespace-nowrap {
    white-space: nowrap;
}
</style>