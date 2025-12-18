package com.education.entity.workflow;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 作品收藏实体（对应work_collect表）
 */
@Data
@TableName("work_collect")
@Schema(description = "作品收藏记录")
public class WorkflowCollect {

    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "收藏ID")
    private Long id;

    @TableField("work_id")
    @Schema(description = "作品ID")
    private Long workId;

    @TableField("user_id")
    @Schema(description = "用户ID")
    private String userId;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @Schema(description = "收藏时间")
    private String createTime;
}