<template>
  <!-- 最外层容器 -->
  <div class="text-generate-view">
    <!-- 导航栏 -->
    <Navbar />
    
    <div class="pt-16">
      <div class="chat-container">
        <!-- 左侧边栏 -->
        <div class="sidebar">
          <!-- 新建对话按钮 -->
          <div class="new-chat-btn" @click="createNewChat">
            <span class="icon">+</span>
            新建对话
          </div>
          
          <!-- 我的收藏 -->
          <div 
            class="sidebar-item" 
            :class="{ active: activeTab === 'favorites' }"
            @click="switchToFavorites"
          >
            <span class="icon">⭐</span>
            我的收藏
          </div>
          
          <!-- 历史对话区域 -->
          <div class="history-section">
            <div class="history-header" @click="toggleHistory">
              <span>历史对话</span>
              <span class="toggle-icon">{{ historyCollapsed ? '▼' : '▲' }}</span>
            </div>
            
            <!-- 搜索框 -->
            <div class="search-box" v-if="!historyCollapsed">
              <input 
                v-model="searchQuery"
                placeholder="搜索对话..."
                class="search-input"
                @input="handleSearch"
              />
              <span v-if="searchQuery" class="clear-search" @click="clearSearch">×</span>
            </div>
            
            <!-- 历史对话列表 -->
            <div class="history-list" v-if="!historyCollapsed">
              <!-- 收藏对话列表 -->
              <div 
                class="time-group" 
                v-if="activeTab === 'favorites' && favoriteChats.length > 0"
              >
                <div class="time-label">收藏的对话</div>
                <div 
                  v-for="chat in favoriteChats"
                  :key="chat.id"
                  class="chat-item"
                  :class="{ active: activeChat?.id === chat.id }"
                  @click="selectChat(chat)"
                  @mouseover="hoveredChat = chat.id"
                  @mouseleave="hoveredChat = null"
                >
                  <span class="chat-title">{{ chat.title }}</span>
                  <div v-if="hoveredChat === chat.id" class="more-btn" @click.stop="toggleMoreMenu(chat.id)">
                    <span class="more-icon">⋯</span>
                    <div class="more-menu" v-if="showMoreMenu === chat.id" @click.stop>
                      <div @click="renameChat(chat)">重命名</div>
                      <div @click="toggleFavorite(chat)">
                        {{ chat.favorite ? '取消收藏' : '收藏' }}
                      </div>
                      <div @click="deleteChat(chat)" class="delete">删除</div>
                    </div>
                  </div>
                </div>
              </div>
              
              <!-- 无收藏提示 -->
              <div class="empty-state" v-if="activeTab === 'favorites' && favoriteChats.length === 0">
                暂无收藏对话
              </div>
              
              <!-- 历史对话列表（按时间分组） -->
              <template v-if="activeTab === 'history'">
                <!-- 今日 -->
                <div class="time-group" v-if="todayChats.length > 0">
                  <div class="time-label">今日</div>
                  <div 
                    v-for="chat in todayChats"
                    :key="chat.id"
                    class="chat-item"
                    :class="{ active: activeChat?.id === chat.id }"
                    @click="selectChat(chat)"
                    @mouseover="hoveredChat = chat.id"
                    @mouseleave="hoveredChat = null"
                  >
                    <span class="chat-title">{{ chat.title }}</span>
                    <div v-if="hoveredChat === chat.id" class="more-btn" @click.stop="toggleMoreMenu(chat.id)">
                      <span class="more-icon">⋯</span>
                      <div class="more-menu" v-if="showMoreMenu === chat.id" @click.stop>
                        <div @click="renameChat(chat)">重命名</div>
                        <div @click="toggleFavorite(chat)">
                          {{ chat.favorite ? '取消收藏' : '收藏' }}
                        </div>
                        <div @click="deleteChat(chat)" class="delete">删除</div>
                      </div>
                    </div>
                  </div>
                </div>
                
                <!-- 本周 -->
                <div class="time-group" v-if="thisWeekChats.length > 0">
                  <div class="time-label">本周</div>
                  <div 
                    v-for="chat in thisWeekChats"
                    :key="chat.id"
                    class="chat-item"
                    :class="{ active: activeChat?.id === chat.id }"
                    @click="selectChat(chat)"
                    @mouseover="hoveredChat = chat.id"
                    @mouseleave="hoveredChat = null"
                  >
                    <span class="chat-title">{{ chat.title }}</span>
                    <div v-if="hoveredChat === chat.id" class="more-btn" @click.stop="toggleMoreMenu(chat.id)">
                      <span class="more-icon">⋯</span>
                    </div>
                  </div>
                </div>
                
                <!-- 本月 -->
                <div class="time-group" v-if="thisMonthChats.length > 0">
                  <div class="time-label">本月</div>
                  <div 
                    v-for="chat in thisMonthChats"
                    :key="chat.id"
                    class="chat-item"
                    :class="{ active: activeChat?.id === chat.id }"
                    @click="selectChat(chat)"
                    @mouseover="hoveredChat = chat.id"
                    @mouseleave="hoveredChat = null"
                  >
                    <span class="chat-title">{{ chat.title }}</span>
                    <div v-if="hoveredChat === chat.id" class="more-btn" @click.stop="toggleMoreMenu(chat.id)">
                      <span class="more-icon">⋯</span>
                    </div>
                  </div>
                </div>
                
                <!-- 更早 -->
                <div class="time-group" v-if="olderChats.length > 0">
                  <div class="time-label">更早</div>
                  <div 
                    v-for="chat in olderChats"
                    :key="chat.id"
                    class="chat-item"
                    :class="{ active: activeChat?.id === chat.id }"
                    @click="selectChat(chat)"
                    @mouseover="hoveredChat = chat.id"
                    @mouseleave="hoveredChat = null"
                  >
                    <span class="chat-title">{{ chat.title }}</span>
                    <div v-if="hoveredChat === chat.id" class="more-btn" @click.stop="toggleMoreMenu(chat.id)">
                      <span class="more-icon">⋯</span>
                    </div>
                  </div>
                </div>
                
                <!-- 无搜索结果提示 -->
                <div class="empty-state" v-if="activeTab === 'history' && filteredChats.length === 0 && searchQuery">
                  未找到相关对话
                </div>
                
                <!-- 无历史对话提示 -->
                <div class="empty-state" v-if="activeTab === 'history' && chats.length === 0">
                  暂无历史对话
                </div>
              </template>
            </div>
          </div>
        </div>
        
        <!-- 右侧主聊天区域 -->
        <div class="main-chat">
          <!-- 模型选择区域 -->
          <div class="model-selector">
            <div class="model-info">
              <span class="model-icon">🤖</span>
              <select v-model="selectedModel" class="model-select">
                <option value="gpt-4">GPT-4</option>
                <option value="gpt-3.5">GPT-3.5</option>
                <option value="claude">Claude</option>
                <option value="gemini">Gemini</option>
              </select>
            </div>
            <span class="version">版本: v1.2</span>
          </div>
          
          <!-- 聊天窗口 -->
          <div class="chat-window" ref="chatWindow">
            <!-- 欢迎信息 - 添加工具提示 -->
            <div v-if="messages.length === 0" class="welcome-message">
              <div class="welcome-icon">✨</div>
              <h2 v-if="!currentToolId">欢迎使用AI助手</h2>
              <h2 v-else>{{ getToolName(currentToolId) }}助手</h2>
              <p v-if="!currentToolId">请选择左侧的对话或新建一个对话开始聊天</p>
              <p v-else>我已准备好为您提供{{ getToolName(currentToolId) }}服务</p>
              <p>您也可以从下面的标签中选择一个预设问题</p>
              
              <!-- 工具跳转提示 -->
              <div v-if="currentToolId && currentToolId !== 'text-generate'" class="tool-highlight">
                <p><span class="tool-name">{{ getToolName(currentToolId) }}</span> 提示语已自动填充到输入框</p>
                <p>请根据需要修改后发送，或直接发送开始对话</p>
              </div>
            </div>
            
            <!-- 消息列表 -->
            <div 
              v-for="(message, index) in messages"
              :key="index"
              class="message"
              :class="message.type"
            >
              <div class="avatar">{{ message.type === 'user' ? '我' : 'AI' }}</div>
              <div class="content">
                <div class="message-text">{{ message.content }}</div>
                <div class="message-time">{{ formatTime(message.timestamp) }}</div>
              </div>
              <div v-if="message.type === 'ai'" class="message-actions">
                <button class="copy-btn" @click="copyMessage(message)">📋</button>
              </div>
            </div>
            
            <!-- 正在生成指示器 -->
            <div v-if="isGenerating" class="message ai">
              <div class="avatar">AI</div>
              <div class="content">
                <div class="typing-indicator">
                  <span></span>
                  <span></span>
                  <span></span>
                </div>
              </div>
            </div>
          </div>

          <!-- 输入区域 -->
          <div class="input-area">
            <!-- 标签选择区域 -->
            <div class="tags-section">
              <div class="tags-header">
                <span>快捷提问</span>
                <span class="tags-toggle" @click="toggleTagsCollapse">
                  {{ tagsCollapsed ? '展开' : '收起' }}
                </span>
              </div>
              
              <div class="tags-content" v-if="!tagsCollapsed">
                <div v-for="(tagGroup, groupIdx) in tags" :key="groupIdx" class="tag-group">
                  <div 
                    class="category-title" 
                    :class="{ 'highlight-category': activeTagCategory === tagGroup.category }"
                  >
                    {{ tagGroup.category }}
                  </div>
                  <div class="sub-tags">
                    <button 
                      v-for="(subTag, tagIdx) in tagGroup.items" 
                      :key="tagIdx"
                      class="sub-tag-btn"
                      :class="{ 'selected-tool': currentToolId === subTag.id }"
                      @click="fillTagPrompt(subTag)"
                      :title="subTag.prompt"
                    >
                      {{ subTag.name }}
                    </button>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 文件上传 -->
            <div class="file-upload">
              <label class="upload-btn">
                📎 上传文件
                <input 
                  type="file" 
                  @change="handleFileUpload" 
                  hidden 
                  accept=".txt,.pdf,.doc,.docx,.jpg,.png"
                />
              </label>
              <div v-if="uploadedFile" class="file-info">
                <span class="file-name">{{ uploadedFile.name }}</span>
                <span class="remove-file" @click="removeFile">×</span>
              </div>
              <div class="file-hint" v-if="!uploadedFile">支持 txt, pdf, doc, jpg, png 格式</div>
            </div>
            
            <!-- 消息输入 -->
            <div class="message-input">
              <textarea 
                ref="messageInput"
                v-model="inputMessage"
                placeholder="输入你的消息..."
                @keydown.enter.exact.prevent="sendMessage"
                @keydown.enter.shift.exact.prevent="inputMessage += '\n'"
                rows="2"
                :disabled="isGenerating"
              ></textarea>
              <button 
                class="send-btn"
                @click="sendMessage"
                :disabled="!inputMessage.trim() || isGenerating"
              >
                {{ isGenerating ? '生成中...' : '发送' }}
              </button>
            </div>
            
            <!-- 操作按钮 -->
            <div class="action-buttons" v-if="messages.length > 0 && !isGenerating">
              <button class="action-btn" @click="copyLastResponse">
                📋 复制文字
              </button>
              <button class="action-btn" @click="regenerateResponse">
                🔄 重新生成
              </button>
              <button class="action-btn" @click="clearChat">
                🗑️ 清空对话
              </button>
            </div>
          </div>
        </div>
        
        <!-- 重命名对话框 -->
        <div v-if="showRenameDialog" class="modal-overlay" @click="closeRenameDialog">
          <div class="modal-content" @click.stop>
            <h3>重命名对话</h3>
            <input 
              type="text" 
              v-model="renameTitle" 
              @keyup.enter="confirmRename"
              placeholder="请输入新标题"
              ref="renameInput"
            />
            <div class="modal-actions">
              <button class="modal-btn cancel" @click="closeRenameDialog">取消</button>
              <button class="modal-btn confirm" @click="confirmRename">确定</button>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 页脚 -->
    <Footer />
  </div>
</template>

<script>
// 导入组件
import Navbar from '@/components/layout/Navbar.vue'
import Footer from '@/components/layout/Footer.vue'

export default {
  name: 'TextGenerateView',
  props: {
    // 接收路由参数
    toolId: {
      type: String,
      default: ''
    }
  },
  components: {
    Navbar,
    Footer
  },
  data() {
    return {
      // 侧边栏状态
      activeTab: 'history',
      historyCollapsed: false,
      searchQuery: '',
      hoveredChat: null,
      showMoreMenu: null,
      
      // 聊天相关
      selectedModel: 'gpt-4',
      inputMessage: '',
      uploadedFile: null,
      activeChat: null,
      isGenerating: false,
      tagsCollapsed: false, // 默认展开标签区域，方便用户看到自动选中的标签
      
      // 对话框状态
      showRenameDialog: false,
      renameTitle: '',
      chatToRename: null,
      
      // 工具相关
      currentToolId: '',
      activeTagCategory: '',
      
      // 演示数据
      chats: [
        { 
          id: 1, 
          title: '如何学习Vue.js', 
          date: new Date(), 
          favorite: true, 
          messages: [
            { type: 'ai', content: '你好！我是你的AI助手，有什么可以帮助你的吗？', timestamp: new Date(Date.now() - 3600000) },
            { type: 'user', content: '你好，我想了解一下Vue.js', timestamp: new Date(Date.now() - 3500000) },
            { type: 'ai', content: 'Vue.js是一个渐进式JavaScript框架，用于构建用户界面。它被设计为可以自底向上逐层应用。Vue的核心库只关注视图层，不仅易于上手，还便于与第三方库或既有项目整合。', timestamp: new Date(Date.now() - 3400000) }
          ] 
        },
        { 
          id: 2, 
          title: '项目需求讨论', 
          date: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000), 
          favorite: false, 
          messages: [
            { type: 'ai', content: '你好！我是你的AI助手，有什么可以帮助你的吗？', timestamp: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000) },
            { type: 'user', content: '我们需要设计一个用户管理系统', timestamp: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000 + 60000) },
            { type: 'ai', content: '用户管理系统通常包括用户注册、登录、权限管理、个人信息维护等功能。您对这个系统有什么具体需求吗？', timestamp: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000 + 120000) }
          ] 
        },
        { 
          id: 3, 
          title: 'API设计建议', 
          date: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000), 
          favorite: true, 
          messages: [
            { type: 'ai', content: '你好！我是你的AI助手，有什么可以帮助你的吗？', timestamp: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000) },
            { type: 'user', content: '我想设计一个RESTful API', timestamp: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000 + 60000) },
            { type: 'ai', content: '设计RESTful API时，建议遵循以下原则：使用合适的HTTP方法、使用名词而非动词、使用复数名词、合理设计资源层级、使用合适的HTTP状态码、提供版本控制等。', timestamp: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000 + 120000) }
          ] 
        },
      ],
      messages: [],
      
      // 标签分类及子标签
      tags: [
        {
          category: "教学辅助",
          items: [
            { 
              id: 'lesson-plan',
              name: "教案编写", 
              prompt: "请告诉我教案的学科、年级、课时主题，我会帮你编写详细教案" 
            },
            { 
              id: 'question-generate',
              name: "智能出题", 
              prompt: "请说明题目类型（选择/填空）、学科、知识点、难度，我会生成题目" 
            },
            { 
              id: 'solution-assistant',
              name: "解题助手", 
              prompt: "请输入题目内容（数学/物理等），我会分析思路并给出答案" 
            },
            { 
              id: 'reading-assistant',
              name: "阅读助手", 
              prompt: "请提供阅读材料，说明分析方向（中心思想/段落结构），我来辅助分析" 
            },
            { 
              id: 'code-generate',
              name: "代码生成", 
              prompt: "请告诉我编程语言、功能需求，我会生成相应的代码" 
            },
            { 
              id: 'ppt-generate',
              name: "PPT生成", 
              prompt: "请告诉我PPT主题、用途（教学/汇报）、页数，我会生成PPT大纲" 
            }
          ]
        },
        {
          category: "媒体文案",
          items: [
            { 
              id: 'xiaohongshu-copy',
              name: "小红书文案", 
              prompt: "请说明内容主题、目标受众、风格（活泼/干货），我会写小红书文案" 
            },
            { 
              id: 'wechat-copy',
              name: "公众号文案", 
              prompt: "请提供文章主题、定位（资讯/科普）、字数，我会创作公众号文案" 
            },
            { 
              id: 'short-video-script',
              name: "短视频脚本", 
              prompt: "请说明视频主题、时长、风格（剧情/口播），我会写短视频脚本" 
            },
            { 
              id: 'short-video-copy',
              name: "短视频文案", 
              prompt: "请提供视频主题、风格，我会生成旁白/字幕文案" 
            },
            { 
              id: 'monologue-script',
              name: "口播脚本", 
              prompt: "请说明口播场景（直播/宣传片）、主题、时长，我会写口播脚本" 
            },
            { 
              id: 'monologue-copy',
              name: "口播文案", 
              prompt: "请提供口播主题、风格，我会创作口播文案" 
            },
            { 
              id: 'viral-title',
              name: "爆款标题", 
              prompt: "请提供内容主题、平台（公众号/短视频），我会生成爆款标题" 
            },
            { 
              id: 'product-copy',
              name: "产品文案", 
              prompt: "请说明产品名称、卖点、人群，我会写产品介绍文案" 
            }
          ]
        },
        {
          category: "美育鉴赏",
          items: [
            { 
              id: 'literature-appreciation',
              name: "文学鉴赏", 
              prompt: "请提供作品名称/作者，我会分析其艺术风格与创作背景" 
            },
            { 
              id: 'painting-appreciation',
              name: "绘画鉴赏", 
              prompt: "请提供作品名称/作者，我会分析其艺术风格与创作背景" 
            },
            { 
              id: 'calligraphy-appreciation',
              name: "书法鉴赏", 
              prompt: "请说明作品书体/作者，我会解析其艺术特点与审美价值" 
            },
            { 
              id: 'sculpture-appreciation',
              name: "雕塑鉴赏", 
              prompt: "请说明作品名称/材质，我会解析其艺术风格与文化内涵" 
            },
            { 
              id: 'music-appreciation',
              name: "音乐鉴赏", 
              prompt: "请提供作品名称/作曲家，我会分析其音乐特点与情感表达" 
            },
            { 
              id: 'film-appreciation',
              name: "影像鉴赏", 
              prompt: "请说明影像作品名称/导演，我会分析其艺术手法与主题" 
            },
            { 
              id: 'graphic-design-appreciation',
              name: "平面设计鉴赏", 
              prompt: "请提供海报/logo，说明主题，我会解析设计元素与视觉效果" 
            },
            { 
              id: 'product-design-appreciation',
              name: "产品设计鉴赏", 
              prompt: "请说明产品类型，我会分析其设计理念与功能美学" 
            },
            { 
              id: 'space-design-appreciation',
              name: "空间设计鉴赏", 
              prompt: "请提供空间设计风格，我会解析其布局与设计特色" 
            },
            { 
              id: 'fashion-design-appreciation',
              name: "服装设计鉴赏", 
              prompt: "请说明服装系列主题，我会分析其设计元素与时尚表达" 
            }
          ]
        }
      ]
    }
  },
  computed: {
    // 按时间分组的历史对话
    filteredChats() {
      return this.chats.filter(chat => 
        chat.title.toLowerCase().includes(this.searchQuery.toLowerCase())
      );
    },
    
    todayChats() {
      const today = new Date().toDateString();
      return this.filteredChats.filter(chat => 
        chat.date.toDateString() === today
      );
    },
    
    thisWeekChats() {
      const oneWeekAgo = new Date(Date.now() - 7 * 24 * 60 * 60 * 1000);
      const today = new Date().toDateString();
      return this.filteredChats.filter(chat => 
        chat.date > oneWeekAgo && 
        chat.date.toDateString() !== today
      );
    },
    
    thisMonthChats() {
      const oneMonthAgo = new Date(Date.now() - 30 * 24 * 60 * 60 * 1000);
      const oneWeekAgo = new Date(Date.now() - 7 * 24 * 60 * 60 * 1000);
      return this.filteredChats.filter(chat => 
        chat.date > oneMonthAgo && 
        chat.date <= oneWeekAgo
      );
    },
    
    olderChats() {
      const oneMonthAgo = new Date(Date.now() - 30 * 24 * 60 * 60 * 1000);
      return this.filteredChats.filter(chat => 
        chat.date <= oneMonthAgo
      );
    },
    
    // 收藏的对话
    favoriteChats() {
      return this.filteredChats.filter(chat => chat.favorite);
    }
  },
  watch: {
    // 监听toolId参数变化
    toolId: {
      immediate: true,
      handler(newToolId) {
        if (newToolId) {
          this.currentToolId = newToolId;
          this.handleToolSelection(newToolId);
        }
      }
    }
  },
  methods: {
    // 侧边栏方法
    createNewChat() {
      const toolName = this.currentToolId ? this.getToolName(this.currentToolId) : 'AI助手';
      const newChat = {
        id: Date.now(),
        title: `${toolName}对话`,
        date: new Date(),
        favorite: false,
        messages: []
      };
      this.chats.unshift(newChat);
      this.selectChat(newChat);
      this.messages = [];
      this.activeTab = 'history';
      this.searchQuery = '';
    },
    
    selectChat(chat) {
      this.activeChat = chat;
      this.messages = [...chat.messages];
      this.activeTab = 'history';
      this.showMoreMenu = null;
      
      // 滚动到底部
      this.$nextTick(() => {
        this.scrollToBottom();
      });
    },
    
    switchToFavorites() {
      this.activeTab = 'favorites';
      this.activeChat = null;
      this.messages = [];
    },
    
    toggleHistory() {
      this.historyCollapsed = !this.historyCollapsed;
    },
    
    toggleTagsCollapse() {
      this.tagsCollapsed = !this.tagsCollapsed;
    },
    
    toggleMoreMenu(chatId) {
      this.showMoreMenu = this.showMoreMenu === chatId ? null : chatId;
    },
    
    renameChat(chat) {
      this.chatToRename = chat;
      this.renameTitle = chat.title;
      this.showRenameDialog = true;
      this.showMoreMenu = null;
      
      this.$nextTick(() => {
        this.$refs.renameInput?.focus();
      });
    },
    
    closeRenameDialog() {
      this.showRenameDialog = false;
      this.chatToRename = null;
      this.renameTitle = '';
    },
    
    confirmRename() {
      if (this.renameTitle && this.renameTitle.trim() && this.chatToRename) {
        this.chatToRename.title = this.renameTitle.trim();
      }
      this.closeRenameDialog();
    },
    
    toggleFavorite(chat) {
      chat.favorite = !chat.favorite;
      this.showMoreMenu = null;
    },
    
    deleteChat(chat) {
      if (confirm('确定要删除这个对话吗？')) {
        const index = this.chats.findIndex(c => c.id === chat.id);
        if (index > -1) {
          this.chats.splice(index, 1);
          if (this.activeChat?.id === chat.id) {
            this.activeChat = null;
            this.messages = [];
          }
        }
      }
      this.showMoreMenu = null;
    },
    
    handleSearch() {
      // 搜索功能已通过计算属性实现
    },
    
    clearSearch() {
      this.searchQuery = '';
    },
    
    // 处理工具选择
    handleToolSelection(toolId) {
      // 查找对应的标签
      for (const tagGroup of this.tags) {
        const foundItem = tagGroup.items.find(item => item.id === toolId);
        if (foundItem) {
          // 设置当前激活的标签分类
          this.activeTagCategory = tagGroup.category;
          
          // 自动填充提示语到输入框
          this.inputMessage = foundItem.prompt;
          
          // 确保标签区域是展开的
          this.tagsCollapsed = false;
          
          // 自动聚焦输入框
          this.$nextTick(() => {
            this.$refs.messageInput?.focus();
            // 可选：自动滚动到对应的标签区域
            this.scrollToTagCategory(tagGroup.category);
          });
          
          // 创建新的对话
          this.createNewChat();
          return;
        }
      }
      
      if (toolId === 'text-generate') {
        // 如果是基础文案生成，显示欢迎信息
        this.inputMessage = '你好！请告诉我你想要生成什么样的文案？';
        this.tagsCollapsed = false;
        this.createNewChat();
      }
    },
    
    // 滚动到对应的标签分类
    scrollToTagCategory(category) {
      this.$nextTick(() => {
        const tagElements = document.querySelectorAll('.category-title');
        for (const element of tagElements) {
          if (element.textContent === category) {
            element.scrollIntoView({ behavior: 'smooth', block: 'center' });
            break;
          }
        }
      });
    },
    
    // 聊天相关方法
    async sendMessage() {
      if (!this.inputMessage.trim() || this.isGenerating) return;
      
      // 如果没有活跃对话，创建一个
      if (!this.activeChat) {
        this.createNewChat();
      }
      
      // 添加用户消息
      const userMessage = {
        type: 'user',
        content: this.inputMessage.trim(),
        timestamp: new Date(),
        toolId: this.currentToolId
      };
      
      this.messages.push(userMessage);
      const userInput = this.inputMessage;
      this.inputMessage = '';
      
      // 保存到当前对话
      if (this.activeChat) {
        this.activeChat.messages = [...this.messages];
        this.activeChat.date = new Date();
      }
      
      // 滚动到底部
      this.$nextTick(() => {
        this.scrollToBottom();
      });
      
      // 生成AI回复
      this.isGenerating = true;
      await this.generateAIResponse(userInput, this.currentToolId);
      this.isGenerating = false;
      
      // 保存更新后的对话
      if (this.activeChat) {
        this.activeChat.messages = [...this.messages];
      }
      
      // 再次滚动到底部
      this.$nextTick(() => {
        this.scrollToBottom();
      });
    },
    
    async generateAIResponse(userInput, toolId) {
      // 模拟AI思考时间
      const thinkingTime = Math.random() * 1000 + 500;
      await new Promise(resolve => setTimeout(resolve, thinkingTime));
      
      let response = "";
      
      // 根据工具ID提供不同的回复
      if (toolId) {
        // 教学辅助类工具
        if (['lesson-plan', 'question-generate', 'solution-assistant', 'reading-assistant', 'ppt-generate'].includes(toolId)) {
          response = "我已经收到您的教学辅助请求。作为一名专业的教学助手，我会根据您的要求提供详细的教学方案、题目解析或教学材料。请告诉我更多的具体要求，以便我更好地为您服务。";
        }
        // 媒体文案类工具
        else if (['xiaohongshu-copy', 'wechat-copy', 'short-video-script', 'short-video-copy', 'monologue-script', 'monologue-copy', 'viral-title', 'product-copy'].includes(toolId)) {
          response = "我已经收到您的文案创作需求。作为一名专业的文案助手，我会根据您的要求创作出吸引人的文案内容。请提供更多关于目标受众、风格偏好和核心信息的要求，我会为您量身定制。";
        }
        // 美育鉴赏类工具
        else if (['literature-appreciation', 'painting-appreciation', 'calligraphy-appreciation', 'sculpture-appreciation', 'music-appreciation', 'film-appreciation', 'graphic-design-appreciation', 'product-design-appreciation', 'space-design-appreciation', 'fashion-design-appreciation'].includes(toolId)) {
          response = "我已经收到您的艺术鉴赏需求。作为一名专业的艺术鉴赏助手，我会根据您的要求提供深入的艺术分析和审美解读。请提供更多关于作品背景、分析重点和审美标准的信息，我会为您提供专业的鉴赏服务。";
        }
        // 代码生成
        else if (toolId === 'code-generate') {
          response = "我已经收到您的代码生成需求。作为一名专业的编程助手，我会根据您的要求生成高质量的代码。请告诉我具体的编程语言、功能需求和代码规范，我会为您编写相应的代码。";
        }
        // 其他工具
        else {
          response = "我已经收到您的请求。作为一名专业的AI助手，我会根据您的要求提供帮助。请告诉我更多具体信息，以便我更好地为您服务。";
        }
      } else {
        // 通用回复
        response = "你好！我是你的AI助手，有什么可以帮助你的吗？";
      }
      
      const aiMessage = {
        type: 'ai',
        content: response,
        timestamp: new Date(),
        toolId: toolId
      };
      this.messages.push(aiMessage);
    },
    
    copyLastResponse() {
      const lastAIResponse = [...this.messages].reverse().find(msg => msg.type === 'ai');
      if (lastAIResponse) {
        this.copyToClipboard(lastAIResponse.content);
      } else {
        alert('暂无AI回复可以复制');
      }
    },
    
    copyMessage(message) {
      this.copyToClipboard(message.content);
    },
    
    copyToClipboard(text) {
      navigator.clipboard.writeText(text)
        .then(() => {
          const originalBtn = event?.target;
          if (originalBtn) {
            originalBtn.textContent = '✅';
            setTimeout(() => {
              originalBtn.textContent = '📋';
            }, 1000);
          } else {
            alert('已复制到剪贴板！');
          }
        })
        .catch(err => {
          console.error('复制失败:', err);
          alert('复制失败，请手动选择文本复制');
        });
    },
    
    regenerateResponse() {
      if (this.messages.length > 0 && !this.isGenerating) {
        // 移除最后一条AI回复
        const lastMessage = this.messages[this.messages.length - 1];
        if (lastMessage.type === 'ai') {
          this.messages.pop();
          // 重新生成回复
          const userMessage = this.messages[this.messages.length - 1];
          if (userMessage.type === 'user') {
            this.generateAIResponse(userMessage.content, userMessage.toolId);
          }
        }
      }
    },
    
    clearChat() {
      if (confirm('确定要清空当前对话吗？')) {
        this.messages = [];
        if (this.activeChat) {
          this.activeChat.messages = [];
        }
      }
    },
    
    handleFileUpload(event) {
      const file = event.target.files[0];
      if (file) {
        // 检查文件大小（限制为10MB）
        if (file.size > 10 * 1024 * 1024) {
          alert('文件大小不能超过10MB');
          return;
        }
        
        this.uploadedFile = file;
        console.log('上传文件:', file.name);
        
        // 添加一个系统消息
        const fileMessage = {
          type: 'system',
          content: `已上传文件: ${file.name} (${(file.size / 1024).toFixed(2)} KB)`,
          timestamp: new Date()
        };
        this.messages.push(fileMessage);
        
        // 保存到当前对话
        if (this.activeChat) {
          this.activeChat.messages = [...this.messages];
        }
        
        // 滚动到底部
        this.$nextTick(() => {
          this.scrollToBottom();
        });
      }
    },
    
    removeFile() {
      this.uploadedFile = null;
    },
    
    scrollToBottom() {
      const chatWindow = this.$refs.chatWindow;
      if (chatWindow) {
        chatWindow.scrollTop = chatWindow.scrollHeight;
      }
    },

    // 点击标签填充提示文案
    fillTagPrompt(subTag) {
      this.currentToolId = subTag.id;
      this.inputMessage = subTag.prompt;
      // 查找对应的标签分类
      for (const tagGroup of this.tags) {
        if (tagGroup.items.find(item => item.id === subTag.id)) {
          this.activeTagCategory = tagGroup.category;
          break;
        }
      }
      // 自动聚焦输入框
      this.$nextTick(() => {
        this.$refs.messageInput?.focus();
      });
    },
    
    // 根据工具ID获取工具名称
    getToolName(toolId) {
      for (const tagGroup of this.tags) {
        const foundItem = tagGroup.items.find(item => item.id === toolId);
        if (foundItem) {
          return foundItem.name;
        }
      }
      return 'AI助手';
    },
    
    formatTime(date) {
      if (!date) return '';
      const d = new Date(date);
      return `${d.getHours().toString().padStart(2, '0')}:${d.getMinutes().toString().padStart(2, '0')}`;
    }
  },
  mounted() {
    // 如果有toolId参数，处理工具选择
    if (this.toolId) {
      this.handleToolSelection(this.toolId);
    } else {
      // 默认选中第一个对话
      if (this.chats.length > 0) {
        this.selectChat(this.chats[0]);
      }
    }
    
    // 点击其他地方关闭更多菜单
    document.addEventListener('click', () => {
      this.showMoreMenu = null;
    });
  },
  beforeDestroy() {
    // 清理事件监听器
    document.removeEventListener('click', () => {
      this.showMoreMenu = null;
    });
  }
}
</script>

<style scoped>
/* 外层容器样式，与ImageGenerateView保持一致 */
.text-generate-view {
  min-height: 100vh;
  background-color: #f9fafb;
}

/* 聊天容器调整 */
.chat-container {
  display: flex;
  height: calc(100vh - 80px); /* 减去导航栏和页脚的高度 */
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  margin: 0;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
}

/* 侧边栏样式 */
.sidebar {
  width: 280px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  padding: 20px;
  border-right: 1px solid rgba(255, 255, 255, 0.2);
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  flex-shrink: 0;
}

.new-chat-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 12px 20px;
  border-radius: 12px;
  cursor: pointer;
  margin-bottom: 20px;
  display: flex;
  align-items: center;
  gap: 10px;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  font-weight: 600;
  border: none;
}

.new-chat-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
}

.sidebar-item {
  padding: 12px 16px;
  border-radius: 8px;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 8px;
  transition: all 0.3s ease;
}

.sidebar-item:hover,
.sidebar-item.active {
  background: rgba(102, 126, 234, 0.1);
  color: #667eea;
}

.history-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 0;
  cursor: pointer;
  border-bottom: 1px solid #eee;
  margin-top: 10px;
}

.toggle-icon {
  font-size: 12px;
  transition: transform 0.3s;
}

.search-box {
  margin: 16px 0;
  position: relative;
}

.search-input {
  width: 100%;
  padding: 8px 12px;
  padding-right: 30px;
  border: 1px solid #ddd;
  border-radius: 6px;
  outline: none;
  transition: border-color 0.3s;
  font-size: 14px;
}

.search-input:focus {
  border-color: #667eea;
}

.clear-search {
  position: absolute;
  right: 10px;
  top: 50%;
  transform: translateY(-50%);
  cursor: pointer;
  font-size: 18px;
  color: #999;
}

.clear-search:hover {
  color: #666;
}

.time-group {
  margin: 20px 0;
}

.time-label {
  font-size: 12px;
  color: #666;
  margin-bottom: 8px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.chat-item {
  padding: 10px 12px;
  border-radius: 8px;
  cursor: pointer;
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
  transition: all 0.3s ease;
  position: relative;
}

.chat-item:hover,
.chat-item.active {
  background: rgba(102, 126, 234, 0.1);
}

.chat-title {
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  font-size: 14px;
}

.more-btn {
  position: relative;
  padding: 4px 8px;
  border-radius: 4px;
}

.more-btn:hover {
  background: rgba(0, 0, 0, 0.05);
}

.more-icon {
  font-size: 20px;
  color: #666;
  line-height: 0.8;
}

.more-menu {
  position: absolute;
  right: 0;
  top: 100%;
  background: white;
  border: 1px solid #ddd;
  border-radius: 6px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  z-index: 100;
  min-width: 120px;
}

.more-menu div {
  padding: 8px 16px;
  cursor: pointer;
  transition: background 0.3s;
  font-size: 14px;
}

.more-menu div:hover {
  background: #f5f5f5;
}

.more-menu .delete {
  color: #ff4757;
}

.empty-state {
  text-align: center;
  padding: 30px 20px;
  color: #999;
  font-size: 14px;
}

/* 主聊天区域 */
.main-chat {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  border-radius: 0 20px 20px 0;
  overflow: hidden;
  min-width: 0; /* 防止flex内容溢出 */
}

.model-selector {
  padding: 12px 24px;
  border-bottom: 1px solid rgba(0,0,0,0.1);
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: white;
  flex-shrink: 0;
  height: 60px;
  box-sizing: border-box;
}

.model-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.model-icon {
  font-size: 20px;
}

.model-select {
  padding: 8px 16px;
  padding-right: 30px;
  border: 1px solid #ddd;
  border-radius: 8px;
  background: white;
  font-size: 14px;
  cursor: pointer;
  outline: none;
  appearance: none;
  background-image: url("data:image/svg+xml;charset=UTF-8,%3csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24' fill='none' stroke='currentColor' stroke-width='2' stroke-linecap='round' stroke-linejoin='round'%3e%3cpolyline points='6 9 12 15 18 9'%3e%3c/polyline%3e%3c/svg%3e");
  background-repeat: no-repeat;
  background-position: right 8px center;
  background-size: 16px;
}

.model-select:focus {
  border-color: #667eea;
}

.version {
  font-size: 14px;
  color: #666;
}

/* 扩大聊天窗口区域 */
.chat-window {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
  background: #f8f9fa;
  min-height: 0; /* 重要：允许flex项目缩小 */
}

.welcome-message {
  text-align: center;
  padding: 60px 20px;
  color: #666;
  height: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

.welcome-icon {
  font-size: 60px;
  margin-bottom: 20px;
}

.welcome-message h2 {
  margin-bottom: 10px;
  color: #333;
  font-size: 24px;
}

.welcome-message p {
  margin-bottom: 5px;
  line-height: 1.5;
  color: #777;
}

/* 工具跳转提示 */
.welcome-message .tool-highlight {
  margin-top: 15px;
  padding: 10px 15px;
  background: rgba(102, 126, 234, 0.1);
  border-radius: 8px;
  border-left: 4px solid #667eea;
  max-width: 400px;
  text-align: left;
}

.welcome-message .tool-highlight p {
  margin: 5px 0;
  color: #555;
  font-size: 14px;
}

.welcome-message .tool-highlight .tool-name {
  font-weight: bold;
  color: #667eea;
}

.message {
  display: flex;
  gap: 16px;
  margin-bottom: 20px;
  animation: fadeIn 0.5s ease;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.message.user {
  flex-direction: row-reverse;
}

.message.system {
  justify-content: center;
}

.message.system .content {
  background: rgba(102, 126, 234, 0.1);
  color: #666;
  font-size: 13px;
  padding: 8px 16px;
  border-radius: 12px;
}

.avatar {
  width: 40px;
  height: 40px;
  min-width: 40px;
  border-radius: 50%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  font-size: 14px;
  flex-shrink: 0;
}

.message.user .avatar {
  background: linear-gradient(135deg, #4CAF50 0%, #2E7D32 100%);
}

.message.system .avatar {
  background: linear-gradient(135deg, #ff9800 0%, #f57c00 100%);
}

.content {
  flex: 1;
  padding: 14px 18px;
  border-radius: 18px;
  background: #f0f2f5;
  max-width: 75%;
  line-height: 1.5;
  position: relative;
  word-break: break-word;
  overflow-wrap: break-word;
}

.message.user .content {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.message-text {
  margin-bottom: 6px;
  font-size: 15px;
}

.message-time {
  font-size: 12px;
  color: #999;
  text-align: right;
}

.message.user .message-time {
  color: rgba(255, 255, 255, 0.8);
}

.message-actions {
  display: flex;
  align-items: flex-start;
  padding-top: 5px;
}

.copy-btn {
  background: transparent;
  border: none;
  cursor: pointer;
  font-size: 16px;
  padding: 4px;
  border-radius: 4px;
  transition: background 0.3s;
  flex-shrink: 0;
}

.copy-btn:hover {
  background: rgba(0, 0, 0, 0.05);
}

.typing-indicator {
  display: flex;
  align-items: center;
  height: 30px;
}

.typing-indicator span {
  height: 8px;
  width: 8px;
  background: #999;
  border-radius: 50%;
  display: inline-block;
  margin-right: 5px;
  animation: typing 1.4s infinite ease-in-out;
}

.typing-indicator span:nth-child(1) {
  animation-delay: -0.32s;
}

.typing-indicator span:nth-child(2) {
  animation-delay: -0.16s;
}

@keyframes typing {
  0%, 80%, 100% {
    transform: scale(0.8);
    opacity: 0.5;
  }
  40% {
    transform: scale(1);
    opacity: 1;
  }
}

/* 缩小输入区域 */
.input-area {
  padding: 15px 20px;
  border-top: 1px solid rgba(0,0,0,0.1);
  background: white;
  flex-shrink: 0;
  min-height: fit-content;
}

/* 标签选择区域 */
.tags-section {
  margin-bottom: 12px;
  border-bottom: 1px solid #eee;
  padding-bottom: 12px;
}

.tags-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  font-size: 14px;
  font-weight: 600;
  color: #333;
}

.tags-toggle {
  color: #667eea;
  cursor: pointer;
  font-size: 13px;
  font-weight: normal;
}

.tags-toggle:hover {
  text-decoration: underline;
}

.tags-content {
  max-height: 150px;
  overflow-y: auto;
  transition: max-height 0.3s ease;
}

.tag-group {
  margin-bottom: 12px;
}

.category-title {
  font-size: 14px;
  font-weight: 600;
  color: #667eea;
  margin-bottom: 6px;
  padding-bottom: 4px;
  border-bottom: 1px dashed #e0e0e0;
  transition: all 0.3s ease;
}

/* 高亮标签分类 */
.highlight-category {
  color: #667eea !important;
  font-weight: bold !important;
  animation: highlight-pulse 2s ease-in-out;
  position: relative;
}

.highlight-category::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 100%;
  height: 2px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 1px;
}

@keyframes highlight-pulse {
  0%, 100% {
    opacity: 1;
  }
  50% {
    opacity: 0.7;
  }
}

.sub-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.sub-tag-btn {
  padding: 5px 10px;
  background: white;
  border: 1px solid #ddd;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 12px;
  white-space: nowrap;
  line-height: 1.2;
}

.sub-tag-btn:hover {
  background: rgba(102, 126, 234, 0.1);
  border-color: #667eea;
  color: #667eea;
  transform: translateY(-1px);
}

/* 选中的子标签样式 */
.sub-tag-btn.selected-tool {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%) !important;
  color: white !important;
  border-color: #667eea !important;
  box-shadow: 0 2px 8px rgba(102, 126, 234, 0.3);
}

.file-upload {
  margin-bottom: 12px;
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
}

.upload-btn {
  display: inline-block;
  padding: 6px 12px;
  background: #f0f2f5;
  border-radius: 6px;
  cursor: pointer;
  transition: background 0.3s;
  font-size: 13px;
  white-space: nowrap;
}

.upload-btn:hover {
  background: #e4e6e9;
}

.file-info {
  display: inline-flex;
  align-items: center;
  padding: 4px 8px;
  background: #f0f2f5;
  border-radius: 6px;
  font-size: 13px;
  max-width: 200px;
}

.file-name {
  margin-right: 6px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.remove-file {
  cursor: pointer;
  font-size: 16px;
  color: #999;
  line-height: 1;
  flex-shrink: 0;
}

.remove-file:hover {
  color: #666;
}

.file-hint {
  font-size: 11px;
  color: #999;
  width: 100%;
  margin-top: 2px;
}

.message-input {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}

.message-input textarea {
  flex: 1;
  padding: 12px 16px;
  border: 1px solid #ddd;
  border-radius: 10px;
  resize: none;
  font-size: 14px;
  line-height: 1.4;
  outline: none;
  transition: border-color 0.3s;
  font-family: inherit;
  min-height: 60px;
  max-height: 100px;
  overflow-y: auto;
}

.message-input textarea:focus {
  border-color: #667eea;
}

.message-input textarea:disabled {
  background: #f9f9f9;
  cursor: not-allowed;
}

.send-btn {
  padding: 12px 24px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  border-radius: 10px;
  cursor: pointer;
  font-weight: 600;
  transition: transform 0.3s, opacity 0.3s;
  align-self: flex-end;
  min-width: 70px;
  height: fit-content;
  font-size: 14px;
}

.send-btn:hover:not(:disabled) {
  transform: translateY(-2px);
}

.send-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
  transform: none;
}

.action-buttons {
  display: flex;
  gap: 10px;
  justify-content: center;
  flex-wrap: wrap;
}

.action-btn {
  padding: 6px 12px;
  background: #f0f2f5;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  transition: background 0.3s;
  font-size: 13px;
  white-space: nowrap;
}

.action-btn:hover {
  background: #e4e6e9;
}

/* 模态对话框 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.modal-content {
  background: white;
  padding: 24px;
  border-radius: 12px;
  min-width: 300px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
}

.modal-content h3 {
  margin-bottom: 16px;
  color: #333;
}

.modal-content input {
  width: 100%;
  padding: 12px;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 14px;
  margin-bottom: 20px;
  outline: none;
}

.modal-content input:focus {
  border-color: #667eea;
}

.modal-actions {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

.modal-btn {
  padding: 8px 16px;
  border-radius: 6px;
  border: none;
  cursor: pointer;
  font-size: 14px;
  transition: background 0.3s;
}

.modal-btn.cancel {
  background: #f0f2f5;
  color: #666;
}

.modal-btn.cancel:hover {
  background: #e4e6e9;
}

.modal-btn.confirm {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.modal-btn.confirm:hover {
  opacity: 0.9;
}

/* 滚动条样式 */
::-webkit-scrollbar {
  width: 6px;
}

::-webkit-scrollbar-track {
  background: rgba(0,0,0,0.05);
  border-radius: 3px;
}

::-webkit-scrollbar-thumb {
  background: rgba(102, 126, 234, 0.5);
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: rgba(102, 126, 234, 0.7);
}

/* 响应式设计 */
@media (max-width: 768px) {
  .chat-container {
    flex-direction: column;
    height: auto;
    min-height: calc(100vh - 140px);
  }
  
  .sidebar {
    width: 100%;
    height: 200px;
    border-right: none;
    border-bottom: 1px solid rgba(255, 255, 255, 0.2);
  }
  
  .main-chat {
    border-radius: 0 0 12px 12px;
  }
  
  .content {
    max-width: 85%;
  }
  
  .sub-tags {
    gap: 6px;
  }
  
  .sub-tag-btn {
    padding: 4px 8px;
    font-size: 12px;
  }
  
  .highlight-category {
    font-size: 15px !important;
  }
}
</style>