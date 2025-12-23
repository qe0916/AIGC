package com.education.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("comfyui_work_detail")
public class WorkDetail {
    @TableId(type = IdType.AUTO)
    private Long detailId;
    private Long workId;
    private String detailImage;
    private Date publishTime;
    private Date updateTime;
    private Integer downloadCount;
    private Integer likeCount;
    private Integer collectCount;
    private Integer runCount;
    private Integer returnImageCount;
}