package com.education.teacher.vo;

import lombok.Data;
import java.util.List;

@Data
public class PageVO<T> {
    private List<T> list; // 当前页数据列表
    private long total;   // 数据总条数
}