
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
        <button @click="handleLogin" class="auth-btn mb-4">
          <span class="text-lg">登录</span>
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
import { ref } from "vue";
import { authLogic } from "@/api/auth/auth.js";
import "@/assets/css/auth/auth.css";
import { useRouter } from "vue-router"; // 导入路由

const router = useRouter(); // 获取路由实例

const form = ref({
  account: "",
  password: "",
  identity: "student",
});

const emit = defineEmits(["switchToRegister"]);

const handleSwitchToRegister = () => {
  console.log("触发 switchToRegister 事件");
  emit("switchToRegister");
};

const handleLogin = async () => {
  const errMsg = authLogic.validateLogin(form.value);
  if (errMsg) {
    alert(errMsg);
    return;
  }
  
  try {
    const res = await authLogic.mockLogin(form.value);
    alert(res.msg);
    
    // 登录成功后跳转到首页
    console.log("登录成功，跳转到首页");
    
    // 方式1：使用 Vue Router 跳转（推荐）
    router.push('/');
    
    // 方式2：简单的模拟，稍等一会儿再跳转
    // setTimeout(() => {
    //   window.location.href = '/';
    // }, 1000);
    
  } catch (error) {
    alert("登录失败: " + error.message);
  }
};
</script>