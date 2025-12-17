<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>消息中心</span>
        <div class="section-controls">
          <el-select v-model="messageType" size="small" placeholder="消息类型" @change="handleTypeChange">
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
        v-for="(msg, index) in messageList"
        :key="msg.id"
        class="message-item"
        :class="{ 'unread': !msg.isRead }"
      >
        <div class="message-header">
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
          <template v-if="msg.actionType === 'like' || msg.actionType === 'collect'">
            <el-button size="mini" type="text" @click="viewDetail(msg)">查看详情</el-button>
          </template>

          <template v-if="msg.actionType === 'follow'">
            <el-button size="mini" type="text" @click="followBack(msg)">回关</el-button>
          </template>

          <template v-if="msg.actionType === 'comment' || msg.actionType === 'reply'">
            <el-button size="mini" type="text" @click="replyMsg(msg, index)">回复</el-button>
            <el-button size="mini" type="text" @click="viewDetail(msg)">
              {{ msg.actionType === 'comment' ? '查看' : '查看对话' }}
            </el-button>
            <el-button v-if="msg.actionType === 'comment'" size="mini" type="text" @click="deleteMsg(index)">删除</el-button>
          </template>

          <template v-if="msg.actionType === 'review'">
            <el-button size="mini" type="text" @click="viewReview(msg)">前往查看</el-button>
          </template>

          <template v-if="msg.actionType === 'task'">
            <el-button size="mini" type="text" @click="handleTask(msg)">前往处理</el-button>
          </template>

          <el-button size="mini" type="text" @click="ignoreMsg(index)">忽略</el-button>
        </div>
      </el-card>

      <div v-if="messageList.length === 0 && !loading" class="empty-message">
        <el-empty description="暂无相关消息" />
      </div>
    </div>

    <!-- 分页组件 -->
    <div class="pagination" style="margin-top: 20px; text-align: right;">
      <el-pagination
        v-model:current-page="page"
        v-model:page-size="pageSize"
        :total="total"
        :page-sizes="[5, 10, 20]"
        @current-change="handlePageChange"
        @size-change="handleSizeChange"
        layout="total, sizes, prev, pager, next, jumper"
      />
    </div>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { ElMessage, ElIcon } from 'element-plus';
import * as ElementPlusIconsVue from '@element-plus/icons-vue';
import messageApi from '@/api/teacher/message';

// 假设从全局状态获取教师ID，实际项目中替换为真实获取方式（如pinia/vuex）
const teacherId = ref(1);
const messageType = ref('all');
const messageList = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(10);
const loading = ref(false);

// 加载消息列表
const loadMessages = async () => {
  try {
    loading.value = true;
    
    console.log('请求参数：', {
      teacherId: teacherId.value,
      type: messageType.value,
      page: page.value,
      size: pageSize.value
    });
    
    // 调用API获取消息数据
    const response = await messageApi.getMessageList(
      teacherId.value,
      messageType.value,
      page.value,
      pageSize.value
    );
    
    console.log('API响应数据：', response);
    
    // 【关键修改】根据后端返回的PageVO格式处理数据
    // 后端返回结构: { list: [...], total: 2 }
    if (response && response.list && Array.isArray(response.list)) {
      messageList.value = response.list;
      total.value = response.total || response.list.length;
      console.log('成功设置消息列表，数量：', messageList.value.length, '总数：', total.value);
    } else if (Array.isArray(response)) {
      // 如果后端直接返回数组（兼容模式）
      messageList.value = response;
      total.value = response.length;
      console.log('直接使用数组数据，数量：', response.length);
    } else {
      console.warn('未知的数据格式：', response);
      messageList.value = [];
      total.value = 0;
    }
  } catch (error) {
    ElMessage.error('获取消息失败：' + error.message);
    console.error('获取消息失败详情：', error);
  } finally {
    loading.value = false;
  }
};

// 初始化加载
onMounted(() => {
  console.log('MessageCenter组件挂载，开始加载消息...');
  loadMessages();
});

// 类型改变时重置页码并重新加载
const handleTypeChange = () => {
  console.log('消息类型改变：', messageType.value);
  page.value = 1;
  loadMessages();
};

// 分页改变
const handlePageChange = (newPage) => {
  console.log('页码改变：', newPage);
  page.value = newPage;
  loadMessages();
};

// 页大小改变
const handleSizeChange = (newSize) => {
  console.log('每页大小改变：', newSize);
  pageSize.value = newSize;
  page.value = 1;
  loadMessages();
};

// 获取消息图标
const getMsgIconName = (msg) => {
  const actionIconMap = {
    like: 'ThumbUp',
    collect: 'Star',
    follow: 'User',
    comment: 'Message',
    reply: 'Message',
    review: msg.content?.includes('未通过') ? 'CircleClose' : 'CircleCheck',
    task: 'List'
  };

  const typeIconMap = {
    system: 'Bell',
    task: 'List',
    interact: 'ChatDotRound'
  };

  const iconName = actionIconMap[msg.actionType] || typeIconMap[msg.type] || 'Bell';
  return ElementPlusIconsVue[iconName];
};

// 标为已读
const markRead = async (index) => {
  try {
    const msg = messageList.value[index];
    console.log('标记消息为已读：', msg.id);
    await messageApi.markAsRead(teacherId.value, [msg.id]);
    msg.isRead = true;
    ElMessage.success('已标为已读');
  } catch (error) {
    ElMessage.error('操作失败：' + error.message);
  }
};

// 全部已读
const markAllRead = async () => {
  try {
    console.log('标记所有消息为已读');
    await messageApi.markAllRead(teacherId.value);
    messageList.value.forEach(msg => msg.isRead = true);
    ElMessage.success('所有消息已标为已读');
  } catch (error) {
    ElMessage.error('操作失败：' + error.message);
  }
};

// 忽略消息（标为已读）
const ignoreMsg = async (index) => {
  try {
    const msg = messageList.value[index];
    console.log('忽略消息：', msg.id);
    if (!msg.isRead) {
      await messageApi.markAsRead(teacherId.value, [msg.id]);
      msg.isRead = true;
    }
    ElMessage.success('已忽略该消息');
  } catch (error) {
    ElMessage.error('操作失败：' + error.message);
  }
};

// 删除消息
const deleteMsg = async (index) => {
  try {
    const msg = messageList.value[index];
    console.log('删除消息：', msg.id);
    await messageApi.deleteMessage(teacherId.value, msg.id);
    messageList.value.splice(index, 1);
    total.value--; // 同步更新分页总数
    ElMessage.success('已删除该评论消息');
  } catch (error) {
    ElMessage.error('删除失败：' + error.message);
  }
};

// 回复消息
const replyMsg = (msg, index) => {
  console.log('回复消息：', msg);
  ElMessage.info(`回复功能：${msg.actionType === 'comment' ? '回复评论' : '回复对话'}`);
  if (!msg.isRead) {
    markRead(index);
  }
};

// 查看详情
const viewDetail = (msg) => {
  console.log('查看详情：', msg);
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
  console.log('回关操作：', msg);
  ElMessage.success(`已回关用户: ${msg.userId}`);
  const index = messageList.value.findIndex(m => m.id === msg.id);
  if (index !== -1) {
    markRead(index);
  }
};

// 查看审核结果
const viewReview = (msg) => {
  console.log('查看审核结果：', msg);
  ElMessage.info(`查看审核结果: ${msg.targetId}`);
};

// 处理任务消息
const handleTask = (msg) => {
  console.log('处理任务消息：', msg);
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
  background-color: #f0f2f5;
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
  white-space: pre-wrap;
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