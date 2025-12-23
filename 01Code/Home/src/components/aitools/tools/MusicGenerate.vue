<template>
  <div class="music-generate-tool">
    <!-- 音乐生成没有子分类 -->
    <div class="mb-6">
      <h2 class="text-xl font-semibold text-gray-800">音乐生成</h2>
      <p class="text-gray-600 mt-1">AI作曲与音乐创作工具</p>
    </div>
    
    <!-- 工具主界面 -->
    <div class="bg-white rounded-lg shadow p-6">
      <div class="mb-4">
        <textarea
          v-model="prompt"
          class="w-full h-32 p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
          placeholder="描述您想要的音乐风格、情绪或场景..."
        ></textarea>
      </div>
      
      <!-- 参数设置 -->
      <div class="grid grid-cols-1 md:grid-cols-2 gap-4 mb-6">
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">音乐风格</label>
          <select v-model="musicStyle" class="w-full p-2 border border-gray-300 rounded">
            <option value="pop">流行</option>
            <option value="hiphop">嘻哈</option>
            <option value="chinese">国风</option>
            <option value="dj">DJ</option>
            <option value="rock">摇滚</option>
            <option value="classical">古典</option>
            <option value="electronic">电子</option>
            <option value="jazz">爵士</option>
          </select>
        </div>
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">情绪</label>
          <select v-model="emotion" class="w-full p-2 border border-gray-300 rounded">
            <option value="happy">快乐</option>
            <option value="relax">放松</option>
            <option value="energetic">活力</option>
            <option value="excited">兴奋</option>
            <option value="melancholy">忧郁</option>
            <option value="romantic">浪漫</option>
            <option value="epic">史诗</option>
            <option value="mysterious">神秘</option>
          </select>
        </div>
      </div>
      
      <div class="mb-6">
        <label class="block text-sm font-medium text-gray-700 mb-2">时长</label>
        <input
          type="range"
          v-model="duration"
          min="15"
          max="300"
          step="15"
          class="w-full"
        />
        <div class="flex justify-between text-sm text-gray-600 mt-1">
          <span>15秒</span>
          <span>{{ duration }}秒</span>
          <span>5分钟</span>
        </div>
      </div>
      
      <button
        @click="handleGenerate"
        class="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
      >
        生成音乐
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const props = defineProps({
  toolId: {
    type: String,
    default: 'music-generate'
  },
  toolName: {
    type: String,
    default: ''
  },
  toolDescription: {
    type: String,
    default: ''
  }
})

const emit = defineEmits(['generate'])

// 数据
const prompt = ref('')
const musicStyle = ref('pop')
const emotion = ref('happy')
const duration = ref(60)

// 获取工具名称
const currentToolName = computed(() => {
  return props.toolName || '音乐生成'
})

// 生成音乐
const handleGenerate = () => {
  if (!prompt.value.trim()) return
  
  const data = {
    prompt: prompt.value,
    tool: 'music-generate',
    toolName: currentToolName.value,
    musicStyle: musicStyle.value,
    emotion: emotion.value,
    duration: duration.value
  }
  
  emit('generate', data)
}
</script>

<style scoped>
.music-generate-tool {
  width: 100%;
}

input[type="range"] {
  -webkit-appearance: none;
  height: 6px;
  background: #e5e7eb;
  border-radius: 3px;
  outline: none;
}

input[type="range"]::-webkit-slider-thumb {
  -webkit-appearance: none;
  width: 20px;
  height: 20px;
  background: #3b82f6;
  border-radius: 50%;
  cursor: pointer;
}
</style>