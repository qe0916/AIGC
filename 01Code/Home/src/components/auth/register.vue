
<template>
  <div class="flex w-[900px] auth-card auth-transition">
    <!-- 左侧 banner -->
    <div class="w-2/5 auth-banner">
      <div class="text-5xl font-bold mb-4 tracking-tight">DMseek</div>
      <div class="text-indigo-100 text-lg mb-8 max-w-xs text-center">加入我们，开启AI赋能的教育新时代，一起探索知识无限可能</div>
      <div class="flex space-x-2 mt-4">
        <div class="w-3 h-3 bg-white rounded-full opacity-80"></div>
        <div class="w-3 h-3 bg-white rounded-full opacity-50"></div>
        <div class="w-3 h-3 bg-white rounded-full opacity-30"></div>
      </div>
    </div>
    
    <!-- 右侧注册表单 -->
    <div class="w-3/5 p-10 flex flex-col justify-between bg-white min-h-[620px]">
      <div>
        <div class="auth-title">用户注册</div>
        <div class="auth-subtitle">欢迎加入，请创建您的账户</div>
        
        <div class="mb-4">
          <label class="auth-label">用户名</label>
          <input v-model="form.username" type="text" class="auth-input" placeholder="请输入用户名（2-20个字符）" />
        </div>
        <div class="mb-4">
          <label class="auth-label">密码</label>
          <input v-model="form.password" type="password" class="auth-input" placeholder="请输入密码（至少6位）" />
        </div>
        <div class="mb-4">
          <label class="auth-label">确认密码</label>
          <input v-model="form.confirmPassword" type="password" class="auth-input" placeholder="请再次输入密码" />
        </div>
        <div class="mb-6">
          <label class="auth-label">身份</label>
          <select v-model="form.identity" class="auth-input">
            <option value="student">🎓 学生</option>
            <option value="teacher">👨‍🏫 教师</option>
          </select>
        </div>
      </div>
      
      <div class="mt-4">
        <button @click="handleRegister" class="auth-btn mb-4">
          <span class="text-lg">注册</span>
        </button>
        <div class="text-center text-gray-600 pt-2">
          已有账号？
          <span @click="handleSwitchToLogin" class="auth-switch-link">立即登录</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { authLogic } from "@/api/auth/auth.js";
import "@/assets/css/auth/auth.css";

const form = ref({
  username: "",
  email: "",
  password: "",
  confirmPassword: "",
  identity: "student",
});

const emit = defineEmits(["switchToLogin"]);

const handleSwitchToLogin = () => {
  console.log("触发 switchToLogin 事件");
  emit("switchToLogin");
};

const handleRegister = async () => {
  if (form.value.password !== form.value.confirmPassword) {
    alert("两次输入的密码不一致！");
    return;
  }
  if (form.value.password.length < 6) {
    alert("密码长度不能少于6位！");
    return;
  }
  console.log("注册数据:", form.value);
  alert("注册功能开发中...");
};
</script>