package com.education.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("work_like")
public class WorkLike {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long workId;
    private String userId;
    private Date createTime;
}