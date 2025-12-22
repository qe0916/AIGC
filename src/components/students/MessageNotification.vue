<template>
    <div class="message-notification">
        <!-- 通知下拉菜单 -->
        <div class="relative group">
            <!-- 消息图标按钮 -->
            <button class="text-gray-500 hover:text-blue-600 transition-colors relative" @click="toggleNotifications">
                🔔
                <span v-if="unreadCount > 0"
                    class="absolute -top-1 -right-1 w-4 h-4 bg-red-500 rounded-full text-white text-base flex items-center justify-center">
                    {{ unreadCount > 99 ? '99+' : unreadCount }}
                </span>
            </button>

            <!-- 通知面板 -->
            <div v-if="showNotifications"
                class="absolute right-0 mt-1 w-80 bg-white border border-gray-100 rounded-lg shadow-lg z-50 transform origin-top-right">
                <!-- 面板头部 -->
                <div class="p-3 border-b flex justify-between items-center">
                    <h4 class="font-medium text-gray-800">我的消息</h4>
                    <button @click="markAllAsRead" class="text-base text-blue-600 hover:text-blue-800">
                        全部已读
                    </button>
                </div>

                <!-- 通知列表 -->
                <div class="max-h-96 overflow-y-auto">
                    <div v-if="notifications.length === 0" class="p-6 text-center text-gray-500">
                        暂无消息
                    </div>

                    <div v-for="notification in notifications" :key="notification.id"
                        @click="markAsRead(notification.id)"
                        :class="notification.isRead ? 'border-b border-gray-100 hover:bg-gray-50' : 'border-b border-gray-100 bg-blue-50 hover:bg-blue-100'"
                        class="p-3 cursor-pointer transition-colors">
                        <div class="flex gap-3">
                            <!-- 通知图标 -->
                            <div
                                class="w-8 h-8 rounded-full bg-gray-100 flex items-center justify-center text-gray-500 shrink-0">
                                {{ notification.icon }}
                            </div>

                            <!-- 通知内容 -->
                            <div class="flex-1 min-w-0">
                                <div class="flex justify-between items-start gap-2">
                                    <p class="text-base font-medium text-gray-800 line-clamp-1">{{ notification.title }}
                                    </p>
                                    <span class="text-base text-gray-500 whitespace-nowrap">{{
                                        formatTime(notification.createTime) }}</span>
                                </div>
                                <p class="text-base text-gray-600 line-clamp-2 mt-1">{{ notification.content }}</p>
                            </div>

                            <!-- 未读标记 -->
                            <div v-if="!notification.isRead" class="w-2 h-2 bg-red-500 rounded-full shrink-0 mt-1">
                            </div>
                        </div>
                    </div>
                </div>

                <!-- 面板底部 -->
                <div class="p-3 border-t text-center">
                    <button @click="showAllNotifications" class="text-base text-blue-600 hover:text-blue-800">
                        查看全部消息
                    </button>
                </div>
            </div>

            <!-- 通知详情面板 -->
            <div v-if="showNotificationDetail && selectedNotification"
                class="absolute right-0 mt-1 ml-2 w-80 bg-white border border-gray-100 rounded-lg shadow-lg z-50 transform origin-top-right">
                <!-- 详情面板头部 -->
                <div class="p-3 border-b flex justify-between items-center">
                    <h4 class="font-medium text-gray-800">消息详情</h4>
                    <button @click="closeNotificationDetail" class="text-gray-500 hover:text-gray-700">
                        ✕
                    </button>
                </div>

                <!-- 详情内容 -->
                <div class="p-4">
                    <!-- 消息类型图标 -->
                    <div class="flex items-center gap-3 mb-4">
                        <div
                            class="w-10 h-10 rounded-full bg-gray-100 flex items-center justify-center text-gray-500 text-lg">
                            {{ selectedNotification.icon }}
                        </div>
                        <div>
                            <h5 class="text-base font-medium text-gray-800">{{ selectedNotification.title }}</h5>
                            <span class="text-base text-gray-500">{{ formatTime(selectedNotification.createTime)
                                }}</span>
                        </div>
                    </div>

                    <!-- 消息完整内容 -->
                    <div class="mb-6">
                        <p class="text-base text-gray-600 whitespace-pre-wrap">{{ selectedNotification.content }}</p>
                    </div>

                    <!-- 操作按钮 -->
                    <div class="flex gap-2">
                        <button @click="handleNotificationAction(selectedNotification)"
                            class="flex-1 bg-blue-500 hover:bg-blue-600 text-white text-base py-2 px-4 rounded transition-colors">
                            查看相关内容
                        </button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue';
import { useRouter } from 'vue-router';

// 组件属性
const props = defineProps({
    // 初始通知数据
    initialNotifications: {
        type: Array,
        default: () => []
    },
    // 是否自动获取新通知
    autoRefresh: {
        type: Boolean,
        default: true
    },
    // 刷新间隔（毫秒）
    refreshInterval: {
        type: Number,
        default: 30000 // 30秒
    }
});

// 组件事件
const emit = defineEmits(['notification-read', 'all-notifications-read']);

// 状态
const showNotifications = ref(false);
const showNotificationDetail = ref(false);
const selectedNotification = ref(null);
const notifications = ref([...props.initialNotifications]);
const router = useRouter();
let refreshTimer = null;

// 计算未读消息数量
const unreadCount = computed(() => {
    return notifications.value.filter(n => !n.isRead).length;
});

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

// 切换通知面板显示
const toggleNotifications = () => {
    showNotifications.value = !showNotifications.value;
};

// 标记单个通知为已读并显示详情
const markAsRead = (id) => {
    const notification = notifications.value.find(n => n.id === id);
    if (notification) {
        // 标记为已读
        if (!notification.isRead) {
            notification.isRead = true;
            emit('notification-read', id);
        }

        // 显示详情面板
        selectedNotification.value = notification;
        showNotificationDetail.value = true;
    }
};

// 标记所有通知为已读
const markAllAsRead = () => {
    notifications.value.forEach(notification => {
        notification.isRead = true;
    });
    emit('all-notifications-read');
};

// 查看全部消息
const showAllNotifications = () => {
    showNotifications.value = false;
    // 跳转到消息中心页面
    router.push('/message-center');
};

// 关闭通知详情
const closeNotificationDetail = () => {
    showNotificationDetail.value = false;
    selectedNotification.value = null;
};

// 处理通知点击动作
const handleNotificationAction = (notification) => {
    showNotifications.value = false;
    closeNotificationDetail();

    switch (notification.type) {
        case 'follow':
            // 跳转到关注者页面或用户主页
            if (notification.userId) {
                router.push(`/user/${notification.userId}`);
            } else {
                router.push('/followers');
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
            // 跳转到消息中心
            router.push('/message-center');
    }
};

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

// 获取通知数据
const fetchNotifications = () => {
    // 这里可以添加真实的API调用
    console.log('获取通知数据');

    // 模拟API请求延迟
    setTimeout(() => {
        // 如果有新通知，可以在这里合并到现有通知列表
        // notifications.value = [...mockNotifications, ...newNotifications];
    }, 500);
};

// 组件挂载
onMounted(() => {
    // 如果没有初始数据，使用模拟数据
    if (notifications.value.length === 0) {
        notifications.value = mockNotifications;
    }

    // 自动刷新通知
    if (props.autoRefresh) {
        refreshTimer = setInterval(fetchNotifications, props.refreshInterval);
    }

    // 点击外部关闭通知面板
    document.addEventListener('click', handleOutsideClick);
});

// 组件卸载
onUnmounted(() => {
    // 清除定时器
    if (refreshTimer) {
        clearInterval(refreshTimer);
    }

    // 移除事件监听
    document.removeEventListener('click', handleOutsideClick);
});

// 点击外部关闭通知面板
const handleOutsideClick = (event) => {
    const notificationPanel = document.querySelector('.message-notification .z-50');
    const notificationButton = document.querySelector('.message-notification button');

    if (notificationPanel && notificationButton && !notificationPanel.contains(event.target) && !notificationButton.contains(event.target)) {
        showNotifications.value = false;
    }
};
</script>

<style scoped>
/* 滚动条样式 */
.message-notification ::-webkit-scrollbar {
    width: 4px;
}

.message-notification ::-webkit-scrollbar-track {
    background: #f1f1f1;
}

.message-notification ::-webkit-scrollbar-thumb {
    background: #c1c1c1;
    border-radius: 2px;
}

.message-notification ::-webkit-scrollbar-thumb:hover {
    background: #a1a1a1;
}
</style>