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

  // 真实登录请求 - 根据后端结构调整
  async login(form) {
    try {
      const response = await fetch('http://localhost:8080/api/auth/password-login', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          account: form.account,    // 对应后端 LoginVO 的 account
          password: form.password,  // 对应后端 LoginVO 的 password
          role: form.role || 1      // 根据后端代码，role可以为空，默认为0，但建议前端明确传递
        })
      });

      const result = await response.json();
      
      // 根据后端 ResponseVO 结构，code:200 表示成功
      if (result.code !== 200) {
        // 后端返回的错误信息在 result.msg 中
        return { 
          success: false, 
          msg: result.msg || '登录失败',
          code: result.code
        };
      }
      
      // 登录成功后保存 token 和用户信息
      // 根据后端结构，用户数据在 result.result 中
      if (result.result && result.result.token) {
        const userData = result.result;
        
        // 保存 token
        localStorage.setItem('token', userData.token);
        
        // 保存完整的用户信息（根据需要）
        const userInfo = {
          id: userData.id,
          account: userData.userAccount, // 注意：后端返回的是 userAccount
          userType: userData.userType,
          status: userData.status,
          avatar: userData.avatar,
          nickname: userData.nickname,   // 注意：后端返回的是 nickname
          phone: userData.phone,
          createTime: userData.createTime,
          updateTime: userData.updateTime
        };
        localStorage.setItem('userInfo', JSON.stringify(userInfo));
        
        // 也可以单独存储常用字段
        localStorage.setItem('userId', userData.id);
        localStorage.setItem('userAccount', userData.userAccount);
        localStorage.setItem('userType', userData.userType);
        localStorage.setItem('nickname', userData.nickname || '');
      }
      
      return { 
        success: true, 
        data: result.result,
        msg: result.msg || '登录成功',
        code: result.code
      };
    } catch (error) {
      console.error('登录请求失败:', error);
      return { 
        success: false, 
        msg: error.message || '网络请求失败，请检查网络连接',
        code: 500
      };
    }
  },

  // 获取当前用户信息（从 localStorage）
  getCurrentUser() {
    const userInfoStr = localStorage.getItem('userInfo');
    if (userInfoStr) {
      return JSON.parse(userInfoStr);
    }
    return null;
  },

  // 检查是否已登录
  isLoggedIn() {
    return !!localStorage.getItem('token');
  },

  // 退出登录
  logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('userInfo');
    localStorage.removeItem('userId');
    localStorage.removeItem('userAccount');
    localStorage.removeItem('userType');
    localStorage.removeItem('nickname');
    return { success: true, msg: '已退出登录' };
  },

  // 注册请求（根据实际情况调整）
  async register(form) {
    try {
      // 注意：需要根据后端的注册API调整URL和参数
      const response = await fetch('http://localhost:8080/api/auth/register', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          account: form.account,
          password: form.password,
          // 其他注册需要的字段...
        })
      });

      const result = await response.json();
      
      if (result.code !== 200) {
        return { 
          success: false, 
          msg: result.msg || '注册失败',
          code: result.code
        };
      }
      
      return { 
        success: true, 
        data: result.result,
        msg: result.msg || '注册成功',
        code: result.code
      };
    } catch (error) {
      return { 
        success: false, 
        msg: "注册请求失败",
        code: 500
      };
    }
  },
};