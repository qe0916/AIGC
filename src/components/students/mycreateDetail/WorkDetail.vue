<template>
    <div v-if="visible" class="fixed inset-0 bg-black/50 flex items-start justify-center z-9999 p-4 pt-16"
        @click.self="close">
        <div class="bg-white rounded-lg w-full max-w-3xl max-h-[calc(100vh-4rem)] overflow-y-auto mt-4">
            <div class="p-4 border-b flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">{{ workData.title }}</h3>
                <button @click="close" class="text-gray-500 hover:text-gray-700 text-xl">×</button>
            </div>
            <div class="p-6">
                <div class="rounded-lg overflow-hidden shadow-sm mb-4">
                    <img :src="`https://picsum.photos/400/300?random=1`" alt="作品封面" class="w-full h-auto">
                </div>
                <div class="space-y-4">
                    <div class="flex flex-wrap gap-2">
                        <span v-for="tag in workData.tags" :key="tag"
                            class="px-3 py-1 bg-blue-100 text-blue-600 rounded-full text-base">
                            {{ tag }}
                        </span>
                    </div>
                    <div class="text-gray-600 text-base">
                        发布时间：{{ workData.time }}
                    </div>
                    <div class="p-4 bg-gray-50 rounded-lg">
                        <h4 class="font-medium mb-2">作品描述</h4>
                        <p class="text-gray-700">{{ workData.desc || '该作品暂无详细描述～' }}</p>
                    </div>
                    <div>
                        <h4 class="font-medium mb-3">创作参数</h4>
                        <div class="grid grid-cols-1 md:grid-cols-2 gap-3">
                            <div class="p-3 border border-gray-200 rounded-lg">
                                <span class="text-sm text-gray-500">创作工具</span>
                                <p class="font-medium">MidJourney V6</p>
                            </div>
                            <div class="p-3 border border-gray-200 rounded-lg">
                                <span class="text-sm text-gray-500">分辨率</span>
                                <p class="font-medium">1024×1024</p>
                            </div>
                        </div>
                    </div>
                    <div>
                        <h4 class="font-medium mb-3">评论区</h4>
                        <textarea placeholder="说说你的看法..." class="w-full px-3 py-2 border border-gray-200 rounded-lg mb-3"
                            rows="2"></textarea>
                        <button class="px-4 py-2 bg-blue-600 text-white rounded-lg text-base">发布评论</button>
                        <div class="mt-4 p-3 border border-gray-200 rounded-lg">
                            <div class="flex items-center gap-2 mb-2">
                                <img src="https://picsum.photos/40/40?random=10" alt="用户头像" class="w-8 h-8 rounded-full">
                                <span class="font-medium text-base">小张</span>
                            </div>
                            <p class="text-base text-gray-700">这个赛博朋克风格太赞了！能分享下Prompt吗？</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { defineProps, defineEmits } from 'vue'
const props = defineProps({
    visible: { type: Boolean, default: false },
    workData: { type: Object, default: () => ({}) }
})
const emit = defineEmits(['close'])
const close = () => emit('close')
</script>

<style scoped>::-webkit-scrollbar {
    width: 6px;
}

::-webkit-scrollbar-thumb {
    background: #e2e8f0;
    border-radius: 3px;
}</style>