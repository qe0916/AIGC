<template>
  <div class="chat-container">
    <!-- 左侧对话列表 -->
    <div class="chat-sidebar">
      <div class="sidebar-section">
        <button class="btn btn-primary w-full mb-4" @click="createNewChat">
          新建对话
        </button>
        
        <div class="search-container mb-4">
          <input
            type="text"
            class="input"
            placeholder="搜索对话..."
            v-model="searchQuery"
          />
        </div>
        
        <div class="history-section">
          <div class="sidebar-title">
            我的收藏
          </div>
          <ul class="history-list">
            <li
              v-for="chat in favoriteChats"
              :key="chat.id"
              class="history-item"
              :class="{ active: activeChat === chat.id }"
              @click="selectChat(chat.id)"
            >
              <div class="chat-title">{{ chat.title }}</div>
              <div class="chat-time">{{ formatTime(chat.updatedAt) }}</div>
            </li>
          </ul>
        </div>
        
        <div class="history-section">
          <div
            class="history-section-title"
            @click="toggleHistory('today')"
          >
            今日
            <svg class="icon-sm" :class="{ 'rotate-180': !historyExpanded.today }" 
                 viewBox="0 0 24 24" fill="none" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                    d="M19 9l-7 7-7-7"/>
            </svg>
          </div>
          <ul v-show="historyExpanded.today" class="history-list">
            <li
              v-for="chat in todayChats"
              :key="chat.id"
              class="history-item"
              :class="{ active: activeChat === chat.id }"
              @click="selectChat(chat.id)"
              @mouseenter="showMore = chat.id"
              @mouseleave="showMore = null"
            >
              <div class="chat-title">{{ chat.title }}</div>
              <div class="chat-time">{{ formatTime(chat.updatedAt) }}</div>
              <div v-if="showMore === chat.id" class="chat-actions">
                <button class="btn-icon" @click.stop="toggleFavorite(chat.id)">
                  <svg class="icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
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
    <div class="chat-main">
      <!-- 模型选择 -->
      <div class="chat-header">
        <div class="model-selector">
          <button
            v-for="model in models"
            :key="model.id"
            class="model-tab"
            :class="{ active: selectedModel === model.id }"
            @click="selectedModel = model.id"
          >
            {{ model.name }}
          </button>
        </div>
        
        <div class="file-upload">
          <button class="btn btn-secondary btn-icon">
            <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                    d="M12 6v6m0 0v6m0-6h6m-6 0H6"/>
            </svg>
          </button>
        </div>
      </div>
      
      <!-- 消息列表 -->
      <div class="chat-messages">
        <div
          v-for="message in messages"
          :key="message.id"
          class="message"
          :class="message.type === 'user' ? 'message-user' : 'message-other'"
        >
          <div class="message-bubble">
            {{ message.content }}
          </div>
          <div class="message-time">{{ formatTime(message.timestamp) }}</div>
          <div v-if="message.type === 'ai'" class="message-actions">
            <button class="btn-icon" @click="copyMessage(message.content)">
              <svg class="icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                      d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z"/>
              </svg>
            </button>
            <button class="btn-icon" @click="regenerateMessage(message.id)">
              <svg class="icon-sm" viewBox="0 0 24 24" fill="none" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                      d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"/>
              </svg>
            </button>
          </div>
        </div>
      </div>
      
      <!-- 输入区域 -->
      <div class="chat-input-area">
        <div class="input-container">
          <textarea
            class="input"
            v-model="inputMessage"
            placeholder="输入您的问题..."
            rows="3"
            @keydown.enter.prevent="sendMessage"
          />
          <button class="btn btn-primary" @click="sendMessage">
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
      // 创建新对话逻辑
      console.log('创建新对话')
    },
    selectChat(chatId) {
      this.activeChat = chatId
      // 加载对话消息逻辑
      console.log('选择对话:', chatId)
    },
    toggleFavorite(chatId) {
      // 收藏/取消收藏逻辑
      console.log('切换收藏:', chatId)
    },
    toggleHistory(period) {
      this.historyExpanded[period] = !this.historyExpanded[period]
    },
    sendMessage() {
      if (!this.inputMessage.trim()) return
      
      // 发送消息逻辑
      const message = {
        id: Date.now(),
        type: 'user',
        content: this.inputMessage,
        timestamp: new Date()
      }
      this.messages.push(message)
      this.inputMessage = ''
      
      // 模拟AI回复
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
      // 显示复制成功提示
      console.log('复制成功')
    },
    regenerateMessage(messageId) {
      // 重新生成逻辑
      console.log('重新生成消息:', messageId)
    },
    formatTime(date) {
      // 格式化时间显示
      return new Date(date).toLocaleTimeString('zh-CN', {
        hour: '2-digit',
        minute: '2-digit'
      })
    }
  },
  mounted() {
    // 初始化数据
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
/* 样式在ai-tools.css中定义 */
</style>