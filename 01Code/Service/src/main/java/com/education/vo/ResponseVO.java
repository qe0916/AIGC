package com.education.vo;

import com.education.constant.CodeConstant;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 通用API响应结果封装
 * @param <T> 响应数据类型
 */
@Data
@Schema(description = "API响应结果")
public class ResponseVO<T> implements Serializable {

    @Schema(
            description = "状态码",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer code;

    @Schema(
            description = "请求结果信息",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String msg;

    @Schema(
            description = "返回的业务数据",
            nullable = true
    )
    private T result;

    // 成功响应（带数据）
    public ResponseVO(T result) {
        this.code = CodeConstant.SUCCESS;
        this.msg = "操作成功";
        this.result = result;
    }

    // 成功响应（无数据）
    public ResponseVO() {
        this.code = CodeConstant.SUCCESS;
        this.msg = "操作成功";
        this.result = null;
    }

    // 错误响应（仅错误码）
    public ResponseVO(Integer code) {
        this.code = code;
        this.msg = CodeConstant.getMsg(code);
        this.result = null;
    }

    // 错误响应（错误码 + 自定义消息）
    public ResponseVO(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
        this.result = null;
    }

    // 错误响应（异常）
    public ResponseVO(Exception e) {
        this.code = CodeConstant.FAILED;
        this.msg = e.getMessage();
        this.result = null;
    }

    /**
     * 快速创建成功响应（有数据）
     */
    public static <T> ResponseVO<T> success(T data) {
        return new ResponseVO<>(data);
    }
    /*
     *   快速创建成功响应（无数据）
     * */
    public static <T> ResponseVO<T> success() {
        return new ResponseVO<>();
    }

    /**
     * 快速创建失败响应
     */
    public static <T> ResponseVO<T> fail(Integer code, String msg) {
        return new ResponseVO<>(code, msg);
    }

    /**
     * 快速创建失败响应（带数据）
     */
    public static <T> ResponseVO<T> fail(Integer code, String msg, T data) {
        ResponseVO<T> response = new ResponseVO<>(code, msg);
        response.setResult(data);
        return response;
    }
}
