<!-- src/components/Teacher/MyPublish.vue -->
<template>
  <el-card class="section-card">
    <template #header>
      <div class="card-header">
        <span>我的发布</span>
        <div class="section-controls">
          <el-tabs v-model="publishTab" size="small" class="publish-tabs">
            <el-tab-pane label="全部" name="all" />
            <el-tab-pane label="作品" name="works" />
            <el-tab-pane label="模型" name="models" />
            <el-tab-pane label="工作流" name="workflows" />
            <el-tab-pane label="笔记" name="notes" />
          </el-tabs>
          
          <!-- 去发布按钮 -->
          <el-dropdown trigger="hover" placement="bottom-end" @command="handlePublishCommand">
            <el-button type="primary" size="small" class="publish-btn">
              去发布<el-icon class="el-icon--right"><ArrowDown /></el-icon>
            </el-button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="works">作品</el-dropdown-item>
                <el-dropdown-item command="models">模型</el-dropdown-item>
                <el-dropdown-item command="workflows">工作流</el-dropdown-item>
                <el-dropdown-item command="notes">笔记</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
          
          <el-select v-model="publishSort" size="small" placeholder="排序">
            <el-option label="最新" value="latest" />
            <el-option label="最热" value="hottest" />
          </el-select>
        </div>
      </div>
    </template>

    <!-- 作品分类子标签（仅作品标签显示） -->
    <el-tabs v-if="publishTab === 'works'" v-model="workType" size="small" class="work-type-tabs">
      <el-tab-pane label="全部" name="all" />
      <el-tab-pane label="图片" name="images" />
      <el-tab-pane label="视频" name="videos" />
      <el-tab-pane label="音乐" name="music" />
      <el-tab-pane label="3D" name="3d" />
    </el-tabs>

    <!-- 作品筛选区域 -->
    <div v-if="publishTab === 'works'" class="filter-area">
      <div class="filter-group">
        <span class="filter-label">发布状态：</span>
        <el-select v-model="workStatusFilter" size="small" placeholder="全部" class="filter-select">
          <el-option label="全部" value="all" />
          <el-option label="已发布" value="published" />
          <el-option label="审核中" value="reviewing" />
          <el-option label="未通过" value="rejected" />
        </el-select>
      </div>
      <div class="filter-group">
        <span class="filter-label">创作工具：</span>
        <el-select v-model="workToolFilter" size="small" placeholder="全部" class="filter-select">
          <el-option label="全部" value="all" />
          <el-option label="图片生成" value="image_gen" />
          <el-option label="视频生成" value="video_gen" />
          <el-option label="音乐生成" value="music_gen" />
          <el-option label="3D生成" value="3d_gen" />
          <el-option label="WebUI" value="webui" />
          <el-option label="ComfyUI" value="comfyui" />
          <el-option label="其他" value="other" />
        </el-select>
      </div>
    </div>

    <!-- 其他类型提示 -->
    <div v-else-if="publishTab !== 'all' && publishTab !== 'works'" class="type-notice">
      <el-alert type="info" show-icon>
        <template #title>
          <span>{{ getTabLabel(publishTab) }}功能正在开发中</span>
        </template>
      </el-alert>
    </div>

    <!-- 发布内容网格 -->
    <div 
      ref="publishGrid" 
      class="publish-grid" 
      :class="{ 'empty-grid': filteredItems.length === 0 }"
      @scroll="handleScroll"
    >
      <!-- 空状态 -->
      <div v-if="filteredItems.length === 0" class="empty-state">
        <el-empty description="暂无发布内容">
          <el-button type="primary" @click="handlePublishCommand('works')">
            去发布
          </el-button>
        </el-empty>
      </div>

      <!-- 发布项目卡片 -->
      <el-card 
        v-for="item in filteredItems" 
        :key="item.id" 
        class="publish-item"
        :class="[item.status, { 'is-top': item.isTop }]"
        @click="handleItemClick(item)"
      >
        <!-- 左上角置顶标记 -->
        <div v-if="item.isTop" class="top-badge">
          <el-tag size="small" type="warning" effect="dark">置顶</el-tag>
        </div>
        
        <!-- 右上角审核状态和更多按钮 -->
        <div class="item-header">
          <!-- 审核状态 -->
          <div v-if="item.status === 'reviewing'" class="status-badge">
            <el-tag size="small" type="warning">审核中</el-tag>
          </div>
          <div v-else-if="item.status === 'rejected'" class="status-badge">
            <el-tag size="small" type="danger">未通过</el-tag>
          </div>
          
          <!-- 更多操作按钮（悬停显示） -->
          <div class="more-actions" @click.stop>
            <el-dropdown trigger="click" size="small" @command="handleActionCommand(item, $event)">
              <el-button type="text" class="more-btn">
                <el-icon><More /></el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <!-- 撤回/编辑按钮 -->
                  <template v-if="item.category === 'works'">
                    <el-dropdown-item v-if="item.status === 'reviewing'" command="withdraw">
                      <el-icon><Back /></el-icon>撤回
                    </el-dropdown-item>
                    <el-dropdown-item v-else command="edit">
                      <el-icon><Edit /></el-icon>编辑
                    </el-dropdown-item>
                  </template>
                  
                  <!-- 通用操作 -->
                  <el-dropdown-item command="download">
                    <el-icon><Download /></el-icon>下载
                  </el-dropdown-item>
                  <el-dropdown-item command="share">
                    <el-icon><Share /></el-icon>分享
                  </el-dropdown-item>
                  
                  <!-- 置顶操作 -->
                  <template v-if="item.category === 'works'">
                    <el-dropdown-item command="top">
                      <el-icon><Top /></el-icon>{{ item.isTop ? '取消置顶' : '置顶' }}
                    </el-dropdown-item>
                  </template>
                  
                  <el-dropdown-item command="delete" divided>
                    <el-icon style="color: #f56c6c;"><Delete /></el-icon>
                    <span style="color: #f56c6c;">删除</span>
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </div>

        <!-- 封面图 -->
        <div class="publish-cover">
          <el-image 
            :src="item.cover" 
            :preview-src-list="[item.cover]" 
            fit="cover"
            hide-on-click-modal
            @click.stop
          />
          <!-- 作品类型图标 -->
          <div v-if="item.category === 'works'" class="type-icon">
            <el-icon v-if="item.type === 'images'"><Picture /></el-icon>
            <el-icon v-else-if="item.type === 'videos'"><VideoPlay /></el-icon>
            <el-icon v-else-if="item.type === 'music'"><Headset /></el-icon>
            <el-icon v-else><Box /></el-icon>
          </div>
        </div>
        
        <!-- 项目信息 -->
        <div class="publish-info">
          <h5 class="publish-title" :title="item.title">{{ item.title }}</h5>
          <div class="publish-meta">
            <span class="publish-time">{{ formatTime(item.publishTime) }}</span>
            <span v-if="item.category === 'works'" class="publish-tool">{{ formatTool(item.tool) }}</span>
          </div>
          <div class="publish-stats">
            <span class="publish-likes">
              <el-icon><Star /></el-icon> {{ item.likes }}
            </span>
            <span v-if="item.category === 'works'" class="publish-type">{{ formatType(item.type) }}</span>
            <span v-else class="publish-category">{{ getCategoryLabel(item.category) }}</span>
          </div>
        </div>
      </el-card>
    </div>

    <!-- 加载更多提示 -->
    <div v-if="loading" class="loading-more">
      <el-icon class="loading-icon"><Loading /></el-icon>
      加载中...
    </div>
    <div v-else-if="hasMore && filteredItems.length > 0" class="load-more-hint">
      滚动加载更多
    </div>

    <!-- 作品详情弹窗 -->
    <el-dialog
      v-model="showDetailDialog"
      title="作品详情"
      width="90%"
      :fullscreen="isMobile"
      top="5vh"
      destroy-on-close
      custom-class="work-detail-dialog"
    >
      <template #header>
        <div class="dialog-header">
          <span>作品详情</span>
          <el-button type="primary" size="small" @click="handleEditFromDetail(selectedItem)">
            <el-icon><Edit /></el-icon>编辑
          </el-button>
        </div>
      </template>
      
      <div v-if="selectedItem" class="detail-content-wrapper">
        <!-- 左侧作品内容 -->
        <div class="detail-left">
          <div class="work-preview">
            <el-image 
              :src="selectedItem.cover" 
              :preview-src-list="[selectedItem.cover]" 
              fit="contain"
              class="main-preview"
            />
          </div>
          <div class="work-actions">
            <el-button type="primary" @click="handleLike(selectedItem)">
              <el-icon><Star /></el-icon> 点赞 ({{ selectedItem.likes }})
            </el-button>
            <el-button @click="handleDownload(selectedItem)">
              <el-icon><Download /></el-icon> 下载
            </el-button>
            <el-button @click="handleShare(selectedItem)">
              <el-icon><Share /></el-icon> 分享
            </el-button>
          </div>
        </div>
        
        <!-- 右侧作品信息 -->
        <div class="detail-right">
          <h2 class="work-title">{{ selectedItem.title }}</h2>
          
          <!-- 作者信息 -->
          <div class="author-info">
            <el-avatar :size="36" src="https://picsum.photos/36/36?random=1" />
            <div class="author-details">
              <span class="author-name">当前用户</span>
              <span class="publish-time">{{ formatTime(selectedItem.publishTime) }}</span>
            </div>
          </div>
          
          <!-- 作品状态 -->
          <div class="work-status">
            <el-tag :type="getStatusType(selectedItem.status)" size="small">
              {{ getStatusText(selectedItem.status) }}
            </el-tag>
            <el-tag v-if="selectedItem.isTop" type="warning" size="small">置顶</el-tag>
          </div>
          
          <!-- 作品描述 -->
          <div class="work-description">
            <h4>作品描述</h4>
            <p>{{ selectedItem.description || '暂无描述' }}</p>
          </div>
          
          <!-- 创作信息 -->
          <div class="creation-info">
            <h4>创作信息</h4>
            <div class="info-grid">
              <div class="info-item">
                <span class="label">类型：</span>
                <span class="value">{{ formatType(selectedItem.type) }}</span>
              </div>
              <div class="info-item">
                <span class="label">工具：</span>
                <span class="value">{{ formatTool(selectedItem.tool) }}</span>
              </div>
              <div class="info-item">
                <span class="label">模型：</span>
                <span class="value">{{ selectedItem.model || '未指定' }}</span>
              </div>
              <div class="info-item">
                <span class="label">提示词：</span>
                <span class="value">{{ selectedItem.prompt || '未提供' }}</span>
              </div>
            </div>
          </div>
          
          <!-- 统计数据 -->
          <div class="work-stats">
            <h4>统计数据</h4>
            <div class="stats-grid">
              <div class="stat-item">
                <el-icon><View /></el-icon>
                <span class="stat-value">{{ selectedItem.views || 0 }}</span>
                <span class="stat-label">浏览</span>
              </div>
              <div class="stat-item">
                <el-icon><Star /></el-icon>
                <span class="stat-value">{{ selectedItem.likes }}</span>
                <span class="stat-label">点赞</span>
              </div>
              <div class="stat-item">
                <el-icon><ChatDotRound /></el-icon>
                <span class="stat-value">{{ selectedItem.comments }}</span>
                <span class="stat-label">评论</span>
              </div>
              <div class="stat-item">
                <el-icon><Download /></el-icon>
                <span class="stat-value">{{ selectedItem.downloads || 0 }}</span>
                <span class="stat-label">下载</span>
              </div>
            </div>
          </div>
          
          <!-- 标签 -->
          <div class="work-tags" v-if="selectedItem.tags && selectedItem.tags.length > 0">
            <h4>标签</h4>
            <div class="tags-list">
              <el-tag
                v-for="tag in selectedItem.tags"
                :key="tag"
                size="small"
                class="tag-item"
              >
                {{ tag }}
              </el-tag>
            </div>
          </div>
          
          <!-- 相似推荐（简化版） -->
          <div class="similar-recommendations">
            <h4>相似推荐</h4>
            <div class="similar-list">
              <div 
                v-for="i in 3" 
                :key="i"
                class="similar-item"
                @click="handleSimilarClick(i)"
              >
                <el-image 
                  :src="`https://picsum.photos/80/60?random=${selectedItem.id + i}`" 
                  fit="cover"
                  class="similar-cover"
                />
                <div class="similar-info">
                  <p class="similar-title">相似作品 {{ i }}</p>
                  <span class="similar-likes">
                    <el-icon><Star /></el-icon> {{ Math.floor(Math.random() * 100) }}
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 评论区 -->
      <div class="comment-section">
        <h4>评论 ({{ commentList.length }})</h4>
        <div class="comment-input">
          <el-input
            v-model="newComment"
            type="textarea"
            :rows="3"
            placeholder="发表你的评论..."
            resize="none"
          />
          <div class="comment-actions">
            <el-button type="primary" @click="submitComment" :disabled="!newComment.trim()">
              发表评论
            </el-button>
          </div>
        </div>
        
        <div class="comments-list" v-if="commentList.length > 0">
          <div 
            v-for="comment in commentList" 
            :key="comment.id"
            class="comment-item"
          >
            <div class="comment-header">
              <el-avatar :size="32" :src="comment.user.avatar" />
              <div class="comment-user">
                <span class="username">{{ comment.user.name }}</span>
                <span class="comment-time">{{ formatTime(comment.time) }}</span>
              </div>
            </div>
            <div class="comment-content">
              <p>{{ comment.content }}</p>
            </div>
            <div class="comment-footer">
              <el-button type="text" size="small" @click="handleReply(comment)">
                回复
              </el-button>
              <el-button 
                type="text" 
                size="small"
                @click="toggleCommentLike(comment)"
              >
                <el-icon :class="{ 'liked': comment.liked }"><Star /></el-icon>
                {{ comment.likes || 0 }}
              </el-button>
            </div>
          </div>
        </div>
        
        <div v-else class="no-comments">
          <el-empty description="暂无评论" :image-size="80" />
        </div>
      </div>
    </el-dialog>

    <!-- 发布作品弹窗 -->
    <el-dialog
      v-model="showPublishDialog"
      :title="publishDialogTitle"
      width="70%"
      :fullscreen="isMobile"
      destroy-on-close
      custom-class="publish-work-dialog"
    >
      <!-- 简化版发布表单 -->
      <div class="publish-form-simple">
        <el-form :model="publishForm" label-width="80px">
          <el-form-item label="作品标题" required>
            <el-input 
              v-model="publishForm.title" 
              placeholder="请输入作品标题"
              maxlength="50"
              show-word-limit
            />
          </el-form-item>
          
          <el-form-item label="作品类型" required>
            <el-select v-model="publishForm.type" placeholder="请选择作品类型">
              <el-option label="图片" value="images" />
              <el-option label="视频" value="videos" />
              <el-option label="音乐" value="music" />
              <el-option label="3D" value="3d" />
            </el-select>
          </el-form-item>
          
          <el-form-item label="创作工具" required>
            <el-select v-model="publishForm.tool" placeholder="请选择创作工具">
              <el-option label="图片生成" value="image_gen" />
              <el-option label="视频生成" value="video_gen" />
              <el-option label="音乐生成" value="music_gen" />
              <el-option label="3D生成" value="3d_gen" />
              <el-option label="WebUI" value="webui" />
              <el-option label="ComfyUI" value="comfyui" />
              <el-option label="其他" value="other" />
            </el-select>
          </el-form-item>
          
          <el-form-item label="作品描述">
            <el-input
              v-model="publishForm.description"
              type="textarea"
              :rows="4"
              placeholder="请描述你的作品"
              maxlength="500"
              show-word-limit
            />
          </el-form-item>
          
          <el-form-item label="封面图" required>
            <el-upload
              class="upload-demo"
              drag
              action="#"
              :auto-upload="false"
              :on-change="handleCoverChange"
              :show-file-list="false"
            >
              <div v-if="publishForm.cover" class="cover-preview-wrapper">
                <el-image :src="publishForm.cover" fit="cover" class="cover-preview" />
                <div class="cover-overlay">
                  <el-icon><Upload /></el-icon>
                  <span>点击更换封面</span>
                </div>
              </div>
              <div v-else class="upload-placeholder">
                <el-icon class="upload-icon"><Upload /></el-icon>
                <div class="upload-text">点击或拖拽文件到此处上传</div>
                <div class="upload-hint">建议尺寸 800x600，支持 JPG、PNG 格式</div>
              </div>
            </el-upload>
          </el-form-item>
          
          <el-form-item label="标签">
            <el-tag
              v-for="tag in publishForm.tags"
              :key="tag"
              closable
              @close="removePublishTag(tag)"
            >
              {{ tag }}
            </el-tag>
            <el-input
              v-if="tagInputVisible"
              ref="tagInputRef"
              v-model="tagInputValue"
              size="small"
              style="width: 100px;"
              @keyup.enter="addPublishTag"
              @blur="addPublishTag"
            />
            <el-button v-else size="small" @click="showTagInput">
              + 添加标签
            </el-button>
          </el-form-item>
          
          <el-form-item label="使用模型">
            <el-input v-model="publishForm.model" placeholder="请输入使用的模型名称" />
          </el-form-item>
          
          <el-form-item label="提示词">
            <el-input
              v-model="publishForm.prompt"
              type="textarea"
              :rows="3"
              placeholder="请输入提示词"
            />
          </el-form-item>
          
          <el-form-item label="发布设置">
            <div class="publish-settings">
              <div class="setting-item">
                <span class="setting-label">可见性：</span>
                <el-radio-group v-model="publishForm.visibility" size="small">
                  <el-radio label="public">公开</el-radio>
                  <el-radio label="private">私密</el-radio>
                </el-radio-group>
              </div>
              <div class="setting-item">
                <span class="setting-label">允许下载：</span>
                <el-switch v-model="publishForm.allowDownload" />
              </div>
              <div class="setting-item">
                <span class="setting-label">允许评论：</span>
                <el-switch v-model="publishForm.allowComment" />
              </div>
            </div>
          </el-form-item>
        </el-form>
      </div>
      
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="showPublishDialog = false">取消</el-button>
          <el-button type="primary" @click="handlePublishSubmit" :loading="publishing">
            {{ publishMode === 'edit' ? '更新作品' : '发布作品' }}
          </el-button>
        </div>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted, nextTick } from 'vue';
import { 
  Star, 
  ArrowDown, 
  More, 
  Loading,
  Download,
  Share,
  Delete,
  Edit,
  Back,
  Top,
  Picture,
  VideoPlay,
  Headset,
  Box,
  View,
  ChatDotRound,
  Upload
} from '@element-plus/icons-vue';
import { ElMessage, ElMessageBox } from 'element-plus';

// 响应式数据
const publishTab = ref('all');
const publishSort = ref('latest');
const workType = ref('all');
const workStatusFilter = ref('all');
const workToolFilter = ref('all');

// 分页相关
const pageSize = 12;
const currentPage = ref(1);
const loading = ref(false);
const hasMore = ref(true);

// 弹窗控制
const showDetailDialog = ref(false);
const showPublishDialog = ref(false);
const selectedItem = ref(null);
const publishMode = ref('create'); // 'create' 或 'edit'
const publishDialogTitle = computed(() => {
  return publishMode.value === 'create' ? '发布作品' : '编辑作品';
});

// 发布表单数据
const publishForm = ref({
  title: '',
  type: 'images',
  tool: 'webui',
  description: '',
  cover: '',
  tags: [],
  model: '',
  prompt: '',
  visibility: 'public',
  allowDownload: true,
  allowComment: true
});

// 评论相关
const commentList = ref([]);
const newComment = ref('');
const publishing = ref(false);

// 标签输入相关
const tagInputVisible = ref(false);
const tagInputValue = ref('');
const tagInputRef = ref();

// 发布内容数据
const publishItems = ref([]);

// 过滤后的项目
const filteredItems = computed(() => {
  let items = [...publishItems.value];
  
  // 按标签筛选
  if (publishTab.value !== 'all') {
    items = items.filter(item => item.category === publishTab.value);
  }
  
  // 作品类型筛选
  if (publishTab.value === 'works' && workType.value !== 'all') {
    items = items.filter(item => item.type === workType.value);
  }
  
  // 发布状态筛选
  if (publishTab.value === 'works' && workStatusFilter.value !== 'all') {
    items = items.filter(item => item.status === workStatusFilter.value);
  }
  
  // 创作工具筛选
  if (publishTab.value === 'works' && workToolFilter.value !== 'all') {
    items = items.filter(item => item.tool === workToolFilter.value);
  }
  
  // 排序
  if (publishSort.value === 'latest') {
    items.sort((a, b) => new Date(b.publishTime) - new Date(a.publishTime));
  } else {
    items.sort((a, b) => b.likes - a.likes);
  }
  
  // 置顶优先
  items.sort((a, b) => (b.isTop ? 1 : 0) - (a.isTop ? 1 : 0));
  
  return items;
});

// 响应式窗口尺寸
const windowWidth = ref(window.innerWidth);
const isMobile = computed(() => windowWidth.value < 768);

// 初始化数据
const initPublishItems = () => {
  const mockData = [];
  const categories = ['works', 'models', 'workflows', 'notes'];
  const statuses = ['published', 'reviewing', 'rejected'];
  const types = ['images', 'videos', 'music', '3d'];
  const tools = ['image_gen', 'video_gen', 'music_gen', '3d_gen', 'webui', 'comfyui', 'other'];
  
  // 生成作品数据
  for (let i = 1; i <= 20; i++) {
    const category = categories[0]; // works
    mockData.push({
      id: i,
      title: `AIGC创作作品 - ${i}`,
      category: category,
      type: types[i % 4],
      status: statuses[i % 3],
      tool: tools[i % 7],
      likes: 50 + i * 10,
      comments: 5 + i,
      views: Math.floor(Math.random() * 5000),
      downloads: Math.floor(Math.random() * 200),
      cover: `https://picsum.photos/300/200?random=${i + 100}`,
      isTop: i % 10 === 0,
      publishTime: new Date(Date.now() - i * 3600000).toISOString(),
      description: '这是一个使用AIGC技术创作的数字艺术作品',
      model: 'Stable Diffusion 1.5',
      prompt: 'masterpiece, best quality, digital art',
      tags: ['AI绘画', '数字艺术', '创意设计'],
      allowDownload: true,
      allowComment: true
    });
  }
  
  // 生成其他类型数据
  for (let i = 21; i <= 30; i++) {
    const category = categories[(i - 20) % 4];
    mockData.push({
      id: i,
      title: `${getCategoryLabel(category)} - ${i - 20}`,
      category: category,
      likes: Math.floor(Math.random() * 100),
      comments: Math.floor(Math.random() * 20),
      cover: `https://picsum.photos/300/200?random=${i + 200}`,
      publishTime: new Date(Date.now() - (i - 20) * 7200000).toISOString(),
      description: `这是一个${getCategoryLabel(category)}示例`
    });
  }
  
  publishItems.value = mockData;
};

// 工具函数
const formatType = (type) => {
  const typeMap = {
    'images': '图片',
    'videos': '视频',
    'music': '音乐',
    '3d': '3D'
  };
  return typeMap[type] || type;
};

const formatTool = (tool) => {
  const toolMap = {
    'image_gen': '图片生成',
    'video_gen': '视频生成',
    'music_gen': '音乐生成',
    '3d_gen': '3D生成',
    'webui': 'WebUI',
    'comfyui': 'ComfyUI',
    'other': '其他'
  };
  return toolMap[tool] || tool;
};

const getCategoryLabel = (category) => {
  const map = {
    'works': '作品',
    'models': '模型',
    'workflows': '工作流',
    'notes': '笔记'
  };
  return map[category] || category;
};

const getTabLabel = (tab) => {
  const map = {
    'all': '全部',
    'works': '作品',
    'models': '模型',
    'workflows': '工作流',
    'notes': '笔记'
  };
  return map[tab] || tab;
};

const getStatusType = (status) => {
  const map = {
    'published': 'success',
    'reviewing': 'warning',
    'rejected': 'danger',
    'draft': 'info'
  };
  return map[status] || 'info';
};

const getStatusText = (status) => {
  const map = {
    'published': '已发布',
    'reviewing': '审核中',
    'rejected': '未通过',
    'draft': '草稿'
  };
  return map[status] || status;
};

const formatTime = (time) => {
  const date = new Date(time);
  const now = new Date();
  const diff = now - date;
  
  const minute = 60 * 1000;
  const hour = 60 * minute;
  const day = 24 * hour;
  const month = 30 * day;
  
  if (diff < minute) {
    return '刚刚';
  } else if (diff < hour) {
    return `${Math.floor(diff / minute)}分钟前`;
  } else if (diff < day) {
    return `${Math.floor(diff / hour)}小时前`;
  } else if (diff < month) {
    return `${Math.floor(diff / day)}天前`;
  } else {
    return date.toLocaleDateString();
  }
};

// 事件处理函数
const handlePublishCommand = (command) => {
  if (command === 'works') {
    publishMode.value = 'create';
    resetPublishForm();
    showPublishDialog.value = true;
  } else {
    ElMessage.info(`${getTabLabel(command)}功能开发中`);
  }
};

const handleItemClick = (item) => {
  if (item.category === 'works') {
    selectedItem.value = item;
    loadComments(item.id);
    showDetailDialog.value = true;
  }
};

const handleActionCommand = async (item, command) => {
  switch (command) {
    case 'withdraw':
      await handleWithdraw(item);
      break;
    case 'edit':
      handleEdit(item);
      break;
    case 'download':
      handleDownload(item);
      break;
    case 'share':
      handleShare(item);
      break;
    case 'top':
      await handleToggleTop(item);
      break;
    case 'delete':
      await handleDelete(item);
      break;
  }
};

const handleWithdraw = async (item) => {
  try {
    await ElMessageBox.confirm('确定要撤回该作品吗？撤回后需要重新提交审核', '提示', {
      type: 'warning'
    });
    
    // 模拟API调用
    // await api.withdrawWork(item.id);
    
    item.status = 'draft';
    ElMessage.success('撤回成功');
  } catch (error) {
    // 用户取消
  }
};

const handleEdit = (item) => {
  publishMode.value = 'edit';
  publishForm.value = {
    id: item.id,
    title: item.title,
    type: item.type,
    tool: item.tool,
    description: item.description || '',
    cover: item.cover,
    tags: [...(item.tags || [])],
    model: item.model || '',
    prompt: item.prompt || '',
    visibility: 'public',
    allowDownload: item.allowDownload !== false,
    allowComment: item.allowComment !== false
  };
  showPublishDialog.value = true;
};

const handleEditFromDetail = (item) => {
  showDetailDialog.value = false;
  setTimeout(() => {
    handleEdit(item);
  }, 300);
};

const handleDownload = (item) => {
  ElMessage.success('开始下载作品');
  item.downloads = (item.downloads || 0) + 1;
};

const handleShare = (item) => {
  ElMessage.info('分享功能开发中');
};

const handleToggleTop = async (item) => {
  try {
    // await api.toggleTopWork(item.id, !item.isTop);
    item.isTop = !item.isTop;
    ElMessage.success(item.isTop ? '置顶成功' : '取消置顶成功');
  } catch (error) {
    ElMessage.error('操作失败');
  }
};

const handleDelete = async (item) => {
  try {
    await ElMessageBox.confirm('确定要删除吗？删除后不可恢复', '警告', {
      type: 'error',
      confirmButtonText: '确定删除',
      cancelButtonText: '取消'
    });
    
    // 模拟API调用
    // await api.deleteWork(item.id);
    
    const index = publishItems.value.findIndex(i => i.id === item.id);
    if (index !== -1) {
      publishItems.value.splice(index, 1);
    }
    ElMessage.success('删除成功');
  } catch (error) {
    // 用户取消
  }
};

const handleLike = (item) => {
  item.likes++;
  ElMessage.success('点赞成功');
};

const handleSimilarClick = (index) => {
  ElMessage.info(`查看相似作品 ${index}`);
};

// 评论相关函数
const loadComments = (workId) => {
  // 模拟评论数据
  commentList.value = Array.from({ length: 3 }, (_, i) => ({
    id: i + 1,
    content: `这是对作品 ${workId} 的第${i + 1}条评论`,
    user: {
      id: i + 1,
      name: `用户${i + 1}`,
      avatar: `https://picsum.photos/32/32?random=${i + 1000}`
    },
    time: new Date(Date.now() - i * 1800000).toISOString(),
    likes: Math.floor(Math.random() * 20),
    liked: false
  }));
};

const submitComment = () => {
  if (!newComment.value.trim()) return;
  
  commentList.value.unshift({
    id: commentList.value.length + 1,
    content: newComment.value,
    user: {
      id: 0,
      name: '当前用户',
      avatar: 'https://picsum.photos/32/32?random=999'
    },
    time: new Date().toISOString(),
    likes: 0,
    liked: false
  });
  
  if (selectedItem.value) {
    selectedItem.value.comments++;
  }
  
  newComment.value = '';
  ElMessage.success('评论发表成功');
};

const handleReply = (comment) => {
  newComment.value = `回复 @${comment.user.name}：`;
};

const toggleCommentLike = (comment) => {
  comment.liked = !comment.liked;
  comment.likes += comment.liked ? 1 : -1;
};

// 发布表单相关函数
const resetPublishForm = () => {
  publishForm.value = {
    title: '',
    type: 'images',
    tool: 'webui',
    description: '',
    cover: '',
    tags: [],
    model: '',
    prompt: '',
    visibility: 'public',
    allowDownload: true,
    allowComment: true
  };
};

const handleCoverChange = (file) => {
  const reader = new FileReader();
  reader.onload = (e) => {
    publishForm.value.cover = e.target.result;
  };
  reader.readAsDataURL(file.raw);
};

const showTagInput = () => {
  tagInputVisible.value = true;
  nextTick(() => {
    tagInputRef.value?.focus();
  });
};

const addPublishTag = () => {
  if (tagInputValue.value.trim()) {
    if (!publishForm.value.tags.includes(tagInputValue.value.trim())) {
      publishForm.value.tags.push(tagInputValue.value.trim());
    }
    tagInputValue.value = '';
  }
  tagInputVisible.value = false;
};

const removePublishTag = (tag) => {
  publishForm.value.tags = publishForm.value.tags.filter(t => t !== tag);
};

const handlePublishSubmit = async () => {
  // 验证表单
  if (!publishForm.value.title.trim()) {
    ElMessage.error('请输入作品标题');
    return;
  }
  
  if (!publishForm.value.cover) {
    ElMessage.error('请上传封面图');
    return;
  }
  
  publishing.value = true;
  
  try {
    // 模拟API调用
    // const response = await api.publishWork(publishForm.value);
    
    // 模拟延迟
    await new Promise(resolve => setTimeout(resolve, 1000));
    
    if (publishMode.value === 'create') {
      // 创建新作品
      const newItem = {
        id: Date.now(),
        ...publishForm.value,
        category: 'works',
        status: 'reviewing',
        likes: 0,
        comments: 0,
        views: 0,
        downloads: 0,
        isTop: false,
        publishTime: new Date().toISOString()
      };
      
      publishItems.value.unshift(newItem);
      ElMessage.success('发布成功，作品进入审核流程');
    } else {
      // 更新作品
      const index = publishItems.value.findIndex(item => item.id === publishForm.value.id);
      if (index !== -1) {
        publishItems.value[index] = {
          ...publishItems.value[index],
          ...publishForm.value,
          status: 'reviewing' // 编辑后需要重新审核
        };
        ElMessage.success('更新成功，作品重新进入审核流程');
      }
    }
    
    showPublishDialog.value = false;
    publishMode.value = 'create';
    resetPublishForm();
  } catch (error) {
    ElMessage.error(publishMode.value === 'create' ? '发布失败' : '更新失败');
  } finally {
    publishing.value = false;
  }
};

// 无限滚动
const publishGrid = ref(null);
const handleScroll = () => {
  if (!publishGrid.value || loading.value || !hasMore.value) return;
  
  const { scrollTop, scrollHeight, clientHeight } = publishGrid.value;
  if (scrollHeight - scrollTop - clientHeight < 50) {
    loadMore();
  }
};

const loadMore = async () => {
  loading.value = true;
  
  // 模拟加载延迟
  await new Promise(resolve => setTimeout(resolve, 500));
  
  // 这里应该调用API获取更多数据
  // const newData = await fetchMoreData(currentPage.value, pageSize);
  
  // 模拟更多数据
  const newData = [];
  const startId = publishItems.value.length + 1;
  
  for (let i = 0; i < 8; i++) {
    newData.push({
      id: startId + i,
      title: `更多作品 - ${startId + i}`,
      category: 'works',
      type: ['images', 'videos', 'music', '3d'][i % 4],
      status: 'published',
      tool: 'webui',
      likes: Math.floor(Math.random() * 1000),
      comments: Math.floor(Math.random() * 100),
      cover: `https://picsum.photos/300/200?random=${startId + i + 1000}`,
      isTop: false,
      publishTime: new Date(Date.now() - (startId + i) * 3600000).toISOString()
    });
  }
  
  publishItems.value.push(...newData);
  currentPage.value++;
  
  // 模拟没有更多数据
  if (currentPage.value >= 3) {
    hasMore.value = false;
  }
  
  loading.value = false;
};

// 窗口大小变化处理
const handleResize = () => {
  windowWidth.value = window.innerWidth;
};

// 初始化
onMounted(() => {
  initPublishItems();
  window.addEventListener('resize', handleResize);
  if (publishGrid.value) {
    publishGrid.value.addEventListener('scroll', handleScroll);
  }
});

onUnmounted(() => {
  window.removeEventListener('resize', handleResize);
  if (publishGrid.value) {
    publishGrid.value.removeEventListener('scroll', handleScroll);
  }
});
</script>

<style scoped>
.section-card {
  margin-bottom: 20px;
  min-height: 500px;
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
  flex-wrap: wrap;
}

.publish-btn {
  margin-left: auto;
}

.publish-tabs {
  width: auto;
}

.work-type-tabs {
  margin-bottom: 20px;
  border-bottom: 1px solid #e6e6e6;
}

.filter-area {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
  padding: 10px;
  background: #f8f9fa;
  border-radius: 4px;
  flex-wrap: wrap;
}

.filter-group {
  display: flex;
  align-items: center;
  gap: 8px;
}

.filter-label {
  font-size: 14px;
  color: #666;
  white-space: nowrap;
}

.filter-select {
  width: 140px;
}

.type-notice {
  margin-bottom: 20px;
}

.publish-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
  gap: 20px;
  max-height: 600px;
  overflow-y: auto;
  padding: 5px;
}

.publish-grid.empty-grid {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 300px;
}

.empty-state {
  grid-column: 1 / -1;
  text-align: center;
  padding: 40px 0;
}

.publish-item {
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.publish-item:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.15);
}

.publish-item.reviewing {
  border-left: 3px solid #e6a23c;
}

.publish-item.rejected {
  border-left: 3px solid #f56c6c;
}

.publish-item.published {
  border-left: 3px solid #67c23a;
}

.publish-item.is-top {
  border-top: 2px solid #e6a23c;
}

.top-badge {
  position: absolute;
  top: 8px;
  left: 8px;
  z-index: 10;
}

.item-header {
  position: absolute;
  top: 8px;
  right: 8px;
  z-index: 10;
  display: flex;
  align-items: center;
  gap: 8px;
}

.status-badge {
  margin-right: auto;
}

.more-actions {
  opacity: 0;
  transition: opacity 0.3s ease;
}

.publish-item:hover .more-actions {
  opacity: 1;
}

.more-btn {
  padding: 4px;
  background: rgba(255, 255, 255, 0.9);
  border-radius: 4px;
  transition: background-color 0.3s ease;
}

.more-btn:hover {
  background: rgba(255, 255, 255, 1);
}

.publish-cover {
  height: 160px;
  overflow: hidden;
  position: relative;
  flex-shrink: 0;
}

.publish-cover img {
  width: 100%;
  height: 100%;
  transition: transform 0.3s ease;
  object-fit: cover;
}

.publish-item:hover .publish-cover img {
  transform: scale(1.05);
}

.type-icon {
  position: absolute;
  bottom: 8px;
  right: 8px;
  background: rgba(0, 0, 0, 0.6);
  color: white;
  border-radius: 50%;
  width: 24px;
  height: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
}

.publish-info {
  padding: 12px;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.publish-title {
  margin: 0 0 8px 0;
  font-size: 14px;
  font-weight: 600;
  color: #333;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  line-height: 1.4;
  flex-shrink: 0;
}

.publish-meta {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
  font-size: 11px;
  color: #999;
  flex-shrink: 0;
}

.publish-time {
  white-space: nowrap;
}

.publish-tool {
  background: #f0f2f5;
  padding: 1px 4px;
  border-radius: 2px;
  white-space: nowrap;
}

.publish-stats {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #666;
  font-size: 12px;
  margin-top: auto;
  flex-shrink: 0;
}

.publish-likes {
  display: flex;
  align-items: center;
  gap: 4px;
}

.publish-type,
.publish-category {
  padding: 2px 6px;
  background: #f0f2f5;
  border-radius: 10px;
  font-size: 11px;
  white-space: nowrap;
}

.loading-more,
.load-more-hint {
  text-align: center;
  padding: 20px;
  color: #999;
  font-size: 14px;
}

.loading-icon {
  animation: rotate 2s linear infinite;
  margin-right: 8px;
}

@keyframes rotate {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}

/* 作品详情弹窗样式 */
:deep(.work-detail-dialog) {
  max-width: 1200px;
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
}

.detail-content-wrapper {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 30px;
  margin-bottom: 30px;
}

.detail-left {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.work-preview {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 300px;
}

.main-preview {
  max-height: 400px;
  max-width: 100%;
  border-radius: 8px;
}

.work-actions {
  display: flex;
  gap: 10px;
  justify-content: center;
}

.detail-right {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.work-title {
  margin: 0;
  font-size: 24px;
  color: #333;
}

.author-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.author-details {
  display: flex;
  flex-direction: column;
}

.author-name {
  font-weight: 600;
  color: #333;
}

.work-status {
  display: flex;
  gap: 10px;
}

.work-description,
.creation-info,
.work-stats,
.work-tags,
.similar-recommendations {
  margin-top: 10px;
}

.work-description h4,
.creation-info h4,
.work-stats h4,
.work-tags h4,
.similar-recommendations h4 {
  margin: 0 0 10px 0;
  font-size: 16px;
  color: #333;
}

.work-description p {
  margin: 0;
  color: #666;
  line-height: 1.6;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

.info-item {
  display: flex;
  align-items: center;
}

.label {
  color: #999;
  font-size: 14px;
  white-space: nowrap;
}

.value {
  color: #666;
  font-size: 14px;
  overflow: hidden;
  text-overflow: ellipsis;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
}

.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 12px;
  background: #f8f9fa;
  border-radius: 8px;
  text-align: center;
}

.stat-item .el-icon {
  font-size: 20px;
  color: #409eff;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 18px;
  font-weight: 600;
  color: #333;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 12px;
  color: #999;
}

.tags-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-item {
  cursor: pointer;
}

.similar-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.similar-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px;
  border-radius: 6px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.similar-item:hover {
  background: #f8f9fa;
}

.similar-cover {
  width: 80px;
  height: 60px;
  border-radius: 4px;
  flex-shrink: 0;
}

.similar-info {
  flex: 1;
  min-width: 0;
}

.similar-title {
  margin: 0 0 4px 0;
  font-size: 14px;
  color: #333;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.similar-likes {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
  color: #999;
}

.comment-section {
  border-top: 1px solid #eee;
  padding-top: 20px;
}

.comment-section h4 {
  margin: 0 0 15px 0;
  font-size: 16px;
  color: #333;
}

.comment-input {
  margin-bottom: 20px;
}

.comment-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 10px;
}

.comments-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.comment-item {
  padding: 15px;
  border-radius: 6px;
  background: #f8f9fa;
}

.comment-header {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
}

.comment-user {
  display: flex;
  flex-direction: column;
}

.username {
  font-weight: 600;
  font-size: 14px;
  color: #333;
}

.comment-time {
  font-size: 12px;
  color: #999;
}

.comment-content {
  margin-bottom: 10px;
  color: #333;
  line-height: 1.5;
}

.comment-footer {
  display: flex;
  gap: 15px;
}

.comment-footer .el-button {
  padding: 0;
  height: auto;
}

.comment-footer .el-icon.liked {
  color: #e6a23c;
}

.no-comments {
  padding: 20px 0;
}

/* 发布作品弹窗样式 */
:deep(.publish-work-dialog) {
  max-width: 800px;
}

.publish-form-simple {
  padding: 10px 0;
}

.upload-demo {
  width: 100%;
}

.cover-preview-wrapper {
  position: relative;
  width: 100%;
  height: 200px;
}

.cover-preview {
  width: 100%;
  height: 100%;
  border-radius: 8px;
}

.cover-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: white;
  border-radius: 8px;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.cover-overlay:hover {
  opacity: 1;
}

.cover-overlay .el-icon {
  font-size: 32px;
  margin-bottom: 8px;
}

.upload-placeholder {
  padding: 40px 0;
}

.upload-icon {
  font-size: 48px;
  color: #409eff;
  margin-bottom: 16px;
}

.upload-text {
  font-size: 16px;
  color: #333;
  margin-bottom: 8px;
}

.upload-hint {
  font-size: 12px;
  color: #999;
}

.publish-settings {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.setting-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.setting-label {
  min-width: 70px;
  color: #666;
  font-size: 14px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 响应式调整 */
@media (max-width: 1200px) {
  .detail-content-wrapper {
    grid-template-columns: 1fr;
    gap: 20px;
  }
  
  .detail-left {
    order: 2;
  }
  
  .detail-right {
    order: 1;
  }
}

@media (max-width: 768px) {
  .card-header {
    flex-direction: column;
    align-items: stretch;
    gap: 10px;
  }
  
  .section-controls {
    justify-content: space-between;
  }
  
  .publish-btn {
    margin-left: 0;
  }
  
  .filter-area {
    flex-direction: column;
    gap: 10px;
  }
  
  .filter-group {
    justify-content: space-between;
  }
  
  .filter-select {
    flex: 1;
  }
  
  .publish-grid {
    grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
    gap: 10px;
    max-height: none;
  }
  
  .publish-cover {
    height: 120px;
  }
  
  .publish-info {
    padding: 8px;
  }
  
  .publish-title {
    font-size: 13px;
  }
  
  .publish-meta,
  .publish-stats {
    font-size: 10px;
  }
  
  .info-grid {
    grid-template-columns: 1fr;
  }
  
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  :deep(.work-detail-dialog),
  :deep(.publish-work-dialog) {
    width: 95% !important;
    margin-top: 5vh !important;
  }
}
</style>