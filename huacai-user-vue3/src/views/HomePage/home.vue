<template>
  <div class="home-page">
    <!-- 雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>

    <!-- 骨头鼠标组件 -->
    <div ref="boneElement" class="bone-cursor"></div>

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
          <a href="#" class="nav-item">其他</a>
          <span class="theme-toggle">●</span>
        </div>
      </div>
    </nav>

    <!-- 主内容区域 -->
    <main class="main-content">
      <div class="bg-container">
        <div class="bg-overlay"></div>

        <!-- 左侧个人信息卡片 -->
        <div class="profile-card">
          <div class="avatar-box">
            <img src="../../assets/images/Avatar.jpg" alt="头像" class="avatar"
                 onerror="this.src='https://via.placeholder.com/100/ff6b8b/ffffff?text=头像'">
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
                  onerror="this.src='https://via.placeholder.com/80/f8c687/0a1929?text=小狗'">
            </div>
            <div class="dog-status">{{ dogStatus }}</div>
          </div>
        </div>

        <!-- 右侧内容 -->
        <div class="content-right">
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
            <div class="stat-card">
              <div class="stat-number">敬请期待</div>
              <div class="stat-desc">我的简历</div>
            </div>
            <div class="stat-card">
              <div class="stat-number">敬请期待</div>
              <div class="stat-desc">我的实验室</div>
            </div>
            <div class="stat-card">
              <div class="stat-number">敬请期待</div>
              <div class="stat-desc">前端技能</div>
            </div>
            <div class="stat-card">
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
    </main>

    <!-- 底部区域 -->
    <footer class="blog-footer">
      <!-- 联系方式 + 更新时间 -->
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

      <!-- 回到顶部按钮（核心修改：提升可见性） -->
      <button id="backToTop" class="back-to-top">
        ↑ 回到顶部
      </button>

      <!-- 版权声明 -->
      <p class="copyright">© 2026 高宇轩的技术博客 | 保留所有权利</p>
    </footer>
  </div>
</template>

<script>
import { useRouter } from 'vue-router'
import { ref, onMounted, onUnmounted } from 'vue'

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

    // 骨头鼠标逻辑
    const boneElement = ref(null)
    let mouseX = 0, mouseY = 0, boneX = 0, boneY = 0, animationId = null
    const config = { followSpeed: 0.5, rotateAmplitude: 10 }

    // 小狗动画逻辑
    const dog = ref(null)
    const dogStatus = ref("小狗正在摇尾巴～")
    let dogAnimId = null
    let animState = 0
    let lastStateChange = Date.now()

    // 雪花动画相关变量
    const snowCanvas = ref(null)
    let snowCtx = null
    let snowflakes = []
    let snowAnimationId = null
    const SNOW_COUNT = 200 // 雪花数量，可调整

    // 小狗待机动画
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

    // 小狗交互逻辑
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

    // 骨头鼠标更新逻辑
    const updateBoneCursor = () => {
      if (!boneElement.value) return
      boneX += (mouseX - boneX) * config.followSpeed
      boneY += (mouseY - boneY) * config.followSpeed
      const rotate = Math.sin(Date.now() * 0.002) * config.rotateAmplitude
      boneElement.value.style.transform = `translate(${boneX}px, ${boneY}px) rotate(${rotate}deg) translateZ(0)`
      animationId = requestAnimationFrame(updateBoneCursor)
    }

    const handleMouseMove = (e) => {
      mouseX = e.clientX
      mouseY = e.clientY
    }

    // ========== 雪花动画核心逻辑 ==========
    // 创建雪花对象
    const createSnowflake = () => {
      const canvasWidth = window.innerWidth
      const canvasHeight = window.innerHeight
      return {
        x: Math.random() * canvasWidth, // 初始x坐标
        y: Math.random() * canvasHeight - canvasHeight, // 初始y坐标（从顶部外开始）
        radius: Math.random() * 2 + 1, // 雪花大小（1-3px）
        speed: Math.random() * 1 + 0.5, // 下落速度（0.5-1.5px/帧）
        drift: Math.random() * 0.5 - 0.25, // 左右漂移量（-0.25到0.25）
        opacity: Math.random() * 0.7 + 0.3 // 透明度（0.3-1）
      }
    }

    // 初始化雪花
    const initSnow = () => {
      if (!snowCanvas.value) return
      // 设置canvas尺寸为窗口大小
      snowCanvas.value.width = window.innerWidth
      snowCanvas.value.height = window.innerHeight
      snowCtx = snowCanvas.value.getContext('2d')

      // 创建指定数量的雪花
      snowflakes = []
      for (let i = 0; i < SNOW_COUNT; i++) {
        snowflakes.push(createSnowflake())
      }
    }

    // 绘制并更新雪花
    const animateSnow = () => {
      if (!snowCtx) return
      // 清空canvas（半透明清空，实现拖影效果）
      snowCtx.clearRect(0, 0, snowCanvas.value.width, snowCanvas.value.height)

      // 遍历所有雪花
      snowflakes.forEach((flake, index) => {
        // 更新雪花位置
        flake.y += flake.speed
        flake.x += flake.drift
        // 雪花落到底部后重置到顶部
        if (flake.y > snowCanvas.value.height) {
          snowflakes[index] = createSnowflake()
        }

        // 绘制雪花
        snowCtx.beginPath()
        snowCtx.arc(flake.x, flake.y, flake.radius, 0, Math.PI * 2)
        snowCtx.fillStyle = `rgba(255, 255, 255, ${flake.opacity})`
        snowCtx.fill()
      })

      snowAnimationId = requestAnimationFrame(animateSnow)
    }

    // 窗口大小变化时重新初始化雪花
    const handleResize = () => {
      initSnow()
    }

    // 挂载初始化
    onMounted(() => {
      // 初始化雪花动画
      initSnow()
      animateSnow()
      window.addEventListener('resize', handleResize)

      if (boneElement.value) {
        mouseX = window.innerWidth / 2
        mouseY = window.innerHeight / 2
        boneX = mouseX
        boneY = mouseY
        updateBoneCursor()
      }

      if (dog.value) {
        dog.value.addEventListener('mouseenter', handleDogHover)
        dog.value.addEventListener('click', handleDogClick)
        animateDog()
      }

      window.addEventListener('mousemove', handleMouseMove, { passive: true })

      // 回到顶部按钮逻辑（核心修改：降低触发阈值+优化兼容性）
      const backToTopBtn = document.getElementById('backToTop')
      // 1. 初始就显示按钮（可选：也可保留滚动触发，这里改为初始显示更易测试）
      backToTopBtn.classList.add('show')
      // 2. 滚动监听：触发阈值从300px降到100px，更容易显示
      window.addEventListener('scroll', () => {
        if (window.scrollY > 100) {
          backToTopBtn.classList.add('show')
        } else {
          backToTopBtn.classList.remove('show')
        }
      })

      // 3. 点击平滑滚动到顶部（兼容更多浏览器）
      backToTopBtn.addEventListener('click', () => {
        if (window.scrollTo) {
          window.scrollTo({
            top: 0,
            behavior: 'smooth'
          })
        } else {
          // 兼容旧浏览器
          document.documentElement.scrollTop = 0
          document.body.scrollTop = 0
        }
      })
    })

    // 卸载清理
    onUnmounted(() => {
      // 清理雪花动画
      if (snowAnimationId) cancelAnimationFrame(snowAnimationId)
      window.removeEventListener('resize', handleResize)

      if (animationId) cancelAnimationFrame(animationId)
      if (dogAnimId) cancelAnimationFrame(dogAnimId)
      window.removeEventListener('mousemove', handleMouseMove)

      if (dog.value) {
        dog.value.removeEventListener('mouseenter', handleDogHover)
        dog.value.removeEventListener('click', handleDogClick)
      }
    })

    return {
      snowCanvas,
      tomyblog,
      boneElement,
      dog,
      dogStatus
    }
  }
}
</script>

<style scoped>
/* 全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
  cursor: none !important;
}

.home-page {
  width: 100%;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative;
  overflow-x: hidden;
  overflow-y: auto;
}

/* 骨头鼠标 */
.bone-cursor {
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
  background: linear-gradient(135deg, #ffd700 0%, #f5a623 50%, #ffd700 100%);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  filter: drop-shadow(0 0 6px rgba(255, 215, 0, 0.9)) drop-shadow(0 0 12px rgba(245, 166, 35, 0.7));
  transition: none !important;
}
.bone-cursor::after { content: "🦴"; display: block; width: 100%; height: 100%; }

/* 雪花Canvas样式优化 */
.snow-canvas {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 0;
  /* 确保雪花在背景层，不遮挡内容 */
  mix-blend-mode: screen;
}

/* 导航栏 */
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
  max-width: 1200px;
  height: 100%;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}
.nav-left { font-size: 18px; font-weight: bold; color: #fff; }
.nav-right { display: flex; align-items: center; gap: 25px; }
.nav-item { color: #ccc; text-decoration: none; font-size: 16px; transition: color 0.3s; }
.nav-item.active { color: #fff; font-weight: bold; }
.nav-item:hover { color: #ff6b8b; }
.theme-toggle { font-size: 12px; color: #ffd700; }

/* 主内容 */
.main-content { padding-top: 60px; }

/* 背景容器 */
.bg-container {
  width: 100%;
  min-height: calc(100vh - 60px);
  background: url("https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/e63f77885b724c568f8e92706557acef.png~tplv-a9rns2rl98-24:720:720.png") no-repeat center center;
  background-size: cover;
  position: relative;
  display: flex;
  padding: 50px 80px;
  gap: 50px;
  z-index: 1;
  align-items: flex-start;
}

.bg-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(10, 25, 41, 0.7);
  z-index: 1;
}

/* 左侧卡片 */
.profile-card {
  width: 300px;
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
.profile-card:hover::after { opacity: 1; }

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
.profile-name { font-size: 18px; font-weight: bold; }
.profile-desc { font-size: 14px; color: #ccc; }
.profile-icons { display: flex; gap: 15px; margin-top: 5px; font-size: 16px; }

/* 个人信息 */
.profile-info { display: flex; flex-direction: column; gap: 15px; padding: 0 10px; }
.info-item {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  flex-wrap: wrap;
  gap: 5px;
}
.info-item .label { color: #ccc; }
.info-item .value { font-weight: 500; }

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
.contact-btn:hover::after { opacity: 1; }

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

/* 右侧内容 */
.content-right {
  flex: 1;
  position: relative;
  z-index: 2;
  display: flex;
  flex-direction: column;
  gap: 40px;
  padding-top: 30px;
}

/* 欢迎区域 */
.welcome-box { margin-bottom: 20px; }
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
.know-more-btn:hover::after { opacity: 1; }

/* 统计卡片 */
.stats-container { display: flex; gap: 30px; margin-top: 20px; }
.stat-card {
  flex: 1;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 25px 20px;
  text-align: center;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  min-width: 120px;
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
.stat-card:hover::after { opacity: 1; }
.stat-number {
  font-size: 36px;
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 10px;
}
.stat-desc { font-size: 16px; color: #ccc; }

/* 故事区域 */
.story-section { margin-top: 20px; }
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
  width: 80px;
  height: 2px;
  background-color: #ff6b8b;
}
.section-num { color: #ccc; font-size: 18px; margin-left: 10px; }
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
.story-card:hover::after { opacity: 1; }

/* 底部区域样式 */
.blog-footer {
  width: 100%;
  padding: 30px 80px;
  background-color: rgba(17, 40, 65, 0.9);
  color: #eee;
  border-top: 1px solid rgba(255, 107, 139, 0.3);
  margin-top: 50px;
  position: relative;
  z-index: 2;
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

/* 回到顶部按钮（核心修改：提升可见性+优化样式） */
.back-to-top {
  position: fixed;
  bottom: 40px;
  right: 40px;
  padding: 12px 24px;
  background-color: rgba(255, 107, 139, 0.9); /* 更醒目的粉色背景 */
  color: #fff;
  border: none;
  border-radius: 25px;
  cursor: none !important;
  transition: all 0.3s ease;
  /* 默认隐藏（但代码里初始会添加show类，确保一打开就能看到） */
  opacity: 0;
  visibility: hidden;
  z-index: 9999; /* 提升层级，避免被遮挡 */
  font-size: 14px;
  font-weight: 500;
  box-shadow: 0 4px 12px rgba(255, 107, 139, 0.4); /* 增加阴影，更显眼 */
}
/* 显示状态 */
.back-to-top.show {
  opacity: 1;
  visibility: visible;
}
/* 悬浮效果 */
.back-to-top:hover {
  background-color: #ff4757;
  transform: translateY(-5px);
  box-shadow: 0 6px 18px rgba(255, 107, 139, 0.6);
}

.copyright {
  font-size: 12px;
  color: #ccc;
  text-align: center;
  margin: 0;
  padding-top: 10px;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
}

/* 响应式适配 */
@media (max-width: 992px) {
  .bg-container { flex-direction: column; padding: 30px 20px; }
  .profile-card { width: 100%; max-width: 400px; margin: 0 auto; }
  .stats-container { flex-direction: column; }
  .welcome-text h1 { font-size: 40px; }
  .welcome-text h2 { font-size: 30px; }
  .bone-cursor {
    font-size: 20px;
    filter: drop-shadow(0 0 4px rgba(255, 215, 0, 0.9)) drop-shadow(0 0 8px rgba(245, 166, 35, 0.7));
  }
  /* 底部区域响应式 */
  .blog-footer {
    padding: 20px 20px;
  }
  .footer-info {
    flex-direction: column;
    align-items: flex-start;
  }
  /* 移动端回到顶部按钮适配 */
  .back-to-top {
    bottom: 20px;
    right: 20px;
    padding: 10px 20px;
    font-size: 12px;
  }
}
</style>