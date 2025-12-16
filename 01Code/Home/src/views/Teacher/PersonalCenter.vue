<template>
  <div class="flex flex-col min-h-screen">
    <!-- 复用项目统一导航栏 -->
    <Navbar />
    
    <!-- 内容区：避开导航栏高度（pt-16） + 个人中心主体内容 -->
    <div class="pt-16 flex-1 bg-gray-50">
      <!-- AI助手组件（保留） -->
      <AiAssistant />

      <!-- 个人中心核心内容（提取自原代码，移除重复导航栏） -->
      <div class="personal-center-container px-4 py-6 max-w-full mx-auto">
        <!-- 主体内容区 -->
        <el-container class="main-container">
          <!-- 左侧二级菜单（我的视角显示，访客视角隐藏） -->
          <el-aside 
            v-if="viewMode === 'my'"
            :width="isCollapse ? '60px' : '200px'" 
            class="aside"
            :class="{ 'collapsed': isCollapse }"
          >
            <!-- 用户信息区域（折叠时隐藏） -->
            <div class="user-info" v-show="!isCollapse">
              <el-avatar class="user-avatar" />
              <div class="user-name">
                <span>小谭</span>
                <el-icon class="edit-icon"><Edit /></el-icon>
              </div>
              <div class="user-auth">
                <el-tag size="small">职业认证</el-tag>
                <el-tag size="small">实名认证</el-tag>
              </div>
              <div class="user-data">
                <div>
                  <p>2315</p>
                  <p>我的经验值</p>
                </div>
                <div>
                  <p>1826</p>
                  <p>我的金币</p>
                </div>
              </div>
              <el-card class="sign-card">
                <div class="sign-content">
                  <el-icon><Calendar /></el-icon>
                  <div>
                    <p>签到得金币</p>
                    <el-button type="primary" size="small" class="sign-btn">立即签到</el-button>
                  </div>
                </div>
              </el-card>
            </div>

            <!-- 二级菜单 -->
            <el-menu
              default-active="1"
              class="side-menu"
              :collapse="isCollapse"
              background-color="#fff"
              text-color="#333"
              active-text-color="#ff4d4f"
              :collapse-transition="true"
            >
              <el-menu-item index="1">
                <el-icon><User /></el-icon>
                <template #title>
                  <span>个人主页 <span class="menu-badge">(4)</span></span>
                </template>
              </el-menu-item>
              <el-menu-item index="2">
                <el-icon><VideoCamera /></el-icon>
                <template #title>我的课堂</template>
              </el-menu-item>
              <el-menu-item index="3">
                <el-icon><Document /></el-icon>
                <template #title>我的学堂</template>
              </el-menu-item>
              <el-menu-item index="4">
                <el-icon><Brush /></el-icon>
                <template #title>我的创作 <span class="menu-badge">(6)</span></template>
              </el-menu-item>
              <el-menu-item index="5">
                <el-icon><Upload /></el-icon>
                <template #title>我的发布 <span class="menu-badge">(合计4)</span></template>
              </el-menu-item>
              <el-menu-item index="6">
                <el-icon><Star /></el-icon>
                <template #title>我的收藏 <span class="menu-badge">(1)</span></template>
              </el-menu-item>
              <el-menu-item index="7">
                <el-icon><ChatDotRound /></el-icon>
                <template #title>消息中心 <span class="menu-badge">(1)</span></template>
              </el-menu-item>
            </el-menu>

            <!-- 折叠/展开按钮 -->
            <el-button
              :icon="isCollapse ? 'ArrowRight' : 'ArrowLeft'"
              class="collapse-btn"
              @click="toggleCollapse"
              circle
              :title="isCollapse ? '展开菜单' : '折叠菜单'"
            />
          </el-aside>

          <!-- 右侧内容区 -->
          <el-main class="main-content">
            <!-- 视角切换按钮 -->
            <div class="view-switch">
              <el-radio-group v-model="viewMode" size="small">
                <el-radio-button label="my">我的视角</el-radio-button>
                <el-radio-button label="visitor">访客视角</el-radio-button>
              </el-radio-group>
            </div>

            <!-- 1. 个人信息模块 -->
            <el-card class="info-card">
              <div class="info-header">
                <el-avatar class="info-avatar" :size="100" />
                <div class="info-main">
                  <div class="info-name-section">
                    <h2 class="info-name">小谭</h2>
                    <el-tag type="primary" size="small" class="info-role">教师</el-tag>
                    <el-button v-if="viewMode === 'my'" type="primary" size="small" class="edit-btn" icon="Edit" @click="editDialogVisible = true">
                      编辑资料
                    </el-button>
                  </div>
                  <p class="info-signature">专注于AIGC教育领域，致力于培养未来创新人才</p>
                  <div class="info-org">所属组织：北京大学教育学院</div>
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

            <!-- 2. 数据概览模块（我的视角显示，访客视角隐藏） -->
            <el-card v-if="viewMode === 'my'" class="overview-card">
              <template #header>
                <div class="card-header">
                  <span>数据概览</span>
                </div>
              </template>
              <div class="overview-grid">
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

            <!-- 3. 我的课堂/TA的课堂模块 -->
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
                <el-card v-for="i in 6" :key="i" class="course-item">
                  <div class="course-cover">
                    <el-image :src="`https://picsum.photos/300/200?random=${i}`" fit="cover" />
                  </div>
                  <div class="course-info">
                    <h4 class="course-title">AIGC基础课程 - 第{{ i }}期</h4>
                    <div class="course-meta">
                      <span class="course-students"><el-icon><User /></el-icon> {{ 100 + i * 20 }}人学习</span>
                      <span class="course-score"><el-icon><Star /></el-icon> {{ (4.5 + i * 0.1).toFixed(1) }}</span>
                    </div>
                  </div>
                </el-card>
              </div>
            </el-card>

            <!-- 4. 我的发布/TA的发布模块 -->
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
              
              <!-- 作品分类子标签（仅作品标签显示） -->
              <el-tabs v-if="publishTab === 'works'" v-model="workType" size="small" class="work-type-tabs">
                <el-tab-pane label="全部" name="all" />
                <el-tab-pane label="图片" name="images" />
                <el-tab-pane label="视频" name="videos" />
                <el-tab-pane label="音乐" name="music" />
                <el-tab-pane label="3D" name="3d" />
              </el-tabs>
              
              <div class="publish-grid">
                <el-card v-for="i in 9" :key="i" class="publish-item">
                  <div class="publish-cover">
                    <el-image :src="`https://picsum.photos/200/200?random=${i+10}`" fit="cover" />
                  </div>
                  <div class="publish-info">
                    <h5 class="publish-title">AIGC创作作品 - {{ i }}</h5>
                    <div class="publish-stats">
                      <span class="publish-likes"><el-icon><Star /></el-icon> {{ 50 + i * 10 }}</span>
                      <span class="publish-comments"><el-icon><ChatDotRound /></el-icon> {{ 5 + i }}</span>
                    </div>
                  </div>
                </el-card>
              </div>
            </el-card>
          </el-main>
        </el-container>
      </div>

      <!-- 编辑资料弹窗 -->
      <el-dialog
        v-model="editDialogVisible"
        title="编辑资料"
        width="600px"
      >
        <el-form :model="userForm" label-width="100px">
          <el-form-item label="头像">
            <el-upload
              class="avatar-uploader"
              action="#"
              :show-file-list="false"
              :auto-upload="false"
            >
              <el-avatar class="upload-avatar" :size="100" />
            </el-upload>
          </el-form-item>
          <el-form-item label="用户名">
            <el-input v-model="userForm.username" />
          </el-form-item>
          <el-form-item label="个性签名">
            <el-input v-model="userForm.signature" type="textarea" :rows="2" />
          </el-form-item>
          <el-form-item label="手机号">
            <el-input v-model="userForm.phone" />
          </el-form-item>
          <el-form-item label="微信">
            <el-input v-model="userForm.wechat" />
          </el-form-item>
          <el-form-item label="所属组织">
            <el-input v-model="userForm.organization" />
          </el-form-item>
          <el-form-item label="隐私设置">
            <el-checkbox v-model="userForm.publicFollow">公开关注列表</el-checkbox>
            <el-checkbox v-model="userForm.publicFans" style="margin-left: 20px;">公开粉丝列表</el-checkbox>
          </el-form-item>
          <el-form-item label="密码">
            <el-button type="primary" size="small">修改密码</el-button>
          </el-form-item>
        </el-form>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="editDialogVisible = false">取消</el-button>
            <el-button type="primary" @click="saveUserForm">保存</el-button>
          </span>
        </template>
      </el-dialog>
    </div>

    <!-- 复用项目统一页脚 -->
    <Footer></Footer>
  </div>
</template>

<script setup>
// 导入项目原有组件
import Navbar from '@/components/layout/Navbar.vue'
import AiAssistant from '@/components/layout/AiAssistant.vue'
import Footer from '@/components/layout/Footer.vue'
import { ElMessage } from 'element-plus'
// 导入Element Plus图标
import { ref } from 'vue';
import {
  Search, Plus, Bell, Edit, Calendar, User, VideoCamera, Document, Brush, Upload, Star, 
  ChatDotRound, ArrowRight, ArrowLeft, EditPen, Ticket, Picture, Cpu, DataAnalysis, 
  DocumentCopy
} from '@element-plus/icons-vue';

// 响应式数据
const isCollapse = ref(false); // 左侧菜单是否折叠
const viewMode = ref('my'); // 视角模式：my-我的视角，visitor-访客视角
const courseSort = ref('latest'); // 课程排序：latest-最新，hottest-最热
const publishTab = ref('all'); // 发布标签：all-全部，works-作品，models-模型，workflows-工作流，notes-笔记
const publishSort = ref('latest'); // 发布排序：latest-最新，hottest-最热
const workType = ref('all'); // 作品类型：all-全部，images-图片，videos-视频，music-音乐，3d-3D
const editDialogVisible = ref(false); // 编辑资料弹窗是否显示

// 用户表单数据
const userForm = ref({
  username: '小谭',
  signature: '专注于AIGC教育领域，致力于培养未来创新人才',
  phone: '138****8888',
  wechat: 'tanlilan_edu',
  organization: '北京大学教育学院',
  publicFollow: true,
  publicFans: false
});

// 折叠/展开菜单方法
const toggleCollapse = () => {
  isCollapse.value = !isCollapse.value;
};

// 保存用户表单
const saveUserForm = () => {
  // 这里可以添加表单验证和提交逻辑
  editDialogVisible.value = false;
  // 模拟保存成功提示
  ElMessage.success('资料保存成功');
};
</script>

<style scoped>
/* 原有基础样式保留 */
.pt-16 {
  padding-top: 4rem; /* 匹配tailwind的pt-16，避开Navbar高度 */
}
.flex-1 {
  flex: 1;
}
.bg-gray-50 {
  background-color: #f9fafb;
}
.px-4 {
  padding-left: 1rem;
  padding-right: 1rem;
}
.py-6 {
  padding-top: 1.5rem;
  padding-bottom: 1.5rem;
}
.max-w-full {
  max-width: 100%;
}
.mx-auto {
  margin-left: auto;
  margin-right: auto;
}

/* 个人中心样式（提取自原代码，适配整合后的结构） */
.personal-center-container {
  width: 100%;
  height: 100%;
}

/* 主体内容区 */
.main-container {
  display: flex;
  height: 100%;
}

/* 左侧侧边栏 */
.aside {
  background-color: #f8f9fa;
  border-right: 1px solid #e6e6e6;
  position: relative;
  transition: width 0.3s ease;
  overflow: hidden;
}
.aside.collapsed {
  overflow: hidden;
}
.user-info {
  padding: 20px;
  transition: all 0.3s ease;
}
.user-avatar {
  width: 60px;
  height: 60px;
  margin-bottom: 10px;
}
.user-name {
  display: flex;
  align-items: center;
  gap: 5px;
  margin-bottom: 5px;
}
.edit-icon {
  cursor: pointer;
  color: #999;
}
.user-auth {
  display: flex;
  gap: 5px;
  margin-bottom: 10px;
}
.user-data {
  display: flex;
  justify-content: space-between;
  margin-bottom: 15px;
}
.user-data p:first-child {
  font-size: 18px;
  font-weight: bold;
  margin: 0;
}
.user-data p:last-child {
  font-size: 12px;
  color: #999;
  margin: 0;
}
.sign-card {
  border: 1px solid #ffeeba;
  background-color: #fffbeb;
}
.sign-content {
  display: flex;
  align-items: center;
  gap: 10px;
}
.sign-btn {
  background-color: #ffc107;
  border-color: #ffc107;
}
.side-menu {
  border-right: none;
  height: calc(100% - 220px);
}
.menu-badge {
  font-size: 12px;
  color: #999;
}
.collapse-btn {
  position: absolute;
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  background-color: #fff;
  border: 1px solid #e6e6e6;
  transition: all 0.3s ease;
  z-index: 10;
}
.aside.collapsed .side-menu {
  height: calc(100% - 60px);
  margin-top: 20px;
}

/* 右侧内容区 */
.main-content {
  padding: 20px;
  transition: all 0.3s ease;
  background-color: #f5f7fa;
}

/* 视角切换 */
.view-switch {
  margin-bottom: 20px;
  text-align: right;
}

/* 个人信息卡片 */
.info-card {
  margin-bottom: 20px;
}
.info-header {
  display: flex;
  gap: 30px;
  align-items: flex-start;
}
.info-avatar {
  border: 3px solid #fff;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
.info-main {
  flex: 1;
}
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
.info-role {
  margin-right: auto;
}
.edit-btn {
  margin-left: auto;
}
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
.overview-card {
  margin-bottom: 20px;
}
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
.overview-content {
  flex: 1;
}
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

/* 区块卡片 */
.section-card {
  margin-bottom: 20px;
}
.section-controls {
  display: flex;
  gap: 10px;
  align-items: center;
}
.publish-tabs {
  width: auto;
}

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
.course-info {
  padding: 15px;
}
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

/* 发布网格 */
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
.publish-info {
  padding: 15px;
}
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

/* 作品类型标签 */
.work-type-tabs {
  margin-bottom: 20px;
  border-bottom: 1px solid #e6e6e6;
}

/* 编辑资料弹窗 */
.avatar-uploader {
  display: flex;
  justify-content: center;
}
.upload-avatar {
  cursor: pointer;
}
</style>