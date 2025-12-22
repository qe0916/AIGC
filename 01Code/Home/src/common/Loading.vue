<template>
  <div class="flex items-center justify-center py-4 w-full">
    <div class="w-6 h-6 border-2 border-blue-500 border-t-transparent rounded-full animate-spin"></div>
    <span class="ml-2 text-sm text-gray-600">{{ text || '加载中...' }}</span>
  </div>
</template>

<script setup>
defineProps({
  text: {
    type: String,
    default: ''
  }
})
</script>