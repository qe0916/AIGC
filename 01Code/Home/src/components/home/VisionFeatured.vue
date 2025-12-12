<template>
  <div class="container mx-auto px-4 py-8">

    <div class="flex justify-center space-x-4 mb-6">
      <button
        v-for="tab in tabs"
        :key="tab.key"
        class="px-6 py-3 rounded-md text-lg font-medium transition-colors duration-200"
        :class="activeTab === tab.key ? 'bg-green-700 text-white shadow-md' : 'bg-green-500 text-white hover:bg-green-600'"
        @click="activeTab = tab.key"
      >
        {{ tab.name }}
      </button>
    </div>

    <!-- 内容列表：与学堂精选的卡片布局保持一致 -->
    <div class="grid grid-cols-4 gap-6">
      <div
        v-for="item in contentList"
        :key="item.id"
        class="border rounded-lg overflow-hidden hover:shadow-lg transition-all"
      >
        <!-- 封面图区域 -->
        <div class="h-40 bg-gray-200"></div>
        <!-- 内容区域 -->
        <div class="p-4">
          <h3 class="font-medium mb-2 line-clamp-1">{{ item.title }}</h3>
          <p class="text-gray-500 text-sm mb-3 line-clamp-2">{{ item.desc }}</p>
          <div class="flex justify-between items-center">
            <span class="text-gray-400 text-sm">作者：{{ item.author }}</span>
            <span class="text-gray-400 text-sm">热度：{{ item.hot }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

// 标签列表
const tabs = ref([
  { key: 'work', name: '作品' },
  { key: 'model', name: '模型' },
  { key: 'workflow', name: '工作流' },
  { key: 'note', name: '笔记' },
])

// 激活的标签：默认选中“作品”
const activeTab = ref('work')

// 模拟数据
const mockData = {
  work: [
    { id: 1, title: 'AI生成的赛博朋克城市', desc: '使用Stable Diffusion生成的高细节赛博朋克风格城市景观', author: '小李', hot: 1500 },
    { id: 2, title: 'LoRA生成的古风人物', desc: '基于自定义LoRA模型生成的古风美女形象', author: '小张', hot: 1320 },
    { id: 3, title: 'ComfyUI制作的动态海报', desc: '利用ComfyUI工作流生成的动态视觉海报', author: '小王', hot: 1180 },
    { id: 4, title: 'AI辅助的插画创作', desc: '结合AI和手绘的二次元插画作品', author: '小赵', hot: 1050 },
  ],
  model: [
    { id: 1, title: '写实风格SD模型', desc: '生成超写实人物和场景的SD基础模型', author: '模型君', hot: 980 },
    { id: 2, title: '卡通风格LoRA', desc: '生成卡通风格形象的LoRA模型', author: '画手', hot: 850 },
    { id: 3, title: '风景模型合集', desc: '生成各类自然风景的模型包', author: '摄影师', hot: 760 },
    { id: 4, title: '3D风格模型', desc: '生成3D效果的AI绘画模型', author: '设计师', hot: 690 },
  ],
  workflow: [
    { id: 1, title: '人像修图工作流', desc: '一键实现人像美颜、修图的ComfyUI工作流', author: '修图师', hot: 820 },
    { id: 2, title: '风格迁移工作流', desc: '将图片转换为指定艺术风格的工作流', author: '艺术家', hot: 750 },
    { id: 3, title: '批量生成工作流', desc: '批量生成多张不同风格图片的工作流', author: '工程师', hot: 680 },
    { id: 4, title: '视频转图片工作流', desc: '从视频中提取帧并进行AI处理的工作流', author: '剪辑师', hot: 620 },
  ],
  note: [
    { id: 1, title: 'SD参数调优笔记', desc: '详细记录SD各类参数的调整效果和技巧', author: '研究员', hot: 780 },
    { id: 2, title: 'LoRA训练踩坑记录', desc: '总结训练LoRA模型时遇到的问题和解决方法', author: '开发者', hot: 720 },
    { id: 3, title: 'ComfyUI节点详解', desc: '逐一讲解ComfyUI常用节点的功能和使用方法', author: '讲师', hot: 650 },
    { id: 4, title: 'AI创作版权笔记', desc: '探讨AI创作作品的版权问题和相关法规', author: '律师', hot: 590 },
  ],
}

// 根据激活的标签获取对应内容列表
const contentList = computed(() => {
  return mockData[activeTab.value]
})
</script>

<style scoped>
</style>