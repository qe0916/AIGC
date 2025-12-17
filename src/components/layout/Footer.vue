<!-- src/components/layout/Footer.vue -->
<template>
  <footer class="footer">
    <div class="footer-container">
      <!-- 主要区域 -->
      <div class="footer-main">
        <!-- 品牌信息 -->
        <div class="brand-section">
          <div class="footer-logo" @click="handleLogoClick">
            <div class="footer-logo-icon">
              <i class="fas fa-robot"></i>
            </div>
            <div class="footer-logo-text">
              <h3 class="footer-logo-title">仿真课程平台</h3>
              <p class="footer-logo-subtitle">Simulation Course Platform</p>
            </div>
          </div>
          <p class="footer-description">
            专注于提供高质量的工业仿真课程与实训资源，通过虚拟仿真技术助力智能制造人才培养，为行业输送专业人才。
          </p>
          <div class="contact-info">
            <div class="contact-item">
              <i class="fas fa-phone-alt"></i>
              <span>400-123-4567</span>
            </div>
            <div class="contact-item">
              <i class="fas fa-envelope"></i>
              <span>support@simulation.edu</span>
            </div>
            <div class="contact-item">
              <i class="fas fa-map-marker-alt"></i>
              <span>北京市海淀区中关村科技园</span>
            </div>
          </div>
        </div>
        
        <!-- 快速链接 -->
        <div class="links-section">
          <div class="links-column">
            <h4 class="links-title">平台导航</h4>
            <ul class="links-list">
              <li v-for="link in platformLinks" :key="link.id">
                <a :href="link.href" @click.prevent="handleLinkClick(link)">
                  {{ link.label }}
                </a>
              </li>
            </ul>
          </div>
          <div class="links-column">
            <h4 class="links-title">课程分类</h4>
            <ul class="links-list">
              <li v-for="link in courseLinks" :key="link.id">
                <a :href="link.href" @click.prevent="handleLinkClick(link)">
                  {{ link.label }}
                </a>
              </li>
            </ul>
          </div>
          <div class="links-column">
            <h4 class="links-title">支持服务</h4>
            <ul class="links-list">
              <li v-for="link in supportLinks" :key="link.id">
                <a :href="link.href" @click.prevent="handleLinkClick(link)">
                  {{ link.label }}
                </a>
              </li>
            </ul>
          </div>
        </div>
        
        <!-- 二维码和订阅 -->
        <div class="subscribe-section">
          <div class="qrcode-container">
            <div class="qrcode">
              <div class="qrcode-placeholder">
                <i class="fas fa-qrcode"></i>
                <span>微信公众号</span>
              </div>
            </div>
            <div class="qrcode">
              <div class="qrcode-placeholder">
                <i class="fas fa-mobile-alt"></i>
                <span>移动端APP</span>
              </div>
            </div>
          </div>
          
          <div class="subscribe-container">
            <h4 class="subscribe-title">订阅资讯</h4>
            <p class="subscribe-description">获取最新课程更新和行业动态</p>
            <div class="subscribe-input">
              <input 
                type="email" 
                placeholder="请输入您的邮箱"
                v-model="email"
                @keyup.enter="handleSubscribe"
              />
              <button class="subscribe-btn" @click="handleSubscribe">
                <i class="fas fa-paper-plane"></i>
              </button>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 社交媒体 -->
      <div class="social-section">
        <div class="social-links">
          <a 
            v-for="social in socialLinks" 
            :key="social.id"
            :href="social.href"
            :class="['social-link', `social-${social.id}`]"
            @click.prevent="handleSocialClick(social)"
            :title="social.title"
          >
            <i :class="social.icon"></i>
          </a>
        </div>
        <div class="social-text">
          关注我们，获取最新资讯
        </div>
      </div>
      
      <!-- 版权信息 -->
      <div class="copyright-section">
        <div class="copyright-text">
          <p>© 2024 仿真课程平台 版权所有</p>
          <p>京ICP备12345678号-1 · 京公网安备11010802012345号</p>
        </div>
        <div class="legal-links">
          <a 
            v-for="link in legalLinks" 
            :key="link.id"
            :href="link.href"
            @click.prevent="handleLegalLinkClick(link)"
          >
            {{ link.label }}
          </a>
        </div>
      </div>
    </div>
  </footer>
</template>

<script setup>
import { ref } from 'vue'

// 响应式数据
const email = ref('')

// 链接数据
const platformLinks = ref([
  { id: 1, label: '首页', href: '#' },
  { id: 2, label: '课程中心', href: '#' },
  { id: 3, label: '仿真实训', href: '#' },
  { id: 4, label: '我的学习', href: '#' },
  { id: 5, label: '教学管理', href: '#' },
  { id: 6, label: '资源库', href: '#' }
])

const courseLinks = ref([
  { id: 1, label: '工业机器人', href: '#' },
  { id: 2, label: '智能制造', href: '#' },
  { id: 3, label: '自动化控制', href: '#' },
  { id: 4, label: '数字孪生', href: '#' },
  { id: 5, label: '虚拟仿真', href: '#' },
  { id: 6, label: 'PLC编程', href: '#' }
])

const supportLinks = ref([
  { id: 1, label: '帮助中心', href: '#' },
  { id: 2, label: '常见问题', href: '#' },
  { id: 3, label: '技术支持', href: '#' },
  { id: 4, label: '使用指南', href: '#' },
  { id: 5, label: '在线客服', href: '#' },
  { id: 6, label: '意见反馈', href: '#' }
])

const socialLinks = ref([
  { id: 'wechat', icon: 'fab fa-weixin', href: '#', title: '微信公众号' },
  { id: 'weibo', icon: 'fab fa-weibo', href: '#', title: '新浪微博' },
  { id: 'qq', icon: 'fab fa-qq', href: '#', title: 'QQ客服' },
  { id: 'zhihu', icon: 'fab fa-zhihu', href: '#', title: '知乎专栏' },
  { id: 'bilibili', icon: 'fab fa-bilibili', href: '#', title: 'B站视频' },
  { id: 'github', icon: 'fab fa-github', href: '#', title: 'GitHub开源' }
])

const legalLinks = ref([
  { id: 1, label: '用户协议', href: '#' },
  { id: 2, label: '隐私政策', href: '#' },
  { id: 3, label: '版权声明', href: '#' },
  { id: 4, label: '免责声明', href: '#' },
  { id: 5, label: '网站地图', href: '#' }
])

// 方法
const handleLogoClick = () => {
  alert('返回首页')
}

const handleLinkClick = (link) => {
  alert(`跳转到: ${link.label}`)
}

const handleSocialClick = (social) => {
  alert(`关注${social.title}`)
}

const handleLegalLinkClick = (link) => {
  alert(`查看${link.label}`)
}

const handleSubscribe = () => {
  if (email.value && validateEmail(email.value)) {
    alert(`感谢订阅，验证邮件已发送至: ${email.value}`)
    email.value = ''
  } else {
    alert('请输入有效的邮箱地址')
  }
}

const validateEmail = (email) => {
  const re = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
  return re.test(email)
}
</script>

<style scoped>
/* Footer样式 */
.footer {
  background: linear-gradient(to bottom, #1e293b, #0f172a);
  color: #cbd5e1;
  margin-top: auto;
}

.footer-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 60px 24px 30px;
}

/* 主要区域 */
.footer-main {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: 60px;
  margin-bottom: 50px;
}

/* 品牌信息 */
.brand-section {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.footer-logo {
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
  transition: transform 0.2s;
}

.footer-logo:hover {
  transform: translateY(-2px);
}

.footer-logo-icon {
  width: 50px;
  height: 50px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 24px;
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.3);
}

.footer-logo-text {
  display: flex;
  flex-direction: column;
}

.footer-logo-title {
  font-size: 24px;
  font-weight: 700;
  color: white;
  margin: 0;
  line-height: 1.2;
}

.footer-logo-subtitle {
  font-size: 12px;
  color: #94a3b8;
  margin: 0;
  letter-spacing: 1px;
}

.footer-description {
  font-size: 14px;
  line-height: 1.7;
  color: #94a3b8;
  margin: 0;
}

.contact-info {
  display: flex;
  flex-direction: column;
  gap: 12px;
  margin-top: 10px;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 14px;
  color: #cbd5e1;
}

.contact-item i {
  color: #3b82f6;
  width: 16px;
  text-align: center;
}

/* 快速链接 */
.links-section {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
}

.links-column {
  display: flex;
  flex-direction: column;
}

.links-title {
  font-size: 16px;
  font-weight: 600;
  color: white;
  margin: 0 0 20px 0;
  position: relative;
  padding-bottom: 10px;
}

.links-title::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 30px;
  height: 3px;
  background-color: #3b82f6;
  border-radius: 3px;
}

.links-list {
  list-style: none;
  padding: 0;
  margin: 0;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.links-list li a {
  color: #94a3b8;
  font-size: 14px;
  text-decoration: none;
  transition: all 0.2s ease;
  display: inline-block;
}

.links-list li a:hover {
  color: #3b82f6;
  transform: translateX(4px);
}

/* 订阅区域 */
.subscribe-section {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.qrcode-container {
  display: flex;
  gap: 20px;
}

.qrcode {
  flex: 1;
  background: rgba(30, 41, 59, 0.5);
  border-radius: 12px;
  padding: 20px;
  border: 1px solid rgba(255, 255, 255, 0.1);
}

.qrcode-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  color: #94a3b8;
}

.qrcode-placeholder i {
  font-size: 40px;
  color: #3b82f6;
}

.qrcode-placeholder span {
  font-size: 14px;
}

.subscribe-container {
  background: rgba(30, 41, 59, 0.5);
  border-radius: 12px;
  padding: 24px;
  border: 1px solid rgba(255, 255, 255, 0.1);
}

.subscribe-title {
  font-size: 18px;
  font-weight: 600;
  color: white;
  margin: 0 0 8px 0;
}

.subscribe-description {
  font-size: 14px;
  color: #94a3b8;
  margin: 0 0 20px 0;
}

.subscribe-input {
  position: relative;
  display: flex;
}

.subscribe-input input {
  flex: 1;
  padding: 14px 16px;
  border: 1px solid rgba(255, 255, 255, 0.2);
  border-radius: 8px 0 0 8px;
  background: rgba(15, 23, 42, 0.7);
  color: white;
  font-size: 14px;
  outline: none;
  transition: all 0.2s ease;
}

.subscribe-input input:focus {
  border-color: #3b82f6;
  background: rgba(15, 23, 42, 0.9);
}

.subscribe-input input::placeholder {
  color: #64748b;
}

.subscribe-btn {
  padding: 0 20px;
  background: linear-gradient(135deg, #3b82f6, #8b5cf6);
  border: none;
  border-radius: 0 8px 8px 0;
  color: white;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.subscribe-btn:hover {
  background: linear-gradient(135deg, #2563eb, #7c3aed);
  transform: scale(1.05);
}

/* 社交媒体 */
.social-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 20px;
  padding: 30px 0;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  margin-bottom: 30px;
}

.social-links {
  display: flex;
  gap: 16px;
}

.social-link {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 18px;
  text-decoration: none;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
}

.social-link::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(255, 255, 255, 0.1);
  opacity: 0;
  transition: opacity 0.3s ease;
}

.social-link:hover::before {
  opacity: 1;
}

.social-link:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.3);
}

.social-wechat {
  background: linear-gradient(135deg, #07c160, #05a049);
}

.social-weibo {
  background: linear-gradient(135deg, #e6162d, #c41429);
}

.social-qq {
  background: linear-gradient(135deg, #12b7f5, #0a9bd9);
}

.social-zhihu {
  background: linear-gradient(135deg, #0084ff, #0066cc);
}

.social-bilibili {
  background: linear-gradient(135deg, #fb7299, #e65c85);
}

.social-github {
  background: linear-gradient(135deg, #333, #222);
}

.social-text {
  font-size: 14px;
  color: #94a3b8;
  text-align: center;
}

/* 版权信息 */
.copyright-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 16px;
}

.copyright-text {
  text-align: center;
  font-size: 13px;
  color: #64748b;
  line-height: 1.5;
}

.copyright-text p {
  margin: 4px 0;
}

.legal-links {
  display: flex;
  gap: 24px;
  flex-wrap: wrap;
  justify-content: center;
}

.legal-links a {
  color: #94a3b8;
  font-size: 13px;
  text-decoration: none;
  transition: color 0.2s ease;
}

.legal-links a:hover {
  color: #3b82f6;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .footer-container {
    padding: 50px 20px 30px;
  }
  
  .footer-main {
    gap: 40px;
  }
}

@media (max-width: 992px) {
  .footer-main {
    grid-template-columns: 1fr 1fr;
    gap: 40px;
  }
  
  .subscribe-section {
    grid-column: span 2;
    flex-direction: row;
  }
  
  .qrcode-container {
    flex: 1;
  }
  
  .subscribe-container {
    flex: 1;
  }
}

@media (max-width: 768px) {
  .footer-main {
    grid-template-columns: 1fr;
    gap: 40px;
  }
  
  .links-section {
    grid-template-columns: repeat(3, 1fr);
    gap: 20px;
  }
  
  .subscribe-section {
    grid-column: span 1;
    flex-direction: column;
  }
  
  .footer-container {
    padding: 40px 16px 24px;
  }
  
  .social-links {
    gap: 12px;
  }
  
  .social-link {
    width: 40px;
    height: 40px;
    font-size: 16px;
  }
  
  .legal-links {
    gap: 16px;
  }
}

@media (max-width: 576px) {
  .links-section {
    grid-template-columns: 1fr;
    gap: 30px;
  }
  
  .links-column:not(:first-child) {
    margin-top: 10px;
  }
  
  .qrcode-container {
    flex-direction: column;
  }
  
  .social-links {
    flex-wrap: wrap;
    justify-content: center;
  }
}
</style>