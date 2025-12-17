<template>
  <!-- 路由出口：Vue Router 会根据地址栏路径，自动渲染对应组件（首页/个人中心） -->
  <router-view />
</template>

<script setup>
// 无需导入任何组件！路由会自动加载 HomeView/PersonalCenterView
</script>

<style scoped>
/* 可保留全局样式，无需额外代码 */
</style>