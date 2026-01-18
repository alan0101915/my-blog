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
          <a href="#" class="nav-item" @click.prevent="toggleQrModal">联系</a>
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
                  <span class="value">Vue3、React、Node.js</span>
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
                  <span class="value">道阻且长，行则将至</span>
                </div>
              </div>

              <!-- 联系我按钮 - 添加点击事件 -->
              <button class="contact-btn" @click="toggleQrModal">联系我</button>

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
                <div class="stat-number">博客系统</div>
                <div class="stat-desc">点击进入</div>
              </div>
              <div class="stat-card" @click="toSkillPage">
                <div class="stat-number">技术栈</div>
                <div class="stat-desc">点击进入</div>
              </div>
              <div class="stat-card">
                <div class="stat-number">实验室</div>
                <div class="stat-desc">点击进入</div>
              </div>
              <div class="stat-card" @click="toResource">
                <div class="stat-number">我的资源</div>
                <div class="stat-desc">点击进入</div>
              </div>
              <div class="stat-card">
                <div class="stat-number">敬请期待</div>
                <div class="stat-desc">点击进入</div>
              </div>
            </div>

            <!-- 我的故事模块（只保留1个内容，去掉无限加载） -->
            <div class="stories-wrapper">
              <div class="story-section">
                <div class="section-header">我的故事 <span class="section-num">从入门到入土 1</span></div>
                <div class="story-card">
                  <p>In the quiet embrace of dawn, the world unfolds in soft hues of pink and gold, as sunlight filters through the delicate leaves of ancient oak trees. A gentle breeze carries the sweet scent of blooming jasmine, weaving through the narrow cobblestone streets lined with cozy cottages, each adorned with vibrant flower boxes overflowing with marigolds and lavender. Birds chirp melodiously from hidden perches, their songs blending with the distant murmur of a flowing stream that meanders through the lush green meadow nearby. A lone butterfly, with wings painted in shades of orange and black, flutters lazily from one blossom to another, savoring the nectar of the early morning blooms. People begin to stir, opening their windows to greet the new day, their voices light and cheerful as they exchange warm greetings with passing neighbors. This peaceful moment, captured in the quiet beauty of the morning, feels like a precious gift, a fleeting reminder of the simple joys that make life truly meaningful.</p>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 右侧侧边栏（固定+独立滚动） -->
        <div class="blog-sidebar sticky-sidebar">
          <div class="sidebar-inner scrollable-card">
            <!-- 1. 博客数据（第一位） -->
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
              </div>
            </div>

            <!-- 2. 技术导航（第二位） -->
            <div class="sidebar-module">
              <h3 class="module-title">技术导航</h3>
              <ul class="article-list">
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
              </ul>
            </div>

            <!-- 3. 最近更新文章（第三位） -->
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
              </ul>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 统一风格的底部栏 -->
    <footer class="custom-footer">
      <div class="footer-top">
        <!-- 最后更新（带悬停高亮） -->
        <div class="update-container">
          <i class="update-icon">📅</i>
          <span class="update-time">最后更新: 2026-01-10</span>
        </div>
        <!-- 社交链接（带图标旋转+文字上移） -->
        <div class="social-links">
          <a href="https://github.com/gaoyuxuan" target="_blank" class="social-link">
            <i class="social-icon">⛄</i>
            <span class="social-text">GitHub: @gaoyuxuan</span>
          </a>
          <a href="https://gitee.com/gaoyuxuan" target="_blank" class="social-link">
            <i class="social-icon">🎿</i>
            <span class="social-text">Gitee: @gaoyuxuan</span>
          </a>
        </div>
      </div>
      <!-- 版权信息（带渐变色动画） -->
      <div class="footer-bottom">
        <p class="copyright-text">© 2026 高宇轩的技术博客 | 保留所有权利</p>
      </div>
    </footer>

    <!-- 微信二维码弹窗 -->
    <div class="qr-modal-mask" v-if="showQrModal" @click="closeQrModal">
      <div class="qr-modal-content" @click.stop>
        <button class="qr-modal-close" @click="closeQrModal">×</button>
        <div class="qr-modal-header">
          <h3>扫码添加我的微信</h3>
          <p>备注：技术交流，我会尽快通过~</p>
        </div>
        <div class="qr-modal-body">
          <img
              src="../../assets/images/wechat-qrcode.jpg"
              alt="微信二维码"
              class="qr-modal-img"
              onerror="this.src='https://via.placeholder.com/200/ffffff/0a1929?text=微信二维码'"
          >
        </div>
        <div class="qr-modal-footer">
          <p>也可以通过邮箱联系我：3379435334@qq.com</p>
        </div>
      </div>
    </div>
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

    //跳转到我的资源页面
    const toResource = () => {
      router.push({ name: 'MyResources' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转资源失败:', err)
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

    // 微信二维码弹窗状态
    const showQrModal = ref(false)

    // 切换二维码弹窗显示/隐藏
    const toggleQrModal = () => {
      showQrModal.value = !showQrModal.value
      // 弹窗显示时禁止页面滚动，隐藏时恢复
      if (showQrModal.value) {
        document.body.style.overflow = 'hidden'
      } else {
        document.body.style.overflow = ''
      }
    }

    // 关闭二维码弹窗
    const closeQrModal = () => {
      showQrModal.value = false
      document.body.style.overflow = ''
    }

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

      if (dog.value) {
        dog.value.removeEventListener('mouseenter', handleDogHover)
        dog.value.removeEventListener('click', handleDogClick)
      }
    })

    // 组件激活/失活时处理滚动监听
    onActivated(() => {})
    onDeactivated(() => {})

    return {
      snowCanvas,
      tomyblog,
      toSkillPage,
      toResource,
      boneElement,
      dog,
      dogStatus,
      showQrModal,
      toggleQrModal,
      closeQrModal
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
  cursor: none !important; /* 全局雪花鼠标 */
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

/* 雪花鼠标样式 - 提高z-index */
.snow-cursor {
  position: fixed;
  top: 0;
  left: 0;
  font-size: 24px;
  pointer-events: none;
  z-index: 1000000; /* 改为比弹窗更高的层级 */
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
  padding: 0 20px; /* 缩小导航栏内边距 */
  max-width: 1400px; /* 缩小导航栏最大宽度 */
}
.nav-left {
  font-size: 18px; /* 缩小导航栏左侧文字 */
  font-weight: bold;
  color: #fff;
}
.nav-right {
  display: flex;
  align-items: center;
  gap: 25px; /* 缩小导航栏右侧间距 */
}
.nav-item {
  color: #ccc;
  text-decoration: none;
  font-size: 14px; /* 缩小导航栏选项文字 */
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

/* 主内容区域 - 调整尺寸和底部内边距 */
.main-content {
  padding-top: 80px;
  width: 100%;
  max-width: 1600px; /* 缩小主内容最大宽度 */
  margin: 0 auto;
  padding-bottom: 80px; /* 增加底部内边距，给底部栏留出空间 */
  position: relative;
  z-index: 1;
}

/* 背景容器 - 三列对称布局 */
.bg-container {
  width: 100%;
  display: flex;
  gap: 25px; /* 缩小列间距 */
  justify-content:space-between;
  padding: 15px 10px; /* 缩小内边距 */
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
  gap: 20px; /* 缩小左中容器间距 */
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

/* 左侧个人信息卡片 - 缩小宽度 */
.profile-card.sticky-card {
  width: 280px; /* 缩小左侧卡片宽度 */
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  position: sticky;
  top: 20px;
  align-self: flex-start;
  overflow: hidden;
  flex-shrink: 0;
  transition: all 0.3s ease;
  margin-right: 50px;
  border: 1px solid rgba(255, 107, 139, 0.2);
}
.profile-card-inner {
  padding: 5px 10px; /* 缩小左侧卡片内边距 */
  display: flex;
  flex-direction: column;
  gap: 40px; /* 缩小左侧卡片内部间距 */
  position: relative;
  z-index: 2;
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
  pointer-events: none;
  z-index: 1;
}
.profile-card:hover::after {
  opacity: 1;
}

/* 头像区域 - 缩小尺寸 */
.avatar-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}
.avatar {
  width: 80px; /* 缩小头像尺寸 */
  height: 80px;
  border-radius: 50%;
  object-fit: cover;
  border: 3px solid #ff6b8b;
}
.profile-name {
  font-size: 16px; /* 缩小姓名文字 */
  font-weight: bold;
}
.profile-desc {
  font-size: 13px; /* 缩小描述文字 */
  color: #ccc;
}
.profile-icons {
  display: flex;
  gap: 12px;
  margin-top: 5px;
  font-size: 14px;
}

/* 个人信息列表 - 缩小间距 */
.profile-info {
  display: flex;
  flex-direction: column;
  gap: 12px;
  padding: 0 5px;
}
.info-item {
  display: flex;
  justify-content: space-between;
  font-size: 13px; /* 缩小信息文字 */
  flex-wrap: wrap;
  gap: 5px;
}
.info-item .label {
  color: #ccc;
}
.info-item .value {
  font-weight: 500;
}

/* 联系按钮 - 缩小尺寸 */
.contact-btn {
  width: 90%;
  height: 36px; /* 缩小按钮高度 */
  margin: 0 auto;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 20px;
  font-size: 14px; /* 缩小按钮文字 */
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

/* 小狗容器 - 缩小尺寸 */
.dog-container {
  width: 100%;
  height: 90px; /* 缩小小狗容器高度 */
  margin-top: 10px;
  text-align: center;
  z-index: 3;
  overflow: visible;
}
.dog {
  display: inline-block;
  position: relative;
  width: 70px; /* 缩小小狗图片尺寸 */
  height: 70px;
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
  font-size: 11px; /* 缩小小狗状态文字 */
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
  padding: 15px 15px; /* 缩小中间内容内边距 */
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

/* 欢迎区域 - 缩小尺寸 */
.welcome-box {
  margin-bottom: 30px;
}
.welcome-text h1 {
  font-size: 60px; /* 缩小欢迎文字 */
  color: #fff;
  margin-bottom: 10px;
  position: relative;
  transition: all 0.5s ease;
}
.welcome-text h2 {
  font-size: 38px; /* 缩小欢迎文字 */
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

/* 了解一下按钮 - 缩小尺寸 */
.know-more-btn {
  margin-top: 20px;
  padding: 7px 18px; /* 缩小按钮内边距 */
  background-color: transparent;
  border: 1px solid #fff;
  color: #fff;
  border-radius: 20px;
  cursor: none !important;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  font-size: 14px; /* 缩小按钮文字 */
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

/* 统计卡片容器 - 缩小间距 */
.stats-container {
  display: flex;
  gap: 15px;
  margin-top: 20px;
  flex-wrap: wrap;
  justify-content: flex-start;
}
.stat-card {
  flex: 1 1 calc(20% - 15px);
  min-width: 120px; /* 缩小统计卡片最小宽度 */
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 20px 15px; /* 缩小统计卡片内边距 */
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
  font-size: 28px; /* 缩小统计数字 */
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 8px;
}
.stat-desc {
  font-size: 13px; /* 缩小统计描述 */
  color: #ccc;
}

/* 故事模块容器 - 保留 */
.stories-wrapper {
  width: 100%;
}

/* 故事区域 - 缩小间距 */
.story-section {
  margin-top: 30px;
  width: 100%;
}
.section-header {
  font-size: 20px; /* 缩小故事标题 */
  font-weight: bold;
  margin-bottom: 12px;
  position: relative;
  padding-bottom: 6px;
}
.section-header::after {
  content: "";
  position: absolute;
  bottom: 0;
  left: 0;
  width: 80px; /* 缩小下划线长度 */
  height: 3px;
  background-color: #ff6b8b;
}
.section-num {
  color: #ccc;
  font-size: 16px; /* 缩小故事序号 */
  margin-left: 10px;
}
.story-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 20px; /* 缩小故事卡片内边距 */
  font-size: 14px; /* 缩小故事文字 */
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

/* 右侧侧边栏 - 完整动画效果（和左侧卡片一致） */
.blog-sidebar.sticky-sidebar {
  width: 280px; /* 缩小右侧侧边栏宽度 */
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  position: sticky;
  top: 20px;
  align-self: flex-start;
  overflow: hidden;
  flex-shrink: 0;
  transition: all 0.3s ease;
  margin-left: 50px;
  border: 1px solid rgba(255, 107, 139, 0.2); /* 和左侧卡片一致的边框 */
}

/* 右侧侧边栏悬浮动画 */
.blog-sidebar.sticky-sidebar:hover {
  transform: translateY(-5px); /* 向上浮动，和左侧一致 */
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3); /* 增强阴影，和左侧一致 */
}

/* 右侧侧边栏渐变遮罩 */
.blog-sidebar.sticky-sidebar::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.2), rgba(10, 25, 41, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
  pointer-events: none;
  z-index: 1;
}

/* 悬浮时显示渐变遮罩 */
.blog-sidebar.sticky-sidebar:hover::after {
  opacity: 1;
}

/* 确保侧边栏内容在遮罩上层 */
.sidebar-inner {
  padding: 20px 15px; /* 缩小侧边栏内边距 */
  display: flex;
  flex-direction: column;
  gap: 20px; /* 缩小侧边栏内部间距 */
  position: relative; /* 新增 */
  z-index: 2; /* 确保内容在遮罩上层 */
}

/* 侧边栏模块样式 */
.sidebar-module {
  width: 100%;
  transition: all 0.3s ease;
}
.module-title {
  font-size: 16px; /* 缩小模块标题 */
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px solid rgba(255, 107, 139, 0.3);
}
/* 最近文章列表 - 缩小间距 */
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
  font-size: 13px; /* 缩小文章链接文字 */
  transition: color 0.3s ease;
}
.article-link:hover {
  color: #ff6b8b;
}
.article-date {
  font-size: 11px; /* 缩小文章日期 */
  color: #ccc;
}
/* 访客量统计 - 缩小间距 */
.visitor-stats {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.stats-item {
  display: flex;
  justify-content: space-between;
  font-size: 13px; /* 缩小统计文字 */
}
.stats-label {
  color: #ccc;
}
.stats-value {
  color: #ffd700;
  font-weight: bold;
  font-size: 14px; /* 缩小统计数值 */
}

/* 统一风格的底部栏样式 */
.custom-footer {
  width: 100%;
  background-color: #0a1929;
  border-top: 1px solid rgba(255, 107, 139, 0.3);
  padding: 15px 20px;
  position: relative;
  z-index: 2;
  transition: all 0.3s ease;
  max-width: 1600px;
  margin: 0 auto;
}

/* 顶部区域 */
.footer-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  padding-bottom: 10px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

/* 最后更新容器 - 带悬停高亮 */
.update-container {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 5px 10px;
  border-radius: 6px;
  transition: all 0.3s ease;
}
.update-container:hover {
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(116, 192, 252, 0.15));
  transform: translateY(-2px);
}
.update-icon {
  font-size: 16px;
  color: #f8c687;
  transition: transform 0.3s ease;
}
.update-container:hover .update-icon {
  transform: rotate(15deg);
}
.update-time {
  color: #f8c687;
  font-size: 14px;
  transition: color 0.3s ease;
}
.update-container:hover .update-time {
  color: #fff;
}

/* 社交链接 - 带图标旋转+文字上移 */
.social-links {
  display: flex;
  gap: 20px;
}
.social-link {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #ccc;
  text-decoration: none;
  font-size: 14px;
  padding: 5px 10px;
  border-radius: 6px;
  transition: all 0.3s ease;
}
.social-link:hover {
  color:  #b3e5fc;
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(116, 192, 252, 0.15));
  transform: translateY(-2px);
}
.social-icon {
  font-size: 16px;
  transition: transform 0.3s ease;
}
.social-link:hover .social-icon {
  transform: rotate(360deg); /* 旋转动画 */
}
.social-text {
  transition: transform 0.3s ease;
}
.social-link:hover .social-text {
  transform: translateY(-2px); /* 文字上移 */
}

/* 底部版权 - 渐变色动画 */
.footer-bottom {
  text-align: center;
  padding-top: 10px;
}
.copyright-text {
  background: linear-gradient(90deg, #ff6b8b, #74c0fc, #ffd700);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  background-size: 200% auto;
  animation: gradientShift 3s ease infinite;
  font-size: 12px;
}
@keyframes gradientShift {
  0% { background-position: 0% 50%; }
  50% { background-position: 100% 50%; }
  100% { background-position: 0% 50%; }
}

/* 微信二维码弹窗样式 - 继承全局雪花鼠标 */
.qr-modal-mask {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background-color: rgba(10, 25, 41, 0.85);
  backdrop-filter: blur(8px);
  z-index: 999999;
  display: flex;
  align-items: center;
  justify-content: center;
  animation: fadeIn 0.3s ease;
}

.qr-modal-content {
  background-color: rgba(17, 40, 65, 0.95);
  border-radius: 15px;
  padding: 30px;
  width: 100%;
  max-width: 320px;
  border: 2px solid #ff6b8b;
  box-shadow: 0 10px 30px rgba(255, 107, 139, 0.4);
  animation: scaleIn 0.3s ease;
  position: relative;
}

/* 恢复最初的关闭按钮样式 */
.qr-modal-close {
  position: absolute;
  top: 15px;
  right: 15px;
  background: transparent;
  border: none;
  color: #ccc;
  font-size: 24px;
  transition: all 0.2s ease;
  width: 30px;
  height: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.qr-modal-close:hover {
  color: #ff6b8b;
  transform: scale(1.1);
}

.qr-modal-header {
  text-align: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid rgba(255, 107, 139, 0.2);
}

.qr-modal-header h3 {
  font-size: 20px;
  color: #fff;
  margin-bottom: 5px;
}

.qr-modal-header p {
  font-size: 14px;
  color: #f8c687;
}

.qr-modal-body {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.qr-modal-img {
  width: 200px;
  height: 200px;
  border-radius: 10px;
  border: 2px solid #ff6b8b;
  box-shadow: 0 4px 12px rgba(255, 107, 139, 0.3);
}

.qr-modal-footer {
  text-align: center;
  padding-top: 15px;
  border-top: 1px solid rgba(255, 107, 139, 0.2);
}

.qr-modal-footer p {
  font-size: 14px;
  color: #ccc;
  line-height: 1.6;
}

/* 弹窗动画保持不变 */
@keyframes fadeIn {
  from { opacity: 0; }
  to { opacity: 1; }
}

@keyframes scaleIn {
  from { transform: scale(0.9); opacity: 0; }
  to { transform: scale(1); opacity: 1; }
}

/* 响应式适配 */
@media (max-width: 768px) {
  /* 底部栏响应式 */
  .footer-top {
    flex-direction: column;
    gap: 10px;
    text-align: center;
  }
  .social-links {
    flex-direction: column;
    gap: 10px;
    width: 100%;
  }
  .social-link {
    justify-content: center;
  }

  /* 弹窗响应式 */
  .qr-modal-content {
    max-width: 280px;
    padding: 20px;
  }
  .qr-modal-img {
    width: 180px;
    height: 180px;
  }
  .qr-modal-close {
    width: 25px;
    height: 25px;
    font-size: 20px;
  }
}

@media (max-width: 576px) {
  /* 底部栏响应式 */
  .update-container {
    width: 100%;
    justify-content: center;
  }

  /* 弹窗响应式 */
  .qr-modal-content {
    max-width: 250px;
    padding: 15px;
  }
  .qr-modal-img {
    width: 160px;
    height: 160px;
  }
  .qr-modal-close {
    width: 20px;
    height: 20px;
    font-size: 18px;
  }
}
</style>