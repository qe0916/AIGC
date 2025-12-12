package com.education.utils;

import java.util.Collections;
import java.util.Map;

public class ThreadLocalUtil {
    private static final ThreadLocal<Map<String, Object>> threadLocal = new ThreadLocal<>();

    public static void set(Map<String, Object> info) {
        threadLocal.set(info);
    }
    // 返回非null的Map（如果未设置则返回空Map）
    public static Map<String, Object> get1() {
        Map<String, Object> map = threadLocal.get();
        return map != null ? map : Collections.emptyMap(); // 永远不返回null
    }
    public static Map<String, Object> get() {
        return threadLocal.get();
    }

    public static void remove() {
        threadLocal.remove();
    }
}
