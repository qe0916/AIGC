// src/api/auth/register.js
/**
 * 用户注册API
 * 对应后端接口：POST /auth/register
 */
export const registerApi = {
  /**
   * 用户注册
   * @param {Object} userData - 注册数据
   * @param {string} userData.username - 用户名（对应后端 account）
   * @param {string} userData.password - 密码
   * @param {string} userData.identity - 身份（student/teacher）
   * @returns {Promise<Object>} 注册结果
   */
  async register(formData) {
    try {
      // 映射前端字段到后端字段
      const backendData = {
        account: formData.username,       // 前端 username 对应后端 account
        password: formData.password,      // 密码
        role: this.mapIdentityToRole(formData.identity)  // 身份映射为角色
      };

      console.log('发送注册请求:', backendData);

      const response = await fetch('http://localhost:8080/api/auth/register', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(backendData)
      });

      const result = await response.json();
      
      console.log('注册响应:', result);
      
      // 根据后端 ResponseVO 结构，code:200 表示成功
      if (result.code !== 200) {
        return {
          success: false,
          message: result.msg || '注册失败',
          code: result.code,
          data: result.result
        };
      }
      
      return {
        success: true,
        message: result.msg || '注册成功',
        code: result.code,
        data: result.result
      };
    } catch (error) {
      console.error('注册请求失败:', error);
      return {
        success: false,
        message: error.message || '网络请求失败，请检查网络连接',
        code: 500
      };
    }
  },

  /**
   * 身份映射到角色编号
   * @param {string} identity - 前端身份标识
   * @returns {number} 后端角色编号
   */
  mapIdentityToRole(identity) {
    const roleMap = {
      'student': 1,  // 学生对应角色1
      'teacher': 2   // 教师对应角色2
    };
    return roleMap[identity] || 1; // 默认返回学生角色
  },

  /**
   * 验证注册表单数据
   * @param {Object} form - 表单数据
   * @returns {Object} 验证结果
   */
  validateRegisterForm(form) {
    // 用户名验证
    if (!form.username || form.username.trim() === '') {
      return { isValid: false, message: '请输入用户名' };
    }
    
    // 用户名长度验证（根据你的需求）
    if (form.username.length < 2 || form.username.length > 20) {
      return { isValid: false, message: '用户名长度为2-20个字符' };
    }
    
    // 密码验证
    if (!form.password || form.password.trim() === '') {
      return { isValid: false, message: '请输入密码' };
    }
    
    // 密码长度验证
    if (form.password.length < 6) {
      return { isValid: false, message: '密码长度不能少于6位' };
    }
    
    // 确认密码验证
    if (form.password !== form.confirmPassword) {
      return { isValid: false, message: '两次输入的密码不一致' };
    }
    
    return { isValid: true, message: '' };
  }
};

// 导出默认实例
export default registerApi;