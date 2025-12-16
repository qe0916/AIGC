export function graphToPrompt(graph) {
  const prompt = {};

  // 1. 遍历画布上所有的节点
  graph._nodes.forEach(node => {
    // 这里的 node.comfyClass 是我们在注册器里存的原始类名
    if (!node.comfyClass) return;

    const nodeData = {
      class_type: node.comfyClass,
      inputs: {}
    };

    // 2. 处理 Widget 参数 (Seed, Steps, Text 等)
    if (node.widgets) {
      node.widgets.forEach((widget, index) => {
        // 有些控件没有名字，或者名字转换需要注意大小写
        // 这里简化处理：直接用 widget.name
        if (widget.name) {
            nodeData.inputs[widget.name] = widget.value;
        }
      });
    }

    // 3. 处理连线输入 (Inputs)
    if (node.inputs) {
      node.inputs.forEach((input, slotIndex) => {
        const linkId = input.link;
        // 如果这个接口连了线
        if (linkId !== null) {
          const link = graph.links[linkId]; // 获取连线数据
          const originNodeId = link.origin_id; // 连线起点的节点 ID
          const originSlot = link.origin_slot; // 连线起点的插槽索引
          
          // ComfyUI 格式: ["节点ID", 插槽索引]
          nodeData.inputs[input.name] = [String(originNodeId), originSlot];
        }
      });
    }

    // 4. 以节点 ID 为 Key 存入对象
    prompt[String(node.id)] = nodeData;
  });

  return prompt;
}

export default graphToPrompt;