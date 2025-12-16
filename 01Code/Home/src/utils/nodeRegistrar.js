// src/utils/nodeRegistrar.js
import { LiteGraph } from 'litegraph.js';

export function registerNodes(nodeDefs) {
  // 遍历 JSON 中的每一个节点定义
  for (const [className, nodeData] of Object.entries(nodeDefs)) {
    
    // --- 1. 使用 class 继承 LGraphNode (解决缺少基础方法的问题) ---
    class ComfyDynamicNode extends LiteGraph.LGraphNode {
      constructor() {
        super(); // 必须调用父类构造函数
        
        // 保存原始类名 (序列化/后端交互用)
        this.comfyClass = className;
        // 实例标题 (显示在画布节点头部)
        this.title = nodeData.display_name || className;
        
        // 默认大小
        let calculatedWidth = 220;
        let calculatedHeight = 60;

        // -- A. 处理输入 (Inputs & Widgets) --
        const inputs = nodeData.input.required || {};
        
        for (const [name, config] of Object.entries(inputs)) {
          const typeStr = config[0]; // 类型定义
          const settings = config[1] || {};

          // === 情况 1: 下拉菜单 (Array) ===
          if (Array.isArray(typeStr)) {
            this.addWidget("combo", name, settings.default || typeStr[0], (v) => {
              this.properties[name] = v;
            }, { values: typeStr });
            
            this.addProperty(name, settings.default || typeStr[0]);

            // 计算下拉框需要的宽度
            let maxOptionLength = 0;
            if(typeStr && typeStr.length > 0){
               typeStr.forEach(str => {
                   if(typeof str === 'string' && str.length > maxOptionLength){
                       maxOptionLength = str.length;
                   }
               });
            }
            // 估算字符宽度 (10px per char + padding)
            const requiredWidth = (maxOptionLength * 10) + 60;
            if (requiredWidth > calculatedWidth) calculatedWidth = requiredWidth;
          }
          
          // === 情况 2: 数字 (INT/FLOAT) ===
          else if (typeStr === "INT" || typeStr === "FLOAT") {
            this.addWidget("number", name, settings.default || 0, (v) => {
              this.properties[name] = v;
            }, { 
              min: settings.min, 
              max: settings.max, 
              step: typeStr === "FLOAT" ? 0.01 : 1, // 优化步长
              precision: typeStr === "FLOAT" ? 3 : 0 
            });
            this.addProperty(name, settings.default || 0);
          }
          
          // === 情况 3: 字符串 (STRING) ===
          else if (typeStr === "STRING") {
            // 检查是否需要多行文本 (mock数据里写了 multiline: true)
            if (settings.multiline) {
              this.addWidget("text", name, settings.default || "", (v) => {
                this.properties[name] = v;
              }, { multiline: true });
              // 多行文本需要增加初始高度
              calculatedHeight += 40; 
              calculatedWidth = Math.max(calculatedWidth, 300); // 提示词框通常宽一点
            } else {
              this.addWidget("text", name, settings.default || "", (v) => {
                this.properties[name] = v;
              });
            }
            this.addProperty(name, settings.default || "");
          }
          
          // === 情况 4: 连接点 (MODEL, LATENT, CONDITIONING等) ===
          else {
            this.addInput(name, typeStr);
          }
        }

        // -- B. 处理输出 (Outputs) --
        if (nodeData.output) {
          if (Array.isArray(nodeData.output)) {
             nodeData.output.forEach(outType => {
                this.addOutput(outType, outType);
             });
          }
        }

        // -- C. 最终计算尺寸 --
        // 基础高度 + Widget高度 + 输入输出高度
        if (this.widgets) {
          calculatedHeight += this.widgets.length * 30; 
        }
        const maxSlots = Math.max((this.inputs || []).length, (this.outputs || []).length);
        calculatedHeight = Math.max(calculatedHeight, maxSlots * 20 + 30);
        
        this.size = [calculatedWidth, calculatedHeight];
      }
    }

    // --- 2. 关键修复：设置类的静态标题 ---
    // LiteGraph 右键菜单显示的是这个属性，而不是 this.title
    ComfyDynamicNode.title = nodeData.display_name || className;

    // --- 3. 注册 ---
    const category = nodeData.category || "other";
    // 构造唯一路径，防止重名
    const path = `Comfy/${category}/${className}`;
    
    LiteGraph.registerNodeType(path, ComfyDynamicNode);
  }
}

export default registerNodes;