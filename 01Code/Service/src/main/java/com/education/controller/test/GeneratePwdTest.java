/*package com.education.controller.test;

import org.springframework.security.crypto.bcrypt.BCrypt;

public class GeneratePwdTest {
    public static void main(String[] args) {
        String rawPwd = "654321";
        // 生成BCrypt加密值（每次生成的盐不同，结果会略有差异，但都能匹配）
        String encryptedPwd = BCrypt.hashpw(rawPwd, BCrypt.gensalt());
        System.out.println("654321的加密值：" + encryptedPwd);
    }
}*/