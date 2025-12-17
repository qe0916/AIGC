<template>
    <div class="app-layout">
        <!-- 导入导航栏（你的 Navbar 路径是 components/layout/Navbar.vue） -->
        <Navbar />
        <!-- 内容插槽：放个人中心/首页的内容 -->
        <main class="content pt-20 pb-20 min-h-[calc(100vh-64px-64px)]">
            <slot />
        </main>
        <!-- 导入页脚（你的 Footer 路径是 components/layout/Footer.vue） -->
        <Footer />
    </div>
</template>

<script setup>
// 导入路径必须和你实际的 Navbar/Footer 一致
import Navbar from '@/components/layout/Navbar.vue'
import Footer from '@/components/layout/Footer.vue'
</script>

<style scoped>
.content {
    width: 100%;
    box-sizing: border-box;
}

.app-layout {
    min-height: 100vh;
    display: flex;
    flex-direction: column;
}

main {
    flex: 1;
}
</style>