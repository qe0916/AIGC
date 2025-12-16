<!-- src/views/EditorView.vue -->
<template>
  <div class="app-layout">
    
    <!-- 1. 侧边栏  -->
    <ComfyUISidebar />

    <!-- 2. 画布区域 (全屏) -->
    <div class="canvas-wrapper" @drop="handleDrop" @dragover="handleDragOver">
      <canvas ref="canvasRef" id="editor-canvas"></canvas>
      
      <!-- 悬浮按钮 -->
      <div class="toolbar">
        <button class="run-btn" @click="handleRun">▶ 生成</button>
      </div>
    </div>

  </div>
</template>

<script setup>
import { onMounted, ref, onBeforeUnmount } from 'vue';
import LGraph from 'litegraph.js'; 
import 'litegraph.js/css/litegraph.css';
// 引入 mock 数据和注册函数
import { mockComfyNodes } from '@/mock/nodes_data';
import { registerNodes } from '@/utils/nodeRegistrar';
import {graphToPrompt} from '@/utils/workflowSerializer'
import ComfyUISidebar from '@/components/comfyUI/comfyUISidebar.vue';

const canvasRef = ref(null);
let graph = null;
let canvas = null;

// 先声明函数
const resizeCanvas = () => {
  if (!canvasRef.value) return;
  const container = canvasRef.value.parentElement;
  canvasRef.value.width = container.clientWidth;
  canvasRef.value.height = container.clientHeight;
  if(canvas) canvas.resize(); 
}

const getNodeType = (keyword) => {
  const allKeys = Object.keys(mockComfyNodes);
  
  // 2. 尝试找到包含关键词的 key (兼容 "CheckpointLoaderSimple(...)" 这种格式)
  let targetKey = allKeys.find(key => key.includes(keyword));
  
  if (!targetKey) {
    if (keyword === "KSampler") targetKey = "K采样器"; // 手动兜底
    if (keyword === "EmptyLatentImage") targetKey = "EmptyLatentImage(空图像)";
    if(keyword === "CheckpointLoaderSimple") targetKey= "CheckpointLoaderSimple(Checkpoint简易加载器)";
    if(keyword === "CLIPTextEncode") targetKey= "CLIPTextEncode(CLIP文本编码)";
    if(keyword === "VAEDecode") targetKey= "VAEDecode(VAE解码)";
    if(keyword === "VAEEncode") targetKey= "VAEEncode(VAE编码)";
  }

  if (!targetKey) {
    console.error(`未找到包含 "${keyword}" 的节点，请检查 mock 数据`);
    return "";
  }

  // 3. 获取该节点的 category
  const category = mockComfyNodes[targetKey].category;

  // 4. 拼接成 LiteGraph 注册时的完整 ID
  // 假设你的 registerNodes 工具是将节点注册为: "Comfy/category/Key"
  return `Comfy/${category}/${targetKey}`;
};


onMounted(() => {
  // 1. 注册节点
  registerNodes(mockComfyNodes);

  // 2. 初始化画布
  graph = new LGraph.LGraph();
  canvas = new LGraph.LGraphCanvas(canvasRef.value, graph);
  canvas.allow_searchbox = true;
  resizeCanvas();
  graph.start();

  // === 3. 初始化默认工作流 (更稳健的写法) ===
  // 辅助函数：直接根据 mock 数据中的 category 生成类型字符串
  const getFullType = (key) => {
    const nodeDef = mockComfyNodes[key];
    if (!nodeDef) {
      console.warn(`Mock数据中找不到节点: ${key}`);
      return null;
    }
    return `Comfy/${nodeDef.category}/${key}`;
  };

  // 创建节点 (使用 Mock 数据里的准确 Key)
  const loaderType = getFullType("CheckpointLoaderSimple");
  const loaderNode = LGraph.LiteGraph.createNode(loaderType);
  if (loaderNode) {
    loaderNode.pos = [50, 50];
    graph.add(loaderNode);
  }

  const emptyLatentType = getFullType("EmptyLatentImage");
  const emptyLatentNode = LGraph.LiteGraph.createNode(emptyLatentType);
  if (emptyLatentNode) {
    emptyLatentNode.pos = [50, 400];
    graph.add(emptyLatentNode);
  }

  const clipType = getFullType("CLIPTextEncode");
  const posPrompt = LGraph.LiteGraph.createNode(clipType);
  if (posPrompt) {
    posPrompt.title = "正向提示词 (Positive)";
    posPrompt.pos = [450, 50];
    posPrompt.widgets[0].value = "masterpiece, best quality";
    graph.add(posPrompt);
  }

  const negPrompt = LGraph.LiteGraph.createNode(clipType);
  if (negPrompt) {
    negPrompt.title = "负向提示词 (Negative)";
    negPrompt.pos = [450, 350];
    negPrompt.widgets[0].value = "bad quality, blurred";
    graph.add(negPrompt);
  }

  const samplerType = getFullType("KSampler");
  const samplerNode = LGraph.LiteGraph.createNode(samplerType);
  if (samplerNode) {
    samplerNode.pos = [900, 150];
    graph.add(samplerNode);
  }

  const vaeDecodeType = getFullType("VAEDecode");
  const vaeDecodeNode = LGraph.LiteGraph.createNode(vaeDecodeType);
  if (vaeDecodeNode) {
    vaeDecodeNode.pos = [1250, 150];
    graph.add(vaeDecodeNode);
  }

  const saveImageType = getFullType("SaveImage");
  const saveImageNode = LGraph.LiteGraph.createNode(saveImageType);
  if (saveImageNode) {
    saveImageNode.pos = [1500, 150];
    graph.add(saveImageNode);
  }

  // === 4. 自动连线 ===
  // 确保所有节点都创建成功才连线，防止报错
  if (loaderNode && samplerNode && emptyLatentNode && posPrompt && negPrompt && vaeDecodeNode && saveImageNode) {
    loaderNode.connect(0, samplerNode, 0); // Model
    loaderNode.connect(1, posPrompt, 0);   // CLIP
    loaderNode.connect(1, negPrompt, 0);   // CLIP
    loaderNode.connect(2, vaeDecodeNode, 1); // VAE

    posPrompt.connect(0, samplerNode, 1);
    negPrompt.connect(0, samplerNode, 2);
    
    emptyLatentNode.connect(0, samplerNode, 3);
    
    samplerNode.connect(0, vaeDecodeNode, 0);
    vaeDecodeNode.connect(0, saveImageNode, 0);
  }

  window.addEventListener('resize', resizeCanvas);
});
const handleRun = async () => {
  if (!graph) return;

  // 1. 生成数据 (这一步就是未来发给 Java 后端的内容)
  const promptJson = graphToPrompt(graph);
  console.log("正在提交的任务数据:", JSON.stringify(promptJson, null, 2));
  alert("任务已提交！请按 F12 查看控制台生成的 JSON 数据。");

  // 2. 模拟后端处理中...
  const runBtn = document.querySelector('.run-btn');
  runBtn.innerText = "生成中...";
  runBtn.style.background = "#555";
  
  // 假装跑了 2 秒
  setTimeout(() => {
    finishSimulation();
    runBtn.innerText = "▶ 开始生成";
    runBtn.style.background = "#6c5ce7";
  }, 2000);
};

// 模拟生成完成
const finishSimulation = () => {
  // 1. 找到 SaveImage 节点 (根据 title 或者 comfyClass 找)
  const saveNode = graph._nodes.find(n => n.comfyClass === "SaveImage");
  
  if (saveNode) {
    // 2. 准备一张测试图 (这里用一张随机的风景图)
    const imgUrl = "https://picsum.photos/512/512"; // 随机图源
    
    // 3. 创建 Image 对象并加载
    const imgObj = new Image();
    imgObj.src = imgUrl;
    imgObj.onload = () => {
      // 图片加载好后，把图片存到节点对象里
      saveNode.properties["image_data"] = imgObj;
      
      // === 核心黑科技：重写这个节点的绘制方法 ===
      // LiteGraph 允许在这个方法里自定义画图
      saveNode.onDrawBackground = function(ctx) {
        if (this.properties["image_data"]) {
          // 保持比例绘制图片
          const img = this.properties["image_data"];
          // 绘制到节点内部 (x, y, w, h)
          // 稍微留点边距 (标题栏高度约 30)
          ctx.drawImage(img, 5, 30, this.size[0]-10, this.size[1]-35);
        }
      };

      // 4. 强制调整节点大小以适应图片 (512x512 显示太大了，缩小点显示)
      saveNode.setSize([230, 250]); 
      
      // 5. 标记节点内容改变，请求重绘
      saveNode.setDirtyCanvas(true, true); 
    };
  }
};

onBeforeUnmount(() => {
  window.removeEventListener('resize', resizeCanvas);
  if(graph) graph.stop();
});

const handleDragOver = (e) => {
  e.preventDefault(); 
};

const handleDrop = (e) => {
  e.preventDefault();
  
  // 1. 获取拖过来的节点类型
  const nodeType = e.dataTransfer.getData('nodeType');
  if (!nodeType || !graph) return;

  // 2. 创建节点
  const node = LGraph.LiteGraph.createNode(nodeType);
  if (node) {
   if (canvas) {
        // convertEventToCanvasOffset 返回的是 [x, y] 数组
        // 注意：这个方法在 LiteGraph 较新版本中可用
        node.pos = canvas.convertEventToCanvasOffset(e);
    } else {
        // 兜底方案 (手动计算)
        // 只有当 canvas 对象未初始化时才会用到这里
        node.pos = [e.clientX, e.clientY];
    }
    // 稍微修正一下，让鼠标位于节点的中心，而不是左上角 (可选)
    node.pos[0] -= 100; 
    node.pos[1] -= 30;

    graph.add(node);
  }
};


</script>

<style scoped>
/* 容器设为全屏，背景色设为深灰 (ComfyUI 风格) */
.app-layout {
  position: fixed; /* 关键：改为 fixed，强制固定在视口 */
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;

  width: 100vw;
  height: 100vh;
  background: #000;
  overflow: hidden;
}

.canvas-wrapper {
  width: 100%;
  height: 100%;
  /* 这里的 flex: 1 不需要了，因为没有 flex 容器了 */
}

.toolbar {
  position: absolute;
  top: 20px;
  right: 20px;
  z-index: 100;
}

.run-btn {
  background: #6c5ce7; /* 琥珀紫 */
  color: white;
  border: none;
  padding: 12px 24px;
  font-size: 16px;
  font-weight: bold;
  border-radius: 8px;
  cursor: pointer;
  box-shadow: 0 4px 15px rgba(0,0,0,0.3);
  transition: all 0.2s;
}

.run-btn:hover {
  background: #a29bfe;
  transform: translateY(-2px);
}

.run-btn:active {
  transform: translateY(0);
}


</style>