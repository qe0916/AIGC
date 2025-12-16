<!-- src/components/Teacher/MessageCenter.vue -->
<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>消息中心</span>
        <div class="section-controls">
          <el-select v-model="messageType" size="small" placeholder="消息类型">
            <el-option label="全部" value="all" />
            <el-option label="系统通知" value="course" />
            <el-option label="课程提醒" value="course" />
            <el-option label="互动消息" value="interact" />
            <el-option label="未读消息" value="unread" />
          </el-select>
          <el-button size="small" type="primary" @click="markAllRead">全部已读</el-button>
        </div>
      </div>
    </template>

    <div class="message-list">
      <el-card 
        v-for="(msg, index) in messageList" 
        :key="index" 
        class="message-item"
        :class="{ 'unread': !msg.isRead }"
      >
        <div class="message-header">
          <!-- 改用组件形式渲染图标（Vue 3标准写法） -->
          <el-avatar class="message-avatar">
            <component :is="getMsgIcon(msg.type)" />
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
        </div>
        <div class="message-actions">
          <el-button size="mini" type="text" @click="deleteMsg(index)">删除</el-button>
          <el-button v-if="msg.hasReply" size="mini" type="text" @click="replyMsg(index)">回复</el-button>
        </div>
      </el-card>
    </div>
  </el-card>
</template>

<script setup>
import { ref } from 'vue';
import { ElMessage } from 'element-plus';
import { 
  Bell,  VideoCamera, ChatDotRound 
} from '@element-plus/icons-vue';

// 消息类型/模拟数据
const messageType = ref('all');
const messageList = ref([
  {
    type: 'system',
    title: '系统通知',
    content: '您的教师认证已通过，可正常发布课程和资源',
    time: '2025-12-10 09:20',
    isRead: false,
    hasReply: false
  },
  {
    type: 'course',
    title: '课程提醒',
    content: '您的《AIGC基础课程》将于2025-12-20 19:00开课，请提前准备',
    time: '2025-12-08 14:30',
    isRead: true,
    hasReply: false
  },
  {
    type: 'interact',
    title: '互动消息',
    content: '学生小李对您的作品《AI绘画实战》进行了评论：非常实用！',
    time: '2025-12-05 16:45',
    isRead: false,
    hasReply: true
  },
  {
    type: 'system',
    title: '系统通知',
    content: '您的账户已获得100金币奖励，可在商城兑换课程资源',
    time: '2025-12-01 10:15',
    isRead: true,
    hasReply: false
  }
]);

// 修复：返回图标组件本身（而非JSX），适配Vue 3的component动态组件
const getMsgIcon = (type) => {
  switch(type) {
    case 'system': return Bell;
    case 'course': return VideoCamera;
    case 'interact': return ChatDotRound;
    default: return Bell;
  }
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

// 删除消息
const deleteMsg = (index) => {
  messageList.value.splice(index, 1);
  ElMessage.success('已删除该消息');
};

// 回复消息
const replyMsg = (index) => {
  ElMessage.info('回复功能待开发');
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
.message-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}
</style>