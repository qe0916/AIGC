package com.education.student.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("student_data_overview")
public class StudentDataOverview {
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @TableField("student_id")
    private Long studentId;
    
    @TableField("course_count")
    private Integer courseCount;
    
    @TableField("learning_time")
    private Float learningTime;
    
    @TableField("pending_course")
    private Integer pendingCourse;
    
    @TableField("pending_homework")
    private Integer pendingHomework;
    
    @TableField("pending_exam")
    private Integer pendingExam;
    
    @TableField("work_count")
    private Integer workCount;
    
    @TableField("model_count")
    private Integer modelCount;
    
    @TableField("workflow_count")
    private Integer workflowCount;
    
    @TableField("note_count")
    private Integer noteCount;
    
    @TableField("follow_count")
    private Integer followCount;
    
    @TableField("fans_count")
    private Integer fansCount;
    
    @TableField("like_collect_count")
    private Integer likeCollectCount;
    
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}