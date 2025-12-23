<template>
  <!-- 左侧学科分类侧边栏 -->
  <div class="sidebar">
    <h3 class="sidebar-title">AIGC高校学堂</h3>
    <!-- 学科列表 -->
    <el-menu
      :default-active="activeMenuKey"  
      :open-keys="openMenuKeys"        
      class="sidebar-menu"
      @select="handleSubjectClick"
      @open="handleMenuOpen"           
      @close="handleMenuClose"         
      unique-opened="false"            
    >
      <el-sub-menu index="1">
        <template #title>服装设计</template>
        <el-menu-item index="1-1">灵感生成</el-menu-item>
        <el-menu-item index="1-2">细节修改</el-menu-item>
        <el-menu-item index="1-3">服装上身</el-menu-item>
        <el-menu-item index="1-4">营销文案</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="2">
        <template #title>室内设计</template>
        <el-menu-item index="2-1">灵感生成</el-menu-item>
        <el-menu-item index="2-2">渲染视图</el-menu-item>
        <el-menu-item index="2-3">室内漫游</el-menu-item>
        <el-menu-item index="2-4">快速迭代</el-menu-item>
        <el-menu-item index="2-5">文案设计</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="3">
        <template #title>产品设计</template>
        <!-- 产品设计的步骤子菜单 -->
        <el-menu-item index="3-1">功能梳理</el-menu-item>
        <el-menu-item index="3-2">灵感生成</el-menu-item>
        <el-menu-item index="3-3">细节修改</el-menu-item>
        <el-menu-item index="3-4">三维建模</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="4">
        <template #title>数字媒体</template>
        <el-menu-item index="4-1">选题策划</el-menu-item>
        <el-menu-item index="4-2">配图生成</el-menu-item>
        <el-menu-item index="4-3">视频创作</el-menu-item>
        <el-menu-item index="4-4">音乐生成</el-menu-item>
        <el-menu-item index="4-5">音效配音</el-menu-item>
        <el-menu-item index="4-6">视频剪辑</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="5">
        <template #title>影视制作</template>
        <el-menu-item index="5-1">剧本创作</el-menu-item>
        <el-menu-item index="5-2">分镜生成</el-menu-item>
        <el-menu-item index="5-3">视频创作</el-menu-item>
        <el-menu-item index="5-4">音乐生成</el-menu-item>
        <el-menu-item index="5-5">音效配音</el-menu-item>
        <el-menu-item index="5-6">视频剪辑</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="6">
        <template #title>电子商务</template>
        <el-menu-item index="6-1">商品图生成</el-menu-item>
        <el-menu-item index="6-2">视频制作</el-menu-item>
        <el-menu-item index="6-3">文案设计</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="7">
        <template #title>视觉传达</template>
        <el-menu-item index="7-1">文本创作</el-menu-item>
        <el-menu-item index="7-2">字体设计</el-menu-item>
        <el-menu-item index="7-3">插画生成</el-menu-item>
        <el-menu-item index="7-4">视频创作</el-menu-item>
        <el-menu-item index="7-5">Logo设计</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="8">
        <template #title>动漫制作</template>
        <el-menu-item index="8-1">剧本创作</el-menu-item>
        <el-menu-item index="8-2">配图生成</el-menu-item>
        <el-menu-item index="8-3">视频创作</el-menu-item>
        <el-menu-item index="8-4">音乐生成</el-menu-item>
        <el-menu-item index="8-5">音效配音</el-menu-item>
        <el-menu-item index="8-6">动画剪辑</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="9">
        <template #title>游戏艺术</template>
        <el-menu-item index="9-1">剧情设定</el-menu-item>
        <el-menu-item index="9-2">形象设计</el-menu-item>
        <el-menu-item index="9-3">场景生成</el-menu-item>
        <el-menu-item index="9-4">图标设计</el-menu-item>
        <el-menu-item index="9-5">宣传物料</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="10">
        <template #title>陶瓷艺术</template>
        <el-menu-item index="10-1">灵感生成</el-menu-item>
        <el-menu-item index="10-2">细节修改</el-menu-item>
        <el-menu-item index="10-3">三维建模</el-menu-item>
        <el-menu-item index="10-4">文案设计</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="11">
        <template #title>珠宝设计</template>
        <el-menu-item index="11-1">灵感生成</el-menu-item>
        <el-menu-item index="11-2">细节修改</el-menu-item>
        <el-menu-item index="11-3">三维建模</el-menu-item>
        <el-menu-item index="11-4">文案设计</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="12">
        <template #title>其他</template>
        <el-menu-item index="12-1">灵感生成</el-menu-item>
      </el-sub-menu>
    </el-menu>
  </div>
</template>

<script setup>
// 1. 导入必要的API
import { useRouter, useRoute } from 'vue-router'
import { ref, watch, onMounted } from 'vue'

const router = useRouter()
const route = useRoute()

// 2. 响应式数据 - 管理选中状态和展开状态
const activeMenuKey = ref('')  // 当前选中的菜单项（如1-1、3-4）
const openMenuKeys = ref([])   // 保持展开的子菜单（如['1','3']）

// 3. 路由-菜单key映射表（把你已有的跳转逻辑整理成映射，方便维护）
const routeToMenuMap = {
  // 服装设计
  '/fashion/inspiration': '1-1',
  '/fashion/detail': '1-2',
  '/fashion/tryon': '1-3',
  '/fashion/marketing': '1-4',
  // 室内设计
  '/interior/inspiration': '2-1',
  '/interior/render-view': '2-2',
  '/interior/walkthrough': '2-3',
  '/interior/quick-iteration': '2-4',
  '/interior/copy-design': '2-5',
  // 产品设计
  '/product/function': '3-1',
  '/product/inspiration': '3-2',
  '/product/detail': '3-3',
  '/product/3d-modeling': '3-4',
  // 数字媒体
  '/digital-media/topic-planning': '4-1',
  '/digital-media/image-generation': '4-2',
  '/digital-media/video-production': '4-3',
  '/digital-media/music-generation': '4-4',
  '/digital-media/sound-effect': '4-5',
  '/digital-media/video-editing': '4-6',
  // 影视制作
  '/short-video/script-creation': '5-1',
  '/short-video/storyboard': '5-2',
  '/short-video/video-production': '5-3',
  '/short-video/music-generation': '5-4',
  '/short-video/sound-effect': '5-5',
  '/short-video/video-editing': '5-6',
  //电子商务
  '/e-commerce/product-design': '6-1',
  '/e-commerce/video-creation': '6-2',
  '/e-commerce/copy-writing':'6-3',
  //视觉传达
  'visual-communication/text-creation': '7-1',
  'visual-communication/font-design': '7-2',
  'visual-communication/illustration-creation': '7-3',
  'visual-communication/video-creation': '7-4',
  'visual-communication/logo-design': '7-5',
  //动漫制作
  'cartoon-creation/script-writing': '8-1',
  'cartoon-creation/picture-creation': '8-2',
  'cartoon-creation/video-creation': '8-3',
  'cartoon-creation/music-creation': '8-4',
  'cartoon-creation/sound-effect-creation': '8-5',
  'cartoon-creation/animation-editing': '8-6',
  //游戏艺术
  'game-art/story-setting': '9-1',
  'game-art/character-design': '9-2',
  'game-art/scene-creation': '9-3',
  'game-art/icon-design': '9-4',
  'game-art/promotional-materials': '9-5',
  // AIGC首页
  '/aigc-home': ''
}

// 4. 保留你原有的跳转逻辑（可按需扩展）
const handleSubjectClick = (index) => {
  // 服装设计（1-*）
  if (index === '1-1') router.push('/fashion/inspiration') 
  if (index === '1-2') router.push('/fashion/detail')     
  if (index === '1-3') router.push('/fashion/tryon')      
  if (index === '1-4') router.push('/fashion/marketing') 
  
  // 室内设计（2-*）
  if (index === '2-1') router.push('/interior/inspiration') 
  if (index === '2-2') router.push('/interior/render-view') 
  if (index === '2-3') router.push('/interior/walkthrough') 
  if (index === '2-4') router.push('/interior/quick-iteration') 
  if (index === '2-5') router.push('/interior/copy-design') 
  
  // 产品设计（3-*）
  if (index === '3-1') router.push('/product/function') 
  if (index === '3-2') router.push('/product/inspiration') 
  if (index === '3-3') router.push('/product/detail') 
  if (index === '3-4') router.push('/product/3d-modeling') 
  
  // 数字媒体（4-*）
  if (index === '4-1') router.push('/digital-media/topic-planning') 
  if (index === '4-2') router.push('/digital-media/image-generation') 
  if (index === '4-3') router.push('/digital-media/video-production') 
  if (index === '4-4') router.push('/digital-media/music-generation') 
  if (index === '4-5') router.push('/digital-media/sound-effect') 
  if (index === '4-6') router.push('/digital-media/video-editing') 
  
  // 影视制作（5-*）
  if (index === '5-1') router.push('/short-video/script-creation') 
  if (index === '5-2') router.push('/short-video/storyboard') 
  if (index === '5-3') router.push('/short-video/video-production') 
  if (index === '5-4') router.push('/short-video/music-generation') 
  if (index === '5-5') router.push('/short-video/sound-effect') 
  if (index === '5-6') router.push('/short-video/video-editing') 
  
  //电子商务 （6-*）
  if (index === '6-1') router.push('/e-commerce/product-design')
  if (index === '6-2') router.push('/e-commerce/video-creation')
  if (index === '6-3') router.push('/e-commerce/copy-writing')
  //视觉传达 （7-*）
  if (index === '7-1') router.push('/visual-communication/text-creation')
  if (index === '7-2') router.push('/visual-communication/font-design')
  if (index === '7-3') router.push('/visual-communication/illustration-creation')
  if (index === '7-4') router.push('/visual-communication/video-creation')
  if (index === '7-5') router.push('/visual-communication/logo-design')
  //动漫制作 （8-*）
  if (index === '8-1') router.push('/cartoon-creation/script-writing' )
  if (index === '8-2') router.push('/cartoon-creation/picture-creation')
  if (index === '8-3') router.push('/cartoon-creation/video-creation')
  if (index === '8-4') router.push('/cartoon-creation/music-creation')  
  if (index === '8-5') router.push('/cartoon-creation/sound-effect-creation')
  if (index === '8-6') router.push('/cartoon-creation/animation-editing')
  //游戏艺术 （9-*）
  if (index === '9-1') router.push('/game-art/story-setting')
  if (index === '9-2') router.push('/game-art/character-design')
  if (index === '9-3') router.push('/game-art/scene-creation')
  if (index === '9-4') router.push('/game-art/icon-design')
  if (index === '9-5') router.push('/game-art/promotional-materials')
 
  // 陶瓷艺术（10-*）
  if (index === '10-1') router.push('/fashion/inspiration') 
  if (index === '10-2') router.push('/fashion/detail') 
  if (index === '10-3') router.push('/product/3d-modeling') 
  if (index === '10-4') router.push('/fashion/marketing') 
  
  // 珠宝设计（11-*）
  if (index === '11-1') router.push('/fashion/inspiration') 
  if (index === '11-2') router.push('/fashion/detail') 
  if (index === '11-3') router.push('/product/3d-modeling') 
  if (index === '11-4') router.push('/fashion/marketing') 
  
  // 其他（12-*）
  if (index === '12-1') router.push('/fashion/inspiration') 
}

// 5. 监听子菜单展开 - 记录展开的主菜单key
const handleMenuOpen = (index) => {
  if (!openMenuKeys.value.includes(index)) {
    openMenuKeys.value.push(index)
  }
}

// 6. 监听子菜单收起 - 移除展开的主菜单key（可选：如果想禁止手动收起，可注释此方法）
const handleMenuClose = (index) => {
  // 如需“禁止手动收起”，直接return即可
  // return;
  openMenuKeys.value = openMenuKeys.value.filter(key => key !== index)
}

// 7. 同步路由和菜单状态（核心：跳转后自动选中+展开）
const syncMenuWithRoute = () => {
  // 根据当前路由，设置选中的菜单项
  activeMenuKey.value = routeToMenuMap[route.path] || ''
  // 自动展开对应父菜单（如选中1-1，自动展开主菜单1）
  if (activeMenuKey.value) {
    const parentKey = activeMenuKey.value.split('-')[0] // 从1-1提取主key '1'
    if (!openMenuKeys.value.includes(parentKey)) {
      openMenuKeys.value.push(parentKey)
    }
  }
}

// 8. 初始化+监听路由变化
onMounted(() => {
  syncMenuWithRoute() // 页面加载时同步状态
})
watch(
  () => route.path,   // 监听路由变化
  syncMenuWithRoute,  // 路由变了就同步菜单状态
  { immediate: true }
)
</script>

<style scoped>
.sidebar {
  width: 200px;
  height: 100vh;
  background-color: #282838;
  color: #fff;
  padding: 10px;
  box-sizing: border-box;
  overflow-y: auto;
}
.sidebar-title {
  font-size: 16px;
  margin-bottom: 15px;
  padding-left: 10px;
  border-left: 3px solid #42b983;
}
.sidebar-menu {
  border-right: none;
  /* 1. 修改菜单整体悬停文本色（核心变量） */
  --el-menu-bg-color: #282838;
  --el-menu-text-color: #fff;
  --el-menu-active-text-color: #fff;
  --el-menu-hover-text-color: #ffffff; /* 悬停时的文字颜色（改为白色） */
  --el-menu-collapse-transition-duration: 0.01s;
  /* 新增：菜单项悬停背景色变量（Element Plus 2.3+ 支持） */
  --el-menu-item-hover-bg-color: #42b98380; /* 悬停背景色：浅绿色半透明 */
}

/* 2. 深度选择器覆盖悬停样式（兼容所有Element Plus版本） */
/* 子菜单标题（如“服装设计”）悬停样式 */
:deep(.el-sub-menu__title:hover) {
  background-color: #42b98380 !important; /* 悬停背景色 */
  color: #ffffff !important; /* 悬停文字色 */
}

/* 子菜单项（如“灵感生成”）悬停样式 */
:deep(.el-menu-item:hover) {
  background-color: #42b98380 !important; /* 悬停背景色 */
  color: #ffffff !important; /* 悬停文字色 */
  /* 可选：加圆角，更美观 */
  border-radius: 4px;
}

/* 保留原有样式... */
:deep(.el-sub-menu) {
  .el-sub-menu__menu {
    background-color: #333344 !important;
  }
  .el-sub-menu__icon-arrow {
    color: #fff !important;
    transition: transform 0.2s ease;
  }
  &.is-opened .el-sub-menu__icon-arrow {
    transform: rotate(90deg);
  }
}

:deep(.el-sub-menu .el-menu-item) {
  padding-left: 40px !important;
  height: 40px;
  line-height: 40px;
}
:deep(.el-menu-item.is-active) {
  background-color: #42b983 !important;
  color: #fff !important;
}
:deep(.el-sub-menu__title) {
  color: #fff !important;
  height: 45px;
  line-height: 45px;
  cursor: pointer;
}
</style>