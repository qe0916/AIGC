package com.education.constant;

import java.util.HashMap;
import java.util.Map;

public class CodeConstant {
    public static final Integer SUCCESS = 200;
    public static final Integer FAILED = 500;
    public static final Integer PAGE_NOT_FIND = 1100;
    public static final Integer PARAMS_ERROR = 1101;
    public static final Integer FORMAT_ERROR = 1102;
    private static final Map<Integer, String> CODE = new HashMap();
    public CodeConstant() {
    }

    public static final String getMsg(int code) {
        return (String)CODE.get(code);
    }

    static {
        CODE.put(SUCCESS, "操作成功");
        CODE.put(PAGE_NOT_FIND, "缺少分页参数");
        CODE.put(PARAMS_ERROR, "缺少关键参数");
        CODE.put(FORMAT_ERROR, "数据格式错误");
    }
}