<template>
  <div class="home-page">
    <!-- 雪花特效Canvas层（置于最底层） -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>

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
      <!-- 背景图容器 -->
      <div class="bg-container">
        <div class="bg-overlay"></div>

        <!-- 左侧个人信息卡片 -->
        <div class="profile-card">
          <div class="avatar-box">
            <img
                src="../../assets/images/Avatar.jpg"
                alt="头像"
                class="avatar"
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
        </div>

        <!-- 右侧内容 -->
        <div class="content-right">
          <!-- 欢迎语 -->
          <div class="welcome-box">
            <div class="welcome-text">
              <h1>Hello</h1>
              <h2>I'm GaoYuanxuan</h2>
            </div>
            <button class="know-more-btn">了解一下</button>
          </div>

          <!-- 数据统计卡片 -->
          <div class="stats-container">
            <div class="stat-card">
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

          <!-- 我的故事 -->
          <div class="story-section">
            <div class="section-header">我的故事 <span class="section-num">从入门到入土</span></div>
            <div class="story-card">
              <p>In the quiet embrace of dawn, the world unfolds in soft hues of pink and gold, as sunlight filters through the delicate leaves of ancient oak trees. A gentle breeze carries the sweet scent of blooming jasmine, weaving through the narrow cobblestone streets lined with cozy cottages, each adorned with vibrant flower boxes overflowing with marigolds and lavender. Birds chirp melodiously from hidden perches, their songs blending with the distant murmur of a flowing stream that meanders through the lush green meadow nearby. A lone butterfly, with wings painted in shades of orange and black, flutters lazily from one blossom to another, savoring the nectar of the early morning blooms. People begin to stir, opening their windows to greet the new day, their voices light and cheerful as they exchange warm greetings with passing neighbors. This peaceful moment, captured in the quiet beauty of the morning, feels like a precious gift, a fleeting reminder of the simple joys that make life truly meaningful.</p>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script>
export default {
  name: 'HomePage',
  data() {
    return {
      canvas: null,
      ctx: null,
      snowflakes: [],
      animationId: null,
      // 调整：增加雪花数量
      snowCount: 200
    }
  },
  mounted() {
    // 初始化雪花特效
    this.initSnow()
    // 监听窗口大小变化，重新适配Canvas
    window.addEventListener('resize', this.resizeCanvas)
  },
  beforeUnmount() {
    // 销毁动画，避免内存泄漏
    cancelAnimationFrame(this.animationId)
    window.removeEventListener('resize', this.resizeCanvas)
  },
  methods: {
    // 初始化Canvas和雪花
    initSnow() {
      this.canvas = this.$refs.snowCanvas
      this.ctx = this.canvas.getContext('2d')
      this.resizeCanvas()

      // 生成雪花数组
      this.snowflakes = []
      for (let i = 0; i < this.snowCount; i++) {
        this.snowflakes.push(this.createSnowflake())
      }

      // 开始动画
      this.animateSnow()
    },
    // 适配Canvas尺寸
    resizeCanvas() {
      this.canvas.width = window.innerWidth
      this.canvas.height = window.innerHeight
    },
    // 创建单个雪花（调整参数让雪花更明显）
    createSnowflake() {
      return {
        x: Math.random() * window.innerWidth, // 初始x坐标
        y: Math.random() * -window.innerHeight, // 初始y坐标（从顶部外开始）
        // 调整：增大雪花尺寸（2-4px）
        radius: Math.random() * 2 + 2,
        // 调整：略微加快下落速度（0.8-2.5px/帧）
        speed: Math.random() * 1.7 + 0.8,
        wind: Math.random() * 0.6 - 0.3, // 风力（左右偏移）
        // 调整：提高透明度（0.4-1）
        opacity: Math.random() * 0.6 + 0.4,
        rotation: Math.random() * 360, // 旋转角度
        rotationSpeed: Math.random() * 2.5 - 1.25 // 旋转速度（-1.25到1.25度/帧）
      }
    },
    // 绘制雪花
    drawSnowflake(snow) {
      this.ctx.save()
      this.ctx.translate(snow.x, snow.y)
      this.ctx.rotate(snow.rotation * Math.PI / 180)
      this.ctx.globalAlpha = snow.opacity

      // 绘制六边形雪花（更真实的形状）
      this.ctx.beginPath()
      for (let i = 0; i < 6; i++) {
        this.ctx.lineTo(
            snow.radius * Math.cos(i * 60 * Math.PI / 180),
            snow.radius * Math.sin(i * 60 * Math.PI / 180)
        )
        this.ctx.lineTo(
            snow.radius * 0.5 * Math.cos((i * 60 + 30) * Math.PI / 180),
            snow.radius * 0.5 * Math.sin((i * 60 + 30) * Math.PI / 180)
        )
      }
      this.ctx.closePath()
      // 调整：雪花颜色更亮（带轻微蓝调，更有冬日感）
      this.ctx.fillStyle = 'rgba(255, 255, 255, 0.95)'
      this.ctx.fill()
      this.ctx.restore()
    },
    // 更新雪花位置和状态
    updateSnowflake(snow) {
      // 下落
      snow.y += snow.speed
      // 风力偏移（增加摇摆幅度）
      snow.x += snow.wind + Math.sin(Date.now() / 1800) * 0.4
      // 旋转
      snow.rotation += snow.rotationSpeed

      // 雪花落到底部后重置到顶部
      if (snow.y > window.innerHeight) {
        Object.assign(snow, this.createSnowflake())
        snow.y = Math.random() * -80 // 从顶部外随机位置重新下落
      }
    },
    // 动画主循环
    animateSnow() {
      // 清空Canvas（半透明重叠，营造拖影效果）
      this.ctx.clearRect(0, 0, this.canvas.width, this.canvas.height)

      // 更新并绘制所有雪花
      this.snowflakes.forEach(snow => {
        this.updateSnowflake(snow)
        this.drawSnowflake(snow)
      })

      // 继续动画
      this.animationId = requestAnimationFrame(this.animateSnow)
    }
  }
}
</script>

<style scoped>
/* 全局样式重置和基础设置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
}

.home-page {
  width: 100%;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative; /* 为雪花Canvas提供定位参考 */
}

/* 雪花Canvas样式（最底层，不遮挡任何内容） */
.snow-canvas {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none; /* 禁止鼠标事件，不影响页面交互 */
  z-index: 0; /* 低于所有内容 */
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
  max-width: 1200px;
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

.bg-container {
  width: 100%;
  min-height: calc(100vh - 60px);
  background: url("https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/e63f77885b724c568f8e92706557acef.png~tplv-a9rns2rl98-24:720:720.png") no-repeat center center;
  background-size: cover;
  position: relative;
  display: flex;
  padding: 50px 80px;
  gap: 50px;
  z-index: 1; /* 高于雪花层 */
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

/* 左侧个人信息卡片 */
.profile-card {
  width: 300px;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 30px 20px;
  position: relative;
  z-index: 2;
  display: flex;
  flex-direction: column;
  gap: 25px;
  transition: all 0.3s ease;
  overflow: hidden;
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
}

.info-item .label {
  color: #ccc;
}

.info-item .value {
  font-weight: 500;
}

/* 左侧联系我按钮：添加动效 */
.contact-btn {
  width: 80%;
  height: 40px;
  margin: 0 auto;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 20px;
  font-size: 16px;
  cursor: pointer;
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

/* 欢迎语 */
.welcome-box {
  margin-bottom: 20px;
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

.know-more-btn {
  margin-top: 20px;
  padding: 8px 20px;
  background-color: transparent;
  border: 1px solid #fff;
  color: #fff;
  border-radius: 20px;
  cursor: pointer;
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

/* 数据统计卡片 */
.stats-container {
  display: flex;
  gap: 30px;
  margin-top: 20px;
}

.stat-card {
  flex: 1;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 25px 20px;
  text-align: center;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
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

/* 我的故事 */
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
  width: 80px;
  height: 2px;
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

/* 响应式适配 */
@media (max-width: 992px) {
  .bg-container {
    flex-direction: column;
    padding: 30px 20px;
  }

  .profile-card {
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
}
</style>