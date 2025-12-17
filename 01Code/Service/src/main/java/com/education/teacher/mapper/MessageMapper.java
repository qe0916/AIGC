package com.education.teacher.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.teacher.entity.Message;
import com.education.teacher.vo.MessageVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MessageMapper extends BaseMapper<Message> {
    /**
     * 分页查询消息列表
     */
    List<MessageVO> selectMessages(
            @Param("teacherId") Long teacherId,
            @Param("type") String type,
            @Param("isRead") Integer isRead,
            @Param("offset") int offset,
            @Param("limit") int limit);

    /**
     * 查询消息总数（用于分页）
     */
    long countMessages(
            @Param("teacherId") Long teacherId,
            @Param("type") String type,
            @Param("isRead") Integer isRead);

    /**
     * 更新消息已读状态
     */
    int updateReadStatus(@Param("ids") List<Long> ids, @Param("isRead") int isRead);

    /**
     * 删除消息
     */
    int deleteMessage(@Param("id") Long id, @Param("teacherId") Long teacherId);
}