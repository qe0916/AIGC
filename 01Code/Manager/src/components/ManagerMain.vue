<template>
  <main class="manager-main">
    <div class="main-content">
      <!-- 常用应用板块 -->
      <section class="dashboard-section">
        <div class="section-header">
          <h2 class="section-title">常用应用</h2>
          <p class="section-subtitle">快速访问常用管理功能</p>
        </div>
        <div class="apps-grid">
          <button class="app-card" @click="handleAppClick('publish-notice')">
            <div class="app-icon publish">📢</div>
            <h3 class="app-title">发布通知</h3>
            <p class="app-desc">向平台用户发送系统通知</p>
          </button>
          
          <button class="app-card" @click="handleAppClick('resource-publish')">
            <div class="app-icon resource">📁</div>
            <h3 class="app-title">资源发布</h3>
            <p class="app-desc">发布和管理平台资源</p>
          </button>
          
          <button class="app-card" @click="handleAppClick('resource-audit')">
            <div class="app-icon audit">✅</div>
            <h3 class="app-title">资源审核</h3>
            <p class="app-desc">审核用户提交的资源</p>
          </button>
        </div>
      </section>
      
      <!-- 空板块1 -->
      <section class="dashboard-section">
        <div class="section-header">
          <h2 class="section-title">系统概览</h2>
          <p class="section-subtitle">平台运行状态与数据统计</p>
        </div>
        <div class="empty-panel">
          <div class="empty-content">
            <span class="empty-icon">📊</span>
            <p class="empty-text">系统概览内容将在此显示</p>
            <p class="empty-hint">这里可以展示系统统计数据、图表等</p>
          </div>
        </div>
      </section>
      
      <!-- 空板块2 -->
      <section class="dashboard-section">
        <div class="section-header">
          <h2 class="section-title">最近活动</h2>
          <p class="section-subtitle">平台用户最近的操作记录</p>
        </div>
        <div class="empty-panel">
          <div class="empty-content">
            <span class="empty-icon">📝</span>
            <p class="empty-text">最近活动内容将在此显示</p>
            <p class="empty-hint">这里可以展示用户操作日志、系统事件等</p>
          </div>
        </div>
      </section>
    </div>
  </main>
</template>

<script setup>
const handleAppClick = (app) => {
  // 处理应用点击事件（暂时不做具体页面）
  console.log(`点击了应用: ${app}`)
  
  // 这里可以添加路由跳转逻辑
  // 例如：router.push(`/${app}`)
}
</script>

<style scoped>
.manager-main {
  flex: 1;
  overflow-y: auto;
  padding: 24px;
}

.main-content {
  max-width: 1200px;
  margin: 0 auto;
}

.dashboard-section {
  margin-bottom: 32px;
  background-color: #f8fafc; /* 接近白色的浅蓝色 */
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.section-header {
  margin-bottom: 24px;
}

.section-title {
  font-size: 20px;
  font-weight: 600;
  color: #334155;
  margin: 0 0 8px 0;
}

.section-subtitle {
  font-size: 14px;
  color: #64748b;
  margin: 0;
}

.apps-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
}

.app-card {
  background-color: white;
  border-radius: 12px;
  padding: 24px 20px;
  text-align: center;
  border: 1px solid #e2e8f0;
  cursor: pointer;
  transition: all 0.3s ease;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.app-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
  border-color: #cbd5e1;
}

.app-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  margin-bottom: 16px;
}

.app-icon.publish {
  background-color: #fef3c7; /* 黄色 */
  color: #d97706;
}

.app-icon.resource {
  background-color: #dbeafe; /* 蓝色 */
  color: #1d4ed8;
}

.app-icon.audit {
  background-color: #dcfce7; /* 绿色 */
  color: #15803d;
}

.app-title {
  font-size: 16px;
  font-weight: 600;
  color: #334155;
  margin: 0 0 8px 0;
}

.app-desc {
  font-size: 13px;
  color: #64748b;
  margin: 0;
  line-height: 1.4;
}

.empty-panel {
  background-color: white;
  border-radius: 12px;
  padding: 40px 20px;
  border: 2px dashed #e2e8f0;
  text-align: center;
}

.empty-content {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 16px;
  opacity: 0.6;
}

.empty-text {
  font-size: 16px;
  font-weight: 500;
  color: #475569;
  margin: 0 0 8px 0;
}

.empty-hint {
  font-size: 14px;
  color: #94a3b8;
  margin: 0;
}
</style>