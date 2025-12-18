package com.education.service.workflow.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.entity.workflow.WorkflowPost;
import com.education.mapper.workflow.WorkflowPostMapper;
import com.education.service.workflow.WorkflowPostService;
import com.education.vo.workflow.WorkflowPostDetailVO;
import com.education.vo.workflow.WorkflowPostPreviewVO;
import com.education.vo.workflow.WorkflowPostQueryVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class WorkflowPostServiceImpl extends ServiceImpl<WorkflowPostMapper, WorkflowPost> implements WorkflowPostService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public List<WorkflowPostPreviewVO> getPostPreviewList(WorkflowPostQueryVO queryVO) {
        try {
            // 构建查询条件
            QueryWrapper<WorkflowPost> queryWrapper = buildQueryWrapper(queryVO);

            // 分页
            Page<WorkflowPost> page = new Page<>(queryVO.getPage(), queryVO.getPageSize());
            Page<WorkflowPost> resultPage = this.page(page, queryWrapper);

            // 转换为VO
            List<WorkflowPostPreviewVO> previewVOS = new ArrayList<>();
            for (WorkflowPost post : resultPage.getRecords()) {
                previewVOS.add(convertToPreviewVO(post));
            }

            return previewVOS;
        } catch (Exception e) {
            log.error("获取作品列表失败", e);
            throw new RuntimeException("获取作品列表失败", e);
        }
    }

    @Override
    public WorkflowPostDetailVO getPostDetail(String postId) {
        try {
            // 使用自定义SQL获取包含统计信息的作品
            WorkflowPost post = baseMapper.selectWithDetail(Long.parseLong(postId));
            if (post == null) {
                return null;
            }

            WorkflowPostDetailVO detailVO = new WorkflowPostDetailVO();
            BeanUtils.copyProperties(post, detailVO);

            // 处理时间字段
            if (post.getCreateTime() != null) {
                try {
                    detailVO.setCreateTime(LocalDateTime.parse(post.getCreateTime(), formatter));
                } catch (Exception e) {
                    log.warn("时间格式解析失败: {}", post.getCreateTime());
                }
            }

            // 设置作者信息
            detailVO.setAuthorName(post.getAuthorId());

            // 设置标签列表
            if (StringUtils.isNotBlank(post.getTags())) {
                String[] tags = post.getTags().split(",");
                List<String> tagList = new ArrayList<>();
                for (String tag : tags) {
                    if (StringUtils.isNotBlank(tag.trim())) {
                        tagList.add(tag.trim());
                    }
                }
                detailVO.setTagList(tagList);
            }

            return detailVO;
        } catch (Exception e) {
            log.error("获取作品详情失败", e);
            throw new RuntimeException("获取作品详情失败", e);
        }
    }

    @Override
    public void increaseViewCount(String postId) {
        try {
            baseMapper.increaseViewCount(Long.parseLong(postId));
        } catch (Exception e) {
            log.error("增加下载量失败", e);
            throw new RuntimeException("增加下载量失败", e);
        }
    }

    @Override
    public List<WorkflowPostPreviewVO> getPostsByTag(String tag, String sortBy) {
        try {
            QueryWrapper<WorkflowPost> queryWrapper = new QueryWrapper<>();
            queryWrapper.like("tags", tag);
            queryWrapper.eq("visibility", 1);

            applySort(queryWrapper, sortBy);

            List<WorkflowPost> posts = this.list(queryWrapper);

            List<WorkflowPostPreviewVO> result = new ArrayList<>();
            for (WorkflowPost post : posts) {
                result.add(convertToPreviewVO(post));
            }

            return result;
        } catch (Exception e) {
            log.error("根据标签获取作品失败", e);
            throw new RuntimeException("根据标签获取作品失败", e);
        }
    }

    @Override
    public List<WorkflowPostPreviewVO> getPostsByAuthor(String authorId, String sortBy) {
        try {
            QueryWrapper<WorkflowPost> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("author", authorId);
            queryWrapper.eq("visibility", 1);

            applySort(queryWrapper, sortBy);

            List<WorkflowPost> posts = this.list(queryWrapper);

            List<WorkflowPostPreviewVO> result = new ArrayList<>();
            for (WorkflowPost post : posts) {
                result.add(convertToPreviewVO(post));
            }

            return result;
        } catch (Exception e) {
            log.error("根据作者获取作品失败", e);
            throw new RuntimeException("根据作者获取作品失败", e);
        }
    }

    @Override
    public List<WorkflowPostPreviewVO> getLatestPosts(int limit) {
        try {
            QueryWrapper<WorkflowPost> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("visibility", 1);
            queryWrapper.orderByDesc("create_time");
            queryWrapper.last("LIMIT " + limit);

            List<WorkflowPost> posts = this.list(queryWrapper);

            List<WorkflowPostPreviewVO> result = new ArrayList<>();
            for (WorkflowPost post : posts) {
                result.add(convertToPreviewVO(post));
            }

            return result;
        } catch (Exception e) {
            log.error("获取最新作品失败", e);
            throw new RuntimeException("获取最新作品失败", e);
        }
    }

    /**
     * 构建查询条件
     */
    private QueryWrapper<WorkflowPost> buildQueryWrapper(WorkflowPostQueryVO queryVO) {
        QueryWrapper<WorkflowPost> queryWrapper = new QueryWrapper<>();

        // 关键词搜索
        if (StringUtils.isNotBlank(queryVO.getKeyword())) {
            queryWrapper.and(wrapper -> wrapper
                    .like("work_name", queryVO.getKeyword())
                    .or()
                    .like("prompt_positive", queryVO.getKeyword())
                    .or()
                    .like("prompt_negative", queryVO.getKeyword())
                    .or()
                    .like("tags", queryVO.getKeyword())
            );
        }

        // 作者筛选
        if (StringUtils.isNotBlank(queryVO.getAuthorId())) {
            queryWrapper.eq("author", queryVO.getAuthorId());
        }

        // 标签筛选
        if (StringUtils.isNotBlank(queryVO.getTag())) {
            queryWrapper.like("tags", queryVO.getTag());
        }

        // 可见性筛选
        queryWrapper.eq("visibility", queryVO.getVisibility());

        // 排序
        applySort(queryWrapper, queryVO.getSortBy());

        return queryWrapper;
    }

    /**
     * 应用排序
     */
    private void applySort(QueryWrapper<WorkflowPost> queryWrapper, String sortBy) {
        if ("hot".equals(sortBy)) {
            // 热门排序暂时按创建时间，后期可以按点赞数排序
            queryWrapper.orderByDesc("create_time");
        } else {
            // 默认按最新排序
            queryWrapper.orderByDesc("create_time");
        }
    }

    /**
     * 将WorkflowPost转换为WorkflowPostPreviewVO
     */
    private WorkflowPostPreviewVO convertToPreviewVO(WorkflowPost post) {
        WorkflowPostPreviewVO previewVO = new WorkflowPostPreviewVO();
        BeanUtils.copyProperties(post, previewVO);

        // 设置ID（从Long转为String）
        previewVO.setId(post.getId().toString());

        // 设置标题和作者
        previewVO.setTitle(post.getTitle());
        previewVO.setAuthorId(post.getAuthorId());
        previewVO.setAuthorName(post.getAuthorId());

        // 处理时间字段
        if (post.getCreateTime() != null) {
            try {
                previewVO.setCreateTime(LocalDateTime.parse(post.getCreateTime(), formatter));
            } catch (Exception e) {
                log.warn("时间格式解析失败: {}", post.getCreateTime());
            }
        }

        // 设置封面图
        previewVO.setCoverImage(post.getCoverImage());

        // 设置标签
        previewVO.setTags(post.getTags());

        // 生成内容摘要（从正向提示词中取前100字）
        String summary = "";
        if (StringUtils.isNotBlank(post.getPositivePrompt())) {
            if (post.getPositivePrompt().length() > 100) {
                summary = post.getPositivePrompt().substring(0, 100) + "...";
            } else {
                summary = post.getPositivePrompt();
            }
        }
        previewVO.setSummary(summary);

        // 设置统计信息（从comfyui_work_detail表获取）
        previewVO.setDownloadCount(post.getDownloadCount() != null ? post.getDownloadCount() : 0);
        previewVO.setLikeCount(post.getLikeCount() != null ? post.getLikeCount() : 0);
        previewVO.setCollectCount(post.getCollectCount() != null ? post.getCollectCount() : 0);
        previewVO.setRunCount(post.getRunCount() != null ? post.getRunCount() : 0);
        previewVO.setFeedbackCount(post.getFeedbackCount() != null ? post.getFeedbackCount() : 0);
        previewVO.setCommentCount(post.getCommentCount() != null ? post.getCommentCount() : 0);

        return previewVO;
    }
}