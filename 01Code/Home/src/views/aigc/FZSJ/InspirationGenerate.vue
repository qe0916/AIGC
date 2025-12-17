<template>
  <div class="fashion-page">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    <!-- 中间内容区 -->
    <div class="main-content">
      <StepHeader subject="服装设计" step="灵感生成" />
      <div class="inspiration-panel">
        <el-form label-width="80px">
          <el-form-item label="风格方向">
            <el-select v-model="style" placeholder="选择风格">
              <el-option label="复古风" value="retro"></el-option>
              <el-option label="极简风" value="minimalist"></el-option>
              <el-option label="国潮风" value="chinese"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="灵感关键词">
            <el-input v-model="keywords" placeholder="输入关键词（如：水墨、盘扣）"></el-input>
          </el-form-item>
          <el-form-item label="参考素材">
            <el-upload action="#" list-type="picture-card">
              </<i class="el-icon-plus"></</i>
            </el-upload>
          </el-form-item>
        </el-form>
        <el-button type="success" class="generate-btn">生成灵感草图</el-button>
      </div>
    </div>
    <!-- 右侧预览区 -->
    <div class="preview-area">
      <h3>灵感草图预览</h3>
      <div class="preview-placeholder">上传素材后生成</div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref } from 'vue'
const style = ref('')
const keywords = ref('')
</script>

<style scoped>
/* 复用之前的布局样式，只需调整内容区细节 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
}
.main-content {
  flex: 1;
  padding: 20px;
}
.inspiration-panel {
  background-color: #282838;
  padding: 20px;
  border-radius: 8px;
  margin-top: 20px;
}
.generate-btn {
  width: 100%;
  margin-top: 20px;
  padding: 10px;
}
.preview-area {
  width: 400px;
  background-color: #282838;
  padding: 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
.preview-placeholder {
  width: 300px;
  height: 400px;
  background-color: #1e1e2d;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #ccc;
  margin-top: 20px;
}
</style>