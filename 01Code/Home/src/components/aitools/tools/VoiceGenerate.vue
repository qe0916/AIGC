<template>
  <div class="voice-generate-tool">
    <!-- 主内容区 -->
    <div class="bg-white rounded-lg shadow">
      <!-- 模式切换 -->
      <div class="p-6 border-b border-gray-200">
        <div class="flex items-center justify-between mb-6">
          <div class="flex items-center space-x-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">选择引擎</label>
              <select v-model="selectedEngine" class="w-48 p-2 border border-gray-300 rounded-lg">
                <option value="google-tts">Google TTS</option>
                <option value="azure-tts">Azure TTS</option>
                <option value="amazon-polly">Amazon Polly</option>
                <option value="elevenlabs">ElevenLabs</option>
                <option value="openai-tts">OpenAI TTS</option>
              </select>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">质量等级</label>
              <select v-model="selectedQuality" class="w-32 p-2 border border-gray-300 rounded-lg">
                <option value="standard">标准</option>
                <option value="hd">高清</option>
                <option value="studio">工作室</option>
              </select>
            </div>
          </div>
          <div class="text-right">
            <div class="text-sm text-gray-600">预计消耗算力</div>
            <div class="text-lg font-semibold text-blue-600">{{ calculatePowerCost() }} 算力</div>
            <button 
              @click="showCostDetail = !showCostDetail"
              class="text-sm text-blue-500 hover:text-blue-700"
            >
              查看明细
            </button>
          </div>
        </div>
        
        <!-- 模式切换选项卡 -->
        <div class="flex space-x-2 mb-4">
          <button
            v-for="mode in voiceModes"
            :key="mode.id"
            @click="selectedMode = mode.id"
            :class="[
              'px-4 py-2 rounded-lg text-sm font-medium transition-colors',
              selectedMode === mode.id
                ? 'bg-blue-600 text-white'
                : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
            ]"
          >
            {{ mode.name }}
          </button>
        </div>
      </div>
      
      <!-- 参数面板 -->
      <div class="p-6">
        <div class="grid grid-cols-1 lg:grid-cols-2 gap-8">
          <!-- 左侧参数面板 -->
          <div>
            <!-- 文本输入区 -->
            <div class="mb-6">
              <div class="flex justify-between items-center mb-2">
                <label class="text-sm font-medium text-gray-700">输入文本</label>
                <div class="flex items-center space-x-2">
                  <button
                    @click="clearText"
                    class="text-sm text-gray-500 hover:text-gray-700"
                  >
                    清空
                  </button>
                  <button
                    @click="importText"
                    class="text-sm text-blue-500 hover:text-blue-700 flex items-center"
                  >
                    <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 16a4 4 0 01-.88-7.903A5 5 0 1115.9 6L16 6a5 5 0 011 9.9M15 13l-3-3m0 0l-3 3m3-3v12"/>
                    </svg>
                    导入文本
                  </button>
                </div>
              </div>
              <div class="relative">
                <textarea
                  v-model="text"
                  rows="8"
                  class="w-full p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
                  placeholder="请输入需要转换为语音的文本..."
                  @input="updateTextStats"
                ></textarea>
                <div class="absolute bottom-2 right-2 text-xs text-gray-500">
                  {{ textLength }} 字
                </div>
              </div>
              
              <!-- 文本模板 -->
              <div class="mt-3">
                <div class="flex justify-between items-center mb-2">
                  <span class="text-sm text-gray-600">文本模板</span>
                  <button
                    @click="refreshTemplates"
                    class="text-sm text-blue-500 hover:text-blue-700 flex items-center"
                  >
                    <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"/>
                    </svg>
                    刷新
                  </button>
                </div>
                <div class="flex flex-wrap gap-2">
                  <button
                    v-for="(template, index) in textTemplates"
                    :key="index"
                    @click="useTemplate(template)"
                    class="px-3 py-1.5 bg-gray-100 hover:bg-gray-200 text-gray-700 rounded-full text-sm transition-colors"
                  >
                    {{ template.title }}
                  </button>
                </div>
              </div>
            </div>
            
            <!-- 简单模式参数 -->
            <div v-if="selectedMode === 'simple'" class="mb-6 space-y-4">
              <!-- 音色选择 -->
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">音色</label>
                <div class="grid grid-cols-2 sm:grid-cols-3 gap-2">
                  <button
                    v-for="voice in simpleVoices"
                    :key="voice.value"
                    @click="simpleVoice = voice.value"
                    :class="[
                      'px-3 py-2 rounded-lg text-sm font-medium transition-colors flex items-center',
                      simpleVoice === voice.value
                        ? 'bg-blue-100 text-blue-700 border border-blue-200'
                        : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                    ]"
                  >
                    <svg class="w-4 h-4 mr-2" fill="currentColor" viewBox="0 0 24 24" v-if="voice.gender === 'female'">
                      <path d="M12 2C9.38 2 7.25 4.13 7.25 6.75c0 2.57 2.01 4.65 4.63 4.74.08-.01.16-.01.22 0h.07a4.738 4.738 0 004.58-4.74C16.75 4.13 14.62 2 12 2zM17.08 14.15c-2.79-1.86-7.34-1.86-10.15 0-1.27.85-1.97 2-1.97 3.23s.7 2.37 1.96 3.21C8.32 21.53 10.16 22 12 22s3.68-.47 5.08-1.41c1.26-.85 1.96-2 1.96-3.23-.01-1.23-.7-2.38-1.96-3.21z"/>
                    </svg>
                    <svg class="w-4 h-4 mr-2" fill="currentColor" viewBox="0 0 24 24" v-if="voice.gender === 'male'">
                      <path d="M12 2C9.38 2 7.25 4.13 7.25 6.75c0 2.57 2.01 4.65 4.63 4.74.08-.01.16-.01.22 0h.07a4.738 4.738 0 004.58-4.74C16.75 4.13 14.62 2 12 2zM20.59 22H3.41c-.89 0-1.34-1.08-.71-1.71l3.17-3.17c.62-.62 1.47-.97 2.35-.97h7.56c.88 0 1.73.35 2.35.97l3.17 3.17c.63.63.18 1.71-.71 1.71z"/>
                    </svg>
                    {{ voice.label }}
                  </button>
                </div>
              </div>
              
              <!-- 风格选择 -->
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">风格</label>
                <div class="flex flex-wrap gap-2">
                  <button
                    v-for="style in simpleStyles"
                    :key="style.value"
                    @click="simpleStyle = style.value"
                    :class="[
                      'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                      simpleStyle === style.value
                        ? 'bg-blue-100 text-blue-700 border border-blue-200'
                        : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                    ]"
                  >
                    {{ style.label }}
                  </button>
                </div>
              </div>
              
              <!-- 语速和音调 -->
              <div class="grid grid-cols-2 gap-4">
                <div>
                  <label class="block text-sm font-medium text-gray-700 mb-2">
                    语速
                    <span class="ml-1 text-sm font-normal text-gray-500">{{ simpleSpeed }}%</span>
                  </label>
                  <input
                    type="range"
                    v-model="simpleSpeed"
                    min="50"
                    max="150"
                    step="10"
                    class="w-full h-2 bg-gray-200 rounded-lg appearance-none cursor-pointer"
                  />
                  <div class="flex justify-between text-xs text-gray-500 mt-1">
                    <span>慢</span>
                    <span>正常</span>
                    <span>快</span>
                  </div>
                </div>
                <div>
                  <label class="block text-sm font-medium text-gray-700 mb-2">
                    音调
                    <span class="ml-1 text-sm font-normal text-gray-500">{{ simplePitch }}%</span>
                  </label>
                  <input
                    type="range"
                    v-model="simplePitch"
                    min="80"
                    max="120"
                    step="5"
                    class="w-full h-2 bg-gray-200 rounded-lg appearance-none cursor-pointer"
                  />
                  <div class="flex justify-between text-xs text-gray-500 mt-1">
                    <span>低沉</span>
                    <span>正常</span>
                    <span>高亢</span>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 高级模式参数 -->
            <div v-if="selectedMode === 'advanced'" class="mb-6 space-y-4">
              <!-- 高级音色选择 -->
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">高级音色</label>
                <div class="grid grid-cols-2 md:grid-cols-3 gap-3">
                  <div
                    v-for="voice in advancedVoices"
                    :key="voice.id"
                    @click="advancedVoice = voice.id"
                    :class="[
                      'border rounded-lg p-3 cursor-pointer transition-all',
                      advancedVoice === voice.id
                        ? 'border-blue-500 bg-blue-50'
                        : 'border-gray-200 hover:border-gray-300'
                    ]"
                  >
                    <div class="flex items-center mb-2">
                      <div class="w-8 h-8 rounded-full bg-gray-100 flex items-center justify-center mr-2">
                        <svg class="w-4 h-4 text-gray-600" fill="currentColor" viewBox="0 0 24 24">
                          <path d="M12 2C9.38 2 7.25 4.13 7.25 6.75c0 2.57 2.01 4.65 4.63 4.74.08-.01.16-.01.22 0h.07a4.738 4.738 0 004.58-4.74C16.75 4.13 14.62 2 12 2z"/>
                        </svg>
                      </div>
                      <div>
                        <div class="text-sm font-medium">{{ voice.name }}</div>
                        <div class="text-xs text-gray-500">{{ voice.language }}</div>
                      </div>
                    </div>
                    <div class="text-xs text-gray-600">{{ voice.description }}</div>
                  </div>
                </div>
              </div>
              
              <!-- 语音克隆 -->
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">语音克隆</label>
                <div class="border border-gray-300 rounded-lg p-4">
                  <div class="flex items-center mb-3">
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
                  
                  <div v-if="enableVoiceClone" class="space-y-4">
                    <!-- 上传参考音频 -->
                    <div>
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
                          <p class="text-xs text-gray-400">支持MP3、WAV格式，建议10-60秒</p>
                        </div>
                        <div v-else class="space-y-2">
                          <div class="flex items-center justify-between">
                            <span class="text-sm text-gray-600">{{ audioFileName }}</span>
                            <button
                              @click="removeAudio"
                              class="text-red-500 hover:text-red-700 text-sm"
                            >
                              移除
                            </button>
                          </div>
                          <!-- 音频预览 -->
                          <div class="flex items-center justify-center mt-2">
                            <button
                              @click="previewUploadedAudio"
                              class="px-3 py-1 bg-gray-100 text-gray-700 rounded text-sm hover:bg-gray-200 flex items-center"
                            >
                              <svg class="w-4 h-4 mr-1" fill="currentColor" viewBox="0 0 24 24">
                                <path d="M8 5v14l11-7z"/>
                              </svg>
                              试听
                            </button>
                          </div>
                        </div>
                      </div>
                    </div>
                    
                    <!-- 克隆相似度 -->
                    <div>
                      <label class="block text-sm font-medium text-gray-700 mb-2">
                        克隆相似度
                        <span class="ml-1 text-sm font-normal text-gray-500">{{ cloneSimilarity }}%</span>
                      </label>
                      <input
                        type="range"
                        v-model="cloneSimilarity"
                        min="50"
                        max="100"
                        step="5"
                        class="w-full h-2 bg-gray-200 rounded-lg appearance-none cursor-pointer"
                      />
                      <div class="flex justify-between text-xs text-gray-500 mt-1">
                        <span>自然</span>
                        <span>平衡</span>
                        <span>高仿</span>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
              
              <!-- 高级参数 -->
              <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label class="block text-sm font-medium text-gray-700 mb-2">语速 (词/分钟)</label>
                  <input
                    type="number"
                    v-model="advancedSpeed"
                    min="80"
                    max="300"
                    class="w-full p-2 border border-gray-300 rounded-lg"
                  />
                </div>
                <div>
                  <label class="block text-sm font-medium text-gray-700 mb-2">音高 (Hz)</label>
                  <input
                    type="number"
                    v-model="advancedPitch"
                    min="80"
                    max="300"
                    class="w-full p-2 border border-gray-300 rounded-lg"
                  />
                </div>
              </div>
              
              <!-- 情感表达 -->
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">情感表达</label>
                <div class="flex flex-wrap gap-2">
                  <button
                    v-for="emotion in emotions"
                    :key="emotion.value"
                    @click="advancedEmotion = emotion.value"
                    :class="[
                      'px-3 py-1.5 rounded-full text-sm font-medium transition-colors',
                      advancedEmotion === emotion.value
                        ? 'bg-blue-100 text-blue-700 border border-blue-200'
                        : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                    ]"
                  >
                    {{ emotion.label }}
                  </button>
                </div>
              </div>
            </div>
            
            <!-- 输出设置 -->
            <div class="mb-6">
              <label class="block text-sm font-medium text-gray-700 mb-2">输出格式</label>
              <div class="flex space-x-2">
                <button
                  v-for="format in outputFormats"
                  :key="format.value"
                  @click="outputFormat = format.value"
                  :class="[
                    'px-4 py-2 rounded-lg text-sm transition-colors',
                    outputFormat === format.value
                      ? 'bg-blue-100 text-blue-700 border border-blue-300'
                      : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                  ]"
                >
                  {{ format.label }}
                </button>
              </div>
            </div>
          </div>
          
          <!-- 右侧生成按钮区域 -->
          <div class="flex flex-col justify-between">
            <div>
              <!-- 预览区域 -->
              <div class="bg-blue-50 border border-blue-200 rounded-lg p-4 mb-6">
                <h4 class="font-medium text-blue-800 mb-2">试听预览</h4>
                <div class="space-y-3">
                  <div>
                    <div class="flex justify-between text-sm text-blue-700 mb-1">
                      <span>预计时长</span>
                      <span class="font-medium">{{ estimatedDuration }}秒</span>
                    </div>
                    <div class="w-full h-2 bg-blue-100 rounded-full overflow-hidden">
                      <div 
                        class="h-full bg-blue-500 rounded-full"
                        :style="{ width: `${Math.min(estimatedDuration / 60 * 100, 100)}%` }"
                      ></div>
                    </div>
                  </div>
                  
                  <div class="flex space-x-2">
                    <button
                      @click="previewVoice"
                      :disabled="!text.trim()"
                      :class="[
                        'flex-1 px-4 py-2 rounded-lg text-sm font-medium transition-colors flex items-center justify-center',
                        text.trim()
                          ? 'bg-green-100 text-green-700 hover:bg-green-200 border border-green-200'
                          : 'bg-gray-100 text-gray-400 cursor-not-allowed'
                      ]"
                    >
                      <svg class="w-4 h-4 mr-2" fill="currentColor" viewBox="0 0 24 24">
                        <path d="M8 5v14l11-7z"/>
                      </svg>
                      试听
                    </button>
                    <button
                      @click="stopPreview"
                      class="px-4 py-2 bg-gray-100 text-gray-700 rounded-lg text-sm hover:bg-gray-200"
                    >
                      <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 10a1 1 0 011-1h4a1 1 0 011 1v4a1 1 0 01-1 1h-4a1 1 0 01-1-1v-4z"/>
                      </svg>
                    </button>
                  </div>
                </div>
              </div>
              
              <!-- 生成提示 -->
              <div class="bg-gray-50 border border-gray-200 rounded-lg p-4 mb-6">
                <h4 class="font-medium text-gray-800 mb-2">生成提示</h4>
                <ul class="text-sm text-gray-600 space-y-1">
                  <li v-if="selectedMode === 'simple'">• 文本越清晰，生成效果越好</li>
                  <li v-if="selectedMode === 'simple'">• 可以适当添加标点控制停顿</li>
                  <li v-if="selectedMode === 'advanced'">• 上传清晰音频可获得更好克隆效果</li>
                  <li v-if="selectedMode === 'advanced'">• 情感表达可使语音更自然</li>
                  <li>• 长文本生成时间较长，请耐心等待</li>
                </ul>
              </div>
            </div>
            
            <!-- 生成按钮 -->
            <button
              @click="handleGenerate"
              :disabled="isGenerating || !text.trim()"
              :class="[
                'w-full px-6 py-4 rounded-lg font-medium transition-colors flex items-center justify-center',
                isGenerating
                  ? 'bg-gray-400 text-white cursor-not-allowed'
                  : !text.trim()
                  ? 'bg-gray-300 text-gray-500 cursor-not-allowed'
                  : 'bg-blue-600 text-white hover:bg-blue-700'
              ]"
            >
              <svg v-if="isGenerating" class="animate-spin -ml-1 mr-3 h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
              </svg>
              {{ isGenerating ? '生成中...' : '生成语音' }}
            </button>
            
            <div class="mt-4 text-sm text-gray-500">
              <p>语音生成时间较短，请耐心等待</p>
              <p class="text-xs mt-1">生成任务将提交到队列，参数不会清空</p>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 算力消耗明细对话框 -->
    <div v-if="showCostDetail" class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
      <div class="bg-white rounded-lg shadow-xl w-full max-w-md mx-4">
        <div class="p-6">
          <div class="flex justify-between items-center mb-4">
            <h3 class="text-lg font-medium text-gray-900">算力消耗明细</h3>
            <button @click="showCostDetail = false" class="text-gray-400 hover:text-gray-500">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/>
              </svg>
            </button>
          </div>
          <div class="space-y-3">
            <div class="flex justify-between">
              <span class="text-gray-600">引擎使用</span>
              <span class="font-medium">{{ costDetails.engine }} 算力</span>
            </div>
            <div class="flex justify-between">
              <span class="text-gray-600">文本长度</span>
              <span class="font-medium">{{ costDetails.textLength }} 算力</span>
            </div>
            <div v-if="selectedMode === 'advanced'" class="flex justify-between">
              <span class="text-gray-600">高级参数</span>
              <span class="font-medium">{{ costDetails.advanced }} 算力</span>
            </div>
            <div v-if="enableVoiceClone" class="flex justify-between">
              <span class="text-gray-600">语音克隆</span>
              <span class="font-medium">{{ costDetails.clone }} 算力</span>
            </div>
            <div class="border-t border-gray-200 pt-3 mt-3">
              <div class="flex justify-between text-lg font-semibold">
                <span>总计</span>
                <span class="text-blue-600">{{ calculatePowerCost() }} 算力</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'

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
const selectedMode = ref('simple')
const selectedEngine = ref('google-tts')
const selectedQuality = ref('standard')
const isGenerating = ref(false)
const showCostDetail = ref(false)

// 文本相关
const text = ref('')
const textLength = computed(() => text.value.length)

// 简单模式
const simpleVoice = ref('female1')
const simpleStyle = ref('standard')
const simpleSpeed = ref(100)
const simplePitch = ref(100)

// 高级模式
const advancedVoice = ref('voice1')
const enableVoiceClone = ref(false)
const uploadedAudio = ref(null)
const audioFileName = ref('')
const audioInput = ref(null)
const cloneSimilarity = ref(80)
const advancedSpeed = ref(150)
const advancedPitch = ref(220)
const advancedEmotion = ref('neutral')

// 输出设置
const outputFormat = ref('mp3')

// 模式选项
const voiceModes = [
  { id: 'simple', name: '简单模式' },
  { id: 'advanced', name: '高级模式' }
]

// 简单模式音色
const simpleVoices = [
  { value: 'female1', label: '女声1', gender: 'female' },
  { value: 'female2', label: '女声2', gender: 'female' },
  { value: 'male1', label: '男声1', gender: 'male' },
  { value: 'male2', label: '男声2', gender: 'male' },
  { value: 'child', label: '儿童', gender: 'child' },
  { value: 'elder', label: '老年', gender: 'elder' }
]

// 简单模式风格
const simpleStyles = [
  { value: 'standard', label: '标准' },
  { value: 'story', label: '讲故事' },
  { value: 'news', label: '新闻播报' },
  { value: 'commercial', label: '广告宣传' },
  { value: 'emotional', label: '情感丰富' }
]

// 高级模式音色
const advancedVoices = [
  { id: 'voice1', name: '美式女声', language: '英语(美国)', description: '清晰、专业' },
  { id: 'voice2', name: '英式男声', language: '英语(英国)', description: '优雅、沉稳' },
  { id: 'voice3', name: '中文女声', language: '中文', description: '自然、流畅' },
  { id: 'voice4', name: '中文男声', language: '中文', description: '有力、自信' },
  { id: 'voice5', name: '日语女声', language: '日语', description: '温柔、亲切' },
  { id: 'voice6', name: '韩语女声', language: '韩语', description: '甜美、活泼' }
]

// 情感选项
const emotions = [
  { value: 'neutral', label: '中性' },
  { value: 'happy', label: '快乐' },
  { value: 'sad', label: '悲伤' },
  { value: 'angry', label: '愤怒' },
  { value: 'fearful', label: '恐惧' },
  { value: 'excited', label: '兴奋' },
  { value: 'calm', label: '平静' }
]

// 输出格式
const outputFormats = [
  { value: 'mp3', label: 'MP3' },
  { value: 'wav', label: 'WAV' },
  { value: 'ogg', label: 'OGG' },
  { value: 'flac', label: 'FLAC' }
]

// 文本模板
const textTemplates = ref([
  { title: '新闻报道', content: '今天上午，市长在新闻发布会上宣布了新的城市发展规划。该规划旨在改善市民生活质量，促进经济可持续发展。' },
  { title: '产品广告', content: '全新一代智能手表，24小时健康监测，超长续航30天。现在购买享受限时优惠，立即行动，数量有限！' },
  { title: '故事开场', content: '很久很久以前，在一个遥远的王国里，住着一位美丽的公主。她有着金色的长发和碧蓝的眼睛，每个人都为她的美貌倾倒。' },
  { title: '欢迎致辞', content: '尊敬的各位来宾，女士们、先生们，大家晚上好！欢迎来到今晚的慈善晚会。感谢各位的光临和支持。' },
  { title: '教育解说', content: '光合作用是植物利用光能将二氧化碳和水转化为有机物和氧气的过程。这是地球上最重要的生物化学过程之一。' }
])

// 预计时长
const estimatedDuration = computed(() => {
  const baseDuration = 1 // 基础时长
  const wordDuration = textLength.value / 8 // 每8个字加1秒
  return Math.min(Math.round(baseDuration + wordDuration), 120) // 最长120秒
})

// 算力消耗明细
const costDetails = computed(() => {
  const engineCost = {
    'google-tts': 10,
    'azure-tts': 15,
    'amazon-polly': 20,
    'elevenlabs': 30,
    'openai-tts': 25
  }
  
  const textLengthCost = Math.min(Math.floor(textLength.value / 10) * 2, 50)
  
  return {
    engine: engineCost[selectedEngine.value] || 15,
    textLength: textLengthCost,
    advanced: selectedMode.value === 'advanced' ? 15 : 0,
    clone: enableVoiceClone.value ? 25 : 0
  }
})

// 计算总算力消耗
const calculatePowerCost = () => {
  const total = Object.values(costDetails.value).reduce((sum, cost) => sum + cost, 0)
  return total
}

// 根据toolId自动设置
watch(() => props.toolId, (newToolId) => {
  console.log('配音工具ID:', newToolId)
}, { immediate: true })

// 更新文本统计
const updateTextStats = () => {
  // 这里可以添加文本分析逻辑
}

// 清空文本
const clearText = () => {
  if (text.value.trim() && !confirm('确定要清空文本吗？')) {
    return
  }
  text.value = ''
}

// 导入文本
const importText = () => {
  const input = document.createElement('input')
  input.type = 'file'
  input.accept = '.txt,.md,.docx'
  input.onchange = (e) => {
    const file = e.target.files[0]
    if (file) {
      const reader = new FileReader()
      reader.onload = (e) => {
        text.value = e.target.result
      }
      reader.readAsText(file)
    }
  }
  input.click()
}

// 刷新模板
const refreshTemplates = () => {
  const newTemplates = [
    { title: '天气预报', content: '今天白天晴转多云，最高气温25度，最低气温15度。夜间有小雨，请市民外出携带雨具。' },
    { title: '健身指导', content: '今天我们来做一组简单的拉伸运动。首先，双脚与肩同宽，双手向上伸展，感受身体的拉伸。' },
    { title: '餐厅介绍', content: '本餐厅主打地道川菜，麻辣鲜香，回味无穷。推荐菜品：水煮鱼、夫妻肺片、麻婆豆腐。' },
    { title: '旅游指南', content: '欢迎来到美丽的丽江古城。这里有着悠久的历史和独特的纳西文化，是您放松身心的理想之地。' }
  ]
  textTemplates.value = newTemplates
}

// 使用模板
const useTemplate = (template) => {
  text.value = template.content
}

// 处理音频上传
const handleAudioUpload = (event) => {
  const file = event.target.files[0]
  if (file) {
    // 检查文件类型
    const allowedTypes = ['audio/mpeg', 'audio/wav', 'audio/ogg', 'audio/flac']
    if (!allowedTypes.includes(file.type)) {
      alert('只支持MP3、WAV、OGG、FLAC格式的音频文件')
      return
    }
    
    // 检查文件大小（最大10MB）
    const maxSize = 10 * 1024 * 1024 // 10MB
    if (file.size > maxSize) {
      alert('音频文件大小不能超过10MB')
      return
    }
    
    uploadedAudio.value = file
    audioFileName.value = file.name
  }
}

// 预览上传的音频
const previewUploadedAudio = () => {
  if (uploadedAudio.value) {
    alert('音频预览功能开发中')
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
  if (!text.value.trim()) {
    alert('请输入文本')
    return
  }
  
  const data = {
    text: text.value,
    tool: 'voice-generate',
    mode: selectedMode.value,
    engine: selectedEngine.value,
    quality: selectedQuality.value,
    estimatedDuration: estimatedDuration.value,
    powerCost: calculatePowerCost()
  }
  
  // 添加模式特定的参数
  if (selectedMode.value === 'simple') {
    data.voice = simpleVoice.value
    data.style = simpleStyle.value
    data.speed = simpleSpeed.value
    data.pitch = simplePitch.value
  } else {
    data.voice = advancedVoice.value
    data.enableVoiceClone = enableVoiceClone.value
    data.cloneSimilarity = cloneSimilarity.value
    data.speed = advancedSpeed.value
    data.pitch = advancedPitch.value
    data.emotion = advancedEmotion.value
    data.audioFile = uploadedAudio.value
  }
  
  data.outputFormat = outputFormat.value
  
  emit('preview', data)
}

// 停止试听
const stopPreview = () => {
  emit('stop-preview')
}

// 生成语音
const handleGenerate = () => {
  if (!text.value.trim()) {
    alert('请输入文本')
    return
  }
  
  // 验证输入
  if (selectedMode.value === 'advanced' && enableVoiceClone.value && !uploadedAudio.value) {
    alert('请上传参考音频')
    return
  }
  
  isGenerating.value = true
  
  const data = {
    text: text.value,
    tool: 'voice-generate',
    toolName: props.toolName || 'AI配音',
    mode: selectedMode.value,
    engine: selectedEngine.value,
    version: selectedQuality.value,
    estimatedDuration: estimatedDuration.value,
    textLength: textLength.value,
    powerCost: calculatePowerCost()
  }
  
  // 添加模式特定的参数
  if (selectedMode.value === 'simple') {
    data.voiceStyle = simpleStyle.value
    data.voiceType = simpleVoice.value
    data.speed = simpleSpeed.value
    data.pitch = simplePitch.value
  } else {
    data.voiceId = advancedVoice.value
    data.enableVoiceClone = enableVoiceClone.value
    data.cloneSimilarity = cloneSimilarity.value
    data.speed = advancedSpeed.value
    data.pitch = advancedPitch.value
    data.emotion = advancedEmotion.value
    data.audioFile = uploadedAudio.value
    data.audioFileName = audioFileName.value
  }
  
  data.outputFormat = outputFormat.value
  
  // 模拟生成过程
  setTimeout(() => {
    isGenerating.value = false
    emit('generate', data)
    console.log('配音生成参数:', data)
  }, 2000)
}
</script>

<style scoped>
.voice-generate-tool {
  width: 100%;
}

/* 自定义range输入样式 */
input[type="range"] {
  -webkit-appearance: none;
  appearance: none;
  background: transparent;
  cursor: pointer;
}

input[type="range"]::-webkit-slider-track {
  background: #e5e7eb;
  height: 0.5rem;
  border-radius: 0.25rem;
}

input[type="range"]::-webkit-slider-thumb {
  -webkit-appearance: none;
  appearance: none;
  height: 1.25rem;
  width: 1.25rem;
  background-color: #3b82f6;
  border-radius: 50%;
  border: 2px solid white;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  margin-top: -0.375rem;
}

input[type="range"]::-moz-range-track {
  background: #e5e7eb;
  height: 0.5rem;
  border-radius: 0.25rem;
}

input[type="range"]::-moz-range-thumb {
  height: 1.25rem;
  width: 1.25rem;
  background-color: #3b82f6;
  border-radius: 50%;
  border: 2px solid white;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}
</style>