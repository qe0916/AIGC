package com.education.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.student.entity.StudentDataOverview;
import com.education.student.mapper.StudentDataOverviewMapper;
import com.education.student.service.StudentDataOverviewService;
import org.springframework.stereotype.Service;

@Service
public class StudentDataOverviewServiceImpl extends ServiceImpl<StudentDataOverviewMapper, StudentDataOverview> implements StudentDataOverviewService {
    
    @Override
    public StudentDataOverview getByStudentId(Long studentId) {
        QueryWrapper<StudentDataOverview> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", studentId);
        return getOne(queryWrapper);
    }
    
    @Override
    public boolean updateByStudentId(StudentDataOverview studentDataOverview) {
        // 使用UpdateWrapper确保只更新特定student_id的记录，且不更新id和student_id字段
        UpdateWrapper<StudentDataOverview> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("student_id", studentDataOverview.getStudentId());
        
        // 创建一个新的实体对象，排除id和student_id字段
        StudentDataOverview updateEntity = new StudentDataOverview();
        updateEntity.setCourseCount(studentDataOverview.getCourseCount());
        updateEntity.setLearningTime(studentDataOverview.getLearningTime());
        updateEntity.setPendingCourse(studentDataOverview.getPendingCourse());
        updateEntity.setPendingHomework(studentDataOverview.getPendingHomework());
        updateEntity.setPendingExam(studentDataOverview.getPendingExam());
        updateEntity.setWorkCount(studentDataOverview.getWorkCount());
        updateEntity.setModelCount(studentDataOverview.getModelCount());
        updateEntity.setWorkflowCount(studentDataOverview.getWorkflowCount());
        updateEntity.setNoteCount(studentDataOverview.getNoteCount());
        updateEntity.setFollowCount(studentDataOverview.getFollowCount());
        updateEntity.setFansCount(studentDataOverview.getFansCount());
        updateEntity.setLikeCollectCount(studentDataOverview.getLikeCollectCount());
        
        return update(updateEntity, updateWrapper);
    }
}