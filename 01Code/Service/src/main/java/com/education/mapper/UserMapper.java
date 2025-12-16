package com.education.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.User.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface UserMapper extends BaseMapper<User>{

    /**
     * 根据角色列表查询用户ID
     */
    @Select("SELECT id FROM user WHERE role IN (${roleIds})")
    List<String> selectUserIdsByRoles(@Param("roleIds") String roleIds);

}
