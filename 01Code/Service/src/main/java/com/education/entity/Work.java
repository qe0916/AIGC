package com.education.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("comfyui_works")
public class Work {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String taskId;
    private String workName;
    private String author;
    private String fileUrl;
    private String tags;
    private String workflowSnap;
    private String promptPositive;
    private String promptNegative;
    private Long seed;
    private Boolean visibility;
    private Date createTime;
}