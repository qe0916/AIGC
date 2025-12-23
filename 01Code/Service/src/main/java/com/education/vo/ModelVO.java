package com.education.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class ModelVO {
    private Long id;
    private String name;
    private String description;
    private String coverUrl;
    private String style;
    private String type;
    private BigDecimal rating;
    private Integer useCount;
    private Long authorId;
    private String authorName;
    private String fileSize;
    private String fileFormat;
    private String downloadUrl;
    private String tags;
    private Boolean isOfficial;
    private Boolean isRecommended;
    private Date updateTime;
    private Date createTime;
}