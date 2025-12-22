package com.education.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.student.entity.StudentInfo;
import com.education.student.mapper.StudentInfoMapper;
import com.education.student.service.StudentInfoService;
import org.springframework.stereotype.Service;

@Service
public class StudentInfoServiceImpl extends ServiceImpl<StudentInfoMapper, StudentInfo> implements StudentInfoService {
    
    @Override
    public StudentInfo getByStudentId(Long studentId) {
        QueryWrapper<StudentInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", studentId);
        return getOne(queryWrapper);
    }
    
    @Override
    public boolean updateByStudentId(StudentInfo studentInfo) {
        // 使用UpdateWrapper确保只更新特定student_id的记录，且不更新id和student_id字段
        UpdateWrapper<StudentInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("student_id", studentInfo.getStudentId());
        
        // 创建一个新的实体对象，排除id和student_id字段
        StudentInfo updateEntity = new StudentInfo();
        updateEntity.setUsername(studentInfo.getUsername());
        updateEntity.setAvatar(studentInfo.getAvatar());
        updateEntity.setSignature(studentInfo.getSignature());
        updateEntity.setOrganization(studentInfo.getOrganization());
        updateEntity.setPhone(studentInfo.getPhone());
        updateEntity.setWechat(studentInfo.getWechat());
        updateEntity.setIsFansPublic(studentInfo.getIsFansPublic());
        updateEntity.setIsFollowPublic(studentInfo.getIsFollowPublic());
        
        return update(updateEntity, updateWrapper);
    }
}