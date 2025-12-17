<template>
  <div class="course-knowledge-graph">
    <div class="graph-tabs">
      <div class="tab-header">
        <div
          class="tab-item"
          :class="{ active: activeTab === 'knowledge' }"
          @click="switchTab('knowledge')"
        >
          知识图谱
        </div>
        <div
          class="tab-item"
          :class="{ active: activeTab === 'question' }"
          @click="switchTab('question')"
        >
          问题图谱
        </div>
        <div
          class="tab-item"
          :class="{ active: activeTab === 'ability' }"
          @click="switchTab('ability')"
        >
          能力图谱
        </div>
      </div>
    </div>

    <div class="graph-container">
      <!-- 图谱可视化区域 -->
      <div class="graph-visualization">
        <div class="graph-canvas" ref="graphCanvas">
          <!-- 这里将集成实际的图谱可视化库，如 D3.js 或 G6 -->
          <div class="mock-graph">
            <div
              v-for="node in nodes"
              :key="node.id"
              class="graph-node"
              :class="[`node-type-${node.type}`, { active: selectedNode?.id === node.id }]"
              :style="{ left: node.x + 'px', top: node.y + 'px' }"
              @click="selectNode(node)"
            >
              <div class="node-label">{{ node.label }}</div>
              <div class="node-progress" v-if="node.progress">
                <div class="progress-bar" :style="{ width: node.progress + '%' }"></div>
              </div>
            </div>
            <!-- 模拟连接线 -->
            <svg class="mock-connections" width="100%" height="100%">
              <line
                v-for="connection in connections"
                :key="`${connection.from}-${connection.to}`"
                :x1="getNodeX(connection.from)"
                :y1="getNodeY(connection.from)"
                :x2="getNodeX(connection.to)"
                :y2="getNodeY(connection.to)"
                class="connection-line"
              />
            </svg>
          </div>
        </div>

        <!-- 图谱控制工具栏 -->
        <div class="graph-toolbar">
          <button class="tool-btn" @click="zoomIn">
            <span class="icon">+</span>
          </button>
          <button class="tool-btn" @click="zoomOut">
            <span class="icon">-</span>
          </button>
          <button class="tool-btn" @click="resetView">
            <span class="icon">↺</span>
          </button>
          <div class="tool-separator"></div>
          <button class="tool-btn" @click="layoutForce">
            <span class="icon">⚡</span>
          </button>
          <button class="tool-btn" @click="layoutHierarchy">
            <span class="icon">📊</span>
          </button>
        </div>
      </div>

      <!-- 节点详情面板 -->
      <div class="node-detail-panel" v-if="selectedNode">
        <div class="detail-header">
          <h3>{{ getTabTitle() }}详情</h3>
          <button class="close-btn" @click="closeDetail">×</button>
        </div>
        <div class="detail-content">
          <div class="node-title">{{ selectedNode.label }}</div>
          <div class="node-type-tag">{{ getNodeTypeLabel(selectedNode.type) }}</div>

          <div class="node-description">
            <h4>描述</h4>
            <p>{{ selectedNode.description }}</p>
          </div>

          <div class="node-meta">
            <div class="meta-item">
              <span class="meta-label">关联知识点：</span>
              <span class="meta-value">{{ selectedNode.relatedKnowledge || 0 }}</span>
            </div>
            <div class="meta-item">
              <span class="meta-label">关联问题：</span>
              <span class="meta-value">{{ selectedNode.relatedQuestions || 0 }}</span>
            </div>
            <div class="meta-item">
              <span class="meta-label">掌握度：</span>
              <span class="meta-value">{{ selectedNode.progress || 0 }}%</span>
            </div>
            <div v-if="selectedNode.difficulty" class="meta-item">
              <span class="meta-label">难度：</span>
              <span class="meta-value">{{ selectedNode.difficulty }}</span>
            </div>
          </div>

          <div class="node-statistics">
            <h4>学习统计</h4>
            <div class="stats-grid">
              <div class="stat-item">
                <div class="stat-number">{{ selectedNode.visitCount || 0 }}</div>
                <div class="stat-label">访问次数</div>
              </div>
              <div class="stat-item">
                <div class="stat-number">{{ selectedNode.avgScore || 0 }}%</div>
                <div class="stat-label">平均得分</div>
              </div>
              <div class="stat-item">
                <div class="stat-number">{{ selectedNode.completionRate || 0 }}%</div>
                <div class="stat-label">完成率</div>
              </div>
            </div>
          </div>

          <div class="node-actions">
            <button class="action-btn primary" @click="viewDetail">
              <span class="btn-icon">📖</span>
              查看详细介绍
            </button>
            <button class="action-btn secondary" @click="startAssessment">
              <span class="btn-icon">📝</span>
              开始测评
            </button>
            <button v-if="selectedNode.resources" class="action-btn tertiary" @click="viewResources">
              <span class="btn-icon">📚</span>
              学习资源
            </button>
          </div>

          <div v-if="selectedNode.relatedNodes && selectedNode.relatedNodes.length > 0" class="related-nodes">
            <h4>关联节点</h4>
            <div class="related-nodes-list">
              <div
                v-for="relatedNode in selectedNode.relatedNodes"
                :key="relatedNode.id"
                class="related-node-tag"
                @click="selectNodeById(relatedNode.id)"
              >
                {{ relatedNode.label }}
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 无选中节点时的提示 -->
      <div class="node-detail-panel empty" v-else>
        <div class="detail-header">
          <h3>节点详情</h3>
        </div>
        <div class="detail-content empty-content">
          <div class="empty-icon">🔍</div>
          <div class="empty-text">点击图谱中的节点查看详情</div>
        </div>
      </div>
    </div>

    <!-- 模态框：节点详细介绍 -->
    <div v-if="showDetailModal" class="modal-overlay" @click="closeModal">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h2>{{ detailModalTitle }}</h2>
          <button class="modal-close" @click="closeModal">×</button>
        </div>
        <div class="modal-body">
          <div class="detail-content-full">
            <!-- 这里是详细的节点内容 -->
            <div v-html="detailModalContent"></div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch } from 'vue'

interface GraphNode {
  id: string
  label: string
  type: 'knowledge' | 'question' | 'ability'
  description: string
  x: number
  y: number
  progress?: number
  relatedKnowledge?: number
  relatedQuestions?: number
  difficulty?: string
  visitCount?: number
  avgScore?: number
  completionRate?: number
  resources?: string[]
  relatedNodes?: Array<{ id: string, label: string }>
}

interface Connection {
  from: string
  to: string
}

const props = defineProps<{ activeTab: string }>()
const emit = defineEmits(['update:activeTab', 'startAssessment'])

const graphCanvas = ref<HTMLElement>()
const selectedNode = ref<GraphNode | null>(null)
const showDetailModal = ref(false)
const detailModalTitle = ref('')
const detailModalContent = ref('')

// 模拟数据
const nodes = ref<GraphNode[]>([
  { id: '1', label: '函数与极限', type: 'knowledge', description: '函数的概念、性质及极限的计算方法', x: 100, y: 100, progress: 80, relatedKnowledge: 5, relatedQuestions: 3, difficulty: '中等' },
  { id: '2', label: '导数与微分', type: 'knowledge', description: '导数的定义、计算方法及其应用', x: 300, y: 100, progress: 60, relatedKnowledge: 4, relatedQuestions: 2, difficulty: '中等' },
  { id: '3', label: '定积分应用', type: 'knowledge', description: '定积分在几何和物理问题中的应用', x: 500, y: 100, progress: 40, relatedKnowledge: 3, relatedQuestions: 4, difficulty: '较难' },
  { id: '4', label: '极限计算题', type: 'question', description: '计算函数极限的典型问题', x: 100, y: 300, progress: 75, relatedKnowledge: 2, relatedQuestions: 5, difficulty: '简单' },
  { id: '5', label: '微分证明题', type: 'question', description: '利用微分中值定理的证明问题', x: 300, y: 300, progress: 50, relatedKnowledge: 3, relatedQuestions: 3, difficulty: '较难' },
  { id: '6', label: '计算能力', type: 'ability', description: '数学计算和推导的能力', x: 100, y: 500, progress: 70, relatedKnowledge: 6, relatedQuestions: 8, difficulty: '中等' },
  { id: '7', label: '逻辑推理', type: 'ability', description: '逻辑思维和推理能力', x: 300, y: 500, progress: 85, relatedKnowledge: 4, relatedQuestions: 6, difficulty: '中等' },
  { id: '8', label: '空间想象', type: 'ability', description: '空间几何图形的想象能力', x: 500, y: 500, progress: 45, relatedKnowledge: 3, relatedQuestions: 4, difficulty: '较难' }
])

const connections = ref<Connection[]>([
  { from: '1', to: '2' },
  { from: '2', to: '3' },
  { from: '1', to: '4' },
  { from: '2', to: '5' },
  { from: '4', to: '6' },
  { from: '5', to: '7' },
  { from: '3', to: '8' }
])

const switchTab = (tab: string) => {
  emit('update:activeTab', tab)
  selectedNode.value = null
  // 这里可以加载对应图谱的数据
}

const selectNode = (node: GraphNode) => {
  selectedNode.value = node
}

const selectNodeById = (nodeId: string) => {
  const node = nodes.value.find(n => n.id === nodeId)
  if (node) {
    selectNode(node)
  }
}

const getNodeX = (nodeId: string) => {
  const node = nodes.value.find(n => n.id === nodeId)
  return node ? node.x + 50 : 0 // 50是节点半径
}

const getNodeY = (nodeId: string) => {
  const node = nodes.value.find(n => n.id === nodeId)
  return node ? node.y + 25 : 0 // 25是节点半径
}

const getTabTitle = () => {
  const titles = {
    knowledge: '知识点',
    question: '问题',
    ability: '能力'
  }
  return titles[props.activeTab as keyof typeof titles] || '节点'
}

const getNodeTypeLabel = (type: string) => {
  const labels = {
    knowledge: '知识点',
    question: '问题',
    ability: '能力点'
  }
  return labels[type as keyof typeof labels] || '节点'
}

const viewDetail = () => {
  if (selectedNode.value) {
    detailModalTitle.value = selectedNode.value.label
    detailModalContent.value = `
      <h3>${selectedNode.value.label}详细介绍</h3>
      <p>${selectedNode.value.description}</p>
      <h4>主要内容</h4>
      <ul>
        <li>核心概念解析</li>
        <li>常见应用场景</li>
        <li>学习重点难点</li>
        <li>典型例题分析</li>
      </ul>
      <h4>学习建议</h4>
      <p>建议先掌握基础概念，然后通过练习巩固，最后进行综合应用。</p>
    `
    showDetailModal.value = true
  }
}

const startAssessment = () => {
  if (selectedNode.value) {
    emit('startAssessment', {
      nodeId: selectedNode.value.id,
      nodeLabel: selectedNode.value.label,
      nodeType: selectedNode.value.type
    })
  }
}

const viewResources = () => {
  // 查看学习资源
  console.log('查看学习资源', selectedNode.value?.resources)
}

const closeDetail = () => {
  selectedNode.value = null
}

const closeModal = () => {
  showDetailModal.value = false
}

const zoomIn = () => {
  console.log('放大图谱')
}

const zoomOut = () => {
  console.log('缩小图谱')
}

const resetView = () => {
  console.log('重置视图')
}

const layoutForce = () => {
  console.log('力导向布局')
}

const layoutHierarchy = () => {
  console.log('层次布局')
}

// 监听标签切换
watch(() => props.activeTab, () => {
  selectedNode.value = null
})
</script>

<style scoped>
.course-knowledge-graph {
  height: 100%;
  display: flex;
  flex-direction: column;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

/* 标签页样式 */
.graph-tabs {
  background: rgba(255, 255, 255, 0.95);
  border-radius: 12px 12px 0 0;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  margin: 20px 20px 0;
}

.tab-header {
  display: flex;
  padding: 0 20px;
}

.tab-item {
  padding: 20px 32px;
  font-size: 16px;
  font-weight: 500;
  color: #666;
  cursor: pointer;
  position: relative;
  transition: all 0.3s ease;
  border-bottom: 3px solid transparent;
}

.tab-item:hover {
  color: #764ba2;
  background: rgba(118, 75, 162, 0.05);
}

.tab-item.active {
  color: #764ba2;
  border-bottom: 3px solid #764ba2;
  font-weight: 600;
}

/* 图谱容器 */
.graph-container {
  flex: 1;
  display: flex;
  padding: 20px;
  gap: 20px;
  min-height: 0;
}

/* 可视化区域 */
.graph-visualization {
  flex: 1;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  position: relative;
  overflow: hidden;
  backdrop-filter: blur(10px);
}

.graph-canvas {
  width: 100%;
  height: 100%;
  position: relative;
}

.mock-graph {
  width: 100%;
  height: 100%;
  position: relative;
}

/* 节点样式 */
.graph-node {
  position: absolute;
  width: 100px;
  height: 50px;
  background: white;
  border-radius: 25px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  border: 2px solid transparent;
  z-index: 2;
}

.graph-node:hover {
  transform: translateY(-2px) scale(1.05);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
}

.graph-node.active {
  border-color: #764ba2;
  box-shadow: 0 0 0 3px rgba(118, 75, 162, 0.2), 0 8px 24px rgba(0, 0, 0, 0.15);
}

.node-type-knowledge {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.node-type-question {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  color: white;
}

.node-type-ability {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  color: white;
}

.node-label {
  font-size: 12px;
  font-weight: 600;
  text-align: center;
  padding: 0 8px;
  line-height: 1.2;
}

.node-progress {
  width: 80%;
  height: 4px;
  background: rgba(255, 255, 255, 0.3);
  border-radius: 2px;
  margin-top: 4px;
  overflow: hidden;
}

.progress-bar {
  height: 100%;
  background: rgba(255, 255, 255, 0.9);
  border-radius: 2px;
  transition: width 0.3s ease;
}

/* 连接线 */
.mock-connections {
  position: absolute;
  top: 0;
  left: 0;
  pointer-events: none;
}

.connection-line {
  stroke: rgba(118, 75, 162, 0.3);
  stroke-width: 2;
  stroke-dasharray: 5, 5;
}

/* 工具栏 */
.graph-toolbar {
  position: absolute;
  top: 20px;
  right: 20px;
  display: flex;
  flex-direction: column;
  gap: 8px;
  background: rgba(255, 255, 255, 0.9);
  padding: 12px;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  backdrop-filter: blur(10px);
}

.tool-btn {
  width: 36px;
  height: 36px;
  border: none;
  background: white;
  border-radius: 8px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  color: #764ba2;
  transition: all 0.2s ease;
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
}

.tool-btn:hover {
  background: #764ba2;
  color: white;
  transform: translateY(-1px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.15);
}

.tool-separator {
  height: 1px;
  background: rgba(118, 75, 162, 0.2);
  margin: 4px 0;
}

/* 详情面板 */
.node-detail-panel {
  width: 320px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  display: flex;
  flex-direction: column;
  backdrop-filter: blur(10px);
  overflow: hidden;
}

.node-detail-panel.empty {
  opacity: 0.8;
}

.detail-header {
  padding: 20px;
  border-bottom: 1px solid rgba(118, 75, 162, 0.1);
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: linear-gradient(135deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
}

.detail-header h3 {
  margin: 0;
  color: #764ba2;
  font-size: 18px;
  font-weight: 600;
}

.close-btn {
  width: 28px;
  height: 28px;
  border: none;
  background: rgba(118, 75, 162, 0.1);
  border-radius: 50%;
  color: #764ba2;
  font-size: 20px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
}

.close-btn:hover {
  background: #764ba2;
  color: white;
}

.detail-content {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}

.empty-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #999;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 16px;
  opacity: 0.5;
}

.empty-text {
  font-size: 14px;
}

/* 节点详情内容 */
.node-title {
  font-size: 20px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.node-type-tag {
  display: inline-block;
  padding: 4px 12px;
  background: linear-gradient(135deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
  color: #764ba2;
  border-radius: 16px;
  font-size: 12px;
  font-weight: 500;
  margin-bottom: 20px;
}

.node-description h4 {
  margin: 0 0 8px 0;
  font-size: 14px;
  color: #666;
  font-weight: 500;
}

.node-description p {
  margin: 0;
  font-size: 14px;
  color: #333;
  line-height: 1.5;
}

/* 元数据 */
.node-meta {
  background: rgba(118, 75, 162, 0.05);
  border-radius: 12px;
  padding: 16px;
  margin: 20px 0;
}

.meta-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
  font-size: 14px;
}

.meta-item:last-child {
  margin-bottom: 0;
}

.meta-label {
  color: #666;
}

.meta-value {
  color: #764ba2;
  font-weight: 600;
}

/* 统计信息 */
.node-statistics {
  margin: 20px 0;
}

.node-statistics h4 {
  margin: 0 0 16px 0;
  font-size: 14px;
  color: #666;
  font-weight: 500;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 12px;
}

.stat-item {
  background: white;
  border-radius: 8px;
  padding: 12px;
  text-align: center;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.stat-number {
  font-size: 18px;
  font-weight: 600;
  color: #764ba2;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 12px;
  color: #999;
}

/* 操作按钮 */
.node-actions {
  display: flex;
  flex-direction: column;
  gap: 12px;
  margin: 20px 0;
}

.action-btn {
  padding: 14px 20px;
  border: none;
  border-radius: 8px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  transition: all 0.3s ease;
}

.action-btn.primary {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.action-btn.secondary {
  background: rgba(118, 75, 162, 0.1);
  color: #764ba2;
}

.action-btn.tertiary {
  background: transparent;
  color: #666;
  border: 1px solid rgba(0, 0, 0, 0.1);
}

.action-btn:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.btn-icon {
  font-size: 16px;
}

/* 关联节点 */
.related-nodes {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid rgba(0, 0, 0, 0.1);
}

.related-nodes h4 {
  margin: 0 0 12px 0;
  font-size: 14px;
  color: #666;
  font-weight: 500;
}

.related-nodes-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.related-node-tag {
  padding: 6px 12px;
  background: rgba(118, 75, 162, 0.1);
  color: #764ba2;
  border-radius: 16px;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.related-node-tag:hover {
  background: #764ba2;
  color: white;
}

/* 模态框 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  backdrop-filter: blur(4px);
}

.modal-content {
  width: 90%;
  max-width: 800px;
  max-height: 90vh;
  background: white;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
  animation: modalSlideIn 0.3s ease;
}

@keyframes modalSlideIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.modal-header {
  padding: 24px 32px;
  border-bottom: 1px solid rgba(0, 0, 0, 0.1);
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.modal-header h2 {
  margin: 0;
  font-size: 20px;
  font-weight: 600;
}

.modal-close {
  width: 32px;
  height: 32px;
  border: none;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 50%;
  color: white;
  font-size: 24px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
}

.modal-close:hover {
  background: rgba(255, 255, 255, 0.3);
}

.modal-body {
  padding: 32px;
  overflow-y: auto;
  max-height: calc(90vh - 89px);
}

.detail-content-full {
  font-size: 16px;
  line-height: 1.6;
  color: #333;
}

.detail-content-full h3 {
  color: #764ba2;
  margin-top: 0;
}

.detail-content-full h4 {
  color: #666;
  margin-top: 24px;
}

.detail-content-full ul {
  margin: 16px 0;
  padding-left: 20px;
}

.detail-content-full li {
  margin-bottom: 8px;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .graph-container {
    flex-direction: column;
  }

  .node-detail-panel {
    width: 100%;
    height: 300px;
  }
}

@media (max-width: 768px) {
  .tab-item {
    padding: 16px 20px;
    font-size: 14px;
  }

  .graph-tabs {
    margin: 10px 10px 0;
  }

  .graph-container {
    padding: 10px;
  }

  .stats-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 480px) {
  .tab-header {
    flex-direction: column;
  }

  .tab-item {
    width: 100%;
    text-align: center;
  }

  .graph-node {
    width: 80px;
    height: 40px;
  }

  .node-label {
    font-size: 10px;
  }
}
</style>


