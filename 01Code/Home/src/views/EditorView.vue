<!-- src/views/EditorView.vue -->
<template>
  <div class="editor-container">
    <!-- 画布元素，必须指定 id -->
    <canvas ref="canvasRef" id="editor-canvas"></canvas>
  </div>
</template>

<script setup>
import { onMounted, ref, onBeforeUnmount } from 'vue';
import LGraph from 'litegraph.js'; 
import 'litegraph.js/css/litegraph.css';

// 引入 mock 数据和注册函数
import { mockComfyNodes } from '@/mock/nodes_data';
import { registerNodes } from '@/utils/nodeRegistrar';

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
  // --- 1. 先注册节点 ---
  // 这一步必须在 new LGraph() 之前或者之后都可以，但必须在 add Node 之前
  registerNodes(mockComfyNodes);

  // --- 2. 初始化画布 ---
  graph = new LGraph.LGraph();
  canvas = new LGraph.LGraphCanvas(canvasRef.value, graph);
  
  // 开启搜索框 (双击画布会弹出)
  canvas.allow_searchbox = true;
  
  resizeCanvas();
  graph.start();

  const loaderType = getNodeType("CheckpointLoaderSimple");
  const loaderNode = LGraph.LiteGraph.createNode(loaderType);
  if (loaderNode) {
    loaderNode.title="CheckpointLoaderSimple(Checkpoint简易加载器)"
    loaderNode.pos = [50, 50]; // 左上角
    graph.add(loaderNode);
  }

  // B. 空 Latent
  const emptyLatentType = getNodeType("EmptyLatentImage");
  const emptyLatentNode = LGraph.LiteGraph.createNode(emptyLatentType);
  if (emptyLatentNode) {
    emptyLatentNode.title="空Latent"
    emptyLatentNode.pos = [50, 400]; // 放在加载器下面
    graph.add(emptyLatentNode);
  }

  // C. CLIP 文本编码 (正向)
  const clipType = getNodeType("CLIPTextEncode"); // 只要包含这个词就能找到
  const posPrompt = LGraph.LiteGraph.createNode(clipType);
  if (posPrompt) {
    posPrompt.title = "正向提示词 (Positive)";
    posPrompt.pos = [450, 50];
    posPrompt.size = [350, 200]; 
    posPrompt.widgets[0].value = "masterpiece, best quality, 1girl"; 
    graph.add(posPrompt);
  }

  // D. CLIP 文本编码 (负向) - 复用同一个类型
  const negPrompt = LGraph.LiteGraph.createNode(clipType);
  if (negPrompt) {
    negPrompt.title = "负向提示词 (Negative)";
    negPrompt.pos = [450, 350];
    posPrompt.size = [350, 200];
    negPrompt.widgets[0].value = "bad quality, blurred";
    graph.add(negPrompt);
  }

  // E. KSampler 采样器
  const samplerType = getNodeType("KSampler"); // 注意：因为你的mock数据里是"K采样器"，辅助函数里做了特殊处理
  const samplerNode = LGraph.LiteGraph.createNode(samplerType);
  if (samplerNode) {
    samplerNode.title="K采样器"
     samplerNode.pos = [900, 150];
    graph.add(samplerNode);
  }

  const vaeDecodeType = getNodeType("VAEDecode");
  const vaeDecodeNode = LGraph.LiteGraph.createNode(vaeDecodeType);
  if (vaeDecodeNode) {
    vaeDecodeNode.title="VAEDecode(VAE解码)"
    vaeDecodeNode.pos = [1250, 150];
    graph.add(vaeDecodeNode);
  }

  const saveImage=getNodeType("SaveImage");
  const saveImageNode=LGraph.LiteGraph.createNode(saveImage);
  if(saveImageNode){
    saveImageNode.title="SaveImage(保存图像)"
    saveImageNode.pos = [1500, 150];
    graph.add(saveImageNode);
  }

  const vaeEncodeType = getNodeType("VAEEncode");
  const vaeEncodeNode = LGraph.LiteGraph.createNode(vaeEncodeType);
  if (vaeEncodeNode) {
    vaeEncodeNode.title="VAEEncode(VAE编码)"
    vaeEncodeNode.pos = [1120, 100];
    graph.add(vaeEncodeNode);
  }

  // --- 4. 自动连线 (加了判空，防止节点创建失败导致报错) ---
  if (loaderNode && samplerNode && emptyLatentNode && posPrompt && negPrompt && vaeDecodeNode && saveImageNode) {
     loaderNode.connect(0, samplerNode, 0); // Model -> KSampler
    
    loaderNode.connect(1, posPrompt, 0);   // CLIP -> Positive
    loaderNode.connect(1, negPrompt, 0);   // CLIP -> Negative

    // 3. 条件连接 (Prompts -> KSampler)
    posPrompt.connect(0, samplerNode, 1);  // Positive -> positive
    negPrompt.connect(0, samplerNode, 2);  // Negative -> negative

    emptyLatentNode.connect(0, samplerNode, 3); 
    samplerNode.connect(0, vaeDecodeNode, 0);

    // 6. VAE 模型加载连接 (Loader -> VAE Decode)
    loaderNode.connect(2, vaeDecodeNode, 1);

    // 7. 保存图像连接 (VAE Decode -> Save Image)
    vaeDecodeNode.connect(0, saveImageNode, 0);
  }
  graph.setDirtyCanvas(true, true);
  window.addEventListener('resize', resizeCanvas);
});

onBeforeUnmount(() => {
  window.removeEventListener('resize', resizeCanvas);
  if(graph) graph.stop();
});
</script>

<style scoped>
/* 容器设为全屏，背景色设为深灰 (ComfyUI 风格) */
.editor-container {
  width: 100vw;
  height: 100vh;
  background: #1e1e1e;
  overflow: hidden;
  margin: 0;
  padding: 0;
  position: absolute; /* 强制覆盖 */
  top: 0;
  left: 0;
}
</style>