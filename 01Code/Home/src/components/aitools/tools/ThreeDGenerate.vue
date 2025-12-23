<template>
  <div class="three-d-generate-tool">
    <!-- 3D生成没有子分类 -->
    <div class="mb-6">
      <h2 class="text-xl font-semibold text-gray-800">3D生成</h2>
      <p class="text-gray-600 mt-1">3D模型与场景生成</p>
    </div>
    
    <!-- 工具主界面 -->
    <div class="bg-white rounded-lg shadow p-6">
      <div class="mb-4">
        <textarea
          v-model="prompt"
          class="w-full h-32 p-4 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-blue-500"
          placeholder="描述您想要生成的3D模型或场景..."
        ></textarea>
      </div>
      
      <!-- 参数设置 -->
      <div class="grid grid-cols-1 md:grid-cols-2 gap-4 mb-6">
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">模型类型</label>
          <select v-model="modelType" class="w-full p-2 border border-gray-300 rounded">
            <option value="character">角色</option>
            <option value="object">物体</option>
            <option value="scene">场景</option>
            <option value="architecture">建筑</option>
            <option value="vehicle">载具</option>
          </select>
        </div>
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">模型格式</label>
          <select v-model="modelFormat" class="w-full p-2 border border-gray-300 rounded">
            <option value="obj">OBJ</option>
            <option value="fbx">FBX</option>
            <option value="glb">GLB</option>
            <option value="stl">STL</option>
          </select>
        </div>
      </div>
      
      <div class="mb-6">
        <label class="block text-sm font-medium text-gray-700 mb-2">模型复杂度</label>
        <div class="flex gap-2">
          <button
            v-for="complexityOption in complexityOptions"
            :key="complexityOption.value"
            @click="complexity = complexityOption.value"
            :class="[
              'px-4 py-2 rounded-lg text-sm transition-colors',
              complexity === complexityOption.value
                ? 'bg-blue-100 text-blue-700 border border-blue-300'
                : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
            ]"
          >
            {{ complexityOption.label }}
          </button>
        </div>
      </div>
      
      <div class="flex items-center mb-6">
        <input
          type="checkbox"
          v-model="includeTextures"
          id="includeTextures"
          class="h-4 w-4 text-blue-600 border-gray-300 rounded"
        />
        <label for="includeTextures" class="ml-2 block text-sm text-gray-700">
          包含材质纹理
        </label>
      </div>
      
      <button
        @click="handleGenerate"
        class="px-6 py-3 bg-blue-600 text-white rounded-lg hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
      >
        生成3D模型
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const props = defineProps({
  toolId: {
    type: String,
    default: '3d-generate'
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
const modelType = ref('object')
const modelFormat = ref('glb')
const complexity = ref('medium')
const includeTextures = ref(true)

// 复杂度选项
const complexityOptions = [
  { value: 'low', label: '低模' },
  { value: 'medium', label: '中模' },
  { value: 'high', label: '高模' }
]

// 获取工具名称
const currentToolName = computed(() => {
  return props.toolName || '3D生成'
})

// 生成3D模型
const handleGenerate = () => {
  if (!prompt.value.trim()) return
  
  const data = {
    prompt: prompt.value,
    tool: '3d-generate',
    toolName: currentToolName.value,
    modelType: modelType.value,
    modelFormat: modelFormat.value,
    complexity: complexity.value,
    includeTextures: includeTextures.value
  }
  
  emit('generate', data)
}
</script>

<style scoped>
.three-d-generate-tool {
  width: 100%;
}
</style>