package com.example.video_course_server.service;

import com.example.video_course_server.entity.Statistics;
import com.example.video_course_server.repository.StatisticsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisticsService {

    @Autowired
    private StatisticsRepository statisticsRepository;

    public List<Statistics> getStatisticsByCourseId(Long courseId) {
        return statisticsRepository.findByCourseId(courseId);
    }

    public Statistics getStatByCourseAndType(Long courseId, String dataType) {
        return statisticsRepository.findByCourseId(courseId)
                .stream()
                .filter(stat -> stat.getDataType().equals(dataType))
                .findFirst()
                .orElse(null);
    }

    public List<Statistics> getAllStatistics() {
        return statisticsRepository.findAll();
    }
}