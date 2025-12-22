<template>
    <div class="my-publish">
        <div class="flex justify-between items-center mb-4">
            <h4 class="font-medium text-gray-800">我的发布</h4>
            <!-- 排序下拉 -->
            <select v-model="sortBy" @change="handleSortChange"
                class="border border-gray-200 rounded px-2 py-1 text-base">
                <option value="latest">最新排序</option>
                <option value="hottest">最热排序</option>
            </select>
        </div>

        <!-- 发布分类标签 -->
        <div class="flex flex-wrap gap-3 mb-4 text-base">
            <span v-for="category in categories" :key="category.value" @click="activeCategory = category.value" :class="activeCategory === category.value
                ? 'px-2 py-1 bg-blue-100 text-blue-600 rounded cursor-pointer'
                : 'px-2 py-1 text-gray-500 hover:bg-gray-100 rounded cursor-pointer'">
                {{ category.label }}
            </span>
        </div>

        <!-- 发布内容列表 -->
        <div v-if="paginatedPublishList.length > 0" class="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-4">
            <div v-for="item in paginatedPublishList" :key="item.id" @click="handleWorkClick(item.id)"
                class="border border-gray-100 rounded overflow-hidden hover:shadow-sm transition-shadow cursor-pointer">
                <!-- 作品缩略图 -->
                <div class="aspect-video bg-gray-100 relative overflow-hidden">
                    <div v-if="!item.isLoaded" class="w-full h-full flex items-center justify-center">
                        <!-- 加载动画 -->
                        <div class="w-8 h-8 border-4 border-gray-300 border-t-blue-500 rounded-full animate-spin"></div>
                    </div>
                    <img :src="item.thumbnail" :alt="item.title" class="w-full h-full object-cover"
                        @load="item.isLoaded = true" v-show="item.isLoaded">
                    <span class="absolute top-2 right-2 bg-black/50 text-white text-sm px-1 rounded">
                        {{ getCategoryLabel(item.category) }}
                    </span>
                </div>

                <!-- 作品信息 -->
                <div class="p-3">
                    <h5 class="text-base font-medium text-gray-800 mb-1 line-clamp-1">{{ item.title }}</h5>
                    <p class="text-sm text-gray-500 mb-2 line-clamp-2">{{ item.description }}</p>

                    <!-- 统计信息 -->
                    <div class="flex justify-between items-center text-sm text-gray-500">
                        <span class="flex items-center gap-1">
                            <span>👁️</span>
                            {{ item.views }}
                        </span>
                        <span class="flex items-center gap-1">
                            <span>❤️</span>
                            {{ item.likes }}
                        </span>
                        <span class="flex items-center gap-1">
                            <span>💬</span>
                            {{ item.comments }}
                        </span>
                        <span>{{ formatDate(item.createTime) }}</span>
                    </div>
                </div>
            </div>
        </div>

        <!-- 空状态 -->
        <div v-else class="text-gray-500 text-center py-8 border border-dashed border-gray-200 rounded">
            暂无发布内容
        </div>

        <!-- 分页 -->
        <div v-if="filteredPublishList.length > 0" class="flex justify-center mt-6">
            <div class="flex gap-2">
                <button @click="currentPage--" :disabled="currentPage === 1"
                    class="px-3 py-1 border border-gray-200 rounded hover:bg-gray-50 disabled:opacity-50">
                    上一页
                </button>
                <span class="px-3 py-1 flex items-center">
                    {{ currentPage }} / {{ totalPages }}
                </span>
                <button @click="currentPage++" :disabled="currentPage === totalPages"
                    class="px-3 py-1 border border-gray-200 rounded hover:bg-gray-50 disabled:opacity-50">
                    下一页
                </button>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';

// Props
const props = defineProps({
    // 是否显示TA的发布（如果为true，则显示他人的发布）
    isOthers: {
        type: Boolean,
        default: false
    },
    // 用户ID（当isOthers为true时使用）
    userId: {
        type: String,
        default: ''
    }
});

// 状态
const activeCategory = ref('all');
const sortBy = ref('latest');
const currentPage = ref(1);
const pageSize = ref(12);
const router = useRouter();

// 分类列表
const categories = [
    { label: '作品(全部)', value: 'all' },
    { label: '图片', value: 'image' },
    { label: '视频', value: 'video' },
    { label: '音乐', value: 'music' },
    { label: '3D', value: '3d' },
    { label: '模型', value: 'model' },
    { label: '工作流', value: 'workflow' },
    { label: '笔记', value: 'note' }
];

// 模拟发布数据
const publishList = ref([
    {
        id: 1,
        title: '美丽的风景图片',
        description: '这是一张使用AI生成的美丽风景图片',
        thumbnail: 'https://picsum.photos/400/200?random=1',
        category: 'image',
        views: 1234,
        likes: 89,
        comments: 12,
        createTime: new Date('2024-01-15'),
        isLoaded: false
    },
    {
        id: 2,
        title: '创意视频作品',
        description: 'AI生成的创意视频，展示未来城市的景象',
        thumbnail: 'https://picsum.photos/400/200?random=2',
        category: 'video',
        views: 5678,
        likes: 234,
        comments: 45,
        createTime: new Date('2024-01-14'),
        isLoaded: false
    },
    {
        id: 3,
        title: '轻松背景音乐',
        description: 'AI创作的轻松背景音乐，适合工作学习时播放',
        thumbnail: 'https://picsum.photos/400/200?random=3',
        category: 'music',
        views: 3456,
        likes: 156,
        comments: 23,
        createTime: new Date('2024-01-13'),
        isLoaded: false
    },
    {
        id: 4,
        title: '3D模型展示',
        description: 'AI生成的3D模型，精细的细节展示',
        thumbnail: 'https://picsum.photos/400/200?random=4',
        category: '3d',
        views: 7890,
        likes: 345,
        comments: 67,
        createTime: new Date('2024-01-12'),
        isLoaded: false
    },
    {
        id: 5,
        title: '人物肖像模型',
        description: '高精度的AI人物肖像模型',
        thumbnail: 'https://picsum.photos/400/200?random=5',
        category: 'model',
        views: 2345,
        likes: 123,
        comments: 34,
        createTime: new Date('2024-01-11'),
        isLoaded: false
    },
    {
        id: 6,
        title: 'AI绘画工作流',
        description: '详细的AI绘画工作流，从构思到完成',
        thumbnail: 'https://picsum.photos/400/200?random=6',
        category: 'workflow',
        views: 4567,
        likes: 201,
        comments: 56,
        createTime: new Date('2024-01-10'),
        isLoaded: false
    },
    {
        id: 7,
        title: 'AI学习笔记',
        description: '学习AI技术的笔记，包含基础概念和实践经验',
        thumbnail: 'https://picsum.photos/400/200?random=7',
        category: 'note',
        views: 6789,
        likes: 312,
        comments: 78,
        createTime: new Date('2024-01-09'),
        isLoaded: false
    },
    {
        id: 8,
        title: '抽象艺术图片',
        description: 'AI生成的抽象艺术图片，充满创意',
        thumbnail: 'https://picsum.photos/400/200?random=8',
        category: 'image',
        views: 1357,
        likes: 98,
        comments: 14,
        createTime: new Date('2024-01-08'),
        isLoaded: false
    }
]);

// 计算总页数
const totalPages = computed(() => {
    return Math.ceil(filteredPublishList.value.length / pageSize.value);
});

// 过滤后的发布列表
const filteredPublishList = computed(() => {
    let filtered = publishList.value;

    // 按分类过滤
    if (activeCategory.value !== 'all') {
        filtered = filtered.filter(item => item.category === activeCategory.value);
    }

    // 按排序方式排序
    if (sortBy.value === 'latest') {
        filtered.sort((a, b) => new Date(b.createTime) - new Date(a.createTime));
    } else if (sortBy.value === 'hottest') {
        filtered.sort((a, b) => b.likes - a.likes);
    }

    return filtered;
});

// 分页后的发布列表
const paginatedPublishList = computed(() => {
    const start = (currentPage.value - 1) * pageSize.value;
    const end = start + pageSize.value;
    return filteredPublishList.value.slice(start, end);
});

// 处理排序变化
const handleSortChange = () => {
    currentPage.value = 1; // 排序变化时重置到第一页
};

// 处理作品点击
const handleWorkClick = (id) => {
    // 跳转到作品详情页面
    router.push(`/works/${id}`);
};

// 格式化日期
const formatDate = (date) => {
    if (!(date instanceof Date)) {
        date = new Date(date);
    }
    return date.toLocaleDateString('zh-CN');
};

// 获取分类标签
const getCategoryLabel = (categoryValue) => {
    const category = categories.find(c => c.value === categoryValue);
    return category ? category.label : categoryValue;
};

// 组件挂载时获取数据
onMounted(() => {
    // 这里可以添加真实的API调用，获取发布数据
    // 如果是TA的发布，需要传递userId参数
    if (props.isOthers && props.userId) {
        // 获取他人的发布数据
        console.log('获取用户', props.userId, '的发布数据');
    } else {
        // 获取当前用户的发布数据
        console.log('获取当前用户的发布数据');
    }
});
</script>

<style scoped>
.my-publish {
    width: 100%;
}
</style>