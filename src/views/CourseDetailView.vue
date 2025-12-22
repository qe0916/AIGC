<template>
    <div class="flex flex-col min-h-screen">
        <Navbar />
        <div class="course-detail pt-16">
            <div class="container mx-auto px-4 py-8">
                <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
                    <!-- 课程主要信息 -->
                    <div class="md:col-span-2">
                        <!-- 课程封面 -->
                        <div class="bg-white rounded-lg shadow-md overflow-hidden mb-6">
                            <div class="aspect-video bg-gray-100">
                                <img v-if="course.cover" :src="course.cover" :alt="course.title"
                                    class="w-full h-full object-cover">
                                <div v-else
                                    class="w-full h-full bg-gradient-to-br from-orange-400 to-red-500 flex items-center justify-center text-white text-3xl">
                                    {{ course.icon }}
                                </div>
                            </div>
                        </div>

                        <!-- 课程基本信息 -->
                        <div class="bg-white rounded-lg shadow-md overflow-hidden mb-6">
                            <div class="p-6">
                                <h1 class="text-2xl font-bold text-gray-800 mb-3">{{ course.title }}</h1>
                                <div class="flex flex-wrap gap-3 mb-4">
                                    <span
                                        class="px-3 py-1 bg-blue-100 text-blue-700 rounded-full text-xs font-medium">{{
                                            course.category }}</span>
                                    <span
                                        class="px-3 py-1 bg-green-100 text-green-700 rounded-full text-xs font-medium">{{
                                            course.level }}</span>
                                    <span
                                        class="px-3 py-1 bg-purple-100 text-purple-700 rounded-full text-xs font-medium">{{
                                            course.format }}</span>
                                </div>
                                <div class="flex items-center gap-4 mb-4">
                                    <div class="flex items-center gap-2">
                                        <span class="text-yellow-400">⭐</span>
                                        <span class="text-gray-700 font-medium">{{ course.rating }}</span>
                                        <span class="text-gray-500 text-sm">({{ course.reviews }}条评价)</span>
                                    </div>
                                    <div class="text-gray-600 text-sm">
                                        <span class="font-medium">{{ course.students }}</span> 人正在学习
                                    </div>
                                </div>
                                <p class="text-gray-600 mb-4">{{ course.description }}</p>
                            </div>
                        </div>

                        <!-- 课程大纲 -->
                        <div class="bg-white rounded-lg shadow-md overflow-hidden mb-6">
                            <div class="border-b px-6 py-4">
                                <h2 class="text-xl font-bold text-gray-800">课程大纲</h2>
                            </div>
                            <div class="p-6">
                                <div v-for="(section, index) in course.syllabus" :key="index" class="mb-6">
                                    <h3 class="text-lg font-medium text-gray-800 mb-3 flex items-center gap-2">
                                        <span class="text-blue-500">{{ section.icon }}</span>
                                        {{ section.title }}
                                    </h3>
                                    <ul class="space-y-2">
                                        <li v-for="(lesson, lessonIndex) in section.lessons" :key="lessonIndex"
                                            class="flex items-start gap-2">
                                            <span class="text-gray-400 mt-1">•</span>
                                            <span class="text-sm text-gray-600">{{ lesson }}</span>
                                        </li>
                                    </ul>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- 课程侧边栏 -->
                    <div class="md:col-span-1">
                        <!-- 课程价格和购买信息 -->
                        <div class="bg-white rounded-lg shadow-md overflow-hidden mb-6">
                            <div class="p-6">
                                <div class="flex items-baseline gap-2 mb-4">
                                    <span class="text-3xl font-bold text-gray-800">¥{{ course.price }}</span>
                                    <span v-if="course.originalPrice" class="text-sm text-gray-500 line-through">¥{{
                                        course.originalPrice }}</span>
                                </div>
                                <button @click="enrollCourse"
                                    class="w-full bg-blue-500 hover:bg-blue-600 text-white text-base py-3 px-4 rounded-lg transition-colors font-medium mb-3"
                                    :disabled="course.enrolled">
                                    {{ course.enrolled ? '已报名' : '立即报名' }}
                                </button>
                                <button @click="addToWishlist"
                                    class="w-full bg-gray-100 hover:bg-gray-200 text-gray-800 text-base py-3 px-4 rounded-lg transition-colors font-medium flex items-center justify-center gap-2"
                                    :class="course.inWishlist ? 'text-red-500 bg-red-50' : ''">
                                    <span>{{ course.inWishlist ? '❤️' : '🤍' }}</span>
                                    {{ course.inWishlist ? '已收藏' : '收藏课程' }}
                                </button>
                            </div>
                        </div>

                        <!-- 课程信息卡片 -->
                        <div class="bg-white rounded-lg shadow-md overflow-hidden mb-6">
                            <div class="border-b px-6 py-4">
                                <h3 class="text-lg font-bold text-gray-800">课程信息</h3>
                            </div>
                            <div class="p-6 space-y-4">
                                <div class="flex items-center justify-between">
                                    <span class="text-gray-600">课程时长</span>
                                    <span class="font-medium text-gray-800">{{ course.duration }}</span>
                                </div>
                                <div class="flex items-center justify-between">
                                    <span class="text-gray-600">课程难度</span>
                                    <span class="font-medium text-gray-800">{{ course.level }}</span>
                                </div>
                                <div class="flex items-center justify-between">
                                    <span class="text-gray-600">学习人数</span>
                                    <span class="font-medium text-gray-800">{{ course.students }}</span>
                                </div>
                                <div class="flex items-center justify-between">
                                    <span class="text-gray-600">发布日期</span>
                                    <span class="font-medium text-gray-800">{{ course.releaseDate }}</span>
                                </div>
                                <div class="flex items-center justify-between">
                                    <span class="text-gray-600">更新日期</span>
                                    <span class="font-medium text-gray-800">{{ course.updateDate }}</span>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import Navbar from '@/components/layout/Navbar.vue';

// 路由和参数
const route = useRoute();
const courseId = route.params.id;

// 课程数据
const course = ref({
    id: '',
    title: '',
    cover: '',
    icon: '📚',
    description: '',
    category: '',
    level: '',
    format: '',
    rating: 0,
    reviews: 0,
    students: 0,
    price: 0,
    originalPrice: 0,
    duration: '',
    releaseDate: '',
    updateDate: '',
    enrolled: false,
    inWishlist: false,
    syllabus: []
});

// 模拟课程数据
const mockCourses = {
    '1': {
        id: '1',
        title: 'AI绘画入门',
        cover: '',
        icon: '🎨',
        description: '本课程将带你从零开始学习AI绘画，掌握主流AI绘画工具的使用方法，了解AI绘画的基本原理和创作技巧。通过大量实例练习，让你能够独立创作高质量的AI绘画作品。',
        category: 'AI艺术',
        level: '入门',
        format: '线上课程',
        rating: 4.8,
        reviews: 125,
        students: 3200,
        price: 99,
        originalPrice: 199,
        duration: '8小时',
        releaseDate: '2024-01-15',
        updateDate: '2024-12-01',
        enrolled: true,
        inWishlist: true,
        syllabus: [
            {
                icon: '📖',
                title: '课程介绍与AI绘画基础',
                lessons: [
                    '什么是AI绘画',
                    '主流AI绘画工具介绍',
                    'AI绘画的基本原理',
                    '如何获取和安装AI绘画软件'
                ]
            },
            {
                icon: '🎯',
                title: 'AI绘画入门实战',
                lessons: [
                    '如何编写有效的提示词',
                    '调整参数获取更好的结果',
                    '风格迁移与融合',
                    '实例练习：创作一幅简单的风景画'
                ]
            },
            {
                icon: '🚀',
                title: 'AI绘画进阶技巧',
                lessons: [
                    '高级提示词编写技巧',
                    '图像生成与编辑',
                    '批量生成与管理',
                    '实例练习：创作一幅复杂的人物画'
                ]
            }
        ]
    },
    '2': {
        id: '2',
        title: '深度学习基础',
        cover: '',
        icon: '🤖',
        description: '系统学习深度学习的基本概念、数学原理和实践应用。',
        category: 'AI技术',
        level: '中级',
        format: '线上课程',
        rating: 4.7,
        reviews: 98,
        students: 2500,
        price: 199,
        originalPrice: 399,
        duration: '12小时',
        releaseDate: '2024-03-20',
        updateDate: '2024-11-15',
        enrolled: false,
        inWishlist: false,
        syllabus: [
            {
                icon: '📊',
                title: '深度学习数学基础',
                lessons: ['线性代数', '微积分', '概率与统计', '优化算法']
            },
            {
                icon: '🧠',
                title: '神经网络基础',
                lessons: ['感知机', '多层神经网络', '激活函数', '反向传播算法']
            }
        ]
    }
};

// 加载课程数据
const loadCourseData = () => {
    // 模拟API请求
    setTimeout(() => {
        // 如果有课程ID对应的数据则使用，否则使用默认数据
        if (mockCourses[courseId]) {
            course.value = { ...mockCourses[courseId] };
        } else {
            // 默认课程数据
            course.value = {
                id: courseId,
                title: '未知课程',
                cover: '',
                icon: '📚',
                description: '该课程不存在或已被删除',
                category: '其他',
                level: '入门',
                format: '线上课程',
                rating: 0,
                reviews: 0,
                students: 0,
                price: 0,
                duration: '0小时',
                releaseDate: '',
                updateDate: '',
                enrolled: false,
                inWishlist: false,
                syllabus: []
            };
        }
    }, 500);
};

// 报名课程
const enrollCourse = () => {
    course.value.enrolled = true;
    alert('报名成功！');
};

// 收藏课程
const addToWishlist = () => {
    course.value.inWishlist = !course.value.inWishlist;
};

// 组件挂载
onMounted(() => {
    loadCourseData();
});
</script>

<style scoped>
.course-detail {
    min-height: calc(100vh - 64px);
    background-color: #f9fafb;
}
</style>