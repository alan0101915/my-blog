<template>
  <div class="skill-page">
    <!-- 雪花特效Canvas层（与主页一致） -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <div class="snow-trail-container" id="snow-trail-container"></div>
    <div ref="boneElement" class="snow-cursor"></div>

    <!-- 顶部导航栏（复用主页样式，保持一致性） -->
    <nav class="nav-bar">
      <div class="nav-container">
        <div class="nav-left">个人简历</div>
        <div class="nav-right">
          <a href="#" class="nav-item" @click.prevent="toHomePage">主页</a>
          <a href="#" class="nav-item">项目</a>
          <a href="#" class="nav-item">经验</a>
          <a href="#" class="nav-item">联系</a>
          <a href="#" class="nav-item" @click.prevent="toBlogList">博客</a>
          <a href="#" class="nav-item active">技能</a>
          <a href="#" class="nav-item">其他</a>
          <span class="theme-toggle">●</span>
        </div>
      </div>
    </nav>

    <!-- 主内容区域 -->
    <main class="main-content">
      <div class="bg-container">
        <!-- 背景遮罩（与主页风格统一） -->
        <div class="bg-overlay"></div>

        <!-- 页面标题 -->
        <div class="page-header">
          <h1 class="page-title">我的技术栈</h1>
          <p class="page-desc">持续学习 · 不断深耕 · 技术驱动</p>
          <div class="header-divider"></div>
        </div>

        <!-- 技能分类容器 -->
        <div class="skill-category-container">
          <!-- 前端技能卡片 -->
          <div class="skill-card front-end-card">
            <div class="skill-card-header">
              <div class="card-icon front-end-icon">🔮</div>
              <h2 class="card-title">前端技术</h2>
            </div>
            <div class="skill-list">
              <div class="skill-item" v-for="(skill, index) in frontEndSkills" :key="index">
                <div class="skill-info">
                  <span class="skill-name">{{ skill.name }}</span>
                  <span class="skill-level">{{ skill.level }}</span>
                </div>
                <div class="progress-bar-container">
                  <div class="progress-bar" :style="{ width: skill.progress, backgroundColor: skill.color }"></div>
                </div>
              </div>
            </div>
          </div>

          <!-- 后端技能卡片 -->
          <div class="skill-card back-end-card">
            <div class="skill-card-header">
              <div class="card-icon back-end-icon">⚙️</div>
              <h2 class="card-title">后端技术</h2>
            </div>
            <div class="skill-list">
              <div class="skill-item" v-for="(skill, index) in backEndSkills" :key="index">
                <div class="skill-info">
                  <span class="skill-name">{{ skill.name }}</span>
                  <span class="skill-level">{{ skill.level }}</span>
                </div>
                <div class="progress-bar-container">
                  <div class="progress-bar" :style="{ width: skill.progress, backgroundColor: skill.color }"></div>
                </div>
              </div>
            </div>
          </div>

          <!-- 数据库技能卡片 -->
          <div class="skill-card db-card">
            <div class="skill-card-header">
              <div class="card-icon db-icon">🗄️</div>
              <h2 class="card-title">数据库技术</h2>
            </div>
            <div class="skill-list">
              <div class="skill-item" v-for="(skill, index) in dbSkills" :key="index">
                <div class="skill-info">
                  <span class="skill-name">{{ skill.name }}</span>
                  <span class="skill-level">{{ skill.level }}</span>
                </div>
                <div class="progress-bar-container">
                  <div class="progress-bar" :style="{ width: skill.progress, backgroundColor: skill.color }"></div>
                </div>
              </div>
            </div>
          </div>

          <!-- 其他技能卡片 -->
          <div class="skill-card other-card">
            <div class="skill-card-header">
              <div class="card-icon other-icon">🔧</div>
              <h2 class="card-title">其他技能</h2>
            </div>
            <div class="skill-list">
              <div class="skill-item" v-for="(skill, index) in otherSkills" :key="index">
                <div class="skill-info">
                  <span class="skill-name">{{ skill.name }}</span>
                  <span class="skill-level">{{ skill.level }}</span>
                </div>
                <div class="progress-bar-container">
                  <div class="progress-bar" :style="{ width: skill.progress, backgroundColor: skill.color }"></div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 技能总结区域 -->
        <div class="skill-summary">
          <h2 class="summary-title">技能概述</h2>
          <p class="summary-content">
            作为26届软件工程专业学生，我构建了以<strong>Java后端</strong>为核心、<strong>Vue前端</strong>为辅助的全栈技术体系，
            熟悉主流开发框架与数据库技术，具备独立完成中小型项目的开发能力。注重代码规范与性能优化，
            持续关注技术前沿动态，不断提升自身技术广度与深度。
          </p>
        </div>
      </div>
    </main>

    <!-- 底部区域（复用主页样式） -->
    <footer class="blog-footer">
      <div class="footer-info">
        <p class="update-time">最后更新：2026-01-14</p>
        <div class="social-links">
          <a href="https://github.com/你的用户名" target="_blank" class="social-link github">
            GitHub：@gaoyuxuan
          </a>
          <a href="https://gitee.com/你的用户名" target="_blank" class="social-link gitee">
            Gitee：@gaoyuxuan
          </a>
        </div>
      </div>
      <p class="copyright">© 2026 高宇轩的技术博客 | 保留所有权利</p>
    </footer>

    <!-- 回到顶部按钮 -->
    <button id="backToTop" class="back-to-top">
      ↑ 回到顶部
    </button>
  </div>
</template>

<script>
import { useRouter } from 'vue-router'
import { ref, onMounted, onUnmounted } from 'vue'
// 注意：如果你的SnowEffect工具类路径不同，请自行调整
import { SnowEffect } from '@/utils'

export default {
  name: 'SkillPage',
  setup() {
    // 路由跳转逻辑
    const router = useRouter()
    const toHomePage = () => {
      router.push({ name: 'HomePage' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转主页失败:', err)
        }
      })
    }

    const toBlogList = () => {
      router.push({ name: 'BlogList' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转博客失败:', err)
        }
      })
    }

    // 雪花鼠标逻辑（与主页一致）
    const boneElement = ref(null)
    let mouseX = 0, mouseY = 0, boneX = 0, boneY = 0, animationId = null
    const config = { followSpeed: 0.5, rotateAmplitude: 10 }

    // 雪花特效实例
    const snowCanvas = ref(null)
    let snowEffectInstance = null

    // 技能数据定义
    const frontEndSkills = [
      { name: 'HTML5/CSS3', level: '熟练', progress: '85%', color: '#ff6b8b' },
      { name: 'JavaScript/ES6+', level: '熟练', progress: '80%', color: '#ffd700' },
      { name: 'Vue3 + Pinia', level: '精通', progress: '90%', color: '#42b983' },
      { name: 'React（基础）', level: '了解', progress: '40%', color: '#61dafb' },
      { name: 'Element Plus', level: '熟练', progress: '88%', color: '#1989fa' },
      { name: 'Vite', level: '熟练', progress: '82%', color: '#646cff' }
    ]

    const backEndSkills = [
      { name: 'Java SE/EE', level: '精通', progress: '92%', color: '#f89820' },
      { name: 'Spring Boot', level: '精通', progress: '88%', color: '#6db33f' },
      { name: 'Spring Cloud（基础）', level: '了解', progress: '50%', color: '#3e82fc' },
      { name: 'MyBatis/MyBatis-Plus', level: '熟练', progress: '85%', color: '#149414' },
      { name: 'Maven/Gradle', level: '熟练', progress: '80%', color: '#c71a36' },
      { name: 'RESTful API 设计', level: '熟练', progress: '83%', color: '#9c27b0' }
    ]

    const dbSkills = [
      { name: 'MySQL', level: '熟练', progress: '88%', color: '#00758f' },
      { name: 'Redis（基础）', level: '了解', progress: '55%', color: '#dc382d' },
      { name: 'MongoDB（入门）', level: '入门', progress: '30%', color: '#4db33d' },
      { name: 'SQL优化', level: '了解', progress: '60%', color: '#f79646' }
    ]

    const otherSkills = [
      { name: 'Git/GitHub', level: '熟练', progress: '85%', color: '#f05032' },
      { name: 'Linux 基础', level: '了解', progress: '65%', color: '#333333' },
      { name: 'Docker（入门）', level: '入门', progress: '40%', color: '#2496ed' },
      { name: '接口测试（Postman）', level: '熟练', progress: '75%', color: '#ff6c37' },
      { name: '算法与数据结构', level: '了解', progress: '60%', color: '#8e44ad' }
    ]

    // 雪花鼠标更新逻辑
    const updateBoneCursor = () => {
      if (!boneElement.value) return
      boneX += (mouseX - boneX) * config.followSpeed
      boneY += (mouseY - boneY) * config.followSpeed
      const rotate = Math.sin(Date.now() * 0.002) * config.rotateAmplitude
      boneElement.value.style.transform = `translate(${boneX}px, ${boneY}px) rotate(${rotate}deg) translateZ(0)`
      animationId = requestAnimationFrame(updateBoneCursor)
    }

    // 鼠标移动监听
    const handleMouseMove = (e) => {
      mouseX = e.clientX
      mouseY = e.clientY
    }

    // 挂载生命周期
    onMounted(() => {
      // 初始化雪花特效
      if (snowCanvas.value) {
        snowEffectInstance = new SnowEffect(snowCanvas.value)
        snowEffectInstance.init()
      }

      // 初始化雪花鼠标
      if (boneElement.value) {
        mouseX = window.innerWidth / 2
        mouseY = window.innerHeight / 2
        boneX = mouseX
        boneY = mouseY
        updateBoneCursor()
      }

      // 监听鼠标移动
      window.addEventListener('mousemove', handleMouseMove, { passive: true })

      // 回到顶部按钮逻辑
      const backToTopBtn = document.getElementById('backToTop')
      backToTopBtn.addEventListener('click', () => {
        window.scrollTo({ top: 0, behavior: 'smooth' })
      })
    })

    // 卸载生命周期
    onUnmounted(() => {
      if (snowEffectInstance && snowEffectInstance.destroy) {
        snowEffectInstance.destroy()
      }

      // 清除动画帧
      if (animationId) cancelAnimationFrame(animationId)

      // 移除事件监听
      window.removeEventListener('mousemove', handleMouseMove)
    })

    return {
      snowCanvas,
      boneElement,
      toHomePage,
      toBlogList,
      frontEndSkills,
      backEndSkills,
      dbSkills,
      otherSkills
    }
  }
}
</script>

<style scoped>
/* 全局样式重置（与主页一致） */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
  cursor: none !important;
}

/* 页面容器 */
.skill-page {
  width: 100vw;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative;
  overflow-x: hidden;
  overflow-y: auto;
  padding-bottom: 0;
}

/* 雪花鼠标样式（复用主页） */
.snow-cursor {
  position: fixed;
  top: 0;
  left: 0;
  font-size: 24px;
  pointer-events: none;
  z-index: 999999;
  transform: translateZ(0);
  backface-visibility: hidden;
  will-change: transform;
  user-select: none;
  background: linear-gradient(135deg, #ffffff 0%, #b3e5fc 50%, #ffffff 100%);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  filter: drop-shadow(0 0 6px rgba(179, 229, 252, 0.9)) drop-shadow(0 0 12px rgba(100, 181, 246, 0.7));
  transition: none !important;
}
.snow-cursor::after {
  content: "❄️";
  display: block;
  width: 100%;
  height: 100%;
}

/* 雪花Canvas样式（复用主页） */
.snow-canvas {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 0;
  mix-blend-mode: screen;
}

/* 导航栏样式（完全复用主页） */
.nav-bar {
  width: 100%;
  height: 60px;
  background-color: rgba(10, 25, 41, 0.8);
  position: fixed;
  top: 0;
  left: 0;
  z-index: 100;
  backdrop-filter: blur(5px);
}
.nav-container {
  width: 100%;
  height: 100%;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}
.nav-left {
  font-size: 18px;
  font-weight: bold;
  color: #fff;
}
.nav-right {
  display: flex;
  align-items: center;
  gap: 25px;
}
.nav-item {
  color: #ccc;
  text-decoration: none;
  font-size: 16px;
  transition: color 0.3s;
}
.nav-item.active {
  color: #ff6b8b;
  font-weight: bold;
  position: relative;
}
.nav-item.active::after {
  content: "";
  position: absolute;
  bottom: -5px;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: #ff6b8b;
  border-radius: 1px;
}
.nav-item:hover {
  color: #ff6b8b;
}
.theme-toggle {
  font-size: 12px;
  color: #ffd700;
}

/* 主内容区域 */
.main-content {
  padding-top: 80px;
  min-height: calc(100vh - 60px);
}

/* 背景容器（复用主页） */
.bg-container {
  width: 100%;
  min-height: calc(100vh - 60px);
  background: url("https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/e63f77885b724c568f8e92706557acef.png~tplv-a9rns2rl98-24:720:720.png") no-repeat center center;
  background-size: cover;
  position: relative;
  padding: 30px 50px;
  z-index: 1;
}

/* 背景遮罩（复用主页） */
.bg-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(10, 25, 41, 0.6);
  z-index: 1;
}

/* 页面标题区域 */
.page-header {
  text-align: center;
  margin-bottom: 50px;
  position: relative;
  z-index: 2;
}
.page-title {
  font-size: 48px;
  color: #fff;
  margin-bottom: 15px;
  background: linear-gradient(90deg, #ff6b8b, #b3e5fc);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  text-shadow: 0 0 15px rgba(255, 107, 139, 0.3);
}
.page-desc {
  font-size: 18px;
  color: #ccc;
  letter-spacing: 2px;
}
.header-divider {
  width: 120px;
  height: 3px;
  background: linear-gradient(90deg, #ff6b8b, #42b983);
  margin: 20px auto 0;
  border-radius: 3px;
}

/* 技能分类容器 */
.skill-category-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 30px;
  margin-bottom: 60px;
  position: relative;
  z-index: 2;
}

/* 技能卡片通用样式 */
.skill-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 12px;
  padding: 30px;
  transition: all 0.4s ease;
  border: 1px solid rgba(255, 107, 139, 0.1);
  position: relative;
  overflow: hidden;
}
.skill-card::before {
  content: "";
  position: absolute;
  top: 0;
  left: -100%;
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(255, 107, 139, 0.1), transparent);
  transition: left 0.8s ease;
}
.skill-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 15px 30px rgba(255, 107, 139, 0.2);
  border-color: rgba(255, 107, 139, 0.3);
}
.skill-card:hover::before {
  left: 100%;
}

/* 技能卡片头部 */
.skill-card-header {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 25px;
  padding-bottom: 15px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}
.card-icon {
  font-size: 32px;
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: rgba(255, 255, 255, 0.1);
}
.front-end-icon {
  color: #42b983;
  box-shadow: 0 0 15px rgba(66, 185, 131, 0.3);
}
.back-end-icon {
  color: #f89820;
  box-shadow: 0 0 15px rgba(248, 152, 32, 0.3);
}
.db-icon {
  color: #00758f;
  box-shadow: 0 0 15px rgba(0, 117, 143, 0.3);
}
.other-icon {
  color: #ff6b8b;
  box-shadow: 0 0 15px rgba(255, 107, 139, 0.3);
}
.card-title {
  font-size: 24px;
  font-weight: bold;
  color: #fff;
}

/* 技能列表 */
.skill-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}
.skill-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.skill-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.skill-name {
  font-size: 16px;
  color: #fff;
  font-weight: 500;
}
.skill-level {
  font-size: 14px;
  color: #ccc;
  background-color: rgba(255, 255, 255, 0.1);
  padding: 2px 10px;
  border-radius: 10px;
}

/* 进度条容器 */
.progress-bar-container {
  width: 100%;
  height: 8px;
  background-color: rgba(255, 255, 255, 0.1);
  border-radius: 4px;
  overflow: hidden;
}
.progress-bar {
  height: 100%;
  border-radius: 4px;
  transition: width 1s ease-in-out;
  position: relative;
}
.progress-bar::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, rgba(255, 255, 255, 0.2), transparent);
}

/* 技能总结区域 */
.skill-summary {
  max-width: 1000px;
  margin: 0 auto;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 12px;
  padding: 30px;
  position: relative;
  z-index: 2;
  border: 1px solid rgba(255, 107, 139, 0.1);
}
.summary-title {
  font-size: 24px;
  color: #ff6b8b;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid rgba(255, 107, 139, 0.2);
}
.summary-content {
  font-size: 16px;
  line-height: 1.8;
  color: #eee;
}
.summary-content strong {
  color: #ffd700;
}

/* 底部区域（完全复用主页） */
.blog-footer {
  width: 100%;
  padding: 30px 20px;
  background-color: rgba(17, 40, 65, 0.9);
  color: #eee;
  border-top: 1px solid rgba(255, 107, 139, 0.3);
  margin-top: 50px;
  position: relative;
  z-index: 2;
  margin-bottom: 0 !important;
  padding-bottom: 30px;
}
.footer-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  flex-wrap: wrap;
  gap: 20px;
}
.update-time {
  font-size: 14px;
  color: #f8c687;
  margin: 0;
}
.social-links {
  display: flex;
  gap: 30px;
}
.social-link {
  color: #ff6b8b;
  text-decoration: none;
  font-size: 14px;
  transition: all 0.3s ease;
}
.social-link:hover {
  color: #f8c687;
  transform: translateX(5px);
}
.copyright {
  font-size: 12px;
  color: #ccc;
  text-align: center;
  margin: 0;
  padding-top: 10px;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
}

/* 回到顶部按钮（复用主页） */
.back-to-top {
  position: fixed;
  right: 30px;
  bottom: 30px;
  padding: 12px 20px;
  z-index: 9999;
  opacity: 1;
  visibility: visible;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 8px;
  cursor: none !important;
  font-size: 14px;
  font-weight: 500;
  box-shadow: 0 4px 12px rgba(255, 107, 139, 0.4);
  transition: all 0.2s ease;
  user-select: none;
}
.back-to-top:hover {
  background-color: #ff4757;
  transform: translateY(-2px);
  box-shadow: 0 6px 16px rgba(255, 107, 139, 0.6);
}

/* 响应式适配 */
@media (max-width: 992px) {
  .bg-container {
    padding: 20px;
  }
  .skill-category-container {
    grid-template-columns: 1fr;
    gap: 20px;
  }
  .page-title {
    font-size: 36px;
  }
  .page-desc {
    font-size: 16px;
  }
  .skill-card {
    padding: 20px;
  }
  .card-title {
    font-size: 20px;
  }
  .skill-summary {
    padding: 20px;
  }
  .summary-content {
    font-size: 14px;
  }
  .nav-right {
    gap: 15px;
  }
  .nav-item {
    font-size: 14px;
  }
}

@media (max-width: 576px) {
  .page-title {
    font-size: 28px;
  }
  .skill-card {
    padding: 15px;
  }
  .skill-name {
    font-size: 14px;
  }
  .skill-level {
    font-size: 12px;
    padding: 1px 8px;
  }
  .back-to-top {
    right: 20px;
    bottom: 20px;
    padding: 10px 16px;
    font-size: 12px;
  }
}
</style>