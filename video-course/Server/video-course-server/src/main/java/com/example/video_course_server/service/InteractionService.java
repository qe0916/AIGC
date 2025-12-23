package com.example.video_course_server.service;

import com.example.video_course_server.dto.*;
import com.example.video_course_server.entity.Interaction;
import com.example.video_course_server.repository.InteractionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class InteractionService {

    @Autowired
    private InteractionRepository interactionRepository;

    /**
     * 获取课程的所有互动数据（教师任务 + 学生提问）
     * @param courseId 课程ID
     * @return 互动数据
     */
    public InteractionsResponseDTO getCourseInteractions(Long courseId) {
        // 获取课程的所有互动
        List<Interaction> allInteractions = interactionRepository.findByCourseId(courseId);

        InteractionsResponseDTO response = new InteractionsResponseDTO();

        // 1. 处理教师讨论任务（parentId为null的可能是教师发布的内容）
        // 在实际项目中，可能需要通过用户角色来判断
        List<TaskDTO> teacherTasks = new ArrayList<>();
        List<QuestionDTO> questions = new ArrayList<>();

        // 首先区分出问题和回答
        Map<Long, QuestionDTO> questionMap = new HashMap<>();

        for (Interaction interaction : allInteractions) {
            if (interaction.getParentId() == null) {
                // 这是问题/任务（父级ID为空）
                if (isTeacherPost(interaction)) {
                    // 教师发布的任务
                    teacherTasks.add(convertToTaskDTO(interaction, allInteractions));
                } else {
                    // 学生提问
                    QuestionDTO questionDTO = convertToQuestionDTO(interaction);
                    questionMap.put(interaction.getInteractionId(), questionDTO);
                }
            }
        }

        // 2. 处理回答
        for (Interaction interaction : allInteractions) {
            if (interaction.getParentId() != null) {
                // 这是回答，添加到对应的问题中
                Long parentId = interaction.getParentId();
                if (questionMap.containsKey(parentId)) {
                    AnswerDTO answerDTO = convertToAnswerDTO(interaction);
                    questionMap.get(parentId).getAnswers().add(answerDTO);
                }
            }
        }

        // 3. 计算问题的参与人数（提问者 + 回答者）
        for (QuestionDTO question : questionMap.values()) {
            // 参与人数 = 1（提问者） + 回答数量
            int participants = 1 + question.getAnswers().size();
            // 这里可以设置到一个扩展字段中，或者通过其他方式返回
        }

        response.setTeacherTasks(teacherTasks);
        response.setQuestions(new ArrayList<>(questionMap.values()));

        return response;
    }

    /**
     * 判断是否为教师发布的内容
     * 在实际项目中，这里应该查询用户表判断用户角色
     * 这里根据publisherId简单判断：假设教师ID为10、11
     */
    private boolean isTeacherPost(Interaction interaction) {
        Long teacherId = interaction.getPublisherId();
        // 假设ID为10、11的是教师账号
        return teacherId == 10L || teacherId == 11L;
    }

    /**
     * 转换为教师任务DTO
     */
    private TaskDTO convertToTaskDTO(Interaction interaction, List<Interaction> allInteractions) {
        TaskDTO taskDTO = new TaskDTO();
        taskDTO.setId(interaction.getInteractionId());

        // 从内容中提取标题（取前20个字符作为标题）
        String content = interaction.getContent();
        if (content.length() > 20) {
            taskDTO.setTitle(content.substring(0, 20) + "...");
        } else {
            taskDTO.setTitle(content);
        }

        taskDTO.setContent(content);
        taskDTO.setTimestamp(interaction.getTimestamp());

        // 计算参与人数（统计对该任务的回复）
        long participants = allInteractions.stream()
                .filter(i -> Objects.equals(i.getParentId(), interaction.getInteractionId()))
                .count();
        taskDTO.setParticipants((int) participants + 1); // +1 包括教师自己

        return taskDTO;
    }

    /**
     * 转换为学生提问DTO
     */
    private QuestionDTO convertToQuestionDTO(Interaction interaction) {
        QuestionDTO questionDTO = new QuestionDTO();
        questionDTO.setId(interaction.getInteractionId());
        questionDTO.setAuthor("学生" + interaction.getPublisherId()); // 在实际项目中，这里应该查询用户表获取用户名
        questionDTO.setContent(interaction.getContent());
        questionDTO.setTimestamp(interaction.getTimestamp());
        questionDTO.setCourseId(interaction.getCourseId());
        questionDTO.setPublisherId(interaction.getPublisherId());
        questionDTO.setParentId(interaction.getParentId());

        return questionDTO;
    }

    /**
     * 转换为回答DTO
     */
    private AnswerDTO convertToAnswerDTO(Interaction interaction) {
        AnswerDTO answerDTO = new AnswerDTO();
        answerDTO.setId(interaction.getInteractionId());

        // 判断回答者是教师还是学生
        String authorName;
        if (isTeacherPost(interaction)) {
            authorName = "教师" + interaction.getPublisherId();
        } else {
            authorName = "学生" + interaction.getPublisherId();
        }

        answerDTO.setAuthor(authorName);
        answerDTO.setContent(interaction.getContent());
        answerDTO.setTimestamp(interaction.getTimestamp());
        answerDTO.setPublisherId(interaction.getPublisherId());
        answerDTO.setParentId(interaction.getParentId());

        return answerDTO;
    }

    /**
     * 添加新的互动（提问或回答）
     * @param interaction 互动实体
     * @return 保存后的互动
     */
    public Interaction addInteraction(Interaction interaction) {
        if (interaction.getTimestamp() == null) {
            interaction.setTimestamp(java.time.LocalDateTime.now());
        }
        return interactionRepository.save(interaction);
    }

    /**
     * 获取特定问题的所有回答
     * @param questionId 问题ID
     * @return 回答列表
     */
    public List<AnswerDTO> getAnswersForQuestion(Long questionId) {
        // 先获取问题本身
        Interaction question = interactionRepository.findById(questionId).orElse(null);
        if (question == null) {
            return Collections.emptyList();
        }

        // 获取该问题的所有回复
        List<Interaction> answers = interactionRepository.findByCourseIdAndParentId(
                question.getCourseId(), questionId);

        return answers.stream()
                .map(this::convertToAnswerDTO)
                .collect(Collectors.toList());
    }

    /**
     * 获取用户发布的所有互动
     * @param publisherId 用户ID
     * @return 互动列表
     */
    public List<Interaction> getUserInteractions(Long publisherId) {
        return interactionRepository.findByPublisherId(publisherId);
    }

    /**
     * 删除互动
     * @param interactionId 互动ID
     */
    public void deleteInteraction(Long interactionId) {
        interactionRepository.deleteById(interactionId);
    }

    /**
     * 搜索课程中的互动内容
     * @param courseId 课程ID
     * @param keyword 关键词
     * @return 匹配的互动列表
     */
    public List<Interaction> searchInteractions(Long courseId, String keyword) {
        List<Interaction> courseInteractions = interactionRepository.findByCourseId(courseId);

        return courseInteractions.stream()
                .filter(interaction -> interaction.getContent().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}