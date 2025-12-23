<!-- src/components/Teacher/PersonalHome.vue -->
<template>
  <div class="personal-home">
    <!-- 1. 个人信息模块 -->
    <el-card class="info-card">
      <div class="info-header">
        <el-avatar class="info-avatar" :size="100" src="https://picsum.photos/id/1005/200/200" />
        <div class="info-main">
          <div class="info-name-section">
            <h2 class="info-name">{{ userInfo.username }}</h2>
            <el-tag type="primary" size="small" class="info-role">{{ userInfo.role }}</el-tag>
            <!-- 仅我的视角显示编辑按钮 -->
            <el-button 
              v-if="viewMode === 'my'"
              type="primary" 
              size="small" 
              class="edit-btn" 
              icon="Edit" 
              @click="openEditDialog"
            >
              编辑资料
            </el-button>
          </div>
          <p class="info-signature">{{ userInfo.signature }}</p>
          <div class="info-org">所属组织：{{ userInfo.organization }}</div>
          <!-- 联系方式：仅我的视角显示 -->
          <div v-if="viewMode === 'my'" class="info-contact">
            <span class="contact-item"><el-icon><Phone /></el-icon> {{ userInfo.phone || '未填写' }}</span>
            <span class="contact-item"><el-icon><ChatLineRound /></el-icon> {{ userInfo.wechat || '未填写' }}</span>
          </div>
          <div class="info-stats">
            <div class="stat-item">
              <span class="stat-number">{{ dataOverview.followCount ?? (userInfo.isFollowPublic ? 0 : '未公开') }}</span>
              <span class="stat-label">关注</span>
            </div>
            <div class="stat-item">
              <span class="stat-number">{{ dataOverview.fansCount ?? (userInfo.isFansPublic ? 0 : '未公开') }}</span>
              <span class="stat-label">粉丝</span>
            </div>
            <div class="stat-item">
              <span class="stat-number">{{ dataOverview.likeCollectCount || 0 }}</span>
              <span class="stat-label">获赞+收藏</span>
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
            <div class="overview-number">{{ dataOverview.courseCount || 0 }}</div>
            <div class="overview-label">开设课程</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><Document /></el-icon>
          <div class="overview-content">
            <div class="overview-number">{{ dataOverview.resourceCount || 0 }}</div>
            <div class="overview-label">发布资源</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><User /></el-icon>
          <div class="overview-content">
            <div class="overview-number">{{ dataOverview.studentCount || 0 }}</div>
            <div class="overview-label">管理学生</div>
          </div>
        </div>

        <!-- 第二组：待办数据 -->
        <div class="overview-item">
          <el-icon class="overview-icon"><EditPen /></el-icon>
          <div class="overview-content">
            <div class="overview-number">{{ dataOverview.pendingHomework || 0 }}</div>
            <div class="overview-label">待批作业</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><Ticket /></el-icon>
          <div class="overview-content">
            <div class="overview-number">{{ dataOverview.pendingExam || 0 }}</div>
            <div class="overview-label">待批考试</div>
          </div>
        </div>

        <!-- 第三组：创作数据 -->
        <div class="overview-item">
          <el-icon class="overview-icon"><Picture /></el-icon>
          <div class="overview-content">
            <div class="overview-number">{{ dataOverview.workCount || 0 }}</div>
            <div class="overview-label">发布作品</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><Cpu /></el-icon>
          <div class="overview-content">
            <div class="overview-number">{{ dataOverview.modelCount || 0 }}</div>
            <div class="overview-label">发布模型</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><DataAnalysis /></el-icon>
          <div class="overview-content">
            <div class="overview-number">{{ dataOverview.workflowCount || 0 }}</div>
            <div class="overview-label">发布工作流</div>
          </div>
        </div>
        <div class="overview-item">
          <el-icon class="overview-icon"><DocumentCopy /></el-icon>
          <div class="overview-content">
            <div class="overview-number">{{ dataOverview.noteCount || 0 }}</div>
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
            <!-- 使用el-image的error和loading插槽优化体验 -->
            <el-image 
              :src="course.cover" 
              fit="cover"
              :preview-src-list="[course.cover]"
              loading="lazy"
            >
              <template #error>
                <div class="image-error">
                  <el-icon><Picture /></el-icon>
                  <p>图片加载失败</p>
                </div>
              </template>
              <template #loading>
                <div class="image-loading">
                  <el-icon><Loading /></el-icon>
                </div>
              </template>
            </el-image>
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
            <!-- 使用el-image的error和loading插槽优化体验 -->
            <el-image 
              :src="publish.cover" 
              fit="cover"
              :preview-src-list="[publish.cover]"
              loading="lazy"
            >
              <template #error>
                <div class="image-error">
                  <el-icon><Picture /></el-icon>
                  <p>图片加载失败</p>
                </div>
              </template>
              <template #loading>
                <div class="image-loading">
                  <el-icon><Loading /></el-icon>
                </div>
              </template>
            </el-image>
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

    <!-- 编辑资料弹窗 -->
    <el-dialog 
      v-model="editDialogVisible" 
      title="编辑个人资料" 
      width="600px"
      @close="resetEditForm"
    >
      <el-form 
        ref="editFormRef" 
        :model="editForm" 
        label-width="100px" 
        :rules="editFormRules"
      >
        <el-form-item label="用户名" prop="username">
          <el-input v-model="editForm.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="个性签名" prop="signature">
          <el-input 
            v-model="editForm.signature" 
            type="textarea" 
            :rows="3" 
            placeholder="请输入个性签名" 
          />
        </el-form-item>
        <el-form-item label="所属组织" prop="organization">
          <el-input v-model="editForm.organization" placeholder="请输入所属组织" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="editForm.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="微信号" prop="wechat">
          <el-input v-model="editForm.wechat" placeholder="请输入微信号" />
        </el-form-item>
        <el-form-item label="粉丝数公开" prop="isFansPublic">
          <el-switch 
            v-model="editForm.isFansPublic" 
            active-value="1" 
            inactive-value="0"
            active-text="公开"
            inactive-text="不公开"
          />
        </el-form-item>
        <el-form-item label="关注数公开" prop="isFollowPublic">
          <el-switch 
            v-model="editForm.isFollowPublic" 
            active-value="1" 
            inactive-value="0"
            active-text="公开"
            inactive-text="不公开"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitEditForm">提交</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, defineProps, defineEmits, reactive, onMounted } from 'vue';
import { ElMessage, ElEmpty } from 'element-plus';
import {
  VideoCamera, Document, User, EditPen, Ticket, Picture, Cpu,
  DataAnalysis, DocumentCopy, Star, ChatDotRound, Phone, ChatLineRound,
  Loading, Edit
} from '@element-plus/icons-vue';
// 引入封装的教师接口
import { getTeacherHomeInfo, updateTeacherInfo } from '@/api/teacher';

// 接收父组件传递的视角模式
const props = defineProps({
  viewMode: {
    type: String,
    default: 'my'
  }
});

// 向父组件发送事件
const emit = defineEmits(['open-edit']);

// 固定教师ID（唯一不变的字段）
const FIXED_TEACHER_ID = 1002;

// 响应式数据 - 初始化为空（不再硬编码测试数据）
const userInfo = ref({
  id: '',
  teacherId: FIXED_TEACHER_ID,
  username: '',
  avatar: 'https://picsum.photos/200/200?random=avatar', // 默认兜底头像
  signature: '',
  role: 'teacher',
  organization: '',
  phone: '',
  wechat: '',
  isFansPublic: 0, // 和后端字段一致（小驼峰）
  isFollowPublic: 1, // 和后端字段一致（小驼峰）
  createTime: '',
  updateTime: ''
});

const dataOverview = ref({
  id: '',
  teacherId: FIXED_TEACHER_ID,
  courseCount: 0,
  resourceCount: 0,
  studentCount: 0,
  pendingHomework: 0,
  pendingExam: 0,
  workCount: 0,
  modelCount: 0,
  workflowCount: 0,
  noteCount: 0,
  followCount: 0,
  fansCount: 0,
  likeCollectCount: 0,
  updateTime: ''
});

// 课程数据（保持原样不变）
const courseSort = ref('latest');
const courses = ref([
  { 
    cover: 'https://picsum.photos/800/400?random=course1', 
    title: '英语启蒙趣味课程 - 第1期', 
    students: 32, 
    score: 4.8 
  },
  { 
    cover: 'https://picsum.photos/800/400?random=course2', 
    title: '少儿英语口语训练', 
    students: 28, 
    score: 4.7 
  },
  { 
    cover: 'https://picsum.photos/800/400?random=course3', 
    title: '小学英语语法精讲', 
    students: 35, 
    score: 4.9 
  }
]);

// 发布内容数据（保持原样不变）
const publishTab = ref('all');
const publishSort = ref('latest');
const workType = ref('all');
const publishes = ref([
  { 
    cover: 'https://picsum.photos/400/300?random=publish1', 
    title: '英语启蒙绘本 - 第1册', 
    likes: 25, 
    comments: 3 
  },
  { 
    cover: 'https://picsum.photos/400/300?random=publish2', 
    title: '少儿英语动画脚本', 
    likes: 32, 
    comments: 5 
  },
  { 
    cover: 'https://picsum.photos/400/300?random=publish3', 
    title: '英语发音纠错模型', 
    likes: 18, 
    comments: 2 
  },
  { 
    cover: 'https://picsum.photos/400/300?random=publish4', 
    title: '英语作业批改工作流', 
    likes: 22, 
    comments: 4 
  },
  { 
    cover: 'https://picsum.photos/400/300?random=publish5', 
    title: '英语学习笔记 - 时态总结', 
    likes: 28, 
    comments: 6 
  }
]);

// 编辑弹窗相关
const editDialogVisible = ref(false);
const editFormRef = ref(null);

// 编辑表单数据（teacherId固定为1002）
const editForm = reactive({
  username: '',
  signature: '',
  organization: '',
  phone: '',
  wechat: '',
  isFansPublic: '0',
  isFollowPublic: '1',
  teacherId: FIXED_TEACHER_ID
});

// 编辑表单校验规则（不变）
const editFormRules = reactive({
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 2, max: 20, message: '用户名长度在 2 到 20 个字符', trigger: 'blur' }
  ],
  signature: [
    { max: 100, message: '个性签名长度不超过 100 个字符', trigger: 'blur' }
  ],
  organization: [
    { required: true, message: '请输入所属组织', trigger: 'blur' }
  ],
  phone: [
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ]
});

// 打开编辑弹窗（从后端返回的userInfo初始化）
const openEditDialog = () => {
  editForm.username = userInfo.value.username;
  editForm.signature = userInfo.value.signature;
  editForm.organization = userInfo.value.organization;
  editForm.phone = userInfo.value.phone;
  editForm.wechat = userInfo.value.wechat;
  editForm.isFansPublic = userInfo.value.isFansPublic.toString();
  editForm.isFollowPublic = userInfo.value.isFollowPublic.toString();
  
  editDialogVisible.value = true;
};

// 重置编辑表单
const resetEditForm = () => {
  if (editFormRef.value) {
    editFormRef.value.resetFields();
  }
};

// 提交编辑表单（优化：提交后重新拉取后端数据）
const submitEditForm = async () => {
  try {
    // 表单校验
    await editFormRef.value.validate();
    
    // 构造提交数据
    const submitData = {
      ...editForm,
      isFansPublic: Number(editForm.isFansPublic),
      isFollowPublic: Number(editForm.isFollowPublic),
      teacherId: FIXED_TEACHER_ID
    };

    // 调用更新接口
    await updateTeacherInfo(submitData);
    
    ElMessage.success('资料编辑成功！');
    
    // 重新拉取最新数据，保证和后端一致
    await fetchTeacherData();
    
    // 关闭弹窗
    editDialogVisible.value = false;
    
  } catch (error) {
    console.error('编辑资料失败：', error);
    ElMessage.error('提交失败，请稍后重试');
  }
};

// 核心：从后端拉取教师数据（修复赋值逻辑）
const fetchTeacherData = async () => {
  try {
    const res = await getTeacherHomeInfo({
      teacherId: FIXED_TEACHER_ID, // 固定ID
      viewMode: props.viewMode
    });

    console.log('后端返回教师数据：', res);
    
      userInfo.value = {
        ...res.teacherInfo,
        teacherId: FIXED_TEACHER_ID // 强制覆盖为固定ID
      };
      // 2. 处理dataOverview：直接赋值
      dataOverview.value = res.dataOverview;
      
      // 打印赋值后的userInfo和dataOverview，验证是否正确
      console.log('赋值后的userInfo：', userInfo.value);
      console.log('赋值后的dataOverview：', dataOverview.value);
    // }
  } catch (error) {
    console.error('获取教师数据失败：', error);
    ElMessage.warning('数据加载失败，使用默认空数据展示');
  }
};

// 组件挂载时立即拉取后端数据
onMounted(() => {
  fetchTeacherData();
});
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
.info-contact {
  margin-bottom: 15px;
  display: flex;
  gap: 20px;
  color: #666;
}
.contact-item {
  display: flex;
  align-items: center;
  gap: 5px;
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
  border-radius: 8px;
  overflow: hidden;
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
.course-cover :deep(.el-image) {
  width: 100%;
  height: 100%;
}
/* 图片加载/失败样式 */
.image-loading, .image-error {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background-color: #f5f5f5;
  color: #999;
}
.image-loading .el-icon, .image-error .el-icon {
  font-size: 24px;
  margin-bottom: 8px;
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
  border-radius: 8px;
  overflow: hidden;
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
.publish-cover :deep(.el-image) {
  width: 100%;
  height: 100%;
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
  line-clamp: 2;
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

/* 优化卡片样式，统一圆角和阴影 */
:deep(.el-card) {
  border-radius: 8px;
  border: 1px solid #e8e8e8;
}
:deep(.el-card__header) {
  padding: 16px 20px;
  border-bottom: 1px solid #e8e8e8;
}
:deep(.el-card__body) {
  padding: 20px;
}

/* 优化弹窗表单样式 */
:deep(.el-dialog__body) {
  padding: 20px;
}
:deep(.el-form-item__label) {
  font-weight: 500;
}
:deep(.el-input__wrapper) {
  border-radius: 6px;
}
:deep(.el-switch__label) {
  font-size: 14px;
}
</style>