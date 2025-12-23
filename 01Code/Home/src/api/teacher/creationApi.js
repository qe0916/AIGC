import request from '@/utils/request';

/**
 * 教师创作中心相关接口
 * 管理AIGC创作资产、参数反推及发布审核
 */
export const teacherCreationApi = {
  /**
   * 获取创作列表
   * @param {Object} params - 请求参数
   * @param {Number} params.teacherId - 教师ID
   * @param {String} [params.type] - 资产类型: image/video/model/workflow
   * @param {Number} [params.page=1] - 页码
   * @param {Number} [params.size=10] - 每页条数
   * @returns {Promise} 分页创作资产列表
   */
  getCreationList: (params) => {
    const { teacherId, type, page = 1, size = 10 } = params;
    return request({
      url: '/teacher/creation/list',
      method: 'get',
      params: { teacherId, type, page, size }
    });
  },

  /**
   * 解析一键同款参数
   * @param {Number} creationId - 创作ID
   * @returns {Promise} 包含Prompt、Seed等参数的对象
   */
  parseRemixParams: (creationId) => {
    return request({
      url: '/teacher/creation/remix',
      method: 'get',
      params: { creationId }
    });
  },

  /**
   * 发布作品
   * @param {Number} creationId - 创作ID
   * @returns {Promise} 提交结果提示
   */
  publishCreation: (creationId) => {
    return request({
      url: '/teacher/creation/publish',
      method: 'post',
      data: { creationId }
    });
  }
};