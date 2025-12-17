package com.education.webui.dto;

import lombok.Data;
import java.util.List;

/**
 * 统一API响应DTO
 */
@Data
public class ApiResponse<T> {

    private Integer code;
    private String message;
    private T data;
    private PageInfo page;

    // 成功响应
    public static <T> ApiResponse<T> success(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(200);
        response.setMessage("成功");
        response.setData(data);
        return response;
    }

    // 成功响应（带分页）
    public static <T> ApiResponse<List<T>> success(List<T> data, long total, int pages) {
        ApiResponse<List<T>> response = new ApiResponse<>();
        response.setCode(200);
        response.setMessage("成功");
        response.setData(data);

        PageInfo pageInfo = new PageInfo();
        pageInfo.setTotal(total);
        pageInfo.setPages(pages);
        response.setPage(pageInfo);

        return response;
    }

    // 错误响应
    public static <T> ApiResponse<T> error(String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(500);
        response.setMessage(message);
        return response;
    }

    @Data
    public static class PageInfo {
        private long total;
        private int pages;
        private int currentPage;
        private int pageSize;
    }
}