<template>
    <!-- 套上全局布局组件 -->
    <AppLayout>
        <!-- 原账号设置页面的所有内容，放进 slot 里 -->
        <div class="account-setting-page min-h-screen bg-white p-6 md:p-10 relative overflow-hidden">
            <!-- 移除装饰元素，背景改为全白 -->

            <div class="max-w-2xl mx-auto relative z-10">
                <!-- 标题 -->
                <h2 class="text-2xl font-semibold text-gray-800 mb-8 text-blue-800">账号设置</h2>

                <!-- 表单卡片 -->
                <div class="bg-white rounded-xl shadow-lg p-6 md:p-8 border border-gray-100">
                    <!-- 头像区域 -->
                    <div class="flex items-center gap-4 mb-6">
                        <div class="w-16 h-16 rounded-full overflow-hidden border-2 border-blue-100">
                            <img :src="userForm.avatarUrl" alt="头像" class="w-full h-full object-cover">
                        </div>
                        <div>
                            <button @click="triggerFileInput"
                                class="text-blue-600 hover:text-blue-700 text-sm flex items-center gap-1">
                                <span>选择文件</span>
                                <span class="text-gray-400 text-xs">支持JPG/PNG/GIF，大小不超过2MB</span>
                            </button>
                            <!-- 隐藏的文件输入框 -->
                            <input type="file" ref="fileInput" accept="image/*" class="hidden" @change="handleAvatarUpload">
                        </div>
                    </div>

                    <!-- 表单字段（绑定v-model） -->
                    <form class="space-y-5" @submit.prevent="saveUserInfo">
                        <!-- ID -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">ID</label>
                            <input type="text" v-model="userForm.id"
                                class="w-full px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                                readonly>
                        </div>

                        <!-- 昵称 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">昵称</label>
                            <input type="text" v-model="userForm.nickname"
                                class="w-full px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">
                        </div>

                        <!-- 学院 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">学院</label>
                            <select v-model="userForm.college"
                                class="w-full px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">
                                <option>机电工程学院</option>
                                <option>信息与通信学院</option>
                                <option>计算机与信息安全学院</option>
                                <option>艺术与设计学院</option>
                                <option>商学院</option>
                                <option>外国语学院</option>
                                <option>数学与计算科学学院</option>
                                <option>电子工程与自动化学院</option>
                                <option>法学院</option>
                                <option>材料科学与工程学院</option>
                                <option>马克思主义学院</option>
                                <option>生命与环境科学学院</option>
                                <option>建筑与交通工程学院</option>
                                <option>人工智能学院</option>
                            </select>
                        </div>

                        <!-- 专业 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">专业（所属组织）</label>
                            <select v-model="userForm.major"
                                class="w-full px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">
                                <option>数字媒体技术</option>
                                <option>大数据管理与应用</option>
                                <option>车辆工程</option>
                                <option>机械电子工程</option>
                                <option>电子信息工程</option>
                                <option>数学与应用数学</option>
                                <option>应用统计学</option>
                                <option>视觉传达设计</option>
                                <option>动画设计</option>
                                <option>人工智能</option>
                                <option>软件工程</option>
                                <option>网络工程</option>
                                <option>信息安全</option>
                                <option>自动化</option>
                                <option>导航工程</option>
                                <option>会计学</option>
                            </select>
                        </div>

                        <!-- 学号 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">学号</label>
                            <input type="text" v-model="userForm.studentId" placeholder="请输入学号"
                                class="w-full px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">
                        </div>

                        <!-- 学历 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">学历</label>
                            <select v-model="userForm.education"
                                class="w-full px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">
                                <option>本科</option>
                                <option>专科</option>
                                <option>硕士</option>
                                <option>博士</option>
                            </select>
                        </div>

                        <!-- 性别 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">性别</label>
                            <div class="flex gap-4">
                                <label class="flex items-center gap-1 cursor-pointer">
                                    <input type="radio" name="gender" value="male" v-model="userForm.gender"
                                        class="text-blue-600">
                                    <span>男</span>
                                </label>
                                <label class="flex items-center gap-1 cursor-pointer">
                                    <input type="radio" name="gender" value="female" v-model="userForm.gender"
                                        class="text-blue-600">
                                    <span>女</span>
                                </label>
                                <label class="flex items-center gap-1 cursor-pointer">
                                    <input type="radio" name="gender" value="other" v-model="userForm.gender"
                                        class="text-blue-600">
                                    <span>其他</span>
                                </label>
                            </div>
                        </div>

                        <!-- 出生日期 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">出生日期</label>
                            <input type="date" v-model="userForm.birthday"
                                class="w-full px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent">
                        </div>

                        <!-- 简介 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">简介</label>
                            <textarea v-model="userForm.intro"
                                class="w-full px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                                rows="2"></textarea>
                        </div>

                        <!-- 手机号 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">手机号</label>
                            <div class="flex gap-2">
                                <input type="text" v-model="userForm.phone"
                                    class="flex-1 px-4 py-2 border border-gray-200 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                                    readonly>
                                <button type="button"
                                    class="px-3 py-2 text-sm text-blue-600 hover:text-blue-700">更换</button>
                            </div>
                        </div>

                        <!-- 微信绑定 -->
                        <div class="space-y-2">
                            <label class="text-sm text-gray-600">微信绑定</label>
                            <button type="button" class="px-3 py-2 text-sm bg-blue-50 text-blue-600 rounded-lg">已绑定</button>
                        </div>

                        <!-- 公开粉丝/关注列表 -->
                        <div class="flex items-center justify-between">
                            <label class="text-sm text-gray-600">公开粉丝/关注列表</label>
                            <label class="relative inline-flex items-center cursor-pointer">
                                <input type="checkbox" v-model="userForm.publicFans" class="sr-only peer">
                                <div
                                    class="w-9 h-5 bg-gray-200 peer-focus:outline-none peer-focus:ring-2 peer-focus:ring-blue-300 rounded-full peer peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-gray-300 after:border after:rounded-full after:h-4 after:w-4 after:transition-all peer-checked:bg-blue-600">
                                </div>
                            </label>
                        </div>

                        <!-- 操作按钮 -->
                        <div class="flex flex-wrap gap-3 mt-6">
                            <button type="button" class="px-4 py-2 text-sm text-gray-600 hover:text-gray-800">设置密码</button>
                            <button type="button" class="px-4 py-2 text-sm text-gray-600 hover:text-gray-800">退出登录</button>
                            <button type="submit"
                                class="px-4 py-2 bg-gradient-to-r from-blue-600 to-purple-600 text-white rounded-lg hover:from-blue-700 hover:to-purple-700 transition-colors">
                                保存设置
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </AppLayout>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
// 1. 导入全局布局组件（路径必须和你实际的一致）
import AppLayout from '@/components/layout/MainLayout.vue'

// 2. 定义表单数据模型
const userForm = ref({
    avatarUrl: new URL('@/assets/images/touxiang.png', import.meta.url).href, // 修复Vite路径
    id: '4145010959597226', // ID
    nickname: '棣棣通道', // 昵称
    college: '机电工程学院', // 学院
    major: '数字媒体技术', // 专业
    studentId: '', // 学号
    education: '本科', // 学历
    gender: 'male', // 性别
    birthday: '', // 出生日期
    intro: '你好', // 简介
    phone: '17819183126', // 手机号
    publicFans: true // 公开粉丝/关注列表
})

// 3. 文件输入框引用
const fileInput = ref(null)

// 4. 触发文件选择
const triggerFileInput = () => {
    fileInput.value.click()
}

// 5. 处理头像上传（前端预览 + 实时同步到localStorage）
const handleAvatarUpload = (e) => {
    const file = e.target.files[0]
    if (file) {
        // 校验文件大小（2MB）
        if (file.size > 2 * 1024 * 1024) {
            alert('图片大小不能超过2MB！');
            return;
        }
        // 将文件转为base64格式保存
        const reader = new FileReader()
        reader.onload = (event) => {
            // 更新表单头像（预览）
            userForm.value.avatarUrl = event.target.result;
            // 实时更新localStorage（导航栏立即感知）
            const userInfo = JSON.parse(localStorage.getItem('userInfo')) || {};
            userInfo.avatarUrl = event.target.result;
            userInfo.avatar = event.target.result; // 同步导航栏字段
            localStorage.setItem('userInfo', JSON.stringify(userInfo));
            // 触发storage事件（同页面监听）
            window.dispatchEvent(new StorageEvent('storage', { key: 'userInfo' }));
        }
        reader.readAsDataURL(file);
    }
}

// 6. 保存用户信息到本地存储
const saveUserInfo = () => {
    try {
        // 兼容字段名：同时存 avatarUrl 和 avatar（避免其他地方依赖）
        const saveData = {
            ...userForm.value,
            avatar: userForm.value.avatarUrl // 对齐导航栏字段
        };
        localStorage.setItem('userInfo', JSON.stringify(saveData));
        // 提示保存成功
        alert('设置保存成功！');
        // 触发storage事件（同页面监听）
        window.dispatchEvent(new StorageEvent('storage', { key: 'userInfo' }));
    } catch (error) {
        alert('保存失败：' + error.message);
    }
}

// 7. 页面加载时从本地存储恢复数据
const initUserInfo = () => {
    const savedUserInfo = localStorage.getItem('userInfo')
    if (savedUserInfo) {
        // 恢复保存的数据
        const parseData = JSON.parse(savedUserInfo);
        userForm.value = {
            ...userForm.value,
            ...parseData
        };
    }
}

onMounted(() => {
    initUserInfo();
    // 监听其他页面修改localStorage的事件
    window.addEventListener('storage', initUserInfo);
});

// 组件卸载时移除监听
onUnmounted(() => {
    window.removeEventListener('storage', initUserInfo);
});
</script>

<style scoped>
.account-setting-page {
    font-family: system-ui, -apple-system, sans-serif;
}
</style>