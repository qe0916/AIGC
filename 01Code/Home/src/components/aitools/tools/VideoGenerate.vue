<template>
  <div class="video-generate-tool">
    <!-- 视频生成没有子分类 -->
    <div class="mb-6">
      <h2 class="text-xl font-semibold text-gray-800">视频生成</h2>
      <p class="text-gray-600 mt-1">AI视频创作与编辑工具</p>
    </div>
    
    <!-- 工具主界面 -->
    <div class="bg-white rounded-lg shadow p-6">
      <div class="mb-4">
        <textarea
          v-model="prompt"
          class="w-full h-32 p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
          placeholder="描述您想要的视频内容..."
        ></textarea>
      </div>
      
      <!-- 参数设置 -->
      <div class="grid grid-cols-1 md:grid-cols-2 gap-4 mb-6">
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">视频风格</label>
          <select v-model="videoStyle" class="w-full p-2 border border-gray-300 rounded">
            <option value="realistic">写实</option>
            <option value="anime">动漫</option>
            <option value="3d">3D动画</option>
            <option value="minimal">简约</option>
            <option value="cinematic">电影感</option>
          </select>
        </div>
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">分辨率</label>
          <select v-model="resolution" class="w-full p-2 border border-gray-300 rounded">
            <option value="720p">720p</option>
            <option value="1080p">1080p</option>
            <option value="2k">2K</option>
            <option value="4k">4K</option>
          </select>
        </div>
      </div>
      
      <div class="mb-6">
        <label class="block text-sm font-medium text-gray-700 mb-2">时长</label>
        <div class="flex gap-2">
          <button
            v-for="timeOption in durationOptions"
            :key="timeOption.value"
            @click="duration = timeOption.value"
            :class="[
              'px-4 py-2 rounded-lg text-sm transition-colors',
              duration === timeOption.value
                ? 'bg-blue-100 text-blue-700 border border-blue-300'
                : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
            ]"
          >
            {{ timeOption.label }}
          </button>
        </div>
      </div>
      
      <!-- 上传参考图片 -->
      <div class="mb-6">
        <label class="block text-sm font-medium text-gray-700 mb-2">参考图片（可选）</label>
        <div class="border-2 border-dashed border-gray-300 rounded-lg p-8 text-center">
          <input
            type="file"
            ref="fileInput"
            @change="handleFileUpload"
            accept="image/*"
            class="hidden"
          />
          <div v-if="!uploadedImage" class="cursor-pointer" @click="$refs.fileInput.click()">
            <svg class="mx-auto h-12 w-12 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 48 48">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M28 8H12a4 4 0 00-4 4v20m32-12v8m0 0v8a4 4 0 01-4 4H12a4 4 0 01-4-4v-4m32-4l-3.172-3.172a4 4 0 00-5.656 0L28 28M8 32l9.172-9.172a4 4 0 015.656 0L28 28m0 0l4 4m4-24h8m-4-4v8m-12 4h.02"/>
            </svg>
            <p class="mt-1 text-sm text-gray-600">点击上传参考图片</p>
          </div>
          <div v-else class="relative">
            <img :src="uploadedImage" alt="参考图片" class="mx-auto max-h-48 rounded">
            <button
              @click="removeImage"
              class="absolute top-0 right-0 bg-red-500 text-white rounded-full p-1"
            >
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
              </svg>
            </button>
          </div>
        </div>
      </div>
      
      <button
        @click="handleGenerate"
        class="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
      >
        生成视频
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const props = defineProps({
  toolId: {
    type: String,
    default: 'video-generate'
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
const videoStyle = ref('realistic')
const resolution = ref('1080p')
const duration = ref(15)
const uploadedImage = ref(null)
const fileInput = ref(null)

// 时长选项
const durationOptions = [
  { value: 5, label: '5秒' },
  { value: 15, label: '15秒' },
  { value: 30, label: '30秒' },
  { value: 60, label: '1分钟' }
]

// 获取工具名称
const currentToolName = computed(() => {
  return props.toolName || '视频生成'
})

// 处理文件上传
const handleFileUpload = (event) => {
  const file = event.target.files[0]
  if (file) {
    const reader = new FileReader()
    reader.onload = (e) => {
      uploadedImage.value = e.target.result
    }
    reader.readAsDataURL(file)
  }
}

// 移除图片
const removeImage = () => {
  uploadedImage.value = null
  if (fileInput.value) {
    fileInput.value.value = ''
  }
}

// 生成视频
const handleGenerate = () => {
  if (!prompt.value.trim()) return
  
  const data = {
    prompt: prompt.value,
    tool: 'video-generate',
    toolName: currentToolName.value,
    videoStyle: videoStyle.value,
    resolution: resolution.value,
    duration: duration.value,
    referenceImage: uploadedImage.value
  }
  
  emit('generate', data)
}
</script>

<style scoped>
.video-generate-tool {
  width: 100%;
}
</style>