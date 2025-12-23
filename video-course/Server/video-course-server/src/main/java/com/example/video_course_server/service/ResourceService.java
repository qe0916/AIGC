package com.example.video_course_server.service;

import com.example.video_course_server.entity.Resource;
import com.example.video_course_server.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {

    @Autowired
    private ResourceRepository resourceRepository;

    /**
     * 根据课程ID获取所有资源
     */
    public List<Resource> getResourcesByCourseId(Long courseId) {
        return resourceRepository.findByCourseId(courseId);
    }

    /**
     * 根据课程ID和资源类型获取资源
     */
    public List<Resource> getResourcesByCourseIdAndType(Long courseId, String type) {
        // 这里需要扩展Repository方法或使用查询
        List<Resource> allResources = resourceRepository.findByCourseId(courseId);
        return allResources.stream()
                .filter(resource -> type.equals(resource.getType()))
                .toList();
    }

    /**
     * 根据资源ID获取资源
     */
    public Resource getResourceById(Long resourceId) {
        return resourceRepository.findById(resourceId).orElse(null);
    }

    /**
     * 添加资源
     */
    public Resource addResource(Resource resource) {
        return resourceRepository.save(resource);
    }

    /**
     * 更新资源
     */
    public Resource updateResource(Long resourceId, Resource resource) {
        resource.setResourceId(resourceId);
        return resourceRepository.save(resource);
    }

    /**
     * 删除资源
     */
    public void deleteResource(Long resourceId) {
        resourceRepository.deleteById(resourceId);
    }
}