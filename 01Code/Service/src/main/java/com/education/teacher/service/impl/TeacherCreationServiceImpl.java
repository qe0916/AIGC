package com.education.teacher.service.impl;

import com.education.teacher.entity.TeacherCreation;
import com.education.teacher.mapper.TeacherCreationMapper;
import com.education.teacher.service.TeacherCreationService;
import com.education.teacher.vo.CreationVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class TeacherCreationServiceImpl implements TeacherCreationService {

    private final TeacherCreationMapper creationMapper;

    @Override
    public Result<PageVO<CreationVO>> getCreationList(Long teacherId, String type, int page, int size) {
        // 逻辑：返回空列表，前端用Mock数据展示
        PageVO<CreationVO> pageVO = new PageVO<>();
        pageVO.setList(new ArrayList<>());
        pageVO.setTotal(0);
        return Result.success(pageVO);
    }

    @Override
    public Result<Map<String, String>> parseRemixParams(Long creationId) {
        log.info("AI 解析参数中... creationId: {}", creationId);
        // 逻辑：返回“一键同款”的参数
        Map<String, String> params = new HashMap<>();
        params.put("prompt", "masterpiece, best quality, 8k, cyberpunk city");
        params.put("seed", String.valueOf(System.currentTimeMillis()));
        params.put("model", "RevAnimated_v1.2");
        return Result.success(params);
    }

    @Override
    public Result<String> publishCreation(Long creationId) {
        // 模拟审核延迟
        try { Thread.sleep(500); } catch (InterruptedException e) {
            // 模拟业务耗时，无需处理中断异常  <-- 加上这行注释
        }
        log.info("作品 {} 已提交内容安全审核", creationId);
        return Result.success("提交成功，进入审核队列");
    }
}