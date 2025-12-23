package com.example.video_course_server.service;

import com.example.video_course_server.dto.LearningProgressDTO;
import com.example.video_course_server.entity.LearningProgress;
import com.example.video_course_server.repository.LearningProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LearningProgressService {

    @Autowired
    private LearningProgressRepository learningProgressRepository;

    /**
     * 获取用户的学习进度概览
     * @param userId 用户ID
     * @return 学习进度DTO
     */
    public LearningProgressDTO getUserLearningProgress(Long userId) {
        // 获取用户的所有学习记录
        List<LearningProgress> progressList = learningProgressRepository.findByUserId(userId);

        if (progressList == null || progressList.isEmpty()) {
            return new LearningProgressDTO();
        }

        LearningProgressDTO dto = new LearningProgressDTO();

        // 统计各种状态的章节
        int totalChapters = progressList.size();
        int completedChapters = 0;
        int learningTime = 0;
        String lastStudyTime = null;

        for (LearningProgress progress : progressList) {
            // 统计已学习的章节
            if (LearningProgress.Status.已学习.equals(progress.getStatus())) {
                completedChapters++;
            }

            // 累计学习时长（从LastPlayedPosition获取，单位：秒转换为分钟）
            if (progress.getLastPlayedPosition() != null && progress.getLastPlayedPosition() > 0) {
                learningTime += progress.getLastPlayedPosition() / 60; // 转换为分钟
            }

            // 查找最近学习时间（这里可以根据实际情况添加时间戳字段）
            // 当前使用状态判断：优先显示"正在学习"的章节
            if (LearningProgress.Status.正在学习.equals(progress.getStatus())) {
                // 这里可以根据需要返回具体的章节信息
                lastStudyTime = "最近学习: 章节" + progress.getChapterId();
            }
        }

        // 计算总体进度
        double overallProgress = totalChapters > 0 ?
                (double) completedChapters / totalChapters * 100 : 0;

        // 根据CSV文件中的数据模式，假设课时数与章节数有对应关系
        // 这里可以根据实际业务调整，比如一个章节包含多个课时
        int totalLessons = totalChapters * 2; // 假设每个章节有2个课时
        int completedLessons = completedChapters * 2; // 已学章节的课时

        // 如果没有找到最近学习，使用第一条记录
        if (lastStudyTime == null && !progressList.isEmpty()) {
            LearningProgress firstProgress = progressList.get(0);
            lastStudyTime = "最近学习: 章节" + firstProgress.getChapterId();
        }

        dto.setOverallProgress(Math.round(overallProgress * 100.0) / 100.0); // 保留两位小数
        dto.setCompletedChapters(completedChapters);
        dto.setTotalChapters(totalChapters);
        dto.setCompletedLessons(completedLessons);
        dto.setTotalLessons(totalLessons);
        dto.setLearningTime(learningTime);
        dto.setLastStudyTime(lastStudyTime != null ? lastStudyTime : "暂无学习记录");

        return dto;
    }

    /**
     * 获取用户的所有学习记录
     * @param userId 用户ID
     * @return 学习记录列表
     */
    public List<LearningProgress> getAllUserProgress(Long userId) {
        return learningProgressRepository.findByUserId(userId);
    }

    /**
     * 更新学习进度
     * @param userId 用户ID
     * @param chapterId 章节ID
     * @param lastPlayedPosition 最后播放位置
     * @param status 学习状态
     * @return 更新后的学习进度
     */
    public LearningProgress updateLearningProgress(Long userId, Long chapterId,
                                                   Integer lastPlayedPosition,
                                                   LearningProgress.Status status) {
        // 查找现有记录
        LearningProgress progress = learningProgressRepository.findByUserIdAndChapterId(userId, chapterId);

        if (progress == null) {
            // 创建新记录
            progress = new LearningProgress();
            progress.setUserId(userId);
            progress.setChapterId(chapterId);
        }

        // 更新数据
        if (lastPlayedPosition != null) {
            progress.setLastPlayedPosition(lastPlayedPosition);
        }

        if (status != null) {
            progress.setStatus(status);
        }

        // 保存到数据库
        return learningProgressRepository.save(progress);
    }
}