<template>
  <div class="course-introduction">
    <!-- 自定义栏目导航 -->
    <div class="intro-nav">
      <div class="nav-list">
        <div class="nav-item" v-for="section in sections" :key="section.id">
          {{ section.title }}
        </div>
      </div>
    </div>

    <!-- 富文本内容区域 -->
    <div class="intro-content">
      <div class="content-section">
        <h2>课程背景</h2>
        <div class="rich-text-content">
          <!-- 富文本内容占位 -->
          <p style="text-indent: 2em">当今世界百年之未有变局加速演进，国内改革发展稳定任务艰巨繁重。
            站在“两个一百年”奋斗目标的历史交汇点上，青年学生树立正确的历史观、大局观、角色观任重道远。
            我们必须全面贯彻党的基本理论、基本路线、基本方略，坚持稳中求进工作总基调，
            坚定不移贯彻新发展理念，着力构建新发展格局，统筹国内国际两个大局，
            办好发展安全两件大事，推进国家治理体系和治理能力现代化，不断开创党和国家事业发展新局面。</p>
          <p style="text-indent: 2em">《形势与政策》课程教学内容常变常新，课程组依据教育部相关文件精神，
            聚焦新时代国际国内时事热点，重点围绕全面从严治党、经济社会发展
            （经济、社会、文化、社会、生态文明等）、港澳台工作及国际形势发展等四个方面教学主题，
            确保教学内容稳定性及时效性。</p>
          <p style="text-indent: 2em"> 为确保教学时效，加强教师学生沟通，及时回应学生的疑惑，课程组每学期开课期间，
            全程有任课教师及助理在线、或人文楼123室答疑。操作手册及时间、地点等详情，
            将通过课堂派及学工教务系统及时推送。</p>
        </div>
      </div>

      <div class="content-section">
        <h2>课程目标</h2>
        <div class="rich-text-content">
          <!-- 富文本内容占位 -->

        </div>
      </div>

      <div class="content-section">
        <h2>课程特色</h2>
        <div class="rich-text-content">
          <!-- 富文本内容占位 -->

        </div>
      </div>

      <div class="content-section">
        <h2>课程框架</h2>
        <div class="rich-text-content">
          <!-- 富文本内容占位 -->

        </div>
      </div>

      <div class="content-section">
        <h2>教学计划</h2>
        <div class="rich-text-content">
          <!-- 富文本内容占位 -->

        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">

import type { Section } from '@/types/section'

defineProps<{ sections: Section[] }>()
</script>
