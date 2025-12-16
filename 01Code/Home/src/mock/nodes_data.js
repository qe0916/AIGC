// src/mock/nodes_data.js
// 这模拟了 Java 后端返回的 JSON 数据
export const mockComfyNodes = {
  "CheckpointLoaderSimple(Checkpoint简易加载器)": {
    "input": {
      "required": {
        "ckpt_name": [
          // 下拉菜单类型的参数
          ["v1-5-pruned.ckpt", "sd_xl_base_1.0.safetensors", "anything-v3.ckpt"], 
          { "default": "v1-5-pruned.ckpt" }
        ]
      }
    },
    "output": ["MODEL", "CLIP", "VAE"], // 输出3个接口
    "display_name": "Load Checkpoint",
    "category": "loaders"
  },
  "EmptyLatentImage(空图像)": {
    "input": {
      "required": {
        "width": ["INT", { "default": 512, "min": 64, "max": 2048 }],
        "height": ["INT", { "default": 512, "min": 64, "max": 2048 }],
        "batch_size": ["INT", { "default": 1, "min": 1, "max": 64 }]
      }
    },
    "output": ["LATENT"],
    "display_name": "Empty Latent Image",
    "category": "latent"
  },
  "K采样器": {
    "input": {
      "required": {
        "model": ["MODEL"], // 连接点
        "seed": ["INT", { "default": 0, "min": 0, "max": 0xffffffffffffffff }],
        "steps": ["INT", { "default": 20, "min": 1, "max": 10000 }],
        "cfg": ["FLOAT", { "default": 8.0, "min": 0.0, "max": 100.0 }],
        "sampler_name": [
          ["euler", "euler_ancestral", "heun", "dpm_2"], 
          { "default": "euler" }
        ],
        "scheduler": [
          ["normal", "karras", "exponential"], 
          { "default": "normal" }
        ],
        "positive": ["CONDITIONING"], // 连接点
        "negative": ["CONDITIONING"], // 连接点
        "latent_image": ["LATENT"],   // 连接点
        "denoise": ["FLOAT", { "default": 1.0, "min": 0.0, "max": 1.0 }]
      }
    },
    "output": ["LATENT"],
    "display_name": "KSampler",
    "category": "sampling"
  },
  "CLIPTextEncode(CLIP文本编码)": {
    "input": {
      "required": {
        "text": ["STRING", { "multiline": true, "default": "beautiful scenery, 8k resolution" }], 
        "clip": ["CLIP"] // 需要连接模型加载器的 CLIP 输出
      }
    },
    "output": ["CONDITIONING"], // 输出给 KSampler
    "display_name": "CLIP Text Encode (Prompt)",
    "category": "conditioning"
  },
"VAEDecode(VAE解码)": {
    "input": {
      "required": {
        "samples": ["LATENT"], // 来自 KSampler
        "vae": ["VAE"]         // 来自模型加载器
      }
    },
    "output": ["IMAGE"],
    "display_name": "VAE Decode",
    "category": "latent"
  },

  "VAEEncode(VAE编码)": {
    "input": {
      "required": {
        "pixels": ["IMAGE"], 
        "vae": ["VAE"]
      }
    },
    "output": ["LATENT"],
    "display_name": "VAE Encode",
    "category": "latent"
  },

  // === 新增 3: 保存图片 (显示结果) ===
  "SaveImage(保存图片)": {
    "input": {
      "required": {
        "images": ["IMAGE"],
        "filename_prefix": ["STRING", { "default": "ComfyUI" }]
      }
    },
    "output": [], // 没有输出，它是终点
    "display_name": "Save Image",
    "category": "image"
  },
};

export default mockComfyNodes;