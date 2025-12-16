package com.education.service.user;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.entity.User.VCode;
import jakarta.servlet.http.HttpServletRequest;
import com.education.vo.User.LoginVO;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface VCodeService extends IService<VCode> {
    /**
     * 生成验证码
     */
    String generateCaptcha(String account, HttpServletResponse response,String text) throws IOException;

    /**
     * 验证验证码
     */
    public boolean validateCaptcha(LoginVO loginVO);

    /**
     * 检查是否需要验证码
     */
    boolean requiresCaptcha(String account);
}
