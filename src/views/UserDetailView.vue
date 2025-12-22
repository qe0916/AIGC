<template>
    <div class="flex flex-col min-h-screen">
        <Navbar />
        <!-- 为内容添加与导航栏等高的顶部间距，避免被导航栏遮挡 -->
        <div class="pt-16">
            <div class="container mx-auto px-4 py-8">
                <!-- 用户信息头部 -->
                <div class="bg-gradient-to-r from-blue-400 to-purple-500 rounded-lg shadow-md overflow-hidden mb-8">
                    <!-- 用户信息 -->
                    <div class="px-6 py-16">
                        <div class="flex flex-col md:flex-row items-center">
                            <!-- 头像 -->
                            <div
                                class="w-24 h-24 rounded-full bg-white border-4 border-white shadow-md overflow-hidden mb-4 md:mb-0 md:mr-8">
                                <img v-if="user.avatar" :src="user.avatar" :alt="user.name"
                                    class="w-full h-full object-cover">
                                <div v-else
                                    class="w-full h-full bg-gray-200 flex items-center justify-center text-gray-500">
                                    {{ user.icon }}
                                </div>
                            </div>

                            <!-- 基本信息 -->
                            <div class="flex-1 text-center md:text-left">
                                <h1 class="text-2xl font-bold text-white mb-2">{{ user.name }}</h1>
                                <p class="text-white/90 mb-4">{{ user.bio }}</p>

                                <!-- 统计信息 -->
                                <div class="flex justify-center md:justify-start gap-8 mb-4">
                                    <div class="text-center">
                                        <p class="text-base text-white/80">作品</p>
                                        <p class="text-base font-medium text-white">{{ user.worksCount }}</p>
                                    </div>
                                    <div class="text-center">
                                        <p class="text-base text-white/80">关注</p>
                                        <p class="text-base font-medium text-white">{{ user.followingCount }}</p>
                                    </div>
                                    <div class="text-center">
                                        <p class="text-base text-white/80">粉丝</p>
                                        <p class="text-base font-medium text-white">{{ user.followersCount }}</p>
                                    </div>
                                </div>

                                <!-- 操作按钮 -->
                                <button @click="toggleFollow"
                                    :class="user.isFollowing ? 'bg-white/20 text-white hover:bg-white/30' : 'bg-white text-purple-600 hover:bg-gray-100'"
                                    class="px-6 py-2 rounded-full text-base font-medium transition-colors">
                                    {{ user.isFollowing ? '已关注' : '关注' }}
                                </button>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- 用户作品展示 -->
                <div class="bg-white rounded-lg shadow-md overflow-hidden">
                    <!-- 作品标题 -->
                    <div class="border-b px-6 py-4">
                        <h2 class="text-xl font-bold text-gray-800">{{ user.name }}的作品</h2>
                    </div>

                    <!-- 作品列表 -->
                    <div v-if="user.works.length === 0" class="px-6 py-12 text-center text-gray-500">
                        该用户暂无作品
                    </div>

                    <div v-else class="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-4 p-4">
                        <div v-for="work in user.works" :key="work.id"
                            class="border border-gray-100 rounded-lg overflow-hidden hover:shadow-md transition-shadow cursor-pointer"
                            @click="router.push(`/works/${work.id}`)">
                            <div class="aspect-video bg-gray-100">
                                <img v-if="work.thumbnail" :src="work.thumbnail" :alt="work.title"
                                    class="w-full h-full object-cover">
                                <div v-else class="w-full h-full flex items-center justify-center text-gray-500">
                                    暂无预览图
                                </div>
                            </div>
                            <div class="p-3">
                                <h3 class="text-base font-medium text-gray-800 line-clamp-1">{{ work.title }}</h3>
                                <div class="flex justify-between items-center mt-2 text-sm text-gray-500">
                                    <span class="flex items-center gap-1"><span>❤️</span>{{ work.likes }}</span>
                                    <span class="flex items-center gap-1"><span>💬</span>{{ work.comments }}</span>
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
import { useRoute, useRouter } from 'vue-router';
import Navbar from '@/components/layout/Navbar.vue';

// 路由和参数
const route = useRoute();
const router = useRouter();
const userId = route.params.id;

// 用户数据
const user = ref({
    id: '',
    name: '',
    avatar: '',
    icon: '👤',
    bio: '',
    worksCount: 0,
    followingCount: 0,
    followersCount: 0,
    isFollowing: false,
    works: []
});

// 模拟用户数据
const mockUsers = {
    '1001': {
        id: '1001',
        name: 'AI爱好者',
        avatar: '',
        icon: '👤',
        bio: '热爱人工智能和创意设计，分享AI生成的各种作品',
        worksCount: 3,
        followingCount: 120,
        followersCount: 250,
        isFollowing: false,
        works: [
            {
                id: '6',
                title: 'AI生成的抽象艺术',
                thumbnail: 'https://images.unsplash.com/photo-1677442136946-5a25d4c0a5fa?q=80&w=600&auto=format&fit=crop',
                likes: 15,
                comments: 5
            },
            {
                id: '7',
                title: '未来城市概念图',
                thumbnail: 'https://images.unsplash.com/photo-1620712943547-bba4b7611de7?q=80&w=600&auto=format&fit=crop',
                likes: 23,
                comments: 8
            },
            {
                id: '8',
                title: '科幻角色设计',
                thumbnail: 'https://images.unsplash.com/photo-1589118949245-7d38baf380d6?q=80&w=600&auto=format&fit=crop',
                likes: 18,
                comments: 6
            }
        ]
    },
    '1002': {
        id: '1002',
        name: '创意达人',
        avatar: '',
        icon: '🎨',
        bio: '创意无限，分享各种设计作品和灵感',
        worksCount: 5,
        followingCount: 180,
        followersCount: 320,
        isFollowing: true,
        works: [
            {
                id: '9',
                title: '创意海报设计',
                thumbnail: 'https://images.unsplash.com/photo-1633356122102-3fe601e05bd2?q=80&w=600&auto=format&fit=crop',
                likes: 28,
                comments: 12
            },
            {
                id: '10',
                title: '简约标志设计',
                thumbnail: 'https://images.unsplash.com/photo-1605774472126-e232843d9027?q=80&w=600&auto=format&fit=crop',
                likes: 35,
                comments: 15
            }
        ]
    }
};

// 加载用户数据
const loadUserData = () => {
    // 模拟API请求
    setTimeout(() => {
        // 如果有用户ID对应的数据则使用，否则使用默认数据
        if (mockUsers[userId]) {
            user.value = { ...mockUsers[userId] };
        } else {
            // 默认用户数据
            user.value = {
                id: userId,
                name: '未知用户',
                avatar: '',
                icon: '👤',
                bio: '该用户尚未完善个人信息',
                worksCount: 0,
                followingCount: 0,
                followersCount: 0,
                isFollowing: false,
                works: []
            };
        }
    }, 500);
};

// 关注/取消关注
const toggleFollow = () => {
    user.value.isFollowing = !user.value.isFollowing;
    if (user.value.isFollowing) {
        user.value.followersCount++;
    } else {
        user.value.followersCount--;
    }
};

// 组件挂载
onMounted(() => {
    loadUserData();
});
</script>

<style scoped>
.user-detail {
    min-height: calc(100vh - 64px);
    background-color: #f9fafb;
}
</style>