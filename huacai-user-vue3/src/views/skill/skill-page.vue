<template>
  <div class="skill-page">
    <!-- 雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 雪花鼠标组件 -->
    <div ref="boneElement" class="snow-cursor"></div>

    <!-- 顶部导航栏 -->
    <nav class="nav-bar">
      <div class="nav-container">
        <div class="nav-left">个人简历 | 技能展示</div>
        <div class="nav-right">
          <a href="#" class="nav-item" @click.prevent="toHomePage">主页</a>
          <a href="#" class="nav-item">项目</a>
          <a href="#" class="nav-item">经验</a>
          <a href="#" class="nav-item" @click.prevent="toggleQrModal">联系</a>
          <a href="#" class="nav-item">博客</a>
          <a href="#" class="nav-item active">技能</a>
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

        <!-- 技能标题区域 -->
        <div class="skill-header">
          <h1 class="skill-title">
            <span>我的技能栈</span>
            <div class="title-decoration"></div>
          </h1>
          <p class="skill-subtitle">持续学习，不断进阶 💪</p>
        </div>

        <!-- 技能卡片容器 -->
        <div class="skills-container">
          <!-- 前端技能模块 -->
          <div class="skill-card">
            <div class="skill-card-header" @click="toggleSkillCard('frontend')">
              <div class="skill-icon">
                <span>🖥️</span>
              </div>
              <h2 class="skill-category">前端开发</h2>
              <div class="toggle-icon" :class="{ rotated: expandedCards.frontend }">+</div>
            </div>
            <div class="skill-card-body" v-show="expandedCards.frontend">
              <!-- 基础技能 -->
              <div class="skill-group">
                <h3 class="skill-group-title">基础技能</h3>
                <div class="skill-items">
                  <!-- HTML -->
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">HTML5</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★★</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 95%"></div>
                      </div>
                      <span class="percent">95%</span>
                    </div>
                  </div>

                  <!-- CSS -->
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">CSS3/LESS/SCSS</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 90%"></div>
                      </div>
                      <span class="percent">90%</span>
                    </div>
                  </div>

                  <!-- JavaScript -->
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">JavaScript/ES6+</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 85%"></div>
                      </div>
                      <span class="percent">85%</span>
                    </div>
                  </div>

                  <!-- TypeScript -->
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">TypeScript</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 70%"></div>
                      </div>
                      <span class="percent">70%</span>
                    </div>
                  </div>
                </div>
              </div>

              <!-- 框架技能 -->
              <div class="skill-group">
                <h3 class="skill-group-title">框架与库</h3>
                <div class="skill-items">
                  <!-- Vue -->
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Vue3 + Vue Router + Pinia</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 88%"></div>
                      </div>
                      <span class="percent">88%</span>
                    </div>
                  </div>

                  <!-- React -->
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">React + React Router + Redux</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 65%"></div>
                      </div>
                      <span class="percent">65%</span>
                    </div>
                  </div>

                  <!-- UI框架 -->
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Element Plus/ANT Design</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 82%"></div>
                      </div>
                      <span class="percent">82%</span>
                    </div>
                  </div>
                </div>
              </div>

              <!-- 工程化工具 -->
              <div class="skill-group">
                <h3 class="skill-group-title">工程化与工具</h3>
                <div class="skill-items">
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Webpack/Vite</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 80%"></div>
                      </div>
                      <span class="percent">80%</span>
                    </div>
                  </div>
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Git/NPM/Yarn</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★★</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 90%"></div>
                      </div>
                      <span class="percent">90%</span>
                    </div>
                  </div>
                </div>
              </div>

              <!-- 关联项目 -->
              <div class="related-projects">
                <h3 class="project-title">关联项目</h3>
                <div class="project-cards">
                  <div class="project-card" @click="toProjectDetail('blog-frontend')">
                    <div class="project-icon">📝</div>
                    <div class="project-info">
                      <h4 class="project-name">个人博客前台</h4>
                      <p class="project-desc">基于Vue3 + Element Plus开发的响应式博客前台</p>
                      <div class="project-tech">Vue3 / Vite / Pinia</div>
                    </div>
                    <div class="project-arrow">→</div>
                  </div>
                  <div class="project-card" @click="toProjectDetail('resume-site')">
                    <div class="project-icon">👤</div>
                    <div class="project-info">
                      <h4 class="project-name">个人简历网站</h4>
                      <p class="project-desc">包含雪花特效、交互动画的个性化简历展示网站</p>
                      <div class="project-tech">Vue3 / CSS动画 / Canvas</div>
                    </div>
                    <div class="project-arrow">→</div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 后端技能模块 -->
          <div class="skill-card">
            <div class="skill-card-header" @click="toggleSkillCard('backend')">
              <div class="skill-icon">
                <span>⚙️</span>
              </div>
              <h2 class="skill-category">后端开发</h2>
              <div class="toggle-icon" :class="{ rotated: expandedCards.backend }">+</div>
            </div>
            <div class="skill-card-body" v-show="expandedCards.backend">
              <!-- 框架技能 -->
              <div class="skill-group">
                <h3 class="skill-group-title">后端框架</h3>
                <div class="skill-items">
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Spring Boot</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 75%"></div>
                      </div>
                      <span class="percent">75%</span>
                    </div>
                  </div>
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Node.js / Express</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 80%"></div>
                      </div>
                      <span class="percent">80%</span>
                    </div>
                  </div>
                </div>
              </div>

              <!-- 数据库技能 -->
              <div class="skill-group">
                <h3 class="skill-group-title">数据库</h3>
                <div class="skill-items">
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">MySQL</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 70%"></div>
                      </div>
                      <span class="percent">70%</span>
                    </div>
                  </div>
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Redis</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★☆☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 50%"></div>
                      </div>
                      <span class="percent">50%</span>
                    </div>
                  </div>
                </div>
              </div>

              <!-- 部署与运维 -->
              <div class="skill-group">
                <h3 class="skill-group-title">部署与运维</h3>
                <div class="skill-items">
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Docker</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★☆☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 45%"></div>
                      </div>
                      <span class="percent">45%</span>
                    </div>
                  </div>
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Nginx</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★☆☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 55%"></div>
                      </div>
                      <span class="percent">55%</span>
                    </div>
                  </div>
                </div>
              </div>

              <!-- 关联项目 -->
              <div class="related-projects">
                <h3 class="project-title">关联项目</h3>
                <div class="project-cards">
                  <div class="project-card" @click="toProjectDetail('blog-backend')">
                    <div class="project-icon">🔧</div>
                    <div class="project-info">
                      <h4 class="project-name">博客系统后端</h4>
                      <p class="project-desc">基于Spring Boot开发的博客接口服务</p>
                      <div class="project-tech">Spring Boot / MySQL / MyBatis</div>
                    </div>
                    <div class="project-arrow">→</div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 其他技能模块 -->
          <div class="skill-card">
            <div class="skill-card-header" @click="toggleSkillCard('other')">
              <div class="skill-icon">
                <span>🌟</span>
              </div>
              <h2 class="skill-category">其他技能</h2>
              <div class="toggle-icon" :class="{ rotated: expandedCards.other }">+</div>
            </div>
            <div class="skill-card-body" v-show="expandedCards.other">
              <!-- 其他技能 -->
              <div class="skill-group">
                <h3 class="skill-group-title">跨平台/小程序</h3>
                <div class="skill-items">
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">微信小程序</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 65%"></div>
                      </div>
                      <span class="percent">65%</span>
                    </div>
                  </div>
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">uni-app</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★☆☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 40%"></div>
                      </div>
                      <span class="percent">40%</span>
                    </div>
                  </div>
                </div>
              </div>

              <!-- 工具与软技能 -->
              <div class="skill-group">
                <h3 class="skill-group-title">工具与软技能</h3>
                <div class="skill-items">
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">VS Code/IDEA</span>
                      <span class="skill-status mastered">已掌握</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★★★★</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 95%"></div>
                      </div>
                      <span class="percent">95%</span>
                    </div>
                  </div>
                  <div class="skill-item">
                    <div class="skill-info">
                      <span class="skill-name">Linux基础</span>
                      <span class="skill-status learning">学习中</span>
                    </div>
                    <div class="skill-rating">
                      <span class="stars">★★☆☆☆</span>
                      <div class="progress-bar">
                        <div class="progress-fill" style="width: 50%"></div>
                      </div>
                      <span class="percent">50%</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 技能雷达图 -->
        <div class="skill-radar-container">
          <h2 class="radar-title">技能雷达图</h2>
          <div class="radar-chart">
            <canvas ref="radarCanvas" width="400" height="400"></canvas>
          </div>
        </div>
      </div>
    </main>

    <!-- 优化后的底部栏（带交互效果） -->
    <footer class="custom-footer">
      <div class="footer-top">
        <!-- 最后更新（带悬停高亮） -->
        <div class="update-container">
          <i class="update-icon">📅</i>
          <span class="update-time">最后更新: 2026-01-14</span>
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

    <!-- 回到顶部按钮 -->
    <button class="back-to-top" @click="backToTop">
      <span class="bow-left"></span>
      <span class="bow-right"></span>
      <span class="bow-string"></span>
      <span class="arrow"></span>
      <span class="bow-snow"></span>
    </button>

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
import { ref, onMounted, onUnmounted, watch } from 'vue'
import { SnowEffect } from '@/utils'

export default {
  name: 'SkillPage',
  setup() {
    // 路由实例
    const router = useRouter()

    // 跳转首页
    const toHomePage = () => {
      router.push({ name: 'HomePage' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转首页失败:', err)
        }
      })
    }

    // 跳转项目详情
    const toProjectDetail = (projectId) => {
      console.log('跳转到项目详情:', projectId)
      // router.push({ name: 'ProjectDetail', params: { id: projectId } })
    }

    // 雪花特效
    const snowCanvas = ref(null)
    let snowEffectInstance = null

    // 雪花鼠标
    const boneElement = ref(null)
    let mouseX = 0, mouseY = 0, boneX = 0, boneY = 0, animationId = null
    const config = { followSpeed: 0.5, rotateAmplitude: 10 }

    // 技能卡片展开状态
    const expandedCards = ref({
      frontend: true,
      backend: false,
      other: false
    })

    // 切换技能卡片展开/收起
    const toggleSkillCard = (cardType) => {
      expandedCards.value[cardType] = !expandedCards.value[cardType]
    }

    // 微信二维码弹窗
    const showQrModal = ref(false)
    const toggleQrModal = () => {
      showQrModal.value = !showQrModal.value
      document.body.style.overflow = showQrModal.value ? 'hidden' : ''
    }
    const closeQrModal = () => {
      showQrModal.value = false
      document.body.style.overflow = ''
    }

    // 回到顶部
    const backToTop = () => {
      window.scrollTo({
        top: 0,
        behavior: 'smooth'
      })
    }

    // 技能雷达图
    const radarCanvas = ref(null)
    let radarChartInstance = null

    // 绘制技能雷达图
    const drawRadarChart = () => {
      if (!radarCanvas.value) return

      const ctx = radarCanvas.value.getContext('2d')
      ctx.clearRect(0, 0, radarCanvas.value.width, radarCanvas.value.height)

      // 技能数据
      const skills = [
        { name: 'HTML/CSS', value: 95, color: '#ff6b8b' },
        { name: 'JavaScript', value: 85, color: '#ff8e53' },
        { name: 'Vue', value: 88, color: '#1dd1a1' },
        { name: 'React', value: 65, color: '#5f27cd' },
        { name: '后端', value: 70, color: '#00d2d3' },
        { name: '数据库', value: 60, color: '#ffa801' },
        { name: '工程化', value: 80, color: '#ff3838' }
      ]

      const centerX = radarCanvas.value.width / 2
      const centerY = radarCanvas.value.height / 2
      const maxRadius = 150
      const numAxes = skills.length
      const angleStep = (Math.PI * 2) / numAxes

      // 绘制背景网格
      ctx.strokeStyle = 'rgba(255, 255, 255, 0.1)'
      ctx.lineWidth = 1

      // 绘制同心圆
      for (let i = 0; i <= 5; i++) {
        const radius = (maxRadius / 5) * i
        ctx.beginPath()
        ctx.arc(centerX, centerY, radius, 0, Math.PI * 2)
        ctx.stroke()
      }

      // 绘制轴线
      for (let i = 0; i < numAxes; i++) {
        const angle = i * angleStep - Math.PI / 2
        const x = centerX + Math.cos(angle) * maxRadius
        const y = centerY + Math.sin(angle) * maxRadius

        ctx.beginPath()
        ctx.moveTo(centerX, centerY)
        ctx.lineTo(x, y)
        ctx.stroke()

        // 绘制技能名称
        ctx.fillStyle = '#fff'
        ctx.font = '14px Microsoft YaHei'
        ctx.textAlign = 'center'
        ctx.textBaseline = 'middle'
        const textX = centerX + Math.cos(angle) * (maxRadius + 20)
        const textY = centerY + Math.sin(angle) * (maxRadius + 20)
        ctx.fillText(skills[i].name, textX, textY)
      }

      // 绘制技能多边形
      ctx.beginPath()
      for (let i = 0; i < numAxes; i++) {
        const angle = i * angleStep - Math.PI / 2
        const value = skills[i].value / 100
        const radius = value * maxRadius
        const x = centerX + Math.cos(angle) * radius
        const y = centerY + Math.sin(angle) * radius

        if (i === 0) {
          ctx.moveTo(x, y)
        } else {
          ctx.lineTo(x, y)
        }
      }
      ctx.closePath()
      ctx.fillStyle = 'rgba(255, 107, 139, 0.3)'
      ctx.fill()
      ctx.strokeStyle = '#ff6b8b'
      ctx.lineWidth = 2
      ctx.stroke()

      // 绘制技能点
      for (let i = 0; i < numAxes; i++) {
        const angle = i * angleStep - Math.PI / 2
        const value = skills[i].value / 100
        const radius = value * maxRadius
        const x = centerX + Math.cos(angle) * radius
        const y = centerY + Math.sin(angle) * radius

        ctx.beginPath()
        ctx.arc(x, y, 6, 0, Math.PI * 2)
        ctx.fillStyle = skills[i].color
        ctx.fill()
        ctx.strokeStyle = '#fff'
        ctx.lineWidth = 2
        ctx.stroke()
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

    // 监听窗口大小变化，重新绘制雷达图
    const handleResize = () => {
      drawRadarChart()
    }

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

      // 初始化雷达图
      drawRadarChart()

      // 事件监听
      window.addEventListener('mousemove', handleMouseMove, { passive: true })
      window.addEventListener('resize', handleResize)
    })

    onUnmounted(() => {
      // 销毁雪花特效
      if (snowEffectInstance && typeof snowEffectInstance.destroy === 'function') {
        snowEffectInstance.destroy()
        snowEffectInstance = null
      }

      // 清除动画帧
      if (animationId) cancelAnimationFrame(animationId)

      // 移除事件监听
      window.removeEventListener('mousemove', handleMouseMove)
      window.removeEventListener('resize', handleResize)
    })

    // 监听卡片展开状态变化，添加动画效果
    watch([() => expandedCards.value.frontend, () => expandedCards.value.backend, () => expandedCards.value.other], () => {
      // 可以在这里添加展开/收起的动画逻辑
    })

    return {
      snowCanvas,
      boneElement,
      radarCanvas,
      expandedCards,
      showQrModal,
      toHomePage,
      toProjectDetail,
      toggleSkillCard,
      toggleQrModal,
      closeQrModal,
      backToTop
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

.skill-page {
  width: 100vw;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative;
  overflow-x: hidden;
  padding-bottom: 0; /* 移除底部内边距，避免与底部栏重叠 */
}

/* 雪花特效和鼠标样式 - 复用首页样式 */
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

.snow-cursor {
  position: fixed;
  top: 0;
  left: 0;
  font-size: 24px;
  pointer-events: none;
  z-index: 1000000;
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

/* 导航栏样式 - 复用首页样式 */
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
  padding: 0 20px;
  max-width: 1400px;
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
  font-size: 14px;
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
  padding-top: 100px;
  width: 100%;
  max-width: 1400px;
  margin: 0 auto;
  padding-left: 20px;
  padding-right: 20px;
  position: relative;
  z-index: 1;
  padding-bottom: 80px; /* 给底部栏预留空间 */
}

.bg-container {
  width: 100%;
  position: relative;
  background: url("https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/e63f77885b724c568f8e92706557acef.png~tplv-a9rns2rl98-24:720:720.png") no-repeat center center;
  background-size: cover;
  padding: 20px;
  border-radius: 15px;
}

.bg-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(10, 25, 41, 0.6);
  border-radius: 15px;
  z-index: 0;
}

/* 技能标题 */
.skill-header {
  text-align: center;
  margin-bottom: 20px;
  position: relative;
  z-index: 2;
}

.skill-title {
  font-size: 28px;
  color: #fff;
  position: relative;
  display: inline-block;
  margin-bottom: 15px;
}

.title-decoration {
  width: 80px;
  height: 4px;
  background: linear-gradient(90deg, #ff6b8b, #74c0fc);
  margin: 10px auto 0;
  border-radius: 2px;
}

.skill-subtitle {
  font-size: 18px;
  color: #f8c687;
  opacity: 0.8;
}

/* 技能卡片容器 */
.skills-container {
  display: flex;
  flex-direction: column;
  gap: 15px;
  margin-bottom: 30px;
  position: relative;
  z-index: 2;
}

/* 技能卡片样式 */
.skill-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
  transition: all 0.3s ease;
  border: 1px solid rgba(255, 107, 139, 0.2);
}

.skill-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3);
  border-color: rgba(255, 107, 139, 0.5);
}

/* 技能卡片头部 */
.skill-card-header {
  padding: 10px 15px;
  display: flex;
  align-items: center;
  gap: 15px;
  cursor: none !important;
  background: linear-gradient(90deg, rgba(255, 107, 139, 0.1), rgba(116, 192, 252, 0.1));
}

.skill-icon {
  width: 35px;
  height: 35px;
  border-radius: 50%;
  background-color: rgba(255, 107, 139, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  transition: all 0.3s ease;
}

.skill-card-header:hover .skill-icon {
  transform: scale(1.1);
  background-color: rgba(255, 107, 139, 0.3);
}

.skill-category {
  font-size: 16px;
  font-weight: bold;
  color: #fff;
  flex: 1;
}

.toggle-icon {
  font-size: 24px;
  color: #ff6b8b;
  transition: transform 0.3s ease;
  user-select: none;
}

.toggle-icon.rotated {
  transform: rotate(45deg);
}

/* 技能卡片内容 */
.skill-card-body {
  padding: 15px;
  animation: fadeIn 0.5s ease;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}

/* 技能组 */
.skill-group {
  margin-bottom: 30px;
}

.skill-group-title {
  font-size: 18px;
  color: #74c0fc;
  margin-bottom: 15px;
  padding-bottom: 8px;
  border-bottom: 1px solid rgba(116, 192, 252, 0.2);
}

/* 技能项 */
.skill-items {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.skill-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
  padding: 10px;
  border-radius: 8px;
  background-color: rgba(10, 25, 41, 0.5);
  transition: all 0.2s ease;
}

.skill-item:hover {
  background-color: rgba(10, 25, 41, 0.7);
  transform: translateX(5px);
}

.skill-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.skill-name {
  font-size: 12px;
  font-weight: 500;
  color: #fff;
}

.skill-status {
  padding: 3px 10px;
  border-radius: 12px;
  font-size: 10px;
  font-weight: bold;
}

.skill-status.mastered {
  background-color: rgba(29, 209, 161, 0.2);
  color: #1dd1a1;
  border: 1px solid #1dd1a1;
}

.skill-status.learning {
  background-color: rgba(255, 142, 83, 0.2);
  color: #ff8e53;
  border: 1px solid #ff8e53;
}

/* 技能评分 */
.skill-rating {
  display: flex;
  align-items: center;
  gap: 15px;
}

.stars {
  font-size: 16px;
  color: #ffd700;
  min-width: 85px;
}

.progress-bar {
  flex: 1;
  height: 6px;
  background-color: rgba(255, 255, 255, 0.1);
  border-radius: 4px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #ff6b8b, #74c0fc);
  border-radius: 4px;
  transition: width 1s ease;
}

.percent {
  font-size: 10px;
  color: #ccc;
  min-width: 40px;
  text-align: right;
}

/* 关联项目 */
.related-projects {
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid rgba(255, 107, 139, 0.2);
}

.project-title {
  font-size: 18px;
  color: #74c0fc;
  margin-bottom: 15px;
}

.project-cards {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.project-card {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
  background-color: rgba(10, 25, 41, 0.5);
  border-radius: 10px;
  cursor: none !important;
  transition: all 0.3s ease;
  border-left: 3px solid transparent;
}

.project-card:hover {
  background-color: rgba(10, 25, 41, 0.7);
  transform: translateX(5px);
  border-left-color: #ff6b8b;
}

.project-icon {
  width: 30px;
  height: 30px;
  border-radius: 50%;
  background-color: rgba(255, 107, 139, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  flex-shrink: 0;
}

.project-info {
  flex: 1;
}

.project-name {
  font-size: 16px;
  font-weight: bold;
  color: #fff;
  margin-bottom: 5px;
}

.project-desc {
  font-size: 14px;
  color: #ccc;
  margin-bottom: 5px;
  line-height: 1.4;
}

.project-tech {
  font-size: 12px;
  color: #f8c687;
  opacity: 0.8;
}

.project-arrow {
  font-size: 20px;
  color: #ff6b8b;
  transition: transform 0.3s ease;
  opacity: 0.7;
}

.project-card:hover .project-arrow {
  transform: translateX(5px);
  opacity: 1;
}

/* 技能雷达图 */
.skill-radar-container {
  text-align: center;
  margin-top: 60px;
  position: relative;
  z-index: 2;
}

.radar-title {
  font-size: 28px;
  color: #fff;
  margin-bottom: 25px;
  display: inline-block;
  position: relative;
}

.radar-title::after {
  content: "";
  position: absolute;
  bottom: -8px;
  left: 50%;
  transform: translateX(-50%);
  width: 60px;
  height: 3px;
  background-color: #ff6b8b;
  border-radius: 2px;
}

.radar-chart {
  display: flex;
  justify-content: center;
  padding: 20px;
  background-color: rgba(17, 40, 65, 0.8);
  border-radius: 15px;
  max-width: 400px;
  height: auto;
  margin: 0 auto;
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.2);
}

/* 回到顶部按钮 - 复用首页样式 */
.back-to-top {
  position: fixed;
  right: 20px;
  bottom: 80px;
  width: 35px;
  height: 45px;
  z-index: 999999;
  background: transparent !important;
  border: none;
  cursor: none !important;
  display: flex !important;
  align-items: center;
  justify-content: center;
  pointer-events: auto;
  color: transparent;
  font-size: 0;
}

.back-to-top .bow-left {
  position: absolute;
  top: 8px;
  left: 4px;
  width: 25px;
  height: 25px;
  border: 2px solid #74c0fc;
  border-radius: 50%;
  border-bottom: none;
  border-left: none;
  transform: rotate(-45deg);
  background: transparent;
  display: block !important;
}

.back-to-top .bow-right {
  position: absolute;
  top: 8px;
  right: 4px;
  width: 25px;
  height: 25px;
  border: 2px solid #74c0fc;
  border-radius: 50%;
  border-bottom: none;
  border-right: none;
  transform: rotate(45deg);
  background: transparent;
  display: block !important;
}

.back-to-top .bow-string {
  position: absolute;
  left: 50%;
  top: 8px;
  bottom: 8px;
  width: 1px;
  background: #74c0fc;
  transform: translateX(-50%);
  display: block !important;
}

.back-to-top .arrow {
  position: absolute;
  left: 50%;
  bottom: 12px;
  transform: translateX(-50%);
  width: 2px;
  height: 30px;
  background: #74c0fc;
  display: block !important;
}

.back-to-top .arrow::before {
  content: "";
  position: absolute;
  top: 0;
  left: 50%;
  transform: translateX(-50%) rotate(45deg);
  width: 5px;
  height: 5px;
  border-top: 2px solid #74c0fc;
  border-left: 2px solid #74c0fc;
  background: transparent;
}

.back-to-top .arrow::after {
  content: "❅";
  position: absolute;
  left: calc(50% - 5px);
  bottom: -4px;
  width: 7px;
  height: 7px;
  font-size: 14px;
  color: #74c0fc;
  text-align: center;
  line-height: 7px;
  filter: drop-shadow(0 0 2px rgba(116, 192, 252, 0.9));
  display: block !important;
  opacity: 1 !important;
}

.back-to-top:active .arrow {
  transform: translateX(-50%) translateY(-30px);
}

/* 二维码弹窗 - 复用首页样式 */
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

/* 优化后的底部栏样式（带交互效果） */
.custom-footer {
  width: 100%;
  background-color: #0a1929;
  border-top: 1px solid rgba(255, 107, 139, 0.3);
  padding: 15px 20px;
  position: relative;
  z-index: 2;
  transition: all 0.3s ease;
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

/* 最后更新容器 - 悬停高亮 */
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

/* 社交链接 - 图标旋转+文字上移 */
.social-links {
  display: flex;
  gap: 20px;
}
.social-link {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #e0f7ff;
  text-decoration: none;
  font-size: 14px;
  padding: 5px 10px;
  border-radius: 6px;
  transition: all 0.3s ease;
}
.social-link:hover {
  color: #b3e5fc;
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(116, 192, 252, 0.15));
  transform: translateY(-3px);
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
  font-size: 12px;
  color: #ccc;
}
.copyright-text {
  background: linear-gradient(90deg, #ff6b8b, #74c0fc, #ffd700);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  background-size: 200% auto;
  animation: gradientShift 3s ease infinite;
}
@keyframes gradientShift {
  0% { background-position: 0% 50%; }
  50% { background-position: 100% 50%; }
  100% { background-position: 0% 50%; }
}

/* 响应式适配 */
@media (max-width: 768px) {
  .skill-title {
    font-size: 28px;
  }

  .skill-card-header {
    padding: 15px 20px;
  }

  .skill-card-body {
    padding: 20px;
  }

  .radar-chart {
    max-width: 100%;
    padding: 10px;
  }

  .radar-chart canvas {
    width: 100% !important;
    height: auto !important;
    max-width: 400px;
  }

  /* 底部栏响应式 */
  .footer-top {
    flex-direction: column;
    gap: 10px;
    text-align: center;
  }
}

@media (max-width: 576px) {
  .main-content {
    padding-top: 80px;
    padding-left: 10px;
    padding-right: 10px;
  }

  .bg-container {
    padding: 10px;
  }

  .skill-category {
    font-size: 18px;
  }

  .skill-name {
    font-size: 14px;
  }

  .stars {
    font-size: 14px;
    min-width: 75px;
  }

  .project-name {
    font-size: 14px;
  }

  .project-desc {
    font-size: 12px;
  }

  /* 底部栏响应式 */
  .social-links {
    flex-direction: column;
    gap: 8px;
  }
}
</style>