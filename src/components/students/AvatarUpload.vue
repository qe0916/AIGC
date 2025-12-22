<template>
    <div class="relative cursor-pointer" @click="triggerUpload">
        <!-- 头像展示容器（保持原有样式） -->
        <div
            class="w-16 h-16 rounded-full bg-white/20 border border-white/30 flex items-center justify-center overflow-hidden">
            <img v-if="avatarUrl" :src="avatarUrl" alt="用户头像" class="w-full h-full object-cover"
                @error="handleAvatarError">
            <span v-else class="text-white text-lg">头像</span>
        </div>
        <!-- 悬浮更换提示（不改动原有视觉） -->
        <div
            class="absolute inset-0 bg-black/30 rounded-full flex items-center justify-center opacity-0 hover:opacity-100 transition-opacity">
            <span class="text-white text-base">更换</span>
        </div>
        <!-- 隐藏的文件选择框 -->
        <input ref="avatarInput" type="file" accept="image/png,image/jpeg,image/jpg,image/webp" class="hidden"
            @change="handleAvatarChange">
    </div>
</template>

<script setup>
import { ref, watch, defineProps, defineEmits } from 'vue'

// 仅接收必要props，不新增多余逻辑
const props = defineProps({
    avatarUrl: { type: String, default: '' }, // 初始头像地址
    uploadApi: { type: String, default: '/api/user/avatar' } // 你的上传接口
})

// 仅抛出必要事件
const emit = defineEmits(['uploadSuccess', 'uploadFail'])

// 响应式数据
const avatarInput = ref(null)
const localAvatarUrl = ref(props.avatarUrl)

// 监听外部头像地址变化
watch(() => props.avatarUrl, (newVal) => {
    localAvatarUrl.value = newVal
}, { immediate: true })

// 触发文件选择
const triggerUpload = () => {
    avatarInput.value.click()
}

// 核心：头像更新逻辑（仅实现功能，不改动原有交互）
const handleAvatarChange = async (e) => {
    const file = e.target.files[0]
    if (!file) return

    // 1. 基础校验（可选，你可自行调整）
    const maxSize = 5 * 1024 * 1024 // 5MB
    if (file.size > maxSize) {
        alert('头像大小不能超过5MB')
        emit('uploadFail', '文件过大')
        return
    }

    // 2. 本地预览（即时显示）
    const tempUrl = URL.createObjectURL(file)
    localAvatarUrl.value = tempUrl

    // 3. 上传到服务器（核心更新逻辑）
    try {
        const formData = new FormData()
        formData.append('avatar', file)

        // 真实项目替换为你的接口请求（axios/fetch均可）
        const res = await fetch(props.uploadApi, {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${localStorage.getItem('token') || ''}` // 你的认证信息
            },
            body: formData
        })

        const data = await res.json()
        if (data.code === 200 && data.data.avatarUrl) {
            localAvatarUrl.value = data.data.avatarUrl // 更新为服务器地址
            emit('uploadSuccess', data.data.avatarUrl) // 通知父组件更新
            alert('头像更新成功')
        } else {
            throw new Error(data.msg || '上传失败')
        }
    } catch (err) {
        localAvatarUrl.value = props.avatarUrl // 失败回滚
        emit('uploadFail', err.message)
        alert(`头像更新失败：${err.message}`)
    } finally {
        avatarInput.value.value = '' // 清空选择框，避免重复选择无响应
    }
}

// 头像加载失败处理
const handleAvatarError = () => {
    localAvatarUrl.value = ''
}
</script>

<style scoped>
/* 仅保留必要样式，不改动原有布局 */
.rounded-full {
    border-radius: 50%;
}

.transition-opacity {
    transition: opacity 0.2s ease;
}
</style>