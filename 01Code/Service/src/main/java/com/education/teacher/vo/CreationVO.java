package com.education.teacher.vo;

import lombok.Data;
import java.util.Map;

@Data
public class CreationVO {
    private Long id;
    private String title;
    private String cover;
    private String type;
    private String tool;
    private String createTime;
    private String status;
    private Map<String, Object> stats;
    private Map<String, String> detail; // 详情参数
}