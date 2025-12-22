<template>
    <div v-if="visible" class="fixed inset-0 bg-black/50 flex items-start justify-center z-9999 p-4 pt-16"
        @click.self="close">
        <div class="bg-white rounded-lg w-full max-w-3xl max-h-[calc(100vh-4rem)] overflow-y-auto mt-4">
            <div class="p-4 border-b flex justify-between items-center">
                <h3 class="font-medium text-lg text-gray-800">{{ noteData.title }}</h3>
                <button @click="close" class="text-gray-500 hover:text-gray-700 text-xl">×</button>
            </div>
            <div class="p-6">
                <!-- 核心修改：使用原数据的cover字段 -->
                <div class="rounded-lg overflow-hidden shadow-sm mb-4">
                    <img :src="noteData.cover || `https://picsum.photos/400/300?random=5`" alt="笔记封面" class="w-full h-auto">
                </div>
                <div class="space-y-4">
                    <div class="flex flex-wrap gap-2">
                        <span v-for="tag in noteData.tags" :key="tag"
                            class="px-3 py-1 bg-yellow-100 text-yellow-600 rounded-full text-base">
                            {{ tag }}
                        </span>
                    </div>
                    <div class="text-gray-600 text-base">
                        发布时间：{{ noteData.time }}
                    </div>
                    <div class="p-4 bg-gray-50 rounded-lg">
                        <h4 class="font-medium mb-2">笔记内容</h4>
                        <p class="text-gray-700">{{ noteData.desc || '该笔记暂无详细内容～' }}</p>
                    </div>
                    <div>
                        <button class="px-4 py-2 bg-blue-600 text-white rounded-lg text-base">
                            编辑笔记
                        </button>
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
    noteData: { type: Object, default: () => ({}) }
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