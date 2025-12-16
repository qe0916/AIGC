package com.education.teacher.service.impl;

import com.education.teacher.entity.TeacherDataOverview;
import com.education.teacher.entity.TeacherInfo;
import com.education.teacher.mapper.TeacherInfoMapper;
import com.education.teacher.service.TeacherHomeService;
import com.education.teacher.vo.TeacherHomeVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

/**
 * 教师个人主页Service实现（兼容注解式SQL）
 */
@Service
@RequiredArgsConstructor
public class TeacherHomeServiceImpl implements TeacherHomeService {

    private final TeacherInfoMapper teacherInfoMapper;

    @Override
    public TeacherHomeVO getTeacherHomeInfo(Long teacherId) {
        Assert.notNull(teacherId, "教师ID不能为空");

        // 1. 查teacher_info（用传入的teacherId匹配teacher_info.teacher_id）
        TeacherInfo teacherInfo = teacherInfoMapper.getInfoByTeacherId(teacherId);
        if (teacherInfo == null) {
            throw new RuntimeException("教师信息不存在，teacherId：" + teacherId);
        }

        // 2. 查teacher_data_overview（用teacher_info.id匹配，而非teacherId）
        TeacherDataOverview dataOverview = teacherInfoMapper.getDataByTeacherId(teacherId);
        if (dataOverview == null) {
            dataOverview = new TeacherDataOverview();
            dataOverview.setTeacherId(teacherId);
            dataOverview.setCourseCount(0);
            dataOverview.setResourceCount(0);
        }

        // 3. 封装VO
        TeacherHomeVO homeVO = new TeacherHomeVO();
        homeVO.setTeacherInfo(teacherInfo);
        homeVO.setDataOverview(dataOverview);
        return homeVO;
    }
}