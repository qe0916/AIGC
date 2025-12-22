<template>
  <div class="left-params-container">
    <!-- 动态切换不同功能的参数面板 -->
    <div v-if="activeTab === 'text2img'" class="params-panel">
      <h4 class="panel-title">文生图参数</h4>
      
      <!-- 正向提示词 -->
      <div class="form-group">
        <label class="form-label">正向提示词</label>
        <textarea 
          v-model="text2imgParams.positivePrompt" 
          class="form-input textarea" 
          rows="4" 
          placeholder="例如：唯美古风，江南水乡，烟雨朦胧，4K超清"
        ></textarea>
      </div>

      <!-- 反向提示词 -->
      <div class="form-group">
        <label class="form-label">反向提示词</label>
        <textarea 
          v-model="text2imgParams.negativePrompt" 
          class="form-input textarea" 
          rows="2" 
          placeholder="例如：模糊，低分辨率，变形"
        ></textarea>
      </div>

      <!-- 图片尺寸 -->
      <div class="form-group">
        <label class="form-label">图片尺寸</label>
        <select v-model="text2imgParams.size" class="form-input">
          <option value="512×512">512×512</option>
          <option value="768×768">768×768</option>
          <option value="1024×1024">1024×1024</option>
          <option value="1920×1080">1920×1080</option>
        </select>
      </div>

      <!-- 生成数量 -->
      <div class="form-group">
        <label class="form-label">生成数量</label>
        <select v-model="text2imgParams.count" class="form-input">
          <option value="1">1张</option>
          <option value="2">2张</option>
          <option value="4">4张</option>
        </select>
      </div>

      <!-- 创作自由度 -->
      <div class="form-group">
        <label class="form-label">创作自由度：{{ text2imgParams.creativity }}%</label>
        <input 
          v-model="text2imgParams.creativity" 
          type="range" 
          class="form-input slider" 
          min="0" 
          max="100" 
          step="1"
        >
      </div>
    </div>

    <!-- 图生图参数面板 -->
    <div v-else-if="activeTab === 'img2img'" class="params-panel">
      <h4 class="panel-title">图生图参数</h4>
      
      <!-- 修改提示词 -->
      <div class="form-group">
        <label class="form-label">修改提示词</label>
        <textarea 
          v-model="img2imgParams.modifyPrompt" 
          class="form-input textarea" 
          rows="3" 
          placeholder="基于参考图的修改描述，例如：将人物服装改为红色，增加光影效果"
        ></textarea>
      </div>

      <!-- 相似度 -->
      <div class="form-group">
        <label class="form-label">与原图相似度：{{ img2imgParams.similarity }}%</label>
        <input 
          v-model="img2imgParams.similarity" 
          type="range" 
          class="form-input slider" 
          min="0" 
          max="100" 
          step="1"
        >
      </div>

      <!-- 输出尺寸 -->
      <div class="form-group">
        <label class="form-label">输出尺寸</label>
        <select v-model="img2imgParams.size" class="form-input">
          <option value="origin">与原图一致</option>
          <option value="512×512">512×512</option>
          <option value="768×768">768×768</option>
        </select>
      </div>
    </div>

    <!-- 超清放大参数面板 -->
    <div v-else-if="activeTab === 'upscale'" class="params-panel">
      <h4 class="panel-title">超清放大参数</h4>
      
      <!-- 放大倍数 -->
      <div class="form-group">
        <label class="form-label">放大倍数</label>
        <select v-model="upscaleParams.multiple" class="form-input">
          <option value="2">2倍</option>
          <option value="4">4倍</option>
          <option value="8">8倍</option>
          <option value="custom">自定义</option>
        </select>
      </div>

      <!-- 自定义倍数（仅当选择自定义时显示） -->
      <div v-if="upscaleParams.multiple === 'custom'" class="form-group">
        <label class="form-label">自定义倍数</label>
        <input 
          v-model="upscaleParams.customMultiple" 
          type="number" 
          class="form-input" 
          min="1" 
          max="10" 
          step="0.5"
        >
      </div>

      <!-- 降噪等级 -->
      <div class="form-group">
        <label class="form-label">降噪等级</label>
        <select v-model="upscaleParams.denoise" class="form-input">
          <option value="none">无降噪</option>
          <option value="light">轻度降噪</option>
          <option value="medium">中度降噪</option>
          <option value="heavy">深度降噪</option>
        </select>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue';

// 接收父组件传递的当前激活标签
const props = defineProps({
  activeTab: {
    type: String,
    default: 'text2img',
    validator: (val) => ['text2img', 'img2img', 'upscale'].includes(val)
  }
});

// 文生图参数
const text2imgParams = ref({
  positivePrompt: '',
  negativePrompt: '',
  size: '512×512',
  count: '1',
  creativity: 70
});

// 图生图参数
const img2imgParams = ref({
  modifyPrompt: '',
  similarity: 80,
  size: 'origin'
});

// 超清放大参数
const upscaleParams = ref({
  multiple: '2',
  customMultiple: 2,
  denoise: 'light'
});

// 监听自定义倍数变化（可选）
watch(
  () => upscaleParams.value.multiple,
  (newVal) => {
    if (newVal !== 'custom') {
      upscaleParams.value.customMultiple = Number(newVal) || 2;
    }
  }
);
</script>

<style scoped>
.left-params-container {
  width: 100%;
  padding: 16px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.params-panel {
  width: 100%;
}

.panel-title {
  font-size: 16px;
  color: #333;
  margin-bottom: 16px;
  font-weight: 500;
  border-bottom: 1px solid #eee;
  padding-bottom: 8px;
}

.form-group {
  margin-bottom: 16px;
}

.form-label {
  display: block;
  font-size: 14px;
  color: #666;
  margin-bottom: 6px;
}

.form-input {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #e5e6eb;
  border-radius: 6px;
  font-size: 14px;
  transition: border-color 0.2s ease;
}

.form-input:focus {
  outline: none;
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.1);
}

.textarea {
  resize: vertical;
  line-height: 1.5;
}

.slider {
  padding: 0;
  height: 6px;
  background: #f5f5f5;
  appearance: none;
}

.slider::-webkit-slider-thumb {
  appearance: none;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  background: #409eff;
  cursor: pointer;
}
</style>