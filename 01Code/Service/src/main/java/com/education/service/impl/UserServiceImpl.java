package com.education.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.entity.User.User;
import com.education.mapper.UserMapper;
import com.education.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class  UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public Map<String, String> getNameMapByIds(List<String> userIds) {
        if (CollectionUtils.isEmpty(userIds)) {
            return Map.of(); // 返回一个空的不可变Map
        }

        // 查询出所有ID在 userIds 列表中的用户
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("id", userIds); // 假设用户表的主键字段是 id
        queryWrapper.select("id", "nickname"); // 只查询id和username，提高效率

        List<User> users = list(queryWrapper);

        // 将 List<User> 转换为 Map<id, username>
        return users.stream().collect(
                Collectors.toMap(User::getId, User::getNickname)
        );
    }


}
