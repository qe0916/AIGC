package com.education.entity.workflow;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 作品点赞实体（对应work_like表）
 */
@Data
@TableName("work_like")
@Schema(description = "作品点赞记录")
public class WorkflowLike {

    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "点赞ID")
    private Long id;

    @TableField("work_id")
    @Schema(description = "作品ID")
    private Long workId;

    @TableField("user_id")
    @Schema(description = "用户ID")
    private String userId;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @Schema(description = "点赞时间")
    private String createTime;

    @TableField("status")
    @Schema(description = "状态：1-有效，0-取消")
    private Integer status = 1;
}