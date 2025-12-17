<template>
  <div class="home-container">
    <!-- 左侧侧边栏 -->
    <Sidebar />
    
    <!-- 右侧欢迎区域 -->
    <div class="home-content">
      <div class="welcome-card">
        <h1>✨ 多学科创作流程平台</h1>
        <p>选择左侧学科和步骤，开始你的创作之旅～</p>
        <div class="subject-preview">
          <el-row :gutter="20">
            <el-col :span="8">
              <el-card @click="$router.push('/create/产品设计')" class="subject-card">
                <i class="el-icon-box"></i>
                <h3>产品设计</h3>
                <p>功能梳理 → 灵感生成 → 三维建模</p>
              </el-card>
            </el-col>
            <el-col :span="8">
              <el-card @click="$router.push('/create/室内设计')" class="subject-card">
                <i class="el-icon-building"></i>
                <h3>室内设计</h3>
                <p>户型规划 → 风格定位 → 效果渲染</p>
              </el-card>
            </el-col>
            <el-col :span="8">
              <el-card @click="$router.push('/create/服装设计')" class="subject-card">
                <i class="el-icon-user"></i>
                <h3>服装设计</h3>
                <p>款式设计 → 面料选择 → 效果预览</p>
              </el-card>
            </el-col>
          </el-row>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
// 引入侧边栏组件
import Sidebar from '../../components/aigc/Sidebar.vue'
</script>

<style scoped>
.home-container {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
}

/* 右侧内容区 */
.home-content {
  flex: 1;
  padding: 40px;
  overflow-y: auto;
}

.welcome-card {
  background-color: #282838;
  border-radius: 12px;
  padding: 30px;
  color: #fff;
  height: 100%;
}

.welcome-card h1 {
  font-size: 28px;
  margin-bottom: 15px;
  color: #42b983;
}

.welcome-card p {
  font-size: 16px;
  color: #ccc;
  margin-bottom: 30px;
}

/* 学科预览卡片 */
.subject-preview {
  margin-top: 20px;
}

.subject-card {
  height: 180px;
  background-color: #333344;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.subject-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.3);
}

.subject-card i {
  font-size: 36px;
  color: #42b983;
  margin-bottom: 15px;
}

.subject-card h3 {
  font-size: 18px;
  margin-bottom: 10px;
}

.subject-card p {
  font-size: 12px;
  color: #aaa;
  margin: 0;
}
</style>