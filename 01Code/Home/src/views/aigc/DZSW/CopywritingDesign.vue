<template>
  <div class="fashion-page">
    <Sidebar />
    
    <div class="main-content">
      <StepHeader subject="电子商务" step="文案设计" />
      
      <!-- 文案生成面板 -->
      <div class="copy-panel">
        <!-- 面板标题 -->
        <div class="panel-header">
          <i class="el-icon-edit-outline"></i>
          <h4>智能文案生成</h4>
        </div>
        
        <el-form 
          label-width="100px" 
          :model="formData"
          :rules="formRules"
          ref="formRef"
          class="copy-form"
        >
          <!-- 文案风格选择 -->
          <el-form-item label="文案风格" prop="copyStyle">
            <el-select 
              v-model="formData.copyStyle" 
              placeholder="选择文案风格"
              clearable
              size="large"
              class="form-select"
            >
              <el-option label="文艺风" value="literary"></el-option>
              <el-option label="潮流风" value="trendy"></el-option>
              <el-option label="轻奢风" value="luxury"></el-option>
              <el-option label="促销风" value="promotion"></el-option>
              <el-option label="简洁风" value="simple"></el-option>
              <el-option label="情感风" value="emotional"></el-option>
            </el-select>
          </el-form-item>
          
          <!-- 核心卖点 -->
          <el-form-item label="核心卖点" prop="sellingPoint">
            <el-input 
              v-model="formData.sellingPoint" 
              placeholder="输入商品核心卖点（如：纯棉透气、高腰显瘦、防水耐磨...）"
              clearable
              size="large"
              maxlength="100"
              show-word-limit
              prefix-icon="el-icon-star-on"
              class="form-input"
            ></el-input>
          </el-form-item>
          
          <!-- 新增：商品名称 -->
          <el-form-item label="商品名称">
            <el-input 
              v-model="formData.productName" 
              placeholder="输入商品名称（如：夏季纯棉连衣裙、男士商务皮鞋...）"
              clearable
              size="large"
              maxlength="50"
              show-word-limit
              prefix-icon="el-icon-goods"
              class="form-input"
            ></el-input>
          </el-form-item>
          
          <!-- 新增：应用场景 -->
          <el-form-item label="应用场景">
            <el-select 
              v-model="formData.scene" 
              placeholder="选择文案应用场景"
              clearable
              size="large"
              class="form-select"
            >
              <el-option label="商品标题" value="title"></el-option>
              <el-option label="详情页描述" value="detail"></el-option>
              <el-option label="短视频文案" value="video"></el-option>
              <el-option label="朋友圈推广" value="moments"></el-option>
              <el-option label="直播话术" value="live"></el-option>
            </el-select>
          </el-form-item>
          
          <!-- 新增：文案长度 -->
          <el-form-item label="文案长度">
            <el-slider 
              v-model="formData.copyLength" 
              :min="20" 
              :max="500" 
              :step="10"
              show-input
              size="large"
              class="length-slider"
            ></el-slider>
          </el-form-item>
          
          <!-- 生成文案展示 -->
          <el-form-item label="生成文案">
            <el-input 
              type="textarea" 
              v-model="copyContent" 
              :rows="10" 
              readonly 
              placeholder="点击生成后显示文案内容"
              class="copy-textarea"
            >
              <template #append>
                <el-button 
                  type="text" 
                  icon="el-icon-copy-document"
                  @click="copyToClipboard"
                  :disabled="!copyContent"
                >
                  复制
                </el-button>
              </template>
            </el-input>
          </el-form-item>
        </el-form>
        
        <!-- 按钮组 -->
        <div class="btn-group">
          <el-button 
            type="primary" 
            @click="handleReset"
            icon="el-icon-refresh"
            size="large"
          >
            重置
          </el-button>
          <el-button 
            type="success" 
            @click="generateCopy"
            :loading="isGenerating"
            icon="el-icon-magic-stick"
            size="large"
            class="generate-btn"
          >
            生成文案
          </el-button>
          <el-button 
            type="warning" 
            @click="generateMore"
            :loading="isGenerating"
            icon="el-icon-refresh-right"
            size="large"
            v-if="copyContent"
          >
            换一批
          </el-button>
        </div>
      </div>
      
      <!-- 文案历史记录 -->
      <div class="history-panel" v-if="historyList.length > 0">
        <div class="history-header">
          <i class="el-icon-time"></i>
          <h4>文案历史记录</h4>
          <el-button 
            type="text" 
            class="clear-history"
            @click="clearHistory"
          >
            清空记录
          </el-button>
        </div>
        <div class="history-list">
          <div 
            class="history-item" 
            v-for="(item, index) in historyList" 
            :key="index"
            @click="useHistoryItem(item)"
          >
            <div class="history-info">
              <p class="history-title">{{ item.productName || '未命名商品' }}</p>
              <p class="history-style">【{{ getStyleName(item.copyStyle) }}】</p>
              <p class="history-time">{{ formatTime(item.createTime) }}</p>
            </div>
            <div class="history-actions">
              <el-button 
                type="text" 
                icon="el-icon-copy-document"
                @click.stop="copyHistoryItem(item.content)"
              >
                复制
              </el-button>
              <el-button 
                type="text" 
                icon="el-icon-delete"
                @click.stop="deleteHistoryItem(index)"
                class="delete-btn"
              >
                删除
              </el-button>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 文案模板推荐 -->
      <div class="template-panel">
        <div class="template-header">
          <i class="el-icon-template"></i>
          <h4>推荐文案模板</h4>
        </div>
        <div class="template-list">
          <div 
            class="template-item" 
            v-for="(item, index) in templateList" 
            :key="index"
            @click="useTemplate(item)"
          >
            <div class="template-tag">{{ item.style }}</div>
            <div class="template-content">{{ item.content }}</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import Sidebar from '../../../components/aigc/Sidebar.vue'
import StepHeader from '../../../components/aigc/StepHeader.vue'
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import dayjs from 'dayjs'

// 表单引用
const formRef = ref(null)

// 表单数据
const formData = reactive({
  copyStyle: '',        // 文案风格
  sellingPoint: '',     // 核心卖点
  productName: '',      // 商品名称
  scene: '',            // 应用场景
  copyLength: 100       // 文案长度
})

// 表单校验规则
const formRules = ref({
  copyStyle: [{ required: true, message: '请选择文案风格', trigger: 'change' }],
  sellingPoint: [{ 
    required: true, 
    message: '请输入商品核心卖点', 
    trigger: 'blur',
    min: 2,
    max: 100
  }]
})

// 生成的文案内容
const copyContent = ref('')
// 生成状态
const isGenerating = ref(false)

// 历史记录
const historyList = ref([])

// 文案模板列表
const templateList = ref([
  {
    style: '文艺风',
    content: '于时光里沉淀美好，这款{{productName}}以{{sellingPoint}}为初心，每一寸细节都诉说着温柔与质感，遇见即是欢喜。'
  },
  {
    style: '潮流风',
    content: '炸街必备！{{productName}}自带高光属性，{{sellingPoint}}buff叠满，出街回头率100%，潮人同款速冲！'
  },
  {
    style: '轻奢风',
    content: '低调的奢华，藏不住的质感。{{productName}}甄选优质材质，{{sellingPoint}}，为精致生活加冕。'
  },
  {
    style: '促销风',
    content: '限时特惠！{{productName}}直降到底！{{sellingPoint}}，错过再等一年，手慢无！'
  },
  {
    style: '简洁风',
    content: '{{productName}} - {{sellingPoint}}，品质之选，值得拥有。'
  },
  {
    style: '情感风',
    content: '懂你的每一份期待，{{productName}}用{{sellingPoint}}守护你的日常，温暖又贴心。'
  }
])

// 生成文案核心函数
const generateCopy = async () => {
  // 表单校验
  try {
    await formRef.value.validate()
  } catch (error) {
    ElMessage.warning('请完善必填项后再生成')
    return
  }

  isGenerating.value = true
  
  // 模拟生成延迟（实际可对接AI接口）
  setTimeout(() => {
    // 根据不同风格生成对应文案
    generateCopyByStyle()
    
    // 保存到历史记录
    saveToHistory()
    
    isGenerating.value = false
    ElMessage.success('文案生成成功！')
  }, 800)
}

// 根据风格生成文案
const generateCopyByStyle = () => {
  const { copyStyle, sellingPoint, productName, scene, copyLength } = formData
  
  // 基础文案模板
  const styleTemplates = {
    literary: () => `【文艺风】\n${productName || '这款单品'}，以${sellingPoint}为底色，将生活的诗意编织其中。每一次触碰，都是与美好的不期而遇，于细节处见匠心，于质感中品生活。`,
    trendy: () => `【潮流风】\n潮人必备！${productName || '爆款单品'}重磅来袭！${sellingPoint}，自带时尚基因，轻松拿捏潮流密码，出街就是焦点！`,
    luxury: () => `【轻奢风】\n${productName || '高端臻品'}，诠释低调奢华。${sellingPoint}，甄选上乘材质，精湛工艺雕琢，为品味生活加冕。`,
    promotion: () => `【促销风】\n限时疯抢！${productName || '超值好物'}直降到底！${sellingPoint}，性价比天花板，错过拍大腿，手慢无！`,
    simple: () => `【简洁风】\n${productName || '精选好物'} - ${sellingPoint}，品质之选，值得拥有。`,
    emotional: () => `【情感风】\n懂你的每一份需求，${productName || '暖心好物'}以${sellingPoint}守护你的日常，温柔又实用，生活因它而美好。`
  }

  // 根据应用场景调整文案
  let baseContent = styleTemplates[copyStyle]()
  
  // 按长度截断/补充
  if (baseContent.length > copyLength) {
    baseContent = baseContent.substring(0, copyLength) + '...'
  }
  
  // 根据场景调整格式
  switch (scene) {
    case 'title':
      copyContent.value = baseContent.replace(/【.*?】\n/, '').substring(0, 30)
      break
    case 'video':
      copyContent.value = baseContent + '\n✨点击下方链接，立即拥有✨'
      break
    case 'moments':
      copyContent.value = baseContent + '\n💖生活需要仪式感，好物值得被珍藏💖'
      break
    case 'live':
      copyContent.value = `家人们！这款${productName || '宝贝'}真的绝了！${sellingPoint}，今天直播间专属福利，错过就亏了！`
      break
    default:
      copyContent.value = baseContent
  }
}

// 换一批文案
const generateMore = () => {
  generateCopy()
}

// 重置表单
const handleReset = () => {
  formRef.value.resetFields()
  copyContent.value = ''
}

// 复制到剪贴板
const copyToClipboard = () => {
  if (!copyContent.value) return
  
  navigator.clipboard.writeText(copyContent.value)
    .then(() => {
      ElMessage.success('文案已复制到剪贴板！')
    })
    .catch(() => {
      // 降级方案
      const textArea = document.createElement('textarea')
      textArea.value = copyContent.value
      document.body.appendChild(textArea)
      textArea.select()
      document.execCommand('copy')
      document.body.removeChild(textArea)
      ElMessage.success('文案已复制到剪贴板！')
    })
}

// 保存到历史记录
const saveToHistory = () => {
  if (!copyContent.value) return
  
  historyList.value.unshift({
    copyStyle: formData.copyStyle,
    productName: formData.productName,
    sellingPoint: formData.sellingPoint,
    content: copyContent.value,
    createTime: new Date().getTime()
  })
  
  // 最多保留20条记录
  if (historyList.value.length > 20) {
    historyList.value = historyList.value.slice(0, 20)
  }
}

// 使用历史记录
const useHistoryItem = (item) => {
  formData.copyStyle = item.copyStyle
  formData.productName = item.productName
  formData.sellingPoint = item.sellingPoint
  copyContent.value = item.content
  ElMessage.success('已加载历史文案')
}

// 复制历史记录
const copyHistoryItem = (content) => {
  navigator.clipboard.writeText(content)
    .then(() => {
      ElMessage.success('文案已复制到剪贴板！')
    })
}

// 删除单条历史
const deleteHistoryItem = (index) => {
  ElMessageBox.confirm(
    '确定要删除这条文案记录吗？',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    historyList.value.splice(index, 1)
    ElMessage.success('删除成功')
  })
}

// 清空历史记录
const clearHistory = () => {
  ElMessageBox.confirm(
    '确定要清空所有文案记录吗？',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    historyList.value = []
    ElMessage.success('历史记录已清空')
  })
}

// 使用模板
const useTemplate = (item) => {
  // 匹配风格
  const styleMap = {
    '文艺风': 'literary',
    '潮流风': 'trendy',
    '轻奢风': 'luxury',
    '促销风': 'promotion',
    '简洁风': 'simple',
    '情感风': 'emotional'
  }
  
  formData.copyStyle = styleMap[item.style]
  copyContent.value = item.content
    .replace('{{productName}}', formData.productName || '商品名称')
    .replace('{{sellingPoint}}', formData.sellingPoint || '核心卖点')
  
  ElMessage.success(`已应用${item.style}模板`)
}

// 获取风格名称
const getStyleName = (styleValue) => {
  const styleMap = {
    'literary': '文艺风',
    'trendy': '潮流风',
    'luxury': '轻奢风',
    'promotion': '促销风',
    'simple': '简洁风',
    'emotional': '情感风'
  }
  return styleMap[styleValue] || '未知风格'
}

// 格式化时间
const formatTime = (timestamp) => {
  return dayjs(timestamp).format('YYYY-MM-DD HH:mm')
}

// 初始化
onMounted(() => {
  // 模拟加载历史记录
  setTimeout(() => {
    historyList.value = [
      {
        copyStyle: 'trendy',
        productName: '夏季宽松T恤',
        sellingPoint: '纯棉透气、百搭显瘦',
        content: '【潮流风】\n潮人必备！夏季宽松T恤重磅来袭！纯棉透气、百搭显瘦，自带时尚基因，轻松拿捏潮流密码，出街就是焦点！',
        createTime: dayjs().subtract(1, 'hour').valueOf()
      },
      {
        copyStyle: 'luxury',
        productName: '真皮女士手提包',
        sellingPoint: '头层牛皮、手工缝制',
        content: '【轻奢风】\n真皮女士手提包，诠释低调奢华。头层牛皮、手工缝制，甄选上乘材质，精湛工艺雕琢，为品味生活加冕。',
        createTime: dayjs().subtract(2, 'hour').valueOf()
      }
    ]
  }, 500)
})
</script>

<style scoped>
/* 整体布局 */
.fashion-page {
  display: flex;
  height: 100vh;
  background-color: #1e1e2d;
  color: #fff;
  overflow: hidden;
  font-size: 14px;
}

/* 中间内容区 */
.main-content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
  scrollbar-width: thin;
  scrollbar-color: #444 #282838;
}

/* 文案面板 */
.copy-panel {
  background-color: #282838;
  padding: 28px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  border: 1px solid #333344;
}

/* 面板标题 */
.panel-header {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.panel-header i {
  font-size: 18px;
  color: #409eff;
  margin-right: 8px;
}

.panel-header h4 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #e5e5e5;
}

/* 表单样式 */
.copy-form {
  margin-bottom: 24px;
}

.form-select, .form-input {
  width: 100%;
}

/* 长度滑块 */
.length-slider {
  width: 100%;
  margin-top: 8px;
}

:deep(.el-slider__runway) {
  background-color: #444455;
}

:deep(.el-slider__button) {
  background-color: #409eff;
  border-color: #409eff;
}

/* 文案文本域 */
.copy-textarea {
  --el-textarea-bg-color: #333344;
  --el-textarea-text-color: #fff;
  --el-textarea-border-color: #444455;
  border-radius: 8px;
}

:deep(.el-textarea__inner) {
  padding: 12px;
  line-height: 1.6;
}

/* 按钮组 */
.btn-group {
  display: flex;
  gap: 12px;
  margin-top: 16px;
}

.btn-group .el-button {
  flex: 1;
  padding: 12px;
  border-radius: 8px;
}

.generate-btn {
  flex: 2 !important;
}

/* 历史记录面板 */
.history-panel {
  background-color: #282838;
  padding: 24px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  border: 1px solid #333344;
}

.history-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.history-header i {
  font-size: 16px;
  color: #409eff;
  margin-right: 8px;
}

.history-header h4 {
  margin: 0;
  font-size: 15px;
  font-weight: 600;
  color: #e5e5e5;
  display: flex;
  align-items: center;
}

.clear-history {
  color: #f56c6c;
  font-size: 12px;
}

/* 历史列表 */
.history-list {
  max-height: 300px;
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.history-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px;
  background-color: #333344;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
}

.history-item:hover {
  background-color: #3a3a4a;
  transform: translateY(-2px);
}

.history-info {
  flex: 1;
  overflow: hidden;
}

.history-title {
  margin: 0 0 4px 0;
  font-size: 14px;
  color: #e5e5e5;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.history-style {
  margin: 0 0 4px 0;
  font-size: 12px;
  color: #409eff;
}

.history-time {
  margin: 0;
  font-size: 11px;
  color: #999;
}

.history-actions {
  display: flex;
  gap: 8px;
}

.delete-btn {
  color: #f56c6c;
}

/* 模板面板 */
.template-panel {
  background-color: #282838;
  padding: 24px;
  border-radius: 12px;
  margin-top: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  border: 1px solid #333344;
}

.template-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #333344;
}

.template-header i {
  font-size: 16px;
  color: #fb8c00;
  margin-right: 8px;
}

.template-header h4 {
  margin: 0;
  font-size: 15px;
  font-weight: 600;
  color: #e5e5e5;
}

/* 模板列表 */
.template-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 16px;
}

.template-item {
  background-color: #333344;
  border-radius: 8px;
  padding: 16px;
  cursor: pointer;
  transition: all 0.3s;
}

.template-item:hover {
  background-color: #3a3a4a;
  transform: translateY(-4px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.template-tag {
  font-size: 12px;
  color: #409eff;
  margin-bottom: 8px;
  font-weight: 600;
}

.template-content {
  font-size: 13px;
  color: #e5e5e5;
  line-height: 1.5;
}

/* 滚动条样式优化 */
::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}

::-webkit-scrollbar-track {
  background: #282838;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb {
  background: #444;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: #555;
}

/* 适配Element组件样式 */
:deep(.el-form-item__label) {
  color: #fff !important;
  font-weight: 500;
}

:deep(.el-input), :deep(.el-select) {
  --el-input-bg-color: #333344;
  --el-input-text-color: #fff;
  --el-input-border-color: #444455;
  --el-input-hover-border-color: #409eff;
  border-radius: 8px;
}

:deep(.el-input__prefix) {
  color: #999;
}

:deep(.el-select-dropdown) {
  --el-select-dropdown-bg-color: #282838;
  --el-select-dropdown-text-color: #fff;
  --el-select-dropdown-item-hover-bg-color: #333344;
}

/* 响应式适配 */
@media (max-width: 1200px) {
  .template-list {
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  }
}

@media (max-width: 768px) {
  .btn-group {
    flex-direction: column;
  }
  
  .template-list {
    grid-template-columns: 1fr;
  }
}
</style>