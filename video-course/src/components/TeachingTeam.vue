<template>
  <div class="teaching-team">
    <!-- 团队标题区域 -->
    <div class="team-header">
      <h2>教学团队</h2>
      <p class="team-desc">课程负责人及核心教学团队</p>
    </div>

    <!-- 教师列表 -->
    <div class="team-members">
      <div
        class="member-card"
        v-for="teacher in teachers"
        :key="teacher.id"
        :class="{ leader: teacher.role === '课程负责人' }"
      >
      <!-- 教师头像 -->
      <div class="member-avatar">
        <!-- 头像兜底：无图片时显示姓名首字 -->
        <img
          :src="teacher.avatar || '/src/assets/logo.svg'"
          :alt="teacher.name"
          @error="(e) => e.target.src = '/src/assets/logo.svg'"
        />
        <!-- 课程负责人标识 -->
        <span v-if="teacher.role === '课程负责人'" class="leader-badge">负责人</span>
      </div>

      <!-- 教师信息 -->
      <div class="member-info">
        <div class="member-name">{{ teacher.name }}</div>
        <div class="member-role">{{ teacher.role }}</div>
        <div class="member-title">{{ teacher.title }}</div>
        <!-- 简介首行缩进 + 超出省略 -->
        <div class="member-intro">{{ teacher.introduction }}</div>
      </div>
    </div>
  </div>
  </div>
</template>

<script setup lang="ts">
// 导入Teacher类型（确保类型定义完整）
import type { Teacher } from '@/types/teacher'
defineProps<{ teacher: Teacher[] }>()
const teachers = [
  {
    id: 1,
    name: '张三',
    role: '课程负责人',
    title: '教授/博士生导师',
    avatar: '/src/assets/avatar1.jpg', // 可选，无则用兜底图
    introduction: '张三教授长期从事计算机科学与技术专业教学工作，主持国家级精品课程2门，发表教学改革论文10余篇，教学经验丰富。'
  },
  {
    id: 2,
    name: '李四',
    role: '核心教师',
    title: '副教授',
    avatar: '', // 测试兜底图
    introduction: '李四副教授主要负责算法设计与分析课程的教学，参与多项省级教学改革项目，曾获校级教学优秀奖。'
  },
  {
    id: 3,
    name: '李四',
    role: '核心教师',
    title: '副教授',
    avatar: '', // 测试兜底图
    introduction: '李四副教授主要负责算法设计与分析课程的教学，参与多项省级教学改革项目，曾获校级教学优秀奖。'
  }
]
// 补充：若需要默认值/非空校验，可改用运行时声明（二选一）
// defineProps({
//   teachers: {
//     type: Array as () => Teacher[],
//     required: true,
//     default: () => []
//   }
// })
</script>

<style scoped>
.teaching-team {
  width: 100%;
  padding: 20px 0;
}

/* 标题区域 */
.team-header {
  margin-bottom: 24px;
  text-align: left;
}

.team-header h2 {
  font-size: 18px;
  font-weight: 600;
  color: #2c3e50;
  margin: 0 0 8px 0;
}

.team-desc {
  font-size: 14px;
  color: #7f8c8d;
  margin: 0;
}

/* 教师列表 - 响应式布局 */
.team-members {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  width: 100%;
}

/* 教师卡片 */
.member-card {
  display: flex;
  align-items: flex-start;
  gap: 16px;
  padding: 20px;
  background: #ffffff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  transition: all 0.3s ease;
  border: 1px solid #f5f7fa;
}

/* 课程负责人卡片高亮 */
.member-card.leader {
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.1);
}

.member-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

/* 头像区域 */
.member-avatar {
  position: relative;
  flex-shrink: 0; /* 防止头像被压缩 */
}

.member-avatar img {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  object-fit: cover; /* 保持头像比例 */
  border: 2px solid #f5f7fa;
}

/* 负责人徽章 */
.leader-badge {
  position: absolute;
  bottom: 0;
  right: 0;
  background: #409eff;
  color: white;
  font-size: 12px;
  padding: 2px 6px;
  border-radius: 10px;
  white-space: nowrap;
}

/* 教师信息区域 */
.member-info {
  flex: 1; /* 占满剩余宽度 */
  min-width: 0; /* 防止内容溢出 */
}

.member-name {
  font-size: 16px;
  font-weight: 600;
  color: #2c3e50;
  margin-bottom: 4px;
}

.member-role {
  font-size: 14px;
  color: #409eff;
  margin-bottom: 4px;
  font-weight: 500;
}

.member-title {
  font-size: 14px;
  color: #7f8c8d;
  margin-bottom: 8px;
}

.member-intro {
  font-size: 13px;
  color: #666666;
  line-height: 1.6;
  text-indent: 2em; /* 简介首行缩进2字符 */
  display: -webkit-box;
  -webkit-line-clamp: 3; /* 最多显示3行 */
  -webkit-box-orient: vertical;
  overflow: hidden; /* 超出省略 */
}

/* 响应式适配 - 移动端 */
@media (max-width: 768px) {
  .team-members {
    grid-template-columns: 1fr;
  }

  .member-card {
    flex-direction: column;
    align-items: center;
    text-align: center;
  }

  .member-intro {
    text-indent: 0; /* 移动端取消首行缩进，居中更美观 */
    -webkit-line-clamp: 4; /* 移动端多显示1行 */
  }

  .leader-badge {
    bottom: 0;
    left: 50%;
    transform: translateX(50%);
  }
}
</style>
