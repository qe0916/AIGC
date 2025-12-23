package com.comfyui.service;

import com.comfyui.dto.AuthDTO;
import com.comfyui.entity.User;
import com.comfyui.repository.UserRepository;
import com.comfyui.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * 用户注册
     */
    @Transactional
    public AuthDTO.LoginResponse register(AuthDTO.RegisterRequest request) {
        // 检查用户名
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("用户名已被使用");
        }
        // 检查邮箱
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("邮箱已被注册");
        }

        // 创建用户
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setCredits(100);
        user.setRole(User.Role.USER);
        userRepository.save(user);

        // 生成Token
        String token = jwtTokenProvider.generateToken(user.getId(), user.getRole().name());

        AuthDTO.LoginResponse response = new AuthDTO.LoginResponse();
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());
        response.setCredits(user.getCredits());
        response.setToken(token);
        return response;
    }

    /**
     * 用户登录
     */
    public AuthDTO.LoginResponse login(AuthDTO.LoginRequest request) {
        // 查找用户（支持用户名或邮箱登录）
        User user = userRepository.findByUsername(request.getUsername())
                .or(() -> userRepository.findByEmail(request.getUsername()))
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        // 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        // 生成Token
        String token = jwtTokenProvider.generateToken(user.getId(), user.getRole().name());

        AuthDTO.LoginResponse response = new AuthDTO.LoginResponse();
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());
        response.setCredits(user.getCredits());
        response.setToken(token);
        return response;
    }

    /**
     * 获取用户信息
     */
    public AuthDTO.UserInfo getUserInfo(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        AuthDTO.UserInfo info = new AuthDTO.UserInfo();
        info.setId(user.getId());
        info.setUsername(user.getUsername());
        info.setEmail(user.getEmail());
        info.setRole(user.getRole().name());
        info.setCredits(user.getCredits());
        return info;
    }

    /**
     * 扣除积分
     */
    @Transactional
    public void deductCredits(Long userId, Integer amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        if (user.getCredits() < amount) {
            throw new RuntimeException("积分不足");
        }
        user.setCredits(user.getCredits() - amount);
        userRepository.save(user);
    }

    /**
     * 检查积分
     */
    public boolean hasEnoughCredits(Long userId, Integer amount) {
        User user = userRepository.findById(userId).orElse(null);
        return user != null && user.getCredits() >= amount;
    }
}
