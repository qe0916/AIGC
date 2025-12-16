import axios from 'axios';
import { ElMessage } from 'element-plus'; // 按需引入UI组件的提示

// 1. 创建axios实例
const service = axios.create({
  baseURL: 'http://localhost:8080', // 读取环境变量的后端地址
  timeout: 10000, // 请求超时时间
  headers: {
    'Content-Type': 'application/json;charset=utf-8' // 默认请求头
  }
});

// 2. 请求拦截器（请求发送前处理）
service.interceptors.request.use(
  (config) => {
    // 示例：添加token（登录后存储在localStorage）
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    // 请求错误处理
    ElMessage.error('请求发送失败，请检查网络');
    return Promise.reject(error);
  }
);

// 3. 响应拦截器（后端返回后处理）
service.interceptors.response.use(
  (response) => {
    // 解构后端返回数据（适配你的Result格式：{code, msg, data}）
    const { code, msg, data } = response.data;
    
    // 成功状态码（根据后端约定，比如200=成功）
    if (code === 200) {
      return data; // 直接返回核心数据，简化业务层调用
    } else {
      // 非200状态码提示错误
      ElMessage.error(msg || '请求失败');
      return Promise.reject(new Error(msg || 'Error'));
    }
  },
  (error) => {
    // 网络错误/后端500等处理
    const { response } = error;
    if (response) {
      // 有响应但状态码非2xx
      const status = response.status;
      switch (status) {
        case 401:
          ElMessage.error('登录失效，请重新登录');
          // 跳转登录页（示例：Vue Router）
          window.location.href = '/login';
          break;
        case 403:
          ElMessage.error('无权限访问');
          break;
        case 404:
          ElMessage.error('接口地址不存在');
          break;
        case 500:
          ElMessage.error('服务器内部错误');
          break;
        default:
          ElMessage.error(`请求错误：${status}`);
      }
    } else {
      // 无响应（网络超时/断网）
      ElMessage.error('网络异常，请检查连接');
    }
    return Promise.reject(error);
  }
);

// 导出封装后的axios实例
export default service;