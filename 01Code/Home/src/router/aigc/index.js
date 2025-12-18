// 导出AIGC相关的路由配置，供主路由文件使用

import AIGCHome from '../../views/aigc/Home.vue'
import InspirationGenerate from '../../views/aigc/FZSJ/InspirationGenerate.vue'
import DetailModify from '../../views/aigc/FZSJ/DetailModify.vue'
import ClothingTryOn from '../../views/aigc/FZSJ/ClothingTryOn.vue'
import MarketingCopy from '../../views/aigc/FZSJ/MarketingCopy.vue'
import CreatePage from '../../views/aigc/CreatePage.vue' 
import InspirationGeneratesec from '../../views/aigc/SNSJ/InspirationGenerate.vue'
import CPSJInspirationGenerate from '../../views/aigc/CPSJ/InspirationGenerate.vue'
import CPSJDetailModify from '../../views/aigc/CPSJ/DetailModify.vue'
import CPSJFunctionAnalysis from '../../views/aigc/CPSJ/FunctionAnalysis.vue'
import CPSJ3DModeling from '../../views/aigc/CPSJ/3DModeling.vue'
import SNSJCopyDesignGenerate from '../../views/aigc/SNSJ/CopyDesignGenerate.vue'
import SNSJIndoorWalkthrough from '../../views/aigc/SNSJ/IndoorWalkthrough.vue'
import SNSJQuickIteration from '../../views/aigc/SNSJ/QuickIteration.vue'
import SNSJRenderView from '../../views/aigc/SNSJ/RenderView.vue'
import SZMTImageGeneration from '../../views/aigc/SZMT/ImageGeneration.vue'
import SZMTMusicGeneration from '../../views/aigc/SZMT/MusicGeneration.vue'
import SZMTSoundEffectVoiceOver from '../../views/aigc/SZMT/SoundEffectVoiceOver.vue'
import SZMTTopicPlanning from '../../views/aigc/SZMT/TopicPlanning.vue'
import SZMTVideoEditing from '../../views/aigc/SZMT/VideoEditing.vue'
import SZMTVideoProduction from '../../views/aigc/SZMT/VideoProduction.vue'
import YSZZMusicGeneration from '../../views/aigc/YSZZ/MusicGeneration.vue'
import YSZZScriptCreation from '../../views/aigc/YSZZ/ScriptCreation.vue'
import YSZZSoundEffectVoiceOver from '../../views/aigc/YSZZ/SoundEffectVoiceOver.vue'
import YSZZStoryboardGeneration from '../../views/aigc/YSZZ/StoryboardGeneration.vue'
import YSZZVideoEditing from '../../views/aigc/YSZZ/VideoEditing.vue'
import YSZZVideoProduction from '../../views/aigc/YSZZ/VideoProduction.vue'

const routes = [
  // 服装设计-灵感生成
  {
    path: '/fashion/inspiration',
    name: 'InspirationGenerate',
    component: InspirationGenerate
  },
  // 服装设计-细节修改
  {
    path: '/fashion/detail',
    name: 'DetailModify',
    component: DetailModify
  },
  // 服装设计-服装上身
  {
    path: '/fashion/tryon',
    name: 'ClothingTryOn',
    component: ClothingTryOn
  },
  // 服装设计-营销文案
  {
    path: '/fashion/marketing',
    name: 'MarketingCopy',
    component: MarketingCopy
  },
  {
    path: '/interior/inspiration',
    name: 'InspirationGeneratesec',
    component: InspirationGeneratesec
  },
  // 室内设计-复制设计生成
  {
    path: '/interior/copy-design',
    name: 'SNSJCopyDesignGenerate',
    component: SNSJCopyDesignGenerate
  },
  // 室内设计-室内漫游
  {
    path: '/interior/walkthrough',
    name: 'SNSJIndoorWalkthrough',
    component: SNSJIndoorWalkthrough
  },
  // 室内设计-快速迭代
  {
    path: '/interior/quick-iteration',
    name: 'SNSJQuickIteration',
    component: SNSJQuickIteration
  },
  // 室内设计-渲染视图
  {
    path: '/interior/render-view',
    name: 'SNSJRenderView',
    component: SNSJRenderView
  },
  // 产品设计-灵感生成
  {
    path: '/product/inspiration',
    name: 'CPSJInspirationGenerate',
    component: CPSJInspirationGenerate
  },
  // 产品设计-细节修改
  {
    path: '/product/detail',
    name: 'CPSJDetailModify',
    component: CPSJDetailModify
  },
  // 产品设计-功能分析
  {
    path: '/product/function',
    name: 'CPSJFunctionAnalysis',
    component: CPSJFunctionAnalysis
  },
  // 产品设计-3D建模
  {
    path: '/product/3d-modeling',
    name: 'CPSJ3DModeling',
    component: CPSJ3DModeling
  },
  // 数字媒体-图像生成
  {
    path: '/digital-media/image-generation',
    name: 'SZMTImageGeneration',
    component: SZMTImageGeneration
  },
  // 数字媒体-音乐生成
  {
    path: '/digital-media/music-generation',
    name: 'SZMTMusicGeneration',
    component: SZMTMusicGeneration
  },
  // 数字媒体-音效配音
  {
    path: '/digital-media/sound-effect',
    name: 'SZMTSoundEffectVoiceOver',
    component: SZMTSoundEffectVoiceOver
  },
  // 数字媒体-主题策划
  {
    path: '/digital-media/topic-planning',
    name: 'SZMTTopicPlanning',
    component: SZMTTopicPlanning
  },
  // 数字媒体-视频剪辑
  {
    path: '/digital-media/video-editing',
    name: 'SZMTVideoEditing',
    component: SZMTVideoEditing
  },
  // 数字媒体-视频制作
  {
    path: '/digital-media/video-production',
    name: 'SZMTVideoProduction',
    component: SZMTVideoProduction
  },
  // 短视频制作-音乐生成
  {
    path: '/short-video/music-generation',
    name: 'YSZZMusicGeneration',
    component: YSZZMusicGeneration
  },
  // 短视频制作-脚本创作
  {
    path: '/short-video/script-creation',
    name: 'YSZZScriptCreation',
    component: YSZZScriptCreation
  },
  // 短视频制作-音效配音
  {
    path: '/short-video/sound-effect',
    name: 'YSZZSoundEffectVoiceOver',
    component: YSZZSoundEffectVoiceOver
  },
  // 短视频制作-分镜生成
  {
    path: '/short-video/storyboard',
    name: 'YSZZStoryboardGeneration',
    component: YSZZStoryboardGeneration
  },
  // 短视频制作-视频剪辑
  {
    path: '/short-video/video-editing',
    name: 'YSZZVideoEditing',
    component: YSZZVideoEditing
  },
  // 短视频制作-视频制作
  {
    path: '/short-video/video-production',
    name: 'YSZZVideoProduction',
    component: YSZZVideoProduction
  },
  {
    path: '/aigc-home',
    name: 'AIGCHome',
    component: AIGCHome // 首页路由
  },
  {
    path: '/create/:subject',
    name: 'CreatePage',
    component: CreatePage // 通用创作页路由（可选）
  }
]

export default routes