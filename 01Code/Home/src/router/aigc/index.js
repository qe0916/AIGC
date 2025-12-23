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
import ProductDesign from '../../views/aigc/DZSW/ImageGeneration.vue'
import Videocreate from '../../views/aigc/DZSW/videocreate.vue'
import CopyWriting from '../../views/aigc/DZSW/CopywritingDesign.vue'
import TextCreate from '../../views/aigc/SJCD/TextCreate.vue'
import FontDesign from '../../views/aigc/SJCD/FontDesign.vue'
import IllustrationGeneration from '../../views/aigc/SJCD/IllustrationGeneration.vue'
import SJCDvideocreate from '../../views/aigc/SJCD/viedocreate.vue'
import LogoDesign from '../../views/aigc/SJCD/LogoDesign.vue'
import ScriptWriting from '../../views/aigc/DMZZ/ScriptWriting.vue'
import DMImageGeneration from '../../views/aigc/DMZZ/ImageGeneration.vue'
import DMvideoCreate from '../../views/aigc/DMZZ/DMvideoCreate.vue'
import DMmusicGeneration from '@/views/aigc/DMZZ/DMmusicGeneration.vue'
import DMsoundEffects from '@/views/aigc/DMZZ/DMsoundEffects.vue'
import AnimationClip from '@/views/aigc/DMZZ/AnimationClip.vue'
import PlotSetting from '@/views/aigc/YXYS/PlotSetting.vue'
import YXImageDesign from '@/views/aigc/YXYS/YXImageDesign.vue'
import SceneGeneration from '@/views/aigc/YXYS/SceneGeneration.vue'
import IconDesign from '@/views/aigc/YXYS/IconDesign.vue'
import PromotionalMaterials from '@/views/aigc/YXYS/PromotionalMaterials.vue'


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
  // 电子商务-商品图生成
  {
    path: '/e-commerce/product-design',
    name: 'ProductDesign',
    component: ProductDesign
  },
  // 电子商务-视频制作
  {
    path: '/e-commerce/video-creation',
    name: 'Videocreate',
    component: Videocreate
  },
  // 电子商务-文案设计
  {
    path: '/e-commerce/copy-writing',
    name: 'CopyWriting',
    component: CopyWriting
  },
  // 视觉传达-文本生成
  {
    path: '/visual-communication/text-creation',
    name: 'TextCreate',
    component: TextCreate
  },
  // 视觉传达-字体设计
  {
    path: '/visual-communication/font-design',
    name: 'FontDesign',
    component: FontDesign
  },
  // 视觉传达-插画生成
  {
    path: '/visual-communication/illustration-creation',
    name: 'IllustrationGeneration',
    component: IllustrationGeneration
  },
  // 视觉传达-视频制作
  {
    path: '/visual-communication/video-creation',
    name: 'SJCDvideocreate',
    component: SJCDvideocreate
  },
  // 视觉传达-logo设计
  {
    path: '/visual-communication/logo-design',
    name: 'LogoDesign',
    component: LogoDesign
  },
  // 动漫制作-剧本创作
  {
    path: '/cartoon-creation/script-writing',
    name: 'ScriptWriting',
    component: ScriptWriting
  },
  // 动漫制作-配图生成
  {
    path: '/cartoon-creation/picture-creation',
    name: 'DMImageGeneration',
    component: DMImageGeneration
  },
  // 动漫制作-视频创作
  {
    path: '/cartoon-creation/video-creation',
    name: 'DMvideoCreate',
    component: DMvideoCreate
  },
  // 动漫制作-音乐生成
  {
    path: '/cartoon-creation/music-creation',
    name: 'DMmusicGeneration',
    component: DMmusicGeneration
  },
  // 动漫制作-音效配音
  {
    path: '/cartoon-creation/sound-effect-creation',
    name: 'DMsoundEffects',
    component: DMsoundEffects
  },
  // 动漫制作-动画剪辑
  {
    path: '/cartoon-creation/animation-editing',
    name: 'AnimationClip',
    component: AnimationClip
  },
  // 游戏艺术-剧情设定
  {
    path: '/game-art/story-setting',
    name: 'PlotSetting',
    component: PlotSetting
  },
  // 游戏艺术-形象设计
  {
    path: '/game-art/character-design',
    name: 'YXImageDesign',
    component: YXImageDesign
  },
  // 游戏艺术-场景生成
  {
    path: '/game-art/scene-creation',
    name: 'SceneGeneration',
    component: SceneGeneration
  },
  // 游戏艺术-图标设计
  {
    path: '/game-art/icon-design',
    name: 'IconDesign',
    component: IconDesign
  },
  // 游戏艺术-宣传物料
  {
    path: '/game-art/promotional-materials',
    name: 'PromotionalMaterials',
    component: PromotionalMaterials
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