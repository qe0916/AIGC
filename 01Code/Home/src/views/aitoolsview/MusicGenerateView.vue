<template>
  <div class="music-generator">
    <!-- 左侧边栏 -->
    <div class="sidebar">
      <!-- 新建音乐生成按钮 -->
      <div class="new-music-btn" @click="createNewMusic">
        <span class="icon">🎵</span>
        新建音乐生成
      </div>
      
      <!-- 我的收藏 -->
      <div 
        class="sidebar-item" 
        :class="{ active: activeTab === 'favorites' }"
        @click="activeTab = 'favorites'"
      >
        <span class="icon">⭐</span>
        我的收藏
      </div>
      
      <!-- 历史记录区域 -->
      <div class="history-section">
        <div class="history-header" @click="toggleHistory">
          <span>历史记录</span>
          <span class="toggle-icon">{{ historyCollapsed ? '▼' : '▲' }}</span>
        </div>
        
        <!-- 搜索框 -->
        <div class="search-box" v-if="!historyCollapsed">
          <input 
            v-model="searchQuery"
            placeholder="搜索音乐..."
            class="search-input"
          />
        </div>
        
        <!-- 历史记录列表 -->
        <div class="history-list" v-if="!historyCollapsed">
          <div 
            v-for="music in filteredHistory"
            :key="music.id"
            class="music-item"
            :class="{ active: activeMusic?.id === music.id }"
            @click="selectMusic(music)"
            @mouseover="hoveredMusic = music.id"
            @mouseleave="hoveredMusic = null"
          >
            <div class="music-cover">
              <img v-if="music.cover" :src="music.cover" alt="封面" />
              <div v-else class="default-cover">
                <span class="cover-icon">🎵</span>
              </div>
            </div>
            <div class="music-info">
              <div class="music-title">{{ music.title }}</div>
              <div class="music-meta">
                <span class="music-style">{{ music.style }}</span>
                <span class="music-duration">{{ music.duration }}</span>
              </div>
            </div>
            <div v-if="hoveredMusic === music.id" class="more-btn" @click.stop>
              <span class="more-icon" @click="toggleMoreMenu(music.id)">⋯</span>
              <div class="more-menu" v-if="showMoreMenu === music.id">
                <div @click="renameMusic(music)">重命名</div>
                <div @click="toggleFavorite(music)">
                  {{ music.favorite ? '取消收藏' : '收藏' }}
                </div>
                <div @click="deleteMusic(music)" class="delete">删除</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 右侧主生成区域 -->
    <div class="main-generator">
      <!-- 顶部标题和版本 -->
      <div class="generator-header">
        <h1>音乐生成器</h1>
        <span class="version">版本: v2.0</span>
      </div>
      
      <!-- 模式切换 -->
      <div class="mode-selector">
        <div 
          class="mode-tab" 
          :class="{ active: mode === 'simple' }"
          @click="mode = 'simple'"
        >
          简单模式
        </div>
        <div 
          class="mode-tab" 
          :class="{ active: mode === 'advanced' }"
          @click="mode = 'advanced'"
        >
          高级模式
        </div>
      </div>
      
      <!-- 简单模式 -->
      <div class="simple-mode" v-if="mode === 'simple'">
        <div class="form-group">
          <label class="form-label">提示词</label>
          <input 
            v-model="simpleForm.prompt"
            placeholder="描述你想要生成的音乐..."
            class="form-input"
          />
        </div>
        
        <div class="form-group">
          <label class="form-label">歌词</label>
          <div class="lyrics-option">
            <div 
              class="lyrics-tab"
              :class="{ active: simpleForm.lyricsOption === 'custom' }"
              @click="simpleForm.lyricsOption = 'custom'"
            >
              自定义歌词
            </div>
            <div 
              class="lyrics-tab"
              :class="{ active: simpleForm.lyricsOption === 'auto' }"
              @click="simpleForm.lyricsOption = 'auto'"
            >
              帮我写歌词
            </div>
          </div>
          
          <textarea 
            v-if="simpleForm.lyricsOption === 'custom'"
            v-model="simpleForm.lyrics"
            placeholder="输入你的歌词..."
            rows="6"
            class="lyrics-input"
          ></textarea>
          
          <div v-else class="auto-lyrics">
            <div class="lyrics-preview" v-if="generatedLyrics">
              {{ generatedLyrics }}
            </div>
            <button 
              class="generate-lyrics-btn"
              @click="generateLyrics"
              :disabled="!simpleForm.prompt"
            >
              🎤 生成歌词
            </button>
          </div>
        </div>
        
        <div class="form-group">
          <label class="form-label checkbox-label">
            <input 
              type="checkbox" 
              v-model="simpleForm.instrumental"
              class="checkbox"
            />
            <span>纯音乐（无歌词）</span>
          </label>
        </div>
      </div>
      
      <!-- 高级模式 -->
      <div class="advanced-mode" v-else>
        <div class="form-group">
          <label class="form-label">歌词</label>
          <div class="lyrics-option">
            <div 
              class="lyrics-tab"
              :class="{ active: advancedForm.lyricsOption === 'custom' }"
              @click="advancedForm.lyricsOption = 'custom'"
            >
              自定义歌词
            </div>
            <div 
              class="lyrics-tab"
              :class="{ active: advancedForm.lyricsOption === 'auto' }"
              @click="advancedForm.lyricsOption = 'auto'"
            >
              帮我写歌词
            </div>
          </div>
          
          <textarea 
            v-if="advancedForm.lyricsOption === 'custom'"
            v-model="advancedForm.lyrics"
            placeholder="输入你的歌词..."
            rows="6"
            class="lyrics-input"
          ></textarea>
          
          <div v-else class="auto-lyrics">
            <div class="lyrics-preview" v-if="generatedLyrics">
              {{ generatedLyrics }}
            </div>
            <button 
              class="generate-lyrics-btn"
              @click="generateLyrics"
              :disabled="!advancedForm.prompt"
            >
              🎤 生成歌词
            </button>
          </div>
        </div>
        
        <div class="form-row">
          <div class="form-group half-width">
            <label class="form-label">音乐风格</label>
            <select v-model="advancedForm.style" class="form-select">
              <option value="pop">流行</option>
              <option value="hiphop">嘻哈</option>
              <option value="chinese">国风</option>
              <option value="dj">DJ</option>
              <option value="rock">摇滚</option>
              <option value="folk">民谣</option>
              <option value="rnb">R&B</option>
              <option value="reggae">雷鬼</option>
              <option value="punk">朋克</option>
              <option value="edm">电音</option>
              <option value="jazz">爵士</option>
            </select>
          </div>
          
          <div class="form-group half-width">
            <label class="form-label">情绪</label>
            <select v-model="advancedForm.emotion" class="form-select">
              <option value="happy">快乐</option>
              <option value="relax">放松</option>
              <option value="energetic">活力</option>
              <option value="excited">兴奋</option>
              <option value="melancholy">忧郁</option>
              <option value="inspiring">鼓舞</option>
              <option value="sad">伤感</option>
              <option value="nostalgic">怀旧</option>
              <option value="romantic">浪漫</option>
            </select>
          </div>
        </div>
        
        <div class="form-group">
          <label class="form-label">歌手性别</label>
          <div class="gender-options">
            <div 
              class="gender-option"
              :class="{ active: advancedForm.gender === 'male' }"
              @click="advancedForm.gender = 'male'"
            >
              <span class="gender-icon">👨</span>
              男声
            </div>
            <div 
              class="gender-option"
              :class="{ active: advancedForm.gender === 'female' }"
              @click="advancedForm.gender = 'female'"
            >
              <span class="gender-icon">👩</span>
              女声
            </div>
          </div>
        </div>
        
        <div class="form-group">
          <label class="form-label">提示词（可选）</label>
          <input 
            v-model="advancedForm.prompt"
            placeholder="描述你想要生成的音乐..."
            class="form-input"
          />
        </div>
      </div>
      
      <!-- 生成按钮 -->
      <div class="generate-section">
        <button 
          class="generate-btn"
          @click="generateMusic"
          :disabled="generating"
        >
          <span v-if="generating" class="loading-spinner"></span>
          {{ generating ? '生成中...' : '🎵 生成音乐' }}
        </button>
        
        <div class="generate-tips">
          预计生成时间：30-60秒，生成结果将自动保存到历史记录
        </div>
      </div>
      
      <!-- 生成结果 -->
      <div class="result-section" v-if="generatedMusic">
        <div class="result-header">
          <h2>生成结果</h2>
          <div class="result-actions">
            <button class="action-btn" @click="downloadMusic">
              💾 下载
            </button>
            <button class="action-btn" @click="toggleFavorite(generatedMusic)">
              {{ generatedMusic.favorite ? '★ 取消收藏' : '☆ 收藏' }}
            </button>
          </div>
        </div>
        
        <div class="music-player">
          <!-- 音乐封面 -->
          <div class="music-cover-large">
            <img v-if="generatedMusic.cover" :src="generatedMusic.cover" alt="封面" />
            <div v-else class="default-cover-large">
              <span class="cover-icon-large">🎵</span>
            </div>
          </div>
          
          <!-- 音乐信息 -->
          <div class="music-details">
            <h3 class="music-title-large">{{ generatedMusic.title }}</h3>
            <div class="music-meta-large">
              <span class="meta-item">风格：{{ generatedMusic.style }}</span>
              <span class="meta-item">情绪：{{ generatedMusic.emotion }}</span>
              <span class="meta-item">时长：{{ generatedMusic.duration }}</span>
            </div>
            
            <!-- 音乐播放器 -->
            <div class="player-controls">
              <button class="player-btn" @click="togglePlay">
                {{ isPlaying ? '⏸️' : '▶️' }}
              </button>
              <div class="progress-bar" @click="seekMusic">
                <div class="progress" :style="{ width: progress + '%' }"></div>
              </div>
              <div class="time-display">
                {{ formatTime(currentTime) }} / {{ generatedMusic.duration }}
              </div>
              <button class="player-btn" @click="toggleMute">
                {{ isMuted ? '🔇' : '🔊' }}
              </button>
              <input 
                type="range" 
                v-model="volume" 
                min="0" 
                max="100" 
                class="volume-slider"
              />
            </div>
            
            <!-- 歌词显示 -->
            <div class="lyrics-display" v-if="generatedMusic.lyrics">
              <div class="lyrics-header">
                <h4>歌词</h4>
                <button 
                  class="lyrics-toggle" 
                  @click="lyricsExpanded = !lyricsExpanded"
                >
                  {{ lyricsExpanded ? '收起' : '展开' }}
                </button>
              </div>
              <div 
                class="lyrics-content" 
                :class="{ expanded: lyricsExpanded }"
              >
                {{ generatedMusic.lyrics }}
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'MusicGenerator',
  data() {
    return {
      // 侧边栏状态
      activeTab: 'history',
      historyCollapsed: false,
      searchQuery: '',
      hoveredMusic: null,
      showMoreMenu: null,
      
      // 模式选择
      mode: 'simple',
      
      // 简单模式表单
      simpleForm: {
        prompt: '',
        lyricsOption: 'custom',
        lyrics: '',
        instrumental: false
      },
      
      // 高级模式表单
      advancedForm: {
        lyricsOption: 'custom',
        lyrics: '',
        style: 'pop',
        emotion: 'happy',
        gender: 'male',
        prompt: ''
      },
      
      // 生成状态
      generating: false,
      generatedLyrics: '',
      
      // 音乐播放状态
      isPlaying: false,
      isMuted: false,
      currentTime: 0,
      progress: 0,
      volume: 70,
      
      // 歌词显示
      lyricsExpanded: false,
      
      // 当前选中的音乐
      activeMusic: null,
      generatedMusic: null,
      
      // 演示数据
      musicHistory: [
        { 
          id: 1, 
          title: '夏日海滩', 
          cover: '',
          style: '流行',
          emotion: '快乐',
          duration: '3:45',
          favorite: true,
          lyrics: '阳光洒在海面上，微风轻拂着脸庞...',
          date: new Date()
        },
        { 
          id: 2, 
          title: '深夜独白', 
          cover: '',
          style: '民谣',
          emotion: '忧郁',
          duration: '4:20',
          favorite: false,
          lyrics: '深夜的灯光下，回忆如潮水般涌来...',
          date: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000)
        },
        { 
          id: 3, 
          title: '东方韵律', 
          cover: '',
          style: '国风',
          emotion: '怀旧',
          duration: '5:10',
          favorite: true,
          lyrics: '古筝声声入耳，山水画卷徐徐展开...',
          date: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000)
        }
      ]
    }
  },
  computed: {
    // 过滤历史记录
    filteredHistory() {
      return this.musicHistory.filter(music => 
        music.title.toLowerCase().includes(this.searchQuery.toLowerCase())
      ).sort((a, b) => b.date - a.date);
    },
    
    // 收藏的音乐
    favoriteMusic() {
      return this.musicHistory.filter(music => music.favorite);
    }
  },
  methods: {
    // 侧边栏方法
    createNewMusic() {
      this.resetForms();
      this.generatedMusic = null;
    },
    
    selectMusic(music) {
      this.activeMusic = music;
      this.generatedMusic = { ...music };
      
      // 重置播放状态
      this.isPlaying = false;
      this.currentTime = 0;
      this.progress = 0;
    },
    
    toggleHistory() {
      this.historyCollapsed = !this.historyCollapsed;
    },
    
    toggleMoreMenu(musicId) {
      this.showMoreMenu = this.showMoreMenu === musicId ? null : musicId;
    },
    
    renameMusic(music) {
      const newTitle = prompt('请输入新标题:', music.title);
      if (newTitle && newTitle.trim()) {
        music.title = newTitle.trim();
        if (this.activeMusic?.id === music.id) {
          this.activeMusic.title = newTitle.trim();
        }
        if (this.generatedMusic?.id === music.id) {
          this.generatedMusic.title = newTitle.trim();
        }
      }
      this.showMoreMenu = null;
    },
    
    toggleFavorite(music) {
      music.favorite = !music.favorite;
      if (this.generatedMusic && this.generatedMusic.id === music.id) {
        this.generatedMusic.favorite = music.favorite;
      }
      this.showMoreMenu = null;
    },
    
    deleteMusic(music) {
      if (confirm('确定要删除这首音乐吗？')) {
        const index = this.musicHistory.findIndex(m => m.id === music.id);
        if (index > -1) {
          this.musicHistory.splice(index, 1);
          if (this.activeMusic?.id === music.id) {
            this.activeMusic = null;
          }
          if (this.generatedMusic?.id === music.id) {
            this.generatedMusic = null;
          }
        }
      }
      this.showMoreMenu = null;
    },
    
    // 表单重置
    resetForms() {
      this.simpleForm = {
        prompt: '',
        lyricsOption: 'custom',
        lyrics: '',
        instrumental: false
      };
      
      this.advancedForm = {
        lyricsOption: 'custom',
        lyrics: '',
        style: 'pop',
        emotion: 'happy',
        gender: 'male',
        prompt: ''
      };
      
      this.generatedLyrics = '';
    },
    
    // 歌词生成
    generateLyrics() {
      const prompt = this.mode === 'simple' 
        ? this.simpleForm.prompt 
        : this.advancedForm.prompt;
      
      if (!prompt.trim()) return;
      
      // 模拟歌词生成
      const sampleLyrics = [
        "阳光洒在海面上，微风轻拂着脸庞\n我们在沙滩上奔跑，留下快乐的足迹\n海浪拍打着岸边，像在为我们歌唱\n这一刻的美好，永远铭记在心房",
        
        "深夜的灯光下，回忆如潮水般涌来\n曾经的欢笑与泪水，交织成生命的旋律\n时光匆匆流逝，带不走心中的思念\n在这寂静的夜里，我与自己对话",
        
        "古筝声声入耳，山水画卷徐徐展开\n唐诗宋词的韵味，流淌在血脉之中\n东方的韵律悠扬，穿越千年的时空\n这是我们的文化，这是我们的根"
      ];
      
      this.generatedLyrics = sampleLyrics[Math.floor(Math.random() * sampleLyrics.length)];
      
      if (this.mode === 'simple') {
        this.simpleForm.lyrics = this.generatedLyrics;
      } else {
        this.advancedForm.lyrics = this.generatedLyrics;
      }
    },
    
    // 音乐生成
    async generateMusic() {
      this.generating = true;
      
      // 模拟生成过程
      await new Promise(resolve => setTimeout(resolve, 3000));
      
      // 生成音乐数据
      const formData = this.mode === 'simple' ? this.simpleForm : this.advancedForm;
      
      // 生成封面图URL（模拟）
      const coverColors = ['#667eea', '#764ba2', '#f093fb', '#f5576c', '#4facfe', '#00f2fe'];
      const coverColor = coverColors[Math.floor(Math.random() * coverColors.length)];
      const coverUrl = `https://via.placeholder.com/300x300/${coverColor.replace('#', '')}/ffffff?text=Music+Cover`;
      
      const newMusic = {
        id: Date.now(),
        title: this.generateMusicTitle(formData),
        cover: coverUrl,
        style: this.mode === 'simple' ? '流行' : this.getStyleName(formData.style),
        emotion: this.mode === 'simple' ? '快乐' : this.getEmotionName(formData.emotion),
        duration: this.generateDuration(),
        favorite: false,
        lyrics: formData.instrumental ? '' : (formData.lyrics || this.generatedLyrics),
        date: new Date()
      };
      
      // 添加到历史记录
      this.musicHistory.unshift(newMusic);
      this.generatedMusic = newMusic;
      this.activeMusic = newMusic;
      
      this.generating = false;
    },
    
    generateMusicTitle(formData) {
      if (formData.prompt) {
        return formData.prompt.substring(0, 20) + '...';
      }
      
      const titles = [
        '晨曦之梦', '月光奏鸣曲', '城市脉搏', '山间清泉',
        '星际旅行', '雨后彩虹', '时光机', '风的誓言'
      ];
      
      return titles[Math.floor(Math.random() * titles.length)];
    },
    
    getStyleName(styleKey) {
      const styleMap = {
        pop: '流行',
        hiphop: '嘻哈',
        chinese: '国风',
        dj: 'DJ',
        rock: '摇滚',
        folk: '民谣',
        rnb: 'R&B',
        reggae: '雷鬼',
        punk: '朋克',
        edm: '电音',
        jazz: '爵士'
      };
      
      return styleMap[styleKey] || styleKey;
    },
    
    getEmotionName(emotionKey) {
      const emotionMap = {
        happy: '快乐',
        relax: '放松',
        energetic: '活力',
        excited: '兴奋',
        melancholy: '忧郁',
        inspiring: '鼓舞',
        sad: '伤感',
        nostalgic: '怀旧',
        romantic: '浪漫'
      };
      
      return emotionMap[emotionKey] || emotionKey;
    },
    
    generateDuration() {
      const minutes = Math.floor(Math.random() * 3) + 2;
      const seconds = Math.floor(Math.random() * 60);
      return `${minutes}:${seconds.toString().padStart(2, '0')}`;
    },
    
    // 音乐播放控制
    togglePlay() {
      this.isPlaying = !this.isPlaying;
      
      if (this.isPlaying) {
        // 模拟播放进度
        this.playTimer = setInterval(() => {
          if (this.currentTime < 225) { // 假设音乐长度为3:45秒
            this.currentTime += 1;
            this.progress = (this.currentTime / 225) * 100;
          } else {
            this.isPlaying = false;
            clearInterval(this.playTimer);
          }
        }, 1000);
      } else {
        clearInterval(this.playTimer);
      }
    },
    
    toggleMute() {
      this.isMuted = !this.isMuted;
    },
    
    seekMusic(event) {
      const progressBar = event.currentTarget;
      const clickPosition = event.offsetX;
      const totalWidth = progressBar.clientWidth;
      const percentage = (clickPosition / totalWidth) * 100;
      
      this.progress = percentage;
      this.currentTime = (percentage / 100) * 225;
    },
    
    formatTime(seconds) {
      const mins = Math.floor(seconds / 60);
      const secs = Math.floor(seconds % 60);
      return `${mins}:${secs.toString().padStart(2, '0')}`;
    },
    
    // 下载音乐
    downloadMusic() {
      if (!this.generatedMusic) return;
      
      alert(`已开始下载：${this.generatedMusic.title}.mp3\n（模拟下载，实际应用中会下载真实文件）`);
    }
  },
  mounted() {
    // 默认选中第一个音乐
    if (this.musicHistory.length > 0) {
      this.selectMusic(this.musicHistory[0]);
    }
  }
}
</script>

<style scoped>
.music-generator {
  display: flex;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

/* 侧边栏样式 */
.sidebar {
  width: 320px;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  padding: 20px;
  border-right: 1px solid rgba(255, 255, 255, 0.2);
  overflow-y: auto;
}

.new-music-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 12px 20px;
  border-radius: 12px;
  cursor: pointer;
  margin-bottom: 20px;
  display: flex;
  align-items: center;
  gap: 10px;
  transition: transform 0.3s ease;
}

.new-music-btn:hover {
  transform: translateY(-2px);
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
}

.toggle-icon {
  font-size: 12px;
}

.search-box {
  margin: 16px 0;
}

.search-input {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  outline: none;
  transition: border-color 0.3s;
}

.search-input:focus {
  border-color: #667eea;
}

.music-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px;
  border-radius: 8px;
  cursor: pointer;
  margin-bottom: 8px;
  transition: all 0.3s ease;
  position: relative;
}

.music-item:hover,
.music-item.active {
  background: rgba(102, 126, 234, 0.1);
}

.music-cover {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  overflow: hidden;
  flex-shrink: 0;
}

.music-cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.default-cover {
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
}

.cover-icon {
  font-size: 20px;
  color: white;
}

.music-info {
  flex: 1;
  min-width: 0;
}

.music-title {
  font-weight: 600;
  margin-bottom: 4px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.music-meta {
  display: flex;
  gap: 8px;
  font-size: 12px;
  color: #666;
}

.music-style {
  background: rgba(102, 126, 234, 0.1);
  padding: 2px 6px;
  border-radius: 4px;
}

.more-btn {
  position: relative;
  padding: 4px 8px;
}

.more-icon {
  font-size: 20px;
  color: #666;
  cursor: pointer;
}

.more-menu {
  position: absolute;
  right: 0;
  top: 100%;
  background: white;
  border: 1px solid #ddd;
  border-radius: 6px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  z-index: 10;
  min-width: 120px;
}

.more-menu div {
  padding: 8px 16px;
  cursor: pointer;
  transition: background 0.3s;
}

.more-menu div:hover {
  background: #f5f5f5;
}

.more-menu .delete {
  color: #ff4757;
}

/* 主生成区域 */
.main-generator {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  margin: 20px;
  border-radius: 20px;
  overflow: hidden;
  box-shadow: 0 20px 60px rgba(0,0,0,0.15);
  overflow-y: auto;
}

.generator-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 24px 32px;
  border-bottom: 1px solid rgba(0,0,0,0.1);
}

.generator-header h1 {
  margin: 0;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.version {
  font-size: 14px;
  color: #666;
}

/* 模式切换 */
.mode-selector {
  display: flex;
  padding: 0 32px;
  margin-top: 16px;
}

.mode-tab {
  padding: 12px 24px;
  cursor: pointer;
  border-bottom: 3px solid transparent;
  transition: all 0.3s ease;
  font-weight: 600;
}

.mode-tab.active {
  border-bottom-color: #667eea;
  color: #667eea;
}

.mode-tab:hover:not(.active) {
  color: #667eea;
  opacity: 0.7;
}

/* 表单样式 */
.simple-mode,
.advanced-mode {
  padding: 24px 32px;
}

.form-group {
  margin-bottom: 24px;
}

.form-label {
  display: block;
  margin-bottom: 8px;
  font-weight: 600;
  color: #333;
}

.form-input,
.form-select,
.lyrics-input {
  width: 100%;
  padding: 12px 16px;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 14px;
  transition: all 0.3s ease;
  outline: none;
  font-family: inherit;
}

.form-input:focus,
.form-select:focus,
.lyrics-input:focus {
  border-color: #667eea;
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

.lyrics-input {
  resize: vertical;
  min-height: 120px;
}

.form-row {
  display: flex;
  gap: 16px;
}

.half-width {
  flex: 1;
}

.checkbox-label {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
}

.checkbox {
  width: 18px;
  height: 18px;
}

/* 歌词选项 */
.lyrics-option {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}

.lyrics-tab {
  padding: 8px 16px;
  border: 1px solid #ddd;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.lyrics-tab.active {
  background: #667eea;
  color: white;
  border-color: #667eea;
}

.lyrics-tab:hover:not(.active) {
  border-color: #667eea;
  color: #667eea;
}

.auto-lyrics {
  border: 1px dashed #ddd;
  border-radius: 8px;
  padding: 20px;
  text-align: center;
}

.lyrics-preview {
  background: #f9f9f9;
  padding: 16px;
  border-radius: 8px;
  margin-bottom: 16px;
  text-align: left;
  white-space: pre-line;
  max-height: 200px;
  overflow-y: auto;
}

.generate-lyrics-btn {
  padding: 10px 20px;
  background: #667eea;
  color: white;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  transition: background 0.3s;
}

.generate-lyrics-btn:hover:not(:disabled) {
  background: #5a6fd8;
}

.generate-lyrics-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

/* 性别选项 */
.gender-options {
  display: flex;
  gap: 12px;
}

.gender-option {
  flex: 1;
  padding: 12px;
  border: 2px solid #ddd;
  border-radius: 8px;
  cursor: pointer;
  text-align: center;
  transition: all 0.3s ease;
}

.gender-option.active {
  border-color: #667eea;
  background: rgba(102, 126, 234, 0.1);
}

.gender-option:hover:not(.active) {
  border-color: #667eea;
}

.gender-icon {
  display: block;
  font-size: 24px;
  margin-bottom: 4px;
}

/* 生成按钮区域 */
.generate-section {
  padding: 24px 32px;
  border-top: 1px solid rgba(0,0,0,0.1);
  background: #f9f9f9;
}

.generate-btn {
  width: 100%;
  padding: 16px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border: none;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: transform 0.3s ease;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
}

.generate-btn:hover:not(:disabled) {
  transform: translateY(-2px);
}

.generate-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.loading-spinner {
  width: 20px;
  height: 20px;
  border: 3px solid rgba(255, 255, 255, 0.3);
  border-radius: 50%;
  border-top-color: white;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  to { transform: rotate(360deg); }
}

.generate-tips {
  text-align: center;
  margin-top: 12px;
  font-size: 14px;
  color: #666;
}

/* 结果区域 */
.result-section {
  padding: 24px 32px;
  border-top: 1px solid rgba(0,0,0,0.1);
}

.result-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.result-header h2 {
  margin: 0;
  color: #333;
}

.result-actions {
  display: flex;
  gap: 12px;
}

.action-btn {
  padding: 8px 16px;
  background: #f0f2f5;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  transition: background 0.3s;
}

.action-btn:hover {
  background: #e4e6e9;
}

/* 音乐播放器 */
.music-player {
  display: flex;
  gap: 32px;
}

.music-cover-large {
  width: 300px;
  height: 300px;
  border-radius: 16px;
  overflow: hidden;
  flex-shrink: 0;
  box-shadow: 0 10px 30px rgba(0,0,0,0.1);
}

.music-cover-large img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.default-cover-large {
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
}

.cover-icon-large {
  font-size: 80px;
  color: white;
}

.music-details {
  flex: 1;
}

.music-title-large {
  margin: 0 0 16px 0;
  font-size: 28px;
  color: #333;
}

.music-meta-large {
  display: flex;
  gap: 20px;
  margin-bottom: 32px;
}

.meta-item {
  padding: 6px 12px;
  background: #f0f2f5;
  border-radius: 20px;
  font-size: 14px;
  color: #666;
}

/* 播放器控件 */
.player-controls {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 32px;
  padding: 20px;
  background: #f9f9f9;
  border-radius: 12px;
}

.player-btn {
  width: 48px;
  height: 48px;
  border: none;
  border-radius: 50%;
  background: white;
  cursor: pointer;
  font-size: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  transition: transform 0.3s;
}

.player-btn:hover {
  transform: scale(1.05);
}

.progress-bar {
  flex: 1;
  height: 6px;
  background: #e0e0e0;
  border-radius: 3px;
  cursor: pointer;
  position: relative;
}

.progress {
  position: absolute;
  height: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 3px;
  transition: width 0.1s;
}

.time-display {
  min-width: 80px;
  font-size: 14px;
  color: #666;
  text-align: center;
}

.volume-slider {
  width: 100px;
  height: 6px;
  -webkit-appearance: none;
  appearance: none;
  background: #e0e0e0;
  border-radius: 3px;
  outline: none;
}

.volume-slider::-webkit-slider-thumb {
  -webkit-appearance: none;
  appearance: none;
  width: 20px;
  height: 20px;
  border-radius: 50%;
  background: #667eea;
  cursor: pointer;
}

/* 歌词显示 */
.lyrics-display {
  background: #f9f9f9;
  border-radius: 12px;
  overflow: hidden;
}

.lyrics-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  background: #f0f2f5;
}

.lyrics-header h4 {
  margin: 0;
  color: #333;
}

.lyrics-toggle {
  padding: 6px 12px;
  background: white;
  border: 1px solid #ddd;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s;
}

.lyrics-toggle:hover {
  border-color: #667eea;
  color: #667eea;
}

.lyrics-content {
  padding: 20px;
  max-height: 200px;
  overflow-y: auto;
  white-space: pre-line;
  line-height: 1.6;
  transition: max-height 0.3s;
}

.lyrics-content.expanded {
  max-height: 400px;
}

/* 滚动条样式 */
::-webkit-scrollbar {
  width: 8px;
}

::-webkit-scrollbar-track {
  background: rgba(0,0,0,0.05);
  border-radius: 4px;
}

::-webkit-scrollbar-thumb {
  background: rgba(102, 126, 234, 0.5);
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background: rgba(102, 126, 234, 0.7);
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .music-player {
    flex-direction: column;
  }
  
  .music-cover-large {
    width: 100%;
    max-width: 300px;
    margin: 0 auto;
  }
}

@media (max-width: 768px) {
  .music-generator {
    flex-direction: column;
  }
  
  .sidebar {
    width: 100%;
    height: 300px;
  }
  
  .form-row {
    flex-direction: column;
  }
}
</style>