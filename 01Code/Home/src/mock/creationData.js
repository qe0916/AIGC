// src/mock/creationData.js

export const creationList = [
  {
    id: 1,
    title: "赛博朋克风城市夜景",
    cover: "https://images.unsplash.com/photo-1605218427306-633ba88c9ae3?q=80&w=800&auto=format&fit=crop",
    type: "image",
    tool: "WebUI",
    createTime: "2023-10-24 14:30",
    status: "published",
    detail: {
      prompt: "cyberpunk city, night, neon lights, rain, reflection, futuristic buildings, 8k, highly detailed",
      negativePrompt: "low quality, blurry, watermark, text, bad anatomy, deformed",
      model: "RevAnimated_v1.2.2",
      size: "1024x1024",
      sampler: "DPM++ 2M Karras",
      seed: 1234567890
    },
    stats: { likes: 120, downloads: 45 }
  },
  {
    id: 2,
    title: "古风汉服少女模型 (LoRA)",
    cover: "https://images.unsplash.com/photo-1614607242094-b1b2cf769ff3?q=80&w=800&auto=format&fit=crop",
    type: "model",
    tool: "训练LoRA",
    createTime: "2023-10-22 18:20",
    status: "published",
    detail: {
      prompt: "hanfu, chinese traditional clothes, girl, garden, masterpiece, best quality",
      model: "SD 1.5 Base",
      size: "144MB",
      sampler: "Euler a"
    },
    stats: { likes: 890, downloads: 1200 }
  },
  {
    id: 3,
    title: "智能音箱产品演示视频",
    cover: "https://images.unsplash.com/photo-1558089687-f282ffcbc126?q=80&w=800&auto=format&fit=crop",
    type: "video",
    tool: "Runway Gen-2",
    createTime: "2023-10-23 09:15",
    status: "auditing",
    detail: {
      prompt: "smart speaker on table, cinematic lighting, slow motion, 4k",
      size: "1920x1080",
      sampler: "Default"
    },
    stats: { likes: 34, downloads: 12 }
  },
  {
    id: 4,
    title: "电商一键换装工作流",
    cover: "https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?q=80&w=800&auto=format&fit=crop",
    type: "workflow",
    tool: "ComfyUI",
    createTime: "2023-10-21 11:00",
    status: "draft",
    detail: {
      prompt: "workflow for e-commerce, cloth changing, inpainting, controlnet",
      model: "SDXL 1.0",
      sampler: "LMS"
    },
    stats: { likes: 0, downloads: 0 }
  },
  {
    id: 5,
    title: "3D 卡通兔子建模",
    cover: "https://images.unsplash.com/photo-1633511090164-b43840ea1607?q=80&w=800&auto=format&fit=crop",
    type: "3d",
    tool: "Tripo",
    createTime: "2023-10-20 16:45",
    status: "published",
    detail: {
      prompt: "cute rabbit, cartoon style, 3d render, clay material, blind box style",
      model: "Tripo V2",
      size: "OBJ Format"
    },
    stats: { likes: 210, downloads: 88 }
  },
  {
    id: 6,
    title: "古风背景纯音乐",
    cover: "https://images.unsplash.com/photo-1511379938547-c1f69419868d?q=80&w=800&auto=format&fit=crop",
    type: "audio",
    tool: "Suno",
    createTime: "2023-10-19 14:20",
    status: "published",
    detail: {
      prompt: "traditional chinese instruments, guqin, flute, relaxing, background music",
      model: "Suno V3",
      size: "3:45"
    },
    stats: { likes: 56, downloads: 23 }
  },
  {
    id: 7,
    title: "Stable Diffusion 学习笔记",
    cover: "https://images.unsplash.com/photo-1517842645767-c639042777db?q=80&w=800&auto=format&fit=crop",
    type: "note",
    tool: "笔记",
    createTime: "2023-10-18 10:00",
    status: "published",
    detail: {
      prompt: "记录了关于 ControlNet 的使用心得和参数调试技巧...",
      model: "N/A",
      size: "Markdown"
    },
    stats: { likes: 15, downloads: 5 }
  },
  {
    id: 8,
    title: "未来机甲概念图 (草稿)",
    cover: "https://images.unsplash.com/photo-1612152605347-f93296cb657d?q=80&w=800&auto=format&fit=crop",
    type: "image",
    tool: "Midjourney",
    createTime: "2023-10-25 09:30",
    status: "draft",
    detail: {
      prompt: "mecha robot, futuristic war, explosion, detailed armor",
      model: "MJ V6",
      size: "16:9"
    },
    stats: { likes: 0, downloads: 0 }
  }
];