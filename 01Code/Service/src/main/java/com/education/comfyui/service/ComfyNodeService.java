package com.comfyui.service;

import com.comfyui.entity.ComfyNode;
import com.comfyui.repository.ComfyNodeRepository;
import com.google.gson.Gson;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ComfyNodeService {

    private final ComfyNodeRepository nodeRepository;
    private final Gson gson = new Gson();

    /**
     * 获取所有节点（前端格式）
     */
    public Map<String, Object> getAllNodesForFrontend() {
        List<ComfyNode> nodes = nodeRepository.findByIsEnabledTrueOrderByCategoryAscNameAsc();
        
        if (nodes.isEmpty()) {
            return getDefaultNodes();
        }

        Map<String, Object> result = new HashMap<>();
        for (ComfyNode node : nodes) {
            Map<String, Object> nodeData = new HashMap<>();
            nodeData.put("input", node.getInputSchema() != null ? gson.fromJson(node.getInputSchema(), Object.class) : null);
            nodeData.put("output", node.getOutputTypes() != null ? gson.fromJson(node.getOutputTypes(), Object.class) : List.of());
            nodeData.put("display_name", node.getDisplayName());
            nodeData.put("category", node.getCategory());
            result.put(node.getName(), nodeData);
        }
        return result;
    }

    /**
     * 获取默认节点数据
     */
    public Map<String, Object> getDefaultNodes() {
        Map<String, Object> nodes = new HashMap<>();
        
        // CheckpointLoaderSimple
        nodes.put("CheckpointLoaderSimple", Map.of(
                "input", Map.of("required", Map.of(
                        "ckpt_name", List.of(List.of("v1-5-pruned.ckpt", "sd_xl_base_1.0.safetensors"), Map.of("default", "v1-5-pruned.ckpt"))
                )),
                "output", List.of("MODEL", "CLIP", "VAE"),
                "display_name", "Checkpoint加载器",
                "category", "loaders"
        ));

        // EmptyLatentImage
        nodes.put("EmptyLatentImage", Map.of(
                "input", Map.of("required", Map.of(
                        "width", List.of("INT", Map.of("default", 512, "min", 64, "max", 2048)),
                        "height", List.of("INT", Map.of("default", 512, "min", 64, "max", 2048)),
                        "batch_size", List.of("INT", Map.of("default", 1, "min", 1, "max", 64))
                )),
                "output", List.of("LATENT"),
                "display_name", "空Latent图像",
                "category", "latent"
        ));

        // CLIPTextEncode
        nodes.put("CLIPTextEncode", Map.of(
                "input", Map.of("required", Map.of(
                        "text", List.of("STRING", Map.of("multiline", true, "default", "")),
                        "clip", List.of("CLIP")
                )),
                "output", List.of("CONDITIONING"),
                "display_name", "CLIP文本编码(提示词)",
                "category", "conditioning"
        ));

        // KSampler
        nodes.put("KSampler", Map.of(
                "input", Map.of("required", Map.of(
                        "model", List.of("MODEL"),
                        "seed", List.of("INT", Map.of("default", 0)),
                        "steps", List.of("INT", Map.of("default", 20, "min", 1, "max", 10000)),
                        "cfg", List.of("FLOAT", Map.of("default", 8.0, "min", 0.0, "max", 100.0)),
                        "sampler_name", List.of(List.of("euler", "euler_ancestral"), Map.of("default", "euler")),
                        "scheduler", List.of(List.of("normal", "karras"), Map.of("default", "normal")),
                        "positive", List.of("CONDITIONING"),
                        "negative", List.of("CONDITIONING"),
                        "latent_image", List.of("LATENT"),
                        "denoise", List.of("FLOAT", Map.of("default", 1.0, "min", 0.0, "max", 1.0))
                )),
                "output", List.of("LATENT"),
                "display_name", "K采样器",
                "category", "sampling"
        ));

        // VAEDecode
        nodes.put("VAEDecode", Map.of(
                "input", Map.of("required", Map.of(
                        "samples", List.of("LATENT"),
                        "vae", List.of("VAE")
                )),
                "output", List.of("IMAGE"),
                "display_name", "VAE解码",
                "category", "latent"
        ));

        // SaveImage
        nodes.put("SaveImage", Map.of(
                "input", Map.of("required", Map.of(
                        "images", List.of("IMAGE"),
                        "filename_prefix", List.of("STRING", Map.of("default", "ComfyUI"))
                )),
                "output", List.of(),
                "display_name", "保存图像",
                "category", "image"
        ));

        return nodes;
    }
}
