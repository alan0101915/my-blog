<template>
  <div class="home-page">
    <!-- 雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 仅新增这一行拖尾容器 -->
    <div class="snow-trail-container" id="snow-trail-container"></div>
    <!-- 雪花鼠标组件 -->
    <div ref="boneElement" class="snow-cursor"></div>

    <!-- 顶部导航栏 -->
    <nav class="nav-bar">
      <div class="nav-container">
        <div class="nav-left">个人简历</div>
        <div class="nav-right">
          <a href="#" class="nav-item active">主页</a>
          <a href="#" class="nav-item">项目</a>
          <a href="#" class="nav-item">经验</a>
          <a href="#" class="nav-item">联系</a>
          <a href="#" class="nav-item">博客</a>
          <!-- 新增：技能导航项 -->
          <a href="#" class="nav-item" @click.prevent="toSkillPage">技能</a>
          <a href="#" class="nav-item">其他</a>
          <span class="theme-toggle">●</span>
        </div>
      </div>
    </nav>

    <!-- 主内容区域 -->
    <main class="main-content">
      <div class="bg-container">
        <!-- 背景遮罩 -->
        <div class="bg-overlay"></div>

        <!-- 左侧+中间内容容器 -->
        <div class="left-middle-wrapper">
          <!-- 左侧个人信息卡片 -->
          <div class="profile-card">
            <div class="avatar-box">
              <img
                  src="../../assets/images/Avatar.jpg"
                  alt="头像"
                  class="avatar"
                  onerror="this.src='https://via.placeholder.com/100/ff6b8b/ffffff?text=头像'"
              >
              <div class="profile-name">高宇轩</div>
              <div class="profile-desc">其实，我的愿望是世界和平！</div>
              <div class="profile-icons">
                <span class="icon">🔍</span>
                <span class="icon">👍</span>
                <span class="icon">⭐</span>
              </div>
            </div>

            <div class="profile-info">
              <div class="info-item">
                <span class="label">毕业院校</span>
                <span class="value">内蒙古大学创业学院</span>
              </div>
              <div class="info-item">
                <span class="label">所在城市</span>
                <span class="value">内蒙古 呼和浩特</span>
              </div>
              <div class="info-item">
                <span class="label">年级</span>
                <span class="value">26届软件工程</span>
              </div>
              <div class="info-item">
                <span class="label">联系方式</span>
                <span class="value">3379435334@qq.com</span>
              </div>
            </div>

            <button class="contact-btn">联系我</button>

            <!-- 小狗容器 -->
            <div class="dog-container">
              <div ref="dog" class="dog">
                <img
                    src="../../assets/images/dog.png"
                    alt="小狗"
                    class="dog-img"
                    onerror="this.src='https://via.placeholder.com/80/f8c687/0a1929?text=小狗'"
                >
              </div>
              <div class="dog-status">{{ dogStatus }}</div>
            </div>
          </div>

          <!-- 主内容（中间区域） -->
          <div class="main-content-inner">
            <div class="welcome-box">
              <div class="welcome-text">
                <h1>Hello</h1>
                <h2>I'm GaoYuanxuan</h2>
              </div>
              <button class="know-more-btn">了解一下</button>
            </div>
            <div class="stats-container">
              <div class="stat-card" @click="tomyblog">
                <div class="stat-number">敬请期待</div>
                <div class="stat-desc">我的博客系统</div>
              </div>
              <div class="stat-card" @click="toSkillPage">
                <div class="stat-number">敬请期待</div>
                <div class="stat-desc">我的技能</div>
              </div>
              <div class="stat-card">
                <div class="stat-number">敬请期待</div>
                <div class="stat-desc">我的实验室</div>
              </div>
              <div class="stat-card">
                <div class="stat-number">敬请期待</div>
                <div class="stat-desc">前端技能</div>
              </div>
              <!-- 修改：后端技能卡片添加跳转 -->
              <div class="stat-card" @click="toSkillPage">
                <div class="stat-number">敬请期待</div>
                <div class="stat-desc">后端技能</div>
              </div>
            </div>
            <div class="story-section">
              <div class="section-header">我的故事 <span class="section-num">从入门到入土</span></div>
              <div class="story-card">
                <p>In the quiet embrace of dawn, the world unfolds in soft hues of pink and gold, as sunlight filters through the delicate leaves of ancient oak trees. A gentle breeze carries the sweet scent of blooming jasmine, weaving through the narrow cobblestone streets lined with cozy cottages, each adorned with vibrant flower boxes overflowing with marigolds and lavender. Birds chirp melodiously from hidden perches, their songs blending with the distant murmur of a flowing stream that meanders through the lush green meadow nearby. A lone butterfly, with wings painted in shades of orange and black, flutters lazily from one blossom to another, savoring the nectar of the early morning blooms. People begin to stir, opening their windows to greet the new day, their voices light and cheerful as they exchange warm greetings with passing neighbors. This peaceful moment, captured in the quiet beauty of the morning, feels like a precious gift, a fleeting reminder of the simple joys that make life truly meaningful.</p>
              </div>
            </div>
          </div>
        </div>

        <!-- 右侧侧边栏（强制贴最右） -->
        <div class="blog-sidebar">
          <!-- 新增：右侧大卡片容器（和左侧样式一致） -->
          <div class="right-profile-card">
            <!-- 1. 博客数据（调整到上方） -->
            <div class="sidebar-module">
              <h3 class="module-title">博客数据</h3>
              <div class="visitor-stats">
                <div class="stats-item">
                  <span class="stats-label">总访客量：</span>
                  <span class="stats-value">12580</span>
                </div>
                <div class="stats-item">
                  <span class="stats-label">今日访客：</span>
                  <span class="stats-value">89</span>
                </div>
                <div class="stats-item">
                  <span class="stats-label">文章总数：</span>
                  <span class="stats-value">28</span>
                </div>
              </div>
            </div>

            <!-- 2. 最近更新（调整到下方） -->
            <div class="sidebar-module">
              <h3 class="module-title">最近更新</h3>
              <ul class="article-list">
                <li class="article-item">
                  <a href="#" class="article-link">Vue3组合式API实战教程</a>
                  <span class="article-date">2026-01-10</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">JavaScript异步编程全解析</a>
                  <span class="article-date">2026-01-05</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">前端性能优化实战技巧</a>
                  <span class="article-date">2026-01-01</span>
                </li>
              </ul>
            </div>

            <!-- 3. 微信二维码 -->
            <div class="sidebar-module">
              <h3 class="module-title">微信交流</h3>
              <div class="wechat-qrcode">
                <img src="../../assets/images/wechat-qrcode.jpg"
                     alt="微信二维码"
                     onerror="this.src='https://via.placeholder.com/120/ffffff/0a1929?text=微信二维码'"
                     class="qrcode-img"
                >
                <p class="qrcode-tip">扫码添加博主微信<br>备注：技术交流</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 底部区域 -->
    <footer class="blog-footer">
      <div class="footer-info">
        <p class="update-time">最后更新：2026-01-10</p>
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
import { SnowEffect } from '@/utils'

export default {
  name: 'HomePage',
  setup() {
    // 跳转博客逻辑
    const router = useRouter()
    const tomyblog = () => {
      router.push({ name: 'BlogList' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转博客失败:', err)
        }
      })
    }

    // 新增：跳转技能页面逻辑
    const toSkillPage = () => {
      router.push({ name: 'skillPage' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转技能页面失败:', err)
        }
      })
    }

    // 雪花鼠标逻辑
    const boneElement = ref(null)
    let mouseX = 0, mouseY = 0, boneX = 0, boneY = 0, animationId = null
    const config = { followSpeed: 0.5, rotateAmplitude: 10 }

    // 小狗动画逻辑
    const dog = ref(null)
    const dogStatus = ref("小狗正在摇尾巴～")
    let dogAnimId = null
    let animState = 0
    let lastStateChange = Date.now()

    // 雪花特效实例
    const snowCanvas = ref(null)
    let snowEffectInstance = null

    // 小狗待机动画集合
    const dogIdleAnims = [
      () => {
        const rotate = Math.sin(Date.now() * 0.005) * 10
        if (dog.value) {
          dog.value.style.transform = `rotate(${rotate}deg)`
          dogStatus.value = "小狗正在摇尾巴～"
        }
      },
      () => {
        const scale = Math.abs(Math.sin(Date.now() * 0.01)) > 0.8 ? 0.95 : 1
        if (dog.value) {
          dog.value.style.transform = `scale(${scale})`
          dogStatus.value = "小狗眨了眨眼睛～"
        }
      },
      () => {
        const translateX = Math.sin(Date.now() * 0.004) * 5
        if (dog.value) {
          dog.value.style.transform = `translateX(${translateX}px)`
          dogStatus.value = "小狗摇摇小耳朵～"
        }
      },
      () => {
        const translateY = Math.sin(Date.now() * 0.006) * 8
        if (dog.value) {
          dog.value.style.transform = `translateY(${translateY}px)`
          dogStatus.value = "小狗原地蹦蹦跳～"
        }
      }
    ]

    // 执行小狗动画
    const animateDog = () => {
      if (!dog.value) return
      const now = Date.now()
      if (now - lastStateChange > 4000) {
        animState = Math.floor(Math.random() * 4)
        lastStateChange = now
      }
      dogIdleAnims[animState]()
      dogAnimId = requestAnimationFrame(animateDog)
    }

    // 小狗hover交互
    const handleDogHover = () => {
      animState = 1
      lastStateChange = Date.now()
      if (dog.value) {
        dog.value.style.filter = "drop-shadow(0 0 10px #ffd700) brightness(1.2)"
        dogStatus.value = "小狗看到你啦～😜"
        setTimeout(() => {
          if (dog.value) {
            dog.value.style.filter = "drop-shadow(0 3px 8px rgba(248, 198, 135, 0.8))"
          }
        }, 2000)
      }
    }

    // 小狗点击交互
    const handleDogClick = () => {
      if (dog.value) {
        dog.value.style.transition = "all 0.3s ease"
        dog.value.style.transform = "translateY(-15px) scale(1.1)"
        dogStatus.value = "小狗跳起来和你打招呼～🐾"
        setTimeout(() => {
          if (dog.value) {
            dog.value.style.transition = "all 0.1s ease"
            dog.value.style.transform = "translateY(0px) scale(1)"
            lastStateChange = Date.now()
          }
        }, 300)
      }
    }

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

      // 初始化小狗动画
      if (dog.value) {
        dog.value.addEventListener('mouseenter', handleDogHover)
        dog.value.addEventListener('click', handleDogClick)
        animateDog()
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
      if (dogAnimId) cancelAnimationFrame(dogAnimId)

      // 移除事件监听
      window.removeEventListener('mousemove', handleMouseMove)
      if (dog.value) {
        dog.value.removeEventListener('mouseenter', handleDogHover)
        dog.value.removeEventListener('click', handleDogClick)
      }
    })

    return {
      snowCanvas,
      tomyblog,
      toSkillPage, // 导出跳转技能页面方法
      boneElement,
      dog,
      dogStatus
    }
  }
}
</script>

<style scoped>
/* 原有样式保持不变，无需修改 */
/* 全局样式重置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
  cursor: none !important;
}

/* 页面容器 */
.home-page {
  width: 100vw;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative;
  overflow-x: hidden;
  overflow-y: auto;
  padding-bottom: 0;
}

/* 雪花鼠标样式 */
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

/* 雪花Canvas样式 */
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

/* 导航栏样式 */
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
  color: #fff;
  font-weight: bold;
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
  padding-top: 60px;
}

/* 背景容器 */
.bg-container {
  width: 100%;
  min-height: calc(100vh - 60px);
  background: url("https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/e63f77885b724c568f8e92706557acef.png~tplv-a9rns2rl98-24:720:720.png") no-repeat center center;
  background-size: cover;
  position: relative;
  padding: 50px 20px;
  z-index: 1;
}

/* 左中容器 */
.left-middle-wrapper {
  display: flex;
  gap: 30px;
  width: calc(100% - 350px); /* 留出右侧栏宽度+间距 */
  min-width: 0;
}

/* 背景遮罩 */
.bg-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(10, 25, 41, 0.4);
  z-index: 1;
}

/* 左侧个人信息卡片 */
.profile-card {
  width: 320px;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 40px 30px;
  position: relative;
  z-index: 2;
  display: flex;
  flex-direction: column;
  gap: 95px;
  transition: all 0.3s ease;
  overflow: hidden;
  flex-shrink: 0;
}
.profile-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3);
}
.profile-card::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.2), rgba(10, 25, 41, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
}
.profile-card:hover::after {
  opacity: 1;
}

/* 头像区域 */
.avatar-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}
.avatar {
  width: 100px;
  height: 100px;
  border-radius: 50%;
  object-fit: cover;
  border: 3px solid #ff6b8b;
}
.profile-name {
  font-size: 18px;
  font-weight: bold;
}
.profile-desc {
  font-size: 14px;
  color: #ccc;
}
.profile-icons {
  display: flex;
  gap: 15px;
  margin-top: 5px;
  font-size: 16px;
}

/* 个人信息列表 */
.profile-info {
  display: flex;
  flex-direction: column;
  gap: 15px;
  padding: 0 10px;
}
.info-item {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  flex-wrap: wrap;
  gap: 5px;
}
.info-item .label {
  color: #ccc;
}
.info-item .value {
  font-weight: 500;
}

/* 联系按钮 */
.contact-btn {
  width: 80%;
  height: 40px;
  margin: 0 auto;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 20px;
  font-size: 16px;
  font-weight: 500;
  cursor: none !important;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  z-index: 1;
}
.contact-btn:hover {
  transform: scale(1.05);
  background-color: #ff4757;
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4);
}
.contact-btn::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 255, 255, 0.2), transparent);
  opacity: 0;
  transition: opacity 0.3s ease;
  z-index: -1;
}
.contact-btn:hover::after {
  opacity: 1;
}

/* 小狗容器 */
.dog-container {
  width: 100%;
  height: 100px;
  margin-top: 10px;
  text-align: center;
  z-index: 3;
  overflow: visible;
}
.dog {
  display: inline-block;
  position: relative;
  width: 80px;
  height: 80px;
  transition: all 0.1s ease;
  user-select: none;
}
.dog-img {
  width: 100%;
  height: 100%;
  object-fit: contain;
  border-radius: 50%;
  background-color: transparent !important;
  border-color: transparent;
}
.dog-status {
  font-size: 12px;
  color: #f8c687;
  margin-top: 5px;
  font-family: "Microsoft YaHei", sans-serif;
  letter-spacing: 1px;
  opacity: 0.8;
  transition: all 0.3s ease;
}

/* 中间主内容区域 */
.main-content-inner {
  flex: 1;
  min-width: 0;
  position: relative;
  z-index: 2;
  margin-left: 50px; /* 向右移动20px */
}

/* 欢迎区域 */
.welcome-box {
  margin-bottom: 30px;
}
.welcome-text h1 {
  font-size: 80px;
  color: #fff;
  margin-bottom: 10px;
  position: relative;
  transition: all 0.5s ease;
}
.welcome-text h2 {
  font-size: 55px;
  color: #eee;
  position: relative;
  transition: all 0.5s ease;
}
.welcome-text h1:hover, .welcome-text h2:hover {
  background: linear-gradient(90deg, #ff6b8b, #ffffff);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  text-shadow: 0 0 10px rgba(255, 107, 139, 0.5);
  transform: translateX(8px);
}

/* 了解一下按钮 */
.know-more-btn {
  margin-top: 20px;
  padding: 8px 20px;
  background-color: transparent;
  border: 1px solid #fff;
  color: #fff;
  border-radius: 20px;
  cursor: none !important;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
}
.know-more-btn:hover {
  background-color: #fff;
  color: #0a1929;
  transform: scale(1.05);
  box-shadow: 0 5px 15px rgba(255, 255, 255, 0.2);
}
.know-more-btn::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.2), rgba(255, 255, 255, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
}
.know-more-btn:hover::after {
  opacity: 1;
}

/* 统计卡片容器 */
.stats-container {
  display: flex;
  gap: 30px; /* 卡片间距（可自定义） */
  margin-top: 20px;
  flex-wrap: wrap;
  /* 关键：让卡片自动拉伸填满容器宽度 */
  justify-content: space-between; /* 卡片均匀分布，填满宽度 */
  /* 或：让卡片强制平分宽度 */
  /*
  > .stat-card {
    flex: 1 1 calc(20% - 16px); // 5个卡片，每个占20%宽度 - 间距
    min-width: 0;
  }
  */
}
.stat-card {
  flex: 1;
  min-width: 150px;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 30px 20px;
  text-align: center;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  cursor: none !important; /* 保证鼠标样式统一 */
}
.stat-card:hover {
  transform: scale(1.05);
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.3);
}
.stat-card::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.2), rgba(10, 25, 41, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
}
.stat-card:hover::after {
  opacity: 1;
}
.stat-number {
  font-size: 36px;
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 10px;
}
.stat-desc {
  font-size: 16px;
  color: #ccc;
}

/* 故事区域 */
.story-section {
  margin-top: 20px;
}
.section-header {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 15px;
  position: relative;
  padding-bottom: 5px;
}
.section-header::after {
  content: "";
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100px;
  height: 3px;
  background-color: #ff6b8b;
}
.section-num {
  color: #ccc;
  font-size: 18px;
  margin-left: 10px;
}
.story-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 20px;
  font-size: 16px;
  line-height: 1.6;
  color: #eee;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  overflow-wrap: break-word;
}
.story-card:hover {
  transform: scale(1.02);
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.3);
}
.story-card::after {
  content: "";
  position: absolute;
  top: 0;
  right: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.2), rgba(10, 25, 41, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
}
.story-card:hover::after {
  opacity: 1;
}

/* 右侧侧边栏：强制绝对定位贴最右 */
.blog-sidebar {
  width: 320px;
  display: flex;
  flex-direction: column;
  gap: 20px;
  position: relative;
  z-index: 2;
  /* 核心：手动调整右侧偏移，精准匹配你想要的位置 */
  margin-left: auto; /* 让侧边栏靠右侧 */
  transform: translateX(350px); /* 微调向右的偏移量，可根据实际情况修改 */
  margin-top: -780px;
}

/* 新增：右侧大卡片容器（和左侧样式完全一致） */
.right-profile-card {
  width: 320px;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 50px 30px; /* 和左侧内边距一致 */
  position: relative;
  z-index: 2;
  transition: all 0.3s ease;
  overflow: hidden;
}

/* 右侧大卡片hover效果（和左侧一致） */
.right-profile-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3);
}

.right-profile-card::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.2), rgba(10, 25, 41, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
}

.right-profile-card:hover::after {
  opacity: 1;
}

/* 右侧子模块调整（仅调整间距，保留原有样式） */
.sidebar-module {
  background-color: transparent; /* 取消子模块原有背景，继承大卡片背景 */
  border-radius: 0; /* 取消子模块圆角 */
  padding: 0; /* 取消子模块内边距，由大卡片统一控制 */
  transition: all 0.3s ease;
  margin-bottom: 55px; /* 子模块之间的间距 */
  width: 100%; /* 子模块占满大卡片宽度 */
}

/* 最后一个子模块取消底部间距 */
.sidebar-module:last-child {
  margin-bottom: 0;
}

/* 子模块hover效果优化 */
.sidebar-module:hover {
  box-shadow: none; /* 取消子模块单独的阴影，由大卡片统一展示 */
}

.module-title {
  font-size: 18px;
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 15px;
  padding-bottom: 8px;
  border-bottom: 1px solid rgba(255, 107, 139, 0.3);
}
/* 最近文章列表 */
.article-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 12px;
}
.article-item {
  display: flex;
  flex-direction: column;
  gap: 4px;
}
.article-link {
  color: #b3e5fc;
  text-decoration: none;
  font-size: 14px;
  transition: color 0.3s ease;
}
.article-link:hover {
  color: #ff6b8b;
}
.article-date {
  font-size: 12px;
  color: #ccc;
}
/* 访客量统计 */
.visitor-stats {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.stats-item {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
}
.stats-label {
  color: #ccc;
}
.stats-value {
  color: #ffd700;
  font-weight: bold;
}
/* 微信二维码 */
.wechat-qrcode {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}
.qrcode-img {
  width: 120px;
  height: 120px;
  border-radius: 8px;
  border: 2px solid #b3e5fc;
}
.qrcode-tip {
  font-size: 12px;
  color: #b3e5fc!important;
  text-align: center;
}

/* 底部区域 */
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

/* 版权声明 */
.copyright {
  font-size: 12px;
  color: #ccc;
  text-align: center;
  margin: 0;
  padding-top: 10px;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
}

/* 回到顶部按钮 */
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

/* 响应式适配（移动端纵向布局） */
@media (max-width: 992px) {
  .bg-container {
    padding: 30px 20px;
  }
  .left-middle-wrapper {
    flex-direction: column;
    width: 100%;
  }
  .profile-card {
    width: 100%;
    max-width: 400px;
    margin: 0 auto;
  }
  .main-content-inner {
    width: 100%;
  }
  /* 移动端取消绝对定位，改为正常布局 */
  .blog-sidebar {
    position: static;
    width: 100%;
    margin-top: 20px;
    transform: translateX(0);
  }
  .right-profile-card {
    width: 100%;
    max-width: 400px;
    margin: 0 auto;
  }
  .stats-container {
    flex-direction: column;
  }
  .welcome-text h1 {
    font-size: 40px;
  }
  .welcome-text h2 {
    font-size: 30px;
  }
  .snow-cursor {
    font-size: 20px;
    filter: drop-shadow(0 0 4px rgba(179, 229, 252, 0.9)) drop-shadow(0 0 8px rgba(100, 181, 246, 0.7));
  }
  .blog-footer {
    padding: 20px 20px;
    margin-bottom: 0 !important;
  }
  .footer-info {
    flex-direction: column;
    align-items: flex-start;
  }
  .back-to-top {
    right: 20px;
    bottom: 20px;
    padding: 10px 16px;
    font-size: 12px;
  }
}
/* 微信二维码容器 */
.wechat-qrcode {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  padding: 10px 0;
}
/* 二维码图片样式 */
.qrcode-img {
  width: 150px; /* 增大尺寸，更易扫描 */
  height: 150px;
  border-radius: 8px;
  border: 2px solid #ff6b8b; /* 粉色边框，匹配整体风格 */
  box-shadow: 0 4px 8px rgba(255, 107, 139, 0.2); /* 轻微阴影 */
  transition: all 0.3s ease;
}
/* 鼠标hover时轻微放大 */
.qrcode-img:hover {
  transform: scale(1.05);
  box-shadow: 0 6px 12px rgba(255, 107, 139, 0.3);
}
/* 提示文字 */
.qrcode-tip {
  font-size: 13px;
  color: #f8c687; /* 暖黄色，更醒目 */
  text-align: center;
  line-height: 1.5;
  margin: 0;
}
</style>