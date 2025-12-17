// constants.js
// 工具分类数据
// constants.js
// 工具分类数据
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
        route: 'text-generate',
      },
      {
        id: 'image-generate',
        name: '图片生成',
        description: '文生图、图生图等多种图像创作',
        route: 'image-generate',
      },
      {
        id: 'video-generate',
        name: '视频生成',
        description: 'AI视频创作与编辑工具',
        route: 'video-generate',
      },
      {
        id: 'music-generate',
        name: '音乐生成',
        description: 'AI作曲与音乐创作工具',
        route: 'music-generate',
      },
      {
        id: '3d-generate',
        name: '3D生成',
        description: '3D模型与场景生成',
        route: '3d-generate',
      },
      {
        id: 'voice-generate',
        name: 'AI配音',
        description: '文本转语音与语音克隆',
        route: 'voice-generate',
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
        route: 'lesson-plan',
      },
      {
        id: 'question-generate',
        name: '智能出题',
        description: '自动生成考试题目与练习题',
        route: 'question-generate',
      },
      {
        id: 'solution-assistant',
        name: '解题助手',
        description: '数学、物理等学科解题指导',
        route: 'solution-assistant',
      },
      {
        id: 'reading-assistant',
        name: '阅读助手',
        description: '阅读理解与文献分析助手',
        route: 'reading-assistant',
      },
      {
        id: 'code-generate',
        name: '代码生成',
        description: '编程代码自动生成与优化',
        route: 'code-generate',
      },
      {
        id: 'ppt-generate',
        name: 'PPT生成',
        description: '智能PPT设计与内容生成',
        route: 'ppt-generate',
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
        route: 'inpainting',
      },
      {
        id: 'hdr-enhance',
        name: '高清修复',
        description: '提升图片分辨率和清晰度',
        route: 'hdr-enhance',
      },
      {
        id: 'image-expand',
        name: '智能扩图',
        description: '智能扩展图片边缘内容',
        route: 'image-expand',
      },
      {
        id: 'image-matting',
        name: '智能抠图',
        description: '一键抠除图片背景',
        route: 'image-matting',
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
        route: 'logo-design',
      },
      {
        id: 'poster-design',
        name: '海报设计',
        description: '电商海报与广告设计',
        route: 'poster-design',
      },
      {
        id: 'one-click-dressing',
        name: '一键换装',
        description: '虚拟试衣与服装更换',
        route: 'one-click-dressing',
      },
      {
        id: 'one-click-background',
        name: '一键换背景',
        description: '智能背景替换与合成',
        route: 'one-click-background',
      },
      {
        id: 'product-handshot',
        name: '手持商品图',
        description: '生成手持商品展示图片',
        route: 'product-handshot',
      },
      {
        id: 'photo-talking',
        name: '照片说话',
        description: '让静态照片动起来说话',
        route: 'photo-talking',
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
        route: 'xiaohongshu-copy',
      },
      {
        id: 'wechat-copy',
        name: '公众号文案',
        description: '微信公众号文章创作',
        route: 'wechat-copy',
      },
      {
        id: 'short-video-script',
        name: '短视频脚本',
        description: '短视频拍摄脚本创作',
        route: 'short-video-script',
      },
      {
        id: 'short-video-copy',
        name: '短视频文案',
        description: '短视频平台文案创作',
        route: 'short-video-copy',
      },
      {
        id: 'monologue-script',
        name: '口播脚本',
        description: '直播口播稿创作',
        route: 'monologue-script',
      },
      {
        id: 'monologue-copy',
        name: '口播文案',
        description: '口播内容文案创作',
        route: 'monologue-copy',
      },
      {
        id: 'viral-title',
        name: '爆款标题',
        description: '吸引眼球的爆款标题创作',
        route: 'viral-title',
      },
      {
        id: 'product-copy',
        name: '产品文案',
        description: '产品介绍与营销文案',
        route: 'product-copy',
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
        route: 'literature-appreciation',
      },
      {
        id: 'painting-appreciation',
        name: '绘画鉴赏',
        description: '绘画艺术作品鉴赏',
        route: 'painting-appreciation',
      },
      {
        id: 'calligraphy-appreciation',
        name: '书法鉴赏',
        description: '书法艺术作品鉴赏',
        route: 'calligraphy-appreciation',
      },
      {
        id: 'sculpture-appreciation',
        name: '雕塑鉴赏',
        description: '雕塑艺术作品鉴赏',
        route: 'sculpture-appreciation',
      },
      {
        id: 'music-appreciation',
        name: '音乐鉴赏',
        description: '音乐作品分析与鉴赏',
        route: 'music-appreciation',
      },
      {
        id: 'film-appreciation',
        name: '影像鉴赏',
        description: '影视作品分析与鉴赏',
        route: 'film-appreciation',
      },
      {
        id: 'graphic-design-appreciation',
        name: '平面设计鉴赏',
        description: '平面设计作品鉴赏',
        route: 'graphic-design-appreciation',
      },
      {
        id: 'product-design-appreciation',
        name: '产品设计鉴赏',
        description: '产品设计作品鉴赏',
        route: 'product-design-appreciation',
      },
      {
        id: 'space-design-appreciation',
        name: '空间设计鉴赏',
        description: '空间设计作品鉴赏',
        route: 'space-design-appreciation',
      },
      {
        id: 'fashion-design-appreciation',
        name: '服装设计鉴赏',
        description: '服装设计作品鉴赏',
        route: 'fashion-design-appreciation',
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
        route: 'to-be-determined-1',
      },
      {
        id: 'to-be-determined-2',
        name: '待定工具2',
        description: '待定功能描述',
        route: 'to-be-determined-2',
      }
    ]
  }
]


// 最近使用工具 - 更新示例
export const recentTools = [
  { id: 'text-generate', name: '文案生成', category: '基础工具' },
  { id: 'image-generate', name: '图片生成', category: '基础工具' },
  { id: 'logo-design', name: 'logo设计', category: '电商运营' }
]

// 热门工具 - 更新示例
export const popularTools = [
  { id: 'image-generate', name: '图片生成', category: '基础工具' },
  { id: 'text-generate', name: '文案生成', category: '基础工具' },
  { id: 'xiaohongshu-copy', name: '小红书文案', category: '媒体文案' }
]

// 图片生成参数选项
export const imageQualityOptions = [
  { value: '1k', label: '1K' },
  { value: '2k', label: '2K' },
  { value: '4k', label: '4K' }
]

export const aspectRatioOptions = [
  { value: '1:1', label: '1:1' },
  { value: '3:4', label: '3:4' },
  { value: '4:3', label: '4:3' },
  { value: '9:16', label: '9:16' },
  { value: '16:9', label: '16:9' }
]

export const generateCountOptions = [
  { value: 1, label: '1张' },
  { value: 2, label: '2张' },
  { value: 4, label: '4张' },
  { value: 6, label: '6张' },
  { value: 9, label: '9张' }
]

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
]

export const emotionOptions = [
  { value: 'happy', label: '快乐' },
  { value: 'relax', label: '放松' },
  { value: 'energetic', label: '活力' },
  { value: 'excited', label: '兴奋' },
  { value: 'melancholy', label: '忧郁' },
  { value: 'romantic', label: '浪漫' },
  { value: 'epic', label: '史诗' },
  { value: 'mysterious', label: '神秘' }
]

// 新的常量：工具图标映射
export const toolIcons = {
  // 基础工具
  'text-generate': 'M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.746 0 3.332.477 4.5 1.253v13C19.832 18.477 18.246 18 16.5 18c-1.746 0-3.332.477-4.5 1.253',
  'image-generate': 'M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z',
  'video-generate': 'M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z',
  'music-generate': 'M9 19V6l12-3v13M9 19c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2zm12-3c0 1.105-1.343 2-3 2s-3-.895-3-2 1.343-2 3-2 3 .895 3 2zM9 10l12-3',
  '3d-generate': 'M5 3v4M3 5h4M6 17v4m-2-2h4m5-16l2.286 6.857L21 12l-5.714 2.143L13 21l-2.286-6.857L5 12l5.714-2.143L13 3z',
  'voice-generate': 'M19 11a7 7 0 01-7 7m0 0a7 7 0 01-7-7m7 7v4m0 0H8m4 0h4m-4-8a3 3 0 01-3-3V5a3 3 0 116 0v6a3 3 0 01-3 3z',
  
  // AI修图图标
  'inpainting': 'M7 21h10a2 2 0 002-2V9.414a1 1 0 00-.293-.707l-5.414-5.414A1 1 0 0012.586 3H7a2 2 0 00-2 2v14a2 2 0 002 2z',
  'hdr-enhance': 'M3 9l9-7 9 7v11a2 2 0 01-2 2H5a2 2 0 01-2-2V9z M9 22V12h6v10 M15 12l-3 3-3-3',
  'image-expand': 'M4 8V4m0 0h4M4 4l5 5m11-1V4m0 0h-4m4 0l-5 5M4 16v4m0 0h4m-4 0l5-5m11 5v-4m0 4h-4m4 0l-5-5',
  'image-matting': 'M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2',
  
  // 电商运营图标
  'logo-design': 'M10 20l4-16m4 4l4 4-4 4M6 16l-4-4 4-4',
  'poster-design': 'M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z',
  'one-click-dressing': 'M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z',
  'one-click-background': 'M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z',
  'product-handshot': 'M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z',
  'photo-talking': 'M14.828 14.828a4 4 0 01-5.656 0M9 10h.01M15 10h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z',
}

// 工具颜色主题
export const toolColors = {
  'basic': 'var(--primary-color)',
  'education': 'var(--success-color)',
  'ai-image-editing': 'var(--info-color)',
  'ecommerce-operations': 'var(--warning-color)',
  'media-copywriting': 'var(--purple-color)',
  'aesthetic-appreciation': 'var(--pink-color)',
  'to-be-determined': 'var(--gray-color)'
}