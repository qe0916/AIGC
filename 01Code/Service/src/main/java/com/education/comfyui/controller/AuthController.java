package com.comfyui.controller;

import com.comfyui.dto.AuthDTO;
import com.comfyui.dto.Result;
import com.comfyui.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<AuthDTO.LoginResponse> register(@Valid @RequestBody AuthDTO.RegisterRequest request) {
        try {
            AuthDTO.LoginResponse response = userService.register(request);
            return Result.success("注册成功", response);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<AuthDTO.LoginResponse> login(@Valid @RequestBody AuthDTO.LoginRequest request) {
        try {
            AuthDTO.LoginResponse response = userService.login(request);
            return Result.success("登录成功", response);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/me")
    public Result<AuthDTO.UserInfo> getCurrentUser(Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();
            AuthDTO.UserInfo userInfo = userService.getUserInfo(userId);
            return Result.success(userInfo);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取用户积分
     */
    @GetMapping("/credits")
    public Result<?> getCredits(Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();
            AuthDTO.UserInfo userInfo = userService.getUserInfo(userId);
            return Result.success(java.util.Map.of("credits", userInfo.getCredits()));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
