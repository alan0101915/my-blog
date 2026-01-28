<template>
  <div class="home-page">
    <!-- 在home-page根节点下新增 -->
    <!-- 新增：背景容器（专门放渐变圆，确保在最底层） -->
    <div class="fixed-bg-container">
    <div class="bg-shape bg-shape-1"></div>
    <div class="bg-shape bg-shape-2"></div>
    </div>
    <!-- 糖果鼠标组件 -->
    <div ref="boneElement" class="candy-cursor"></div>

    <!-- 糖果拖尾容器 -->
    <div class="candy-trail-container" id="snow-trail-container"></div>
    <!-- 背景图案容器 -->
    <div class="bg-patterns-container">
      <!-- 云朵（12个，用emoji） -->
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>
      <div class="bg-pattern cloud">☁️</div>

      <!-- 海豚（12个，用emoji） -->
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>
      <div class="bg-pattern star">🐬</div>

      <!-- 爱心（8个，用emoji） -->
      <div class="bg-pattern heart">❤️</div>
      <div class="bg-pattern heart">❤️</div>
      <div class="bg-pattern heart">❤️</div>
      <div class="bg-pattern heart">❤️</div>
      <div class="bg-pattern heart">❤️</div>
      <div class="bg-pattern heart">❤️</div>
      <div class="bg-pattern heart">❤️</div>
      <div class="bg-pattern heart">❤️</div>

      <!-- 月亮（9个，用emoji） -->
      <div class="bg-pattern moon">🌙</div>
      <div class="bg-pattern moon">🌙</div>
      <div class="bg-pattern moon">🌙</div>
      <div class="bg-pattern moon">🌙</div>
      <div class="bg-pattern moon">🌙</div>
      <div class="bg-pattern moon">🌙</div>
      <div class="bg-pattern moon">🌙</div>
      <div class="bg-pattern moon">🌙</div>
      <div class="bg-pattern moon">🌙</div>

      <!-- 新增到bg-patterns-container中 -->
      <div class="bg-pattern bubble">🫧</div>
      <div class="bg-pattern bubble">🫧</div>
      <div class="bg-pattern bubble">🫧</div>
      <div class="bg-pattern bubble">🫧</div>
      <div class="bg-pattern bubble">🫧</div>
    </div>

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


    <!-- 主内容区域 - 添加入场动画类 -->
    <main class="main-content enter-animation">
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
                      onerror="this.src='https://via.placeholder.com/80/ffc2d1/ffffff?text=小狗'"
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
              onerror="this.src='https://via.placeholder.com/200/ffffff/ff6b8b?text=微信二维码'"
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

// 糖果鼠标核心逻辑（无需外部工具类，内置实现）
class CandyMouse {
  constructor(options = {}) {
    this.config = {
      element: null,
      speed: 0.2, // 原0.18 → 提高跟随速度
      size: 24,
      trailLength: 6, // 原10 → 减少拖尾长度
      trailSize: 8,
      colors: [
        '#ff6b8b', '#ff87a2', '#ffc2d1', '#ffd6e0', '#fff8f9'
      ],
      ...options
    }


    this.position = { x: 0, y: 0 }
    this.targetPosition = { x: 0, y: 0 }
    this.trailParticles = []
    this.animationFrame = null
    this.trailContainer = document.getElementById('snow-trail-container')

  }

  // 初始化糖果鼠标
  init() {
    if (!this.config.element) return
    // 新增：初始化鼠标位置到视口中心（解决初始在左上角问题）
    const centerX = window.innerWidth / 2 - this.config.size / 2
    const centerY = window.innerHeight / 2 - this.config.size / 2
    this.position.x = centerX
    this.targetPosition.x = centerX
    this.position.y = centerY
    this.targetPosition.y = centerY
    this.config.element.style.left = `${centerX}px`
    this.config.element.style.top = `${centerY}px`

    // 设置基础样式
    this.setBaseStyle()

    // 监听鼠标移动
    document.addEventListener('mousemove', this.handleMouseMove.bind(this))

    // 监听鼠标点击
    document.addEventListener('click', this.handleClick.bind(this))

    // 启动动画
    this.animate()
  }

  // 设置糖果鼠标基础样式
  setBaseStyle() {
    const el = this.config.element
    el.style.position = 'fixed'
    el.style.top = '0'
    el.style.left = '0'
    el.style.width = `${this.config.size}px`
    el.style.height = `${this.config.size}px`
    // 星星形状（clip-path）
    el.style.clipPath = 'polygon(50% 0%, 61% 35%, 98% 35%, 68% 57%, 79% 91%, 50% 70%, 21% 91%, 32% 57%, 2% 35%, 39% 35%)'
    el.style.background = `radial-gradient(circle at center, #fff689, #ffeb3b)` // 黄色星星
    el.style.boxShadow = `0 0 15px rgba(255, 230, 129, 0.8)`
    el.style.pointerEvents = 'none'
    el.style.zIndex = '9999999'
    el.style.transition = 'transform 0.1s ease, filter 0.2s ease'
    el.style.transformOrigin = 'center'
    el.style.opacity = '0.95'
    el.style.display = 'block'
  }

  // 处理鼠标移动
  handleMouseMove(e) {
    this.targetPosition.x = e.clientX - this.config.size / 2
    this.targetPosition.y = e.clientY - this.config.size / 2

    // 创建拖尾粒子
    this.createTrailParticle(e.clientX, e.clientY)
  }

  // 创建拖尾粒子
  createTrailParticle(x, y) {
    if (this.trailParticles.length >= this.config.trailLength) {
      const oldParticle = this.trailParticles.shift()
      if (oldParticle && oldParticle.parentNode) {
        oldParticle.parentNode.removeChild(oldParticle)
      }
    }

    // 创建新粒子
    const particle = document.createElement('div')
    const randomColor = this.config.colors[Math.floor(Math.random() * this.config.colors.length)]
    const size = this.config.trailSize - Math.random() * 4

    particle.style.position = 'absolute'
    particle.style.width = `${size}px`
    particle.style.height = `${size}px`
    particle.style.borderRadius = '50%'
    particle.style.background = randomColor
    particle.style.left = `${x - size/2}px`
    particle.style.top = `${y - size/2}px`
    particle.style.opacity = '0.8'
    particle.style.pointerEvents = 'none'
    particle.style.filter = `drop-shadow(0 2px 4px rgba(255, 107, 139, 0.3))`
    particle.style.transition = 'opacity 0.8s ease, transform 0.8s ease'
    particle.style.zIndex = '9999998' // 新增：拖尾粒子层级（比糖果鼠标低一点，但高于弹窗）

    // 添加到容器
    this.trailContainer.appendChild(particle)
    this.trailParticles.push(particle)

    // 粒子消失动画
    setTimeout(() => {
      particle.style.opacity = '0'
      particle.style.transform = `scale(0.5) translate(${Math.random() * 10 - 5}px, ${Math.random() * 10 - 5}px)`

      // 移除粒子
      setTimeout(() => {
        if (particle.parentNode) {
          particle.parentNode.removeChild(particle)
          const index = this.trailParticles.indexOf(particle)
          if (index > -1) {
            this.trailParticles.splice(index, 1)
          }
        }
      }, 800)
    }, 100)
  }

  // 创建爱心粒子（新增方法）
  createHeartParticles(x, y) {
    const heartCount = 12; // 每次点击生成12个爱心
    const centerX = x;
    const centerY = y;

    for (let i = 0; i < heartCount; i++) {
      // 创建爱心元素
      const heart = document.createElement('div');

      // 随机属性
      const angle = (i / heartCount) * Math.PI * 2; // 圆周分布
      const distance = 55 + Math.random() * 85; // 扩散距离
      const size = 8 + Math.random() * 6; // 爱心大小
      const color = this.config.colors[Math.floor(Math.random() * this.config.colors.length)];
      const rotation = Math.random() * 360; // 随机旋转角度

      // 计算最终位置
      const finalX = centerX + Math.cos(angle) * distance;
      const finalY = centerY + Math.sin(angle) * distance;

      // 设置爱心样式
      heart.style.position = 'absolute';
      heart.style.width = `${size}px`;
      heart.style.height = `${size}px`;
      heart.style.left = `${centerX}px`;
      heart.style.top = `${centerY}px`;
      heart.style.opacity = '1';
      heart.style.pointerEvents = 'none';
      heart.style.zIndex = '9998';
      heart.style.zIndex = '9999998'; // 关键修改：爱心粒子层级提升
      heart.style.transition = `all 0.8s cubic-bezier(0.17, 0.67, 0.83, 0.67)`;

      // 爱心形状（使用CSS实现）
      heart.style.background = color;
      heart.style.transform = `rotate(45deg)`;
      heart.style.borderRadius = '50% 50% 0';

      // 伪元素实现完整爱心（需要添加样式）
      heart.classList.add('heart-particle');

      // 添加到容器
      this.trailContainer.appendChild(heart);

      // 触发动画（延迟一帧确保样式生效）
      setTimeout(() => {
        heart.style.left = `${finalX}px`;
        heart.style.top = `${finalY}px`;
        heart.style.opacity = '0';
        heart.style.transform = `rotate(${rotation}deg) scale(0.5)`;
      }, 10);

      // 动画结束后移除
      setTimeout(() => {
        if (heart.parentNode) {
          heart.parentNode.removeChild(heart);
        }
      }, 800);
    }
  }

  // 处理鼠标点击（修改后的方法）
  handleClick(e) {
    const el = this.config.element;
    // 保留轻微的缩放效果作为反馈
    el.style.transform = 'scale(1.1)';
    el.style.filter = 'drop-shadow(0 0 15px rgba(255, 107, 139, 0.6))';

    // 生成爱心粒子
    this.createHeartParticles(e.clientX, e.clientY);

    // 恢复原始状态
    setTimeout(() => {
      el.style.transform = 'scale(1)';
      el.style.filter = 'drop-shadow(0 4px 12px rgba(255, 107, 139, 0.4))';
    }, 200);
  }

  // 动画循环
  animate() {
    // 优化后的插值算法：更丝滑的跟随（保留你的speed参数，仅优化计算）
    const dx = this.targetPosition.x - this.position.x;
    const dy = this.targetPosition.y - this.position.y;
    // 增加最小移动值，避免低速时卡顿
    this.position.x += dx * this.config.speed + (dx > 0 ? 0.5 : -0.5) * 0.1;
    this.position.y += dy * this.config.speed + (dy > 0 ? 0.5 : -0.5) * 0.1;

    // 更新位置（原有代码不变）
    if (this.config.element) {
      this.config.element.style.left = `${this.position.x}px`
      this.config.element.style.top = `${this.position.y}px`
    }

    this.animationFrame = requestAnimationFrame(this.animate.bind(this))
  }

  // 销毁糖果鼠标
  destroy() {
    cancelAnimationFrame(this.animationFrame)

    // 清除拖尾粒子
    this.trailParticles.forEach(particle => {
      if (particle.parentNode) {
        particle.parentNode.removeChild(particle)
      }
    })
    this.trailParticles = []

    // 移除事件监听
    document.removeEventListener('mousemove', this.handleMouseMove.bind(this))
    document.removeEventListener('click', this.handleClick.bind(this))
  }
}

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

    // 糖果鼠标相关
    const boneElement = ref(null)
    let candyMouseInstance = null // 糖果鼠标实例

    // 小狗动画相关（完全保留原代码）
    const dog = ref(null)
    const dogStatus = ref("小狗正在摇尾巴～")
    let dogAnimId = null
    let animState = 0
    let lastStateChange = Date.now()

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

    // 小狗待机动画集合（完全保留原代码）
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

    // 执行小狗动画（完全保留原代码）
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

    // 小狗hover交互（完全保留原代码）
    const handleDogHover = () => {
      animState = 1
      lastStateChange = Date.now()
      if (dog.value) {
        dog.value.style.filter = "drop-shadow(0 0 10px #ffd700) brightness(1.2)"
        dogStatus.value = "小狗看到你啦～😜"
        setTimeout(() => {
          if (dog.value) {
            dog.value.style.filter = "drop-shadow(0 3px 8px rgba(255, 194, 209, 0.8))"
          }
        }, 2000)
      }
    }

    // 小狗点击交互（完全保留原代码）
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

    // 挂载生命周期
    onMounted(() => {
      // 初始化糖果鼠标（核心修改）
      if (boneElement.value) {
        candyMouseInstance = new CandyMouse({
          element: boneElement.value,
          size: 24, // 糖果大小
          speed: 0.3, // 跟随速度
          trailLength: 6, // 拖尾长度
          trailSize: 8, // 拖尾粒子大小
          colors: ['#fff3b9', '#87ffbb', '#ffc2d1', '#d6ffff', '#fff8f9'] // 粉色主题配色
        })
        candyMouseInstance.init()
      }

      // 初始化小狗动画（完全保留原代码）
      if (dog.value) {
        dog.value.addEventListener('mouseenter', handleDogHover)
        dog.value.addEventListener('click', handleDogClick)
        animateDog()
      }
// 故事文本逐字渐显
      // 优化后（仅减少定时器和DOM操作频率，逻辑完全不变）
      const storyText = document.querySelector('.story-card p');
      if (storyText) {
        const text = storyText.textContent;
        storyText.innerHTML = '';
        let html = ''; // 先拼接字符串，再一次性插入DOM
        [...text].forEach((char, index) => {
          html += `<span style="opacity:0; transition:opacity 0.3s ease ${index * 0.04}s">${char}</span>`;
        });
        storyText.innerHTML = html;
        // 一次性触发所有文字显示，避免大量setTimeout
        setTimeout(() => {
          const spans = storyText.querySelectorAll('span');
          spans.forEach(span => span.style.opacity = '1');
        }, 100);
      }

    }) // ✅ 修复：补充了缺失的闭合大括号

    // 卸载生命周期
    onUnmounted(() => {
      // 销毁糖果鼠标
      if (candyMouseInstance) {
        candyMouseInstance.destroy()
        candyMouseInstance = null
      }

      // 清除动画帧（完全保留原代码）
      if (dogAnimId) cancelAnimationFrame(dogAnimId)

      // 移除事件监听（完全保留原代码）
      if (dog.value) {
        dog.value.removeEventListener('mouseenter', handleDogHover)
        dog.value.removeEventListener('click', handleDogClick)
      }
    })

    // 组件激活/失活时处理滚动监听
    onActivated(() => {})
    onDeactivated(() => {})

    return {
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

<style>
/* 全局隐藏原生鼠标，仅显示糖果鼠标 */
:root, body, html, * {
  cursor: none !important;
}

/* 爱心粒子样式（新增） */
.heart-particle {
  position: absolute;
  transform: rotate(45deg);
  pointer-events: none;
}
.heart-particle::before,
.heart-particle::after {
  content: '';
  position: absolute;
  width: 100%;
  height: 100%;
  background: inherit;
  border-radius: 50%;
}
.heart-particle::before {
  top: -50%;
  left: 0;
}
.heart-particle::after {
  top: 0;
  left: -50%;
}
/* 背景图案容器（核心修复：层级改为-1，确保在最底层） */
/* 背景图案容器 */
.bg-patterns-container {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  pointer-events: none;
  z-index: 1;
  overflow: hidden;
}

/* 通用图案样式 */
.bg-pattern {
  position: absolute;
  font-size: 24px;
  opacity: 0.8;
  animation: float 12s ease-in-out infinite alternate;
  will-change: transform; /* 新增：告诉浏览器优化动画，减少卡顿 */
}

/* 云朵样式（12个，均匀分布） */
.bg-pattern.cloud {
  font-size: 40px;
  color: #d6ffff;
  text-shadow: 0 0 10px rgba(255, 255, 255, 0.8);
}


/* 蓝色鲸鱼/海豚样式 */
.bg-pattern.star {
  font-size: 20px;
  color: #91f3f3; /* 浅蓝（和你卡片边框同色） */
  text-shadow: 0 0 8px rgba(145, 243, 243, 0.9);
}

/* 爱心样式 */
.bg-pattern.heart {
  font-size: 22px;
  color: #ff6b8b;
  text-shadow: 0 0 8px rgba(255, 107, 139, 0.7);
}

/* 月亮样式 */
.bg-pattern.moon {
  font-size: 30px;
  color: #fff3b9;
  text-shadow: 0 0 8px rgba(255, 243, 185, 0.8);
}
.bg-pattern.bubble {
  font-size: 22px;
  color: #b3f0ff; /* 浅天蓝色 */
  text-shadow: 0 0 8px rgba(179, 240, 255, 0.8);
  animation: bubbleFloat 22s ease-in-out infinite;
  opacity: 0.7;
}
/* 修改固定背景容器的层级（确保在最底层） */
.fixed-bg-container {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  pointer-events: none; /* 鼠标事件穿透，不影响页面交互 */
  z-index: -2; /* 层级设为-2，比之前的-1更低，确保在所有内容之下 */
  overflow: hidden; /* 避免圆超出页面 */
}

/* 左上角圆：固定在左上角，部分超出页面 */
.bg-shape-1 {
  top: -200px;
  left: -200px;
  width: 500px;
  height: 500px;
}

/* 修改渐变圆的样式 - 移除透明度，调整层级 */
.bg-shape {
  position: fixed;
  border-radius: 50%;
  /* 改为纯纯色（无渐变），彻底移除透明/渐变效果 */
  background: #91f3f3; /* 左上角圆：纯浅蓝 */
  pointer-events: none;
  z-index: -1; /* 确保在所有内容之下 */
}

.bg-shape-2 {
  bottom: -200px;
  right: -200px;
  width: 500px;
  height: 500px;
  background: #fff3b9; /* 右下角圆：纯浅黄 */
}

/* 所有图案的定位（重新调整，确保均匀分布且无重叠） */
/* 云朵定位 - 分散在页面上半部分和边缘，避免密集 */
.bg-pattern.cloud:nth-child(1) { top: 5%; left: 5%; animation-delay: 0s; }
.bg-pattern.cloud:nth-child(2) { top: 15%; left: 20%; animation-delay: 1s; }
.bg-pattern.cloud:nth-child(3) { top: 25%; left: 35%; animation-delay: 2s; }
.bg-pattern.cloud:nth-child(4) { top: 10%; left: 50%; animation-delay: 3s; }
.bg-pattern.cloud:nth-child(5) { top: 20%; left: 65%; animation-delay: 4s; }
.bg-pattern.cloud:nth-child(6) { top: 30%; left: 80%; animation-delay: 5s; }
.bg-pattern.cloud:nth-child(7) { top: 35%; left: 90%; animation-delay: 6s; }
.bg-pattern.cloud:nth-child(8) { top: 60%; left: 10%; animation-delay: 7s; }
.bg-pattern.cloud:nth-child(9) { top: 70%; left: 25%; animation-delay: 8s; }
.bg-pattern.cloud:nth-child(10) { top: 80%; left: 40%; animation-delay: 9s; }
.bg-pattern.cloud:nth-child(11) { top: 85%; left: 70%; animation-delay: 10s; }
.bg-pattern.cloud:nth-child(12) { top: 75%; left: 85%; animation-delay: 11s; }

/* 海豚定位 - 填充云朵之间的空隙，主要分布在页面中下部 */
.bg-pattern.star:nth-child(13) { top: 40%; left: 10%; animation-delay: 0.5s; }
.bg-pattern.star:nth-child(14) { top: 45%; left: 25%; animation-delay: 1.5s; }
.bg-pattern.star:nth-child(15) { top: 50%; left: 40%; animation-delay: 2.5s; }
.bg-pattern.star:nth-child(16) { top: 55%; left: 55%; animation-delay: 3.5s; }
.bg-pattern.star:nth-child(17) { top: 60%; left: 70%; animation-delay: 4.5s; }
.bg-pattern.star:nth-child(18) { top: 65%; left: 85%; animation-delay: 5.5s; }
.bg-pattern.star:nth-child(19) { top: 10%; left: 85%; animation-delay: 6.5s; }
.bg-pattern.star:nth-child(20) { top: 70%; left: 5%; animation-delay: 7.5s; }
.bg-pattern.star:nth-child(21) { top: 25%; left: 90%; animation-delay: 8.5s; }
.bg-pattern.star:nth-child(22) { top: 80%; left: 55%; animation-delay: 9.5s; }
.bg-pattern.star:nth-child(23) { top: 90%; left: 30%; animation-delay: 10.5s; }
.bg-pattern.star:nth-child(24) { top: 40%; left: 90%; animation-delay: 11.5s; }

/* 爱心定位 - 小尺寸，填充最细的空隙，分布更分散 */
.bg-pattern.heart:nth-child(25) { top: 18%; left: 8%; animation-delay: 0.3s; }
.bg-pattern.heart:nth-child(26) { top: 38%; left: 50%; animation-delay: 1.8s; }
.bg-pattern.heart:nth-child(27) { top: 58%; left: 20%; animation-delay: 3.3s; }
.bg-pattern.heart:nth-child(28) { top: 78%; left: 60%; animation-delay: 4.8s; }
.bg-pattern.heart:nth-child(29) { top: 90%; left: 80%; animation-delay: 6.3s; }
.bg-pattern.heart:nth-child(30) { top: 8%; left: 40%; animation-delay: 7.8s; }
.bg-pattern.heart:nth-child(31) { top: 48%; left: 75%; animation-delay: 9.3s; }
.bg-pattern.heart:nth-child(32) { top: 88%; left: 15%; animation-delay: 10.8s; }

/* 月亮定位 - 大尺寸，分布在页面四角和中部稀疏区域 */
.bg-pattern.moon:nth-child(33) { top: 12%; left: 90%; animation-delay: 1s; }
.bg-pattern.moon:nth-child(34) { top: 32%; left: 5%; animation-delay: 2.5s; }
.bg-pattern.moon:nth-child(35) { top: 52%; left: 85%; animation-delay: 4s; }
.bg-pattern.moon:nth-child(36) { top: 72%; left: 45%; animation-delay: 5.5s; }
.bg-pattern.moon:nth-child(37) { top: 92%; left: 60%; animation-delay: 7s; }
.bg-pattern.moon:nth-child(38) { top: 22%; left: 58%; animation-delay: 8.5s; }
.bg-pattern.moon:nth-child(39) { top: 42%; left: 30%; animation-delay: 10s; }
.bg-pattern.moon:nth-child(40) { top: 68%; left: 15%; animation-delay: 11.5s; }
.bg-pattern.moon:nth-child(41) { top: 82%; left: 75%; animation-delay: 0.8s; }

/* 定位 */
.bg-pattern.bubble:nth-child(42) { top: 0; left: 12%; animation-delay: 0s; }
.bg-pattern.bubble:nth-child(43) { top: 0; left: 35%; animation-delay: 3s; }
.bg-pattern.bubble:nth-child(44) { top: 0; left: 60%; animation-delay: 1s; }
.bg-pattern.bubble:nth-child(45) { top: 0; left: 85%; animation-delay: 4s; }

@keyframes float {
  0% {
    transform: translateY(0) rotate(0deg);
  }
  100% {
    /* 简化为固定的水平偏移，避免 random() 语法问题 */
    transform: translateY(-30px) translateX(5px) rotate(15deg);
  }
}
/* 星星飘落动画（带闪烁效果） */
/* 动画（上浮+左右摇摆，模拟气泡） */
@keyframes bubbleFloat {
  0% { transform: translateY(100vh) scale(0.8); opacity: 0; }
  50% { transform: translateY(50vh) scale(1.1); opacity: 0.8; }
  100% { transform: translateY(0) scale(0.7); opacity: 0; }
}
/* 为不同图案设置不同的动画时长，避免同步运动 */
.bg-pattern.cloud { animation-duration: 15s; }
.bg-pattern.star { animation-duration: 12s; }
.bg-pattern.heart { animation-duration: 10s; }
.bg-pattern.moon { animation-duration: 18s; }
/* ========== 背景图案样式结束 ========== */

</style>

<style scoped>
/* 全局样式重置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
}

/* 页面容器 - 粉色系背景（修复：降低透明度，显示底层图案） */
.home-page {
  width: 100vw;
  min-height: 100vh;
  /* 主背景：浅粉+浅蓝渐变（无透明） */
  background: linear-gradient(135deg, #fff8f9 0%, #f8ffff 50%, #fff8f9 100%);
  /* 网格纹理：低透明度，不干扰内容 */
  background-image:
      linear-gradient(rgba(255, 194, 209, 0.5) 1px, transparent 1px),
      linear-gradient(90deg, rgba(145, 243, 243, 0.5) 1px, transparent 1px);
  background-size: 30px 30px; /* 网格大小 */
  color: #886677;
  position: relative;
  overflow-x: hidden;
}
/* 糖果鼠标样式（基础样式由JS动态设置，这里仅做兜底） */
.candy-cursor {
  display: none; /* 初始隐藏，由JS控制显示 */
  transform: translateZ(0);
}

/* 糖果拖尾容器 */
.candy-trail-container {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 9999998;
}

/* 入场动画核心样式 */
.enter-animation {
  animation: enterSlide 0.8s cubic-bezier(0.25, 1, 0.5, 1) forwards;
  opacity: 0;
  transform: translateY(50px);
}

/* 导航栏样式 - 粉色系 */
.nav-bar {
  width: 100%;
  height: 70px;
  background-color: rgba(255, 194, 209, 0.8);
  position: fixed;
  top: 0;
  left: 0;
  z-index: 100;
  backdrop-filter: blur(5px);
  border-bottom: 1px solid #ffd6e0;
}
.nav-container {
  width: 100%;
  height: 100%;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  max-width: 1400px;
}
.nav-left {
  font-size: 18px;
  font-weight: bold;
  color: #ff6b8b;
}
.nav-right {
  display: flex;
  align-items: center;
  gap: 25px;
}
.nav-item {
  color: #886677;
  text-decoration: none;
  font-size: 14px;
  transition: color 0.3s;
}
.nav-item.active {
  color: #ff6b8b;
  font-weight: bold;
}
.nav-item:hover {
  color: #ff6b8b;
}
.theme-toggle {
  font-size: 12px;
  color: #ff6b8b;
}

/* 主内容区域 - 调整尺寸和底部内边距 */
.main-content {
  padding-top: 80px;
  width: 100%;
  max-width: 1600px;
  margin: 0 auto;
  padding-bottom: 80px;
  position: relative;
  z-index: 10;
}

/* 背景容器 - 三列对称布局（修复：背景透明，不遮挡图案） */
.bg-container {
  width: 100%;
  display: flex;
  gap: 25px;
  justify-content:space-between;
  padding: 15px 10px;
  position: relative;
  background: transparent !important;
  background-size: cover;
  border-radius: 24px;
  box-shadow: 0 10px 30px rgba(255, 107, 139, 0.1);
}

/* 背景遮罩 - 粉色系（修复：降低透明度） */
.bg-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(255, 248, 249, 0.1);
  z-index: 0;
  border-radius: 24px;
}

/* 左中容器 - 左栏+中栏组合 */
.left-middle-wrapper {
  display: flex;
  gap: 20px;
  flex: 1;
  min-width: 0;
}

/* 通用滚动卡片 - 隐藏滚动条但保留滚动功能 */
.scrollable-card {
  width: 100%;
  max-height: calc(100vh - 120px);
  overflow-y: auto !important;
  overflow-x: hidden;
  scrollbar-width: none;
  -ms-overflow-style: none;
}
.scrollable-card::-webkit-scrollbar {
  width: 0 !important;
  height: 0 !important;
}
.scrollable-card::-webkit-scrollbar-track,
.scrollable-card::-webkit-scrollbar-thumb {
  background: transparent;
  display: none;
}

/* 左侧个人信息卡片 - 缩小宽度，粉色系 */
.profile-card.sticky-card {
  width: 280px;
  background-color: #ffffff;
  border-radius: 24px;
  position: sticky;
  top: 20px;
  align-self: flex-start;
  overflow: hidden;
  flex-shrink: 0;
  transition: all 0.3s ease;
  margin-right: 50px;
  border: 2px solid #91f3f3;
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1);
}
.profile-card-inner {
  padding: 5px 10px;
  display: flex;
  flex-direction: column;
  gap: 40px;
  position: relative;
  z-index: 2;
}
.profile-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 30px rgba(255, 107, 139, 0.2);
}
.profile-card::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.1), rgba(255, 248, 249, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
  pointer-events: none;
  z-index: 1;
}
.profile-card:hover::after {
  opacity: 1;
}

/* 头像区域 - 缩小尺寸，粉色系边框 */
.avatar-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}
.avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  object-fit: cover;
  border: 3px solid #ff6b8b;
  box-shadow: 0 4px 12px rgba(255, 107, 139, 0.2);
}
.profile-name {
  font-size: 16px;
  font-weight: bold;
  color: #ff6b8b;
}
.profile-desc {
  font-size: 13px;
  color: #886677;
}
.profile-icons {
  display: flex;
  gap: 12px;
  margin-top: 5px;
  font-size: 14px;
  color: #ff6b8b;
}

/* 个人信息列表 - 缩小间距，粉色系文字 */
.profile-info {
  display: flex;
  flex-direction: column;
  gap: 12px;
  padding: 0 5px;
}
.info-item {
  display: flex;
  justify-content: space-between;
  font-size: 13px;
  flex-wrap: wrap;
  gap: 5px;
}
.info-item .label {
  color: #886677;
}
.info-item .value {
  font-weight: 500;
  color: #ff6b8b;
}

/* 联系按钮 - 缩小尺寸，粉色系 */
.contact-btn {
  width: 90%;
  height: 36px;
  margin: 0 auto;
  background-color: #ff6b8b;
  color: #ffffff;
  border: none;
  border-radius: 20px;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  z-index: 1;
  box-shadow: 0 4px 10px rgba(255, 107, 139, 0.2);
  cursor: pointer;
}
.contact-btn:hover {
  transform: scale(1.05);
  background-color: #ff6b8b;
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

/* 小狗容器 - 缩小尺寸，粉色系 */
.dog-container {
  width: 100%;
  height: 90px;
  margin-top: 10px;
  text-align: center;
  z-index: 3;
  overflow: visible;
}
.dog {
  display: inline-block;
  position: relative;
  width: 70px;
  height: 70px;
  transition: all 0.1s ease;
  user-select: none;
  cursor: pointer;
}
.dog-img {
  width: 100%;
  height: 100%;
  object-fit: contain;
  border-radius: 50%;
  background-color: transparent !important;
  border-color: transparent;
  filter: drop-shadow(0 3px 8px rgba(255, 194, 209, 0.8));
}
.dog-status {
  font-size: 11px;
  color: #ff6b8b;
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
  padding: 15px 15px;
  max-height: calc(100vh - 120px);
  overflow-y: auto;
  overflow-x: hidden;
  scrollbar-width: none;
  -ms-overflow-style: none;
}
.main-content-inner.scrollable-content::-webkit-scrollbar {
  width: 0 !important;
  height: 0 !important;
}
.main-content-inner.scrollable-content::-webkit-scrollbar-track,
.main-content-inner.scrollable-content::-webkit-scrollbar-thumb {
  background: transparent;
  display: none;
}

/* 欢迎区域 - 缩小尺寸，粉色系文字 */
.welcome-box {
  margin-bottom: 30px;
}
.welcome-text h1 {
  font-size: 60px;
  color: #ff6b8b;
  margin-bottom: 10px;
  position: relative;
  transition: all 0.5s ease;
}
.welcome-text h2 {
  font-size: 38px;
  color: #886677;
  position: relative;
  transition: all 0.5s ease;
}
.welcome-text h1:hover, .welcome-text h2:hover {
  background: linear-gradient(90deg, #ff6b8b, #886677);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  text-shadow: 0 0 10px rgba(255, 107, 139, 0.5);
  transform: translateX(8px);
}

/* 了解一下按钮 - 缩小尺寸，粉色系 */
.know-more-btn {
  margin-top: 20px;
  padding: 7px 18px;
  background-color: transparent;
  border: 2px solid #ffd6e0;
  color: #ff6b8b;
  border-radius: 20px;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  font-size: 14px;
  cursor: pointer;
}
.know-more-btn:hover {
  background-color: #ff87a2;
  color: #ffffff;
  transform: scale(1.05);
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.2);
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

/* 统计卡片容器 - 缩小间距，粉色系 */
.stats-container {
  display: flex;
  gap: 15px;
  margin-top: 20px;
  flex-wrap: wrap;
  justify-content: flex-start;
}
.stat-card {
  flex: 1 1 calc(20% - 15px);
  min-width: 120px;
  background-color: #ffffff;
  border-radius: 24px;
  padding: 20px 15px;
  text-align: center;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  border: 2px solid #91f3f3;
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1);
  cursor: pointer;
}
.stat-card:hover {
  transform: scale(1.05);
  box-shadow: 0 12px 25px rgba(255, 107, 139, 0.2);
}
.stat-card::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.1), rgba(255, 248, 249, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
}
.stat-card:hover::after {
  opacity: 1;
}
.stat-number {
  font-size: 28px;
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 8px;
}
.stat-desc {
  font-size: 13px;
  color: #886677;
}

/* 故事模块容器 - 保留 */
.stories-wrapper {
  width: 100%;
}

/* 故事区域 - 缩小间距，粉色系 */
.story-section {
  margin-top: 30px;
  width: 100%;
}
.section-header {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 12px;
  position: relative;
  padding-bottom: 6px;
  color: #ff6b8b;
}
.section-header::after {
  content: "";
  position: absolute;
  bottom: 0;
  left: 0;
  width: 80px;
  height: 3px;
  background-color: #ffd6e0;
}
.section-num {
  color: #886677;
  font-size: 16px;
  margin-left: 10px;
}
.story-card {
  background-color: #ffffff;
  border-radius: 24px;
  padding: 20px;
  font-size: 14px;
  line-height: 1.7;
  color: #886677;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  overflow-wrap: break-word;
  border: 2px solid #91f3f3;
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1);
}
.story-card:hover {
  transform: scale(1.02);
  box-shadow: 0 12px 25px rgba(255, 107, 139, 0.2);
}
.story-card::after {
  content: "";
  position: absolute;
  top: 0;
  right: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.1), rgba(255, 248, 249, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
}
.story-card:hover::after {
  opacity: 1;
}

/* 右侧侧边栏 - 完整动画效果，粉色系 */
.blog-sidebar.sticky-sidebar {
  width: 280px;
  background-color: #ffffff;
  border-radius: 24px;
  position: sticky;
  top: 20px;
  align-self: flex-start;
  overflow: hidden;
  flex-shrink: 0;
  transition: all 0.3s ease;
  margin-left: 50px;
  border: 2px solid #91f3f3;
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1);
}
.blog-sidebar.sticky-sidebar:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 30px rgba(255, 107, 139, 0.2);
}
.blog-sidebar.sticky-sidebar::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.1), rgba(255, 248, 249, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
  pointer-events: none;
  z-index: 1;
}
.blog-sidebar.sticky-sidebar:hover::after {
  opacity: 1;
}
.sidebar-inner {
  padding: 20px 15px;
  display: flex;
  flex-direction: column;
  gap: 20px;
  position: relative;
  z-index: 2;
}

/* 侧边栏模块样式 - 粉色系 */
.sidebar-module {
  width: 100%;
  transition: all 0.3s ease;
}
.module-title {
  font-size: 16px;
  font-weight: bold;
  color: #ff6b8b;
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px solid #f3c0e5;
}
/* 最近文章列表 - 缩小间距，粉色系 */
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
  color: #ff6b8b;
  text-decoration: none;
  font-size: 13px;
  transition: color 0.3s ease;
  cursor: pointer;
}
.article-link:hover {
  color: #ff6b8b;
}
.article-date {
  font-size: 11px;
  color: #886677;
}
/* 访客量统计 - 缩小间距，粉色系 */
.visitor-stats {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.stats-item {
  display: flex;
  justify-content: space-between;
  font-size: 13px;
}
.stats-label {
  color: #886677;
}
.stats-value {
  color: #ff6b8b;
  font-weight: bold;
  font-size: 14px;
}

/* 统一风格的底部栏样式 - 粉色系 */
.custom-footer {
  width: 100%;
  background-color: #fff8f9;
  border-top: 2px solid #ffd6e0;
  padding: 15px 20px;
  position: relative;
  z-index: 2;
  transition: all 0.3s ease;
  max-width: 1600px;
  margin: 0 auto;
  border-radius: 24px 24px 0 0;
  box-shadow: 0 -5px 20px rgba(255, 107, 139, 0.1);
}
.footer-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  padding-bottom: 10px;
  border-bottom: 1px solid #ffd6e0;
}
.update-container {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 5px 10px;
  border-radius: 14px;
  transition: all 0.3s ease;
}
.update-container:hover {
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(255, 194, 209, 0.15));
  transform: translateY(-2px);
}
.update-icon {
  font-size: 16px;
  color: #ff6b8b;
  transition: transform 0.3s ease;
}
.update-container:hover .update-icon {
  transform: rotate(15deg);
}
.update-time {
  color: #ff6b8b;
  font-size: 14px;
  transition: color 0.3s ease;
}
.update-container:hover .update-time {
  color: #ff6b8b;
}
.social-links {
  display: flex;
  gap: 20px;
}
.social-link {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #886677;
  text-decoration: none;
  font-size: 14px;
  padding: 5px 10px;
  border-radius: 14px;
  transition: all 0.3s ease;
  cursor: pointer;
}
.social-link:hover {
  color: #ff6b8b;
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(255, 194, 209, 0.15));
  transform: translateY(-2px);
}
.social-icon {
  font-size: 16px;
  transition: transform 0.3s ease;
  color: #ff6b8b;
}
.social-link:hover .social-icon {
  transform: rotate(360deg);
}
.social-text {
  transition: transform 0.3s ease;
}
.social-link:hover .social-text {
  transform: translateY(-2px);
}
.footer-bottom {
  text-align: center;
  padding-top: 10px;
}
.copyright-text {
  background: linear-gradient(90deg, #ff6b8b, #ff87a2, #886677);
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

/* 微信二维码弹窗样式 - 粉色系 */
.qr-modal-mask {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background-color: rgba(255, 248, 249, 0.85);
  backdrop-filter: blur(8px);
  z-index: 999999;
  display: flex;
  align-items: center;
  justify-content: center;
  animation: fadeIn 0.3s ease;
  cursor: none !important;
}
.qr-modal-content {
  background-color: #ffffff;
  border-radius: 24px;
  padding: 30px;
  width: 100%;
  max-width: 320px;
  border: 2px solid #d6f5ff;
  box-shadow: 0 10px 30px rgba(107, 220, 255, 0.4);
  animation: scaleIn 0.3s ease;
  position: relative;
  cursor: none !important;
}
.qr-modal-close {
  position: absolute;
  top: 15px;
  right: 15px;
  background: transparent;
  border: none;
  color: #886677;
  font-size: 24px;
  transition: all 0.2s ease;
  width: 30px;
  height: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
}
.qr-modal-close:hover {
  color: #ff6b8b;
  transform: scale(1.1);
}
.qr-modal-header {
  text-align: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #ffd6e0;
}
.qr-modal-header h3 {
  font-size: 20px;
  color: #ff6b8b;
  margin-bottom: 5px;
}
.qr-modal-header p {
  font-size: 14px;
  color: #886677;
}
.qr-modal-body {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}
.qr-modal-img {
  width: 200px;
  height: 200px;
  border-radius: 14px;
  border: 2px solid #ffd6e0;
  box-shadow: 0 4px 12px rgba(255, 107, 139, 0.3);
}
.qr-modal-footer {
  text-align: center;
  padding-top: 15px;
  border-top: 1px solid #ffd6e0;
}
.qr-modal-footer p {
  font-size: 14px;
  color: #886677;
  line-height: 1.6;
}

/* 弹窗动画 */
@keyframes fadeIn {
  from { opacity: 0; }
  to { opacity: 1; }
}
@keyframes scaleIn {
  from { transform: scale(0.9); opacity: 0; }
  to { transform: scale(1); opacity: 1; }
}

/* 入场滑入动画 */
@keyframes enterSlide {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}




/* 响应式适配 */
@media (max-width: 768px) {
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
  .update-container {
    width: 100%;
    justify-content: center;
  }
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