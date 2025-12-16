<!-- src/components/Teacher/PersonalHome.vue -->
<template>
  <div class="personal-home">
    <!-- 1. 个人信息模块 -->
    <el-card class="info-card">
      <div class="info-header">
        <el-avatar class="info-avatar" :size="100" />
        <div class="info-main">
          <div class="info-name-section">
            <h2 class="info-name">{{ userInfo.username }}</h2>
            <el-tag type="primary" size="small" class="info-role">教师</el-tag>
            <!-- 仅我的视角显示编辑按钮 -->
            <el-button 
              v-if="viewMode === 'my'"
              type="primary" 
              size="small" 
              class="edit-btn" 
              icon="Edit" 
              @click="handleOpenEdit"
            >
              编辑资料
            </el-button>
          </div>
          <p class="info-signature">{{ userInfo.signature }}</p>
          <div class="info-org">所属组织：{{ userInfo.organization }}</div>
          <div class="info-stats">
            <div class="stat-item">
              <span class="stat-number">128</span>
              <span class="stat-label">关注</span>
            </div>
            <div class="stat-item">
              <span class="stat-number">2.5k</span>
              <span class="stat-label">粉丝</span>
            </div>
            <div class="stat-item">
              <span class="stat-number">8.3k</span>
              <span class="stat-label">获赞</span>
            </div>
            <div class="stat-item">
              <span class="stat-number">1.2k</span>
              <span class="stat-label">收藏</span>
            </div>
          </div>
        </div>
      </div>
    </el-card>

    <!-- 2. 数据概览：仅我的视角显示 -->
    <el-card v-if="viewMode === 'my'" class="overview-card">
      <template #header>
        <div class="card-header">
          <span>数据概览</span>
        </div>
      </template>
      <div class="overview-grid">
        <!-- 第一组：核心数据 -->
        <div class="overview-item">
          <el-icon class="overview-icon"><VideoCamera /></el-icon>
          <div class="overview-content">
            <div class="overview-number">15</div>
            <div class="overview-label">开设课程</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><Document /></el-icon>
          <div class="overview-content">
            <div class="overview-number">89</div>
            <div class="overview-label">发布资源</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><User /></el-icon>
          <div class="overview-content">
            <div class="overview-number">1256</div>
            <div class="overview-label">管理学生</div>
          </div>
        </div>

        <!-- 第二组：待办数据 -->
        <div class="overview-item">
          <el-icon class="overview-icon"><EditPen /></el-icon>
          <div class="overview-content">
            <div class="overview-number">23</div>
            <div class="overview-label">待批作业</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><Ticket /></el-icon>
          <div class="overview-content">
            <div class="overview-number">8</div>
            <div class="overview-label">待批考试</div>
          </div>
        </div>

        <!-- 第三组：创作数据 -->
        <div class="overview-item">
          <el-icon class="overview-icon"><Picture /></el-icon>
          <div class="overview-content">
            <div class="overview-number">156</div>
            <div class="overview-label">发布作品</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><Cpu /></el-icon>
          <div class="overview-content">
            <div class="overview-number">23</div>
            <div class="overview-label">发布模型</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><DataAnalysis /></el-icon>
          <div class="overview-content">
            <div class="overview-number">45</div>
            <div class="overview-label">发布工作流</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><DocumentCopy /></el-icon>
          <div class="overview-content">
            <div class="overview-number">78</div>
            <div class="overview-label">发布笔记</div>
          </div>
        </div>
      </div>
    </el-card>

    <!-- 3. 我的课堂/TA的课堂 -->
    <el-card class="section-card">
      <template #header>
        <div class="card-header">
          <span>{{ viewMode === 'my' ? '我的课堂' : 'TA的课堂' }}</span>
          <div class="section-controls">
            <el-select v-model="courseSort" size="small" placeholder="排序">
              <el-option label="最新" value="latest" />
              <el-option label="最热" value="hottest" />
            </el-select>
          </div>
        </div>
      </template>
      <div class="course-grid">
        <el-card v-for="(course, index) in courses" :key="index" class="course-item">
          <div class="course-cover">
            <el-image :src="course.cover" fit="cover" />
          </div>
          <div class="course-info">
            <h4 class="course-title">{{ course.title }}</h4>
            <div class="course-meta">
              <span class="course-students"><el-icon><User /></el-icon> {{ course.students }}人学习</span>
              <span class="course-score"><el-icon><Star /></el-icon> {{ course.score }}</span>
            </div>
          </div>
        </el-card>
      </div>
    </el-card>

    <!-- 4. 我的发布/TA的发布 -->
    <el-card class="section-card">
      <template #header>
        <div class="card-header">
          <span>{{ viewMode === 'my' ? '我的发布' : 'TA的发布' }}</span>
          <div class="section-controls">
            <el-tabs v-model="publishTab" size="small" class="publish-tabs">
              <el-tab-pane label="全部" name="all" />
              <el-tab-pane label="作品" name="works" />
              <el-tab-pane label="模型" name="models" />
              <el-tab-pane label="工作流" name="workflows" />
              <el-tab-pane label="笔记" name="notes" />
            </el-tabs>
            <el-select v-model="publishSort" size="small" placeholder="排序">
              <el-option label="最新" value="latest" />
              <el-option label="最热" value="hottest" />
            </el-select>
          </div>
        </div>
      </template>
      
      <!-- 作品子分类：仅作品标签显示 -->
      <el-tabs v-if="publishTab === 'works'" v-model="workType" size="small" class="work-type-tabs">
        <el-tab-pane label="全部" name="all" />
        <el-tab-pane label="图片" name="images" />
        <el-tab-pane label="视频" name="videos" />
        <el-tab-pane label="音乐" name="music" />
        <el-tab-pane label="3D" name="3d" />
      </el-tabs>
      
      <div class="publish-grid">
        <el-card v-for="(publish, index) in publishes" :key="index" class="publish-item">
          <div class="publish-cover">
            <el-image :src="publish.cover" fit="cover" />
          </div>
          <div class="publish-info">
            <h5 class="publish-title">{{ publish.title }}</h5>
            <div class="publish-stats">
              <span class="publish-likes"><el-icon><Star /></el-icon> {{ publish.likes }}</span>
              <span class="publish-comments"><el-icon><ChatDotRound /></el-icon> {{ publish.comments }}</span>
            </div>
          </div>
        </el-card>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, defineProps, defineEmits } from 'vue';
import {
  VideoCamera, Document, User, EditPen, Ticket, Picture, Cpu,
  DataAnalysis, DocumentCopy, Star, ChatDotRound
} from '@element-plus/icons-vue';

// 接收父组件传递的视角模式
const props = defineProps({
  viewMode: {
    type: String,
    default: 'my'
  }
});

// 向父组件发送打开编辑弹窗事件
const emit = defineEmits(['open-edit']);
const handleOpenEdit = () => {
  emit('open-edit');
};

// 用户基础信息
const userInfo = ref({
  username: '小谭',
  signature: '专注于AIGC教育领域，致力于培养未来创新人才',
  organization: '北京大学教育学院'
});

// 课程数据
const courseSort = ref('latest');
const courses = ref([
  { cover: 'https://picsum.photos/300/200?random=1', title: 'AIGC基础课程 - 第1期', students: 120, score: 4.6 },
  { cover: 'https://picsum.photos/300/200?random=2', title: 'AIGC基础课程 - 第2期', students: 140, score: 4.7 },
  { cover: 'https://picsum.photos/300/200?random=3', title: 'AIGC基础课程 - 第3期', students: 160, score: 4.8 },
  { cover: 'https://picsum.photos/300/200?random=4', title: 'AIGC进阶课程 - 第1期', students: 180, score: 4.9 },
  { cover: 'https://picsum.photos/300/200?random=5', title: 'AI绘画实战教程', students: 200, score: 4.7 },
  { cover: 'https://picsum.photos/300/200?random=6', title: 'AI视频创作指南', students: 220, score: 4.8 }
]);

// 发布内容数据
const publishTab = ref('all');
const publishSort = ref('latest');
const workType = ref('all');
const publishes = ref([
  { cover: 'https://picsum.photos/200/200?random=11', title: 'AIGC创作作品 - 1', likes: 60, comments: 6 },
  { cover: 'https://picsum.photos/200/200?random=12', title: 'AIGC创作作品 - 2', likes: 70, comments: 7 },
  { cover: 'https://picsum.photos/200/200?random=13', title: 'AIGC创作作品 - 3', likes: 80, comments: 8 },
  { cover: 'https://picsum.photos/200/200?random=14', title: 'AIGC创作作品 - 4', likes: 90, comments: 9 },
  { cover: 'https://picsum.photos/200/200?random=15', title: 'AIGC创作作品 - 5', likes: 100, comments: 10 },
  { cover: 'https://picsum.photos/200/200?random=16', title: 'AIGC创作作品 - 6', likes: 110, comments: 11 },
  { cover: 'https://picsum.photos/200/200?random=17', title: 'AIGC创作作品 - 7', likes: 120, comments: 12 },
  { cover: 'https://picsum.photos/200/200?random=18', title: 'AIGC创作作品 - 8', likes: 130, comments: 13 },
  { cover: 'https://picsum.photos/200/200?random=19', title: 'AIGC创作作品 - 9', likes: 140, comments: 14 }
]);
</script>

<style scoped>
/* 个人信息卡片 */
.info-card { margin-bottom: 20px; }
.info-header {
  display: flex;
  gap: 30px;
  align-items: flex-start;
}
.info-avatar {
  border: 3px solid #fff;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
.info-main { flex: 1; }
.info-name-section {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 10px;
}
.info-name {
  margin: 0;
  font-size: 24px;
  font-weight: 600;
}
.info-role { margin-right: auto; }
.edit-btn { margin-left: auto; }
.info-signature {
  margin-bottom: 10px;
  color: #666;
}
.info-org {
  margin-bottom: 15px;
  color: #666;
}
.info-stats {
  display: flex;
  gap: 40px;
}
.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
}
.stat-number {
  font-size: 20px;
  font-weight: 600;
  color: #333;
}
.stat-label {
  font-size: 14px;
  color: #666;
  margin-top: 5px;
}

/* 数据概览卡片 */
.overview-card { margin-bottom: 20px; }
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}
.overview-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
  gap: 20px;
}
.overview-item {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 8px;
  transition: all 0.3s ease;
}
.overview-item:hover {
  background-color: #e8f4fd;
  transform: translateY(-2px);
}
.overview-icon {
  font-size: 32px;
  color: #409eff;
}
.overview-content { flex: 1; }
.overview-number {
  font-size: 24px;
  font-weight: 600;
  color: #333;
}
.overview-label {
  font-size: 14px;
  color: #666;
  margin-top: 5px;
}

/* 通用区块样式 */
.section-card { margin-bottom: 20px; }
.section-controls {
  display: flex;
  gap: 10px;
  align-items: center;
}
.publish-tabs { width: auto; }

/* 课程网格 */
.course-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}
.course-item {
  cursor: pointer;
  transition: all 0.3s ease;
}
.course-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}
.course-cover {
  height: 180px;
  overflow: hidden;
  border-radius: 8px 8px 0 0;
}
.course-cover img {
  width: 100%;
  height: 100%;
  transition: transform 0.3s ease;
}
.course-item:hover .course-cover img {
  transform: scale(1.05);
}
.course-info { padding: 15px; }
.course-title {
  margin: 0 0 10px 0;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}
.course-meta {
  display: flex;
  justify-content: space-between;
  color: #666;
  font-size: 14px;
}
.course-students, .course-score {
  display: flex;
  align-items: center;
  gap: 5px;
}

/* 发布内容网格 */
.work-type-tabs {
  margin-bottom: 20px;
  border-bottom: 1px solid #e6e6e6;
}
.publish-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 20px;
}
.publish-item {
  cursor: pointer;
  transition: all 0.3s ease;
}
.publish-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}
.publish-cover {
  height: 180px;
  overflow: hidden;
  border-radius: 8px 8px 0 0;
}
.publish-cover img {
  width: 100%;
  height: 100%;
  transition: transform 0.3s ease;
}
.publish-item:hover .publish-cover img {
  transform: scale(1.05);
}
.publish-info { padding: 15px; }
.publish-title {
  margin: 0 0 10px 0;
  font-size: 14px;
  font-weight: 600;
  color: #333;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}
.publish-stats {
  display: flex;
  justify-content: space-between;
  color: #666;
  font-size: 12px;
}
.publish-likes, .publish-comments {
  display: flex;
  align-items: center;
  gap: 3px;
}
</style>