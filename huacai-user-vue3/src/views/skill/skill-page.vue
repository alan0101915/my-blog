<template>
  <div class="skill-page">
    <!-- 粉色背景层（优化层次感，去掉杂乱网格） -->
    <div class="pink-bg-layer"></div>
    <div class="pink-glow-layer"></div>

    <!-- 星星鼠标容器（使用导入的 StarMouse 类） -->
    <div ref="starElement" class="star-cursor"></div>
    <div id="snow-trail-container" class="trail-container"></div>

    <!-- 顶部导航栏（优化质感，更柔和） -->
    <nav class="nav-bar" ref="navBar">
      <div class="nav-container">
        <div class="nav-left">
          <span class="nav-title-icon">💖</span>
          <span class="nav-title-text">我的技能长卷 | Skill Scroll</span>
        </div>
        <div class="nav-right">
          <div class="nav-items-wrapper">
            <a href="#home" class="nav-item">首页</a>
            <a href="#core-skill" class="nav-item">核心技能</a>
            <a href="#project-skill" class="nav-item">项目关联</a>
            <a href="#evaluate" class="nav-item">自我评估</a>
            <a href="#contact" class="nav-item">联系我</a>
          </div>
          <span class="theme-toggle" @click="toggleTheme">●</span>
        </div>
      </div>
    </nav>

    <!-- 长页面主内容（优化间距和排版） -->
    <main class="main-content">
      <!-- 模块1：首页横幅（首屏，优化视觉冲击力） -->
      <section id="home" class="section home-section">
        <div class="home-container reveal-item">
          <h1 class="home-title">
            <span class="title-pink">我的</span>技能展示
            <br>
            <small>持续学习 · 不断精进</small>
          </h1>
          <div class="home-desc">
            专注前端开发，热爱粉色系设计，擅长用代码打造兼具美观与功能的产品
          </div>
          <button class="scroll-down-btn" @click="scrollToNext('#core-skill')">
            向下探索 <i class="arrow-down">↓</i>
          </button>
        </div>
      </section>

      <!-- 模块2：核心技能（优化卡片质感，更精致） -->
      <section id="core-skill" class="section core-skill-section">
        <div class="section-header reveal-item">
          <h2 class="section-title">✨ 核心技能</h2>
          <div class="section-divider"></div>
          <p class="section-subtitle">深耕技术栈，夯实基础，提升核心竞争力</p>
        </div>

        <div class="skill-cards-container">
          <!-- 前端技能组 -->
          <div class="skill-card reveal-item" data-delay="0.1s">
            <div class="card-header">
              <div class="card-icon frontend-icon">🌐</div>
              <h3 class="card-title">前端开发</h3>
              <div class="card-badge">核心精通</div>
            </div>
            <div class="card-body">
              <div class="skill-item" v-for="skill in frontendSkills" :key="skill.name">
                <div class="skill-info">
                  <span class="skill-name">{{ skill.name }}</span>
                  <span class="skill-level">{{ skill.level }}%</span>
                </div>
                <div class="progress-bar">
                  <div class="progress-fill" :style="{width: skill.level + '%', background: skill.color}"></div>
                </div>
                <p class="skill-desc">{{ skill.desc }}</p>
              </div>
            </div>
          </div>

          <!-- 后端技能组 -->
          <div class="skill-card reveal-item" data-delay="0.2s">
            <div class="card-header">
              <div class="card-icon backend-icon">🖥️</div>
              <h3 class="card-title">后端开发</h3>
              <div class="card-badge">进阶掌握</div>
            </div>
            <div class="card-body">
              <div class="skill-item" v-for="skill in backendSkills" :key="skill.name">
                <div class="skill-info">
                  <span class="skill-name">{{ skill.name }}</span>
                  <span class="skill-level">{{ skill.level }}%</span>
                </div>
                <div class="progress-bar">
                  <div class="progress-fill" :style="{width: skill.level + '%', background: skill.color}"></div>
                </div>
                <p class="skill-desc">{{ skill.desc }}</p>
              </div>
            </div>
          </div>

          <!-- UI/UX设计组 -->
          <div class="skill-card reveal-item" data-delay="0.3s">
            <div class="card-header">
              <div class="card-icon design-icon">🎨</div>
              <h3 class="card-title">UI/UX 设计</h3>
              <div class="card-badge">辅助技能</div>
            </div>
            <div class="card-body">
              <div class="skill-item" v-for="skill in designSkills" :key="skill.name">
                <div class="skill-info">
                  <span class="skill-name">{{ skill.name }}</span>
                  <span class="skill-level">{{ skill.level }}%</span>
                </div>
                <div class="progress-bar">
                  <div class="progress-fill" :style="{width: skill.level + '%', background: skill.color}"></div>
                </div>
                <p class="skill-desc">{{ skill.desc }}</p>
              </div>
            </div>
          </div>

          <!-- 开发工具组 -->
          <div class="skill-card reveal-item" data-delay="0.4s">
            <div class="card-header">
              <div class="card-icon tools-icon">🔧</div>
              <h3 class="card-title">开发工具</h3>
              <div class="card-badge">必备熟练</div>
            </div>
            <div class="card-body">
              <div class="skill-item" v-for="skill in toolsSkills" :key="skill.name">
                <div class="skill-info">
                  <span class="skill-name">{{ skill.name }}</span>
                  <span class="skill-level">{{ skill.level }}%</span>
                </div>
                <div class="progress-bar">
                  <div class="progress-fill" :style="{width: skill.level + '%', background: skill.color}"></div>
                </div>
                <p class="skill-desc">{{ skill.desc }}</p>
              </div>
            </div>
          </div>
        </div>
      </section>

      <!-- 模块3：项目关联技能 -->
      <section id="project-skill" class="section project-skill-section">
        <div class="section-header reveal-item">
          <h2 class="section-title">🚀 项目关联技能</h2>
          <div class="section-divider"></div>
          <p class="section-subtitle">技能与项目结合，落地实践，积累实战经验</p>
        </div>

        <div class="project-skill-container">
          <!-- 项目1 -->
          <div class="project-card reveal-item" data-delay="0.1s">
            <div class="project-card-left">
              <img
                  src="https://via.placeholder.com/300/fff8f9/ff6b8b?text=粉色商城项目"
                  alt="粉色商城项目"
                  class="project-img"
              >
            </div>
            <div class="project-card-right">
              <h3 class="project-title">粉色商城前台系统</h3>
              <p class="project-desc">
                一款主打粉色风格的电商商城前台，包含商品展示、购物车、订单提交等核心功能，界面清新甜美，交互流畅。
              </p>
              <div class="project-skill-tags">
                <span class="skill-tag" v-for="tag in project1Skills" :key="tag">{{ tag }}</span>
              </div>
              <div class="project-skill-desc">
                <strong>核心技能落地：</strong> Vue3 + Element Plus（粉色主题定制） + Axios 接口请求 + Vue Router 路由守卫
              </div>
            </div>
          </div>

          <!-- 项目2 -->
          <div class="project-card reveal-item" data-delay="0.2s">
            <div class="project-card-left">
              <img
                  src="https://via.placeholder.com/300/fff8f9/ff6b8b?text=个人博客项目"
                  alt="个人博客项目"
                  class="project-img"
              >
            </div>
            <div class="project-card-right">
              <h3 class="project-title">个人技术博客系统</h3>
              <p class="project-desc">
                记录个人学习心得和技术总结的博客系统，支持文章发布、分类、评论、搜索等功能，响应式适配移动端。
              </p>
              <div class="project-skill-tags">
                <span class="skill-tag" v-for="tag in project2Skills" :key="tag">{{ tag }}</span>
              </div>
              <div class="project-skill-desc">
                <strong>核心技能落地：</strong> Vue3 + Vite + Markdown 解析 + Node.js（后端接口） + MySQL 数据存储
              </div>
            </div>
          </div>

          <!-- 项目3 -->
          <div class="project-card reveal-item" data-delay="0.3s">
            <div class="project-card-left">
              <img
                  src="https://via.placeholder.com/300/fff8f9/ff6b8b?text=粉色待办项目"
                  alt="粉色待办项目"
                  class="project-img"
              >
            </div>
            <div class="project-card-right">
              <h3 class="project-title">粉色简约待办工具</h3>
              <p class="project-desc">
                一款轻量级待办事项管理工具，支持待办添加、标记完成、删除、筛选等功能，本地存储数据，无需后端支持。
              </p>
              <div class="project-skill-tags">
                <span class="skill-tag" v-for="tag in project3Skills" :key="tag">{{ tag }}</span>
              </div>
              <div class="project-skill-desc">
                <strong>核心技能落地：</strong> Vue3 + Pinia 状态管理 + LocalStorage 本地存储 + CSS 动画优化
              </div>
            </div>
          </div>
        </div>
      </section>

      <!-- 模块4：自我评估与未来规划 -->
      <section id="evaluate" class="section evaluate-section">
        <div class="section-header reveal-item">
          <h2 class="section-title">📈 自我评估 & 未来规划</h2>
          <div class="section-divider"></div>
          <p class="section-subtitle">客观认识自我，明确未来方向，持续成长</p>
        </div>

        <div class="evaluate-container">
          <!-- 自我评估 -->
          <div class="evaluate-card reveal-item" data-delay="0.1s">
            <h3 class="evaluate-card-title">🔍 自我评估</h3>
            <div class="evaluate-content">
              <ul class="evaluate-list">
                <li>✅ <strong>优势：</strong> 前端基础扎实，熟悉 Vue3 生态，审美在线，擅长粉色系界面定制，注重交互细节。</li>
                <li>✅ <strong>实战：</strong> 有多个独立项目开发经验，能够独立完成前台系统的从0到1搭建与上线。</li>
                <li>⚠️ <strong>不足：</strong> 后端技术深度不足，大型项目架构设计经验欠缺，跨端开发能力有待提升。</li>
                <li>⚠️ <strong>改进：</strong> 后续将深耕后端技术，学习微前端、跨端开发，提升大型项目把控能力。</li>
              </ul>

              <!-- 技能雷达图（优化样式） -->
              <div class="radar-chart-container">
                <h4 class="radar-title">技能分布雷达图</h4>
                <div class="radar-chart" ref="radarChart"></div>
              </div>
            </div>
          </div>

          <!-- 未来规划 -->
          <div class="plan-card reveal-item" data-delay="0.2s">
            <h3 class="plan-card-title">🚩 未来学习规划</h3>
            <div class="plan-content">
              <div class="plan-stage">
                <h4 class="stage-title">短期规划（3-6个月）</h4>
                <ul class="stage-list">
                  <li>深入学习 Vue3 源码，理解底层原理</li>
                  <li>掌握 TypeScript 全流程开发，提升代码健壮性</li>
                  <li>学习微前端架构，完成一个微前端实战项目</li>
                  <li>优化现有项目，提升页面性能与用户体验</li>
                </ul>
              </div>

              <div class="plan-stage">
                <h4 class="stage-title">中长期规划（6-12个月）</h4>
                <ul class="stage-list">
                  <li>学习 React 生态，掌握跨框架开发能力</li>
                  <li>深入学习 Node.js + Koa，搭建完整的全栈项目</li>
                  <li>学习 uni-app，实现跨端（小程序/APP/网页）开发</li>
                  <li>关注前端前沿技术，如 Web Assembly、AI 辅助开发</li>
                </ul>
              </div>
            </div>
          </div>
        </div>
      </section>

      <!-- 模块5：联系我 -->
      <section id="contact" class="section contact-section">
        <div class="section-header reveal-item">
          <h2 class="section-title">💌 联系我</h2>
          <div class="section-divider"></div>
          <p class="section-subtitle">欢迎交流技术，探讨项目，期待与你共同成长</p>
        </div>

        <div class="contact-container reveal-item">
          <div class="contact-card">
            <div class="contact-info">
              <div class="contact-item">
                <i class="contact-icon">📧</i>
                <span class="contact-text">邮箱：3379435334@qq.com</span>
              </div>
              <div class="contact-item">
                <i class="contact-icon">💻</i>
                <span class="contact-text">GitHub：@gaoyuxuan</span>
              </div>
              <div class="contact-item">
                <i class="contact-icon">🎿</i>
                <span class="contact-text">Gitee：@gaoyuxuan</span>
              </div>
            </div>

            <div class="contact-qr">
              <img
                  src="https://via.placeholder.com/200/fff8f9/ff6b8b?text=微信二维码"
                  alt="微信二维码"
                  class="qr-img"
              >
              <p class="qr-desc">扫码添加微信，备注「技术交流」</p>
            </div>
          </div>

          <div class="contact-message">
            <h3 class="message-title">留言板（简易版）</h3>
            <form class="message-form">
              <div class="form-item">
                <label for="name" class="form-label">姓名</label>
                <input type="text" id="name" class="form-input" placeholder="请输入你的姓名">
              </div>
              <div class="form-item">
                <label for="email" class="form-label">邮箱</label>
                <input type="email" id="email" class="form-input" placeholder="请输入你的邮箱">
              </div>
              <div class="form-item">
                <label for="message" class="form-label">留言内容</label>
                <textarea id="message" class="form-textarea" rows="5" placeholder="请输入你想交流的内容..."></textarea>
              </div>
              <button type="button" class="form-submit-btn">提交留言</button>
            </form>
          </div>
        </div>
      </section>
    </main>

    <!-- 底部栏（优化样式） -->
    <footer class="custom-footer">
      <div class="footer-container">
        <div class="footer-bottom">
          <p class="copyright-text">© 2026 我的粉色技能长卷 | All Rights Reserved | 持续更新中...</p>
        </div>
      </div>
    </footer>

    <!-- 回到顶部按钮（优化质感） -->
    <button class="back-to-top" @click="backToTop" ref="backToTopBtn">
      <span class="arrow-up">↑</span>
    </button>
  </div>
</template>

<script>
import { ref, onMounted, onUnmounted, reactive } from 'vue'
// 导入 StarMouse 类（路径对应：src/utils/index.js，根据你的目录结构调整）
import { StarMouse } from '../../utils/index.js'

export default {
  name: 'SkillLongPage',
  setup() {
    // 导航栏、回到顶部按钮引用
    const navBar = ref(null)
    const backToTopBtn = ref(null)
    const radarChart = ref(null)
    const starElement = ref(null)

    // 主题切换
    const isDarkTheme = ref(false)

    // 星星鼠标实例
    let starMouseInstance = null

    // 核心技能数据
    const frontendSkills = reactive([
      {
        name: 'Vue3',
        level: 95,
        color: 'linear-gradient(90deg, #ff6b8b, #ff87a2)',
        desc: '精通 Vue3 组合式 API、Pinia 状态管理、Vue Router 路由配置，能够独立搭建大型 Vue 项目架构。'
      },
      {
        name: 'JavaScript',
        level: 90,
        color: 'linear-gradient(90deg, #ff87a2, #ff9eb2)',
        desc: '精通 ES6+ 语法特性，掌握闭包、原型、异步编程（Promise/async/await），能够手写常用工具函数。'
      },
      {
        name: 'HTML5',
        level: 88,
        color: 'linear-gradient(90deg, #ff9eb2, #ffb6c1)',
        desc: '精通 HTML5 语义化标签、表单新特性、Canvas 基础，能够搭建结构清晰、可访问性强的页面结构。'
      },
      {
        name: 'CSS3',
        level: 85,
        color: 'linear-gradient(90deg, #ffb6c1, #ffc2d1)',
        desc: '精通 CSS3 弹性盒、网格布局、动画过渡、渐变效果，擅长定制粉色系主题样式，提升页面美观度。'
      },
      {
        name: 'React',
        level: 75,
        color: 'linear-gradient(90deg, #ffc2d1, #ffd6e0)',
        desc: '掌握 React 基础语法、Hooks 钩子函数、React Router 路由，能够完成简单 React 项目的开发与调试。'
      }
    ])

    const backendSkills = reactive([
      {
        name: 'Node.js',
        level: 80,
        color: 'linear-gradient(90deg, #ff6b8b, #ff87a2)',
        desc: '掌握 Node.js 基础语法、模块化开发，能够搭建简单的后端服务，处理接口请求与数据返回。'
      },
      {
        name: 'MySQL',
        level: 70,
        color: 'linear-gradient(90deg, #ff87a2, #ff9eb2)',
        desc: '掌握 MySQL 基础语法、增删改查操作、联表查询、索引优化，能够设计简单的数据库表结构。'
      },
      {
        name: 'Express',
        level: 75,
        color: 'linear-gradient(90deg, #ff9eb2, #ffb6c1)',
        desc: '掌握 Express 框架的使用，能够搭建后端接口服务，处理跨域、中间件配置、接口路由设计等需求。'
      },
      {
        name: 'Koa',
        level: 65,
        color: 'linear-gradient(90deg, #ffb6c1, #ffc2d1)',
        desc: '了解 Koa 框架的核心特性，能够搭建简单的后端服务，掌握 async/await 异步处理方式。'
      }
    ])

    const designSkills = reactive([
      {
        name: 'Figma',
        level: 78,
        color: 'linear-gradient(90deg, #ff6b8b, #ff87a2)',
        desc: '掌握 Figma 基础操作，能够设计粉色系页面原型、UI 界面，完成从设计到开发的还原工作。'
      },
      {
        name: 'PS',
        level: 70,
        color: 'linear-gradient(90deg, #ff87a2, #ff9eb2)',
        desc: '掌握 Photoshop 基础操作，能够处理图片、调整色彩、制作简单的图片素材，适配项目开发需求。'
      },
      {
        name: 'UI 配色',
        level: 85,
        color: 'linear-gradient(90deg, #ff9eb2, #ffb6c1)',
        desc: '擅长粉色系配色方案设计，能够搭配出清新、甜美、协调的页面色彩，提升用户视觉体验。'
      }
    ])

    const toolsSkills = reactive([
      {
        name: 'Git',
        level: 88,
        color: 'linear-gradient(90deg, #ff6b8b, #ff87a2)',
        desc: '精通 Git 基础命令、分支管理、提交规范、远程仓库操作，能够协同开发并解决常见的冲突问题。'
      },
      {
        name: 'Vite',
        level: 85,
        color: 'linear-gradient(90deg, #ff87a2, #ff9eb2)',
        desc: '精通 Vite 构建工具的使用，能够配置项目环境、优化构建速度、定制打包规则，提升开发效率。'
      },
      {
        name: 'Element Plus',
        level: 82,
        color: 'linear-gradient(90deg, #ff9eb2, #ffb6c1)',
        desc: '精通 Element Plus 组件库的使用，能够定制粉色系主题样式，封装常用业务组件，提升开发效率。'
      },
      {
        name: 'Docker',
        level: 65,
        color: 'linear-gradient(90deg, #ffb6c1, #ffc2d1)',
        desc: '了解 Docker 基础概念与操作，能够打包简单的项目镜像，部署到服务器并运行。'
      },
      {
        name: 'Linux',
        level: 70,
        color: 'linear-gradient(90deg, #ffc2d1, #ffd6e0)',
        desc: '掌握 Linux 基础命令，能够完成服务器的简单配置、项目部署、日志查看等操作。'
      }
    ])

    // 项目关联技能标签
    const project1Skills = reactive(['Vue3', 'Element Plus', 'Axios', 'Vue Router', 'CSS 渐变'])
    const project2Skills = reactive(['Vue3', 'Vite', 'Markdown', 'Node.js', 'MySQL'])
    const project3Skills = reactive(['Vue3', 'Pinia', 'LocalStorage', 'CSS 动画', '响应式布局'])

    // 切换主题（粉色深浅切换，优化过渡）
    const toggleTheme = () => {
      isDarkTheme.value = !isDarkTheme.value
      document.documentElement.classList.toggle('light-pink-theme', !isDarkTheme.value)
      document.documentElement.classList.toggle('dark-pink-theme', isDarkTheme.value)

      // 主题切换动画
      const skillPage = document.querySelector('.skill-page')
      skillPage.classList.add('theme-transition')
      setTimeout(() => {
        skillPage.classList.remove('theme-transition')
      }, 500)
    }

    // 滚动到指定模块
    const scrollToNext = (selector) => {
      const element = document.querySelector(selector)
      if (element) {
        element.scrollIntoView({
          behavior: 'smooth',
          block: 'start'
        })
      }
    }

    // 回到顶部
    const backToTop = () => {
      // 平滑回到顶部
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

    // 滚动监听：导航栏样式变化、回到顶部按钮显示、入场动画触发
    const handleScroll = () => {
      const scrollY = window.pageYOffset

      // 导航栏样式变化
      if (navBar.value) {
        if (scrollY > 100) {
          navBar.value.classList.add('nav-scrolled')
        } else {
          navBar.value.classList.remove('nav-scrolled')
        }
      }

      // 回到顶部按钮显示/隐藏
      if (backToTopBtn.value) {
        backToTopBtn.value.style.opacity = scrollY > 500 ? '1' : '0'
        backToTopBtn.value.style.pointerEvents = scrollY > 500 ? 'auto' : 'none'
      }

      // 触发入场动画（元素进入视口后显示）
      const revealItems = document.querySelectorAll('.reveal-item')
      revealItems.forEach(item => {
        const itemTop = item.getBoundingClientRect().top
        const windowHeight = window.innerHeight

        // 元素顶部进入视口下方100px时触发动画
        if (itemTop < windowHeight - 100) {
          const delay = item.dataset.delay || '0s'
          item.style.animationDelay = delay
          item.classList.add('revealed')
        }
      })
    }

    // 初始化粉色雷达图
    const initRadarChart = () => {
      if (!radarChart.value) return
      radarChart.value.innerHTML = `
        <div class="fake-radar">
          <div class="radar-bg"></div>
          <div class="radar-fill"></div>
          <div class="radar-labels">
            <span class="label">Vue3</span>
            <span class="label">JS</span>
            <span class="label">Node.js</span>
            <span class="label">UI设计</span>
            <span class="label">工具</span>
          </div>
        </div>
      `
    }

    // 初始化星星鼠标（完整适配 StarMouse 类，带容错）
    const initStarMouse = () => {
      // 容错处理：检查元素是否存在
      if (!starElement.value) {
        console.warn("星星鼠标容器未找到，无法初始化自定义鼠标");
        return;
      }
      const trailContainer = document.getElementById('snow-trail-container');
      if (!trailContainer) {
        console.warn("拖尾容器未找到，无法初始化自定义鼠标");
        return;
      }
      if (!StarMouse || typeof StarMouse !== 'function') {
        console.warn("StarMouse 类未正确导入，无法初始化自定义鼠标");
        document.body.style.cursor = "default";
        return;
      }

      // 实例化 StarMouse 类
      try {
        starMouseInstance = new StarMouse({
          container: starElement.value,
          trailContainer: trailContainer,
          color: '#ff6b8b',
          trailLength: 8,
          trailColor: 'rgb(255, 135, 162)',
          cursorSize: 24,
          trailSize: 8
        });

        // 启动星星鼠标特效
        starMouseInstance.init();
      } catch (error) {
        console.error("初始化星星鼠标失败：", error);
        document.body.style.cursor = "default";
      }
    }

    // 挂载时初始化
    onMounted(() => {
      // 默认激活粉色亮色主题
      document.documentElement.classList.add('light-pink-theme');

      // 兜底：确保原生鼠标正常显示
      document.body.style.cursor = "default";
      document.documentElement.style.cursor = "default";

      // 初始化星星鼠标
      initStarMouse();

      // 初始化雷达图
      initRadarChart();

      // 添加滚动监听
      window.addEventListener('scroll', handleScroll, { passive: true });

      // 初始触发一次滚动监听（加载完成后显示首屏元素）
      setTimeout(() => {
        handleScroll();
      }, 100);
    })

    // 卸载时清理
    onUnmounted(() => {
      // 销毁星星鼠标实例，防止内存泄漏
      if (starMouseInstance && typeof starMouseInstance.destroy === 'function') {
        starMouseInstance.destroy()
      }

      // 移除滚动监听
      window.removeEventListener('scroll', handleScroll)
    })

    return {
      navBar,
      backToTopBtn,
      radarChart,
      starElement,
      frontendSkills,
      backendSkills,
      designSkills,
      toolsSkills,
      project1Skills,
      project2Skills,
      project3Skills,
      toggleTheme,
      scrollToNext,
      backToTop
    }
  }
}
</script>

<style scoped>
/* 全局样式 - 优化重置，更清爽 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", "PingFang SC", sans-serif;
}

body, html {
  scroll-behavior: smooth;
  overflow-x: hidden;
}

/* 页面容器 - 优化粉色基底，去掉杂乱重复图案 */
.skill-page {
  width: 100vw;
  min-height: 100vh;
  position: relative;
  overflow-x: hidden;
  transition: all 0.5s ease;
}

/* 主题切换过渡 */
.theme-transition {
  transition: background-color 0.5s ease, color 0.5s ease, background-image 0.5s ease;
}

/* 粉色亮色主题（默认）- 优化配色，更柔和高级 */
:global(.light-pink-theme) .skill-page {
  background-color: #fffcfd;
  color: #7a5c6b;
}

:global(.light-pink-theme) .nav-bar {
  background-color: rgba(255, 218, 226, 0.9);
}

:global(.light-pink-theme) .pink-bg-layer {
  background: radial-gradient(circle at 20% 20%, rgba(255, 194, 209, 0.2) 0%, transparent 40%);
}

:global(.light-pink-theme) .pink-glow-layer {
  background: linear-gradient(135deg, rgba(255, 167, 185, 0.1) 0%, transparent 70%);
}

/* 粉色深色主题（切换选项）- 优化配色，不刺眼 */
:global(.dark-pink-theme) .skill-page {
  background-color: #fef5f7;
  color: #6d505e;
}

:global(.dark-pink-theme) .nav-bar {
  background-color: rgba(255, 135, 162, 0.9);
}

:global(.dark-pink-theme) .pink-bg-layer {
  background: radial-gradient(circle at 20% 20%, rgba(255, 107, 139, 0.2) 0%, transparent 40%);
}

:global(.dark-pink-theme) .pink-glow-layer {
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.1) 0%, transparent 70%);
}

/* 粉色背景层（优化层次感，无杂乱网格） */
.pink-bg-layer {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 0;
  pointer-events: none;
}

.pink-glow-layer {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 0;
  pointer-events: none;
}

/* 星星鼠标容器样式（适配 StarMouse 类） */
.star-cursor {
  display: block; /* 确保容器可见 */
}

/* 拖尾容器样式（适配 StarMouse 类） */
.trail-container {
  display: block; /* 确保容器可见 */
}

/* 导航栏样式 - 优化质感，更柔和精致 */
.nav-bar {
  width: 100%;
  height: 70px;
  position: fixed;
  top: 0;
  left: 0;
  z-index: 999;
  backdrop-filter: blur(12px); /* 更强模糊，更高级 */
  transition: all 0.3s ease;
  border-bottom: 1px solid rgba(255, 107, 139, 0.2); /* 更细边框，不突兀 */
  box-shadow: 0 2px 20px rgba(255, 107, 139, 0.1); /* 更淡阴影 */
}

.nav-scrolled {
  height: 60px;
  background-color: rgba(255, 218, 226, 0.95) !important;
  box-shadow: 0 4px 25px rgba(255, 107, 139, 0.15);
}

.nav-container {
  width: 100%;
  height: 100%;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 30px;
  max-width: 1400px;
}

.nav-left {
  font-size: 18px;
  font-weight: 600; /* 适中加粗，不厚重 */
  color: #ff6b8b;
  display: flex;
  align-items: center;
  gap: 10px;
  transition: font-size 0.3s ease;
}

.nav-scrolled .nav-left {
  font-size: 16px;
}

.nav-title-icon {
  animation: spinSlow 10s linear infinite; /* 更慢旋转，更优雅 */
}

@keyframes spinSlow {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.nav-right {
  display: flex;
  align-items: center;
  gap: 20px;
}

.nav-items-wrapper {
  display: flex;
  align-items: center;
  gap: 25px;
}

.nav-item {
  color: #7a5c6b;
  text-decoration: none;
  font-size: 14px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  position: relative;
  padding: 5px 0;
  display: inline-block;
  cursor: pointer; /* 恢复导航项鼠标手型 */
}

.nav-item::after {
  content: "";
  position: absolute;
  bottom: 0;
  left: 0;
  width: 0;
  height: 2px;
  background: linear-gradient(90deg, #ff6b8b, #ff87a2);
  transition: width 0.3s ease;
  border-radius: 1px;
}

.nav-item:hover::after {
  width: 100%;
}

.nav-item:hover {
  color: #ff6b8b;
  transform: translateY(-2px);
}

.nav-scrolled .nav-item {
  font-size: 13px;
}

.theme-toggle {
  font-size: 12px;
  color: #ff6b8b;
  transition: all 0.3s ease;
  padding: 5px;
  border-radius: 50%;
  cursor: pointer; /* 恢复主题切换鼠标手型 */
}

.theme-toggle:hover {
  transform: scale(1.5) rotate(180deg);
  color: #ff4a70;
}

/* 主内容区域 - 优化间距，更透气 */
.main-content {
  width: 100%;
  max-width: 1400px;
  margin: 0 auto;
  position: relative;
  z-index: 1;
}

/* 通用模块样式 - 优化排版，更清爽 */
.section {
  width: 100%;
  padding: 120px 30px; /* 更大上下内边距，更透气 */
  position: relative;
  z-index: 2;
}

.section-header {
  text-align: center;
  margin-bottom: 70px; /* 更大间距，不拥挤 */
  opacity: 0;
  transform: translateY(30px);
  transition: all 0.8s cubic-bezier(0.4, 0, 0.2, 1);
}

.section-title {
  font-size: 36px; /* 更大标题，更醒目 */
  color: #ff6b8b;
  margin-bottom: 15px;
  font-weight: 600;
}

.section-divider {
  width: 120px; /* 更长分割线，更协调 */
  height: 3px;
  background: linear-gradient(90deg, #ff6b8b, #ff87a2, #ff6b8b);
  margin: 0 auto 20px;
  border-radius: 2px;
  opacity: 0.8; /* 稍淡，不突兀 */
}

.section-subtitle {
  font-size: 16px;
  color: #ff87a2;
  opacity: 0.9;
  max-width: 600px;
  margin: 0 auto; /* 居中，更协调 */
}

/* 通用入场动画：未激活状态 */
.reveal-item {
  opacity: 0;
  transform: translateY(50px);
  transition: all 0.8s cubic-bezier(0.4, 0, 0.2, 1);
  will-change: opacity, transform;
}

/* 通用入场动画：激活状态 */
.reveal-item.revealed {
  opacity: 1;
  transform: translateY(0);
}

/* 模块1：首页横幅 - 优化视觉，更有冲击力 */
.home-section {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 30px;
}

.home-container {
  text-align: center;
  opacity: 0;
  transform: translateY(30px);
  transition: all 1s cubic-bezier(0.4, 0, 0.2, 1);
}

.home-title {
  font-size: 52px; /* 更大标题，更醒目 */
  color: #6d505e;
  margin-bottom: 20px;
  line-height: 1.5;
  font-weight: 700;
}

.title-pink {
  color: #ff6b8b;
  text-shadow: 0 4px 15px rgba(255, 107, 139, 0.2); /* 更淡阴影，更高级 */
}

.home-desc {
  font-size: 20px;
  color: #ff87a2;
  margin-bottom: 50px; /* 更大间距，不拥挤 */
  max-width: 600px;
  margin-left: auto;
  margin-right: auto;
  line-height: 1.6;
}

.scroll-down-btn {
  padding: 14px 28px; /* 更大按钮，更易点击 */
  background: linear-gradient(90deg, #ff6b8b, #ff87a2);
  color: #fff;
  border: none;
  border-radius: 30px;
  font-size: 16px;
  cursor: pointer; /* 恢复按钮手型鼠标 */
  transition: all 0.3s ease;
  box-shadow: 0 6px 20px rgba(255, 107, 139, 0.2); /* 更淡阴影，更高级 */
}

.scroll-down-btn:hover {
  transform: translateY(-5px) scale(1.05);
  box-shadow: 0 10px 30px rgba(255, 107, 139, 0.3);
}

.arrow-down {
  margin-left: 8px;
  animation: arrowBounce 2s ease infinite;
}

@keyframes arrowBounce {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(5px); }
}

/* 模块2：核心技能 - 优化卡片质感，更精致 */
.skill-cards-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 35px; /* 更大间距，不拥挤 */
}

.skill-card {
  background-color: rgba(255, 255, 255, 0.9); /* 更高不透明度，更清晰 */
  border-radius: 20px;
  padding: 30px; /* 更大内边距，更透气 */
  border: 1px solid rgba(255, 194, 209, 0.5); /* 更细边框，更柔和 */
  box-shadow: 0 8px 25px rgba(255, 107, 139, 0.08); /* 更淡阴影，更高级 */
  backdrop-filter: blur(10px); /* 更强模糊，更高级 */
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  cursor: default; /* 卡片区域恢复默认鼠标 */
}

.skill-card:hover {
  transform: translateY(-10px) scale(1.02);
  box-shadow: 0 15px 35px rgba(255, 107, 139, 0.15);
  border-color: rgba(255, 107, 139, 0.3);
}

.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 25px; /* 更大间距，不拥挤 */
  padding-bottom: 15px;
  border-bottom: 1px solid rgba(255, 218, 226, 0.8); /* 更柔和分割线 */
}

.card-icon {
  font-size: 24px;
  width: 50px;
  height: 50px;
  border-radius: 50%;
  background-color: rgba(255, 107, 139, 0.08); /* 更淡背景，更高级 */
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px solid rgba(255, 194, 209, 0.5); /* 更柔和边框 */
}

.card-title {
  font-size: 20px;
  color: #ff6b8b;
  font-weight: 600;
}

.card-badge {
  font-size: 12px;
  color: #fff;
  background: linear-gradient(90deg, #ff6b8b, #ff87a2);
  padding: 5px 10px;
  border-radius: 15px;
  box-shadow: 0 2px 8px rgba(255, 107, 139, 0.2); /* 轻微阴影，更立体 */
}

.card-body {
  display: flex;
  flex-direction: column;
  gap: 25px; /* 更大间距，不拥挤 */
}

.skill-item {
  width: 100%;
}

.skill-info {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px; /* 更大间距，不拥挤 */
  font-size: 14px;
}

.skill-name {
  color: #7a5c6b;
  font-weight: 500;
}

.skill-level {
  color: #ff6b8b;
  font-weight: 600;
}

.progress-bar {
  width: 100%;
  height: 8px;
  background-color: rgba(255, 218, 226, 0.6); /* 更柔和背景，更高级 */
  border-radius: 4px;
  overflow: hidden;
  box-shadow: inset 0 1px 2px rgba(255, 107, 139, 0.05); /* 内阴影，更立体 */
}

.progress-fill {
  height: 100%;
  border-radius: 4px;
  transition: width 1.2s ease;
  box-shadow: 0 0 10px rgba(255, 107, 139, 0.3); /* 轻微发光，更精致 */
}

.skill-desc {
  font-size: 13px; /* 稍大字体，更易读 */
  color: #8a6c7b;
  margin-top: 8px;
  line-height: 1.6;
}

/* 模块3：项目关联技能 - 优化卡片质感 */
.project-skill-container {
  display: flex;
  flex-direction: column;
  gap: 45px; /* 更大间距，不拥挤 */
  max-width: 1200px;
  margin: 0 auto;
}

.project-card {
  display: flex;
  gap: 30px;
  background-color: rgba(255, 255, 255, 0.9);
  border-radius: 20px;
  padding: 35px; /* 更大内边距，更透气 */
  border: 1px solid rgba(255, 194, 209, 0.5);
  box-shadow: 0 8px 25px rgba(255, 107, 139, 0.08);
  backdrop-filter: blur(10px);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  cursor: default; /* 卡片区域恢复默认鼠标 */
}

.project-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 35px rgba(255, 107, 139, 0.15);
  border-color: rgba(255, 107, 139, 0.3);
}

.project-img {
  width: 300px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
  border: 1px solid rgba(255, 107, 139, 0.3); /* 更柔和边框 */
  box-shadow: 0 6px 15px rgba(255, 107, 139, 0.1); /* 更淡阴影，更高级 */
  cursor: pointer; /* 图片恢复手型鼠标 */
}

.project-card-right {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 18px; /* 更大间距，不拥挤 */
}

.project-title {
  font-size: 22px;
  color: #ff6b8b;
  font-weight: 600;
}

.project-desc {
  font-size: 14px;
  color: #7a5c6b;
  line-height: 1.7; /* 更大行高，更易读 */
}

.project-skill-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.skill-tag {
  padding: 6px 12px; /* 更大内边距，更透气 */
  background-color: rgba(255, 194, 209, 0.2); /* 更淡背景，更高级 */
  color: #ff6b8b;
  border-radius: 15px;
  font-size: 12px;
  border: 1px solid rgba(255, 194, 209, 0.5); /* 更柔和边框 */
  transition: all 0.2s ease;
  cursor: pointer; /* 标签恢复手型鼠标 */
}

.skill-tag:hover {
  background-color: rgba(255, 107, 139, 0.1);
  border-color: rgba(255, 107, 139, 0.3);
}

.project-skill-desc {
  font-size: 13px;
  color: #8a6c7b;
  margin-top: 10px;
  line-height: 1.6;
}

/* 模块4：自我评估与未来规划 - 优化质感 */
.evaluate-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(450px, 1fr));
  gap: 35px; /* 更大间距，不拥挤 */
  max-width: 1200px;
  margin: 0 auto;
}

.evaluate-card, .plan-card {
  background-color: rgba(255, 255, 255, 0.9);
  border-radius: 20px;
  padding: 35px; /* 更大内边距，更透气 */
  border: 1px solid rgba(255, 194, 209, 0.5);
  box-shadow: 0 8px 25px rgba(255, 107, 139, 0.08);
  backdrop-filter: blur(10px);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  cursor: default; /* 卡片区域恢复默认鼠标 */
}

.evaluate-card:hover, .plan-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 35px rgba(255, 107, 139, 0.15);
  border-color: rgba(255, 107, 139, 0.3);
}

.evaluate-card-title, .plan-card-title {
  font-size: 20px;
  color: #ff6b8b;
  margin-bottom: 25px; /* 更大间距，不拥挤 */
  padding-bottom: 15px;
  border-bottom: 1px solid rgba(255, 218, 226, 0.8);
  font-weight: 600;
}

.evaluate-content, .plan-content {
  display: flex;
  flex-direction: column;
  gap: 25px; /* 更大间距，不拥挤 */
}

.evaluate-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 18px; /* 更大间距，不拥挤 */
  font-size: 14px;
  color: #7a5c6b;
}

.evaluate-list li {
  line-height: 1.7;
}

.radar-chart-container {
  width: 100%;
  text-align: center;
  margin-top: 20px;
}

.radar-title {
  font-size: 16px;
  color: #ff87a2;
  margin-bottom: 15px;
  font-weight: 500;
}

.fake-radar {
  width: 250px;
  height: 250px;
  margin: 0 auto;
  position: relative;
}

.radar-bg {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  background: radial-gradient(circle, transparent 40%, rgba(255, 218, 226, 0.6) 40%, rgba(255, 218, 226, 0.6) 45%, transparent 45%, transparent 70%, rgba(255, 194, 209, 0.6) 70%, rgba(255, 194, 209, 0.6) 75%, transparent 75%);
  position: absolute;
  top: 0;
  left: 0;
}

.radar-fill {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  background: radial-gradient(circle, rgba(255, 107, 139, 0.15) 0%, rgba(255, 135, 162, 0.08) 40%, transparent 70%);
  position: absolute;
  top: 0;
  left: 0;
  animation: radarPulse 4s ease-in-out infinite; /* 更慢动画，更优雅 */
}

@keyframes radarPulse {
  0% { opacity: 0.7; }
  50% { opacity: 0.3; }
  100% { opacity: 0.7; }
}

.radar-labels {
  width: 100%;
  height: 100%;
  position: absolute;
  top: 0;
  left: 0;
}

.label {
  position: absolute;
  color: #ff6b8b;
  font-size: 12px;
  font-weight: 600;
}

.label:nth-child(1) { top: 0; left: 50%; transform: translateX(-50%); }
.label:nth-child(2) { top: 50%; right: 0; transform: translateY(-50%); }
.label:nth-child(3) { bottom: 0; left: 50%; transform: translateX(-50%); }
.label:nth-child(4) { top: 50%; left: 0; transform: translateY(-50%); }
.label:nth-child(5) { top: 20%; left: 20%; }

.plan-stage {
  margin-bottom: 20px; /* 更大间距，不拥挤 */
}

.stage-title {
  font-size: 16px;
  color: #ff87a2;
  margin-bottom: 12px; /* 更大间距，不拥挤 */
  font-weight: 500;
}

.stage-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 12px; /* 更大间距，不拥挤 */
  font-size: 14px;
  color: #7a5c6b;
  padding-left: 15px;
  border-left: 2px solid rgba(255, 194, 209, 0.6); /* 更柔和边框 */
}

/* 模块5：联系我 - 优化质感 */
.contact-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 35px; /* 更大间距，不拥挤 */
  max-width: 1200px;
  margin: 0 auto;
}

.contact-card {
  background-color: rgba(255, 255, 255, 0.9);
  border-radius: 20px;
  padding: 35px; /* 更大内边距，更透气 */
  border: 1px solid rgba(255, 194, 209, 0.5);
  box-shadow: 0 8px 25px rgba(255, 107, 139, 0.08);
  backdrop-filter: blur(10px);
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 35px; /* 更大间距，不拥挤 */
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  cursor: default; /* 卡片区域恢复默认鼠标 */
}

.contact-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 35px rgba(255, 107, 139, 0.15);
  border-color: rgba(255, 107, 139, 0.3);
}

.contact-info {
  display: flex;
  flex-direction: column;
  gap: 25px; /* 更大间距，不拥挤 */
  width: 100%;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 15px;
  font-size: 16px;
  color: #7a5c6b;
}

.contact-icon {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  background-color: rgba(255, 107, 139, 0.08);
  display: flex;
  align-items: center;
  justify-content: center;
  color: #ff6b8b;
  border: 1px solid rgba(255, 194, 209, 0.5);
}

.contact-qr {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}

.qr-img {
  width: 180px;
  height: 180px;
  border-radius: 15px;
  border: 1px solid rgba(255, 107, 139, 0.3);
  box-shadow: 0 6px 15px rgba(255, 107, 139, 0.1);
  cursor: pointer; /* 二维码恢复手型鼠标 */
}

.qr-desc {
  font-size: 12px;
  color: #8a6c7b;
}

.contact-message {
  background-color: rgba(255, 255, 255, 0.9);
  border-radius: 20px;
  padding: 35px; /* 更大内边距，更透气 */
  border: 1px solid rgba(255, 194, 209, 0.5);
  box-shadow: 0 8px 25px rgba(255, 107, 139, 0.08);
  backdrop-filter: blur(10px);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  cursor: default; /* 卡片区域恢复默认鼠标 */
}

.contact-message:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 35px rgba(255, 107, 139, 0.15);
  border-color: rgba(255, 107, 139, 0.3);
}

.message-title {
  font-size: 20px;
  color: #ff6b8b;
  margin-bottom: 25px; /* 更大间距，不拥挤 */
  padding-bottom: 15px;
  border-bottom: 1px solid rgba(255, 218, 226, 0.8);
  font-weight: 600;
}

.message-form {
  display: flex;
  flex-direction: column;
  gap: 25px; /* 更大间距，不拥挤 */
}

.form-item {
  display: flex;
  flex-direction: column;
  gap: 10px; /* 更大间距，不拥挤 */
}

.form-label {
  font-size: 14px;
  color: #7a5c6b;
  font-weight: 500;
}

.form-input, .form-textarea {
  padding: 14px 18px; /* 更大内边距，更易输入 */
  border: 1px solid rgba(255, 194, 209, 0.5);
  border-radius: 10px;
  background-color: rgba(255, 255, 255, 0.95);
  color: #6d505e;
  outline: none;
  transition: all 0.3s ease;
  cursor: text; /* 输入框恢复文本鼠标 */
}

.form-input:focus, .form-textarea:focus {
  border-color: rgba(255, 107, 139, 0.3);
  box-shadow: 0 0 15px rgba(255, 107, 139, 0.08); /* 更淡阴影，更高级 */
}

.form-textarea {
  resize: none;
  height: 150px;
}

.form-submit-btn {
  padding: 14px 28px; /* 更大按钮，更易点击 */
  background: linear-gradient(90deg, #ff6b8b, #ff87a2);
  color: #fff;
  border: none;
  border-radius: 10px;
  font-size: 16px;
  cursor: pointer; /* 恢复提交按钮手型鼠标 */
  transition: all 0.3s ease;
  box-shadow: 0 6px 20px rgba(255, 107, 139, 0.2);
  align-self: flex-start;
}

.form-submit-btn:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 30px rgba(255, 107, 139, 0.3);
}

/* 底部栏 - 优化质感 */
.custom-footer {
  width: 100%;
  background-color: rgba(255, 255, 255, 0.9);
  border-top: 1px solid rgba(255, 107, 139, 0.2);
  padding: 35px 0; /* 更大内边距，更透气 */
  position: relative;
  z-index: 2;
}

.footer-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 30px;
}

.footer-bottom {
  text-align: center;
  font-size: 14px;
  color: #7a5c6b;
}

.copyright-text {
  background: linear-gradient(90deg, #ff6b8b, #ff87a2, #ffb6c1);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  background-size: 200% auto;
  animation: gradientShift 4s ease infinite; /* 更慢动画，更优雅 */
  font-weight: 500;
}

@keyframes gradientShift {
  0% { background-position: 0% 50%; }
  50% { background-position: 100% 50%; }
  100% { background-position: 0% 50%; }
}

/* 回到顶部按钮 - 优化质感 */
.back-to-top {
  position: fixed;
  right: 30px;
  bottom: 30px;
  width: 50px;
  height: 50px;
  z-index: 999;
  background: linear-gradient(135deg, #ff6b8b, #ff87a2);
  border: none;
  border-radius: 50%;
  cursor: pointer; /* 恢复回到顶部按钮手型鼠标 */
  display: flex;
  align-items: center;
  justify-content: center;
  pointer-events: none;
  color: #fff;
  font-size: 20px;
  opacity: 0;
  transition: opacity 0.3s ease, transform 0.3s ease;
  box-shadow: 0 6px 20px rgba(255, 107, 139, 0.2); /* 更淡阴影，更高级 */
}

.back-to-top.btn-active {
  animation: btnBounce 0.5s ease;
}

@keyframes btnBounce {
  0%, 100% { transform: scale(1); }
  50% { transform: scale(1.1) translateY(-10px); }
}

.arrow-up {
  transition: all 0.3s ease;
}

.back-to-top:hover .arrow-up {
  transform: translateY(-3px);
}

/* 响应式适配 - 完整修复移动端截断问题 */
@media (max-width: 768px) {
  .nav-items-wrapper {
    gap: 15px;
  }

  .section {
    padding: 80px 20px;
  }

  .home-title {
    font-size: 38px;
  }

  .skill-cards-container {
    grid-template-columns: 1fr;
  }

  .project-card {
    flex-direction: column;
    align-items: center;
  }

  .project-img {
    width: 100%;
    height: auto;
  }

  .evaluate-container {
    grid-template-columns: 1fr;
  }

  .contact-container {
    grid-template-columns: 1fr;
  }

  .nav-title-text {
    display: none;
  }
}

@media (max-width: 480px) {
  .nav-items-wrapper {
    gap: 10px;
  }

  .nav-item {
    font-size: 12px;
  }

  .home-title {
    font-size: 32px;
  }

  .section-title {
    font-size: 28px;
  }

  .skill-card, .project-card, .evaluate-card, .plan-card, .contact-card, .contact-message {
    padding: 20px;
  }
}
</style>