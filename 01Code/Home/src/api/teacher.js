import request from '@/utils/request';
import { ElMessage } from 'element-plus';

/**
 * 视角类型枚举（约束入参）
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
 * @returns {Promise<Object>} 教师主页信息
 */
export function getTeacherHomeInfo(params) {
  // 入参校验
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
      teacherId: Number(params.teacherId),
      viewMode: params.viewMode
    }
  }).catch(error => {
    ElMessage.error(`获取教师主页信息失败：${error.message || '未知错误'}`);
    return Promise.reject(error);
  });
}

/**
 * 更新教师个人资料
 * @param {Object} data - 编辑的资料
 * @param {string} data.username - 用户名
 * @param {string} data.avatar - 头像路径
 * @param {string} data.signature - 个性签名
 * @param {string} data.organization - 所属组织
 * @param {string} data.phone - 手机号
 * @param {string} data.wechat - 微信号
 * @param {number} data.isFansPublic - 粉丝数是否公开（1/0）
 * @param {number} data.isFollowPublic - 关注数是否公开（1/0）
 * @param {number} data.teacherId - 教师ID
 * @returns {Promise<Object>} 响应结果
 */
export function updateTeacherInfo(data) {
  // 入参校验
  if (!data?.teacherId || isNaN(Number(data.teacherId))) {
    ElMessage.error('教师ID必须为有效数字');
    return Promise.reject(new Error('教师ID参数错误'));
  }
  if (!data.username) {
    ElMessage.error('用户名不能为空');
    return Promise.reject(new Error('用户名参数错误'));
  }
  if (!data.organization) {
    ElMessage.error('所属组织不能为空');
    return Promise.reject(new Error('所属组织参数错误'));
  }

  return request({
    url: '/teacher/home/updateInfo',
    method: 'post',
    data
  }).catch(error => {
    ElMessage.error(`更新教师资料失败：${error.message || '未知错误'}`);
    return Promise.reject(error);
  });
}

