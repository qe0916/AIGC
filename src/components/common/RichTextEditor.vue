<!-- src/components/common/RichTextEditor.vue -->
<template>
  <div class="rich-text-editor">
    <!-- 工具栏 -->
    <div class="editor-toolbar">
      <div class="toolbar-group">
        <button type="button" class="toolbar-btn" @click="execCommand('formatBlock', '<p>')" title="段落">
          <i class="fas fa-paragraph"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('formatBlock', '<h1>')" title="标题1">
          <span style="font-size: 16px; font-weight: bold">H1</span>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('formatBlock', '<h2>')" title="标题2">
          <span style="font-size: 14px; font-weight: bold">H2</span>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('formatBlock', '<h3>')" title="标题3">
          <span style="font-size: 12px; font-weight: bold">H3</span>
        </button>
      </div>
      
      <div class="toolbar-group">
        <button type="button" class="toolbar-btn" @click="execCommand('bold')" title="粗体">
          <i class="fas fa-bold"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('italic')" title="斜体">
          <i class="fas fa-italic"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('underline')" title="下划线">
          <i class="fas fa-underline"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('strikeThrough')" title="删除线">
          <i class="fas fa-strikethrough"></i>
        </button>
      </div>
      
      <div class="toolbar-group">
        <button type="button" class="toolbar-btn" @click="execCommand('justifyLeft')" title="左对齐">
          <i class="fas fa-align-left"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('justifyCenter')" title="居中对齐">
          <i class="fas fa-align-center"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('justifyRight')" title="右对齐">
          <i class="fas fa-align-right"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="execCommand('justifyFull')" title="两端对齐">
          <i class="fas fa-align-justify"></i>
        </button>
      </div>
      
      <div class="toolbar-group">
        <button type="button" class="toolbar-btn" @click="insertList('ordered')" title="有序列表">
          <i class="fas fa-list-ol"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="insertList('unordered')" title="无序列表">
          <i class="fas fa-list-ul"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="insertLink" title="插入链接">
          <i class="fas fa-link"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="insertImage" title="插入图片">
          <i class="fas fa-image"></i>
        </button>
      </div>
      
      <div class="toolbar-group">
        <button type="button" class="toolbar-btn" @click="undo" title="撤销">
          <i class="fas fa-undo"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="redo" title="重做">
          <i class="fas fa-redo"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="clearFormatting" title="清除格式">
          <i class="fas fa-eraser"></i>
        </button>
        <button type="button" class="toolbar-btn" @click="showSource" title="查看源码">
          <i class="fas fa-code"></i>
        </button>
      </div>
    </div>
    
    <!-- 编辑器内容区域 -->
    <div 
      ref="editorContent"
      class="editor-content"
      :contenteditable="!viewSource"
      @input="handleInput"
      @blur="handleBlur"
      @focus="handleFocus"
      v-html="viewSource ? formattedContent : modelValue"
      :class="{ 'source-view': viewSource }"
      :placeholder="placeholder"
    ></div>
    
    <!-- 插入链接模态框 -->
    <div v-if="showLinkModal" class="modal-overlay" @click.self="closeLinkModal">
      <div class="modal-content">
        <div class="modal-header">
          <h3>插入链接</h3>
          <button class="modal-close" @click="closeLinkModal">
            <i class="fas fa-times"></i>
          </button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>链接地址：</label>
            <input 
              type="text" 
              v-model="linkUrl" 
              placeholder="https://example.com"
              @keyup.enter="insertLinkConfirm"
            />
          </div>
          <div class="form-group">
            <label>链接文本：</label>
            <input 
              type="text" 
              v-model="linkText" 
              placeholder="链接文本"
              @keyup.enter="insertLinkConfirm"
            />
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn btn-secondary" @click="closeLinkModal">取消</button>
          <button class="btn btn-primary" @click="insertLinkConfirm">确认</button>
        </div>
      </div>
    </div>
    
    <!-- 插入图片模态框 -->
    <div v-if="showImageModal" class="modal-overlay" @click.self="closeImageModal">
      <div class="modal-content">
        <div class="modal-header">
          <h3>插入图片</h3>
          <button class="modal-close" @click="closeImageModal">
            <i class="fas fa-times"></i>
          </button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>图片地址：</label>
            <input 
              type="text" 
              v-model="imageUrl" 
              placeholder="https://example.com/image.jpg"
              @keyup.enter="insertImageConfirm"
            />
          </div>
          <div class="form-group">
            <label>图片描述：</label>
            <input 
              type="text" 
              v-model="imageAlt" 
              placeholder="图片描述"
              @keyup.enter="insertImageConfirm"
            />
          </div>
          <div class="form-group">
            <label>图片宽度：</label>
            <input 
              type="text" 
              v-model="imageWidth" 
              placeholder="例如：100% 或 300px"
            />
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn btn-secondary" @click="closeImageModal">取消</button>
          <button class="btn btn-primary" @click="insertImageConfirm">确认</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, nextTick } from 'vue'

const props = defineProps({
  modelValue: {
    type: String,
    default: ''
  },
  placeholder: {
    type: String,
    default: '请输入内容...'
  }
})

const emit = defineEmits(['update:modelValue', 'blur', 'focus'])

// 响应式数据
const editorContent = ref(null)
const showLinkModal = ref(false)
const showImageModal = ref(false)
const viewSource = ref(false)

// 链接数据
const linkUrl = ref('')
const linkText = ref('')

// 图片数据
const imageUrl = ref('')
const imageAlt = ref('')
const imageWidth = ref('')

// 计算属性
const formattedContent = computed(() => {
  return props.modelValue
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    .replace(/\n/g, '<br>')
})

// 方法
const handleInput = () => {
  if (!viewSource.value && editorContent.value) {
    emit('update:modelValue', editorContent.value.innerHTML)
  }
}

const handleBlur = (event) => {
  emit('blur', event)
}

const handleFocus = (event) => {
  emit('focus', event)
}

const execCommand = (command, value = null) => {
  if (viewSource.value) return
  
  // 确保编辑器有焦点
  if (editorContent.value) {
    editorContent.value.focus()
  }
  
  // 执行命令
  document.execCommand(command, false, value)
  
  // 触发输入事件
  handleInput()
}

const insertList = (type) => {
  execCommand(type === 'ordered' ? 'insertOrderedList' : 'insertUnorderedList')
}

const insertLink = () => {
  // 获取选中的文本
  const selection = window.getSelection()
  const selectedText = selection.toString()
  
  linkText.value = selectedText
  linkUrl.value = ''
  showLinkModal.value = true
}

const insertImage = () => {
  imageUrl.value = ''
  imageAlt.value = ''
  imageWidth.value = ''
  showImageModal.value = true
}

const insertLinkConfirm = () => {
  if (!linkUrl.value.trim()) {
    alert('请输入链接地址')
    return
  }
  
  // 如果有选中的文本，使用选中的文本作为链接文本
  const selection = window.getSelection()
  const selectedText = selection.toString()
  
  if (selectedText && !linkText.value) {
    linkText.value = selectedText
  }
  
  // 创建链接HTML
  const linkHtml = `<a href="${linkUrl.value}" target="_blank">${linkText.value || linkUrl.value}</a>`
  
  // 插入链接
  document.execCommand('insertHTML', false, linkHtml)
  
  // 触发输入事件
  handleInput()
  
  // 关闭模态框
  closeLinkModal()
}

const insertImageConfirm = () => {
  if (!imageUrl.value.trim()) {
    alert('请输入图片地址')
    return
  }
  
  // 构建图片HTML
  let imgHtml = `<img src="${imageUrl.value}" alt="${imageAlt.value || '图片'}"`
  
  if (imageWidth.value.trim()) {
    imgHtml += ` style="width: ${imageWidth.value}"`
  }
  
  imgHtml += '>'
  
  // 插入图片
  document.execCommand('insertHTML', false, imgHtml)
  
  // 触发输入事件
  handleInput()
  
  // 关闭模态框
  closeImageModal()
}

const closeLinkModal = () => {
  showLinkModal.value = false
  linkUrl.value = ''
  linkText.value = ''
}

const closeImageModal = () => {
  showImageModal.value = false
  imageUrl.value = ''
  imageAlt.value = ''
  imageWidth.value = ''
}

const undo = () => {
  execCommand('undo')
}

const redo = () => {
  execCommand('redo')
}

const clearFormatting = () => {
  execCommand('removeFormat')
}

const showSource = () => {
  viewSource.value = !viewSource.value
}

// 暴露方法给父组件
defineExpose({
  focus: () => {
    if (editorContent.value) {
      editorContent.value.focus()
    }
  },
  blur: () => {
    if (editorContent.value) {
      editorContent.value.blur()
    }
  }
})
</script>

<style scoped>
.rich-text-editor {
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  overflow: hidden;
  background-color: white;
}

.editor-toolbar {
  background-color: #f8fafc;
  border-bottom: 1px solid #e2e8f0;
  padding: 8px 12px;
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
}

.toolbar-group {
  display: flex;
  border-right: 1px solid #e2e8f0;
  padding-right: 8px;
  margin-right: 8px;
}

.toolbar-group:last-child {
  border-right: none;
  padding-right: 0;
  margin-right: 0;
}

.toolbar-btn {
  width: 36px;
  height: 36px;
  border-radius: 4px;
  border: 1px solid #e2e8f0;
  background-color: white;
  color: #475569;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s;
  font-size: 14px;
}

.toolbar-btn:hover {
  background-color: #f1f5f9;
  color: #3b82f6;
  border-color: #cbd5e1;
}

.editor-content {
  min-height: 300px;
  max-height: 500px;
  overflow-y: auto;
  padding: 16px;
  outline: none;
  line-height: 1.6;
  font-family: 'Segoe UI', 'Microsoft YaHei', sans-serif;
  font-size: 14px;
  color: #334155;
}

.editor-content:empty:before {
  content: attr(placeholder);
  color: #94a3b8;
}

.editor-content:focus {
  outline: none;
}

.source-view {
  background-color: #f8fafc;
  font-family: 'Courier New', monospace;
  white-space: pre-wrap;
  word-wrap: break-word;
}

/* 模态框样式 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.modal-content {
  background-color: white;
  border-radius: 12px;
  width: 500px;
  max-width: 90%;
  max-height: 90%;
  overflow: hidden;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px 24px;
  border-bottom: 1px solid #e2e8f0;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
}

.modal-close {
  background: none;
  border: none;
  color: #64748b;
  font-size: 20px;
  cursor: pointer;
  padding: 4px;
  border-radius: 4px;
  transition: all 0.2s;
}

.modal-close:hover {
  background-color: #f1f5f9;
  color: #475569;
}

.modal-body {
  padding: 24px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  font-size: 14px;
  font-weight: 500;
  color: #475569;
}

.form-group input {
  width: 100%;
  padding: 10px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  font-size: 14px;
  color: #1e293b;
  transition: all 0.2s;
}

.form-group input:focus {
  outline: none;
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.modal-footer {
  padding: 20px 24px;
  border-top: 1px solid #e2e8f0;
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

.btn {
  padding: 10px 20px;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
  border: none;
}

.btn-primary {
  background-color: #3b82f6;
  color: white;
}

.btn-primary:hover {
  background-color: #2563eb;
}

.btn-secondary {
  background-color: #f1f5f9;
  color: #475569;
}

.btn-secondary:hover {
  background-color: #e2e8f0;
}

/* 编辑器内容样式 */
.editor-content h1,
.editor-content h2,
.editor-content h3 {
  margin-top: 1em;
  margin-bottom: 0.5em;
  color: #1e293b;
}

.editor-content h1 {
  font-size: 24px;
  font-weight: 700;
}

.editor-content h2 {
  font-size: 20px;
  font-weight: 600;
}

.editor-content h3 {
  font-size: 18px;
  font-weight: 600;
}

.editor-content p {
  margin-bottom: 1em;
}

.editor-content ul,
.editor-content ol {
  margin-bottom: 1em;
  padding-left: 24px;
}

.editor-content li {
  margin-bottom: 0.5em;
}

.editor-content a {
  color: #3b82f6;
  text-decoration: none;
}

.editor-content a:hover {
  text-decoration: underline;
}

.editor-content img {
  max-width: 100%;
  height: auto;
  border-radius: 6px;
  margin: 8px 0;
}

.editor-content blockquote {
  border-left: 4px solid #e2e8f0;
  padding-left: 16px;
  margin: 16px 0;
  color: #64748b;
  font-style: italic;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .editor-toolbar {
    flex-direction: column;
    align-items: stretch;
  }
  
  .toolbar-group {
    border-right: none;
    border-bottom: 1px solid #e2e8f0;
    padding-right: 0;
    margin-right: 0;
    padding-bottom: 8px;
    margin-bottom: 8px;
    justify-content: center;
  }
  
  .toolbar-group:last-child {
    border-bottom: none;
    padding-bottom: 0;
    margin-bottom: 0;
  }
  
  .modal-content {
    width: 95%;
  }
}
</style>