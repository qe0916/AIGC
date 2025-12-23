<!-- src/views/Teacher/PersonalCenter.vue -->
<template>
  <div class="flex flex-col min-h-screen">
    <!-- 复用项目统一导航栏 -->
    <Navbar />
    
    <!-- 内容区：避开导航栏高度 + 个人中心主体内容 -->
    <div class="pt-16 flex-1 bg-gray-50">
      <!-- AI助手组件 -->
      <AiAssistant />

      <!-- 个人中心核心容器 -->
      <div class="personal-center-container px-4 py-6 max-w-full mx-auto">
        <el-container class="main-container">
          <!-- 左侧二级菜单：仅我的视角显示 -->
          <el-aside 
            v-if="viewMode === 'my'"
            :width="isCollapse ? '60px' : '200px'" 
            class="aside"
            :class="{ 'collapsed': isCollapse }"
          >
            <!-- 用户信息区（折叠时隐藏） -->
            <div class="user-info" v-show="!isCollapse">
              <el-avatar class="user-avatar" src="https://picsum.photos/id/1005/200/200" />
              <div class="user-name">
                <span>{{ userInfo.username || '默认教师' }}</span>
                <el-icon class="edit-icon" @click="editDialogVisible = true"><Edit /></el-icon>
              </div>
              <div class="user-auth">
                <el-tag size="small">职业认证</el-tag>
                <el-tag size="small">实名认证</el-tag>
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

            <!-- 二级菜单：绑定子路由 -->
            <el-menu
              :default-active="activeMenu"
              class="side-menu"
              :collapse="isCollapse"
              background-color="#fff"
              text-color="#333"
              active-text-color="#ff4d4f"
              @select="handleMenuSelect"
            >
              <el-menu-item index="1">
                <el-icon><User /></el-icon>
                <template #title>
                  <RouterLink to="/personal-center">个人主页 <span class="menu-badge">(4)</span></RouterLink>
                </template>
              </el-menu-item>
              <el-menu-item index="2">
                <el-icon><VideoCamera /></el-icon>
                <template #title>
                  <RouterLink to="/personal-center/my-course">我的课堂</RouterLink>
                </template>
              </el-menu-item>
              <el-menu-item index="3">
                <el-icon><Document /></el-icon>
                <template #title>
                  <RouterLink to="/personal-center/my-academy">我的学堂</RouterLink>
                </template>
              </el-menu-item>
              <el-menu-item index="4">
                <el-icon><Brush /></el-icon>
                <template #title>
                  <RouterLink to="/personal-center/my-creation">我的创作 <span class="menu-badge">(6)</span></RouterLink>
                </template>
              </el-menu-item>
              <el-menu-item index="5">
                <el-icon><Upload /></el-icon>
                <template #title>
                  <RouterLink to="/personal-center/my-publish">我的发布 <span class="menu-badge">(合计4)</span></RouterLink>
                </template>
              </el-menu-item>
              <el-menu-item index="6">
                <el-icon><Star /></el-icon>
                <template #title>
                  <RouterLink to="/personal-center/my-collection">我的收藏 <span class="menu-badge">(1)</span></RouterLink>
                </template>
              </el-menu-item>
              <el-menu-item index="7">
                <el-icon><ChatDotRound /></el-icon>
                <template #title>
                  <RouterLink to="/personal-center/message-center">消息中心 <span class="menu-badge">(1)</span></RouterLink>
                </template>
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
            <!-- 视角切换按钮：仅个人主页（默认子路由）显示 -->
            <div class="view-switch" v-if="route.path === '/personal-center'">
              <el-radio-group v-model="viewMode" size="small" @change="fetchTeacherData">
                <el-radio-button label="my">我的视角</el-radio-button>
                <el-radio-button label="visitor">访客视角</el-radio-button>
              </el-radio-group>
            </div>

            <!-- 子路由出口：加载个人主页/我的课堂等 -->
            <router-view 
              :viewMode="viewMode" 
              @open-edit="editDialogVisible = true" 
              v-if="route.path === '/personal-center' || viewMode === 'my'"
            />

            <!-- 编辑资料弹窗（全局） -->
            <el-dialog
              v-model="editDialogVisible"
              title="编辑资料"
              width="600px"
            >
              <el-form 
                ref="editFormRef"
                :model="userForm" 
                label-width="100px"
                :rules="editFormRules"
              >
                <el-form-item label="头像">
                  <el-upload
                    class="avatar-uploader"
                    action="#"
                    :show-file-list="false"
                    :auto-upload="false"
                  >
                    <el-avatar class="upload-avatar" :size="100" src="https://picsum.photos/id/1005/200/200" />
                  </el-upload>
                </el-form-item>
                <el-form-item label="用户名" prop="username">
                  <el-input v-model="userForm.username" placeholder="请输入用户名" />
                </el-form-item>
                <el-form-item label="个性签名" prop="signature">
                  <el-input v-model="userForm.signature" type="textarea" :rows="2" placeholder="请输入个性签名" />
                </el-form-item>
                <el-form-item label="手机号" prop="phone">
                  <el-input v-model="userForm.phone" placeholder="请输入手机号" />
                </el-form-item>
                <el-form-item label="微信" prop="wechat">
                  <el-input v-model="userForm.wechat" placeholder="请输入微信号" />
                </el-form-item>
                <el-form-item label="所属组织" prop="organization">
                  <el-input v-model="userForm.organization" placeholder="请输入所属组织" />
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
          </el-main>
        </el-container>
      </div>
    </div>

    <!-- 复用页脚 -->
    <Footer></Footer>
  </div>
</template>

<script setup>
import { ref, watch, onMounted, reactive } from 'vue';
import { useRoute, RouterLink } from 'vue-router';
import { ElMessage } from 'element-plus';

// 导入公共组件
import Navbar from '@/components/layout/Navbar.vue';
import AiAssistant from '@/components/layout/AiAssistant.vue';
import Footer from '@/components/layout/Footer.vue';

// 导入图标
import {
  Edit, Calendar, User, VideoCamera, Document, Brush, Upload, Star,
  ChatDotRound, ArrowRight, ArrowLeft
} from '@element-plus/icons-vue';

// 导入教师接口
import { getTeacherHomeInfo, updateTeacherInfo } from '@/api/teacher';

// 路由实例
const route = useRoute();

// 响应式数据
const isCollapse = ref(false);          // 菜单折叠状态
const viewMode = ref('my');             // 视角模式：my/visitor
const editDialogVisible = ref(false);   // 编辑弹窗状态
const activeMenu = ref('1');            // 激活菜单索引
const editFormRef = ref(null);          // 编辑表单ref

// 固定教师ID（和个人主页一致）
const FIXED_TEACHER_ID = 1002;

// 教师信息（从后端获取）
const userInfo = ref({
  id: '',
  teacherId: FIXED_TEACHER_ID,
  username: '',
  avatar: '',
  signature: '',
  role: 'teacher',
  organization: '',
  phone: '',
  wechat: '',
  isFansPublic: 0,
  isFollowPublic: 1,
  createTime: '',
  updateTime: ''
});

// 编辑表单校验规则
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

// 用户表单数据（绑定编辑弹窗）
const userForm = ref({
  username: '',
  signature: '',
  phone: '',
  wechat: '',
  organization: '',
  publicFollow: true,  // 对应 isFollowPublic
  publicFans: false,   // 对应 isFansPublic
  teacherId: FIXED_TEACHER_ID
});

// 从后端拉取教师数据
const fetchTeacherData = async () => {
  try {
    const res = await getTeacherHomeInfo({
      teacherId: FIXED_TEACHER_ID,
      viewMode: viewMode.value
    });

    console.log('个人中心获取的教师数据：', res);
    
    // 赋值原始教师信息
    userInfo.value = {
      ...res.teacherInfo,
      teacherId: FIXED_TEACHER_ID
    };

    // 同步到编辑表单
    userForm.value = {
      username: res.teacherInfo.username || '',
      signature: res.teacherInfo.signature || '',
      phone: res.teacherInfo.phone || '',
      wechat: res.teacherInfo.wechat || '',
      organization: res.teacherInfo.organization || '',
      publicFollow: res.teacherInfo.isFollowPublic === 1,
      publicFans: res.teacherInfo.isFansPublic === 1,
      teacherId: FIXED_TEACHER_ID
    };
  } catch (error) {
    console.error('个人中心获取教师数据失败：', error);
    ElMessage.warning('加载个人信息失败，使用默认数据');
    // 兜底默认值
    userInfo.value.username = '默认教师';
    userForm.value = {
      username: '默认教师',
      signature: '专注于AIGC教育领域，致力于培养未来创新人才',
      phone: '',
      wechat: '',
      organization: '未填写',
      publicFollow: true,
      publicFans: false,
      teacherId: FIXED_TEACHER_ID
    };
  }
};

// 监听路由变化，更新激活菜单 + 切换到非个人主页时强制切回我的视角
watch(() => route.path, (newPath) => {
  const pathMap = {
    '/personal-center': '1',
    '/personal-center/my-course': '2',
    '/personal-center/my-academy': '3',
    '/personal-center/my-creation': '4',
    '/personal-center/my-publish': '5',
    '/personal-center/my-collection': '6',
    '/personal-center/message-center': '7'
  };
  activeMenu.value = pathMap[newPath] || '1';
  
  // 核心：非个人主页路由时，强制切回我的视角
  if (newPath !== '/personal-center') {
    viewMode.value = 'my';
  }
}, { immediate: true });

// 折叠/展开菜单
const toggleCollapse = () => {
  isCollapse.value = !isCollapse.value;
};

// 菜单选择事件
const handleMenuSelect = (index) => {
  activeMenu.value = index;
};

// 保存编辑资料
const saveUserForm = async () => {
  try {
    // 表单校验
    await editFormRef.value.validate();
    
    // 构造提交数据（适配后端字段）
    const submitData = {
      username: userForm.value.username,
      signature: userForm.value.signature,
      phone: userForm.value.phone,
      wechat: userForm.value.wechat,
      organization: userForm.value.organization,
      isFollowPublic: userForm.value.publicFollow ? 1 : 0,
      isFansPublic: userForm.value.publicFans ? 1 : 0,
      teacherId: FIXED_TEACHER_ID
    };

    // 调用更新接口
    await updateTeacherInfo(submitData);
    
    editDialogVisible.value = false;
    ElMessage.success('资料保存成功');
    
    // 重新拉取最新数据
    await fetchTeacherData();
  } catch (error) {
    console.error('保存个人信息失败：', error);
    ElMessage.error('保存失败，请重试');
  }
};

// 组件挂载时拉取数据
onMounted(() => {
  fetchTeacherData();
});
</script>

<style scoped>
/* 基础布局样式 */
.pt-16 { padding-top: 4rem; }
.flex-1 { flex: 1; }
.bg-gray-50 { background-color: #f9fafb; }
.px-4 { padding-left: 1rem; padding-right: 1rem; }
.py-6 { padding-top: 1.5rem; padding-bottom: 1.5rem; }
.max-w-full { max-width: 100%; }
.mx-auto { margin-left: auto; margin-right: auto; }

/* 容器样式 */
.personal-center-container { width: 100%; height: 100%; }
.main-container { display: flex; height: 100%; }

/* 左侧侧边栏 */
.aside {
  background-color: #f8f9fa;
  border-right: 1px solid #e6e6e6;
  position: relative;
  transition: width 0.3s ease;
  overflow: hidden;
}
.aside.collapsed { overflow: hidden; }

/* 用户信息区 */
.user-info { padding: 20px; transition: all 0.3s ease; }
.user-avatar { width: 60px; height: 60px; margin-bottom: 10px; }
.user-name { 
  display: flex; 
  align-items: center; 
  gap: 5px; 
  margin-bottom: 5px; 
  cursor: pointer;
}
.edit-icon { 
  cursor: pointer; 
  color: #999; 
  transition: color 0.3s;
}
.edit-icon:hover { color: #409eff; }
.user-auth { display: flex; gap: 5px; margin-bottom: 10px; }
.sign-card { border: 1px solid #ffeeba; background-color: #fffbeb; }
.sign-content { display: flex; align-items: center; gap: 10px; }
.sign-btn { background-color: #ffc107; border-color: #ffc107; }

/* 侧边菜单 */
.side-menu {
  border-right: none;
  height: calc(100% - 220px);
}
.menu-badge { font-size: 12px; color: #999; }
.collapse-btn {
  position: absolute;
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  background-color: #fff;
  border: 1px solid #e6e6e6;
  z-index: 10;
}
.aside.collapsed .side-menu {
  height: calc(100% - 60px);
  margin-top: 20px;
}

/* 右侧内容区 */
.main-content {
  padding: 20px;
  background-color: #f5f7fa;
  transition: all 0.3s ease;
}
.view-switch {
  margin-bottom: 20px;
  text-align: right;
}

/* 编辑弹窗样式 */
.avatar-uploader { display: flex; justify-content: center; }
.upload-avatar { cursor: pointer; }
.dialog-footer { display: flex; justify-content: flex-end; gap: 10px; }
</style>