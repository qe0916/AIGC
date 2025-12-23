import request from '@/utils/request';

/**
 * 教师发布管理相关接口
 * 管理已公开作品的生命周期与审核状态
 */
export const teacherPublishApi = {
  /**
   * 获取我的发布列表
   * @param {Object} params - 请求参数
   * @param {Number} params.teacherId - 教师ID
   * @param {Number} [params.page=1] - 页码
   * @param {Number} [params.size=10] - 每页条数
   * @returns {Promise} 发布记录分页数据
   */
  getMyPublishList: (params) => {
    const { teacherId, page = 1, size = 10 } = params;
    return request({
      url: '/teacher/publish/list',
      method: 'get',
      params: { teacherId, page, size }
    });
  },

  /**
   * 下架/撤回发布
   * @param {Number} publishId - 发布记录ID
   * @returns {Promise} 操作结果
   */
  revokePublish: (publishId) => {
    return request({
      url: '/teacher/publish/revoke',
      method: 'post',
      params: { publishId }
    });
  }
};