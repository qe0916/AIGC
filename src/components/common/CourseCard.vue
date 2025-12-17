<!-- src/components/common/CourseCard.vue -->
<template>
  <div class="course-card" @click="handleClick">
    <div class="course-image">
      <img :src="course.image" :alt="course.title">
      <div class="course-category">{{ course.category }}</div>
    </div>
    <div class="course-content">
      <h3 class="course-title">{{ course.title }}</h3>
      <p class="course-description">{{ course.description }}</p>
      <div class="course-meta">
        <div class="course-meta-item">
          <i class="far fa-clock"></i>
          <span>{{ course.hours }}课时</span>
        </div>
        <div class="course-meta-item">
          <i class="fas fa-user-graduate"></i>
          <span>{{ course.students }}人学习</span>
        </div>
      </div>
      <div class="course-footer">
        <div class="course-rating">
          <i class="fas fa-star"></i>
          <span>{{ course.rating }}</span>
        </div>
        <button class="btn btn-primary" @click.stop="handleDetailClick">
          查看详情
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { defineProps, defineEmits } from 'vue'

const props = defineProps({
  course: {
    type: Object,
    required: true,
    default: () => ({
      title: '',
      category: '',
      image: '',
      description: '',
      hours: 0,
      students: 0,
      rating: 0
    })
  }
})

const emit = defineEmits(['click', 'detail-click'])

const handleClick = () => {
  // 首先确保滚动到顶部
  window.scrollTo({
    top: 0,
    behavior: 'smooth'
  });
  
  // 然后触发点击事件，让父组件处理路由跳转
  // 使用setTimeout确保滚动先执行
  setTimeout(() => {
    emit('click', props.course);
  }, 100);
}

const handleDetailClick = () => {
  emit('detail-click', props.course);
}
</script>

<style scoped>
/* CourseCard样式 */
.course-card {
  background-color: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
}

.course-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
}

.course-image {
  height: 180px;
  background-color: #e2e8f0;
  position: relative;
  overflow: hidden;
}

.course-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}

.course-card:hover .course-image img {
  transform: scale(1.05);
}

.course-category {
  position: absolute;
  top: 15px;
  left: 15px;
  background-color: rgba(59, 130, 246, 0.9);
  color: white;
  padding: 5px 12px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: 600;
}

.course-content {
  padding: 20px;
}

.course-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 10px;
  height: 50px;
  overflow: hidden;
}

.course-description {
  color: #64748b;
  font-size: 14px;
  margin-bottom: 20px;
  height: 60px;
  overflow: hidden;
}

.course-meta {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20px;
  font-size: 14px;
  color: #64748b;
}

.course-meta-item {
  display: flex;
  align-items: center;
  gap: 5px;
}

.course-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.course-rating {
  display: flex;
  align-items: center;
  gap: 5px;
  color: #f59e0b;
}

.btn {
  display: inline-block;
  padding: 10px 20px;
  border-radius: 6px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  border: none;
  font-size: 16px;
}

.btn-primary {
  background-color: #3b82f6;
  color: white;
}

.btn-primary:hover {
  background-color: #2563eb;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.3);
}
</style>