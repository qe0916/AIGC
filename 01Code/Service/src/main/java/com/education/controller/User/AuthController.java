package com.education.controller.User;

import com.education.annotation.PassToken;
import com.education.entity.User.User;
import com.education.service.UserService;
import com.education.utils.JwtUtil;
import com.education.vo.ResponseVO;
import com.education.vo.User.LoginVO;
import com.education.vo.User.RegisterVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

/**
 * 极简版认证控制器（仅保留账号+密码+角色登录核心逻辑）
 */
@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    // ========== 关键新增：注入JwtUtil实例 ==========
    @Autowired
    private JwtUtil jwtUtil;

    @PassToken
    @PostMapping("/password-login")
    public ResponseVO<User> passwordLogin(@RequestBody LoginVO loginVO) {
        // 1. 基础参数校验
        if (StringUtils.isEmpty(loginVO.getAccount())) {
            return ResponseVO.fail(400, "账号不能为空");
        }
        if (StringUtils.isEmpty(loginVO.getPassword())) {
            return ResponseVO.fail(400, "密码不能为空");
        }
        Integer role = loginVO.getRole() == null ? 0 : loginVO.getRole();

        // 2. 查询用户
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_account", loginVO.getAccount())
                .eq("user_type", role)
                .eq("status", 1);
        User user = userService.getOne(queryWrapper);

        // 3. 用户不存在校验
        if (user == null) {
            return ResponseVO.fail(404, "账号不存在或角色错误");
        }

        // 4. 密码校验（明文对比，核心修改点）
        log.info("明文密码对比：请求密码={}, 数据库密码={}", loginVO.getPassword(), user.getPassword());
        if (!loginVO.getPassword().equals(user.getPassword())) {
            return ResponseVO.fail(401, "账号或密码错误");
        }

        // 5. 账号状态校验
        if (user.getStatus() != 1) {
            return ResponseVO.fail(403, "账号已禁用");
        }

        // 6. 登录成功处理（生成Token等）
        //user.setLastLoginTime(System.currentTimeMillis());
        // ========== 关键修改：替换静态调用为实例调用 ==========
        String token = jwtUtil.generateToken(user.getId(), role.toString());
        user.setToken(token);
        user.setPassword(null); // 清除密码，避免返回
        userService.updateById(user);

        return ResponseVO.success(user);
    }
    // ========== 注册接口（密码明文存储） ==========
    @PassToken // 注册无需Token，放行Security拦截
    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "账号+密码+角色注册，密码明文存储")
    public ResponseVO<String> register(@RequestBody RegisterVO registerVO) {
        // 1. 基础参数校验
        if (StringUtils.isEmpty(registerVO.getAccount())) {
            return ResponseVO.fail(400, "注册账号不能为空");
        }
        if (StringUtils.isEmpty(registerVO.getPassword())) {
            return ResponseVO.fail(400, "注册密码不能为空");
        }
        // 可选：密码长度校验（按需保留/删除）
        if (registerVO.getPassword().length() < 6) {
            return ResponseVO.fail(400, "密码长度不能少于6位");
        }

        // 2. 检查账号是否已存在（避免重复注册）
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_account", registerVO.getAccount());
        if (userService.count(queryWrapper) > 0) {
            return ResponseVO.fail(409, "账号已存在，请更换账号");
        }

        // 3. 构建用户对象（密码明文存储）
        User user = new User();
        user.setUserAccount(registerVO.getAccount()); // 账号
        user.setPassword(registerVO.getPassword()); // 明文存储密码（核心：无加密）
        user.setUserType(registerVO.getRole() == null ? 0 : registerVO.getRole()); // 默认普通用户
        user.setStatus(1); // 账号启用（1=启用，0=禁用）
        // 可扩展：根据User实体补充手机号、邮箱等字段
        // user.setPhone(registerVO.getPhone());
        // user.setEmail(registerVO.getEmail());
        user.setPhone("");

        // 4. 保存到数据库
        boolean saveSuccess = userService.save(user);
        if (!saveSuccess) {
            return ResponseVO.fail(500, "注册失败，请重试");
        }

        log.info("用户注册成功（明文密码）：账号={}", registerVO.getAccount());
        return ResponseVO.success("注册成功，可直接登录");
    }

}