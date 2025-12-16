<!-- src/components/Teacher/MessageCenter.vue -->
<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>消息中心</span>
        <div class="section-controls">
          <el-select v-model="messageType" size="small" placeholder="消息类型">
            <el-option label="全部" value="all" />
            <el-option label="系统消息" value="system" />
            <el-option label="任务消息" value="task" />
            <el-option label="互动消息" value="interact" />
            <el-option label="未读消息" value="unread" />
          </el-select>
          <el-button size="small" type="primary" @click="markAllRead">全部已读</el-button>
        </div>
      </div>
    </template>

    <div class="message-list">
      <el-card 
        v-for="(msg, index) in filteredMessages" 
        :key="msg.id" 
        class="message-item"
        :class="{ 'unread': !msg.isRead }"
      >
        <div class="message-header">
          <!-- 修正：直接使用 el-icon 组件+图标名称，避免组件导入的命名问题 -->
          <el-avatar class="message-avatar">
            <el-icon :size="20">
              <component :is="getMsgIconName(msg)" />
            </el-icon>
          </el-avatar>
          <div class="message-title">
            <h5>{{ msg.title }}</h5>
            <span class="message-time">{{ msg.time }}</span>
          </div>
          <el-button 
            v-if="!msg.isRead" 
            size="mini" 
            type="primary" 
            @click="markRead(index)"
          >
            标为已读
          </el-button>
        </div>
        <div class="message-content">
          {{ msg.content }}
          <div v-if="msg.quoteContent" class="message-quote">
            <div class="quote-label">引用内容：</div>
            <div class="quote-content">{{ msg.quoteContent }}</div>
          </div>
        </div>
        <div class="message-actions">
          <!-- 点赞/收藏：查看详情/忽略 -->
          <template v-if="msg.actionType === 'like' || msg.actionType === 'collect'">
            <el-button size="mini" type="text" @click="viewDetail(msg)">查看详情</el-button>
          </template>
          
          <!-- 关注：回关/忽略 -->
          <template v-if="msg.actionType === 'follow'">
            <el-button size="mini" type="text" @click="followBack(msg)">回关</el-button>
          </template>
          
          <!-- 评论：回复/查看/删除/忽略 -->
          <template v-if="msg.actionType === 'comment' || msg.actionType === 'reply'">
            <el-button size="mini" type="text" @click="replyMsg(msg, index)">回复</el-button>
            <el-button size="mini" type="text" @click="viewDetail(msg)">
              {{ msg.actionType === 'comment' ? '查看' : '查看对话' }}
            </el-button>
            <el-button v-if="msg.actionType === 'comment'" size="mini" type="text" @click="deleteMsg(index)">删除</el-button>
          </template>
          
          <!-- 审核通知：前往查看/忽略 -->
          <template v-if="msg.actionType === 'review'">
            <el-button size="mini" type="text" @click="viewReview(msg)">前往查看</el-button>
          </template>
          
          <!-- 任务消息：前往处理/忽略 -->
          <template v-if="msg.actionType === 'task'">
            <el-button size="mini" type="text" @click="handleTask(msg)">前往处理</el-button>
          </template>
          
          <!-- 忽略按钮：所有类型都有 -->
          <el-button size="mini" type="text" @click="ignoreMsg(index)">忽略</el-button>
        </div>
      </el-card>
      
      <div v-if="filteredMessages.length === 0" class="empty-message">
        <el-empty description="暂无相关消息" />
      </div>
    </div>
  </el-card>
</template>

<script setup>
import { ref, computed } from 'vue';
import { ElMessage, ElIcon } from 'element-plus';
// 修正：使用 Element Plus Icons 全量导入（解决命名差异问题），并按需解构
// 注意：如果是 Element Plus 2.0+，推荐使用这种全量导出的方式
import * as ElementPlusIconsVue from '@element-plus/icons-vue';

// 注册所有图标（可选：也可以只注册需要的图标，减少体积）
// 这里直接在模板中使用 component :is 绑定，无需手动注册
// 如果需要手动注册，可取消下面的注释：
// for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
//   defineComponent(key, component);
// }

// 消息类型/模拟数据
const messageType = ref('all');
const messageList = ref([
  {
    id: 1,
    type: 'system', // 系统消息
    actionType: 'review',
    title: '审核通知',
    content: '您发布的《AI绘画实战》已通过审核',
    time: '2025-12-10 09:20',
    isRead: false,
    targetId: 'course_123'
  },
  {
    id: 2,
    type: 'interact', // 互动消息
    actionType: 'like',
    title: '点赞通知',
    content: '用户张三点赞了您的作品《AIGC基础课程》',
    time: '2025-12-09 16:45',
    isRead: false,
    targetId: 'work_456'
  },
  {
    id: 3,
    type: 'interact', // 互动消息
    actionType: 'comment',
    title: '评论通知',
    content: '用户李四评论了您的课程《AIGC进阶课程》',
    quoteContent: '老师，请问这个模型需要什么配置才能运行？',
    time: '2025-12-08 14:30',
    isRead: true,
    targetId: 'course_789',
    commentId: 'cmt_101'
  },
  {
    id: 4,
    type: 'interact', // 互动消息
    actionType: 'follow',
    title: '关注通知',
    content: '用户王五关注了您',
    time: '2025-12-07 10:15',
    isRead: false,
    userId: 'user_202'
  },
  {
    id: 5,
    type: 'interact', // 互动消息
    actionType: 'reply',
    title: '回复通知',
    content: '用户赵六回复了您的评论',
    quoteContent: '感谢解答，我明白了！',
    time: '2025-12-06 11:20',
    isRead: true,
    targetId: 'work_303',
    commentId: 'cmt_404'
  },
  {
    id: 6,
    type: 'system', // 系统消息
    actionType: 'review',
    title: '审核通知',
    content: '您发布的《LoRA训练指南》未通过审核',
    quoteContent: '原因：包含未经授权的素材',
    time: '2025-12-05 15:40',
    isRead: false,
    targetId: 'note_505'
  },
  {
    id: 7,
    type: 'interact', // 互动消息
    actionType: 'collect',
    title: '收藏通知',
    content: '用户孙七收藏了您的工作流《人像修图流程》',
    time: '2025-12-04 09:10',
    isRead: true,
    targetId: 'workflow_606'
  },
  {
    id: 8,
    type: 'task', // 任务消息
    actionType: 'task',
    title: '任务提醒',
    content: '您有一个未完成的任务：更新课程《AIGC实战》的课件',
    time: '2025-12-03 14:00',
    isRead: false,
    targetId: 'task_707'
  }
]);

// 根据消息类型过滤消息
const filteredMessages = computed(() => {
  if (messageType.value === 'all') return messageList.value;
  if (messageType.value === 'unread') return messageList.value.filter(msg => !msg.isRead);
  return messageList.value.filter(msg => msg.type === messageType.value);
});

// 修正：返回图标名称字符串（对应 ElementPlusIconsVue 中的键名，解决命名差异）
// 关键：使用 Element Plus Icons 中**实际存在的图标名称**（以下名称为全版本兼容）
const getMsgIconName = (msg) => {
  // 图标名称映射（优先使用 Element Plus 全版本兼容的图标名）
  const actionIconMap = {
    like: 'ThumbUp', // 点赞（正确名称：ThumbUp，不是 ThumbsUp）
    collect: 'Star', // 收藏
    follow: 'User', // 关注
    comment: 'Message', // 评论
    reply: 'Message', // 回复
    review: msg.content.includes('未通过') ? 'CircleClose' : 'CircleCheck', // 审核
    task: 'List' // 任务（用 List 替代 Task）
  };

  const typeIconMap = {
    system: 'Bell', // 系统消息
    task: 'List', // 任务消息
    interact: 'ChatDotRound' // 互动消息
  };

  // 获取图标名称，默认返回 Bell
  const iconName = actionIconMap[msg.actionType] || typeIconMap[msg.type] || 'Bell';
  // 返回 ElementPlusIconsVue 中的图标组件（或直接返回名称，template 中 component :is 会自动匹配）
  return ElementPlusIconsVue[iconName];
};

// 标为已读
const markRead = (index) => {
  messageList.value[index].isRead = true;
  ElMessage.success('已标为已读');
};

// 全部已读
const markAllRead = () => {
  messageList.value.forEach(msg => msg.isRead = true);
  ElMessage.success('所有消息已标为已读');
};

// 忽略消息（仅标为已读，不删除）
const ignoreMsg = (index) => {
  messageList.value[index].isRead = true;
  ElMessage.success('已忽略该消息');
};

// 删除消息（仅评论支持删除）
const deleteMsg = (index) => {
  messageList.value.splice(index, 1);
  ElMessage.success('已删除该评论消息');
};

// 回复消息
const replyMsg = (msg, index) => {
  ElMessage.info(`回复功能：${msg.actionType === 'comment' ? '回复评论' : '回复对话'}`);
  if (!msg.isRead) {
    markRead(index);
  }
};

// 查看详情
const viewDetail = (msg) => {
  const detailText = {
    like: '点赞',
    collect: '收藏',
    comment: '评论',
    reply: '回复'
  }[msg.actionType] || '内容';
  ElMessage.info(`查看${detailText}详情: ${msg.targetId}`);
};

// 回关操作
const followBack = (msg) => {
  ElMessage.success(`已回关用户: ${msg.userId}`);
  const index = messageList.value.findIndex(m => m.id === msg.id);
  if (index !== -1) {
    markRead(index);
  }
};

// 查看审核结果
const viewReview = (msg) => {
  ElMessage.info(`查看审核结果: ${msg.targetId}`);
};

// 处理任务消息
const handleTask = (msg) => {
  ElMessage.info(`前往处理任务: ${msg.targetId}`);
  const index = messageList.value.findIndex(m => m.id === msg.id);
  if (index !== -1) {
    markRead(index);
  }
};
</script>

<style scoped>
.section-card {
  margin-bottom: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}
.section-controls {
  display: flex;
  gap: 10px;
  align-items: center;
}
.message-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.message-item {
  transition: all 0.3s ease;
}
.message-item.unread {
  border-left: 4px solid #409eff;
}
.message-header {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 10px;
}
.message-avatar {
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.message-title {
  flex: 1;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.message-title h5 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
}
.message-time {
  font-size: 12px;
  color: #999;
}
.message-content {
  font-size: 14px;
  color: #666;
  line-height: 1.5;
  margin-bottom: 10px;
}
.message-quote {
  margin-top: 8px;
  padding: 8px 12px;
  background-color: #f5f7fa;
  border-radius: 4px;
  font-size: 13px;
}
.quote-label {
  color: #909399;
  margin-bottom: 4px;
  font-weight: 500;
}
.quote-content {
  color: #606266;
  word-break: break-all;
}
.message-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}
.empty-message {
  padding: 40px 0;
  text-align: center;
}
</style>