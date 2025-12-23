// constants.js

// --- 工具图标导入 ---
// 显式导入每个图标，以便构建工具处理并生成正确的URL
import wenanshengchengIcon from '@/assets/images/aiboxsimg/wenanshengcheng.png'; // 文案生成
import tupianshengchengIcon from '@/assets/images/aiboxsimg/tupianshengcheng.png'; // 图片生成
import shipinshengchengIcon from '@/assets/images/aiboxsimg/shipinshengcheng.png'; // 视频生成
import yinyveshengchengIcon from '@/assets/images/aiboxsimg/yinyveshengcheng.png'; // 音乐生成
import d3shengchengIcon from '@/assets/images/aiboxsimg/3dshengcheng.png'; // 3D生成
import aipeiyinIcon from '@/assets/images/aiboxsimg/aipeiyin.png'; // AI配音

// AI修图
import jubuchonghuiIcon from '@/assets/images/aiboxsimg/jvbuchonghui.png'; // 局部重绘
import gaoqingxiufuIcon from '@/assets/images/aiboxsimg/gaoqingxiufu.png'; // 高清修复
import zhinengkuotuIcon from '@/assets/images/aiboxsimg/zhinengkuotu.png'; // 智能扩图
import zhinengkoutuIcon from '@/assets/images/aiboxsimg/zhinengkoutu.png'; // 智能抠图

// 电商运营
import logoshejiIcon from '@/assets/images/aiboxsimg/logosheji.png'; // logo设计
import haibaoshejiIcon from '@/assets/images/aiboxsimg/haibaosheji.png'; // 海报设计
import yijianhuanyiIcon from '@/assets/images/aiboxsimg/yijianhuanyi.png'; // 一键换装
import yijianhuanbeijingIcon from '@/assets/images/aiboxsimg/yijianhuanbeijing.png'; // 一键换背景
import shouchishangpintuIcon from '@/assets/images/aiboxsimg/shouchishangpintu.png'; // 手持商品图
import zhaopianshuohuaIcon from '@/assets/images/aiboxsimg/zhaopianshuohua.png'; // 照片说话

// 教学辅助
import jiaoanbianxieIcon from '@/assets/images/aiboxsimg/jiaoanbianxie.png'; // 教案编写
import zhinengchutiIcon from '@/assets/images/aiboxsimg/zhinengchuti.png'; // 智能出题
import jietizhushouIcon from '@/assets/images/aiboxsimg/jietizhushou.png'; // 解题助手
import yueduzhushouIcon from '@/assets/images/aiboxsimg/yveduzhushou.png'; // 阅读助手
import daimashengchengIcon from '@/assets/images/aiboxsimg/daimashengcheng.png'; // 代码生成
import pptshengchengIcon from '@/assets/images/aiboxsimg/pptshengcheng.png'; // PPT生成

// 媒体文案
import xhsIcon from '@/assets/images/aiboxsimg/xhs.png'; // 小红书文案
import gzhIcon from '@/assets/images/aiboxsimg/gzh.png'; // 公众号文案
import dspjiaobenIcon from '@/assets/images/aiboxsimg/dsp.png'; // 短视频脚本 
import dspwenanIcon from '@/assets/images/aiboxsimg/dspwenan.png'; // 短视频文案
import koubogaoIcon from '@/assets/images/aiboxsimg/koubo.png'; // 口播脚本 
import koubowenanIcon from '@/assets/images/aiboxsimg/koubo.png'; // 口播文案
import biaotibaoIcon from '@/assets/images/aiboxsimg/title.png'; // 爆款标题 
import chanpinwenanIcon from '@/assets/images/aiboxsimg/chanpinwenan.png'; // 产品文案

// 美育鉴赏 (注意原文件名拼写)
import wenxuejianshangIcon from '@/assets/images/aiboxsimg/wenxvejianshang.png'; // 文学鉴赏 
import huihuajianshangIcon from '@/assets/images/aiboxsimg/huihuajianshang.png'; // 绘画鉴赏
import shufajianshangIcon from '@/assets/images/aiboxsimg/shufajianshnag.png'; // 书法鉴赏
import diaosujianshangIcon from '@/assets/images/aiboxsimg/diaosujianshang.png'; // 雕塑鉴赏
import yinyuejianshangIcon from '@/assets/images/aiboxsimg/yinyvejianshang.png'; // 音乐鉴赏 
import yingxiangjianshangIcon from '@/assets/images/aiboxsimg/yingxiangjianshang.png'; // 影像鉴赏
import pingmianshejijianshangIcon from '@/assets/images/aiboxsimg/pingmiansheji.png'; // 平面设计鉴赏
import chanpinshejijianshangIcon from '@/assets/images/aiboxsimg/chanpinshejijianshang.png'; // 产品设计鉴赏
import kongjianshejijianshangIcon from '@/assets/images/aiboxsimg/kongjianshejijianshang.png'; // 空间设计鉴赏
import fuzhuangshejijianshangIcon from '@/assets/images/aiboxsimg/fuzhuangshejijianshnag.png'; // 服装设计鉴赏

// 待定
import toBeDetermined1Icon from '@/assets/images/aiboxsimg/to-be-determined-1.png';
import toBeDetermined2Icon from '@/assets/images/aiboxsimg/to-be-determined-2.png';

// --- 工具分类数据 ---
export const categories = [
  {
    id: 'basic',
    name: '基础工具',
    title: '基础工具',
    tools: [
      {
        id: 'text-generate',
        name: '文案生成',
        description: '智能对话与文案创作助手',
        route: 'text-generate'
      },
      {
        id: 'image-generate',
        name: '图片生成',
        description: '文生图、图生图等多种图像创作',
        route: 'image-generate'
      },
      {
        id: 'video-generate',
        name: '视频生成',
        description: 'AI视频创作与编辑工具',
        route: 'video-generate'
      },
      {
        id: 'music-generate',
        name: '音乐生成',
        description: 'AI作曲与音乐创作工具',
        route: 'music-generate'
      },
      {
        id: '3d-generate',
        name: '3D生成',
        description: '3D模型与场景生成',
        route: '3d-generate'
      },
      {
        id: 'voice-generate',
        name: 'AI配音',
        description: '文本转语音与语音克隆',
        route: 'voice-generate'
      }
    ]
  },
  {
    id: 'education',
    name: '教学辅助',
    title: '教学辅助',
    tools: [
      {
        id: 'lesson-plan',
        name: '教案编写',
        description: '智能教案设计与优化',
        route: 'lesson-plan'
      },
      {
        id: 'question-generate',
        name: '智能出题',
        description: '自动生成考试题目与练习题',
        route: 'question-generate'
      },
      {
        id: 'solution-assistant',
        name: '解题助手',
        description: '数学、物理等学科解题指导',
        route: 'solution-assistant'
      },
      {
        id: 'reading-assistant',
        name: '阅读助手',
        description: '阅读理解与文献分析助手',
        route: 'reading-assistant'
      },
      {
        id: 'code-generate',
        name: '代码生成',
        description: '编程代码自动生成与优化',
        route: 'code-generate'
      },
      {
        id: 'ppt-generate',
        name: 'PPT生成',
        description: '智能PPT设计与内容生成',
        route: 'ppt-generate'
      }
    ]
  },
  {
    id: 'ai-image-editing',
    name: 'AI修图',
    title: 'AI修图',
    tools: [
      {
        id: 'inpainting',
        name: '局部重绘',
        description: '智能修复图片局部内容',
        route: 'inpainting'
      },
      {
        id: 'hdr-enhance',
        name: '高清修复',
        description: '提升图片分辨率和清晰度',
        route: 'hdr-enhance'
      },
      {
        id: 'image-expand',
        name: '智能扩图',
        description: '智能扩展图片边缘内容',
        route: 'image-expand'
      },
      {
        id: 'image-matting',
        name: '智能抠图',
        description: '一键抠除图片背景',
        route: 'image-matting'
      }
    ]
  },
  {
    id: 'ecommerce-operations',
    name: '电商运营',
    title: '电商运营',
    tools: [
      {
        id: 'logo-design',
        name: 'logo设计',
        description: '品牌logo智能设计与生成',
        route: 'logo-design'
      },
      {
        id: 'poster-design',
        name: '海报设计',
        description: '电商海报与广告设计',
        route: 'poster-design'
      },
      {
        id: 'one-click-dressing',
        name: '一键换装',
        description: '虚拟试衣与服装更换',
        route: 'one-click-dressing'
      },
      {
        id: 'one-click-background',
        name: '一键换背景',
        description: '智能背景替换与合成',
        route: 'one-click-background'
      },
      {
        id: 'product-handshot',
        name: '手持商品图',
        description: '生成手持商品展示图片',
        route: 'product-handshot'
      },
      {
        id: 'photo-talking',
        name: '照片说话',
        description: '让静态照片动起来说话',
        route: 'photo-talking'
      }
    ]
  },
  {
    id: 'media-copywriting',
    name: '媒体文案',
    title: '媒体文案',
    tools: [
      {
        id: 'xiaohongshu-copy',
        name: '小红书文案',
        description: '小红书平台风格文案创作',
        route: 'xiaohongshu-copy'
      },
      {
        id: 'wechat-copy',
        name: '公众号文案',
        description: '微信公众号文章创作',
        route: 'wechat-copy'
      },
      {
        id: 'short-video-script',
        name: '短视频脚本',
        description: '短视频拍摄脚本创作',
        route: 'short-video-script'
      },
      {
        id: 'short-video-copy',
        name: '短视频文案',
        description: '短视频平台文案创作',
        route: 'short-video-copy'
      },
      {
        id: 'monologue-script',
        name: '口播脚本',
        description: '直播口播稿创作',
        route: 'monologue-script'
      },
      {
        id: 'monologue-copy',
        name: '口播文案',
        description: '口播内容文案创作',
        route: 'monologue-copy'
      },
      {
        id: 'viral-title',
        name: '爆款标题',
        description: '吸引眼球的爆款标题创作',
        route: 'viral-title'
      },
      {
        id: 'product-copy',
        name: '产品文案',
        description: '产品介绍与营销文案',
        route: 'product-copy'
      }
    ]
  },
  {
    id: 'aesthetic-appreciation',
    name: '美育鉴赏',
    title: '美育鉴赏',
    tools: [
      {
        id: 'literature-appreciation',
        name: '文学鉴赏',
        description: '文学作品分析与鉴赏',
        route: 'literature-appreciation'
      },
      {
        id: 'painting-appreciation',
        name: '绘画鉴赏',
        description: '绘画艺术作品鉴赏',
        route: 'painting-appreciation'
      },
      {
        id: 'calligraphy-appreciation',
        name: '书法鉴赏',
        description: '书法艺术作品鉴赏',
        route: 'calligraphy-appreciation'
      },
      {
        id: 'sculpture-appreciation',
        name: '雕塑鉴赏',
        description: '雕塑艺术作品鉴赏',
        route: 'sculpture-appreciation'
      },
      {
        id: 'music-appreciation',
        name: '音乐鉴赏',
        description: '音乐作品分析与鉴赏',
        route: 'music-appreciation'
      },
      {
        id: 'film-appreciation',
        name: '影像鉴赏',
        description: '影视作品分析与鉴赏',
        route: 'film-appreciation'
      },
      {
        id: 'graphic-design-appreciation',
        name: '平面设计鉴赏',
        description: '平面设计作品鉴赏',
        route: 'graphic-design-appreciation'
      },
      {
        id: 'product-design-appreciation',
        name: '产品设计鉴赏',
        description: '产品设计作品鉴赏',
        route: 'product-design-appreciation'
      },
      {
        id: 'space-design-appreciation',
        name: '空间设计鉴赏',
        description: '空间设计作品鉴赏',
        route: 'space-design-appreciation'
      },
      {
        id: 'fashion-design-appreciation',
        name: '服装设计鉴赏',
        description: '服装设计作品鉴赏',
        route: 'fashion-design-appreciation'
      }
    ]
  },
  {
    id: 'to-be-determined',
    name: '待定',
    title: '待定',
    tools: [
      {
        id: 'to-be-determined-1',
        name: '待定工具1',
        description: '待定功能描述',
        route: 'to-be-determined-1'
      },
      {
        id: 'to-be-determined-2',
        name: '待定工具2',
        description: '待定功能描述',
        route: 'to-be-determined-2'
      }
    ]
  }
];

// 最近使用工具 - 添加route属性
export const recentTools = [
  { 
    id: 'text-generate', 
    name: '文案生成', 
    description: '智能对话与文案创作助手', // 可选添加
    route: 'text-generate'  // 必须添加
  },
  { 
    id: 'image-generate', 
    name: '图片生成', 
    description: '文生图、图生图等多种图像创作',
    route: 'image-generate' 
  },
  { 
    id: 'logo-design', 
    name: 'logo设计', 
    description: '品牌logo智能设计与生成',
    route: 'logo-design' 
  }
];

// 热门工具 - 添加route属性
export const popularTools = [
  { 
    id: 'image-generate', 
    name: '图片生成', 
    description: '文生图、图生图等多种图像创作',
    route: 'image-generate' 
  },
  { 
    id: 'text-generate', 
    name: '文案生成', 
    description: '智能对话与文案创作助手',
    route: 'text-generate' 
  },
  { 
    id: 'xiaohongshu-copy', 
    name: '小红书文案', 
    description: '小红书平台风格文案创作',
    route: 'xiaohongshu-copy' 
  }
];

// 添加工具到基础工具的映射关系
export const toolToBaseToolMap = {
  // 文案生成相关工具
  'text-generate': 'text-generate',
  'lesson-plan': 'text-generate',
  'question-generate': 'text-generate',
  'solution-assistant': 'text-generate',
  'reading-assistant': 'text-generate',
  'code-generate': 'text-generate',
  'ppt-generate': 'text-generate',
  'xiaohongshu-copy': 'text-generate',
  'wechat-copy': 'text-generate',
  'short-video-script': 'text-generate',
  'short-video-copy': 'text-generate',
  'monologue-script': 'text-generate',
  'monologue-copy': 'text-generate',
  'viral-title': 'text-generate',
  'product-copy': 'text-generate',
  
  // 图片生成相关工具
  'image-generate': 'image-generate',
  'inpainting': 'image-generate',
  'hdr-enhance': 'image-generate',
  'image-expand': 'image-generate',
  'image-matting': 'image-generate',
  'logo-design': 'image-generate',
  'poster-design': 'image-generate',
  'one-click-dressing': 'image-generate',
  'one-click-background': 'image-generate',
  'product-handshot': 'image-generate',
  'photo-talking': 'image-generate',
  
  // 其他基础工具
  'music-generate': 'music-generate',
  '3d-generate': '3d-generate',
  'video-generate': 'video-generate',
  'voice-generate': 'voice-generate',
  
  // 待定工具
  'to-be-determined-1': 'text-generate',
  'to-be-determined-2': 'image-generate'
}

// 添加分类到基础工具的映射
export const categoryToBaseToolMap = {
  'basic': {
    'text-generate': 'text-generate',
    'image-generate': 'image-generate',
    'music-generate': 'music-generate',
    '3d-generate': '3d-generate',
    'video-generate': 'video-generate',
    'voice-generate': 'voice-generate'
  },
  'education': 'text-generate',
  'media-copywriting': 'text-generate',
  'ai-image-editing': 'image-generate',
  'ecommerce-operations': 'image-generate',
  'aesthetic-appreciation': 'text-generate', // 美育鉴赏也属于文案类
  'to-be-determined': 'text-generate'
}

// 图片生成参数选项
export const imageQualityOptions = [
  { value: '1k', label: '1K' },
  { value: '2k', label: '2K' },
  { value: '4k', label: '4K' }
];

export const aspectRatioOptions = [
  { value: '1:1', label: '1:1' },
  { value: '3:4', label: '3:4' },
  { value: '4:3', label: '4:3' },
  { value: '9:16', label: '9:16' },
  { value: '16:9', label: '16:9' }
];

export const generateCountOptions = [
  { value: 1, label: '1张' },
  { value: 2, label: '2张' },
  { value: 4, label: '4张' },
  { value: 6, label: '6张' },
  { value: 9, label: '9张' }
];

// 音乐生成参数
export const musicStyleOptions = [
  { value: 'pop', label: '流行' },
  { value: 'hiphop', label: '嘻哈' },
  { value: 'chinese', label: '国风' },
  { value: 'dj', label: 'DJ' },
  { value: 'rock', label: '摇滚' },
  { value: 'classical', label: '古典' },
  { value: 'electronic', label: '电子' },
  { value: 'jazz', label: '爵士' }
];

export const emotionOptions = [
  { value: 'happy', label: '快乐' },
  { value: 'relax', label: '放松' },
  { value: 'energetic', label: '活力' },
  { value: 'excited', label: '兴奋' },
  { value: 'melancholy', label: '忧郁' },
  { value: 'romantic', label: '浪漫' },
  { value: 'epic', label: '史诗' },
  { value: 'mysterious', label: '神秘' }
];

// --- 新的常量：工具图标映射 (修改后) ---
export const toolIcons = {
  // 基础工具
  'text-generate': wenanshengchengIcon,
  'image-generate': tupianshengchengIcon,
  'video-generate': shipinshengchengIcon,
  'music-generate': yinyveshengchengIcon,
  '3d-generate': d3shengchengIcon,
  'voice-generate': aipeiyinIcon,

  // AI修图
  'inpainting': jubuchonghuiIcon,
  'hdr-enhance': gaoqingxiufuIcon,
  'image-expand': zhinengkuotuIcon,
  'image-matting': zhinengkoutuIcon,

  // 电商运营
  'logo-design': logoshejiIcon,
  'poster-design': haibaoshejiIcon,
  'one-click-dressing': yijianhuanyiIcon,
  'one-click-background': yijianhuanbeijingIcon,
  'product-handshot': shouchishangpintuIcon,
  'photo-talking': zhaopianshuohuaIcon,

  // 教学辅助
  'lesson-plan': jiaoanbianxieIcon,
  'question-generate': zhinengchutiIcon,
  'solution-assistant': jietizhushouIcon,
  'reading-assistant': yueduzhushouIcon,
  'code-generate': daimashengchengIcon,
  'ppt-generate': pptshengchengIcon,

  // 媒体文案
  'xiaohongshu-copy': xhsIcon,
  'wechat-copy': gzhIcon,
  'short-video-script': dspjiaobenIcon, // 注意键名与文件名映射
  'short-video-copy': dspwenanIcon,
  'monologue-script': koubogaoIcon, // 注意键名与文件名映射
  'monologue-copy': koubowenanIcon, // 注意键名与文件名映射
  'viral-title': biaotibaoIcon, // 注意键名与文件名映射
  'product-copy': chanpinwenanIcon,

  // 美育鉴赏 (注意键名与修正后的文件名映射)
  'literature-appreciation': wenxuejianshangIcon, // 注意键名与文件名映射
  'painting-appreciation': huihuajianshangIcon,
  'calligraphy-appreciation': shufajianshangIcon, // 注意键名与文件名映射
  'sculpture-appreciation': diaosujianshangIcon,
  'music-appreciation': yinyuejianshangIcon, // 注意键名与文件名映射
  'film-appreciation': yingxiangjianshangIcon,
  'graphic-design-appreciation': pingmianshejijianshangIcon,
  'product-design-appreciation': chanpinshejijianshangIcon,
  'space-design-appreciation': kongjianshejijianshangIcon,
  'fashion-design-appreciation': fuzhuangshejijianshangIcon, // 注意键名与文件名映射

  // 待定
  'to-be-determined-1': toBeDetermined1Icon,
  'to-be-determined-2': toBeDetermined2Icon
};

// 工具颜色主题
export const toolColors = {
  'basic': 'var(--primary-color)',
  'education': 'var(--success-color)',
  'ai-image-editing': 'var(--info-color)',
  'ecommerce-operations': 'var(--warning-color)',
  'media-copywriting': 'var(--purple-color)',
  'aesthetic-appreciation': 'var(--pink-color)',
  'to-be-determined': 'var(--gray-color)'
};