<template>
    <div class="flex flex-col min-h-screen">
        <Navbar />
        <!-- 为内容添加与导航栏等高的顶部间距，避免被导航栏遮挡 -->
        <div class="pt-16">
            <div class="container mx-auto px-4 py-8">
                <!-- 页面标题 -->
                <div class="flex justify-between items-center mb-8">
                    <h1 class="text-2xl font-bold text-gray-800">消息中心</h1>
                    <button @click="markAllAsRead"
                        class="bg-blue-500 hover:bg-blue-600 text-white text-sm py-2 px-4 rounded transition-colors"
                        :disabled="allRead">
                        全部标记为已读
                    </button>
                </div>

                <!-- 筛选选项 -->
                <div class="flex flex-wrap gap-3 mb-6">
                    <button @click="setFilter('all')"
                        :class="activeFilter === 'all' ? 'bg-blue-500 text-white' : 'bg-gray-100 text-gray-700'"
                        class="px-4 py-2 rounded-full text-sm font-medium transition-colors">
                        全部消息
                    </button>
                    <button @click="setFilter('unread')"
                        :class="activeFilter === 'unread' ? 'bg-blue-500 text-white' : 'bg-gray-100 text-gray-700'"
                        class="px-4 py-2 rounded-full text-sm font-medium transition-colors">
                        未读消息 <span v-if="unreadCount > 0"
                            class="ml-1 bg-red-500 text-white text-xs px-2 py-0.5 rounded-full">{{ unreadCount }}</span>
                    </button>
                    <button @click="setFilter('follow')"
                        :class="activeFilter === 'follow' ? 'bg-blue-500 text-white' : 'bg-gray-100 text-gray-700'"
                        class="px-4 py-2 rounded-full text-sm font-medium transition-colors">
                        关注通知
                    </button>
                    <button @click="setFilter('like')"
                        :class="activeFilter === 'like' ? 'bg-blue-500 text-white' : 'bg-gray-100 text-gray-700'"
                        class="px-4 py-2 rounded-full text-sm font-medium transition-colors">
                        点赞通知
                    </button>
                    <button @click="setFilter('comment')"
                        :class="activeFilter === 'comment' ? 'bg-blue-500 text-white' : 'bg-gray-100 text-gray-700'"
                        class="px-4 py-2 rounded-full text-sm font-medium transition-colors">
                        评论通知
                    </button>
                    <button @click="setFilter('system')"
                        :class="activeFilter === 'system' ? 'bg-blue-500 text-white' : 'bg-gray-100 text-gray-700'"
                        class="px-4 py-2 rounded-full text-sm font-medium transition-colors">
                        系统通知
                    </button>
                    <button @click="setFilter('course')"
                        :class="activeFilter === 'course' ? 'bg-blue-500 text-white' : 'bg-gray-100 text-gray-700'"
                        class="px-4 py-2 rounded-full text-sm font-medium transition-colors">
                        课程通知
                    </button>
                </div>

                <!-- 消息列表 -->
                <div class="bg-white rounded-lg shadow-md overflow-hidden">
                    <!-- 消息列表头部 -->
                    <div class="border-b px-4 py-3 bg-gray-50">
                        <p class="text-sm text-gray-600">共 {{ filteredNotifications.length }} 条消息</p>
                    </div>

                    <!-- 消息列表内容 -->
                    <div v-if="filteredNotifications.length === 0" class="px-4 py-12 text-center text-gray-500">
                        暂无消息
                    </div>

                    <div v-else class="divide-y">
                        <div v-for="notification in filteredNotifications" :key="notification.id"
                            class="px-4 py-4 hover:bg-gray-50 transition-colors cursor-pointer"
                            @click="handleNotificationClick(notification)">
                            <div class="flex gap-4">
                                <!-- 消息类型图标 -->
                                <div class="w-10 h-10 rounded-full bg-gray-100 flex items-center justify-center text-gray-500 text-lg shrink-0"
                                    :class="notificationTypeClasses[notification.type]">
                                    {{ notification.icon }}
                                </div>

                                <!-- 消息内容 -->
                                <div class="flex-1 min-w-0">
                                    <div class="flex justify-between items-start gap-2">
                                        <h3 class="text-base font-medium text-gray-800 line-clamp-1">{{
                                            notification.title }}</h3>
                                        <span class="text-xs text-gray-500 whitespace-nowrap">{{
                                            formatTime(notification.createTime) }}</span>
                                    </div>
                                    <p class="text-sm text-gray-600 line-clamp-2 mt-1">{{ notification.content }}</p>
                                </div>

                                <!-- 未读标记 -->
                                <div v-if="!notification.isRead" class="w-3 h-3 bg-red-500 rounded-full shrink-0 mt-2">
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
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import Navbar from '@/components/layout/Navbar.vue';

// 模拟通知数据
const mockNotifications = [
    {
        id: 1,
        title: '新的关注',
        content: '用户"AI爱好者"关注了你',
        icon: '👤',
        type: 'follow',
        userId: '1001',
        isRead: false,
        createTime: new Date(Date.now() - 1000 * 60 * 5) // 5分钟前
    },
    {
        id: 2,
        title: '作品点赞',
        content: '用户"创意达人"点赞了你的作品"美丽的风景图片"',
        icon: '❤️',
        type: 'like',
        workId: '1',
        isRead: false,
        createTime: new Date(Date.now() - 1000 * 60 * 30) // 30分钟前
    },
    {
        id: 3,
        title: '作品评论',
        content: '用户"技术专家"评论了你的作品"创意视频作品"："太棒了！"',
        icon: '💬',
        type: 'comment',
        workId: '2',
        isRead: false,
        createTime: new Date(Date.now() - 1000 * 60 * 60) // 1小时前
    },
    {
        id: 4,
        title: '系统通知',
        content: '平台已更新至最新版本，新增了3D模型发布功能',
        icon: '📢',
        type: 'system',
        isRead: true,
        createTime: new Date(Date.now() - 1000 * 60 * 60 * 2) // 2小时前
    },
    {
        id: 5,
        title: '课程提醒',
        content: '你的课程"AI绘画入门"将在30分钟后开始',
        icon: '⏰',
        type: 'course',
        courseId: '1',
        isRead: true,
        createTime: new Date(Date.now() - 1000 * 60 * 60 * 24) // 1天前
    }
];

// 状态
const notifications = ref(mockNotifications);
const activeFilter = ref('all');
const router = useRouter();

// 通知类型样式
const notificationTypeClasses = {
    follow: 'bg-blue-100 text-blue-500',
    like: 'bg-red-100 text-red-500',
    comment: 'bg-green-100 text-green-500',
    system: 'bg-purple-100 text-purple-500',
    course: 'bg-orange-100 text-orange-500'
};

// 计算属性
const filteredNotifications = computed(() => {
    switch (activeFilter.value) {
        case 'unread':
            return notifications.value.filter(n => !n.isRead);
        case 'follow':
        case 'like':
        case 'comment':
        case 'system':
        case 'course':
            return notifications.value.filter(n => n.type === activeFilter.value);
        default:
            return notifications.value;
    }
});

const unreadCount = computed(() => {
    return notifications.value.filter(n => !n.isRead).length;
});

const allRead = computed(() => {
    return unreadCount.value === 0;
});

// 格式化时间
const formatTime = (date) => {
    if (!(date instanceof Date)) {
        date = new Date(date);
    }

    const now = new Date();
    const diff = now - date;

    const minutes = Math.floor(diff / 60000);
    const hours = Math.floor(diff / 3600000);
    const days = Math.floor(diff / 86400000);

    if (minutes < 1) {
        return '刚刚';
    } else if (minutes < 60) {
        return `${minutes}分钟前`;
    } else if (hours < 24) {
        return `${hours}小时前`;
    } else if (days < 7) {
        return `${days}天前`;
    } else {
        return date.toLocaleDateString('zh-CN');
    }
};

// 设置筛选条件
const setFilter = (filter) => {
    activeFilter.value = filter;
};

// 标记所有通知为已读
const markAllAsRead = () => {
    notifications.value.forEach(notification => {
        notification.isRead = true;
    });
};

// 处理通知点击
const handleNotificationClick = (notification) => {
    // 标记为已读
    if (!notification.isRead) {
        notification.isRead = true;
    }

    // 根据通知类型进行不同的跳转处理
    handleNotificationAction(notification);
};

// 处理通知动作
const handleNotificationAction = (notification) => {
    switch (notification.type) {
        case 'follow':
            // 跳转到关注者页面或用户主页
            if (notification.userId) {
                router.push(`/user/${notification.userId}`);
            } else {
                router.push('/personal-center');
            }
            break;
        case 'like':
        case 'comment':
            // 跳转到对应作品页面
            if (notification.workId) {
                router.push(`/works/${notification.workId}`);
            } else {
                router.push('/my-publish');
            }
            break;
        case 'system':
            // 跳转到系统通知页面
            router.push('/system-notifications');
            break;
        case 'course':
            // 跳转到课程页面
            if (notification.courseId) {
                router.push(`/courses/${notification.courseId}`);
            } else {
                router.push('/courses');
            }
            break;
        default:
            // 不跳转
            break;
    }
};

// 组件挂载
onMounted(() => {
    // 可以在这里加载真实数据
    console.log('加载消息中心数据');
});
</script>

<style scoped>
.message-center {
    min-height: calc(100vh - 64px);
    background-color: #f9fafb;
}
</style>