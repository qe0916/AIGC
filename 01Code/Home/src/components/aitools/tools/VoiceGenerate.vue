<template>
  <div class="voice-generate-tool">
    <!-- AI配音没有子分类 -->
    <div class="mb-6">
      <h2 class="text-xl font-semibold text-gray-800">AI配音</h2>
      <p class="text-gray-600 mt-1">文本转语音与语音克隆</p>
    </div>
    
    <!-- 工具主界面 -->
    <div class="bg-white rounded-lg shadow p-6">
      <div class="mb-4">
        <textarea
          v-model="text"
          class="w-full h-48 p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
          placeholder="输入需要转换为语音的文字..."
        ></textarea>
        <div class="text-right text-sm text-gray-500 mt-1">
          字数：{{ text.length }}
        </div>
      </div>
      
      <!-- 参数设置 -->
      <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-6">
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">语音风格</label>
          <select v-model="voiceStyle" class="w-full p-2 border border-gray-300 rounded">
            <option value="standard">标准</option>
            <option value="story">讲故事</option>
            <option value="news">新闻播报</option>
            <option value="commercial">广告宣传</option>
            <option value="emotional">情感丰富</option>
          </select>
        </div>
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">音色</label>
          <select v-model="voiceType" class="w-full p-2 border border-gray-300 rounded">
            <option value="female1">女声1</option>
            <option value="female2">女声2</option>
            <option value="male1">男声1</option>
            <option value="male2">男声2</option>
            <option value="child">儿童</option>
            <option value="elder">老年</option>
          </select>
        </div>
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">语速</label>
          <select v-model="speed" class="w-full p-2 border border-gray-300 rounded">
            <option value="slow">慢速</option>
            <option value="normal">正常</option>
            <option value="fast">快速</option>
          </select>
        </div>
      </div>
      
      <!-- 语音克隆选项 -->
      <div class="mb-6">
        <label class="block text-sm font-medium text-gray-700 mb-2">语音克隆（可选）</label>
        <div class="border border-gray-300 rounded-lg p-4">
          <div class="flex items-center mb-2">
            <input
              type="checkbox"
              v-model="enableVoiceClone"
              id="enableVoiceClone"
              class="h-4 w-4 text-blue-600 border-gray-300 rounded"
            />
            <label for="enableVoiceClone" class="ml-2 block text-sm text-gray-700">
              启用语音克隆
            </label>
          </div>
          
          <div v-if="enableVoiceClone" class="mt-4">
            <label class="block text-sm font-medium text-gray-700 mb-2">上传参考音频</label>
            <div class="border-2 border-dashed border-gray-300 rounded-lg p-4 text-center">
              <input
                type="file"
                ref="audioInput"
                @change="handleAudioUpload"
                accept="audio/*"
                class="hidden"
              />
              <div v-if="!uploadedAudio" class="cursor-pointer" @click="$refs.audioInput.click()">
                <svg class="mx-auto h-8 w-8 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11a7 7 0 01-7 7m0 0a7 7 0 01-7-7m7 7v4m0 0H8m4 0h4m-4-8a3 3 0 01-3-3V5a3 3 0 116 0v6a3 3 0 01-3 3z"/>
                </svg>
                <p class="mt-1 text-sm text-gray-600">点击上传参考音频</p>
                <p class="text-xs text-gray-400">支持MP3、WAV格式，建议10-30秒</p>
              </div>
              <div v-else class="flex items-center justify-between">
                <span class="text-sm text-gray-600">{{ audioFileName }}</span>
                <button
                  @click="removeAudio"
                  class="text-red-500 hover:text-red-700"
                >
                  移除
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 试听按钮 -->
      <div class="flex gap-3 mb-6">
        <button
          @click="previewVoice"
          :disabled="!text.trim()"
          :class="[
            'px-4 py-2 rounded-lg text-sm transition-colors',
            text.trim()
              ? 'bg-green-100 text-green-700 hover:bg-green-200'
              : 'bg-gray-100 text-gray-400 cursor-not-allowed'
          ]"
        >
          试听
        </button>
        <button
          @click="stopPreview"
          class="px-4 py-2 bg-gray-100 text-gray-700 rounded-lg text-sm hover:bg-gray-200"
        >
          停止
        </button>
      </div>
      
      <button
        @click="handleGenerate"
        :disabled="!text.trim()"
        :class="[
          'px-6 py-3 rounded-lg font-medium transition-colors',
          text.trim()
            ? 'bg-blue-600 text-white hover:bg-blue-700'
            : 'bg-gray-300 text-gray-500 cursor-not-allowed'
        ]"
      >
        生成语音
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const props = defineProps({
  toolId: {
    type: String,
    default: 'voice-generate'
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

const emit = defineEmits(['generate', 'preview', 'stop-preview'])

// 数据
const text = ref('')
const voiceStyle = ref('standard')
const voiceType = ref('female1')
const speed = ref('normal')
const enableVoiceClone = ref(false)
const uploadedAudio = ref(null)
const audioFileName = ref('')
const audioInput = ref(null)

// 获取工具名称
const currentToolName = computed(() => {
  return props.toolName || 'AI配音'
})

// 处理音频上传
const handleAudioUpload = (event) => {
  const file = event.target.files[0]
  if (file) {
    uploadedAudio.value = file
    audioFileName.value = file.name
  }
}

// 移除音频
const removeAudio = () => {
  uploadedAudio.value = null
  audioFileName.value = ''
  if (audioInput.value) {
    audioInput.value.value = ''
  }
}

// 试听语音
const previewVoice = () => {
  if (!text.value.trim()) return
  
  const data = {
    text: text.value,
    voiceStyle: voiceStyle.value,
    voiceType: voiceType.value,
    speed: speed.value,
    enableVoiceClone: enableVoiceClone.value,
    audioFile: uploadedAudio.value
  }
  
  emit('preview', data)
}

// 停止试听
const stopPreview = () => {
  emit('stop-preview')
}

// 生成语音
const handleGenerate = () => {
  if (!text.value.trim()) return
  
  const data = {
    text: text.value,
    tool: 'voice-generate',
    toolName: currentToolName.value,
    voiceStyle: voiceStyle.value,
    voiceType: voiceType.value,
    speed: speed.value,
    enableVoiceClone: enableVoiceClone.value,
    audioFile: uploadedAudio.value
  }
  
  emit('generate', data)
}
</script>

<style scoped>
.voice-generate-tool {
  width: 100%;
}
</style>