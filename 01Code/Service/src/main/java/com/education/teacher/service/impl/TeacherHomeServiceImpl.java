package com.education.teacher.service.impl;

import com.education.teacher.dto.TeacherEditDTO;
import com.education.teacher.entity.TeacherDataOverview;
import com.education.teacher.entity.TeacherInfo;
import com.education.teacher.mapper.TeacherInfoMapper;
import com.education.teacher.service.TeacherHomeService;
import com.education.teacher.vo.TeacherHomeVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;


/**
 * 教师个人主页Service实现（终极修复：调用自定义XML更新方法）
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TeacherHomeServiceImpl implements TeacherHomeService {

    private final TeacherInfoMapper teacherInfoMapper;

    @Override
    public TeacherHomeVO getTeacherHomeInfo(Long teacherId) {
        Assert.notNull(teacherId, "教师ID不能为空");

        TeacherInfo teacherInfo = teacherInfoMapper.getInfoByTeacherId(teacherId);
        if (teacherInfo == null) {
            throw new RuntimeException("教师信息不存在，teacherId：" + teacherId);
        }

        TeacherDataOverview dataOverview = teacherInfoMapper.getDataByTeacherId(teacherId);
        if (dataOverview == null) {
            dataOverview = new TeacherDataOverview();
            dataOverview.setTeacherId(teacherId);
            dataOverview.setCourseCount(0);
            dataOverview.setResourceCount(0);
        }

        TeacherHomeVO homeVO = new TeacherHomeVO();
        homeVO.setTeacherInfo(teacherInfo);
        homeVO.setDataOverview(dataOverview);
        return homeVO;
    }

    @Override
    public void updateTeacherInfo(TeacherEditDTO editDTO) {
        // 1. 入参校验
        Assert.notNull(editDTO, "编辑数据不能为空");
        Assert.notNull(editDTO.getTeacherId(), "教师ID不能为空");
        Assert.hasText(editDTO.getUsername(), "用户名不能为空");
        Assert.hasText(editDTO.getOrganization(), "所属组织不能为空");

        // 2. 验证教师存在性
        TeacherInfo oldInfo = teacherInfoMapper.getInfoByTeacherId(editDTO.getTeacherId());
        if (oldInfo == null) {
            throw new RuntimeException("教师信息不存在，无法更新");
        }
        log.info("更新教师信息：" + editDTO);

        // 3. 调用自定义XML更新方法（核心：不再依赖MyBatis-Plus通用方法）
        int updateCount = teacherInfoMapper.updateTeacherInfo(
                editDTO.getTeacherId(),
                editDTO.getUsername(),
                editDTO.getSignature(),
                editDTO.getOrganization(),
                editDTO.getPhone(),
                editDTO.getWechat(),
                editDTO.getIsFansPublic(),
                editDTO.getIsFollowPublic()
        );

        if (updateCount == 0) {
            throw new RuntimeException("更新失败，未匹配到数据");
        }
    }
}