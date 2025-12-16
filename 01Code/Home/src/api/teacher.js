import request from '@/utils/request';
import { ElMessage } from 'element-plus'; // 若使用其他UI库，替换为对应提示组件

/**
 * 教师个人主页相关接口
 * 适配后端：/teacher/home/info 接口
 */

/**
 * 视角类型枚举（约束入参）
 * @type {Object}
 */
export const ViewModeEnum = {
  MY: 'my', // 我的视角
  VISITOR: 'visitor' // 访客视角
};

/**
 * 获取教师个人主页信息
 * @param {Object} params - 请求参数
 * @param {number} params.teacherId - 教师ID（必传）
 * @param {ViewModeEnum} params.viewMode - 视角（my/visitor，必传）
 * @returns {Promise<TeacherHomeVO>} 教师主页信息
 */
export function getTeacherHomeInfo(params) {
  // 入参校验（前端提前拦截无效请求）
  if (!params?.teacherId || isNaN(Number(params.teacherId))) {
    ElMessage.error('教师ID必须为有效数字');
    return Promise.reject(new Error('教师ID参数错误'));
  }
  if (![ViewModeEnum.MY, ViewModeEnum.VISITOR].includes(params.viewMode)) {
    ElMessage.error('视角只能是 my 或 visitor');
    return Promise.reject(new Error('视角参数错误'));
  }

  return request({
    url: '/teacher/home/info',
    method: 'get',
    params: {
      teacherId: Number(params.teacherId), // 确保转为数字类型
      viewMode: params.viewMode
    }
  }).catch(error => {
    // 统一捕获接口错误，增强用户体验
    ElMessage.error(`获取教师主页信息失败：${error.message || '未知错误'}`);
    return Promise.reject(error); // 继续抛出错误，供业务层处理
  });
}

