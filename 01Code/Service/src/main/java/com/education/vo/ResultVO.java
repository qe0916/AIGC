package com.education.vo;

import lombok.Data;
<<<<<<< HEAD
import java.io.Serializable;

@Data
public class ResultVO<T> implements Serializable {
    private Integer code;
    private String message;
    private T data;
    private Long timestamp;

    public ResultVO() {
        this.timestamp = System.currentTimeMillis();
    }
=======

@Data
public class ResultVO<T> {
    private Integer code;
    private String message;
    private T data;

    public ResultVO() {}
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63

    public ResultVO(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
<<<<<<< HEAD
        this.timestamp = System.currentTimeMillis();
    }

    public static <T> ResultVO<T> success(T data) {
        return new ResultVO<>(200, "成功", data);
    }

    public static <T> ResultVO<T> success() {
        return success(null);
    }

    public static <T> ResultVO<T> error(String message) {
        return new ResultVO<>(500, message, null);
    }
}
=======
    }
}

>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
