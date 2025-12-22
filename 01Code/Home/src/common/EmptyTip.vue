<template>
  <div class="empty-tip">
    <div class="empty-icon">
      <svg width="48" height="48" viewBox="0 0 1024 1024" xmlns="http://www.w3.org/2000/svg" fill="#ccc">
        <path d="M512 128c-212.064 0-384 171.936-384 384s171.936 384 384 384 384-171.936 384-384S724.064 128 512 128z m0 698.88c-174.4 0-316.8-142.4-316.8-314.88s142.4-314.88 316.8-314.88 316.8 142.4 316.8 314.88-142.4 314.88-316.8 314.88z" />
        <path d="M512 384c-26.56 0-48 21.44-48 48s21.44 48 48 48 48-21.44 48-48-21.44-48-48-48z m0 128c-17.696 0-32-14.304-32-32s14.304-32 32-32 32 14.304 32 32-14.304 32-32 32z" />
      </svg>
    </div>
    <p class="empty-text">{{ tipText }}</p>
  </div>
</template>

<script setup>
import { defineProps } from 'vue';

const props = defineProps({
  tipText: {
    type: String,
    default: '暂无数据'
  }
});
</script>

<style scoped>
.empty-tip {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 40px 0;
  color: #999;
}

.empty-icon {
  margin-bottom: 16px;
}

.empty-text {
  font-size: 14px;
}
</style>