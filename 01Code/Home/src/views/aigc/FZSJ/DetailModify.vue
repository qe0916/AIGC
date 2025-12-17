<template>
  <div class="fashion-page">
    <Sidebar />
    <div class="main-content">
      <StepHeader subject="服装设计" step="细节修改" />
      <div class="detail-panel">
        <h4>当前设计图</h4>
        <!-- 设计图容器：新增类名控制宽度 -->
        <div class="design-img">
          <img src="https://picsum.photos/600/800" alt="设计图" />
        </div>
        <h4>细节调整</h4>
        <el-form inline>
          <el-form-item label="领口样式">
            <el-select v-model="collar" placeholder="选择">
              <el-option label="圆领" value="round"></el-option>
              <el-option label="V领" value="v"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="面料材质">
            <el-select v-model="fabric" placeholder="选择">
              <el-option label="棉麻" value="linen"></el-option>
              <el-option label="丝绸" value="silk"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="图案位置">
            <el-select v-model="pattern" placeholder="选择">
              <el-option label="胸前" value="chest"></el-option>
              <el-option label="袖口" value="cuff"></el-option>
            </el-select>
          </el-form-item>
        </el-form>
        <el-button type="primary" style="margin-top:10px;">应用修改</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref } from 'vue'

const collar = ref('')
const fabric = ref('')
const pattern = ref('')
</script>

<style scoped>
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
/*限制设计图容器宽度 + 居中 */
.design-img {
  margin: 20px 0;
  width: 500px; /* 固定宽度（可按需调整，比如400px） */
  /* 可选：让设计图居中显示 */
  margin-left: auto;
  margin-right: auto;
}
/* 图片适配容器宽度，保持比例 */
.design-img img {
  width: 100%; /* 图片宽度跟随容器 */
  height: auto; /* 高度自动，避免拉伸 */
  border-radius: 8px;
  border: 2px solid #333;
}
.detail-panel {
  background-color: #282838;
  padding: 20px;
  border-radius: 8px;
  margin-top: 20px;
}

/* 可选：调整表单样式，避免挤在一起 */
:deep(.el-form-item) {
  margin-right: 20px;
  margin-bottom: 15px;
}
</style>