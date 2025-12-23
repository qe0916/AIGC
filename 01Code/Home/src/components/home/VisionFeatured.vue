<template>
  <div class="works-page min-h-screen bg-gray-50">
    <!-- 顶部导航 -->
    <nav class="bg-white shadow-sm border-b">
      <div class="container mx-auto px-4">
        <div class="flex justify-center items-center h-16">
          <h1 class="text-2xl font-bold text-gray-900">AI创作平台</h1>
        </div>
      </div>
    </nav>

    <!-- 二级导航：作品/模型/工作流/笔记 -->
    <div class="bg-white shadow-sm border-b">
      <div class="container mx-auto px-4">
        <div class="flex justify-center items-center h-14">
          <div class="flex items-center space-x-8">
            <button
              v-for="nav in navigationTabs"
              :key="nav.id"
              @click="selectNavTab(nav.id)"
              class="px-4 py-2 rounded-lg text-sm font-medium transition-colors relative"
              :class="activeNavTab === nav.id 
                ? 'text-green-600 font-semibold' 
                : 'text-gray-600 hover:text-gray-900 hover:bg-gray-50'"
            >
              {{ nav.name }}
              <!-- 活动指示器 -->
              <div 
                v-if="activeNavTab === nav.id"
                class="absolute bottom-0 left-0 right-0 h-0.5 bg-green-600 rounded-full"
              ></div>
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- 作品页面主内容（仅在当前导航为works时显示） -->
    <div v-if="activeNavTab === 'works'" class="container mx-auto px-4 py-6">
      <!-- 分类标签 -->
      <div class="mb-6">
        <div class="flex items-center justify-between mb-4">
          <h2 class="text-xl font-semibold text-gray-900">用户作品</h2>
          <div class="text-sm text-gray-500">
            共 {{ totalWorks }} 个作品
          </div>
        </div>
        
        <!-- 作品分类导航 -->
        <div class="flex flex-wrap gap-2 mb-4">
          <button
            v-for="category in workCategories"
            :key="category.id"
            @click="selectCategory(category.id)"
            class="px-4 py-2 rounded-full text-sm font-medium transition-colors"
            :class="activeCategory === category.id 
              ? 'bg-green-600 text-white' 
              : 'bg-gray-100 text-gray-700 hover:bg-gray-200'"
          >
            {{ category.name }}
          </button>
        </div>
      </div>

      <!-- 筛选和排序栏 -->
      <div class="bg-white rounded-xl shadow-sm p-4 mb-6">
        <div class="flex flex-wrap items-center justify-between gap-4">
          <!-- 左侧留空，确保右侧内容靠右 -->
          <div></div>

          <!-- 右侧：筛选 + 排序并排 -->
          <div class="flex items-center gap-3">
            <!-- 筛选按钮 -->
            <div class="relative">
              <button
                @click="showWorkFilter = !showWorkFilter"
                class="flex items-center gap-2 px-4 py-2 bg-gray-100 rounded-lg text-sm text-gray-700 hover:bg-gray-200 transition-colors"
              >
                筛选
                <svg class="w-4 h-4" :class="{ 'rotate-180': showWorkFilter }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/>
                </svg>
              </button>

              <!-- 作品页面筛选下拉框 -->
              <div
                v-if="showWorkFilter && activeNavTab === 'works'"
                class="absolute right-0 mt-2 w-72 bg-white border rounded-lg shadow-lg p-4 z-20"
              >
                <!-- 作品类型 -->
                <div class="mb-4">
                  <div class="text-xs text-gray-500 mb-2">作品类型</div>
                  <div class="flex flex-wrap gap-2">
                    <button
                      v-for="type in workTypes"
                      :key="type.value"
                      @click="workFilters.type = type.value"
                      class="px-3 py-1.5 text-sm rounded border transition-colors whitespace-nowrap"
                      :class="workFilters.type === type.value
                        ? 'bg-green-600 text-white border-green-600'
                        : 'bg-gray-50 text-gray-700 hover:bg-gray-100'"
                    >
                      {{ type.label }}
                    </button>
                  </div>
                </div>

                <!-- 创作工具 -->
                <div class="mb-4">
                  <div class="text-xs text-gray-500 mb-2">创作工具</div>
                  <div class="flex flex-wrap gap-2">
                    <button
                      v-for="tool in creationTools"
                      :key="tool.value"
                      @click="workFilters.tool = tool.value"
                      class="px-3 py-1.5 text-sm rounded border transition-colors whitespace-nowrap"
                      :class="workFilters.tool === tool.value
                        ? 'bg-green-600 text-white border-green-600'
                        : 'bg-gray-50 text-gray-700 hover:bg-gray-100'"
                    >
                      {{ tool.label }}
                    </button>
                  </div>
                </div>

                <!-- 底部操作 -->
                <div class="flex justify-between border-t pt-3">
                  <button
                    @click="resetWorkFilters"
                    class="text-xs text-gray-500 hover:text-gray-700 transition-colors"
                  >
                    重置所有
                  </button>
                  <button
                    @click="showWorkFilter = false"
                    class="text-xs text-green-600 hover:text-green-700 transition-colors"
                  >
                    收起
                  </button>
                </div>
              </div>
            </div>

            <!-- 排序下拉框 -->
            <div class="relative">
              <button
                @click="showSortDropdown = !showSortDropdown"
                class="flex items-center gap-2 px-4 py-2 bg-gray-100 rounded-lg text-sm text-gray-700 hover:bg-gray-200 transition-colors"
              >
                {{ currentSortLabel }}
                <svg class="w-4 h-4" :class="{ 'rotate-180': showSortDropdown }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/>
                </svg>
              </button>

              <!-- 排序下拉菜单 -->
              <div
                v-if="showSortDropdown"
                class="absolute right-0 mt-2 w-24 bg-white border rounded-lg shadow-lg z-20"
              >
                <button
                  v-for="item in sortOptions"
                  :key="item.value"
                  @click="changeSort(item.value)"
                  class="w-full px-3 py-2 text-sm text-left hover:bg-gray-100 transition-colors first:rounded-t-lg last:rounded-b-lg"
                  :class="currentSort === item.value ? 'text-green-600 font-medium' : 'text-gray-700'"
                >
                  {{ item.label }}
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 作品网格布局 -->
      <div 
        ref="worksGrid"
        class="works-grid"
        :class="gridColumns"
      >
        <WorkCard
          v-for="work in displayedWorks"
          :key="work.id"
          :work="work"
          @like="handleLike"
          @collect="handleCollect"
          @quick-copy="handleQuickCopy"
        />
      </div>

      <!-- 加载更多 -->
      <div v-if="hasMore" class="text-center py-8">
        <button
          @click="loadMore"
          class="px-6 py-3 bg-green-600 text-white rounded-lg hover:bg-green-700 transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
          :disabled="loading"
        >
          {{ loading ? '加载中...' : '加载更多' }}
        </button>
      </div>

      <!-- 无限滚动观察器 -->
      <div v-if="useInfiniteScroll" ref="observerTarget" class="h-10"></div>
    </div>

    <!-- 模型页面内容 -->
    <div v-else-if="activeNavTab === 'models'" class="container mx-auto px-4 py-6">
      <!-- 分类标签 -->
      <div class="mb-6">
        <div class="flex items-center justify-between mb-4">
          <h2 class="text-xl font-semibold text-gray-900">AI模型</h2>
          <div class="text-sm text-gray-500">
            共 {{ totalModels }} 个模型
          </div>
        </div>
        
        <!-- 模型分类导航 -->
        <div class="flex flex-wrap gap-2 mb-4">
          <button
            v-for="category in modelCategories"
            :key="category.id"
            @click="selectModelCategory(category.id)"
            class="px-4 py-2 rounded-full text-sm font-medium transition-colors"
            :class="activeModelCategory === category.id 
              ? 'bg-green-600 text-white' 
              : 'bg-gray-100 text-gray-700 hover:bg-gray-200'"
          >
            {{ category.name }}
          </button>
        </div>
      </div>

      <!-- 筛选和排序栏 -->
      <div class="bg-white rounded-xl shadow-sm p-4 mb-6">
        <div class="flex flex-wrap items-center justify-between gap-4">
          <!-- 左侧留空，确保右侧内容靠右 -->
          <div></div>

          <!-- 右侧：筛选 + 排序并排 -->
          <div class="flex items-center gap-3">
            <!-- 筛选按钮 -->
            <div class="relative">
              <button
                @click="showModelFilter = !showModelFilter"
                class="flex items-center gap-2 px-4 py-2 bg-gray-100 rounded-lg text-sm text-gray-700 hover:bg-gray-200 transition-colors"
              >
                筛选
                <svg class="w-4 h-4" :class="{ 'rotate-180': showModelFilter }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/>
                </svg>
              </button>

              <!-- 模型页面筛选下拉框（简化为指定的子标签） -->
              <div
                v-if="showModelFilter && activeNavTab === 'models'"
                class="absolute right-0 mt-2 w-72 bg-white border rounded-lg shadow-lg p-4 z-20"
              >
                <!-- 模型类型 -->
                <div class="mb-4">
                  <div class="text-xs text-gray-500 mb-2">模型类型</div>
                  <div class="flex flex-wrap gap-2">
                    <button
                      v-for="type in simplifiedModelTypeOptions"
                      :key="type.value"
                      @click="modelFilters.modelType = type.value"
                      class="px-3 py-1.5 text-sm rounded border transition-colors whitespace-nowrap"
                      :class="modelFilters.modelType === type.value
                        ? 'bg-green-600 text-white border-green-600'
                        : 'bg-gray-50 text-gray-700 hover:bg-gray-100'"
                    >
                      {{ type.label }}
                    </button>
                  </div>
                </div>

                <!-- 基础模型 -->
                <div class="mb-4">
                  <div class="text-xs text-gray-500 mb-2">基础模型</div>
                  <div class="flex flex-wrap gap-2">
                    <button
                      v-for="model in simplifiedBaseModelOptions"
                      :key="model.value"
                      @click="modelFilters.baseModel = model.value"
                      class="px-3 py-1.5 text-sm rounded border transition-colors whitespace-nowrap"
                      :class="modelFilters.baseModel === model.value
                        ? 'bg-green-600 text-white border-green-600'
                        : 'bg-gray-50 text-gray-700 hover:bg-gray-100'"
                    >
                      {{ model.label }}
                    </button>
                  </div>
                </div>

                <!-- 底部操作 -->
                <div class="flex justify-between border-t pt-3">
                  <button
                    @click="resetModelFilters"
                    class="text-xs text-gray-500 hover:text-gray-700 transition-colors"
                  >
                    重置所有
                  </button>
                  <button
                    @click="showModelFilter = false"
                    class="text-xs text-green-600 hover:text-green-700 transition-colors"
                  >
                    收起
                  </button>
                </div>
              </div>
            </div>

            <!-- 排序下拉框 -->
            <div class="relative">
              <button
                @click="showSortDropdown = !showSortDropdown"
                class="flex items-center gap-2 px-4 py-2 bg-gray-100 rounded-lg text-sm text-gray-700 hover:bg-gray-200 transition-colors"
              >
                {{ currentSortLabel }}
                <svg class="w-4 h-4" :class="{ 'rotate-180': showSortDropdown }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/>
                </svg>
              </button>

              <!-- 排序下拉菜单 -->
              <div
                v-if="showSortDropdown"
                class="absolute right-0 mt-2 w-24 bg-white border rounded-lg shadow-lg z-20"
              >
                <button
                  v-for="item in sortOptions"
                  :key="item.value"
                  @click="changeSort(item.value)"
                  class="w-full px-3 py-2 text-sm text-left hover:bg-gray-100 transition-colors first:rounded-t-lg last:rounded-b-lg"
                  :class="currentSort === item.value ? 'text-green-600 font-medium' : 'text-gray-700'"
                >
                  {{ item.label }}
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 模型网格布局 -->
      <div 
        class="models-grid"
        :class="gridColumns"
      >
        <div 
          v-for="model in displayedModels"
          :key="model.id"
          class="model-item bg-white rounded-xl shadow-sm overflow-hidden hover:shadow-md transition-all duration-300 group relative"
<<<<<<< HEAD
          @click="goToModelDetail(model.id)" 
          >
=======
        >
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63
          <!-- 模型图片 -->
          <div class="relative aspect-video overflow-hidden">
            <img 
              :src="model.imageUrl" 
              :alt="model.name"
              class="w-full h-full object-cover transition-transform duration-200 group-hover:scale-[1.02]"
            />
            
            <!-- 左上角标签：模型类型和基础模型 -->
            <div class="absolute top-2 left-2 flex flex-col gap-1">
              <span class="px-2 py-1 bg-green-600 text-white text-xs rounded-md">
                {{ getModelTypeLabel(model.type) }}
              </span>
              <span class="px-2 py-1 bg-blue-600 text-white text-xs rounded-md">
                {{ getBaseModelLabel(model.baseModel) }}
              </span>
              <span v-if="model.isNew" class="px-2 py-1 bg-red-500 text-white text-xs rounded-md">
                新
              </span>
            </div>
            
            <!-- 悬停操作按钮 -->
            <div 
              class="absolute inset-0 bg-black/40 flex items-center justify-center gap-1 transition-all duration-150 opacity-0 group-hover:opacity-100"
            >
              <!-- 使用模型按钮 -->
              <button
                @click.stop="handleUseModel(model.id)"
                class="px-2 py-1.5 bg-green-500 text-white text-xs rounded hover:bg-green-600 transition-colors flex items-center gap-1 whitespace-nowrap"
              >
                <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"/>
                </svg>
                使用模型
              </button>
              
              <!-- 去WebUI使用按钮 -->
              <button
                @click.stop="handleUseWebUI(model.id)"
                class="px-2 py-1.5 bg-blue-500 text-white text-xs rounded hover:bg-blue-600 transition-colors flex items-center gap-1 whitespace-nowrap"
              >
                <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 20l4-16m4 4l4 4-4 4M6 16l-4-4 4-4"/>
                </svg>
                去WebUI使用
              </button>
              
              <!-- 收藏按钮 -->
              <button
                @click.stop="handleModelCollect(model.id)"
                class="px-2 py-1.5 bg-white/20 text-white text-xs rounded hover:bg-white/30 transition-colors flex items-center gap-1 whitespace-nowrap"
              >
                <svg class="w-3 h-3" :class="{ 'fill-red-500 text-red-500': model.collected }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z"/>
                </svg>
                {{ model.collected ? '已收藏' : '收藏' }}
              </button>
            </div>
          </div>
          
          <!-- 模型信息 -->
          <div class="p-4">
            <h3 class="font-semibold text-gray-900 line-clamp-1 mb-1">{{ model.name }}</h3>
            <p class="text-sm text-gray-500 mb-2">{{ model.author }}</p>
            <p class="text-xs text-gray-600 line-clamp-2 mb-3">{{ model.description }}</p>
            
            <!-- 模型规格 -->
            <div class="flex flex-wrap gap-1 mb-3">
              <span class="px-2 py-1 bg-gray-100 text-gray-700 text-xs rounded">
                {{ model.version }}
              </span>
              <span class="px-2 py-1 bg-gray-100 text-gray-700 text-xs rounded">
                {{ model.fileSize }}
              </span>
            </div>
            
            <!-- 统计数据 -->
            <div class="flex items-center justify-between text-xs text-gray-500">
              <div class="flex items-center gap-3">
                <!-- 点赞 -->
                <button
                  @click.stop="handleModelLike(model.id)"
                  class="flex items-center gap-1 hover:text-green-600 transition-colors"
                  :class="{ 'text-green-600': model.liked }"
                >
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                      :d="model.liked ? 'M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z' : 'M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z'"
                      :fill="model.liked ? 'currentColor' : 'none'"/>
                  </svg>
                  <span>{{ formatNumber(model.likes) }}</span>
                </button>
                
                <!-- 下载 -->
                <div class="flex items-center gap-1">
                  <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"/>
                  </svg>
                  <span>{{ formatNumber(model.downloads) }}</span>
                </div>
                
                <!-- 评分 -->
                <div class="flex items-center gap-1">
                  <svg class="w-4 h-4 text-yellow-500" fill="currentColor" viewBox="0 0 20 20">
                    <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"/>
                  </svg>
                  <span>{{ model.rating }}</span>
                </div>
              </div>
              
              <!-- 收藏按钮（底部也保留一个） -->
              <button
                @click.stop="handleModelCollect(model.id)"
                class="p-1 hover:text-yellow-500 transition-colors"
                :class="{ 'text-yellow-500': model.collected }"
                title="收藏"
              >
                <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                    :d="model.collected ? 'M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z' : 'M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z'"
                    :fill="model.collected ? 'currentColor' : 'none'"/>
                </svg>
              </button>
            </div>
          </div>
        </div>
      </div>

      <!-- 加载更多 -->
      <div v-if="hasMoreModels" class="text-center py-8">
        <button
          @click="loadMoreModels"
          class="px-6 py-3 bg-green-600 text-white rounded-lg hover:bg-green-700 transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
          :disabled="loadingModels"
        >
          {{ loadingModels ? '加载中...' : '加载更多' }}
        </button>
      </div>

      <!-- 无限滚动观察器 -->
      <div v-if="useInfiniteScroll" ref="modelsObserverTarget" class="h-10"></div>
    </div>

    <!-- 工作流页面内容（示例） -->
    <div v-else-if="activeNavTab === 'workflows'" class="container mx-auto px-4 py-8">
      <div class="text-center">
        <h2 class="text-2xl font-semibold text-gray-800 mb-4">工作流页面</h2>
        <p class="text-gray-600">这里是工作流页面内容，正在开发中...</p>
      </div>
    </div>

    <!-- 笔记页面内容（示例） -->
    <div v-else-if="activeNavTab === 'notes'" class="container mx-auto px-4 py-8">
      <div class="text-center">
        <h2 class="text-2xl font-semibold text-gray-800 mb-4">笔记页面</h2>
        <p class="text-gray-600">这里是笔记页面内容，正在开发中...</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted, nextTick } from 'vue'
import WorkCard from './WorkCard.vue'
<<<<<<< HEAD
import { useRouter } from 'vue-router'

const router = useRouter()

// 跳转到模型详情
const goToModelDetail = (modelId) => {
  router.push({
    name: 'model-detail',
    params: { id: modelId }
  })
}
=======
>>>>>>> 549e5c3c3074cbdabc0163af91d35ab1ff311a63

// 导航标签数据
const navigationTabs = ref([
  { id: 'works', name: '作品' },
  { id: 'models', name: '模型' },
  { id: 'workflows', name: '工作流' },
  { id: 'notes', name: '笔记' }
])

// 当前激活的导航标签
const activeNavTab = ref('works')

// ========== 作品页面数据 ==========
const workCategories = ref([
  { id: 'all', name: '全部' },
  { id: 'graphic', name: '平面设计' },
  { id: 'product', name: '产品设计' },
  { id: 'fashion', name: '服装设计' },
  { id: 'architecture', name: '空间设计' },
  { id: 'photography', name: '拍摄写真' },
  { id: 'video', name: '影视制作' },
  { id: 'illustration', name: '手绘插画' },
  { id: 'anime', name: '卡通动漫' },
  { id: 'game', name: '游戏艺术' },
  { id: 'ceramic', name: '陶瓷艺术' },
  { id: 'jewelry', name: '珠宝设计' },
  { id: 'papercut', name: '非遗剪纸' },
  { id: 'other', name: '其他' }
])

const workTypes = ref([
  { value: 'all', label: '全部' },
  { value: 'image', label: '图片' },
  { value: 'video', label: '视频' },
  { value: 'music', label: '音乐' },
  { value: '3d', label: '3D' }
])

const creationTools = ref([
  { value: 'all', label: '全部' },
  { value: 'image-gen', label: '图片生成' },
  { value: 'video-gen', label: '视频生成' },
  { value: 'music-gen', label: '音乐生成' },
  { value: '3d-gen', label: '3D生成' },
  { value: 'webui', label: 'WebUI' },
  { value: 'comfyui', label: 'ComfyUI' }
])

// ========== 模型页面数据 ==========
const modelCategories = ref([
  { id: 'all', name: '全部' },
  { id: 'style', name: '风格' },
  { id: 'character', name: '人物' },
  { id: 'animal', name: '动物' },
  { id: 'design', name: '设计' },
  { id: 'effect', name: '特效' },
  { id: 'other', name: '其他' }
])

// 简化的模型类型选项
const simplifiedModelTypeOptions = ref([
  { value: 'all', label: '全部' },
  { value: 'lora', label: 'LoRA' },
  { value: 'checkpoint', label: 'CheckPoint' }
])

// 简化的基础模型选项
const simplifiedBaseModelOptions = ref([
  { value: 'all', label: '全部' },
  { value: 'f1', label: 'F.1' },
  { value: 'xl', label: 'XL' }
])

// 排序选项
const sortOptions = ref([
  { value: 'latest', label: '最新' },
  { value: 'hottest', label: '最热' },
  { value: 'downloads', label: '下载量' },
  { value: 'rating', label: '评分' }
])

// 当前排序（默认最热）
const currentSort = ref('hottest')

// 当前排序显示文字
const currentSortLabel = computed(() => {
  return sortOptions.value.find(
    item => item.value === currentSort.value
  )?.label || '最热'
})

// ========== 作品页面状态 ==========
const activeCategory = ref('all')
const workFilters = ref({
  type: 'all',
  tool: 'all'
})
const showWorkFilter = ref(false)
const showSortDropdown = ref(false)

const works = ref([])
const page = ref(1)
const pageSize = 12
const loading = ref(false)
const hasMore = ref(true)
const useInfiniteScroll = ref(true)
const observerTarget = ref(null)
const worksGrid = ref(null)

// ========== 模型页面状态 ==========
const activeModelCategory = ref('all')
const modelFilters = ref({
  modelType: 'all',
  baseModel: 'all'
})
const showModelFilter = ref(false)
const models = ref([])
const modelPage = ref(1)
const loadingModels = ref(false)
const hasMoreModels = ref(true)
const modelsObserverTarget = ref(null)

// 辅助函数
const getModelTypeLabel = (type) => {
  const map = {
    'lora': 'LoRA',
    'checkpoint': 'CheckPoint',
    'f1': 'F.1',
    'xl': 'XL'
  }
  return map[type] || type
}

const getBaseModelLabel = (baseModel) => {
  const map = {
    'f1': 'F.1',
    'xl': 'XL',
    'all': '全部'
  }
  return map[baseModel] || baseModel
}

const formatNumber = (num) => {
  if (num >= 1000) {
    return (num / 1000).toFixed(1) + 'k'
  }
  return num.toString()
}

// 新增的悬停按钮处理方法
const handleUseModel = (modelId) => {
  const model = models.value.find(m => m.id === modelId)
  if (model) {
    console.log('使用模型：', modelId, model.name)
    // 这里可以添加跳转到模型使用页面的逻辑
    alert(`开始使用模型：${model.name}`)
  }
}

const handleUseWebUI = (modelId) => {
  const model = models.value.find(m => m.id === modelId)
  if (model) {
    console.log('去WebUI使用模型：', modelId, model.name)
    // 这里可以添加跳转到WebUI页面的逻辑
    alert(`跳转到WebUI使用模型：${model.name}`)
  }
}

// 方法
const selectNavTab = (tabId) => {
  activeNavTab.value = tabId
  // 重置筛选状态
  resetWorkFilters()
  resetModelFilters()
  // 重置排序
  currentSort.value = 'hottest'
  // 关闭所有下拉框
  showWorkFilter.value = false
  showModelFilter.value = false
  showSortDropdown.value = false
  
  // 确保数据正确加载
  if (tabId === 'models' && models.value.length === 0) {
    nextTick(() => {
      resetModelsPagination()
    })
  }
}

const selectModelCategory = (categoryId) => {
  activeModelCategory.value = categoryId
  resetModelsPagination()
}

const resetWorkFilters = () => {
  workFilters.value = {
    type: 'all',
    tool: 'all'
  }
}

const resetModelFilters = () => {
  modelFilters.value = {
    modelType: 'all',
    baseModel: 'all'
  }
}

const changeSort = (sortType) => {
  currentSort.value = sortType
  showSortDropdown.value = false
}

// ========== 作品页面计算属性和方法 ==========
const displayedWorks = computed(() => {
  let filtered = [...works.value]
  
  // 按分类筛选
  if (activeCategory.value !== 'all') {
    filtered = filtered.filter(work => work.category === activeCategory.value)
  }
  
  // 按作品类型筛选
  if (workFilters.value.type !== 'all') {
    filtered = filtered.filter(work => work.type === workFilters.value.type)
  }
  
  // 按创作工具筛选
  if (workFilters.value.tool !== 'all') {
    filtered = filtered.filter(work => work.tools.includes(workFilters.value.tool))
  }
  
  // 排序
  if (currentSort.value === 'latest') {
    filtered.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))
  } else if (currentSort.value === 'hottest') {
    filtered.sort((a, b) => b.likes - a.likes)
  }
  
  return filtered
})

const totalWorks = computed(() => displayedWorks.value.length)

const gridColumns = computed(() => {
  const width = window.innerWidth
  if (width < 640) return 'grid-cols-1'
  if (width < 768) return 'grid-cols-2'
  if (width < 1024) return 'grid-cols-3'
  return 'grid-cols-4'
})

const selectCategory = (categoryId) => {
  activeCategory.value = categoryId
  resetPagination()
}

const handleLike = (workId) => {
  const work = works.value.find(w => w.id === workId)
  if (work) {
    work.likes += work.liked ? -1 : 1
    work.liked = !work.liked
  }
}

const handleCollect = (workId) => {
  const work = works.value.find(w => w.id === workId)
  if (work) {
    work.collected = !work.collected
  }
}

const handleQuickCopy = (workId) => {
  console.log('一键同款：', workId)
}

const loadMore = async () => {
  if (loading.value || !hasMore.value) return
  
  loading.value = true
  try {
    await new Promise(resolve => setTimeout(resolve, 800))
    
    const newWorks = generateMockWorks(page.value, pageSize)
    works.value.push(...newWorks)
    
    hasMore.value = newWorks.length === pageSize
    page.value++
  } finally {
    loading.value = false
  }
}

const resetPagination = () => {
  page.value = 1
  hasMore.value = true
  works.value = generateMockWorks(1, pageSize)
}

// ========== 模型页面计算属性和方法 ==========
const displayedModels = computed(() => {
  let filtered = [...models.value]
  
  // 按分类筛选
  if (activeModelCategory.value !== 'all') {
    filtered = filtered.filter(model => model.category === activeModelCategory.value)
  }
  
  // 按模型类型筛选
  if (modelFilters.value.modelType !== 'all') {
    filtered = filtered.filter(model => model.type === modelFilters.value.modelType)
  }
  
  // 按基础模型筛选
  if (modelFilters.value.baseModel !== 'all') {
    filtered = filtered.filter(model => model.baseModel === modelFilters.value.baseModel)
  }
  
  // 排序
  if (currentSort.value === 'latest') {
    filtered.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt))
  } else if (currentSort.value === 'hottest') {
    filtered.sort((a, b) => b.likes - a.likes)
  } else if (currentSort.value === 'downloads') {
    filtered.sort((a, b) => b.downloads - a.downloads)
  } else if (currentSort.value === 'rating') {
    filtered.sort((a, b) => b.rating - a.rating)
  }
  
  return filtered
})

const totalModels = computed(() => displayedModels.value.length)

const loadMoreModels = async () => {
  if (loadingModels.value || !hasMoreModels.value) return
  
  loadingModels.value = true
  try {
    await new Promise(resolve => setTimeout(resolve, 800))
    
    const newModels = generateMockModels(modelPage.value, pageSize)
    models.value.push(...newModels)
    
    hasMoreModels.value = newModels.length === pageSize
    modelPage.value++
  } finally {
    loadingModels.value = false
  }
}

const resetModelsPagination = () => {
  modelPage.value = 1
  hasMoreModels.value = true
  models.value = generateMockModels(1, pageSize)
}

const handleDownload = (modelId) => {
  const model = models.value.find(m => m.id === modelId)
  if (model) {
    model.downloads += 1
    console.log('下载模型：', modelId)
  }
}

const handleModelLike = (modelId) => {
  const model = models.value.find(m => m.id === modelId)
  if (model) {
    model.likes += model.liked ? -1 : 1
    model.liked = !model.liked
  }
}

const handleModelCollect = (modelId) => {
  const model = models.value.find(m => m.id === modelId)
  if (model) {
    model.collected = !model.collected
  }
}

// 模拟作品数据生成
const generateMockWorks = (page, size) => {
  const mockCategories = workCategories.value.slice(1)
  const mockTools = ['image-gen', 'video-gen', 'comfyui', 'webui', 'music-gen'] 
  const mockTypes = ['image', 'video', 'music', '3d']
  const mockAuthors = ['小李', '小张', '小王', '小赵', '设计小咖', 'AI艺术家', '创意工坊', '视频创作者']  
  
  return Array.from({ length: size }, (_, i) => {
    // 先获取类型
    const type = mockTypes[Math.floor(Math.random() * mockTypes.length)]
    
    // 然后根据类型生成标题和描述
    const titles = {
      image: `AI绘画作品 ${(page - 1) * size + i + 1}`,
      video: `AI视频作品 ${(page - 1) * size + i + 1}`,
      music: `AI音乐作品 ${(page - 1) * size + i + 1}`,
      '3d': `AI 3D模型 ${(page - 1) * size + i + 1}`
    }
    
    const descriptions = {
      image: '这是一幅由AI生成的精美画作',
      video: '这是一段AI生成的创意视频',
      music: '这是一首由AI生成的未来风格电子音乐',
      '3d': '这是一个AI生成的3D模型'
    }
    
    return {
      id: (page - 1) * size + i + 1,
      title: titles[type] || `作品 ${(page - 1) * size + i + 1}`,
      description: descriptions[type] || '这是一个AI创作的作品',
      imageUrl: `https://picsum.photos/seed/work${(page - 1) * size + i}/400/300`,
      author: mockAuthors[Math.floor(Math.random() * mockAuthors.length)],
      likes: Math.floor(Math.random() * 5000),
      views: Math.floor(Math.random() * 10000),
      category: mockCategories[Math.floor(Math.random() * mockCategories.length)].id,
      type: type, // 使用定义的类型变量
      tools: [mockTools[Math.floor(Math.random() * mockTools.length)]],
      createdAt: new Date(Date.now() - Math.random() * 30 * 24 * 60 * 60 * 1000).toISOString(),
      liked: Math.random() > 0.7,
      collected: Math.random() > 0.8
    }
  })
}

const getWorkTitleByType = (type, index) => {
  const titles = {
    image: `AI绘画作品 ${index}`,
    video: `AI视频作品 ${index}`,
    music: `AI音乐作品 ${index} - 未来之声`,
    '3d': `AI 3D模型 ${index}`
  }
  return titles[type] || `作品 ${index}`
}

// 新增：根据作品类型生成描述
const getWorkDescriptionByType = (type) => {
  const descriptions = {
    image: '这是一幅由AI生成的精美画作，展示了人工智能在艺术创作方面的强大能力',
    video: '这是一段AI生成的创意视频，融合了先进的内容生成技术',
    music: '这是一首由AI生成的未来风格电子音乐，适合科技、科幻主题使用',
    '3d': '这是一个AI生成的3D模型，可用于游戏、动画或虚拟现实场景'
  }
  return descriptions[type] || '这是一个通过AI创作的优秀作品，展示了人工智能在创意领域的应用潜力'
}

// 模拟模型数据生成
const generateMockModels = (page, size) => {
  const mockCategories = modelCategories.value.slice(1)
  const mockTypes = ['lora', 'checkpoint']
  const mockBaseModels = ['f1', 'xl']
  const mockNames = [
    '古风国画风格模型', '二次元动漫风格', '写实人像增强', '赛博朋克特效',
    '水墨画风格', '3D渲染模型', '电影质感调色', '卡通插画风格',
    '建筑渲染模型', '产品设计风格', '科幻场景生成', '唯美风景模型',
    '复古胶片质感', '现代设计风格', '抽象艺术生成', '游戏角色模型'
  ]
  const mockAuthors = ['AI研究院', '开源社区', '专业团队', '个人开发者', '模型工作室', '创意实验室']
  const mockSizes = ['128MB', '256MB', '512MB', '1.2GB', '2.4GB', '4.7GB']
  const mockVersions = ['v1.0', 'v1.2', 'v2.0', 'v2.5', 'v3.0']
  
  return Array.from({ length: size }, (_, i) => {
    const modelType = mockTypes[Math.floor(Math.random() * mockTypes.length)]
    const baseModel = mockBaseModels[Math.floor(Math.random() * mockBaseModels.length)]
    
    return {
      id: (page - 1) * size + i + 1,
      name: mockNames[Math.floor(Math.random() * mockNames.length)] + ` ${(page - 1) * size + i + 1}`,
      description: getModelDescription(modelType, baseModel),
      imageUrl: `https://picsum.photos/seed/model${(page - 1) * size + i}/400/300`,
      author: mockAuthors[Math.floor(Math.random() * mockAuthors.length)],
      likes: Math.floor(Math.random() * 3000),
      downloads: Math.floor(Math.random() * 5000),
      rating: (Math.random() * 2 + 3).toFixed(1), // 3.0-5.0分
      category: mockCategories[Math.floor(Math.random() * mockCategories.length)].id,
      type: modelType,
      baseModel: baseModel,
      fileSize: mockSizes[Math.floor(Math.random() * mockSizes.length)],
      version: mockVersions[Math.floor(Math.random() * mockVersions.length)],
      createdAt: new Date(Date.now() - Math.random() * 60 * 24 * 60 * 60 * 1000).toISOString(),
      liked: Math.random() > 0.7,
      collected: Math.random() > 0.8,
      isNew: Math.random() > 0.8  // 20%的几率显示"新"标签
    }
  })
}

// 根据模型类型和基础模型生成描述
const getModelDescription = (type, baseModel) => {
  const typeMap = {
    'lora': 'LoRA模型，轻量级适配器',
    'checkpoint': '完整检查点模型'
  }
  
  const baseMap = {
    'f1': '基于F.1架构',
    'xl': '基于XL架构'
  }
  
  return `${typeMap[type] || 'AI模型'}，${baseMap[baseModel] || '基于流行架构'}。适用于多种创作场景，提供高质量的输出效果。`
}

// 生命周期
onMounted(() => {
  // 初始化作品数据
  resetPagination()
  
  // 监听窗口大小变化
  window.addEventListener('resize', handleResize)
  
  // 无限滚动 - 作品
  if (useInfiniteScroll.value && observerTarget.value) {
    const observer = new IntersectionObserver(
      (entries) => {
        if (entries[0].isIntersecting && !loading.value && hasMore.value) {
          loadMore()
        }
      },
      { threshold: 0.5 }
    )
    
    observer.observe(observerTarget.value)
  }
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
})

const handleResize = () => {
  // 网格列数会自动通过计算属性更新
}
</script>

<style scoped>
.works-grid,
.models-grid {
  display: grid;
  gap: 1.5rem;
  transition: grid-template-columns 0.3s ease;
}

/* 滚动条样式优化 */
.overflow-x-auto {
  scrollbar-width: thin;
  scrollbar-color: #d1d5db #f3f4f6;
}

.overflow-x-auto::-webkit-scrollbar {
  height: 6px;
}

.overflow-x-auto::-webkit-scrollbar-track {
  background: #f3f4f6;
  border-radius: 3px;
}

.overflow-x-auto::-webkit-scrollbar-thumb {
  background: #d1d5db;
  border-radius: 3px;
}

.overflow-x-auto::-webkit-scrollbar-thumb:hover {
  background: #9ca3af;
}

/* 旋转动画 */
.rotate-180 {
  transform: rotate(180deg);
  transition: transform 0.2s ease;
}

.line-clamp-1 {
  overflow: hidden;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 1;
}

.line-clamp-2 {
  overflow: hidden;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
}

.model-item {
  transition: all 0.3s ease;
}

.model-item:hover {
  transform: translateY(-4px);
}
</style>