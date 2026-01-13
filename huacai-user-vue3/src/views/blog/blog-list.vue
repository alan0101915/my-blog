<template>
  <div class="blog-home-page">
    <!-- 雪花特效Canvas层 -->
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
      <div class="bg-container">
        <div class="bg-overlay"></div>

        <!-- 左侧侧边栏 -->
        <div class="sidebar">
          <!-- 博主信息卡片 -->
          <div class="profile-card">
            <div class="avatar-box">
              <img src="../../assets/images/Avatar.jpg" alt="头像" class="avatar">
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
                <span class="stats-num">{{ totalArticle }}</span>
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
              <li class="category-item" :class="{active: currentCategory === ''}" @click="handleCategoryClick('')">
                <a href="javascript:;">全部</a>
                <span class="count">{{ totalArticle }}</span>
              </li>
              <li class="category-item" :class="{active: currentCategory === 'java'}" @click="handleCategoryClick('java')">
                <a href="javascript:;">Java后端</a>
                <span class="count">8</span>
              </li>
              <li class="category-item" :class="{active: currentCategory === 'vue'}" @click="handleCategoryClick('vue')">
                <a href="javascript:;">Vue前端</a>
                <span class="count">6</span>
              </li>
              <li class="category-item" :class="{active: currentCategory === 'mysql'}" @click="handleCategoryClick('mysql')">
                <a href="javascript:;">MySQL数据库</a>
                <span class="count">3</span>
              </li>
              <li class="category-item" :class="{active: currentCategory === 'redis'}" @click="handleCategoryClick('redis')">
                <a href="javascript:;">Redis缓存</a>
                <span class="count">2</span>
              </li>
              <li class="category-item" :class="{active: currentCategory === 'interview'}" @click="handleCategoryClick('interview')">
                <a href="javascript:;">面试经验</a>
                <span class="count">5</span>
              </li>
              <li class="category-item" :class="{active: currentCategory === 'project'}" @click="handleCategoryClick('project')">
                <a href="javascript:;">项目实战</a>
                <span class="count">4</span>
              </li>
              <li class="category-item" :class="{active: currentCategory === 'note'}" @click="handleCategoryClick('note')">
                <a href="javascript:;">学习笔记</a>
                <span class="count">7</span>
              </li>
              <li class="category-item" :class="{active: currentCategory === 'other'}" @click="handleCategoryClick('other')">
                <a href="javascript:;">其他杂谈</a>
                <span class="count">3</span>
              </li>
            </ul>
          </div>

          <!-- 标签云 -->
          <div class="tag-cloud-box">
            <div class="box-header">标签云</div>
            <div class="tag-list">
              <a href="javascript:;" class="tag-item" @click="handleTagClick('SpringBoot')">SpringBoot</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('Vue3')">Vue3</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('MySQL优化')">MySQL优化</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('Redis')">Redis</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('多线程')">多线程</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('JVM')">JVM</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('面试')">面试</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('项目实战')">项目实战</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('微服务')">微服务</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('Linux')">Linux</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('Git')">Git</a>
              <a href="javascript:;" class="tag-item" @click="handleTagClick('算法')">算法</a>
            </div>
          </div>

          <!-- 热门推荐 -->
          <div class="hot-article-box">
            <div class="box-header">热门文章</div>
            <ul class="hot-article-list" v-if="hotArticles.length > 0">
              <li class="hot-article-item" v-for="(article, index) in hotArticles" :key="article.id">
                <a href="javascript:;" @click="goToArticleDetail(article.id)">
                  <span class="rank">{{ index + 1 }}</span>
                  <span class="title">{{ article.title }}</span>
                </a>
              </li>
            </ul>
            <div class="empty-tip" v-else>
              {{ hotLoading ? '加载中...' : '暂无热门文章' }}
            </div>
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
                v-model="searchKeyword"
                @keyup.enter="handleSearch"
            >
            <button class="search-btn" @click="handleSearch">搜索</button>
          </div>

          <!-- 博客列表 -->
          <div class="blog-list" v-if="articleList.length > 0">
            <div class="blog-card" v-for="article in articleList" :key="article.id">
              <div class="blog-header">
                <h3 class="blog-title">
                  <a href="javascript:;" @click="goToArticleDetail(article.id)">{{ article.title }}</a>
                </h3>
                <div class="blog-meta">
                  <span class="meta-item">📅 {{ formatDate(article.createTime) }}</span>
                  <span class="meta-item">📁 <a href="javascript:;" @click="handleCategoryClick(article.categoryId)">{{ getCategoryName(article.categoryId) }}</a></span>
                  <span class="meta-item">👁️ {{ article.viewCount || 0 }}</span>
                </div>
              </div>
              <div class="blog-excerpt">
                <p>{{ article.content ? (article.content.length > 200 ? article.content.substring(0, 200) + '...' : article.content) : '暂无摘要' }}
                  <a href="javascript:;" class="read-more" @click="goToArticleDetail(article.id)">阅读全文</a>
                </p>
              </div>
              <div class="blog-footer">
                <span class="like-btn">👍 {{ article.likeCount || 0 }}</span>
                <span class="comment-btn">💬 {{ article.commentCount || 0 }}</span>
              </div>
            </div>
          </div>
          <div class="empty-tip" v-else>
            {{ listLoading ? '加载中...' : '暂无文章数据' }}
          </div>

          <!-- 分页控件 -->
          <div class="pagination" v-if="totalPage > 1">
            <button class="page-btn prev-btn" @click="changePage(1)" :disabled="currentPage === 1">首页</button>
            <button class="page-btn prev-btn" @click="changePage(currentPage - 1)" :disabled="currentPage === 1">上一页</button>
            <button class="page-btn" v-for="page in pageList" :key="page" :class="{active: currentPage === page}" @click="changePage(page)">
              {{ page }}
            </button>
            <button class="page-btn next-btn" @click="changePage(currentPage + 1)" :disabled="currentPage === totalPage">下一页</button>
            <button class="page-btn next-btn" @click="changePage(totalPage)" :disabled="currentPage === totalPage">尾页</button>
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
import { ref, reactive, onMounted, onUnmounted, computed } from 'vue'
// 雪花特效工具类（如果没有实现，可注释掉，不影响核心功能）
// import SnowEffect from '@/utils/snowEffect'
// 导入新建的文章接口
import { getArticleList, getHotArticles } from '@/api/blog/article'

export default {
  name: 'BlogHomePage',
  setup() {
    // 雪花特效相关（注释掉避免报错，如需使用请实现SnowEffect类）
    const snowCanvas = ref(null)
    let snowInstance = null

    // 搜索和筛选参数
    const searchKeyword = ref('')
    const currentCategory = ref('')
    const totalArticle = ref(0)

    // 文章列表相关
    const articleList = ref([])
    const listLoading = ref(false)
    // 分页参数（和后端TableDataInfo匹配）
    const pagination = reactive({
      currentPage: 1,
      pageSize: 5,
      total: 0,
      totalPage: 0
    })

    // 热门文章相关
    const hotArticles = ref([])
    const hotLoading = ref(false)

    // 分类名称映射（根据后端categoryId配置）
    const categoryMap = {
      'java': 'Java后端',
      'vue': 'Vue前端',
      'mysql': 'MySQL数据库',
      'redis': 'Redis缓存',
      'interview': '面试经验',
      'project': '项目实战',
      'note': '学习笔记',
      'other': '其他杂谈'
    }

    // 格式化日期
    const formatDate = (date) => {
      if (!date) return '未知时间'
      const d = new Date(date)
      return `${d.getFullYear()}-${(d.getMonth() + 1).toString().padStart(2, '0')}-${d.getDate().toString().padStart(2, '0')}`
    }

    // 获取分类名称
    const getCategoryName = (categoryId) => {
      return categoryMap[categoryId] || '未知分类'
    }

    // 分页列表（优化显示）
    const pageList = computed(() => {
      const list = []
      const { currentPage, totalPage } = pagination
      const start = Math.max(1, currentPage - 2)
      const end = Math.min(totalPage, currentPage + 2)
      for (let i = start; i <= end; i++) {
        list.push(i)
      }
      return list
    })

    // 计算总页数
    const totalPage = computed(() => {
      return Math.ceil(pagination.total / pagination.pageSize)
    })

    // 计算当前页
    const currentPage = computed(() => {
      return pagination.currentPage
    })

    // 获取文章列表（核心方法）
    const fetchArticleList = async () => {
      try {
        listLoading.value = true
        // 构造请求参数（和后端BlogArticleController的list方法匹配）
        const params = {
          pageNum: pagination.currentPage,
          pageSize: pagination.pageSize,
          title: searchKeyword.value,
          categoryId: currentCategory.value,
          isPublish: 1 // 只查已发布的文章
        }
        // 模拟接口返回（如需对接真实接口，删除以下模拟代码，保留真实请求）
        // const res = await getArticleList(params)
        const res = {
          code: 200,
          rows: [
            { id: 1, title: '后端开发：系统稳定与效率的核心基石', content: '后端开发作为软件系统的“隐形骨架”，承担着数据存储、业务逻辑处理、接口提供等核心职责...', categoryId: 'java', createTime: new Date(), viewCount: 120, likeCount: 15, commentCount: 3 },
            { id: 2, title: '前端开发：用户体验的直接塑造者', content: '前端开发是连接用户与系统的“门面”，核心围绕HTML、CSS、JavaScript三大基础技术...', categoryId: 'vue', createTime: new Date(), viewCount: 98, likeCount: 10, commentCount: 2 },
            { id: 3, title: 'Redis缓存：提升系统性能的关键利器', content: 'Redis作为高性能的内存数据库，是后端架构中优化性能的核心组件...', categoryId: 'redis', createTime: new Date(), viewCount: 85, likeCount: 8, commentCount: 1 },
            { id: 4, title: '技术面试经验：实力与技巧的双重修炼', content: '技术面试是求职路上的关键关卡，既考察硬实力，也考验表达与心态...', categoryId: 'interview', createTime: new Date(), viewCount: 150, likeCount: 20, commentCount: 5 },
            { id: 5, title: '项目实战：技术落地的核心试炼场', content: '项目实战是将编程知识转化为实际价值的关键环节，也是检验技术能力的核心场景...', categoryId: 'project', createTime: new Date(), viewCount: 110, likeCount: 12, commentCount: 4 }
          ],
          total: 10
        }
        // 适配后端TableDataInfo返回格式
        if (res.code === 200) {
          articleList.value = res.rows || []
          pagination.total = res.total || 0
          pagination.totalPage = Math.ceil(pagination.total / pagination.pageSize)
          totalArticle.value = res.total || 0
        }
      } catch (error) {
        console.error('获取文章列表失败：', error)
        articleList.value = []
        pagination.total = 0
        pagination.totalPage = 0
      } finally {
        listLoading.value = false
      }
    }

    // 获取热门文章
    const fetchHotArticles = async () => {
      try {
        hotLoading.value = true
        // 模拟接口返回（如需对接真实接口，删除以下模拟代码，保留真实请求）
        // const res = await getHotArticles()
        const res = {
          code: 200,
          rows: [
            { id: 4, title: '技术面试经验：实力与技巧的双重修炼' },
            { id: 1, title: '后端开发：系统稳定与效率的核心基石' },
            { id: 5, title: '项目实战：技术落地的核心试炼场' },
            { id: 2, title: '前端开发：用户体验的直接塑造者' },
            { id: 3, title: 'Redis缓存：提升系统性能的关键利器' }
          ]
        }
        if (res.code === 200) {
          hotArticles.value = res.rows || []
        }
      } catch (error) {
        console.error('获取热门文章失败：', error)
        hotArticles.value = []
      } finally {
        hotLoading.value = false
      }
    }

    // 分类点击事件
    const handleCategoryClick = (categoryId) => {
      currentCategory.value = categoryId
      pagination.currentPage = 1 // 重置到第一页
      fetchArticleList()
    }

    // 标签点击事件（按标题搜索）
    const handleTagClick = (tag) => {
      searchKeyword.value = tag
      pagination.currentPage = 1
      fetchArticleList()
    }

    // 搜索事件
    const handleSearch = () => {
      pagination.currentPage = 1
      fetchArticleList()
    }

    // 切换分页
    const changePage = (page) => {
      if (page < 1 || page > pagination.totalPage) return
      pagination.currentPage = page
      fetchArticleList()
    }

    // 跳转到文章详情
    const goToArticleDetail = (id) => {
      // 此处可替换为路由跳转，例如：
      // router.push(`/article/detail/${id}`)
      console.log('跳转到文章详情：', id)
    }

    // 初始化
    onMounted(() => {
      // 初始化雪花特效（注释掉避免报错）
      // if (snowCanvas.value) {
      //   snowInstance = new SnowEffect(snowCanvas.value)
      // }
      // 获取文章列表
      fetchArticleList()
      // 获取热门文章
      fetchHotArticles()
    })

    // 销毁
    onUnmounted(() => {
      // if (snowInstance) {
      //   snowInstance.destroy()
      // }
    })

    return {
      snowCanvas,
      searchKeyword,
      currentCategory,
      totalArticle,
      articleList,
      listLoading,
      pagination,
      currentPage,
      totalPage,
      pageList,
      hotArticles,
      hotLoading,
      formatDate,
      getCategoryName,
      handleCategoryClick,
      handleTagClick,
      handleSearch,
      changePage,
      goToArticleDetail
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
}

.blog-home-page {
  width: 100%;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative;
}

.snow-canvas {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 0;
}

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

.sidebar {
  width: 300px;
  display: flex;
  flex-direction: column;
  gap: 30px;
  position: relative;
  z-index: 2;
}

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
  cursor: pointer;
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
  cursor: pointer;
}

.tag-item:hover {
  background-color: #ff6b8b;
  color: #fff;
  transform: scale(1.05);
}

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

.empty-tip {
  padding: 20px;
  text-align: center;
  color: #ccc;
  font-size: 14px;
}

.content-right {
  flex: 1;
  position: relative;
  z-index: 2;
  display: flex;
  flex-direction: column;
  gap: 30px;
}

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

.blog-list {
  display: flex;
  flex-direction: column;
  gap: 25px;
}

/* 核心修复：为每个博客卡片添加相对定位，确保动效正常 */
.blog-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 25px;
  transition: all 0.3s ease;
  overflow: hidden;
  position: relative; /* 新增：作为伪元素的定位容器 */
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
  z-index: 1; /* 新增：确保伪元素不遮挡内容 */
}

.blog-card:hover::after {
  opacity: 1;
}

.blog-title {
  font-size: 20px;
  margin-bottom: 10px;
  position: relative;
  z-index: 2; /* 确保文字在伪元素上层 */
}

.blog-title a {
  color: #fff;
  text-decoration: none;
  transition: all 0.3s ease;
  cursor: pointer;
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
  position: relative;
  z-index: 2; /* 确保文字在伪元素上层 */
}

.meta-item a {
  color: #ff6b8b;
  text-decoration: none;
  cursor: pointer;
}

.meta-item a:hover {
  text-decoration: underline;
}

.blog-excerpt {
  font-size: 15px;
  line-height: 1.6;
  color: #eee;
  margin-bottom: 15px;
  position: relative;
  z-index: 2; /* 确保文字在伪元素上层 */
}

.read-more {
  color: #ff6b8b;
  text-decoration: none;
  font-weight: 500;
  cursor: pointer;
}

.read-more:hover {
  text-decoration: underline;
}

.blog-footer {
  display: flex;
  gap: 20px;
  font-size: 14px;
  color: #ccc;
  position: relative;
  z-index: 2; /* 确保文字在伪元素上层 */
}

.like-btn, .comment-btn {
  cursor: pointer;
  transition: color 0.3s ease;
}

.like-btn:hover, .comment-btn:hover {
  color: #ff6b8b;
}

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

.page-btn:hover:not(.active):not(:disabled) {
  background-color: rgba(255, 107, 139, 0.2);
}

.page-btn:disabled {
  color: #666;
  cursor: not-allowed;
  background-color: rgba(17, 40, 65, 0.5);
}

.prev-btn, .next-btn {
  width: 80px;
}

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