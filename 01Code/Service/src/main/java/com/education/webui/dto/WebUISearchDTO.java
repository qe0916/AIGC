package com.education.webui.dto;

import lombok.Data;
import java.time.LocalDate;

/**
 * 搜索和筛选请求DTO
 */
@Data
public class WebUISearchDTO {

    private Long userId;

    private String keyword; // 关键词搜索

    private LocalDate startDate; // 开始日期

    private LocalDate endDate; // 结束日期

    private String styleTag; // 风格标签

    private Integer page = 1; // 当前页码

    private Integer size = 10; // 每页大小

    private Integer type = 1; // 1-历史记录，2-灵感库
}
