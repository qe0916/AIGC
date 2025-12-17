<template>
  <div class="ai-toolbox-chat-container">
    <!-- 左侧对话列表 -->
    <div class="ai-toolbox-chat-sidebar">
      <div class="ai-toolbox-sidebar-section">
        <button class="ai-toolbox-btn ai-toolbox-btn-primary w-full mb-4" @click="createNewChat">
          新建对话
        </button>
        
        <div class="search-container mb-4">
          <input
            type="text"
            class="ai-toolbox-input"
            placeholder="搜索对话..."
            v-model="searchQuery"
          />
        </div>
        
        <div class="ai-toolbox-history-section">
          <div class="ai-toolbox-sidebar-title">
            我的收藏
          </div>
          <ul class="ai-toolbox-history-list">
            <li
              v-for="chat in favoriteChats"
              :key="chat.id"
              class="ai-toolbox-history-item"
              :class="{ active: activeChat === chat.id }"
              @click="selectChat(chat.id)"
            >
              <div class="chat-title">{{ chat.title }}</div>
              <div class="chat-time">{{ formatTime(chat.updatedAt) }}</div>
            </li>
          </ul>
        </div>
        
        <div class="ai-toolbox-history-section">
          <div
            class="ai-toolbox-history-section-title"
            @click="toggleHistory('today')"
          >
            今日
            <svg class="ai-toolbox-icon-sm" :class="{ 'rotate-180': !historyExpanded.today }" 
                 viewBox="0 0 24 24" fill="none" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                    d="M19 9l-7 7-7-7"/>
            </svg>
          </div>
          <ul v-show="historyExpanded.today" class="ai-toolbox-history-list">
            <li
              v-for="chat in todayChats"
              :key="chat.id"
              class="ai-toolbox-history-item"
              :class="{ active: activeChat === chat.id }"
              @click="selectChat(chat.id)"
              @mouseenter="showMore = chat.id"
              @mouseleave="showMore = null"
            >
              <div class="chat-title">{{ chat.title }}</div>
              <div class="chat-time">{{ formatTime(chat.updatedAt) }}</div>
              <div v-if="showMore === chat.id" class="chat-actions">
                <button class="ai-toolbox-btn-icon" @click.stop="toggleFavorite(chat.id)">
                  <svg class="ai-toolbox-icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                          d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/>
                  </svg>
                </button>
              </div>
            </li>
          </ul>
        </div>
        
        <!-- 其他历史时间段类似 -->
      </div>
    </div>
    
    <!-- 右侧聊天区域 -->
    <div class="ai-toolbox-chat-main">
      <!-- 模型选择 -->
      <div class="chat-header">
        <div class="ai-toolbox-model-selector">
          <button
            v-for="model in models"
            :key="model.id"
            class="ai-toolbox-model-tab"
            :class="{ active: selectedModel === model.id }"
            @click="selectedModel = model.id"
          >
            {{ model.name }}
          </button>
        </div>
        
        <div class="file-upload">
          <button class="ai-toolbox-btn ai-toolbox-btn-secondary ai-toolbox-btn-icon">
            <svg class="ai-toolbox-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                    d="M12 6v6m0 0v6m0-6h6m-6 0H6"/>
            </svg>
          </button>
        </div>
      </div>
      
      <!-- 消息列表 -->
      <div class="ai-toolbox-chat-messages">
        <div
          v-for="message in messages"
          :key="message.id"
          class="ai-toolbox-message"
          :class="message.type === 'user' ? 'ai-toolbox-message-user' : 'ai-toolbox-message-other'"
        >
          <div class="ai-toolbox-message-bubble">
            {{ message.content }}
          </div>
          <div class="ai-toolbox-message-time">{{ formatTime(message.timestamp) }}</div>
          <div v-if="message.type === 'ai'" class="ai-toolbox-message-actions">
            <button class="ai-toolbox-btn-icon" @click="copyMessage(message.content)">
              <svg class="ai-toolbox-icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                      d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z"/>
              </svg>
            </button>
            <button class="ai-toolbox-btn-icon" @click="regenerateMessage(message.id)">
              <svg class="ai-toolbox-icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                      d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"/>
              </svg>
            </button>
          </div>
        </div>
      </div>
      
      <!-- 输入区域 -->
      <div class="ai-toolbox-chat-input-area">
        <div class="ai-toolbox-input-container">
          <textarea
            class="ai-toolbox-input"
            v-model="inputMessage"
            placeholder="输入您的问题..."
            rows="3"
            @keydown.enter.prevent="sendMessage"
          />
          <button class="ai-toolbox-btn ai-toolbox-btn-primary" @click="sendMessage">
            发送
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'TextGenerate',
  data() {
    return {
      searchQuery: '',
      activeChat: null,
      showMore: null,
      historyExpanded: {
        today: true,
        week: true,
        month: true,
        older: true
      },
      selectedModel: 'gpt-4',
      inputMessage: '',
      messages: [],
      models: [
        { id: 'gpt-4', name: 'GPT-4' },
        { id: 'gpt-3.5', name: 'GPT-3.5' },
        { id: 'claude-2', name: 'Claude 2' },
        { id: 'bard', name: 'Bard' }
      ],
      favoriteChats: [],
      todayChats: []
    }
  },
  methods: {
    createNewChat() {
      console.log('创建新对话')
    },
    selectChat(chatId) {
      this.activeChat = chatId
      console.log('选择对话:', chatId)
    },
    toggleFavorite(chatId) {
      console.log('切换收藏:', chatId)
    },
    toggleHistory(period) {
      this.historyExpanded[period] = !this.historyExpanded[period]
    },
    sendMessage() {
      if (!this.inputMessage.trim()) return
      
      const message = {
        id: Date.now(),
        type: 'user',
        content: this.inputMessage,
        timestamp: new Date()
      }
      this.messages.push(message)
      this.inputMessage = ''
      
      setTimeout(() => {
        this.messages.push({
          id: Date.now() + 1,
          type: 'ai',
          content: '这是AI的回复内容...',
          timestamp: new Date()
        })
      }, 1000)
    },
    copyMessage(content) {
      navigator.clipboard.writeText(content)
      console.log('复制成功')
    },
    regenerateMessage(messageId) {
      console.log('重新生成消息:', messageId)
    },
    formatTime(date) {
      return new Date(date).toLocaleTimeString('zh-CN', {
        hour: '2-digit',
        minute: '2-digit'
      })
    }
  },
  mounted() {
    this.todayChats = [
      { id: 1, title: '如何学习编程', updatedAt: new Date(), isFavorite: true },
      { id: 2, title: '营销文案创作', updatedAt: new Date(), isFavorite: false }
    ]
    this.favoriteChats = this.todayChats.filter(chat => chat.isFavorite)
    this.selectChat(this.todayChats[0].id)
  }
}
</script>

<style scoped>
/* 基础样式已在外部的CSS文件中定义，这里可以添加一些特定样式 */
.ai-toolbox-model-selector {
  display: flex;
  gap: 0.5rem;
  margin-bottom: 1rem;
}

.ai-toolbox-model-tab {
  padding: 0.5rem 1rem;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-md);
  background: none;
  cursor: pointer;
  font-size: 0.875rem;
  transition: all 0.2s;
}

.ai-toolbox-model-tab.active {
  background-color: var(--primary-color);
  color: white;
  border-color: var(--primary-color);
}

.chat-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1rem 1.5rem;
  border-bottom: 1px solid var(--border-color);
}

.chat-title {
  font-weight: 500;
  color: var(--text-primary);
}

.chat-time {
  font-size: 0.75rem;
  color: var(--text-secondary);
}

.chat-actions {
  display: flex;
  gap: 0.25rem;
}

.ai-toolbox-input-container {
  display: flex;
  gap: 0.75rem;
  align-items: flex-end;
}

.ai-toolbox-input-container textarea {
  resize: none;
  min-height: 3.75rem;
}

.search-container {
  position: relative;
}
</style>