// src/api/teacher/message.js
// 导入已封装的service（原request.js）
import service from '@/utils/request';

export default {
  // 获取消息列表
  getMessageList(teacherId, type = 'all', page = 1, size = 10) {
    return service({
      url: '/teacher/message/list',
      method: 'get',
      params: { teacherId, type, page, size }
    });
  },
  
  // 标记消息为已读
  markAsRead(teacherId, msgIds) {
    return service({
      url: '/teacher/message/read',
      method: 'post',
      params: { teacherId }, // 教师ID放在参数中
      data: msgIds // 消息ID列表放在请求体中
    });
  },
  
  // 全部标为已读
  markAllRead(teacherId) {
    return service({
      url: '/teacher/message/read/all',
      method: 'post',
      params: { teacherId }
    });
  },
  
  // 删除消息
  deleteMessage(teacherId, msgId) {
    return service({
      url: `/teacher/message/${msgId}`,
      method: 'delete',
      params: { teacherId }
    });
  }
};