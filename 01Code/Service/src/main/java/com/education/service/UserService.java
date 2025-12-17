package com.education.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.entity.User.User;

import java.util.List;
import java.util.Map;


public interface UserService extends IService<User> {

    Map<String, String> getNameMapByIds(List<String> userIds);


}