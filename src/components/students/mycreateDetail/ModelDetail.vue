<template>
    <div v-if="visible" class="fixed inset-0 bg-black/50 flex items-start justify-center z-9999 p-4 pt-16"
        @click.self="close">
        <div class="bg-white rounded-lg w-full max-w-3xl max-h-[calc(100vh-4rem)] overflow-y-auto mt-4">
            <div class="p-4 border-b flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">{{ modelData.title }}</h3>
                <button @click="close" class="text-gray-500 hover:text-gray-700 text-xl">×</button>
            </div>
            <div class="p-6">
                <!-- 核心修改：使用原数据的cover字段，没有则用原固定链接 -->
                <div class="rounded-lg overflow-hidden shadow-sm mb-4">
                    <img :src="modelData.cover || `https://picsum.photos/400/300?random=3`" alt="模型封面"
                        class="w-full h-auto">
                </div>
                <div class="space-y-4">
                    <div class="flex flex-wrap gap-2">
                        <span v-for="tag in modelData.tags" :key="tag"
                            class="px-3 py-1 bg-red-100 text-red-600 rounded-full text-base">
                            {{ tag }}
                        </span>
                    </div>
                    <div class="text-gray-600 text-base">
                        发布时间：{{ modelData.time }}
                    </div>
                    <div class="p-4 bg-gray-50 rounded-lg">
                        <h4 class="font-medium mb-2">模型描述</h4>
                        <p class="text-gray-700">{{ modelData.desc || '该模型暂无详细描述～' }}</p>
                    </div>
                    <div>
                        <h4 class="font-medium mb-3">模型参数</h4>
                        <div class="grid grid-cols-1 md:grid-cols-2 gap-3">
                            <div class="p-3 border border-gray-200 rounded-lg">
                                <span class="text-sm text-gray-500">训练工具</span>
                                <p class="font-medium">LoRA Trainer V2</p>
                            </div>
                            <div class="p-3 border border-gray-200 rounded-lg">
                                <span class="text-sm text-gray-500">迭代次数</span>
                                <p class="font-medium">1000步</p>
                            </div>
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
    modelData: { type: Object, default: () => ({}) }
})
const emit = defineEmits(['close'])
const close = () => emit('close')
</script>

<style scoped>
::-webkit-scrollbar {
    width: 6px;
}

::-webkit-scrollbar-thumb {
    background: #e2e8f0;
    border-radius: 3px;
}
</style>