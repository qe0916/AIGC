<template>
  <div class="bg-white rounded-lg shadow-sm border border-gray-100 min-h-[600px]">
    <!-- 顶部操作区 -->
    <div class="p-6 border-b border-gray-100">
      <div class="flex flex-col md:flex-row md:items-center md:justify-between gap-4">
        <h3 class="text-xl font-semibold text-gray-800">教学资源管理</h3>
        
        <!-- 标签页：上传资源 / 资源引用记录 -->
        <el-tabs v-model="activeTab" type="card" class="w-full md:w-auto" @tab-change="handleTabChange">
          <el-tab-pane label="上传资源" name="upload"></el-tab-pane>
          <el-tab-pane label="资源引用记录" name="reference"></el-tab-pane>
        </el-tabs>
      </div>

      <!-- 上传资源区域 -->
      <div v-if="activeTab === 'upload'">
        <div class="flex flex-wrap gap-3 mt-4">
          <el-select
            v-model="resourceCourseFilter"
            placeholder="选择课程"
            class="w-[180px]"
          >
            <el-option label="全部课程" value=""></el-option>
            <el-option v-for="course in courses" :key="course.id" :label="course.name" :value="course.id"></el-option>
          </el-select>
          
          <el-button type="primary" icon="el-icon-folder-add">
            新建分组
          </el-button>
          
          <el-button type="default" icon="el-icon-delete" :disabled="selectedResources.length === 0">
            批量删除
          </el-button>
          
          <el-button type="default" icon="el-icon-check" :disabled="selectedResources.length === 0">
            批量发布
          </el-button>
          
          <!-- 资源类型上传按钮 -->
          <el-dropdown split-button type="primary" icon="el-icon-upload">
            上传资源
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="openUploadModal('media')">
                  <i class="el-icon-file-text mr-2"></i>媒体资源
                </el-dropdown-item>
                <el-dropdown-item @click="openUploadModal('simulation')">
                  <i class="el-icon-cpu mr-2"></i>仿真资源
                </el-dropdown-item>
                <el-dropdown-item @click="openUploadModal('3d')">
                  <i class="el-icon-data-analysis mr-2"></i>3D资源
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
        
        <!-- 资源类型筛选 -->
        <div class="mt-6">
          <el-radio-group v-model="activeResourceType" class="flex flex-wrap gap-2">
            <el-radio-button label="all" class="px-4">全部资源</el-radio-button>
            <el-radio-button label="media" class="px-4">媒体资源</el-radio-button>
            <el-radio-button label="simulation" class="px-4">仿真资源</el-radio-button>
            <el-radio-button label="3d" class="px-4">3D资源</el-radio-button>
          </el-radio-group>
          
          <!-- 媒体资源子类型筛选 -->
          <div v-if="activeResourceType === 'media'" class="mt-3 flex flex-wrap gap-2">
            <el-tag
              v-for="subType in mediaSubTypes"
              :key="subType"
              :type="activeMediaSubType === subType ? 'primary' : ''"
              @click="activeMediaSubType = subType"
              class="cursor-pointer"
            >
              {{ subTypeMap[subType] }}
            </el-tag>
          </div>
        </div>
        
        <!-- 搜索框 -->
        <div class="mt-4">
          <el-input
            v-model="resourceSearch"
            placeholder="搜索资源名称"
            prefix="el-icon-search"
            class="w-64"
          ></el-input>
        </div>
      </div>
    </div>
    
    <!-- 内容区域 -->
    <div class="p-6">
      <!-- 上传资源列表 -->
      <div v-if="activeTab === 'upload'">
        <!-- 资源分组 -->
        <div class="mb-6">
          <el-collapse v-model="activeGroups" @change="handleCollapseChange">
            <el-collapse-item title="默认分组 ({{ filteredResources.length }})" name="default">
              <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-4 mt-4">
                <el-card
                  v-for="resource in filteredResources"
                  :key="resource.id"
                  class="overflow-hidden hover:shadow-md transition-shadow cursor-pointer group"
                  @click="handleResourceClick(resource)"
                >
                  <div class="relative h-40 bg-gray-50">
                    <img :src="resource.cover" alt="资源封面" class="w-full h-full object-cover">
                    <el-tag :type="resource.status === 'published' ? 'success' : 'info'" class="absolute top-2 right-2">
                      {{ resource.status === 'published' ? '已发布' : '未发布' }}
                    </el-tag>
                    <div class="absolute top-2 left-2">
                      <el-checkbox 
                        v-model="resource.checked" 
                        @change="handleResourceCheck(resource)"
                        class="opacity-0 group-hover:opacity-100 transition-opacity"
                      ></el-checkbox>
                    </div>
                    <!-- 资源类型标签 -->
                    <el-tag 
                      :type="getResourceTypeTagType(resource.subType || resource.type)"
                      class="absolute bottom-2 left-2"
                    >
                      {{ resource.subType ? subTypeMap[resource.subType] : typeMap[resource.type] }}
                    </el-tag>
                  </div>
                  
                  <div class="p-3">
                    <div class="flex items-center mb-2">
                      <i class="el-icon-{{getResourceIconClass(resource.subType || resource.type)}} mr-2 text-gray-500"></i>
                      <h5 class="font-medium text-sm line-clamp-1">{{ resource.name }}</h5>
                    </div>
                    <div class="flex justify-between items-center text-xs text-gray-500">
                      <span>{{ resource.size }}</span>
                      <span>{{ resource.uploadTime }}</span>
                    </div>
                    <div class="mt-2 text-xs text-gray-500">
                      {{ resource.courseName }}
                    </div>
                  </div>
                </el-card>
              </div>
              
              <div v-if="filteredResources.length === 0" class="py-12 text-center">
                <el-empty description="该分组下暂无资源" />
                <el-button 
                  type="primary" 
                  icon="el-icon-upload" 
                  size="small" 
                  class="mt-4"
                  @click="openUploadModal('media')"
                >
                  上传资源
                </el-button>
              </div>
            </el-collapse-item>
          </el-collapse>
        </div>
      </div>
      
      <!-- 资源引用记录 -->
      <div v-if="activeTab === 'reference'">
        <div class="bg-gray-50 p-4 rounded-lg mb-4">
          <el-select
            v-model="referenceCourseFilter"
            placeholder="选择课程"
            class="w-[200px]"
          >
            <el-option label="全部课程" value=""></el-option>
            <el-option v-for="course in courses" :key="course.id" :label="course.name" :value="course.id"></el-option>
          </el-select>
        </div>
        
        <el-table 
          :data="filteredReferenceRecords" 
          border 
          style="width: 100%"
          :header-cell-style="{background: '#f8f9fa', fontWeight: '600'}"
        >
          <el-table-column prop="resourceName" label="资源名称" min-width="200"></el-table-column>
          <el-table-column 
            prop="resourceType" 
            label="资源类型" 
            width="120"
            :formatter="formatResourceType"
          ></el-table-column>
          <el-table-column prop="courseName" label="引用课程" width="180"></el-table-column>
          <el-table-column prop="referenceTime" label="引用时间" width="180"></el-table-column>
          <el-table-column prop="referenceUser" label="引用者" width="120"></el-table-column>
          <el-table-column label="操作" width="120">
            <template #default="scope">
              <el-button type="text" @click="viewResourceReference(scope.row)">查看</el-button>
            </template>
          </el-table-column>
        </el-table>
        
        <div v-if="filteredReferenceRecords.length === 0" class="py-12 text-center">
          <el-empty description="暂无资源引用记录" />
        </div>
      </div>
    </div>
    
    <!-- 上传资源弹窗 -->
    <el-dialog v-model="uploadModalVisible" :title="uploadModalTitle" width="700px">
      <el-form :model="uploadForm" label-width="120px" label-position="left">
        <el-form-item label="资源名称" prop="name">
          <el-input v-model="uploadForm.name" placeholder="请输入资源名称"></el-input>
        </el-form-item>
        <el-form-item label="所属课程" prop="courseId">
          <el-select v-model="uploadForm.courseId" placeholder="请选择课程">
            <el-option v-for="course in courses" :key="course.id" :label="course.name" :value="course.id"></el-option>
          </el-select>
        </el-form-item>
        
        <!-- 媒体资源专属字段 -->
        <div v-if="uploadModalType === 'media'">
          <el-form-item label="媒体类型" prop="subType">
            <el-select v-model="uploadForm.subType" placeholder="请选择媒体类型">
              <el-option 
                v-for="subType in mediaSubTypes" 
                :key="subType" 
                :label="subTypeMap[subType]" 
                :value="subType"
              ></el-option>
            </el-select>
          </el-form-item>
          
          <el-form-item label="资源文件" v-if="uploadForm.subType !== 'link'">
            <el-upload
              class="upload-demo"
              action="#"
              :file-list="uploadFileList"
              :before-upload="handleSpecificFileUpload"
              :on-success="handleFileUploadSuccess"
            >
              <el-button type="primary">点击上传</el-button>
              <template #tip>
                <div class="el-upload__tip">
                  {{ getMediaUploadTip(uploadForm.subType) }}
                </div>
              </template>
            </el-upload>
          </el-form-item>
          
          <el-form-item label="资源外链" v-if="uploadForm.subType === 'link'">
            <el-input v-model="uploadForm.link" placeholder="请输入资源外链地址"></el-input>
          </el-form-item>
        </div>
        
        <!-- 仿真资源专属字段 -->
        <div v-if="uploadModalType === 'simulation'">
          <el-form-item label="仿真文件">
            <el-upload
              class="upload-demo"
              action="#"
              :file-list="uploadFileList"
              :before-upload="(file) => file.type === 'application/zip'"
            >
              <el-button type="primary">上传仿真包(zip)</el-button>
              <template #tip>
                <div class="el-upload__tip">仅支持zip格式压缩包，包含仿真配置文件</div>
              </template>
            </el-upload>
          </el-form-item>
          <el-form-item label="仿真介绍">
            <el-input v-model="uploadForm.simulationDesc" type="textarea" :rows="3"></el-input>
          </el-form-item>
        </div>
        
        <!-- 3D资源专属字段 -->
        <div v-if="uploadModalType === '3d'">
          <el-form-item label="3D模型文件">
            <el-upload
              class="upload-demo"
              action="#"
              :file-list="uploadFileList"
              :before-upload="(file) => ['glb', 'gltf'].includes(file.name.split('.').pop())"
            >
              <el-button type="primary">上传3D模型文件</el-button>
              <template #tip>
                <div class="el-upload__tip">支持glb/gltf格式3D模型文件</div>
              </template>
            </el-upload>
          </el-form-item>
        </div>
      </el-form>
      
      <template #footer>
        <el-button @click="uploadModalVisible = false">取消</el-button>
        <el-button type="primary" @click="submitUploadForm">确认上传</el-button>
      </template>
    </el-dialog>
    
    <!-- 资源详情弹窗 -->
    <el-dialog v-model="resourceDetailVisible" :title="currentResource.name || '资源详情'" width="900px">
      <div v-if="Object.keys(currentResource).length" class="space-y-6">
        <!-- 基础信息 -->
        <div class="flex flex-col md:flex-row gap-6">
          <div class="md:w-1/3">
            <img :src="currentResource.cover" alt="资源封面" class="w-full h-64 object-cover rounded">
            <div class="mt-4 flex gap-2">
              <el-button type="primary" icon="el-icon-download" class="flex-1" @click="downloadResource">
                下载资源
              </el-button>
              <el-button type="default" icon="el-icon-share" class="flex-1">
                分享资源
              </el-button>
            </div>
          </div>
          
          <div class="md:w-2/3 space-y-3">
            <el-descriptions column="2" border>
              <el-descriptions-item label="资源名称">{{ currentResource.name || '-' }}</el-descriptions-item>
              <el-descriptions-item label="资源类型">
                {{ formatResourceType({resourceType: currentResource.type, subType: currentResource.subType}) }}
              </el-descriptions-item>
              <el-descriptions-item label="文件格式">{{ currentResource.format || '-' }}</el-descriptions-item>
              <el-descriptions-item label="文件大小">{{ currentResource.size || '-' }}</el-descriptions-item>
              <el-descriptions-item label="所属课程">{{ currentResource.courseName || '-' }}</el-descriptions-item>
              <el-descriptions-item label="上传时间">{{ currentResource.uploadTime || '-' }}</el-descriptions-item>
              <el-descriptions-item label="资源状态" :span="2">
                <el-tag :type="currentResource.status === 'published' ? 'success' : 'info'">
                  {{ currentResource.status === 'published' ? '已发布' : '未发布' }}
                </el-tag>
              </el-descriptions-item>
            </el-descriptions>
            
            <!-- 仿真资源专属信息 -->
            <div v-if="currentResource.type === 'simulation'" class="mt-4 p-4 bg-gray-50 rounded-lg">
              <h4 class="font-medium mb-2">仿真信息</h4>
              <p class="text-gray-700">{{ currentResource.simulationDesc || '暂无仿真介绍' }}</p>
              <div class="mt-4 grid grid-cols-2 gap-3">
                <div class="flex items-center gap-2 p-2 bg-white rounded">
                  <i class="el-icon-user text-primary"></i>
                  <span>使用人数：{{ currentResource.simulationUsage || 0 }}</span>
                </div>
                <div class="flex items-center gap-2 p-2 bg-white rounded">
                  <i class="el-icon-star text-yellow-400"></i>
                  <span>平均得分：{{ currentResource.simulationScore || '0.0' }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 资源预览 -->
        <div class="border-t pt-6">
          <h4 class="font-medium mb-4">资源预览</h4>
          <div class="p-4 bg-gray-50 rounded-lg min-h-[400px] flex items-center justify-center">
            <!-- 媒体资源预览 -->
            <div v-if="currentResource.type === 'media'">
              <div v-if="currentResource.subType === 'document'">
                <div class="text-center">
                  <i class="el-icon-file-text text-6xl text-gray-400"></i>
                  <p class="mt-2 text-gray-500">文档在线预览（支持PDF/Word/PPT）</p>
                  <el-button type="primary" size="small" class="mt-4">打开预览</el-button>
                </div>
              </div>
              
              <div v-if="currentResource.subType === 'image'">
                <img :src="currentResource.cover" alt="图片预览" class="max-h-[400px] object-contain rounded">
              </div>
              
              <div v-if="currentResource.subType === 'video'">
                <div class="aspect-video w-full bg-black rounded overflow-hidden flex items-center justify-center">
                  <i class="el-icon-video-play text-6xl text-white"></i>
                </div>
                <el-button type="primary" size="small" class="mt-4">播放视频</el-button>
              </div>
              
              <div v-if="currentResource.subType === 'audio'">
                <div class="w-1/2 mx-auto bg-white p-4 rounded-lg flex items-center gap-3">
                  <i class="el-icon-microphone text-4xl text-primary"></i>
                  <div class="flex-1">
                    <div class="flex justify-between items-center">
                      <span class="font-medium">{{ currentResource.name }}</span>
                      <span class="text-sm text-gray-500">03:45</span>
                    </div>
                    <el-slider v-model="audioProgress" class="mt-2"></el-slider>
                    <div class="flex justify-between items-center mt-2">
                      <el-button type="text" icon="el-icon-play" size="small"></el-button>
                      <el-button type="text" icon="el-icon-volume-up" size="small"></el-button>
                    </div>
                  </div>
                </div>
              </div>
              
              <div v-if="currentResource.subType === 'link'">
                <div class="bg-white p-6 rounded-lg text-center">
                  <i class="el-icon-link text-4xl text-primary mb-2"></i>
                  <p class="font-medium mb-2">{{ currentResource.name }}</p>
                  <p class="text-gray-500 mb-4">{{ currentResource.link }}</p>
                  <el-button type="primary" @click="window.open(currentResource.link, '_blank')">
                    打开链接
                  </el-button>
                </div>
              </div>
            </div>
            
            <!-- 仿真资源预览 -->
            <div v-if="currentResource.type === 'simulation'">
              <div class="text-center">
                <i class="el-icon-cpu text-6xl text-gray-400"></i>
                <p class="mt-2 text-gray-500">仿真资源在线运行环境</p>
                <el-button type="primary" size="small" class="mt-4">启动仿真</el-button>
              </div>
            </div>
            
            <!-- 3D资源预览 -->
            <div v-if="currentResource.type === '3d'">
              <div class="w-full h-[400px] bg-white rounded-lg border border-gray-200 flex items-center justify-center">
                <div class="text-center">
                  <i class="el-icon-data-analysis text-6xl text-gray-400"></i>
                  <p class="mt-2 text-gray-500">3D模型在线查看（支持旋转/缩放）</p>
                  <div class="mt-4 flex gap-2 justify-center">
                    <el-button type="default" icon="el-icon-refresh-left" size="small">旋转</el-button>
                    <el-button type="default" icon="el-icon-zoom-in" size="small">放大</el-button>
                    <el-button type="default" icon="el-icon-zoom-out" size="small">缩小</el-button>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 默认预览 -->
            <div v-else class="text-center">
              <i class="el-icon-file text-6xl text-gray-400"></i>
              <p class="mt-2 text-gray-500">暂无预览内容</p>
            </div>
          </div>
        </div>
        
        <!-- 数据统计（仿真/3D资源） -->
        <div v-if="['simulation', '3d'].includes(currentResource.type)" class="border-t pt-6">
          <h4 class="font-medium mb-4">数据统计</h4>
          <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
            <div class="bg-white p-4 rounded-lg border border-gray-200">
              <h5 class="font-medium mb-3">使用趋势</h5>
              <div class="h-48 bg-gray-50 rounded flex items-center justify-center">
                <i class="el-icon-pie-chart text-4xl text-gray-400"></i>
              </div>
            </div>
            <div class="bg-white p-4 rounded-lg border border-gray-200">
              <h5 class="font-medium mb-3">得分分布</h5>
              <div class="h-48 bg-gray-50 rounded flex items-center justify-center">
                <i class="el-icon-bar-chart text-4xl text-gray-400"></i>
              </div>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 空状态 -->
      <div v-else class="py-12 text-center">
        <el-empty description="暂无资源信息" />
      </div>
      
      <template #footer>
        <el-button @click="resourceDetailVisible = false">关闭</el-button>
        <el-button 
          type="primary" 
          @click="toggleResourcePublish"
          :disabled="!Object.keys(currentResource).length"
        >
          {{ currentResource.status === 'published' ? '取消发布' : '发布' }}
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue';
import { ElMessage } from 'element-plus';

// 接收props
const props = defineProps({
  courseResources: {
    type: Array,
    default: () => []
  },
  courses: {
    type: Array,
    default: () => []
  }
});

// 状态管理（所有状态初始化明确）
const activeTab = ref('upload');
const activeResourceType = ref('all');
const mediaSubTypes = ref(['document', 'image', 'video', 'audio', 'link']);
const subTypeMap = ref({
  document: '文档',
  image: '图片',
  video: '视频',
  audio: '音频',
  link: '外链'
});
const typeMap = ref({
  media: '媒体资源',
  simulation: '仿真资源',
  '3d': '3D资源'
});
const activeMediaSubType = ref('');
const resourceSearch = ref('');
const resourceCourseFilter = ref('');
const selectedResources = ref([]);
const uploadFileList = ref([]);
const activeGroups = ref(['default']);
const resourceDetailVisible = ref(false);
const currentResource = ref({}); // 空对象初始化
const uploadModalVisible = ref(false);
const uploadModalType = ref('media');
const uploadModalTitle = ref('上传媒体资源');
const uploadForm = ref({
  name: '',
  courseId: '',
  subType: 'document',
  link: '',
  simulationDesc: ''
});
const referenceCourseFilter = ref('');
const audioProgress = ref(0);

// 模拟资源引用记录（确保结构完整）
const referenceRecords = ref([
  {
    id: 1,
    resourceId: 1,
    resourceName: '第2章 Android应用的界面编程',
    resourceType: 'media',
    subType: 'document',
    courseId: '1', // 与course.id类型一致（字符串）
    courseName: 'AIGC基础课程-第1期',
    referenceTime: '2025-10-20 14:30',
    referenceUser: '张三'
  },
  {
    id: 2,
    resourceId: 3,
    resourceName: '神经网络3D模型',
    resourceType: '3d',
    courseId: '2', // 与course.id类型一致（字符串）
    courseName: 'AI视频创作指南',
    referenceTime: '2025-10-21 09:15',
    referenceUser: '李四'
  }
]);

// 组件挂载时初始化（关键修复）
onMounted(() => {
  // 确保所有状态初始化完成
  activeTab.value = 'upload';
  activeResourceType.value = 'all';
  // 修复资源数据结构（确保每个资源都有必要字段）
  props.courseResources.forEach(resource => {
    if (!resource.hasOwnProperty('checked')) resource.checked = false;
    if (!resource.hasOwnProperty('subType')) resource.subType = '';
    if (!resource.hasOwnProperty('type')) resource.type = 'media';
  });
});

// 组件卸载时清理状态（关键修复）
onUnmounted(() => {
  activeTab.value = 'upload';
  activeResourceType.value = 'all';
  activeMediaSubType.value = '';
  resourceSearch.value = '';
  resourceCourseFilter.value = '';
  selectedResources.value = [];
  uploadFileList.value = [];
  activeGroups.value = ['default'];
  resourceDetailVisible.value = false;
  currentResource.value = {};
  uploadModalVisible.value = false;
  uploadForm.value = {
    name: '',
    courseId: '',
    subType: 'document',
    link: '',
    simulationDesc: ''
  };
  referenceCourseFilter.value = '';
  audioProgress.value = 0;
});

// 计算属性：筛选资源（增加容错）
const filteredResources = computed(() => {
  return (props.courseResources || []).filter(resource => {
    try {
      // 类型筛选
      if (activeResourceType.value !== 'all' && resource.type !== activeResourceType.value) return false;
      // 媒体子类型筛选
      if (activeResourceType.value === 'media' && activeMediaSubType.value && resource.subType !== activeMediaSubType.value) return false;
      // 关键词筛选
      if (resourceSearch.value && !resource.name.includes(resourceSearch.value)) return false;
      // 课程筛选
      if (resourceCourseFilter.value && resource.courseId !== resourceCourseFilter.value) return false;
      return true;
    } catch (e) {
      console.error('筛选资源出错：', e);
      return false;
    }
  });
});

// 计算属性：筛选引用记录（增加容错）
const filteredReferenceRecords = computed(() => {
  return (referenceRecords.value || []).filter(record => {
    try {
      if (referenceCourseFilter.value && record.courseId !== referenceCourseFilter.value) return false;
      return true;
    } catch (e) {
      console.error('筛选引用记录出错：', e);
      return false;
    }
  });
});

// 方法：标签页切换时强制刷新（关键修复）
const handleTabChange = (tabName) => {
  activeTab.value = tabName;
  // 切换标签时重新渲染组件（解决DOM不更新问题）
  setTimeout(() => {
    window.dispatchEvent(new Event('resize'));
  }, 100);
};

// 方法：折叠面板切换时强制刷新
const handleCollapseChange = () => {
  setTimeout(() => {
    window.dispatchEvent(new Event('resize'));
  }, 100);
};

// 方法：上传资源弹窗
const openUploadModal = (type) => {
  uploadModalType.value = type;
  uploadModalTitle.value = `上传${typeMap.value[type] || '媒体'}资源`;
  uploadForm.value = {
    name: '',
    courseId: resourceCourseFilter.value || '',
    subType: 'document',
    link: '',
    simulationDesc: ''
  };
  uploadFileList.value = [];
  uploadModalVisible.value = true;
};

// 方法：提交上传表单
const submitUploadForm = () => {
  if (!uploadForm.value.name || !uploadForm.value.courseId) {
    ElMessage.warning('请填写资源名称和所属课程');
    return;
  }
  
  const newResource = {
    id: (props.courseResources || []).length + 1,
    name: uploadForm.value.name,
    type: uploadModalType.value,
    subType: uploadModalType.value === 'media' ? uploadForm.value.subType : '',
    format: uploadFileList.value[0]?.name.split('.').pop() || (uploadForm.value.subType === 'link' ? 'link' : 'file'),
    size: uploadFileList.value[0] ? formatFileSize(uploadFileList.value[0].size) : '0KB',
    uploadTime: new Date().toLocaleDateString(),
    status: 'unpublished',
    courseId: uploadForm.value.courseId,
    courseName: props.courses.find(c => c.id === uploadForm.value.courseId)?.name || '',
    cover: `https://picsum.photos/200/150?random=${(props.courseResources || []).length + 20}`,
    link: uploadForm.value.link || '',
    simulationDesc: uploadForm.value.simulationDesc || '',
    checked: false
  };
  
  props.courseResources.unshift(newResource);
  uploadModalVisible.value = false;
  ElMessage.success('资源上传成功');
};

// 方法：资源操作
const handleResourceCheck = (resource) => {
  resource.checked = !resource.checked;
  
  if (resource.checked) {
    selectedResources.value.push(resource);
  } else {
    selectedResources.value = selectedResources.value.filter(r => r.id !== resource.id);
  }
};

const handleResourceClick = (resource) => {
  currentResource.value = { ...resource };
  resourceDetailVisible.value = true;
};

const toggleResourcePublish = () => {
  if (!Object.keys(currentResource.value).length) return;
  
  const newStatus = currentResource.value.status === 'published' ? 'unpublished' : 'published';
  currentResource.value.status = newStatus;
  
  // 更新原数据
  const index = (props.courseResources || []).findIndex(r => r.id === currentResource.value.id);
  if (index > -1) {
    props.courseResources[index].status = newStatus;
  }
  
  ElMessage.success(`资源已${newStatus === 'published' ? '发布' : '取消发布'}`);
  resourceDetailVisible.value = false;
};

const downloadResource = () => {
  if (!currentResource.value.name) return;
  ElMessage.success(`开始下载：${currentResource.value.name}`);
};

const viewResourceReference = (record) => {
  ElMessage.info(`查看资源“${record.resourceName}”的引用详情`);
};

// 方法：文件上传
const handleSpecificFileUpload = (file) => {
  const subType = uploadForm.value.subType;
  const allowedTypes = {
    document: ['application/pdf', 'application/msword', 'application/vnd.openxmlformats-officedocument.wordprocessingml.document', 'application/vnd.ms-powerpoint', 'application/vnd.openxmlformats-officedocument.presentationml.presentation'],
    image: ['image/jpeg', 'image/png', 'image/gif'],
    video: ['video/mp4', 'video/quicktime'],
    audio: ['audio/mpeg', 'audio/wav']
  };
  
  if (!allowedTypes[subType]?.some(type => file.type.startsWith(type))) {
    ElMessage.error(`不支持该${subTypeMap.value[subType]}类型`);
    return false;
  }
  
  return true;
};

const handleFileUploadSuccess = (response, file) => {
  uploadFileList.value.push({
    name: file.name,
    url: URL.createObjectURL(file)
  });
};

// 工具函数：格式化文件大小
const formatFileSize = (bytes) => {
  if (bytes === 0) return '0 Bytes';
  const k = 1024;
  const sizes = ['Bytes', 'KB', 'MB', 'GB'];
  const i = Math.floor(Math.log(bytes) / Math.log(k));
  return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i];
};

// 工具函数：获取资源图标类名
const getResourceIconClass = (type) => {
  switch (type) {
    case 'document': return 'file-text';
    case 'image': return 'picture';
    case 'video': return 'video-play';
    case 'audio': return 'headset';
    case 'link': return 'link';
    case 'simulation': return 'cpu';
    case '3d': return 'data-analysis';
    default: return 'file-text';
  }
};

// 工具函数：获取资源类型标签样式
const getResourceTypeTagType = (type) => {
  switch (type) {
    case 'document': return 'info';
    case 'image': return 'success';
    case 'video': return 'warning';
    case 'audio': return 'primary';
    case 'link': return 'danger';
    case 'simulation': return 'primary';
    case '3d': return 'warning';
    default: return '';
  }
};

// 工具函数：获取媒体上传提示
const getMediaUploadTip = (subType) => {
  const tips = {
    document: '支持PDF/Word/PPT格式文件，单个文件不超过50MB',
    image: '支持JPG/PNG/GIF格式图片，单个文件不超过10MB',
    video: '支持MP4格式视频，单个文件不超过200MB',
    audio: '支持MP3/WAV格式音频，单个文件不超过50MB'
  };
  return tips[subType] || '';
};

// 工具函数：格式化资源类型（增加容错）
const formatResourceType = (row) => {
  try {
    return row.subType ? subTypeMap.value[row.subType] : typeMap.value[row.resourceType] || '未知类型';
  } catch (e) {
    return '未知类型';
  }
};
</script>

<style scoped>
:deep(.el-collapse-item__content) {
  padding-bottom: 20px;
}

:deep(.el-radio-button) {
  margin-right: 8px;
}

:deep(.el-descriptions__label) {
  font-weight: 500;
}

:deep(.el-dropdown-menu__item) {
  display: flex;
  align-items: center;
}

/* 修复卡片布局错乱 */
:deep(.el-card) {
  height: 100%;
  display: flex;
  flex-direction: column;
}

:deep(.el-card__body) {
  flex: 1;
  display: flex;
  flex-direction: column;
}
</style>