import request from '@/utils/request'; 
/**
 * 教师进修学堂相关接口
 * 管理教师进修课程、学习进度与AI计划生成
 */
export const teacherAcademyApi = {
  /**
   * 获取我的学习课程
   * @param {Number} teacherId - 教师ID
   * @returns {Promise} 分页课程数据
   */
  getMyCourses: (teacherId) => {
    return request({
      url: '/teacher/academy/courses',
      method: 'get',
      params: { teacherId }
    });
  },

  /**
   * AI智能生成学习计划
   * @param {Number} courseId - 课程ID
   * @returns {Promise} 学习计划详情
   */
  generateAiStudyPlan: (courseId) => {
    return request({
      url: '/teacher/academy/plan/ai-generate',
      method: 'post',
      data: { courseId }
    });
  }
};