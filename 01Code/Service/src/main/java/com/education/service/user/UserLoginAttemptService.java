package com.education.service.user;

public interface UserLoginAttemptService {
    // 登录失败，记录次数
    void loginFailed(String account);
    // 登录成功，清除失败记录
    void loginSuccess(String account);
    // 获取失败次数
    int getFailedAttempts(String account);
}
