// src/components/auth/auth.js
// 登录/注册的表单验证与逻辑
export const authLogic = {
  // 登录表单验证
  validateLogin(form) {
    if (!form.account) return "请输入账号";
    if (!form.password) return "请输入密码";
    return null;
  },
  // 注册表单验证
  validateRegister(form) {
    if (!form.account) return "请输入账号";
    if (form.password.length < 6) return "密码至少6位";
    if (form.password !== form.confirmPwd) return "两次密码不一致";
    return null;
  },
  // 模拟登录请求
  mockLogin(form) {
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({ success: true, msg: "登录成功" });
      }, 1000);
    });
  },
  // 模拟注册请求
  mockRegister(form) {
    return new Promise((resolve) => {
      setTimeout(() => {
        resolve({ success: true, msg: "注册成功" });
      }, 1000);
    });
  },
};