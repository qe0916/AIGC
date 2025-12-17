<template>
  <footer class="bg-gray-800 text-white py-6 w-full h-64">
    <!-- 主要容器添加左右边距 -->
    <div class="container mx-auto px-[20%]">
      <!-- 主要内容区域 -->
      <div class="flex flex-col lg:flex-row mb-3">
        <!-- 左栏：友情链接和支持服务 -->
        <div class="lg:w-2/3">
          <div class="flex flex-col gap-5">

            <div>
              <h4 class="text-lg ">页脚导航</h4> <!-- 移除 text-right -->
              <ul class="list-none p-0 m-0 flex flex-wrap gap-x-4 gap-y-2"> <!-- 移除 justify-end -->
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">CHAS 院校邦官网</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">黑马程序员</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">传智汇</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">博学谷</a></li>
              </ul>
            </div>
            <!-- 上面：友情链接 -->
            <div>
              <h4 class="text-lg ">友情链接</h4> <!-- 移除 text-right -->
              <ul class="list-none p-0 m-0 flex flex-wrap gap-x-4 gap-y-2"> <!-- 移除 justify-end -->
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">CHAS 院校邦官网</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">黑马程序员</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">传智汇</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">博学谷</a></li>
              </ul>
            </div>

            <!-- 下面：支持服务   -->
            <div>
              <h4 class="text-lg ">支持服务</h4> <!-- 移除 text-right -->
              <ul class="list-none p-0 m-0 flex flex-wrap gap-x-4 gap-y-2"> <!-- 移除 justify-end -->
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">教程专区</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">服务条款</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">意见反馈</a></li>
                <li><a href="#" class="text-gray-300 hover:text-white transition whitespace-nowrap">关于我们</a></li>
              </ul>
            </div>
          </div>
        </div>

        <!-- 右栏：二维码 -->
        <div class="lg:w-1/3">
          <div class="flex flex-col items-start"> <!-- 改为 items-start 左对齐 -->
            <!-- 二维码区域 -->
            <div class="mb-4">
              <div class="w-40 h-40  rounded-lg flex items-center justify-center mb-2 overflow-hidden">
                <img 
                  src="@/assets/images/logo.png" 
                  alt="平台二维码" 
                  class="w-full h-full object-cover"
                >
              </div>
              <div class="text-sm text-gray-300"> <!-- 移除 text-center -->
                扫码了解我们
              </div>
            </div>      
          </div>
        </div>
      </div>

      <!-- 底部版权信息 -->
      <div class=" pt-4">
        <div class="text-center text-gray-400 text-sm">
          <p>© 2023 江苏传智播客教育科技股份有限公司 苏ICP备16007882号-6 | 营业执照 网安备32132202001056号</p>
        </div>
      </div>
    </div>
  </footer>
</template>

<script setup>
</script>

<style scoped>
/* 响应式调整 */
@media (max-width: 768px) {
  .container {
    padding-left: 1rem;
    padding-right: 1rem;
  }
  
  /* 小屏幕时调整间距 */
  .gap-x-4 {
    column-gap: 2rem;
  }
}
</style>