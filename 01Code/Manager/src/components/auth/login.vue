<template>
  <div class="flex w-[900px] auth-card auth-transition">
    <!-- 左侧 banner -->
    <div class="w-2/5 auth-banner">
      <div class="text-5xl font-bold mb-4 tracking-tight">DMseek</div>
      <div class="text-indigo-100 text-lg mb-8 max-w-xs text-center">创新教育，智慧引领，让每个学习者都能找到自己的光芒</div>
      <div class="flex space-x-2 mt-4">
        <div class="w-3 h-3 bg-white rounded-full opacity-80"></div>
        <div class="w-3 h-3 bg-white rounded-full opacity-50"></div>
        <div class="w-3 h-3 bg-white rounded-full opacity-30"></div>
      </div>
    </div>
    
    <!-- 右侧登录表单 -->
    <div class="w-3/5 p-10 flex flex-col justify-between bg-white min-h-[620px]">
      <div>
        <div class="auth-title">系统登录</div>
        <div class="auth-subtitle">欢迎回来，请登录您的账户</div>
        
        <div class="mb-5">
          <label class="auth-label">账号</label>
          <input v-model="form.account" type="text" class="auth-input" placeholder="请输入您的账号或邮箱" />
        </div>
        <div class="mb-5">
          <label class="auth-label">密码</label>
          <input v-model="form.password" type="password" class="auth-input" placeholder="请输入密码" />
        </div>
        <div class="mb-5">
          <label class="auth-label">身份</label>
          <select v-model="form.identity" class="auth-input">
            <option value="student">🎓 学生</option>
            <option value="teacher">👨‍🏫 教师</option>
            <option value="admin">👨‍💼 管理员</option>
          </select>
        </div>
        
        <div class="flex items-center justify-between mb-6">
          <label class="flex items-center cursor-pointer">
            <input type="checkbox" class="mr-2 h-4 w-4 text-indigo-600 rounded focus:ring-indigo-500">
            <span class="text-gray-600 text-sm">记住我</span>
          </label>
          <a href="#" class="text-indigo-600 text-sm hover:underline">忘记密码？</a>
        </div>
      </div>
      
      <div class="mt-6">
        <button @click="handleLogin" class="auth-btn mb-4" :disabled="loading">
          <span class="text-lg">{{ loading ? '登录中...' : '登录' }}</span>
        </button>
        <div class="text-center text-gray-600 pt-2">
          没有账号？
          <span @click="handleSwitchToRegister" class="auth-switch-link">立即注册</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from "vue";
import { authLogic } from "@/api/auth/auth.js";
import "@/assets/css/auth/auth.css";
import { useRouter } from "vue-router";

const router = useRouter();
const loading = ref(false);

const form = reactive({
  account: "",
  password: "",
  identity: "student", // 默认学生
});

const emit = defineEmits(["switchToRegister"]);

const handleSwitchToRegister = () => {
  console.log("触发 switchToRegister 事件");
  emit("switchToRegister");
};

// 将前端的身份选项映射为后端需要的 role 参数
const mapIdentityToRole = (identity) => {
  const roleMap = {
    'student': 1,  // 学生
    'teacher': 2,  // 教师
    'admin': 0     // 管理员
  };
  return roleMap[identity] || 1; // 默认学生
};

const handleLogin = async () => {
  // 表单验证
  const errMsg = authLogic.validateLogin(form);
  if (errMsg) {
    alert(errMsg);
    return;
  }
  
  loading.value = true;
  
  try {
    // 准备发送给后端的参数
    const loginParams = {
      account: form.account,
      password: form.password,
      role: mapIdentityToRole(form.identity)
    };
    
    console.log('发送登录请求:', loginParams);
    
    // 调用真实登录方法
    const res = await authLogic.login(loginParams);
    
    if (res.success) {
      alert(res.msg || '登录成功！');
      console.log('登录成功，用户信息:', res.data);
      
      // 登录成功后跳转到首页
      setTimeout(() => {
        router.push('/');
      }, 500);
    } else {
      // 显示后端返回的具体错误信息
      alert(res.msg || '登录失败，请重试');
    }
  } catch (error) {
    console.error('登录异常:', error);
    alert('登录请求异常: ' + error.message);
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
/* 可以添加一些样式来优化加载状态 */
.auth-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}
</style>