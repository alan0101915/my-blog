<template>
  <div class="home-page">
    <!-- 雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 雪花拖尾容器 -->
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
          <!-- 左侧个人信息卡片（固定+独立滚动） -->
          <div class="profile-card sticky-card">
            <div class="profile-card-inner scrollable-card">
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
                <!-- 新增测试内容，用于展示左侧滚动效果 -->
                <div class="info-item">
                  <span class="label">个人标签</span>
                  <span class="value">Vue3、React、Node.js、Python</span>
                </div>
                <div class="info-item">
                  <span class="label">兴趣爱好</span>
                  <span class="value">编程、阅读、音乐、旅行</span>
                </div>
                <div class="info-item">
                  <span class="label">技术栈</span>
                  <span class="value">前端全栈、后端开发、小程序开发</span>
                </div>
                <div class="info-item">
                  <span class="label">个人格言</span>
                  <span class="value">道阻且长，行则将至；行而不辍，未来可期</span>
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
          </div>

          <!-- 主内容（中间区域，独立滚动+无滚动条） -->
          <div class="main-content-inner scrollable-content">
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
              <div class="stat-card" @click="toSkillPage">
                <div class="stat-number">敬请期待</div>
                <div class="stat-desc">后端技能</div>
              </div>
            </div>

            <!-- 我的故事模块（循环渲染 + 无限加载） -->
            <div
                class="stories-wrapper"
                ref="storiesWrapper"
            >
              <div
                  class="story-section"
                  v-for="(story, index) in storiesList"
                  :key="index"
              >
                <div class="section-header">我的故事 <span class="section-num">从入门到入土 {{ index + 1 }}</span></div>
                <div class="story-card">
                  <p>In the quiet embrace of dawn, the world unfolds in soft hues of pink and gold, as sunlight filters through the delicate leaves of ancient oak trees. A gentle breeze carries the sweet scent of blooming jasmine, weaving through the narrow cobblestone streets lined with cozy cottages, each adorned with vibrant flower boxes overflowing with marigolds and lavender. Birds chirp melodiously from hidden perches, their songs blending with the distant murmur of a flowing stream that meanders through the lush green meadow nearby. A lone butterfly, with wings painted in shades of orange and black, flutters lazily from one blossom to another, savoring the nectar of the early morning blooms. People begin to stir, opening their windows to greet the new day, their voices light and cheerful as they exchange warm greetings with passing neighbors. This peaceful moment, captured in the quiet beauty of the morning, feels like a precious gift, a fleeting reminder of the simple joys that make life truly meaningful.</p>
                </div>
              </div>

              <!-- 加载提示 -->
              <div class="loading-tip" v-if="isLoading">加载中...</div>
            </div>
          </div>
        </div>

        <!-- 右侧侧边栏（固定+独立滚动） -->
        <div class="blog-sidebar sticky-sidebar">
          <div class="sidebar-inner scrollable-card">
            <!-- 1. 最近更新文章 -->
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
                <li class="article-item">
                  <a href="#" class="article-link">React Hooks从入门到精通</a>
                  <span class="article-date">2025-12-28</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">Node.js中间件开发实战</a>
                  <span class="article-date">2025-12-20</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">CSS Grid布局完全指南</a>
                  <span class="article-date">2025-12-15</span>
                </li>
              </ul>
            </div>

            <!-- 2. 访客量统计 -->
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
                <div class="stats-item">
                  <span class="stats-label">总阅读量：</span>
                  <span class="stats-value">56890</span>
                </div>
                <div class="stats-item">
                  <span class="stats-label">点赞总数：</span>
                  <span class="stats-value">2350</span>
                </div>
                <div class="stats-item">
                  <span class="stats-label">评论总数：</span>
                  <span class="stats-value">896</span>
                </div>
              </div>
            </div>

            <!-- 3. 微信二维码 -->
            <div class="sidebar-module">
              <h3 class="module-title">微信交流</h3>
              <div class="wechat-qrcode">
                <img
                    src="../../assets/images/wechat-qrcode.jpg"
                    alt="微信二维码"
                    onerror="this.src='https://via.placeholder.com/120/ffffff/0a1929?text=微信二维码'"
                    class="qrcode-img"
                >
                <p class="qrcode-tip">扫码添加博主微信<br>备注：技术交流</p>
              </div>
            </div>

            <!-- 新增测试内容，用于展示右侧滚动效果 -->
            <div class="sidebar-module">
              <h3 class="module-title">技术导航</h3>
              <ul class="article-list">
                <li class="article-item">
                  <a href="#" class="article-link">MDN Web文档</a>
                  <span class="article-date">常用</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">Vue官方文档</a>
                  <span class="article-date">常用</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">React官方文档</a>
                  <span class="article-date">常用</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">GitHub</a>
                  <span class="article-date">每日访问</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">掘金</a>
                  <span class="article-date">每日访问</span>
                </li>
                <li class="article-item">
                  <a href="#" class="article-link">LeetCode</a>
                  <span class="article-date">每日刷题</span>
                </li>
              </ul>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 底部区域（隐藏） -->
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
    <button id="backToTop" class="back-to-top" @click="backToTop">
      ↑ 回到顶部
    </button>
  </div>
</template>

<script>
import { useRouter } from 'vue-router'
import { ref, onMounted, onUnmounted, onActivated, onDeactivated } from 'vue'
import { SnowEffect } from '@/utils' // 启用雪花特效工具类

export default {
  name: 'HomePage',
  setup() {
    // 路由实例
    const router = useRouter()

    // 跳转博客页面
    const tomyblog = () => {
      router.push({ name: 'BlogList' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转博客失败:', err)
        }
      })
    }

    // 跳转技能页面
    const toSkillPage = () => {
      router.push({ name: 'skillPage' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转技能页面失败:', err)
        }
      })
    }

    // 雪花鼠标相关
    const boneElement = ref(null)
    let mouseX = 0, mouseY = 0, boneX = 0, boneY = 0, animationId = null
    const config = { followSpeed: 0.5, rotateAmplitude: 10 }

    // 小狗动画相关
    const dog = ref(null)
    const dogStatus = ref("小狗正在摇尾巴～")
    let dogAnimId = null
    let animState = 0
    let lastStateChange = Date.now()

    // 雪花特效（启用）
    const snowCanvas = ref(null)
    let snowEffectInstance = null // 声明雪花特效实例

    // 我的故事列表（初始5个）
    const storiesList = ref(Array(5).fill({}))
    // 加载状态
    const isLoading = ref(false)
    // 滚动监听标识
    let scrollListener = null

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

    // 雪花鼠标更新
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

    // 加载更多故事
    const loadMoreStories = async () => {
      if (isLoading.value) return

      isLoading.value = true
      // 模拟接口请求延迟
      await new Promise(resolve => setTimeout(resolve, 1000))

      // 每次加载3个新的故事模块
      storiesList.value = [...storiesList.value, ...Array(3).fill({})]
      isLoading.value = false
    }

    // 滚动监听：监听中间区域的滚动（实现无限加载）
    const handleScroll = (e) => {
      const scrollTop = e.target.scrollTop
      const scrollHeight = e.target.scrollHeight
      const clientHeight = e.target.clientHeight

      // 距离中间区域底部200px时加载更多
      if (scrollHeight - (scrollTop + clientHeight) < 200 && !isLoading.value) {
        loadMoreStories()
      }
    }

    // 回到顶部
    const backToTop = () => {
      // 回到中间区域的顶部
      const scrollableContent = document.querySelector('.scrollable-content')
      if (scrollableContent) {
        scrollableContent.scrollTo({
          top: 0,
          behavior: 'smooth'
        })
      }
      // 可选：同时回到左右区域顶部
      const leftScroll = document.querySelector('.profile-card .scrollable-card')
      const rightScroll = document.querySelector('.blog-sidebar .scrollable-card')
      if (leftScroll) leftScroll.scrollTo(0, 0)
      if (rightScroll) rightScroll.scrollTo(0, 0)
    }

    // 挂载生命周期
    onMounted(() => {
      // 初始化雪花特效（启用）
      if (snowCanvas.value) {
        snowEffectInstance = new SnowEffect(snowCanvas.value)
        snowEffectInstance.init() // 初始化雪花特效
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

      // 监听中间区域的滚动（实现无限加载）
      const scrollableContent = document.querySelector('.scrollable-content')
      if (scrollableContent) {
        scrollListener = handleScroll
        scrollableContent.addEventListener('scroll', scrollListener, { passive: true })
      }

      // 回到顶部按钮逻辑
      const backToTopBtn = document.getElementById('backToTop')
      if (backToTopBtn) { // 增加判空，避免元素不存在时报错
        backToTopBtn.addEventListener('click', backToTop)
      }
    })

    // 卸载生命周期
    onUnmounted(() => {
      // 销毁雪花特效（启用）
      if (snowEffectInstance && typeof snowEffectInstance.destroy === 'function') {
        snowEffectInstance.destroy() // 销毁雪花特效实例
        snowEffectInstance = null // 清空实例引用，避免内存泄漏
      }

      // 清除动画帧
      if (animationId) cancelAnimationFrame(animationId)
      if (dogAnimId) cancelAnimationFrame(dogAnimId)

      // 移除事件监听
      window.removeEventListener('mousemove', handleMouseMove)

      // 移除中间区域的滚动监听
      const scrollableContent = document.querySelector('.scrollable-content')
      if (scrollableContent && scrollListener) {
        scrollableContent.removeEventListener('scroll', scrollListener)
      }

      if (dog.value) {
        dog.value.removeEventListener('mouseenter', handleDogHover)
        dog.value.removeEventListener('click', handleDogClick)
      }

      // 移除回到顶部监听
      const backToTopBtn = document.getElementById('backToTop')
      if (backToTopBtn) {
        backToTopBtn.removeEventListener('click', backToTop)
      }
    })

    // 组件激活/失活时处理滚动监听
    onActivated(() => {
      const scrollableContent = document.querySelector('.scrollable-content')
      if (scrollableContent && scrollListener) {
        scrollableContent.addEventListener('scroll', scrollListener, { passive: true })
      }
    })

    onDeactivated(() => {
      const scrollableContent = document.querySelector('.scrollable-content')
      if (scrollableContent && scrollListener) {
        scrollableContent.removeEventListener('scroll', scrollListener)
      }
    })

    return {
      snowCanvas,
      tomyblog,
      toSkillPage,
      boneElement,
      dog,
      dogStatus,
      storiesList,
      isLoading,
      backToTop
    }
  }
}
</script>

<style scoped>
/* 全局样式重置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
  cursor: none !important;
}

/* 页面容器 - 恢复正常尺寸 */
.home-page {
  width: 100vw;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative;
  overflow-x: hidden;
}

/* 雪花鼠标样式 - 保留 */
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

/* 雪花Canvas样式 - 保留 */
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

/* 导航栏样式 - 保留 */
.nav-bar {
  width: 100%;
  height: 70px;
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
  padding: 0 40px;
  max-width: 1800px;
}
.nav-left {
  font-size: 20px;
  font-weight: bold;
  color: #fff;
}
.nav-right {
  display: flex;
  align-items: center;
  gap: 35px;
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

/* 主内容区域 - 修复布局 */
.main-content {
  padding-top: 80px;
  width: 100%;
  max-width: 1800px;
  margin: 0 auto;
  padding-bottom: 50px;
  position: relative;
  z-index: 1;
}

/* 背景容器 - 三列对称布局 */
.bg-container {
  width: 100%;
  display: flex;
  gap: 30px; /* 缩小间距，保证对称 */
  justify-content: center;
  padding: 20px 20px; /* 增加内边距 */
  position: relative;
  background: url("https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/e63f77885b724c568f8e92706557acef.png~tplv-a9rns2rl98-24:720:720.png") no-repeat center center;
  background-size: cover;
}

/* 背景遮罩 - 保留 */
.bg-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(10, 25, 41, 0.4);
  z-index: 0;
}

/* 左中容器 - 左栏+中栏组合 */
.left-middle-wrapper {
  display: flex;
  gap: 30px;
  flex: 1;
  min-width: 0;
}

/* 通用滚动卡片 - 隐藏滚动条但保留滚动功能 */
.scrollable-card {
  width: 100%;
  max-height: calc(100vh - 120px); /* 固定高度，超出滚动 */
  overflow-y: auto !important; /* 强制开启滚动 */
  overflow-x: hidden;
  /* 隐藏滚动条 - 兼容所有浏览器 */
  scrollbar-width: none; /* Firefox */
  -ms-overflow-style: none; /* IE/Edge */
}
/* Chrome/Safari 隐藏滚动条 */
.scrollable-card::-webkit-scrollbar {
  width: 0 !important;
  height: 0 !important;
}
/* 彻底隐藏滚动条轨道和滑块（可选） */
.scrollable-card::-webkit-scrollbar-track,
.scrollable-card::-webkit-scrollbar-thumb {
  background: transparent;
  display: none;
}

/* 左侧个人信息卡片 - 对称宽度+固定 */
.profile-card.sticky-card {
  width: 320px; /* 和右侧宽度一致，保证对称 */
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  position: sticky;
  top: 20px;
  align-self: flex-start;
  overflow: hidden;
  flex-shrink: 0;
  transition: all 0.3s ease;
}
.profile-card-inner {
  padding: 30px 20px; /* 调整内边距，保证内容全显示 */
  display: flex;
  flex-direction: column;
  gap: 25px; /* 缩小内部间距 */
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

/* 头像区域 - 调整间距 */
.avatar-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}
.avatar {
  width: 90px;
  height: 90px;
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

/* 个人信息列表 - 调整间距 */
.profile-info {
  display: flex;
  flex-direction: column;
  gap: 15px;
  padding: 0 5px;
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

/* 联系按钮 - 调整尺寸 */
.contact-btn {
  width: 90%;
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

/* 小狗容器 - 保留动画 */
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

/* 中间主内容区域 - 独立滚动 */
.main-content-inner.scrollable-content {
  flex: 1;
  min-width: 0;
  position: relative;
  z-index: 2;
  padding: 20px 20px;
  max-height: calc(100vh - 120px);
  overflow-y: auto;
  overflow-x: hidden;
  /* 隐藏滚动条 - 兼容所有浏览器 */
  scrollbar-width: none; /* Firefox */
  -ms-overflow-style: none; /* IE/Edge */
}
/* Chrome/Safari 隐藏滚动条 */
.main-content-inner.scrollable-content::-webkit-scrollbar {
  width: 0 !important;
  height: 0 !important;
}
/* 彻底隐藏滚动条轨道和滑块（可选） */
.main-content-inner.scrollable-content::-webkit-scrollbar-track,
.main-content-inner.scrollable-content::-webkit-scrollbar-thumb {
  background: transparent;
  display: none;
}

/* 欢迎区域 - 调整尺寸 */
.welcome-box {
  margin-bottom: 40px;
}
.welcome-text h1 {
  font-size: 70px;
  color: #fff;
  margin-bottom: 10px;
  position: relative;
  transition: all 0.5s ease;
}
.welcome-text h2 {
  font-size: 45px;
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

/* 了解一下按钮 - 调整尺寸 */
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
  font-size: 16px;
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

/* 统计卡片容器 - 调整间距 */
.stats-container {
  display: flex;
  gap: 20px;
  margin-top: 20px;
  flex-wrap: wrap;
  justify-content: flex-start;
}
.stat-card {
  flex: 1 1 calc(20% - 20px);
  min-width: 140px;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 30px 20px;
  text-align: center;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  cursor: none !important;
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
  font-size: 35px;
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 10px;
}
.stat-desc {
  font-size: 15px;
  color: #ccc;
}

/* 故事模块容器 - 保留 */
.stories-wrapper {
  width: 100%;
}

/* 故事区域 - 调整间距 */
.story-section {
  margin-top: 40px;
  width: 100%;
}
.section-header {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 15px;
  position: relative;
  padding-bottom: 6px;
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
  padding: 30px;
  font-size: 16px;
  line-height: 1.7;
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

/* 加载提示 - 调整尺寸 */
.loading-tip {
  text-align: center;
  padding: 30px 0;
  font-size: 16px;
  color: #ff6b8b;
}

/* 右侧侧边栏 - 和左侧宽度一致，对称布局 */
.blog-sidebar.sticky-sidebar {
  width: 320px; /* 和左侧宽度一致 */
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  position: sticky;
  top: 20px;
  align-self: flex-start;
  overflow: hidden;
  flex-shrink: 0;
  transition: all 0.3s ease;
}
.blog-sidebar:hover {
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.2);
}
.sidebar-inner {
  padding: 30px 20px; /* 调整内边距，保证内容全显示 */
  display: flex;
  flex-direction: column;
  gap: 25px; /* 缩小内部间距 */
}
.sidebar-module {
  width: 100%;
  transition: all 0.3s ease;
}
.module-title {
  font-size: 18px;
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 15px;
  padding-bottom: 8px;
  border-bottom: 1px solid rgba(255, 107, 139, 0.3);
}
/* 最近文章列表 - 调整间距 */
.article-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 15px;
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
/* 访客量统计 - 调整间距 */
.visitor-stats {
  display: flex;
  flex-direction: column;
  gap: 12px;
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
  font-size: 15px;
}
/* 微信二维码 - 调整尺寸 */
.wechat-qrcode {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 15px;
  padding: 10px 0;
}
.qrcode-img {
  width: 140px;
  height: 140px;
  border-radius: 10px;
  border: 2px solid #ff6b8b;
  box-shadow: 0 4px 8px rgba(255, 107, 139, 0.2);
  transition: all 0.3s ease;
}
.qrcode-img:hover {
  transform: scale(1.05);
  box-shadow: 0 6px 12px rgba(255, 107, 139, 0.3);
}
.qrcode-tip {
  font-size: 13px;
  color: #f8c687;
  text-align: center;
  line-height: 1.7;
  margin: 0;
}

/* 底部区域（隐藏） - 保留 */
.blog-footer {
  display: none;
}

/* 回到顶部按钮 - 保留 */
.back-to-top {
  position: fixed;
  right: 40px;
  bottom: 40px;
  padding: 15px 25px;
  z-index: 9999;
  opacity: 1;
  visibility: visible;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 10px;
  cursor: none !important;
  font-size: 15px;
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

/* 响应式适配 - 保留 */
@media (max-width: 1800px) {
  .bg-container {
    max-width: 95%;
  }
}
@media (max-width: 1600px) {
  .stat-card {
    flex: 1 1 calc(25% - 20px);
  }
}
@media (max-width: 1400px) {
  .bg-container {
    gap: 20px;
    padding: 0 20px;
  }
  .left-middle-wrapper {
    gap: 20px;
  }
}
@media (max-width: 1200px) {
  .stat-card {
    flex: 1 1 calc(33.33% - 20px);
  }
  .blog-sidebar.sticky-sidebar {
    width: 280px;
  }
  .profile-card.sticky-card {
    width: 280px;
  }
}
@media (max-width: 992px) {
  .bg-container {
    padding: 20px 30px;
    flex-direction: column;
    height: auto;
    gap: 40px;
  }
  .main-content {
    height: auto;
    overflow: auto;
  }
  .profile-card.sticky-card {
    position: relative;
    top: auto;
    height: auto;
    width: 100%;
    max-width: 450px;
    margin: 0 auto;
  }
  .main-content-inner.scrollable-content {
    max-height: none;
    overflow-y: visible;
  }
  .blog-sidebar.sticky-sidebar {
    position: relative;
    top: auto;
    height: auto;
    width: 100%;
    max-width: 450px;
    margin: 0 auto;
  }
  .welcome-text h1 {
    font-size: 50px;
  }
  .welcome-text h2 {
    font-size: 35px;
  }
}
@media (max-width: 768px) {
  .stat-card {
    flex: 1 1 100%;
  }
  .welcome-text h1 {
    font-size: 40px;
  }
  .welcome-text h2 {
    font-size: 28px;
  }
  .nav-container {
    padding: 0 25px;
  }
  .nav-right {
    gap: 20px;
  }
  .nav-item {
    font-size: 15px;
  }
}
@media (max-width: 576px) {
  .bg-container {
    padding: 20px 20px;
  }
  .nav-container {
    padding: 0 20px;
  }
  .nav-right {
    gap: 15px;
  }
  .nav-item {
    font-size: 14px;
  }
  .welcome-text h1 {
    font-size: 30px;
  }
  .welcome-text h2 {
    font-size: 22px;
  }
  .back-to-top {
    right: 20px;
    bottom: 20px;
    padding: 12px 20px;
    font-size: 14px;
  }
}
</style>