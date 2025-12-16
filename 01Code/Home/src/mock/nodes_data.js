// src/mock/nodes_data.js
// 这模拟了 Java 后端返回的 JSON 数据
export const mockComfyNodes = {
  // 注意：这里的 Key 必须是英文，和 ComfyUI 原生保持一致
  // 代码里的 getFullType("CheckpointLoaderSimple") 就是在找这里的 Key
  "CheckpointLoaderSimple": {
    "input": {
      "required": {
        "ckpt_name": [
          ["v1-5-pruned.ckpt", "sd_xl_base_1.0.safetensors", "anything-v3.ckpt"], 
          { "default": "v1-5-pruned.ckpt" }
        ]
      }
    },
    "output": ["MODEL", "CLIP", "VAE"],
    "display_name": "Checkpoint加载器", // 这里才是显示在界面上的中文
    "category": "loaders"
  },
  "EmptyLatentImage": {
    "input": {
      "required": {
        "width": ["INT", { "default": 512, "min": 64, "max": 2048 }],
        "height": ["INT", { "default": 512, "min": 64, "max": 2048 }],
        "batch_size": ["INT", { "default": 1, "min": 1, "max": 64 }]
      }
    },
    "output": ["LATENT"],
    "display_name": "空Latent图像",
    "category": "latent"
  },
  "CLIPTextEncode": {
    "input": {
      "required": {
        "text": ["STRING", { "multiline": true, "default": "" }], 
        "clip": ["CLIP"]
      }
    },
    "output": ["CONDITIONING"],
    "display_name": "CLIP文本编码(提示词)",
    "category": "conditioning"
  },
  "KSampler": {
    "input": {
      "required": {
        "model": ["MODEL"],
        "seed": ["INT", { "default": 0, "min": 0, "max": 0xffffffffffffffff }],
        "steps": ["INT", { "default": 20, "min": 1, "max": 10000 }],
        "cfg": ["FLOAT", { "default": 8.0, "min": 0.0, "max": 100.0 }],
        "sampler_name": [["euler", "euler_ancestral"], { "default": "euler" }],
        "scheduler": [["normal", "karras"], { "default": "normal" }],
        "positive": ["CONDITIONING"],
        "negative": ["CONDITIONING"],
        "latent_image": ["LATENT"],
        "denoise": ["FLOAT", { "default": 1.0, "min": 0.0, "max": 1.0 }]
      }
    },
    "output": ["LATENT"],
    "display_name": "K采样器",
    "category": "sampling"
  },
  "VAEDecode": {
    "input": {
      "required": {
        "samples": ["LATENT"],
        "vae": ["VAE"]
      }
    },
    "output": ["IMAGE"],
    "display_name": "VAE解码",
    "category": "latent"
  },
  "VAEEncode": {
    "input": {
      "required": {
        "pixels": ["IMAGE"],
        "vae": ["VAE"]
      }
    },
    "output": ["LATENT"],
    "display_name": "VAE编码",
    "category": "latent"
  },
  "SaveImage": {
    "input": {
      "required": {
        "images": ["IMAGE"],
        "filename_prefix": ["STRING", { "default": "ComfyUI" }]
      }
    },
    "output": [],
    "display_name": "保存图像",
    "category": "image"
  }
};

export default mockComfyNodes;