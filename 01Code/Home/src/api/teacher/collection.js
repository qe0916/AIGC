import request from '@/utils/request';

/**
 * 教师收藏夹相关接口
 * 管理收藏的课程、资源及自定义收藏夹分类
 */
export const teacherCollectionApi = {
  /**
   * 获取收藏列表
   * @param {Number} teacherId - 教师ID
   * @param {String} type - 资源类型: course/work/model
   * @returns {Promise} 对应类型的收藏列表
   */
  getCollectionList: (teacherId, type) => {
    return request({
      url: '/teacher/collection/list',
      method: 'get',
      params: { teacherId, type }
    });
  },

  /**
   * 新建收藏夹
   * @param {String} folderName - 收藏夹名称（20字以内）
   * @returns {Promise} 创建结果
   */
  createFolder: (folderName) => {
    return request({
      url: '/teacher/collection/folder/add',
      method: 'post',
      params: { folderName }
    });
  }
};