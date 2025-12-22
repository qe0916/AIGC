<template>
    <div class="flex flex-col min-h-screen">
        <Navbar />
        <div class="system-notifications pt-16">
            <div class="container mx-auto px-4 py-8">
                <!-- 页面标题 -->
                <div class="flex justify-between items-center mb-8">
                    <h1 class="text-2xl font-bold text-gray-800">系统通知</h1>
                    <button @click="markAllAsRead"
                        class="bg-blue-500 hover:bg-blue-600 text-white text-sm py-2 px-4 rounded transition-colors"
                        :disabled="allRead">
                        全部标记为已读
                    </button>
                </div>

                <!-- 通知列表 -->
                <div class="bg-white rounded-lg shadow-md overflow-hidden">
                    <!-- 列表头部 -->
                    <div class="border-b px-6 py-4 bg-gray-50">
                        <div class="grid grid-cols-12 gap-4">
                            <div class="col-span-8 text-sm font-medium text-gray-600">通知标题</div>
                            <div class="col-span-2 text-sm font-medium text-gray-600">类型</div>
                            <div class="col-span-2 text-sm font-medium text-gray-600">时间</div>
                        </div>
                    </div>

                    <!-- 列表内容 -->
                    <div v-if="notifications.length === 0" class="px-6 py-12 text-center text-gray-500">
                        暂无系统通知
                    </div>

                    <div v-else class="divide-y">
                        <div v-for="notification in notifications" :key="notification.id"
                            class="px-6 py-4 hover:bg-gray-50 transition-colors cursor-pointer"
                            @click="handleNotificationClick(notification)">
                            <div class="grid grid-cols-12 gap-4 items-center">
                                <!-- 通知标题 -->
                                <div class="col-span-8">
                                    <div class="flex items-center gap-2">
                                        <h3 class="text-sm font-medium text-gray-800 line-clamp-1">{{ notification.title
                                        }}</h3>
                                        <div v-if="!notification.isRead" class="w-2 h-2 bg-red-500 rounded-full"></div>
                                    </div>
                                    <p class="text-xs text-gray-600 line-clamp-1 mt-1">{{ notification.content }}</p>
                                </div>

                                <!-- 通知类型 -->
                                <div class="col-span-2">
                                    <span class="px-2 py-1 rounded-full text-xs font-medium"
                                        :class="notificationTypeClasses[notification.type]">
                                        {{ notification.typeText }}
                                    </span>
                                </div>

                                <!-- 通知时间 -->
                                <div class="col-span-2 text-xs text-gray-500 whitespace-nowrap">
                                    {{ formatTime(notification.createTime) }}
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

// 模拟系统通知数据
const mockNotifications = [
    {
        id: 1,
        title: '平台版本更新',
        content: '平台已更新至最新版本，新增了3D模型发布功能和社区讨论区',
        type: 'update',
        typeText: '版本更新',
        icon: '📢',
        isRead: false,
        createTime: new Date(Date.now() - 1000 * 60 * 5) // 5分钟前
    },
    {
        id: 2,
        title: '新功能上线',
        content: 'AI绘图功能已升级，新增了多种艺术风格和高清导出选项',
        type: 'feature',
        typeText: '新功能',
        icon: '✨',
        isRead: false,
        createTime: new Date(Date.now() - 1000 * 60 * 60 * 2) // 2小时前
    },
    {
        id: 3,
        title: '服务器维护通知',
        content: '系统将于明日凌晨2:00-4:00进行服务器维护，期间部分功能可能无法使用',
        type: 'maintenance',
        typeText: '维护通知',
        icon: '🔧',
        isRead: true,
        createTime: new Date(Date.now() - 1000 * 60 * 60 * 24) // 1天前
    },
    {
        id: 4,
        title: '使用指南更新',
        content: '平台使用指南已更新，包含最新功能的详细教程和最佳实践',
        type: 'guide',
        typeText: '使用指南',
        icon: '📖',
        isRead: true,
        createTime: new Date(Date.now() - 1000 * 60 * 60 * 48) // 2天前
    },
    {
        id: 5,
        title: '用户协议更新',
        content: '平台用户协议已更新，新协议将于7天后生效，请及时阅读',
        type: 'agreement',
        typeText: '协议更新',
        icon: '📝',
        isRead: true,
        createTime: new Date(Date.now() - 1000 * 60 * 60 * 72) // 3天前
    }
];

// 状态
const notifications = ref(mockNotifications);
const router = useRouter();

// 通知类型样式
const notificationTypeClasses = {
    update: 'bg-blue-100 text-blue-700',
    feature: 'bg-green-100 text-green-700',
    maintenance: 'bg-orange-100 text-orange-700',
    guide: 'bg-purple-100 text-purple-700',
    agreement: 'bg-gray-100 text-gray-700'
};

// 计算属性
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

    // 根据通知类型进行不同的处理
    handleNotificationAction(notification);
};

// 处理通知动作
const handleNotificationAction = (notification) => {
    // 这里可以根据通知类型进行不同的处理
    // 例如，跳转到特定页面或显示详细信息
    console.log('点击了系统通知:', notification);
};

// 组件挂载
onMounted(() => {
    // 可以在这里加载真实数据
    console.log('加载系统通知数据');
});
</script>

<style scoped>
.system-notifications {
    min-height: calc(100vh - 64px);
    background-color: #f9fafb;
}
</style>