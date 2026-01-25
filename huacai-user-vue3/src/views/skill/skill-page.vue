<template>
  <div class="skill-page">
    <!-- 恢复雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 雪花鼠标组件 - 确保ref正确绑定 -->
    <div ref="snowCursor" class="snow-cursor">❄️</div>
    <!-- 鼠标轨迹特效 -->
    <div ref="mouseTrailContainer" class="mouse-trail-container"></div>

    <!-- 顶部导航栏 -->
    <nav class="nav-bar">
      <div class="nav-container">
        <div class="nav-left">
          <span class="nav-title-text">个人简历 | 技能展示</span>
          <span class="nav-title-icon">❄️</span>
        </div>
        <div class="nav-right">
          <a href="#" class="nav-item" @click.prevent="toHomePage">
            <span class="nav-item-text">主页</span>
            <span class="nav-item-line"></span>
          </a>
          <a href="#" class="nav-item">
            <span class="nav-item-text">项目</span>
            <span class="nav-item-line"></span>
          </a>
          <a href="#" class="nav-item">
            <span class="nav-item-text">经验</span>
            <span class="nav-item-line"></span>
          </a>
          <a href="#" class="nav-item" @click.prevent="toggleQrModal">
            <span class="nav-item-text">联系</span>
            <span class="nav-item-line"></span>
          </a>
          <a href="#" class="nav-item">
            <span class="nav-item-text">博客</span>
            <span class="nav-item-line"></span>
          </a>
          <a href="#" class="nav-item active">
            <span class="nav-item-text">技能</span>
            <span class="nav-item-line"></span>
          </a>
          <a href="#" class="nav-item">
            <span class="nav-item-text">其他</span>
            <span class="nav-item-line"></span>
          </a>
          <span class="theme-toggle" @click="toggleTheme">●</span>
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
            <span class="title-char" v-for="(char, index) in '我的技能栈'" :key="index" :style="{animationDelay: index * 0.1 + 's'}">
              {{ char }}
            </span>
            <div class="title-decoration"></div>
          </h1>
          <p class="skill-subtitle">
            <span class="subtitle-text">持续学习，不断进阶 💪</span>
          </p>
        </div>

        <!-- 技术关键词标签云 -->
        <div class="skills-tag-cloud" style="position: relative; z-index: 2; margin: 40px 0; min-height: 400px;">
          <h2 class="tag-cloud-title" style="font-size: 28px; color: #fff; margin-bottom: 25px; position: relative; display: inline-block; text-align: center; width: 100%;">
          </h2>
          <div class="tags-container" style="position: relative; min-height: 400px; max-width: 900px; margin: 0 auto;">
            <span class="skill-tag tag-1" data-skill="95">Vue3</span>
            <span class="skill-tag tag-2" data-skill="90">JavaScript</span>
            <span class="skill-tag tag-3" data-skill="88">HTML5</span>
            <span class="skill-tag tag-4" data-skill="85">CSS3</span>
            <span class="skill-tag tag-5" data-skill="75">React</span>
            <span class="skill-tag tag-6" data-skill="80">Node.js</span>
            <span class="skill-tag tag-7" data-skill="70">MySQL</span>
            <span class="skill-tag tag-8" data-skill="85">Vite</span>
            <span class="skill-tag tag-9" data-skill="88">Git</span>
            <span class="skill-tag tag-10" data-skill="82">Element Plus</span>
            <span class="skill-tag tag-11" data-skill="65">Docker</span>
            <span class="skill-tag tag-12" data-skill="70">Linux</span>
          </div>
        </div>
      </div>
    </main>

    <!-- 底部栏 -->
    <footer class="custom-footer">
      <div class="footer-top">
        <div class="update-container">
          <i class="update-icon">📅</i>
          <span class="update-time">最后更新: 2026-01-14</span>
        </div>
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
      <div class="footer-bottom">
        <p class="copyright-text">© 2026 高宇轩的技术博客 | 保留所有权利</p>
      </div>
    </footer>

    <!-- 回到顶部按钮 -->
    <button class="back-to-top" @click="backToTop" ref="backToTopBtn">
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
// 恢复雪花特效工具类（若项目中有该文件，取消注释）
import { SnowEffect } from '@/utils'

export default {
  name: 'SkillPage',
  setup() {
    const router = useRouter()
    const isDarkTheme = ref(true)
    const backToTopBtn = ref(null)
    const mouseTrailContainer = ref(null)
    let trailElements = []
    let trailAnimationId = null

    // 跳转首页
    const toHomePage = () => {
      router.push({ name: 'HomePage' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转首页失败:', err)
        }
      })
    }

    // 切换主题
    const toggleTheme = () => {
      isDarkTheme.value = !isDarkTheme.value
      document.documentElement.classList.toggle('light-theme', !isDarkTheme.value)
      document.documentElement.classList.toggle('dark-theme', isDarkTheme.value)

      // 主题切换动画
      const skillPage = document.querySelector('.skill-page')
      skillPage.classList.add('theme-transition')
      setTimeout(() => {
        skillPage.classList.remove('theme-transition')
      }, 500)
    }

    // 雪花特效（恢复初始化）
    const snowCanvas = ref(null)
    let snowEffectInstance = null

    // 雪花鼠标 - 修复核心问题：ref名称统一为snowCursor
    const snowCursor = ref(null) // 修正ref名称
    let mouseX = 0, mouseY = 0, cursorX = 0, cursorY = 0, cursorAnimationId = null
    const cursorConfig = {
      followSpeed: 0.08,  // 降低跟随速度，更跟手
      rotateAmplitude: 15,
      floatAmplitude: 3
    }

    // 微信二维码弹窗
    const showQrModal = ref(false)
    const toggleQrModal = () => {
      showQrModal.value = !showQrModal.value
      document.body.style.overflow = showQrModal.value ? 'hidden' : ''

      // 弹窗动画增强
      if (showQrModal.value) {
        const modal = document.querySelector('.qr-modal-content')
        modal.style.transform = 'scale(0.8) rotate(-5deg)'
        modal.style.opacity = '0'
        setTimeout(() => {
          modal.style.transform = 'scale(1) rotate(0)'
          modal.style.opacity = '1'
        }, 50)
      }
    }
    const closeQrModal = () => {
      showQrModal.value = false
      document.body.style.overflow = ''
    }

    // 回到顶部
    const backToTop = () => {
      // 增强回到顶部动画
      const scrollToTop = () => {
        const currentPosition = window.pageYOffset
        if (currentPosition > 0) {
          window.scrollTo(0, currentPosition - Math.max(30, currentPosition / 10))
          requestAnimationFrame(scrollToTop)
        }
      }
      scrollToTop()

      // 按钮动画
      if (backToTopBtn.value) {
        backToTopBtn.value.classList.add('btn-active')
        setTimeout(() => {
          backToTopBtn.value.classList.remove('btn-active')
        }, 300)
      }
    }

    // 更新雪花鼠标位置 - 修复核心逻辑
    const updateSnowCursor = () => {
      if (!snowCursor.value) return

      // 平滑跟随鼠标（修复居中偏移）
      cursorX += (mouseX - cursorX - 14) * cursorConfig.followSpeed // 适配28px尺寸的居中偏移
      cursorY += (mouseY - cursorY - 14) * cursorConfig.followSpeed

      // 添加浮动和旋转效果
      const time = Date.now() * 0.001
      const rotate = Math.sin(time * 2) * cursorConfig.rotateAmplitude
      const floatY = Math.sin(time * 1.5) * cursorConfig.floatAmplitude

      // 应用变换
      snowCursor.value.style.transform = `translate(${cursorX}px, ${cursorY + floatY}px) rotate(${rotate}deg)`

      cursorAnimationId = requestAnimationFrame(updateSnowCursor)
    }

    // 监听滚动显示/隐藏回到顶部按钮
    const handleScroll = () => {
      if (backToTopBtn.value) {
        const scrollY = window.pageYOffset
        backToTopBtn.value.style.opacity = scrollY > 300 ? '1' : '0'
        backToTopBtn.value.style.pointerEvents = scrollY > 300 ? 'auto' : 'none'
      }

      // 视差滚动效果
      const bgContainer = document.querySelector('.bg-container')
      if (bgContainer) {
        bgContainer.style.transform = `translateY(${scrollY * 0.1}px)`
      }

      // 标签云视差
      const tagsContainer = document.querySelector('.tags-container')
      if (tagsContainer) {
        tagsContainer.style.transform = `translateY(${scrollY * 0.05}px)`
      }
    }

    // 创建鼠标轨迹（修复轨迹缺失）
    const createMouseTrail = (x, y) => {
      if (!mouseTrailContainer.value) return

      // 限制轨迹数量（增加数量，更明显）
      if (trailElements.length > 30) {
        const oldest = trailElements.shift()
        if (oldest && oldest.parentNode) {
          mouseTrailContainer.value.removeChild(oldest)
        }
      }

      const trail = document.createElement('div')
      trail.className = 'mouse-trail'
      trail.style.left = `${x - 10}px` // 轨迹偏移，避免和主光标重叠
      trail.style.top = `${y - 10}px`

      // 随机雪花样式（确保显示完整的雪花字符）
      const snowChars = ['❄️', '❅', '❆', '☃️']
      trail.textContent = snowChars[Math.floor(Math.random() * snowChars.length)]

      // 随机大小和透明度（调整范围，更清晰）
      const size = Math.random() * 12 + 8
      trail.style.fontSize = `${size}px`
      trail.style.opacity = Math.random() * 0.8 + 0.2

      // 随机颜色（适配粉色系）
      const colors = ['#ff6b8b', '#ff87a2', '#ffd6e0', '#ffc4d1']
      trail.style.color = colors[Math.floor(Math.random() * colors.length)]

      mouseTrailContainer.value.appendChild(trail)
      trailElements.push(trail)

      // 轨迹动画（调整速度，更流畅）
      let opacity = parseFloat(trail.style.opacity)
      let scale = 1
      let posX = x - 10
      let posY = y - 10
      const speed = Math.random() * 0.5 + 0.3

      const animateTrail = () => {
        opacity -= 0.008
        scale += 0.015
        posY += speed
        posX += (Math.random() - 0.5) * 1.5

        trail.style.opacity = opacity
        trail.style.transform = `scale(${scale})`
        trail.style.left = `${posX}px`
        trail.style.top = `${posY}px`

        if (opacity <= 0) {
          if (trail.parentNode) {
            mouseTrailContainer.value.removeChild(trail)
          }
          const index = trailElements.indexOf(trail)
          if (index > -1) {
            trailElements.splice(index, 1)
          }
          return false
        }
        return true
      }

      const trailUpdate = () => {
        if (animateTrail()) {
          requestAnimationFrame(trailUpdate)
        }
      }
      trailUpdate()
    }

    // 标签躲避逻辑
    let tags = []
    let tagAnimationId = null
    const tagConfig = {
      avoidRadius: 80,
      avoidSpeed: 5,
      returnSpeed: 0.1,
      container: null,
      collisionPadding: 10, // 标签之间的额外间距
      collisionSpeed: 3 // 碰撞分离速度
    }

    // 初始化标签
    const initTags = () => {
      const container = document.querySelector('.tags-container')
      if (!container) return
      tagConfig.container = container
      const containerRect = container.getBoundingClientRect()

      const tagElements = document.querySelectorAll('.skill-tag')
      tags = Array.from(tagElements).map(tag => {
        const rect = tag.getBoundingClientRect()
        // 获取技能熟练度
        const skillLevel = parseInt(tag.dataset.skill || 80)

        // 随机生成初始位置
        let initX, initY
        let attempts = 0
        const maxAttempts = 50

        // 初始位置也避免重叠
        do {
          initX = Math.random() * (containerRect.width - rect.width)
          initY = Math.random() * (containerRect.height - rect.height)
          attempts++
        } while (checkInitialCollision(initX, initY, rect.width, rect.height) && attempts < maxAttempts)

        // 添加熟练度进度条
        const progressBar = document.createElement('div')
        progressBar.className = 'skill-progress'
        progressBar.style.width = '0%'
        progressBar.style.opacity = '0'
        tag.appendChild(progressBar)

        // 入场动画后显示进度条
        setTimeout(() => {
          progressBar.style.width = `${skillLevel}%`
          progressBar.style.opacity = '1'
        }, 1000)

        return {
          element: tag,
          initX: initX,  // 保存随机初始位置
          initY: initY,
          currentX: initX,
          currentY: initY,
          width: rect.width,
          height: rect.height,
          velocityX: (Math.random() - 0.5) * 0.5, // 随机初始微小速度
          velocityY: (Math.random() - 0.5) * 0.5,
          skillLevel: skillLevel,
          pulseTimer: null
        }
      })

      // 应用随机初始位置到DOM
      tags.forEach((tag, index) => {
        // 标签入场动画
        tag.element.style.left = `${tag.currentX}px`
        tag.element.style.top = `${tag.currentY}px`
        tag.element.style.opacity = '0'
        tag.element.style.transform = 'scale(0) rotate(180deg)'

        setTimeout(() => {
          tag.element.style.opacity = '1'
          tag.element.style.transform = 'scale(1) rotate(0)'
        }, 300 + index * 100)

        // 添加交互效果
        tag.element.addEventListener('mouseenter', () => {
          tag.element.style.transform = 'scale(1.2) translateY(-10px) rotate(5deg)'
          tag.element.style.zIndex = 10
          tag.element.style.background = 'rgba(255, 107, 139, 0.4)'
          tag.element.style.color = '#fff'
          tag.element.style.boxShadow = '0 10px 25px rgba(255, 107, 139, 0.8)'

          // 脉冲效果
          tag.pulseTimer = setInterval(() => {
            tag.element.style.boxShadow = tag.element.style.boxShadow.includes('0 15px 30px')
                ? '0 10px 25px rgba(255, 107, 139, 0.8)'
                : '0 15px 30px rgba(255, 107, 139, 0.9)'
          }, 300)
        })

        tag.element.addEventListener('mouseleave', () => {
          tag.element.style.transform = ''
          tag.element.style.zIndex = 1
          tag.element.style.background = ''
          tag.element.style.color = ''
          tag.element.style.boxShadow = ''

          // 清除脉冲效果
          if (tag.pulseTimer) {
            clearInterval(tag.pulseTimer)
            tag.pulseTimer = null
          }
        })

        // 点击效果
        tag.element.addEventListener('click', () => {
          tag.element.style.transform = 'scale(1.3) rotate(10deg)'
          tag.element.style.boxShadow = '0 15px 30px rgba(255, 107, 139, 0.8)'

          // 震动效果
          let shakeCount = 0
          const shakeInterval = setInterval(() => {
            const shakeX = (Math.random() - 0.5) * 10
            const shakeY = (Math.random() - 0.5) * 10
            tag.element.style.transform = `scale(1.3) rotate(10deg) translate(${shakeX}px, ${shakeY}px)`
            shakeCount++
            if (shakeCount > 5) {
              clearInterval(shakeInterval)
              setTimeout(() => {
                tag.element.style.transform = ''
                tag.element.style.boxShadow = ''
              }, 100)
            }
          }, 50)
        })
      })
    }

    // 检查初始位置是否重叠
    const checkInitialCollision = (x, y, width, height) => {
      for (let i = 0; i < tags.length; i++) {
        const existingTag = tags[i]
        if (
            x < existingTag.currentX + existingTag.width + tagConfig.collisionPadding &&
            x + width + tagConfig.collisionPadding > existingTag.currentX &&
            y < existingTag.currentY + existingTag.height + tagConfig.collisionPadding &&
            y + height + tagConfig.collisionPadding > existingTag.currentY
        ) {
          return true
        }
      }
      return false
    }

    // 检测并处理标签碰撞
    const handleTagCollisions = () => {
      for (let i = 0; i < tags.length; i++) {
        for (let j = i + 1; j < tags.length; j++) {
          const tag1 = tags[i]
          const tag2 = tags[j]

          // 计算两个标签的中心
          const tag1CenterX = tag1.currentX + tag1.width / 2
          const tag1CenterY = tag1.currentY + tag1.height / 2
          const tag2CenterX = tag2.currentX + tag2.width / 2
          const tag2CenterY = tag2.currentY + tag2.height / 2

          // 计算距离
          const dx = tag2CenterX - tag1CenterX
          const dy = tag2CenterY - tag1CenterY
          const distance = Math.sqrt(dx * dx + dy * dy)

          // 最小距离（包含padding）
          const minDistance = (tag1.width + tag2.width) / 2 + tagConfig.collisionPadding

          // 如果发生碰撞
          if (distance < minDistance && distance > 0) {
            // 计算分离方向
            const angle = Math.atan2(dy, dx)
            const overlap = minDistance - distance

            // 分离两个标签
            const separationX = Math.cos(angle) * overlap * 0.5 * tagConfig.collisionSpeed
            const separationY = Math.sin(angle) * overlap * 0.5 * tagConfig.collisionSpeed

            // 应用分离
            tag1.currentX -= separationX
            tag1.currentY -= separationY
            tag2.currentX += separationX
            tag2.currentY += separationY

            // 边界检查
            tag1.currentX = Math.max(0, Math.min(tagConfig.container.clientWidth - tag1.width, tag1.currentX))
            tag1.currentY = Math.max(0, Math.min(tagConfig.container.clientHeight - tag1.height, tag1.currentY))
            tag2.currentX = Math.max(0, Math.min(tagConfig.container.clientWidth - tag2.width, tag2.currentX))
            tag2.currentY = Math.max(0, Math.min(tagConfig.container.clientHeight - tag2.height, tag2.currentY))
          }
        }
      }
    }

    // 更新标签位置
    const updateTagsPosition = () => {
      if (!tags.length || !tagConfig.container) return

      const containerRect = tagConfig.container.getBoundingClientRect()

      // 先处理鼠标躲避
      tags.forEach(tag => {
        const tagCenterX = containerRect.left + tag.currentX + tag.width / 2
        const tagCenterY = containerRect.top + tag.currentY + tag.height / 2
        const dx = mouseX - tagCenterX
        const dy = mouseY - tagCenterY
        const distance = Math.sqrt(dx * dx + dy * dy)

        // 鼠标躲避逻辑
        if (distance < tagConfig.avoidRadius) {
          const angle = Math.atan2(dy, dx)
          tag.currentX -= Math.cos(angle) * tagConfig.avoidSpeed
          tag.currentY -= Math.sin(angle) * tagConfig.avoidSpeed
        }

        // 添加微小的随机移动，增加动态效果
        tag.currentX += tag.velocityX
        tag.currentY += tag.velocityY

        // 边界限制
        tag.currentX = Math.max(0, Math.min(containerRect.width - tag.width, tag.currentX))
        tag.currentY = Math.max(0, Math.min(containerRect.height - tag.height, tag.currentY))

        // 碰到边界反弹
        if (tag.currentX <= 0 || tag.currentX >= containerRect.width - tag.width) {
          tag.velocityX *= -1
        }
        if (tag.currentY <= 0 || tag.currentY >= containerRect.height - tag.height) {
          tag.velocityY *= -1
        }
      })

      // 处理标签之间的碰撞
      handleTagCollisions()

      // 更新DOM位置
      tags.forEach(tag => {
        tag.element.style.left = `${tag.currentX}px`
        tag.element.style.top = `${tag.currentY}px`
      })

      tagAnimationId = requestAnimationFrame(updateTagsPosition)
    }

    // 适配移动端配置
    const adjustTagConfigForMobile = () => {
      if (window.innerWidth <= 768) {
        tagConfig.avoidRadius = 60
        tagConfig.avoidSpeed = 3
        tagConfig.collisionSpeed = 2
        // 移动端调整光标速度
        cursorConfig.followSpeed = 0.1
        cursorConfig.floatAmplitude = 2
      } else {
        tagConfig.avoidRadius = 80
        tagConfig.avoidSpeed = 5
        tagConfig.collisionSpeed = 3
        cursorConfig.followSpeed = 0.08
        cursorConfig.floatAmplitude = 3
      }

      // 重新计算容器尺寸
      if (tagConfig.container) {
        const containerRect = tagConfig.container.getBoundingClientRect()
        // 确保标签在容器内
        tags.forEach(tag => {
          tag.currentX = Math.max(0, Math.min(containerRect.width - tag.width, tag.currentX))
          tag.currentY = Math.max(0, Math.min(containerRect.height - tag.height, tag.currentY))
        })
      }
    }

    // 鼠标移动处理（确保轨迹生成）
    const handleMouseMove = (e) => {
      mouseX = e.clientX
      mouseY = e.clientY

      // 强制生成轨迹（修复缺失）
      createMouseTrail(e.clientX, e.clientY)
    }

    // 挂载时初始化
    onMounted(() => {
      // 页面入场动画
      document.body.classList.add('page-loaded')

      // 强制隐藏原生光标（核心修复）
      document.body.style.cursor = 'none !important'
      document.documentElement.style.cursor = 'none !important'

      // 雪花特效初始化
      if (snowCanvas.value) {
        snowEffectInstance = new SnowEffect(snowCanvas.value)
        snowEffectInstance.init()
      }

      // 初始化雪花鼠标 - 修复初始化逻辑
      if (snowCursor.value) {
        // 初始位置居中
        mouseX = window.innerWidth / 2
        mouseY = window.innerHeight / 2
        cursorX = mouseX - 14
        cursorY = mouseY - 14

        // 启动光标动画
        updateSnowCursor()
        // 确保光标显示完整
        snowCursor.value.style.display = 'block'
        snowCursor.value.style.opacity = '1'
        snowCursor.value.style.overflow = 'visible'
      }

      // 初始化标签
      initTags()
      adjustTagConfigForMobile()
      updateTagsPosition()

      // 添加事件监听（确保鼠标移动事件绑定）
      window.addEventListener('mousemove', handleMouseMove)
      window.addEventListener('resize', adjustTagConfigForMobile)
      window.addEventListener('scroll', handleScroll, { passive: true })

      // 初始化回到顶部按钮状态
      handleScroll()
    })

    // 卸载时清理
    onUnmounted(() => {
      // 恢复原生光标
      document.body.style.cursor = ''
      document.documentElement.style.cursor = ''

      // 清理光标动画
      if (cursorAnimationId) cancelAnimationFrame(cursorAnimationId)

      if (tagAnimationId) cancelAnimationFrame(tagAnimationId)
      if (trailAnimationId) cancelAnimationFrame(trailAnimationId)

      window.removeEventListener('mousemove', handleMouseMove)
      window.removeEventListener('resize', adjustTagConfigForMobile)
      window.removeEventListener('scroll', handleScroll)

      // 销毁雪花特效
      if (snowEffectInstance) snowEffectInstance.destroy()

      // 清除标签定时器
      tags.forEach(tag => {
        if (tag.pulseTimer) clearInterval(tag.pulseTimer)
        tag.element.removeEventListener('mouseenter', null)
        tag.element.removeEventListener('mouseleave', null)
        tag.element.removeEventListener('click', null)
      })

      // 清除轨迹元素
      trailElements.forEach(el => {
        if (el.parentNode) el.parentNode.removeChild(el)
      })
      trailElements = []
    })

    return {
      snowCanvas,
      snowCursor, // 返回正确的ref
      showQrModal,
      toHomePage,
      toggleQrModal,
      closeQrModal,
      backToTop,
      toggleTheme,
      backToTopBtn,
      mouseTrailContainer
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
  cursor: none !important; /* 强制所有元素隐藏光标 */
}

/* 隐藏原生光标，只显示雪花光标（强化） */
body, html {
  cursor: none !important;
  -webkit-user-select: none;
  user-select: none;
}

/* 页面入场动画 */
body {
  opacity: 0;
  transition: opacity 0.8s ease;
}

body.page-loaded {
  opacity: 1;
}

/* 页面容器（粉色可爱风） */
.skill-page {
  width: 100vw;
  min-height: 100vh;
  background-color: #fff8f9; /* 浅粉色背景 */
  color: #886677; /* 文字主色 */
  position: relative;
  overflow-x: hidden;
  padding-bottom: 0;
  transition: all 0.5s ease;
  cursor: none !important;
}

/* 主题切换过渡 */
.theme-transition {
  transition: background-color 0.5s ease, color 0.5s ease;
}

/* 亮色主题（适配粉色系） */
:global(.light-theme) .skill-page {
  background-color: #fff8f9;
  color: #886677;
}

:global(.light-theme) .nav-bar {
  background-color: rgba(255, 194, 209, 0.8);
}

:global(.light-theme) .nav-item {
  color: #886677;
}

:global(.light-theme) .nav-item.active {
  color: #ff6b8b;
}

/* 鼠标轨迹容器 */
.mouse-trail-container {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 999998 !important;
  overflow: visible;
}

/* 鼠标轨迹样式（粉色系） */
.mouse-trail {
  position: absolute;
  pointer-events: none;
  user-select: none;
  z-index: 999998;
  transition: none;
  filter: drop-shadow(0 0 3px rgba(255, 107, 139, 0.9));
  transform-origin: center;
  display: inline-block;
  line-height: 1;
  overflow: visible;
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

/* 雪花鼠标样式（粉色系） */
.snow-cursor {
  position: fixed;
  top: 0;
  left: 0;
  width: 28px;
  height: 28px;
  font-size: 28px;
  line-height: 28px;
  text-align: center;
  pointer-events: none;
  z-index: 9999999 !important; /* 超高层级，确保覆盖所有元素 */
  transform: translateZ(0);
  backface-visibility: hidden;
  will-change: transform;
  user-select: none;
  background: linear-gradient(135deg, #ff6b8b 0%, #ff87a2 50%, #ff6b8b 100%); /* 粉色渐变 */
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  filter: drop-shadow(0 0 8px rgba(255, 107, 139, 1))
  drop-shadow(0 0 15px rgba(255, 107, 139, 0.8))
  drop-shadow(0 0 20px rgba(255, 107, 139, 0.6)); /* 粉色阴影 */
  transition: none !important;
  display: inline-block !important; /* 确保字符显示完整 */
  opacity: 1 !important;
  visibility: visible !important;
  overflow: visible !important;
  white-space: nowrap;
}

/* 导航栏样式（粉色可爱风） */
.nav-bar {
  width: 100%;
  height: 70px;
  background-color: rgba(255, 194, 209, 0.8); /* 浅粉色背景 */
  position: fixed;
  top: 0;
  left: 0;
  z-index: 100;
  backdrop-filter: blur(5px);
  transition: all 0.3s ease;
  transform: translateY(-100%);
  animation: navSlideDown 0.8s ease 0.3s forwards;
  cursor: none !important;
  border-bottom: 2px solid #ffd6e0; /* 粉色边框 */
}

@keyframes navSlideDown {
  to { transform: translateY(0); }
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
  color: #ff6b8b; /* 主粉色 */
  display: flex;
  align-items: center;
  gap: 10px;
}

.nav-title-icon {
  animation: spinSlow 5s linear infinite;
}

@keyframes spinSlow {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.nav-right {
  display: flex;
  align-items: center;
  gap: 25px;
}

.nav-item {
  color: #886677; /* 次要文字色 */
  text-decoration: none;
  font-size: 14px;
  transition: color 0.3s;
  position: relative;
  padding: 5px 0;
  display: inline-block;
  cursor: none !important;
}

.nav-item-text {
  position: relative;
  z-index: 1;
  transition: all 0.3s ease;
}

.nav-item-line {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 0;
  height: 2px;
  background: linear-gradient(90deg, #ff6b8b, #ff87a2); /* 粉色渐变 */
  transition: width 0.3s ease;
  border-radius: 1px;
}

.nav-item:hover .nav-item-line {
  width: 100%;
}

.nav-item.active {
  color: #ff6b8b; /* 主粉色 */
  font-weight: bold;
}

.nav-item.active .nav-item-line {
  width: 100%;
}

.nav-item:hover {
  color: #ff6b8b; /* 主粉色 */
  transform: translateY(-2px);
}

.theme-toggle {
  font-size: 12px;
  color: #ff6b8b; /* 主粉色 */
  cursor: none !important;
  transition: all 0.3s ease;
  padding: 5px;
  border-radius: 50%;
}

.theme-toggle:hover {
  transform: scale(1.5) rotate(180deg);
  color: #ff87a2; /* 浅粉色 */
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
  padding-bottom: 80px;
  opacity: 0;
  transform: translateY(30px);
  animation: contentFadeIn 1s ease 0.5s forwards;
  cursor: none !important;
}

@keyframes contentFadeIn {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.bg-container {
  width: 100%;
  position: relative;
  background: url("https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/e63f77885b724c568f8e92706557acef.png~tplv-a9rns2rl98-24:720:720.png") no-repeat center center;
  background-size: cover;
  padding: 20px;
  border-radius: 24px; /* 大圆角 */
  transition: transform 0.1s ease-out;
  border: 2px solid #ffd6e0; /* 粉色边框 */
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1); /* 粉色阴影 */
}

.bg-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(255, 194, 209, 0.6); /* 浅粉色遮罩 */
  border-radius: 24px; /* 大圆角 */
  z-index: 0;
}

/* 技能标题（粉色系） */
.skill-header {
  text-align: center;
  margin-bottom: 20px;
  position: relative;
  z-index: 2;
}

.skill-title {
  font-size: 28px;
  color: #ff6b8b; /* 主粉色 */
  position: relative;
  display: inline-block;
  margin-bottom: 15px;
  height: 40px;
  overflow: hidden;
}

.title-char {
  display: inline-block;
  opacity: 0;
  transform: translateY(20px);
  animation: charFadeIn 0.5s ease forwards;
}

@keyframes charFadeIn {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.title-decoration {
  width: 80px;
  height: 4px;
  background: linear-gradient(90deg, #ff6b8b, #ff87a2); /* 粉色渐变 */
  margin: 10px auto 0;
  border-radius: 2px;
  animation: decorationExpand 1s ease 1s forwards;
  width: 0;
}

@keyframes decorationExpand {
  to {
    width: 80px;
  }
}

.skill-subtitle {
  font-size: 18px;
  color: #ff6b8b; /* 主粉色 */
  opacity: 0;
  transform: translateY(10px);
  animation: subtitleFadeIn 0.5s ease 1.5s forwards;
}

@keyframes subtitleFadeIn {
  to {
    opacity: 0.8;
    transform: translateY(0);
  }
}

/* 标签容器 */
.skills-tag-cloud {
  text-align: center;
}

.tags-container {
  position: relative !important;
  min-height: 400px !important;
  max-width: 900px !important;
  margin: 0 auto !important;
  background: transparent !important;
  padding: 0 !important;
  border-radius: 0 !important;
  overflow: visible !important;
  transition: transform 0.1s ease-out;
}

/* 标签样式（粉色可爱风） */
.skill-tag {
  padding: 8px 16px;
  border-radius: 20px; /* 圆角 */
  font-size: 14px;
  background: rgba(255, 107, 139, 0.2); /* 浅粉色背景 */
  color: #ff6b8b; /* 主粉色 */
  border: 1px solid rgba(255, 107, 139, 0.3); /* 粉色边框 */
  position: absolute !important;
  display: inline-block !important;
  z-index: 1;
  animation: float 3s ease-in-out infinite;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  will-change: top, left, transform, box-shadow, background, color;
  cursor: none !important;
  overflow: hidden;
}

/* 技能进度条（粉色系） */
.skill-progress {
  position: absolute;
  bottom: 0;
  left: 0;
  height: 2px;
  background: linear-gradient(90deg, #ff6b8b, #ff87a2); /* 粉色渐变 */
  border-radius: 1px;
  transition: width 1s ease, opacity 0.5s ease;
  opacity: 0;
}

/* 标签动画延迟 */
.skill-tag:nth-child(1) { animation-delay: 0s; }
.skill-tag:nth-child(2) { animation-delay: 0.2s; }
.skill-tag:nth-child(3) { animation-delay: 0.4s; }
.skill-tag:nth-child(4) { animation-delay: 0.6s; }
.skill-tag:nth-child(5) { animation-delay: 0.8s; }
.skill-tag:nth-child(6) { animation-delay: 1s; }
.skill-tag:nth-child(7) { animation-delay: 1.2s; }
.skill-tag:nth-child(8) { animation-delay: 1.4s; }
.skill-tag:nth-child(9) { animation-delay: 1.6s; }
.skill-tag:nth-child(10) { animation-delay: 1.8s; }
.skill-tag:nth-child(11) { animation-delay: 2s; }
.skill-tag:nth-child(12) { animation-delay: 2.2s; }

/* 增强的浮动动画 */
@keyframes float {
  0% {
    transform: translateY(0) scale(1);
    box-shadow: 0 4px 12px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
  }
  50% {
    transform: translateY(-8px) scale(1.05);
    box-shadow: 0 8px 16px rgba(255, 107, 139, 0.4); /* 粉色阴影 */
  }
  100% {
    transform: translateY(0) scale(1);
    box-shadow: 0 4px 12px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
  }
}

/* 增强的hover效果（粉色系） */
.skill-tag:hover {
  transform: translateY(-10px) scale(1.1) !important;
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.8) !important; /* 粉色阴影 */
  background: rgba(255, 107, 139, 0.4) !important; /* 深粉色背景 */
  color: #fff !important; /* 白色文字 */
  border-color: rgba(255, 107, 139, 0.8) !important; /* 粉色边框 */
  z-index: 10 !important;
}

/* 回到顶部按钮（粉色系） */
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
  pointer-events: none;
  color: transparent;
  font-size: 0;
  opacity: 0;
  transition: opacity 0.3s ease, transform 0.3s ease;
}

.back-to-top.btn-active {
  animation: btnBounce 0.5s ease;
}

@keyframes btnBounce {
  0%, 100% { transform: translateX(-50%) scale(1); }
  50% { transform: translateX(-50%) scale(1.2) translateY(-10px); }
}

.back-to-top .bow-left {
  position: absolute;
  top: 8px;
  left: 4px;
  width: 25px;
  height: 25px;
  border: 2px solid #ff6b8b; /* 粉色边框 */
  border-radius: 50%;
  border-bottom: none;
  border-left: none;
  transform: rotate(-45deg);
  background: transparent;
  display: block !important;
  transition: all 0.3s ease;
}

.back-to-top:hover .bow-left,
.back-to-top:hover .bow-right {
  border-color: #ff87a2; /* 浅粉色 */
}

.back-to-top .bow-right {
  position: absolute;
  top: 8px;
  right: 4px;
  width: 25px;
  height: 25px;
  border: 2px solid #ff6b8b; /* 粉色边框 */
  border-radius: 50%;
  border-bottom: none;
  border-right: none;
  transform: rotate(45deg);
  background: transparent;
  display: block !important;
  transition: all 0.3s ease;
}

.back-to-top .bow-string {
  position: absolute;
  left: 50%;
  top: 8px;
  bottom: 8px;
  width: 1px;
  background: #ff6b8b; /* 粉色 */
  transform: translateX(-50%);
  display: block !important;
  transition: all 0.3s ease;
}

.back-to-top:hover .bow-string,
.back-to-top:hover .arrow {
  background: #ff87a2; /* 浅粉色 */
}

.back-to-top .arrow {
  position: absolute;
  left: 50%;
  bottom: 12px;
  transform: translateX(-50%);
  width: 2px;
  height: 30px;
  background: #ff6b8b; /* 粉色 */
  display: block !important;
  transition: all 0.3s ease;
}

.back-to-top .arrow::before {
  content: "";
  position: absolute;
  top: 0;
  left: 50%;
  transform: translateX(-50%) rotate(45deg);
  width: 5px;
  height: 5px;
  border-top: 2px solid #ff6b8b; /* 粉色边框 */
  border-left: 2px solid #ff6b8b; /* 粉色边框 */
  background: transparent;
  transition: all 0.3s ease;
}

.back-to-top:hover .arrow::before {
  border-top-color: #ff87a2; /* 浅粉色 */
  border-left-color: #ff87a2; /* 浅粉色 */
}

.back-to-top .arrow::after {
  content: "❅";
  position: absolute;
  left: calc(50% - 5px);
  bottom: -4px;
  width: 7px;
  height: 7px;
  font-size: 14px;
  color: #ff6b8b; /* 粉色 */
  text-align: center;
  line-height: 7px;
  filter: drop-shadow(0 0 2px rgba(255, 107, 139, 0.9)); /* 粉色阴影 */
  display: block !important;
  opacity: 1 !important;
  transition: all 0.3s ease;
  animation: snowSpin 2s linear infinite;
}

@keyframes snowSpin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.back-to-top:hover .arrow::after {
  color: #ff87a2; /* 浅粉色 */
  filter: drop-shadow(0 0 2px rgba(255, 135, 162, 0.9)); /* 浅粉色阴影 */
}

.back-to-top:active .arrow {
  transform: translateX(-50%) translateY(-30px);
}

/* 二维码弹窗（粉色可爱风） */
.qr-modal-mask {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background-color: rgba(255, 194, 209, 0.85); /* 浅粉色背景 */
  backdrop-filter: blur(8px);
  z-index: 999999;
  display: flex;
  align-items: center;
  justify-content: center;
  animation: fadeIn 0.3s ease;
  cursor: none !important;
}

.qr-modal-content {
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 大圆角 */
  padding: 30px;
  width: 100%;
  max-width: 320px;
  border: 2px solid #ff6b8b; /* 粉色边框 */
  box-shadow: 0 10px 30px rgba(255, 107, 139, 0.4); /* 粉色阴影 */
  animation: scaleIn 0.3s ease;
  position: relative;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  opacity: 1;
  transform: scale(1) rotate(0);
}

.qr-modal-close {
  position: absolute;
  top: 15px;
  right: 15px;
  background: transparent;
  border: none;
  color: #886677; /* 次要文字色 */
  font-size: 24px;
  transition: all 0.2s ease;
  width: 30px;
  height: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: none !important;
}

.qr-modal-close:hover {
  color: #ff6b8b; /* 主粉色 */
  transform: scale(1.1) rotate(90deg);
}

.qr-modal-header {
  text-align: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid rgba(255, 107, 139, 0.2); /* 粉色边框 */
}

.qr-modal-header h3 {
  font-size: 20px;
  color: #ff6b8b; /* 主粉色 */
  margin-bottom: 5px;
}

.qr-modal-header p {
  font-size: 14px;
  color: #886677; /* 次要文字色 */
}

.qr-modal-body {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.qr-modal-img {
  width: 200px;
  height: 200px;
  border-radius: 20px; /* 圆角 */
  border: 2px solid #ff6b8b; /* 粉色边框 */
  box-shadow: 0 4px 12px rgba(255, 107, 139, 0.3); /* 粉色阴影 */
  transition: all 0.3s ease;
}

.qr-modal-img:hover {
  transform: scale(1.05);
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.5); /* 粉色阴影 */
}

.qr-modal-footer {
  text-align: center;
  padding-top: 15px;
  border-top: 1px solid rgba(255, 107, 139, 0.2); /* 粉色边框 */
}

.qr-modal-footer p {
  font-size: 14px;
  color: #886677; /* 次要文字色 */
  line-height: 1.6;
}

/* 底部栏（粉色可爱风） */
.custom-footer {
  width: 100%;
  background-color: #fff8f9; /* 浅粉色背景 */
  border-top: 2px solid #ff6b8b; /* 粉色边框 */
  padding: 15px 20px;
  position: relative;
  z-index: 2;
  transition: all 0.3s ease;
  opacity: 0;
  transform: translateY(20px);
  animation: footerFadeIn 0.8s ease 1s forwards;
  cursor: none !important;
}

@keyframes footerFadeIn {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.footer-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  padding-bottom: 10px;
  border-bottom: 1px solid #ffd6e0; /* 粉色边框 */
}

.update-container {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 5px 10px;
  border-radius: 20px; /* 圆角 */
  transition: all 0.3s ease;
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
}
.update-container:hover {
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(255, 194, 209, 0.15)); /* 粉色渐变 */
  transform: translateY(-2px);
  box-shadow: 0 4px 10px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
}
.update-icon {
  font-size: 16px;
  color: #ff6b8b; /* 主粉色 */
  transition: transform 0.3s ease;
}
.update-container:hover .update-icon {
  transform: rotate(15deg);
}
.update-time {
  color: #886677; /* 次要文字色 */
  font-size: 14px;
  transition: color 0.3s ease;
}
.update-container:hover .update-time {
  color: #ff6b8b; /* 主粉色 */
}

.social-links {
  display: flex;
  gap: 20px;
}
.social-link {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #886677; /* 次要文字色 */
  text-decoration: none;
  font-size: 14px;
  padding: 5px 10px;
  border-radius: 20px; /* 圆角 */
  transition: all 0.3s ease;
  cursor: none !important;
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
}
.social-link:hover {
  color: #ff6b8b; /* 主粉色 */
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(255, 194, 209, 0.15)); /* 粉色渐变 */
  transform: translateY(-3px) rotate(2deg);
  box-shadow: 0 4px 10px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
}
.social-icon {
  font-size: 16px;
  color: #ff6b8b; /* 主粉色 */
  transition: transform 0.3s ease;
}
.social-link:hover .social-icon {
  transform: rotate(360deg);
}
.social-text {
  transition: transform 0.3s ease;
}
.social-link:hover .social-text {
  transform: translateY(-2px);
  color: #ff6b8b; /* 主粉色 */
}

.footer-bottom {
  text-align: center;
  font-size: 12px;
  color: #886677; /* 次要文字色 */
}
.copyright-text {
  background: linear-gradient(90deg, #ff6b8b, #ff87a2, #ffd6e0); /* 粉色渐变 */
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

/* 动画定义 */
@keyframes fadeIn {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}

@keyframes scaleIn {
  from { opacity: 0; transform: scale(0.9); }
  to { opacity: 1; transform: scale(1); }
}

/* 响应式适配 */
@media (max-width: 768px) {
  .skill-title {
    font-size: 28px;
  }

  .tags-container {
    min-height: 500px !important;
  }

  .skill-tag {
    font-size: 12px !important;
    padding: 6px 12px !important;
  }

  .footer-top {
    flex-direction: column;
    gap: 10px;
    text-align: center;
  }

  .mouse-trail {
    font-size: 8px !important;
  }

  /* 移动端雪花光标调整 */
  .snow-cursor {
    font-size: 24px !important;
    width: 24px !important;
    height: 24px !important;
    line-height: 24px !important;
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

  .social-links {
    flex-direction: column;
    gap: 8px;
  }
}
</style>