<template>
    <div class="publish-work">
        <!-- 发布模态框 -->
        <teleport to="body">
            <div v-if="showModal" class="fixed inset-0 bg-black/50 flex items-center justify-center z-50">
                <div class="bg-white rounded-lg w-full max-w-2xl max-h-[90vh] overflow-auto">
                    <!-- 模态框头部 -->
                    <div class="p-4 border-b flex justify-between items-center">
                        <h3 class="font-medium text-gray-800">发布作品</h3>
                        <button @click="showModal = false" class="text-gray-500 hover:text-gray-700 text-xl">✕</button>
                    </div>
                    
                    <!-- 模态框内容 -->
                    <div class="p-6">
                        <!-- 作品类型选择 -->
                        <div class="mb-6">
                            <label class="block text-base font-medium text-gray-700 mb-2">选择发布类型</label>
                            <div class="grid grid-cols-2 md:grid-cols-4 gap-3">
                                <button 
                                    v-for="type in publishTypes" 
                                    :key="type.value"
                                    @click="selectedType = type.value"
                                    :class="selectedType === type.value 
                                        ? 'border-2 border-blue-500 bg-blue-50 rounded-lg p-3 text-center' 
                                        : 'border border-gray-200 rounded-lg p-3 text-center hover:border-blue-300 hover:bg-blue-50'"
                                >
                                    <div class="text-2xl mb-1">{{ type.icon }}</div>
                                    <div class="text-base font-medium text-gray-700">{{ type.label }}</div>
                                </button>
                            </div>
                        </div>
                        
                        <!-- 作品信息表单 -->
                        <form @submit.prevent="handleSubmit">
                            <!-- 作品标题 -->
                            <div class="mb-4">
                                <label for="title" class="block text-base font-medium text-gray-700 mb-1">作品标题</label>
                                <input 
                                    type="text" 
                                    id="title" 
                                    v-model="form.title"
                                    required
                                    class="w-full border border-gray-200 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500/30 focus:border-blue-500"
                                    placeholder="请输入作品标题"
                                >
                            </div>
                            
                            <!-- 作品描述 -->
                            <div class="mb-4">
                                <label for="description" class="block text-base font-medium text-gray-700 mb-1">作品描述</label>
                                <textarea 
                                    id="description" 
                                    v-model="form.description"
                                    rows="4"
                                    class="w-full border border-gray-200 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500/30 focus:border-blue-500"
                                    placeholder="请输入作品描述"
                                ></textarea>
                            </div>
                            
                            <!-- 作品分类 -->
                            <div class="mb-4">
                                <label for="category" class="block text-base font-medium text-gray-700 mb-1">作品分类</label>
                                <select 
                                    id="category" 
                                    v-model="form.category"
                                    class="w-full border border-gray-200 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500/30 focus:border-blue-500"
                                >
                                    <option value="">请选择分类</option>
                                    <option value="art">艺术创作</option>
                                    <option value="design">设计作品</option>
                                    <option value="education">教育资源</option>
                                    <option value="technology">科技作品</option>
                                    <option value="other">其他</option>
                                </select>
                            </div>
                            
                            <!-- 标签 -->
                            <div class="mb-4">
                                <label class="block text-base font-medium text-gray-700 mb-1">标签</label>
                                <div class="flex flex-wrap gap-2 mb-2">
                                    <span 
                                        v-for="tag in form.tags" 
                                        :key="tag"
                                        class="px-2 py-1 bg-gray-100 rounded-full text-sm flex items-center gap-1"
                                    >
                                        {{ tag }}
                                        <button 
                                            type="button" 
                                            @click="removeTag(tag)"
                                            class="text-gray-500 hover:text-gray-700"
                                        >
                                            ✕
                                        </button>
                                    </span>
                                </div>
                                <div class="flex gap-2">
                                    <input 
                                        type="text" 
                                        v-model="newTag"
                                        @keyup.enter="addTag"
                                        class="flex-1 border border-gray-200 rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500/30 focus:border-blue-500"
                                        placeholder="输入标签后按回车添加"
                                    >
                                    <button 
                                        type="button" 
                                        @click="addTag"
                                        class="px-3 py-2 bg-gray-100 text-gray-700 rounded-lg hover:bg-gray-200"
                                    >
                                        添加
                                    </button>
                                </div>
                            </div>
                            
                            <!-- 文件上传 -->
                            <div class="mb-6">
                                <label class="block text-base font-medium text-gray-700 mb-2">上传作品</label>
                                <div 
                                    class="border-2 border-dashed border-gray-200 rounded-lg p-8 text-center hover:border-blue-500 transition-colors"
                                    @drop="handleDrop"
                                    @dragover.prevent
                                    @dragenter.prevent
                                >
                                    <input 
                                        type="file" 
                                        ref="fileInput"
                                        multiple
                                        :accept="getAcceptTypes()"
                                        @change="handleFileChange"
                                        class="hidden"
                                    >
                                    <div class="text-gray-400 mb-2">📁</div>
                                    <p class="text-base text-gray-500 mb-3">拖拽文件到此处或</p>
                                    <button 
                                        type="button" 
                                        @click="fileInput.click()"
                                        class="px-4 py-1.5 bg-blue-500 text-white rounded-lg hover:bg-blue-600 transition-colors"
                                    >
                                        选择文件
                                    </button>
                                    <p class="text-sm text-gray-400 mt-2">支持{{ getSupportTypesText() }}</p>
                                </div>
                                
                                <!-- 上传的文件列表 -->
                                <div v-if="uploadedFiles.length > 0" class="mt-4 space-y-2">
                                    <div 
                                        v-for="(file, index) in uploadedFiles" 
                                        :key="index"
                                        class="flex items-center gap-2 p-2 bg-gray-50 rounded-lg"
                                    >
                                        <div class="w-8 h-8 bg-gray-200 rounded flex items-center justify-center text-gray-500">
                                            {{ file.name.split('.').pop().toUpperCase() }}
                                        </div>
                                        <div class="flex-1 min-w-0">
                                            <p class="text-base text-gray-800 truncate">{{ file.name }}</p>
                                            <p class="text-sm text-gray-500">{{ formatFileSize(file.size) }}</p>
                                        </div>
                                        <button 
                                            type="button" 
                                            @click="removeFile(index)"
                                            class="text-red-500 hover:text-red-700"
                                        >
                                            ✕
                                        </button>
                                    </div>
                                </div>
                            </div>
                            
                            <!-- 权限设置 -->
                            <div class="mb-6">
                                <label class="block text-base font-medium text-gray-700 mb-2">权限设置</label>
                                <div class="flex items-center gap-4">
                                    <label class="flex items-center gap-2">
                                        <input 
                                            type="radio" 
                                            v-model="form.permission" 
                                            value="public"
                                            class="text-blue-500"
                                        >
                                        <span class="text-base text-gray-700">公开</span>
                                    </label>
                                    <label class="flex items-center gap-2">
                                        <input 
                                            type="radio" 
                                            v-model="form.permission" 
                                            value="private"
                                            class="text-blue-500"
                                        >
                                        <span class="text-base text-gray-700">私有</span>
                                    </label>
                                    <label class="flex items-center gap-2">
                                        <input 
                                            type="radio" 
                                            v-model="form.permission" 
                                            value="protected"
                                            class="text-blue-500"
                                        >
                                        <span class="text-base text-gray-700">仅关注者可见</span>
                                    </label>
                                </div>
                            </div>
                            
                            <!-- 提交按钮 -->
                            <div class="flex justify-end gap-3">
                                <button 
                                    type="button" 
                                    @click="showModal = false"
                                    class="px-6 py-2 border border-gray-200 rounded-lg text-gray-700 hover:bg-gray-50 transition-colors"
                                >
                                    取消
                                </button>
                                <button 
                                    type="submit" 
                                    :disabled="uploadedFiles.length === 0"
                                    class="px-6 py-2 bg-blue-500 text-white rounded-lg hover:bg-blue-600 transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
                                >
                                    发布
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
       
    </teleport>
    </div>
    <!-- 触发按钮插槽 -->
    <slot 
        :onClick="() => showModal = true"
    ></slot>
</template>

<script setup>
import { ref, computed } from 'vue';

// 组件属性
const props = defineProps({
    // 可以通过props控制初始显示
    initialShow: {
        type: Boolean,
        default: false
    }
});

// 组件事件
const emit = defineEmits(['publish-success']);

// 状态
const showModal = ref(props.initialShow);
const selectedType = ref('image');
const newTag = ref('');
const uploadedFiles = ref([]);
const fileInput = ref(null);

// 表单数据
const form = ref({
    title: '',
    description: '',
    category: '',
    tags: [],
    permission: 'public'
});

// 发布类型
const publishTypes = [
    { label: '图片', value: 'image', icon: '🖼️', extensions: ['jpg', 'jpeg', 'png', 'gif', 'webp'] },
    { label: '视频', value: 'video', icon: '🎥', extensions: ['mp4', 'avi', 'mov', 'wmv', 'flv'] },
    { label: '音乐', value: 'music', icon: '🎵', extensions: ['mp3', 'wav', 'ogg', 'flac', 'm4a'] },
    { label: '3D模型', value: '3d', icon: '🗿', extensions: ['obj', 'fbx', 'gltf', 'glb', 'stl'] },
    { label: '模型', value: 'model', icon: '🤖', extensions: ['zip', 'rar', '7z'] },
    { label: '工作流', value: 'workflow', icon: '🔄', extensions: ['json', 'yaml', 'yml'] },
    { label: '笔记', value: 'note', icon: '📝', extensions: ['md', 'txt', 'pdf'] }
];

// 根据选择的类型获取允许的文件类型
const getAcceptTypes = () => {
    const type = publishTypes.find(t => t.value === selectedType);
    if (!type) return '*';
    return type.extensions.map(ext => `.${ext}`).join(',');
};

// 获取支持的文件类型文本
const getSupportTypesText = () => {
    const type = publishTypes.find(t => t.value === selectedType);
    if (!type) return '所有文件';
    return type.extensions.join('、');
};

// 添加标签
const addTag = () => {
    if (newTag.value.trim() && !form.value.tags.includes(newTag.value.trim())) {
        form.value.tags.push(newTag.value.trim());
        newTag.value = '';
    }
};

// 移除标签
const removeTag = (tag) => {
    form.value.tags = form.value.tags.filter(t => t !== tag);
};

// 处理文件选择
const handleFileChange = (e) => {
    const files = Array.from(e.target.files);
    uploadedFiles.value = [...uploadedFiles.value, ...files];
};

// 处理拖拽文件
const handleDrop = (e) => {
    e.preventDefault();
    const files = Array.from(e.dataTransfer.files);
    uploadedFiles.value = [...uploadedFiles.value, ...files];
};

// 移除文件
const removeFile = (index) => {
    uploadedFiles.value.splice(index, 1);
};

// 格式化文件大小
const formatFileSize = (bytes) => {
    if (bytes === 0) return '0 B';
    const k = 1024;
    const sizes = ['B', 'KB', 'MB', 'GB'];
    const i = Math.floor(Math.log(bytes) / Math.log(k));
    return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i];
};

// 提交表单
const handleSubmit = () => {
    // 这里可以添加表单验证
    if (!form.value.title) {
        alert('请输入作品标题');
        return;
    }
    
    if (uploadedFiles.value.length === 0) {
        alert('请上传作品文件');
        return;
    }
    
    // 模拟发布请求
    console.log('发布作品:', {
        type: selectedType.value,
        ...form.value,
        files: uploadedFiles.value
    });
    
    // 触发发布成功事件
    emit('publish-success', {
        type: selectedType.value,
        ...form.value
    });
    
    // 重置表单
    resetForm();
    
    // 关闭模态框
    showModal.value = false;
};

// 重置表单
const resetForm = () => {
    selectedType.value = 'image';
    newTag.value = '';
    uploadedFiles.value = [];
    form.value = {
        title: '',
        description: '',
        category: '',
        tags: [],
        permission: 'public'
    };
};
</script>

<style scoped>
.publish-work {
    position: relative;
}
</style>