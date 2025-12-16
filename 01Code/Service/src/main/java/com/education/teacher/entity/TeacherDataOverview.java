package com.education.teacher.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 教师数据概览表实体
 */
@Data
@TableName("teacher_data_overview")
public class TeacherDataOverview {
    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 关联教师ID */
    private Long teacherId;
    /** 开设课程数 */
    private Integer courseCount;
    /** 发布资源数 */
    private Integer resourceCount;
    /** 管理学生数 */
    private Integer studentCount;
    /** 待批作业数 */
    private Integer pendingHomework;
    /** 待批考试数 */
    private Integer pendingExam;
    /** 发布作品数 */
    private Integer workCount;
    /** 发布模型数 */
    private Integer modelCount;
    /** 发布工作流数 */
    private Integer workflowCount;
    /** 发布笔记数 */
    private Integer noteCount;
    /** 关注数 */
    private Integer followCount;
    /** 粉丝数 */
    private Integer fansCount;
    /** 获赞与收藏总数 */
    private Integer likeCollectCount;
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}