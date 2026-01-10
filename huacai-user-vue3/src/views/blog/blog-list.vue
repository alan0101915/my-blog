<template>
  <div class="blog-home-page">
    <!-- 雪花特效Canvas层（置于最底层） -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>

    <!-- 顶部导航栏 -->
    <nav class="nav-bar">
      <div class="nav-container">
        <div class="nav-left">高宇轩的技术博客</div>
        <div class="nav-right">
          <a href="#" class="nav-item active">博客首页</a>
          <a href="#" class="nav-item">技术分类</a>
          <a href="#" class="nav-item">标签合集</a>
          <a href="#" class="nav-item">关于我</a>
          <a href="#" class="nav-item">留言板</a>
          <span class="theme-toggle">●</span>
        </div>
      </div>
    </nav>

    <!-- 主内容区域 -->
    <main class="main-content">
      <!-- 背景图容器 -->
      <div class="bg-container">
        <div class="bg-overlay"></div>

        <!-- 左侧侧边栏（分类+标签+博主信息） -->
        <div class="sidebar">
          <!-- 博主信息卡片 -->
          <div class="profile-card">
            <div class="avatar-box">
              <img
                  src="../../assets/images/Avatar.jpg"
                  alt="头像"
                  class="avatar"
              >
              <div class="profile-name">高宇轩</div>
              <div class="profile-desc">26届软件工程 | 呼和浩特 | Java/前端</div>
              <div class="profile-icons">
                <span class="icon">📝</span>
                <span class="icon">💻</span>
                <span class="icon">⭐</span>
              </div>
            </div>

            <div class="profile-stats">
              <div class="stats-item">
                <span class="stats-num">20+</span>
                <span class="stats-text">博客文章</span>
              </div>
              <div class="stats-item">
                <span class="stats-num">8</span>
                <span class="stats-text">技术分类</span>
              </div>
              <div class="stats-item">
                <span class="stats-num">30+</span>
                <span class="stats-text">标签</span>
              </div>
            </div>

            <button class="subscribe-btn">订阅博客</button>
          </div>

          <!-- 分类导航 -->
          <div class="category-box">
            <div class="box-header">技术分类</div>
            <ul class="category-list">
              <li class="category-item active">
                <a href="#">Java后端</a>
                <span class="count">8</span>
              </li>
              <li class="category-item">
                <a href="#">Vue前端</a>
                <span class="count">6</span>
              </li>
              <li class="category-item">
                <a href="#">MySQL数据库</a>
                <span class="count">3</span>
              </li>
              <li class="category-item">
                <a href="#">Redis缓存</a>
                <span class="count">2</span>
              </li>
              <li class="category-item">
                <a href="#">面试经验</a>
                <span class="count">5</span>
              </li>
              <li class="category-item">
                <a href="#">项目实战</a>
                <span class="count">4</span>
              </li>
              <li class="category-item">
                <a href="#">学习笔记</a>
                <span class="count">7</span>
              </li>
              <li class="category-item">
                <a href="#">其他杂谈</a>
                <span class="count">3</span>
              </li>
            </ul>
          </div>

          <!-- 标签云 -->
          <div class="tag-cloud-box">
            <div class="box-header">标签云</div>
            <div class="tag-list">
              <a href="#" class="tag-item">SpringBoot</a>
              <a href="#" class="tag-item">Vue3</a>
              <a href="#" class="tag-item">MySQL优化</a>
              <a href="#" class="tag-item">Redis</a>
              <a href="#" class="tag-item">多线程</a>
              <a href="#" class="tag-item">JVM</a>
              <a href="#" class="tag-item">面试</a>
              <a href="#" class="tag-item">项目实战</a>
              <a href="#" class="tag-item">微服务</a>
              <a href="#" class="tag-item">Linux</a>
              <a href="#" class="tag-item">Git</a>
              <a href="#" class="tag-item">算法</a>
            </div>
          </div>

          <!-- 热门推荐 -->
          <div class="hot-article-box">
            <div class="box-header">热门文章</div>
            <ul class="hot-article-list">
              <li class="hot-article-item">
                <a href="#">
                  <span class="rank">1</span>
                  <span class="title">双非本科Java应届生实习求职指南</span>
                </a>
              </li>
              <li class="hot-article-item">
                <a href="#">
                  <span class="rank">2</span>
                  <span class="title">Vue项目命名规范（官方最佳实践）</span>
                </a>
              </li>
              <li class="hot-article-item">
                <a href="#">
                  <span class="rank">3</span>
                  <span class="title">MySQL索引优化实战（从入门到精通）</span>
                </a>
              </li>
              <li class="hot-article-item">
                <a href="#">
                  <span class="rank">4</span>
                  <span class="title">HashMap底层原理详解（2026最新版）</span>
                </a>
              </li>
              <li class="hot-article-item">
                <a href="#">
                  <span class="rank">5</span>
                  <span class="title">雪花特效Canvas实现（Vue版）</span>
                </a>
              </li>
            </ul>
          </div>
        </div>

        <!-- 右侧博客内容区域 -->
        <div class="content-right">
          <!-- 博客搜索框 -->
          <div class="search-box">
            <input
                type="text"
                placeholder="搜索文章/标签/分类..."
                class="search-input"
            >
            <button class="search-btn">搜索</button>
          </div>

          <!-- 博客列表 -->
          <div class="blog-list">
            <!-- 博客文章项1 -->
            <div class="blog-card">
              <div class="blog-header">
                <h3 class="blog-title">
                  <a href="#">双非本科Java应届生学到什么程度可以找实习</a>
                </h3>
                <div class="blog-meta">
                  <span class="meta-item">📅 2026-01-09</span>
                  <span class="meta-item">📁 <a href="#">面试经验</a></span>
                  <span class="meta-item">🏷️ <a href="#">Java</a> / <a href="#">实习</a> / <a href="#">求职</a></span>
                  <span class="meta-item">👁️ 128</span>
                </div>
              </div>
              <div class="blog-excerpt">
                <p>作为双非本科Java应届生，要找到可直接入职、能写业务代码的实习，核心是达到「基础扎实+能独立做小项目+会用开发工具」的标准... <a href="#" class="read-more">阅读全文</a></p>
              </div>
              <div class="blog-footer">
                <span class="like-btn">👍 26</span>
                <span class="comment-btn">💬 8</span>
              </div>
            </div>

            <!-- 博客文章项2 -->
            <div class="blog-card">
              <div class="blog-header">
                <h3 class="blog-title">
                  <a href="#">Vue文件命名规范（官方推荐+行业最佳实践）</a>
                </h3>
                <div class="blog-meta">
                  <span class="meta-item">📅 2026-01-08</span>
                  <span class="meta-item">📁 <a href="#">Vue前端</a></span>
                  <span class="meta-item">🏷️ <a href="#">Vue</a> / <a href="#">命名规范</a> / <a href="#">前端规范</a></span>
                  <span class="meta-item">👁️ 96</span>
                </div>
              </div>
              <div class="blog-excerpt">
                <p>Vue项目的命名（包括文件、目录、组件）有官方推荐规范+行业通用最佳实践，核心是「语义化、一致性、易维护」... <a href="#" class="read-more">阅读全文</a></p>
              </div>
              <div class="blog-footer">
                <span class="like-btn">👍 18</span>
                <span class="comment-btn">💬 5</span>
              </div>
            </div>

            <!-- 博客文章项3 -->
            <div class="blog-card">
              <div class="blog-header">
                <h3 class="blog-title">
                  <a href="#">MySQL索引优化实战（从原理到落地）</a>
                </h3>
                <div class="blog-meta">
                  <span class="meta-item">📅 2026-01-07</span>
                  <span class="meta-item">📁 <a href="#">MySQL数据库</a></span>
                  <span class="meta-item">🏷️ <a href="#">MySQL</a> / <a href="#">索引</a> / <a href="#">性能优化</a></span>
                  <span class="meta-item">👁️ 156</span>
                </div>
              </div>
              <div class="blog-excerpt">
                <p>MySQL索引是提升查询性能的核心，本文从B+树原理出发，讲解索引设计、慢查询优化、执行计划分析等实战技巧，结合真实项目案例... <a href="#" class="read-more">阅读全文</a></p>
              </div>
              <div class="blog-footer">
                <span class="like-btn">👍 32</span>
                <span class="comment-btn">💬 12</span>
              </div>
            </div>

            <!-- 博客文章项4 -->
            <div class="blog-card">
              <div class="blog-header">
                <h3 class="blog-title">
                  <a href="#">雪花特效Canvas实现（Vue版完整代码）</a>
                </h3>
                <div class="blog-meta">
                  <span class="meta-item">📅 2026-01-06</span>
                  <span class="meta-item">📁 <a href="#">Vue前端</a></span>
                  <span class="meta-item">🏷️ <a href="#">Vue</a> / <a href="#">Canvas</a> / <a href="#">动效</a></span>
                  <span class="meta-item">👁️ 89</span>
                </div>
              </div>
              <div class="blog-excerpt">
                <p>本文实现了一个美观的雪花飘落特效，基于Canvas+Vue，包含雪花形状定制、下落轨迹、风力偏移、旋转效果等优化，适配响应式布局... <a href="#" class="read-more">阅读全文</a></p>
              </div>
              <div class="blog-footer">
                <span class="like-btn">👍 21</span>
                <span class="comment-btn">💬 4</span>
              </div>
            </div>

            <!-- 博客文章项5 -->
            <div class="blog-card">
              <div class="blog-header">
                <h3 class="blog-title">
                  <a href="#">HashMap底层原理详解（2026最新版）</a>
                </h3>
                <div class="blog-meta">
                  <span class="meta-item">📅 2026-01-05</span>
                  <span class="meta-item">📁 <a href="#">Java后端</a></span>
                  <span class="meta-item">🏷️ <a href="#">Java</a> / <a href="#">集合</a> / <a href="#">底层原理</a></span>
                  <span class="meta-item">👁️ 178</span>
                </div>
              </div>
              <div class="blog-excerpt">
                <p>HashMap是Java面试高频考点，本文详解JDK8中HashMap的底层实现，包括数组+链表+红黑树结构、哈希算法、扩容机制、线程安全问题... <a href="#" class="read-more">阅读全文</a></p>
              </div>
              <div class="blog-footer">
                <span class="like-btn">👍 45</span>
                <span class="comment-btn">💬 15</span>
              </div>
            </div>
          </div>

          <!-- 分页控件 -->
          <div class="pagination">
            <button class="page-btn prev-btn">上一页</button>
            <button class="page-btn active">1</button>
            <button class="page-btn">2</button>
            <button class="page-btn">3</button>
            <button class="page-btn">4</button>
            <button class="page-btn">5</button>
            <button class="page-btn next-btn">下一页</button>
          </div>
        </div>
      </div>
    </main>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="footer-container">
        <div class="footer-info">
          <p>© 2026 高宇轩的技术博客 | 内蒙古呼和浩特</p>
          <p>邮箱：3379435334@qq.com | 软件工程26届应届生</p>
        </div>
        <div class="footer-links">
          <a href="#">关于本站</a>
          <a href="#">隐私政策</a>
          <a href="#">留言反馈</a>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
import { ref, onMounted, onUnmounted } from 'vue'
import SnowEffect from '@/utils/snowEffect'

export default {
  name: 'BlogHomePage',
  setup() {
    // 1. 获取Canvas DOM引用
    const snowCanvas = ref(null)
    // 2. 存储雪花实例
    let snowInstance = null

    // 3. 初始化雪花
    onMounted(() => {
      if (snowCanvas.value) {
        snowInstance = new SnowEffect(snowCanvas.value)
      }
    })

    // 4. 销毁雪花
    onUnmounted(() => {
      if (snowInstance) {
        snowInstance.destroy()
      }
    })

    // 暴露ref给模板使用
    return {
      snowCanvas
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

.blog-home-page {
  width: 100%;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative;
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
  z-index: 1;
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

/* 左侧侧边栏 */
.sidebar {
  width: 300px;
  display: flex;
  flex-direction: column;
  gap: 30px;
  position: relative;
  z-index: 2;
}

/* 博主信息卡片 */
.profile-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 30px 20px;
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
  margin-bottom: 20px;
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

.profile-stats {
  display: flex;
  justify-content: space-around;
  margin-bottom: 20px;
  padding: 10px 0;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.stats-item {
  text-align: center;
}

.stats-num {
  display: block;
  font-size: 20px;
  font-weight: bold;
  color: #ff6b8b;
}

.stats-text {
  font-size: 12px;
  color: #ccc;
}

.subscribe-btn {
  width: 100%;
  height: 40px;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 20px;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.subscribe-btn:hover {
  transform: scale(1.05);
  background-color: #ff4757;
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4);
}

/* 侧边栏通用盒子样式 */
.category-box, .tag-cloud-box, .hot-article-box {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 20px;
  transition: all 0.3s ease;
}

.category-box:hover, .tag-cloud-box:hover, .hot-article-box:hover {
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.2);
}

.box-header {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 15px;
  padding-bottom: 5px;
  border-bottom: 2px solid #ff6b8b;
}

/* 分类列表 */
.category-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.category-item {
  padding: 8px 10px;
  border-radius: 5px;
  transition: all 0.3s ease;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.category-item.active {
  background-color: rgba(255, 107, 139, 0.2);
}

.category-item:hover {
  background-color: rgba(255, 107, 139, 0.1);
}

.category-item a {
  color: #eee;
  text-decoration: none;
  font-size: 14px;
}

.category-item a:hover {
  color: #ff6b8b;
}

.count {
  font-size: 12px;
  color: #ccc;
  background-color: rgba(255, 255, 255, 0.1);
  padding: 2px 6px;
  border-radius: 10px;
}

/* 标签云 */
.tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.tag-item {
  padding: 5px 12px;
  background-color: rgba(255, 255, 255, 0.1);
  border-radius: 20px;
  color: #eee;
  text-decoration: none;
  font-size: 13px;
  transition: all 0.3s ease;
}

.tag-item:hover {
  background-color: #ff6b8b;
  color: #fff;
  transform: scale(1.05);
}

/* 热门文章 */
.hot-article-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.hot-article-item {
  padding: 8px 0;
  border-bottom: 1px solid rgba(255, 255, 255, 0.05);
  transition: all 0.3s ease;
}

.hot-article-item:last-child {
  border-bottom: none;
}

.hot-article-item:hover {
  transform: translateX(5px);
}

.hot-article-item a {
  display: flex;
  align-items: center;
  color: #eee;
  text-decoration: none;
  font-size: 14px;
}

.rank {
  display: inline-block;
  width: 20px;
  height: 20px;
  line-height: 20px;
  text-align: center;
  background-color: #ff6b8b;
  border-radius: 50%;
  font-size: 12px;
  margin-right: 10px;
}

.hot-article-item .title {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.hot-article-item a:hover .title {
  color: #ff6b8b;
}

/* 右侧内容区域 */
.content-right {
  flex: 1;
  position: relative;
  z-index: 2;
  display: flex;
  flex-direction: column;
  gap: 30px;
}

/* 搜索框 */
.search-box {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}

.search-input {
  flex: 1;
  height: 40px;
  padding: 0 15px;
  background-color: rgba(17, 40, 65, 0.9);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 20px;
  color: #fff;
  outline: none;
  font-size: 14px;
}

.search-input::placeholder {
  color: #ccc;
}

.search-btn {
  width: 80px;
  height: 40px;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 20px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.search-btn:hover {
  background-color: #ff4757;
  transform: scale(1.05);
}

/* 博客列表 */
.blog-list {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

.blog-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 25px;
  transition: all 0.3s ease;
  overflow: hidden;
}

.blog-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.2);
}

.blog-card::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.1), rgba(10, 25, 41, 0));
  opacity: 0;
  transition: opacity 0.3s ease;
}

.blog-card:hover::after {
  opacity: 1;
}

.blog-title {
  font-size: 20px;
  margin-bottom: 10px;
}

.blog-title a {
  color: #fff;
  text-decoration: none;
  transition: all 0.3s ease;
}

.blog-title a:hover {
  color: #ff6b8b;
  text-shadow: 0 0 5px rgba(255, 107, 139, 0.3);
}

.blog-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  font-size: 13px;
  color: #ccc;
  margin-bottom: 15px;
}

.meta-item a {
  color: #ff6b8b;
  text-decoration: none;
}

.meta-item a:hover {
  text-decoration: underline;
}

.blog-excerpt {
  font-size: 15px;
  line-height: 1.6;
  color: #eee;
  margin-bottom: 15px;
}

.read-more {
  color: #ff6b8b;
  text-decoration: none;
  font-weight: 500;
}

.read-more:hover {
  text-decoration: underline;
}

.blog-footer {
  display: flex;
  gap: 20px;
  font-size: 14px;
  color: #ccc;
}

.like-btn, .comment-btn {
  cursor: pointer;
  transition: color 0.3s ease;
}

.like-btn:hover, .comment-btn:hover {
  color: #ff6b8b;
}

/* 分页控件 */
.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 10px;
  margin-top: 20px;
}

.page-btn {
  width: 40px;
  height: 40px;
  background-color: rgba(17, 40, 65, 0.9);
  border: none;
  border-radius: 5px;
  color: #eee;
  cursor: pointer;
  transition: all 0.3s ease;
}

.page-btn.active {
  background-color: #ff6b8b;
  color: #fff;
}

.page-btn:hover:not(.active) {
  background-color: rgba(255, 107, 139, 0.2);
}

.prev-btn, .next-btn {
  width: 80px;
}

/* 页脚样式 */
.footer {
  width: 100%;
  background-color: rgba(10, 25, 41, 0.9);
  padding: 30px 0;
  margin-top: 50px;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
  position: relative;
  z-index: 2;
}

.footer-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 15px;
  text-align: center;
}

.footer-info {
  font-size: 14px;
  color: #ccc;
  line-height: 1.6;
}

.footer-links {
  display: flex;
  gap: 20px;
}

.footer-links a {
  color: #eee;
  text-decoration: none;
  font-size: 14px;
  transition: color 0.3s ease;
}

.footer-links a:hover {
  color: #ff6b8b;
}

/* 响应式适配 */
@media (max-width: 992px) {
  .bg-container {
    flex-direction: column;
    padding: 30px 20px;
  }

  .sidebar {
    width: 100%;
    max-width: 400px;
    margin: 0 auto;
  }

  .blog-title {
    font-size: 18px;
  }

  .blog-meta {
    gap: 10px;
  }
}

@media (max-width: 576px) {
  .nav-right {
    gap: 15px;
  }

  .nav-item {
    font-size: 14px;
  }

  .search-box {
    flex-direction: column;
  }

  .search-btn {
    width: 100%;
  }

  .pagination {
    flex-wrap: wrap;
  }
}
</style>