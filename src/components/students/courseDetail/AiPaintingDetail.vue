<template>
    <div class="course-detail-page max-w-7xl mx-auto px-4 py-6">
        <!-- 面包屑导航 -->
        <div class="text-base text-gray-500 mb-4">
            <a @click="$router.push({ name: 'MyCourse' })" class="hover:text-blue-500 cursor-pointer">我的课堂</a>
            <span class="mx-2">/</span>
            <span>AI绘画实战进阶课程</span>
        </div>

        <!-- 课程头部：封面+基本信息 -->
        <div class="bg-white rounded-lg shadow-sm border border-gray-100 overflow-hidden mb-6">
            <div class="grid grid-cols-1 lg:grid-cols-4">
                <!-- 课程封面（替换为本地路径） -->
                <div class="lg:col-span-1">
                    <img src="@/assets/images/course-cover1.png" alt="AI绘画实战进阶课程" class="w-full h-full object-cover">
                </div>
                <!-- 课程基本信息 -->
                <div class="lg:col-span-3 p-6">
                    <div class="flex flex-wrap items-start justify-between gap-4">
                        <div class="flex-1">
                            <h2 class="text-2xl font-bold text-gray-800 mb-2">AI绘画实战进阶课程</h2>
                            <div class="flex items-center text-base text-gray-500 mb-3">
                                <span>李老师</span>
                                <span class="mx-2">•</span>
                                <span class="bg-green-50 text-green-600 text-sm px-2 py-0.5 rounded">进行中</span>
                                <span class="mx-2">•</span>
                                <span>120人已学习</span>
                            </div>
                            <div class="flex text-yellow-400 mb-3">
                                <span>★★★★★</span>
                                <span class="text-gray-400 ml-1 text-base">(0条评价)</span>
                            </div>
                            <p class="text-gray-600 line-clamp-3 mb-4">
                                从基础到进阶的AI绘画实战课程，覆盖MidJourney、Stable
                                Diffusion等主流工具，教你掌握风格化创作、商业级海报设计、角色原画生成等技能，适合设计爱好者、新媒体从业者入门进阶。
                            </p>
                            <!-- 学习进度（可选） -->
                            <div class="w-full bg-gray-100 rounded-full h-2 mb-2">
                                <div class="bg-blue-500 h-2 rounded-full" style="width: 35%"></div>
                            </div>
                            <p class="text-sm text-gray-500">学习进度：35%（8/24课时）</p>
                        </div>
                        <!-- 学习操作按钮 -->
                        <div class="flex flex-col gap-2 min-w-[120px]">
                            <button
                                class="bg-blue-500 text-white py-2 px-6 rounded hover:bg-blue-600 transition-colors w-full">
                                继续学习
                            </button>
                            <button
                                class="border border-gray-200 py-2 px-6 rounded hover:bg-gray-50 transition-colors w-full">
                                加入收藏
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- 课程标签页 -->
        <div class="bg-white rounded-lg shadow-sm border border-gray-100 mb-6">
            <div class="border-b border-gray-100">
                <ul class="flex flex-wrap" role="tablist">
                    <li role="presentation" class="mr-1">
                        <button class="py-3 px-6 font-medium transition-colors"
                            :class="activeTab === 'intro' ? 'text-blue-500 border-b-2 border-blue-500' : 'text-gray-500 hover:text-gray-700'"
                            @click="activeTab = 'intro'" role="tab">
                            课程介绍
                        </button>
                    </li>
                    <li role="presentation" class="mr-1">
                        <button class="py-3 px-6 font-medium transition-colors"
                            :class="activeTab === 'outline' ? 'text-blue-500 border-b-2 border-blue-500' : 'text-gray-500 hover:text-gray-700'"
                            @click="activeTab = 'outline'" role="tab">
                            课程大纲
                        </button>
                    </li>
                    <li role="presentation" class="mr-1">
                        <button class="py-3 px-6 font-medium transition-colors"
                            :class="activeTab === 'teacher' ? 'text-blue-500 border-b-2 border-blue-500' : 'text-gray-500 hover:text-gray-700'"
                            @click="activeTab = 'teacher'" role="tab">
                            授课老师
                        </button>
                    </li>
                    <li role="presentation">
                        <button class="py-3 px-6 font-medium transition-colors"
                            :class="activeTab === 'discuss' ? 'text-blue-500 border-b-2 border-blue-500' : 'text-gray-500 hover:text-gray-700'"
                            @click="activeTab = 'discuss'" role="tab">
                            学习讨论
                        </button>
                    </li>
                </ul>
            </div>

            <!-- 标签页内容：课程介绍 -->
            <div v-show="activeTab === 'intro'" class="p-6" role="tabpanel">
                <h3 class="text-lg font-medium text-gray-800 mb-3">课程亮点</h3>
                <div class="grid grid-cols-1 md:grid-cols-2 gap-4 mb-6">
                    <div class="flex items-start gap-3">
                        <div
                            class="w-8 h-8 rounded-full bg-blue-100 flex items-center justify-center text-blue-500 flex-shrink-0">
                            ✨
                        </div>
                        <div>
                            <h4 class="font-medium text-gray-700">全工具覆盖</h4>
                            <p class="text-gray-500 text-base">包含MidJourney、Stable Diffusion、DALL·E 3等主流AI绘画工具实操。</p>
                        </div>
                    </div>
                    <div class="flex items-start gap-3">
                        <div
                            class="w-8 h-8 rounded-full bg-blue-100 flex items-center justify-center text-blue-500 flex-shrink-0">
                            🎯
                        </div>
                        <div>
                            <h4 class="font-medium text-gray-700">实战导向</h4>
                            <p class="text-gray-500 text-base">从商业海报、角色设计到场景插画，每节课配套实战案例，学完即可落地。</p>
                        </div>
                    </div>
                </div>
                <h3 class="text-lg font-medium text-gray-800 mb-3">适合人群</h3>
                <div class="text-gray-600 mb-4">
                    <ul class="list-disc pl-5 space-y-1">
                        <li>设计、新媒体行业从业者，想提升AI辅助创作效率</li>
                        <li>绘画爱好者，零基础想快速掌握AI绘画技能</li>
                        <li>电商、运营人员，需要自制宣传物料</li>
                    </ul>
                </div>
                <h3 class="text-lg font-medium text-gray-800 mb-3">学习收获</h3>
                <div class="text-gray-600">
                    <ul class="list-disc pl-5 space-y-1">
                        <li>掌握3种以上AI绘画工具的核心操作</li>
                        <li>独立完成商业级AI绘画作品（海报、插画等）</li>
                        <li>理解AI绘画的提示词逻辑，精准控制生成效果</li>
                    </ul>
                </div>
            </div>

            <!-- 标签页内容：课程大纲 -->
            <div v-show="activeTab === 'outline'" class="p-6" role="tabpanel">
                <div class="mb-4 flex items-center justify-between">
                    <h3 class="text-lg font-medium text-gray-800">课程大纲（共4章 · 24课时）</h3>
                    <span class="text-base text-gray-500">总时长：12小时30分钟</span>
                </div>

                <!-- 章节1 -->
                <div class="border border-gray-100 rounded-lg mb-4">
                    <div class="px-4 py-3 bg-gray-50 flex justify-between items-center cursor-pointer"
                        @click="toggleChapter(1)">
                        <div class="flex items-center gap-2">
                            <span class="text-blue-500">{{ chapterStatus[1] ? '▼' : '▶' }}</span>
                            <h4 class="font-medium text-gray-800">第1章：AI绘画基础入门（6课时）</h4>
                        </div>
                        <span class="text-sm text-gray-500">已完成 4/6课时</span>
                    </div>
                    <div v-show="chapterStatus[1]" class="px-6 py-3 border-t border-gray-100 space-y-3">
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-green-500">✓</span>
                                <span class="text-gray-700">1.1 AI绘画工具生态介绍（15分钟）</span>
                            </div>
                            <span class="text-sm text-gray-500">已学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-green-500">✓</span>
                                <span class="text-gray-700">1.2 MidJourney账号注册与基础指令（20分钟）</span>
                            </div>
                            <span class="text-xs text-gray-500">已学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-green-500">✓</span>
                                <span class="text-gray-700">1.3 Stable Diffusion本地部署教程（30分钟）</span>
                            </div>
                            <span class="text-xs text-gray-500">已学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-green-500">✓</span>
                                <span class="text-gray-700">1.4 提示词基础：关键词组合技巧（25分钟）</span>
                            </div>
                            <span class="text-xs text-gray-500">已学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">1.5 反向提示词：规避生成瑕疵（20分钟）</span>
                            </div>
                            <span class="text-sm text-blue-500">未学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">1.6 实操：生成第一张AI绘画作品（15分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                    </div>
                </div>

                <!-- 章节2 -->
                <div class="border border-gray-100 rounded-lg mb-4">
                    <div class="px-4 py-3 bg-gray-50 flex justify-between items-center cursor-pointer"
                        @click="toggleChapter(2)">
                        <div class="flex items-center gap-2">
                            <span class="text-blue-500">{{ chapterStatus[2] ? '▼' : '▶' }}</span>
                            <h4 class="font-medium text-gray-800">第2章：风格化创作进阶（8课时）</h4>
                        </div>
                        <span class="text-sm text-gray-500">已完成 3/8课时</span>
                    </div>
                    <div v-show="chapterStatus[2]" class="px-6 py-3 border-t border-gray-100 space-y-3">
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-green-500">✓</span>
                                <span class="text-gray-700">2.1 二次元风格：线条与色彩控制（25分钟）</span>
                            </div>
                            <span class="text-xs text-gray-500">已学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-green-500">✓</span>
                                <span class="text-gray-700">2.2 写实风格：光影与质感调整（30分钟）</span>
                            </div>
                            <span class="text-xs text-gray-500">已学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-green-500">✓</span>
                                <span class="text-gray-700">2.3 国风/水墨风格提示词模板（20分钟）</span>
                            </div>
                            <span class="text-xs text-gray-500">已学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">2.4 赛博朋克风格：色彩搭配技巧（25分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">2.5 油画风格：笔触与纹理模拟（30分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">2.6 风格混合：跨风格创作思路（20分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">2.7 实操：定制专属风格提示词库（30分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">2.8 风格化作品复盘与优化（15分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                    </div>
                </div>

                <!-- 章节3 + 章节4 简化展示 -->
                <div class="border border-gray-100 rounded-lg mb-4">
                    <div class="px-4 py-3 bg-gray-50 flex justify-between items-center cursor-pointer"
                        @click="toggleChapter(3)">
                        <div class="flex items-center gap-2">
                            <span class="text-blue-500">{{ chapterStatus[3] ? '▼' : '▶' }}</span>
                            <h4 class="font-medium text-gray-800">第3章：商业级作品实战（6课时）</h4>
                        </div>
                        <span class="text-sm text-gray-500">已完成 1/6课时</span>
                    </div>
                    <div v-show="chapterStatus[3]" class="px-6 py-3 border-t border-gray-100 space-y-3">
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-green-500">✓</span>
                                <span class="text-gray-700">3.1 电商海报：产品融合AI绘画（30分钟）</span>
                            </div>
                            <span class="text-xs text-gray-500">已学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">3.2 公众号封面：轻量化AI创作（20分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                        <!-- 剩余4课时省略，保持结构一致 -->
                        <div class="text-sm text-gray-500 py-2">剩余4课时：角色原画/场景设计/LOGO创作/作品集整理</div>
                    </div>
                </div>

                <div class="border border-gray-100 rounded-lg">
                    <div class="px-4 py-3 bg-gray-50 flex justify-between items-center cursor-pointer"
                        @click="toggleChapter(4)">
                        <div class="flex items-center gap-2">
                            <span class="text-blue-500">{{ chapterStatus[4] ? '▼' : '▶' }}</span>
                            <h4 class="font-medium text-gray-800">第4章：进阶技巧与变现（4课时）</h4>
                        </div>
                        <span class="text-sm text-gray-500">已完成 0/4课时</span>
                    </div>
                    <div v-show="chapterStatus[4]" class="px-6 py-3 border-t border-gray-100 space-y-3">
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">4.1 模型训练：定制专属画风（40分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">4.2 AI绘画变现渠道：接单/投稿/自媒体（25分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">4.3 版权与合规：避免侵权风险（15分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                        <div class="flex items-center justify-between p-2 hover:bg-gray-50 rounded">
                            <div class="flex items-center gap-3">
                                <span class="text-gray-300">○</span>
                                <span class="text-gray-700">4.4 行业趋势与技能迭代（20分钟）</span>
                            </div>
                            <span class="text-xs text-blue-500">未学习</span>
                        </div>
                    </div>
                </div>
            </div>

            <!-- 标签页内容：授课老师 -->
            <div v-show="activeTab === 'teacher'" class="p-6" role="tabpanel">
                <div class="flex flex-col md:flex-row gap-6">
                    <!-- 老师头像与基础信息（在线占位图） -->
                    <div class="md:w-1/4">
                        <div class="relative mb-4">
                            <img src="https://picsum.photos/160/160?random=2" alt="李老师"
                                class="w-40 h-40 rounded-full object-cover border-4 border-white shadow-md mx-auto">
                            <span
                                class="absolute -bottom-2 -right-2 bg-yellow-400 text-white text-xs px-2 py-1 rounded-full">
                                金牌讲师
                            </span>
                        </div>
                        <h3 class="text-xl font-bold text-center text-gray-800 mb-1">李老师</h3>
                        <p class="text-center text-gray-500 mb-4">AI绘画资深讲师 · 8年设计经验</p>
                        <div class="bg-gray-50 rounded-lg p-4 text-sm">
                            <div class="flex justify-between mb-2">
                                <span class="text-gray-600">授课年限</span>
                                <span class="text-gray-800">5年</span>
                            </div>
                            <div class="flex justify-between mb-2">
                                <span class="text-gray-600">课程数</span>
                                <span class="text-gray-800">12门</span>
                            </div>
                            <div class="flex justify-between mb-2">
                                <span class="text-gray-600">学员数</span>
                                <span class="text-gray-800">10000+</span>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-gray-600">好评率</span>
                                <span class="text-gray-800">98.7%</span>
                            </div>
                        </div>
                    </div>

                    <!-- 老师详细介绍 -->
                    <div class="md:w-3/4">
                        <h4 class="text-lg font-medium text-gray-800 mb-3">老师简介</h4>
                        <p class="text-gray-600 mb-4 leading-relaxed">
                            李明轩老师曾任职于一线互联网公司UED部门，专注AI绘画与视觉设计领域8年，精通MidJourney、Stable
                            Diffusion、DALL·E等主流AI绘画工具的底层逻辑与实战技巧。
                            擅长将商业设计需求与AI绘画结合，累计培训学员超10000人，学员遍布电商、新媒体、游戏、广告等多个领域，帮助大量零基础学员实现AI绘画技能变现。
                        </p>
                        <h4 class="text-lg font-medium text-gray-800 mb-3">主讲课程</h4>
                        <div class="grid grid-cols-1 sm:grid-cols-2 gap-3 mb-4">
                            <div class="border border-gray-100 rounded-lg p-3 hover:shadow-sm transition-shadow">
                                <span class="text-blue-500 font-medium">《AI绘画实战进阶课程》</span>
                                <p class="text-xs text-gray-500 mt-1">当前课程 · 120人学习</p>
                            </div>
                            <div class="border border-gray-100 rounded-lg p-3 hover:shadow-sm transition-shadow">
                                <span class="text-gray-700 font-medium">《Stable Diffusion全攻略》</span>
                                <p class="text-xs text-gray-500 mt-1">已完结 · 3500人学习</p>
                            </div>
                            <div class="border border-gray-100 rounded-lg p-3 hover:shadow-sm transition-shadow">
                                <span class="text-gray-700 font-medium">《AI绘画商业变现实战》</span>
                                <p class="text-xs text-gray-500 mt-1">已完结 · 2800人学习</p>
                            </div>
                            <div class="border border-gray-100 rounded-lg p-3 hover:shadow-sm transition-shadow">
                                <span class="text-gray-700 font-medium">《MidJourney零基础到精通》</span>
                                <p class="text-xs text-gray-500 mt-1">已完结 · 4200人学习</p>
                            </div>
                        </div>
                        <h4 class="text-lg font-medium text-gray-800 mb-3">学员评价</h4>
                        <div class="bg-gray-50 rounded-lg p-4">
                            <div class="flex items-center gap-2 mb-2">
                                <span class="text-yellow-400">★★★★★</span>
                                <span class="text-gray-700 font-medium">4.9/5.0</span>
                                <span class="text-gray-500 text-sm">（基于1200+条评价）</span>
                            </div>
                            <div class="text-gray-600 text-sm italic">
                                “李老师的课实战性极强，从工具操作到商业落地全覆盖，跟着学完已经接了3单AI绘画的单子，太值了！” —— 学员·小张
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- 标签页内容：学习讨论 -->
            <div v-show="activeTab === 'discuss'" class="p-6" role="tabpanel">
                <!-- 发布讨论输入框 -->
                <div class="border border-gray-200 rounded-lg p-4 mb-6">
                    <textarea placeholder="分享你的学习心得、提问或建议..."
                        class="w-full border border-gray-100 rounded-lg p-3 focus:outline-none focus:ring-1 focus:ring-blue-500 resize-none h-24 mb-3"
                        v-model="discussContent" :disabled="isPublishing"></textarea>
                    <div class="flex justify-end">
                        <button class="bg-blue-500 text-white py-2 px-6 rounded hover:bg-blue-600 transition-colors"
                            @click="publishDiscuss" :disabled="!discussContent.trim() || isPublishing">
                            {{ isPublishing ? '发布中...' : '发布讨论' }}
                        </button>
                    </div>
                </div>

                <!-- 讨论列表 -->
                <div class="space-y-6">
                    <!-- 老师置顶讨论 -->
                    <div class="border border-gray-100 rounded-lg p-4">
                        <div class="flex justify-between items-start mb-3">
                            <div class="flex items-center gap-3">
                                <img src="https://picsum.photos/40/40?random=2" alt="李老师"
                                    class="w-10 h-10 rounded-full object-cover">
                                <div>
                                    <h5 class="font-medium text-gray-800">李老师</h5>
                                    <div class="flex items-center gap-2">
                                        <span class="text-xs bg-blue-100 text-blue-600 px-2 py-0.5 rounded">讲师</span>
                                        <span
                                            class="text-xs bg-yellow-100 text-yellow-600 px-2 py-0.5 rounded">置顶</span>
                                        <span class="text-xs text-gray-500">2025-10-02</span>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <p class="text-gray-700 mb-3">
                            各位同学，第1章的作业是生成3张不同风格的AI绘画作品（二次元/写实/国风），提交到课程作业区即可获得点评～有任何问题随时在评论区提问，我会每天18点统一回复。
                        </p>
                        <div class="flex items-center justify-between text-sm">
                            <div class="flex gap-4">
                                <button class="flex items-center gap-1 text-gray-500 hover:text-blue-500">
                                    <span>👍</span>
                                    <span>128</span>
                                </button>
                                <button class="flex items-center gap-1 text-gray-500 hover:text-blue-500">
                                    <span>💬</span>
                                    <span>36</span>
                                </button>
                            </div>
                        </div>
                    </div>

                    <!-- 学员发布的讨论（包括新发布的） -->
                    <div class="border border-gray-100 rounded-lg p-4" v-for="(item, index) in userDiscussList"
                        :key="item.id">
                        <div class="flex justify-between items-start mb-3">
                            <div class="flex items-center gap-3">
                                <img :src="item.avatar" alt="当前学员" class="w-10 h-10 rounded-full object-cover">
                                <div>
                                    <h5 class="font-medium text-gray-800">{{ item.nickname }}</h5>
                                    <span class="text-xs text-gray-500">{{ item.time }}</span>
                                </div>
                            </div>
                        </div>
                        <p class="text-gray-700 mb-3">
                            {{ item.content }}
                        </p>
                        <div class="flex items-center justify-between text-sm">
                            <div class="flex gap-4">
                                <button class="flex items-center gap-1 text-gray-500 hover:text-blue-500">
                                    <span>👍</span>
                                    <span>{{ item.likeCount }}</span>
                                </button>
                                <button class="flex items-center gap-1 text-gray-500 hover:text-blue-500">
                                    <span>💬</span>
                                    <span>{{ item.commentCount }}</span>
                                </button>
                            </div>
                        </div>
                    </div>

                    <!-- 加载更多 -->
                    <div class="text-center py-4" v-if="userDiscussList.length < 3">
                        <button
                            class="border border-gray-200 py-2 px-6 rounded hover:bg-gray-50 transition-colors text-gray-700"
                            @click="loadMoreDiscuss">
                            加载更多讨论
                        </button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
const router = useRouter()

// 激活的标签页
const activeTab = ref('intro')

// 章节展开/收起状态
const chapterStatus = ref({
    1: true, // 默认展开第1章
    2: false,
    3: false,
    4: false
})

// 切换章节展开状态
const toggleChapter = (chapterId) => {
    chapterStatus.value[chapterId] = !chapterStatus.value[chapterId]
}

// 讨论相关状态
const discussContent = ref('')
const isPublishing = ref(false)
// 学员讨论列表（从本地存储读取，模拟持久化）
const userDiscussList = ref([
    // 初始示例讨论（小张的提问）
    {
        id: 1,
        nickname: '小张',
        avatar: 'https://picsum.photos/40/40?random=3',
        time: '2025-10-03',
        content: '老师，Stable Diffusion生成的图片总是有模糊的边缘，有没有办法优化？试过调整采样步数，但效果不明显😥',
        likeCount: 24,
        commentCount: 8,
        reply: {
            nickname: '李老师',
            avatar: 'https://picsum.photos/32/32?random=2',
            time: '2025-10-03 18:10',
            content: '小张你好～模糊边缘问题可以试试这两个方法：1. 增加CFG Scale参数（建议调到8-12）；2. 使用高清修复插件（Hires.fix），采样器换成DPM++ 2M Karras。如果还是不行，把你的提示词发出来，我帮你看看～'
        }
    },
    // 小王的分享
    {
        id: 2,
        nickname: '小王',
        avatar: 'https://picsum.photos/40/40?random=4',
        time: '2025-10-04',
        content: '分享一下我用MidJourney做的电商海报，跟着老师的教程调了提示词，效果比之前好太多了！🤩',
        likeCount: 45,
        commentCount: 12,
        image: 'https://picsum.photos/800/400?random=5'
    }
])

// 页面加载时读取本地存储的讨论
onMounted(() => {
    const savedDiscuss = localStorage.getItem('courseDiscuss')
    if (savedDiscuss) {
        userDiscussList.value = JSON.parse(savedDiscuss)
    }
})

// 发布讨论
const publishDiscuss = () => {
    isPublishing.value = true
    // 模拟接口请求延迟
    setTimeout(() => {
        const newDiscuss = {
            id: Date.now(),
            nickname: '棣棣道道',
            avatar: new URL('@/assets/images/touxiang.png', import.meta.url).href, // Vite专用写法
            time: new Date().toLocaleDateString('zh-CN', { year: 'numeric', month: '2-digit', day: '2-digit' }),
            content: discussContent.value.trim(),
            likeCount: 0,
            commentCount: 0
        }
        // 添加到讨论列表顶部
        userDiscussList.value.unshift(newDiscuss)
        // 持久化到本地存储
        localStorage.setItem('courseDiscuss', JSON.stringify(userDiscussList.value))
        // 清空输入框
        discussContent.value = ''
        isPublishing.value = false
    }, 800)
}

// 加载更多讨论（模拟）
const loadMoreDiscuss = () => {
    // 模拟加载更多
    const moreDiscuss = {
        id: Date.now() + 1,
        nickname: '小李',
        avatar: 'https://picsum.photos/40/40?random=8',
        time: '2025-10-05',
        content: '请问MidJourney的V6版本相比V5有哪些提升？',
        likeCount: 15,
        commentCount: 3
    }
    userDiscussList.value.push(moreDiscuss)
    // 同步到本地存储
    localStorage.setItem('courseDiscuss', JSON.stringify(userDiscussList.value))
}
</script>

<style scoped>
.course-detail-page {
    min-height: calc(100vh - 120px);
}

/* 标签页按钮样式优化 */
button[role="tab"] {
    cursor: pointer;
    transition: all 0.2s ease;
}

/* 大纲章节hover效果 */
div[class*="hover:bg-gray-50"] {
    transition: background-color 0.2s ease;
}

/* 讨论中的图片样式 */
.discuss-image {
    max-width: 100%;
    border-radius: 4px;
    margin: 8px 0;
}

/* 讨论回复样式 */
.discuss-reply {
    margin-top: 12px;
    padding-left: 24px;
    border-left: 2px solid #e5e7eb;
}
</style>