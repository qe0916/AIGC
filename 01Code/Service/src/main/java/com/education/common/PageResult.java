package com.education.common;

import lombok.Data;
import java.util.List;

@Data
public class PageResult<T> {
    private List<T> list;       // 数据列表
    private Long total;         // 总记录数
    private Integer page;       // 当前页
    private Integer size;       // 每页大小

    public PageResult() {}

    public PageResult(List<T> list, Long total, Integer page, Integer size) {
        this.list = list;
        this.total = total;
        this.page = page;
        this.size = size;
    }
}