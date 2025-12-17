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
    <div class="w-3/5 flex flex-col bg-white">
      <!-- 表单内容区域，可以滚动 -->
      <div class="flex-1 overflow-y-auto p-10">
        <div class="auth-title">用户注册</div>
        <div class="auth-subtitle">欢迎加入，请创建您的账户</div>
        
        <!-- 错误提示 -->
        <div v-if="errorMessage" class="mb-4 p-3 bg-red-50 border border-red-200 text-red-600 rounded-lg">
          {{ errorMessage }}
        </div>
        
        <!-- 成功提示 -->
        <div v-if="successMessage" class="mb-4 p-3 bg-green-50 border border-green-200 text-green-600 rounded-lg">
          {{ successMessage }}
        </div>
        
        <div class="mb-4">
          <label class="auth-label">用户名</label>
          <input 
            v-model="form.username" 
            type="text" 
            class="auth-input" 
            placeholder="请输入用户名（2-20个字符）" 
            :disabled="isLoading"
          />
        </div>
        <div class="mb-4">
          <label class="auth-label">密码</label>
          <input 
            v-model="form.password" 
            type="password" 
            class="auth-input" 
            placeholder="请输入密码（至少6位）" 
            :disabled="isLoading"
          />
        </div>
        <div class="mb-4">
          <label class="auth-label">确认密码</label>
          <input 
            v-model="form.confirmPassword" 
            type="password" 
            class="auth-input" 
            placeholder="请再次输入密码" 
            :disabled="isLoading"
          />
        </div>
        <div class="mb-2">
          <label class="auth-label">身份</label>
          <select 
            v-model="form.identity" 
            class="auth-input"
            :disabled="isLoading"
          >
            <option value="student">🎓 学生</option>
            <option value="teacher">👨‍🏫 教师</option>
          </select>
        </div>
      </div>
      
      <!-- 底部按钮和链接区域 -->
      <div class="border-t border-gray-100 p-6 mt-auto">
        <button 
          @click="handleRegister" 
          class="auth-btn mb-4"
          :disabled="isLoading"
          :class="{'opacity-50 cursor-not-allowed': isLoading}"
        >
          <span v-if="!isLoading" class="text-lg">注册</span>
          <span v-else class="text-lg">注册中...</span>
        </button>
        <div class="text-center text-gray-600 pt-2">
          已有账号？
          <span 
            @click="handleSwitchToLogin" 
            class="auth-switch-link"
            :class="{'opacity-50 cursor-not-allowed': isLoading}"
          >
            立即登录
          </span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { registerApi } from "@/api/auth/register.js";
import "@/assets/css/auth/auth.css";

const form = ref({
  username: "",
  password: "",
  confirmPassword: "",
  identity: "student",
});

const emit = defineEmits(["switchToLogin"]);

const isLoading = ref(false);
const errorMessage = ref("");
const successMessage = ref("");

const handleSwitchToLogin = () => {
  if (isLoading.value) return;
  console.log("触发 switchToLogin 事件");
  emit("switchToLogin");
};

const handleRegister = async () => {
  // 重置消息
  errorMessage.value = "";
  successMessage.value = "";
  
  // 表单验证
  const validation = registerApi.validateRegisterForm(form.value);
  if (!validation.isValid) {
    errorMessage.value = validation.message;
    return;
  }
  
  // 开始注册
  isLoading.value = true;
  
  try {
    const result = await registerApi.register(form.value);
    
    if (result.success) {
      successMessage.value = result.message || "注册成功！";
      
      // 注册成功后，可以自动切换到登录页面
      setTimeout(() => {
        handleSwitchToLogin();
      }, 1500);
    } else {
      errorMessage.value = result.message || "注册失败，请重试";
    }
  } catch (error) {
    console.error("注册处理失败:", error);
    errorMessage.value = "注册处理失败，请检查网络连接";
  } finally {
    isLoading.value = false;
  }
};
</script>