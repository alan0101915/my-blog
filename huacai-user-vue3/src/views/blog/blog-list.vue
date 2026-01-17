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
    <main class="main-container">
      <!-- 左侧固定侧边栏（带透明滚动条） -->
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
              <span class="stats-num">{{ categoryList.length }}</span>
              <span class="stats-text">技术分类</span>
            </div>
            <div class="stats-item">
              <span class="stats-num">30+</span>
              <span class="stats-text">标签</span>
            </div>
          </div>
          <button class="subscribe-btn">订阅博客</button>
        </div>

        <!-- 分类导航（动态渲染） -->
        <div class="category-box">
          <div class="box-header">技术分类</div>
          <ul class="category-list" v-if="categoryList.length > 0">
            <!-- 全部分类 -->
            <li class="category-item" :class="{active: currentCategory === ''}" @click="handleCategoryClick('')">
              <a href="javascript:;">全部</a>
              <span class="count">{{ totalArticle }}</span>
            </li>
            <!-- 动态分类列表 -->
            <li class="category-item"
                v-for="category in categoryList"
                :key="category.id"
                :class="{active: currentCategory === category.id}"
                @click="handleCategoryClick(category.id)">
              <a href="javascript:;">{{ category.name }}</a>
              <span class="count">{{ category.articleCount || 0 }}</span>
            </li>
          </ul>
          <div class="empty-tip" v-else>
            加载分类中...
          </div>
        </div>

        <!-- 标签云 -->
        <div class="tag-cloud-box">
          <div class="box-header">标签云</div>
          <div class="tag-list">
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === 'SpringBoot'}" @click="handleTagClick('SpringBoot')">SpringBoot</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === 'Vue3'}" @click="handleTagClick('Vue3')">Vue3</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === 'MySQL优化'}" @click="handleTagClick('MySQL优化')">MySQL优化</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === 'Redis'}" @click="handleTagClick('Redis')">Redis</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === '多线程'}" @click="handleTagClick('多线程')">多线程</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === 'JVM'}" @click="handleTagClick('JVM')">JVM</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === '面试'}" @click="handleTagClick('面试')">面试</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === '项目实战'}" @click="handleTagClick('项目实战')">项目实战</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === '微服务'}" @click="handleTagClick('微服务')">微服务</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === 'Linux'}" @click="handleTagClick('Linux')">Linux</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === 'Git'}" @click="handleTagClick('Git')">Git</a>
            <a href="javascript:;" class="tag-item" :class="{active: currentTag === '算法'}" @click="handleTagClick('算法')">算法</a>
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

        <!-- 侧边栏底部页脚 -->
        <div class="sidebar-footer">
          <div class="footer-info">
            <p>© 2026 高宇轩的技术博客</p>
            <p>内蒙古呼和浩特 | 软件工程26届</p>
          </div>
          <div class="footer-links">
            <a href="#">关于本站</a>
            <a href="#">隐私政策</a>
            <a href="#">留言反馈</a>
          </div>
        </div>
      </div>

      <!-- 右侧文章内容区 -->
      <div class="content-area">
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

        <!-- 博客列表（底部添加加载触发标记） -->
        <div class="blog-list" v-if="articleList.length > 0">
          <div
              class="blog-card"
              v-for="(article, index) in articleList"
              :key="article.id"
              :data-index="index"
              :class="{
              'animate-in': articleList.length > 0,
              'loading-more': article.isLoadingMore
            }"
          >
            <!-- 新增：卡片装饰元素 -->
            <div class="card-decoration"></div>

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
          <!-- 无限滚动触发标记（用于IntersectionObserver） -->
          <div ref="loadTrigger" class="load-trigger"></div>
        </div>
        <div class="empty-tip" v-else>
          {{ listLoading ? '加载中...' : '暂无文章数据' }}
        </div>

        <!-- 加载提示 -->
        <div class="load-more-tip" v-if="articleList.length > 0">
          {{ loadingMore ? '加载更多...' : (hasMore ? '上拉加载更多' : '没有更多内容了') }}
        </div>
      </div>
    </main>
  </div>
</template>

<script>
import { ref, reactive, onMounted, onUnmounted, computed, nextTick } from 'vue'
import router from '@/router'
// 导入雪花特效工具类
import SnowEffect from '@/utils/snowEffect'
// 导入分类API
import { getCategoryList } from '@/api/blog/category'
// 导入文章API（包含新增的标签查询接口）
import {
  getArticleList,
  getHotArticles,
  getArticleDetail,
  getArticleListByTagName // 新增标签名称查询接口
} from '@/api/blog/article'

export default {
  name: 'BlogHomePage',
  setup() {
    // 雪花特效相关
    const snowCanvas = ref(null) // 获取canvas元素的ref
    let snowEffectInstance = null // 雪花特效实例

    // 分类列表（从后端获取）
    const categoryList = ref([])
    // 搜索和筛选参数
    const searchKeyword = ref('')
    const currentCategory = ref('')
    const currentTag = ref('') // 新增：当前选中的标签名称
    const totalArticle = ref(0)

    // 文章列表相关
    const articleList = ref([])
    const listLoading = ref(false)
    const loadingMore = ref(false)
    const hasMore = ref(true)
    const loadTrigger = ref(null) // 滚动触发标记的ref
    let observer = null // IntersectionObserver实例

    // 分页参数
    const pagination = reactive({
      currentPage: 1,
      pageSize: 5,
      total: 0,
      totalPage: 0
    })

    // 热门文章相关
    const hotArticles = ref([])
    const hotLoading = ref(false)

    // 格式化日期
    const formatDate = (date) => {
      if (!date) return '未知时间'
      const d = new Date(date)
      return `${d.getFullYear()}-${(d.getMonth() + 1).toString().padStart(2, '0')}-${d.getDate().toString().padStart(2, '0')}`
    }

    // 获取分类名称（从动态列表匹配）
    const getCategoryName = (categoryId) => {
      if (!categoryId) return '未知分类'
      const target = categoryList.value.find(item => item.id === categoryId)
      return target ? target.name : '未知分类'
    }

    // 计算总页数
    const totalPage = computed(() => {
      return Math.ceil(pagination.total / pagination.pageSize)
    })

    // 重置列表
    const resetArticleList = () => {
      articleList.value = []
      pagination.currentPage = 1
      hasMore.value = true
      // 重置后立即重新监听
      nextTick(() => {
        initIntersectionObserver()
      })
    }

    // 重构：获取文章列表（兼容分类/标签/搜索/全部）
    const fetchArticleList = async (isLoadMore = false) => {
      // 防止重复请求
      if ((isLoadMore && (loadingMore.value || !hasMore.value)) || (!isLoadMore && listLoading.value)) {
        return
      }

      try {
        if (isLoadMore) loadingMore.value = true
        else listLoading.value = true

        let res;
        // 优先级：分类 > 标签 > 搜索 > 全部
        if (currentCategory.value) {
          // 按分类查
          res = await getArticleList({
            pageNum: pagination.currentPage,
            pageSize: pagination.pageSize,
            categoryId: currentCategory.value,
            isPublish: 1
          })
        } else if (currentTag.value) {
          // 按标签名称查（调用专属接口）
          res = await getArticleListByTagName({
            tagName: currentTag.value,
            isPublish: 1,
            pageNum: pagination.currentPage,
            pageSize: pagination.pageSize
          })
        } else if (searchKeyword.value) {
          // 按关键词搜索
          res = await getArticleList({
            pageNum: pagination.currentPage,
            pageSize: pagination.pageSize,
            title: searchKeyword.value,
            isPublish: 1
          })
        } else {
          // 查全部
          res = await getArticleList({
            pageNum: pagination.currentPage,
            pageSize: pagination.pageSize,
            isPublish: 1
          })
        }

        if (res.code === 200) {
          const newList = res.rows || []
          pagination.total = res.total || 0
          pagination.totalPage = Math.ceil(pagination.total / pagination.pageSize)
          totalArticle.value = res.total || 0

          // 合并列表数据（添加加载更多标记）
          if (!isLoadMore) {
            articleList.value = newList
          } else {
            // 加载更多时标记新数据，用于动画优化
            articleList.value = [...articleList.value, ...newList.map(item => ({
              ...item,
              isLoadingMore: true
            }))]
          }

          // 判断是否还有更多数据
          hasMore.value = pagination.currentPage < pagination.totalPage

          // 加载完成后，确保触发标记存在并重新监听
          nextTick(() => {
            if (hasMore.value) {
              initIntersectionObserver()
            }
          })
        } else {
          console.error('文章列表加载失败：', res.msg || '接口返回异常')
          hasMore.value = false
        }
      } catch (error) {
        console.error('获取文章列表失败：', error)
        if (!isLoadMore) {
          articleList.value = []
          pagination.total = 0
          pagination.totalPage = 0
        }
        hasMore.value = false
      } finally {
        if (isLoadMore) loadingMore.value = false
        else listLoading.value = false
      }
    }

    // 初始化IntersectionObserver（无限滚动）
    const initIntersectionObserver = () => {
      // 销毁旧实例
      if (observer) {
        observer.disconnect()
        observer = null
      }

      // 如果没有触发标记或没有更多数据，直接返回
      if (!loadTrigger.value || !hasMore.value) return

      // 新实例：监听触发标记是否进入视口
      observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
          // 只有当标记进入视口、不在加载中、还有更多数据时才触发
          if (entry.isIntersecting && !loadingMore.value && hasMore.value) {
            pagination.currentPage += 1
            fetchArticleList(true)
          }
        })
      }, {
        threshold: 0.1, // 进入视口10%时触发
        rootMargin: '50px' // 提前50px触发，提升体验
      })

      // 开始监听触发标记
      observer.observe(loadTrigger.value)
    }

    // 获取分类列表（含文章数量）
    const fetchCategoryList = async () => {
      try {
        const res = await getCategoryList()
        if (res.code === 200) {
          categoryList.value = res.rows || []
        } else {
          console.error('分类列表加载失败：', res.msg)
        }
      } catch (error) {
        console.error('获取分类异常：', error)
      }
    }

    // 分类点击事件
    const handleCategoryClick = (categoryId) => {
      currentCategory.value = categoryId
      currentTag.value = '' // 清空标签选中状态
      searchKeyword.value = '' // 清空搜索框
      resetArticleList()
      fetchArticleList()
    }

    // 标签点击事件（重构：专属逻辑）
    const handleTagClick = (tagName) => {
      currentTag.value = tagName
      currentCategory.value = '' // 清空分类选中状态
      searchKeyword.value = '' // 清空搜索框
      resetArticleList()
      fetchArticleList()
    }

    // 搜索事件
    const handleSearch = () => {
      searchKeyword.value = searchKeyword.value.trim()
      if (!searchKeyword.value) return

      currentCategory.value = '' // 清空分类
      currentTag.value = '' // 清空标签
      resetArticleList()
      fetchArticleList()
    }

    // 跳转到文章详情
    const goToArticleDetail = async (id) => {
      try {
        const res = await getArticleDetail(id)
        if (res.code === 200) {
          // 跳转到文章详情页（需提前配置路由）
          router.push({ path: '/article/detail', query: { id } })
        } else {
          console.error('获取文章详情失败：', res.msg)
        }
      } catch (error) {
        console.error('获取文章详情异常：', error)
      }
    }

    // 获取热门文章
    const fetchHotArticles = async () => {
      try {
        hotLoading.value = true
        // 调用热门文章接口，指定返回5条
        const res = await getHotArticles(5)
        if (res.code === 200) {
          hotArticles.value = res.rows || []
        } else {
          console.error('热门文章加载失败：', res.msg || '接口返回异常')
          hotArticles.value = []
        }
      } catch (error) {
        console.error('获取热门文章失败：', error)
        hotArticles.value = []
      } finally {
        hotLoading.value = false
      }
    }

    // 初始化
    onMounted(async () => {
      // 先加载所有数据
      await fetchCategoryList()
      await fetchHotArticles()
      await fetchArticleList()

      // 数据加载完成后初始化雪花（避免主线程阻塞）
      nextTick(() => {
        initIntersectionObserver()

        // ✅ 修复：补全雪花初始化（调用init方法）
        if (snowCanvas.value) {
          snowEffectInstance = new SnowEffect(snowCanvas.value)
          snowEffectInstance.init() // 关键：调用初始化方法
        }
      })
    })

    // 销毁
    onUnmounted(() => {
      // 销毁雪花特效实例，防止内存泄漏
      if (snowEffectInstance) {
        snowEffectInstance.destroy()
        snowEffectInstance = null
      }

      // 销毁滚动监听
      if (observer) observer.disconnect()
    })

    return {
      snowCanvas, // 返回canvas的ref
      searchKeyword,
      currentCategory,
      currentTag, // 新增：返回标签选中状态
      totalArticle,
      categoryList,
      articleList,
      listLoading,
      loadingMore,
      hasMore,
      pagination,
      totalPage,
      hotArticles,
      hotLoading,
      loadTrigger,
      formatDate,
      getCategoryName,
      handleCategoryClick,
      handleTagClick,
      handleSearch,
      goToArticleDetail
    }
  }
}
</script>

<style scoped>
/* 原有样式全部保留，仅新增标签激活样式和动画样式 */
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
  transition: color 0.3s cubic-bezier(0.4, 0, 0.2, 1);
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

.main-container {
  max-width: 1200px;
  min-height: calc(100vh - 60px);
  margin: 0 auto;
  padding: 70px 20px 20px;
  display: flex;
  gap: 30px;
  position: relative;
  z-index: 1;
}

/* 左侧固定侧边栏 + CSDN风格透明滚动条 */
.sidebar {
  width: 300px;
  height: calc(100vh - 80px);
  position: sticky;
  top: 70px;
  display: flex;
  flex-direction: column;
  gap: 20px;
  overflow-y: auto;
  /* CSDN风格透明滚动条 - Firefox */
  scrollbar-width: thin;
  scrollbar-color: rgba(255, 107, 139, 0.3) transparent;
}

/* 左侧滚动条 - Chrome/Safari */
.sidebar::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}
.sidebar::-webkit-scrollbar-track {
  background: transparent;
}
.sidebar::-webkit-scrollbar-thumb {
  background-color: rgba(255, 107, 139, 0.3);
  border-radius: 3px;
  transition: background-color 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}
.sidebar::-webkit-scrollbar-thumb:hover {
  background-color: rgba(255, 107, 139, 0.5);
}

.content-area {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.profile-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 20px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.profile-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3);
}

.avatar-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
  margin-bottom: 15px;
}

.avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  object-fit: cover;
  border: 3px solid #ff6b8b;
}

.profile-name {
  font-size: 16px;
  font-weight: bold;
}

.profile-desc {
  font-size: 12px;
  color: #ccc;
  text-align: center;
}

.profile-icons {
  display: flex;
  gap: 12px;
  margin-top: 5px;
  font-size: 14px;
}

.profile-stats {
  display: flex;
  justify-content: space-around;
  padding: 10px 0;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  margin-bottom: 15px;
}

.stats-item {
  text-align: center;
}

.stats-num {
  display: block;
  font-size: 18px;
  font-weight: bold;
  color: #ff6b8b;
}

.stats-text {
  font-size: 11px;
  color: #ccc;
}

.subscribe-btn {
  width: 100%;
  height: 36px;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 18px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.subscribe-btn:hover {
  transform: scale(1.03);
  background-color: #ff4757;
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4);
}

.category-box, .tag-cloud-box, .hot-article-box {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 15px;
}

.box-header {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 12px;
  padding-bottom: 5px;
  border-bottom: 2px solid #ff6b8b;
}

.category-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.category-item {
  padding: 6px 8px;
  border-radius: 5px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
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
  font-size: 13px;
}

.category-item a:hover {
  color: #ff6b8b;
}

.count {
  font-size: 11px;
  color: #ccc;
  background-color: rgba(255, 255, 255, 0.1);
  padding: 2px 5px;
  border-radius: 8px;
}

.tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-item {
  padding: 4px 10px;
  background-color: rgba(255, 255, 255, 0.1);
  border-radius: 15px;
  color: #eee;
  text-decoration: none;
  font-size: 12px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  cursor: pointer;
}

/* 新增：标签激活样式 */
.tag-item.active {
  background-color: rgba(255, 107, 139, 0.2);
  color: #ff6b8b;
}

.tag-item:hover {
  background-color: #ff6b8b;
  color: #fff;
  transform: scale(1.03);
}

.hot-article-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.hot-article-item {
  padding: 6px 0;
  border-bottom: 1px solid rgba(255, 255, 255, 0.05);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.hot-article-item:last-child {
  border-bottom: none;
}

.hot-article-item:hover {
  transform: translateX(3px);
}

.hot-article-item a {
  display: flex;
  align-items: center;
  color: #eee;
  text-decoration: none;
  font-size: 13px;
}

.rank {
  display: inline-block;
  width: 18px;
  height: 18px;
  line-height: 18px;
  text-align: center;
  background-color: #ff6b8b;
  border-radius: 50%;
  font-size: 11px;
  margin-right: 8px;
}

.hot-article-item .title {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.hot-article-item a:hover .title {
  color: #ff6b8b;
}

.search-box {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}

.search-input {
  flex: 1;
  height: 38px;
  padding: 0 15px;
  background-color: rgba(17, 40, 65, 0.9);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 19px;
  color: #fff;
  outline: none;
  font-size: 13px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.search-input::placeholder {
  color: #ccc;
}

.search-input:focus {
  border-color: rgba(255, 107, 139, 0.5);
  box-shadow: 0 0 0 2px rgba(255, 107, 139, 0.2);
}

.search-btn {
  width: 80px;
  height: 38px;
  background-color: #ff6b8b;
  color: #fff;
  border: none;
  border-radius: 19px;
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  font-size: 13px;
}

.search-btn:hover {
  background-color: #ff4757;
  transform: scale(1.03);
  box-shadow: 0 0 10px rgba(255, 107, 139, 0.3);
}

.blog-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

/* 博客卡片样式 + 动画基础设置 - 重点优化 */
.blog-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 12px;
  padding: 24px;
  transition: all 0.6s cubic-bezier(0.175, 0.885, 0.32, 1.275); /* 更丝滑的弹性缓动 */
  overflow: hidden;
  position: relative;
  /* 动画初始状态 */
  opacity: 0;
  transform: translateY(20px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.12);
  border: 1px solid rgba(255, 255, 255, 0.05);
}

/* 新增：卡片装饰元素 - 渐变光效 */
.card-decoration {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(
      120deg,
      rgba(255, 107, 139, 0) 0%,
      rgba(255, 107, 139, 0.05) 50%,
      rgba(255, 107, 139, 0) 100%
  );
  background-size: 200% 200%;
  opacity: 0;
  transition: all 0.8s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  z-index: 1;
  pointer-events: none;
}

/* 渐入上浮动画定义 */
@keyframes fadeInUp {
  0% {
    opacity: 0;
    transform: translateY(20px) scale(0.98);
  }
  100% {
    opacity: 1;
    transform: translateY(0) scale(1);
  }
}

/* 触发入场动画 */
.blog-card.animate-in {
  animation: fadeInUp 0.8s ease forwards;
  /* 根据索引延迟入场，每个卡片延迟0.1s */
  animation-delay: calc(var(--animation-delay) * 0.1s);
}

/* 加载更多时的动画优化（更快的动画） */
.blog-card.loading-more {
  animation-duration: 0.5s;
}

/* 通过data-index设置延迟变量 */
.blog-card[data-index="0"] { --animation-delay: 0; }
.blog-card[data-index="1"] { --animation-delay: 1; }
.blog-card[data-index="2"] { --animation-delay: 2; }
.blog-card[data-index="3"] { --animation-delay: 3; }
.blog-card[data-index="4"] { --animation-delay: 4; }
.blog-card[data-index="5"] { --animation-delay: 5; }
.blog-card[data-index="6"] { --animation-delay: 6; }
.blog-card[data-index="7"] { --animation-delay: 7; }
.blog-card[data-index="8"] { --animation-delay: 8; }
.blog-card[data-index="9"] { --animation-delay: 9; }

/* 鼠标悬浮浮动特效 - 全面优化 */
.blog-card:hover {
  transform: translateY(-10px) scale(1.02); /* 更大的上浮和缩放效果 */
  box-shadow: 0 20px 40px rgba(255, 107, 139, 0.25),
  0 0 0 1px rgba(255, 107, 139, 0.1); /* 双层阴影+微光边框 */
  background-color: rgba(17, 40, 65, 0.95); /* 略微提亮背景 */

  /* 激活装饰光效 */
  .card-decoration {
    opacity: 1;
    animation: gradientFlow 3s ease infinite;
  }

  /* 标题文字放大 */
  .blog-title {
    transform: translateX(-4px);
  }

  /* 元信息轻微上浮 */
  .blog-meta {
    transform: translateY(-2px);
  }

  /* 按钮微缩放 */
  .like-btn, .comment-btn {
    transform: scale(1.1);
  }
}

/* 渐变流动动画 */
@keyframes gradientFlow {
  0% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
  100% {
    background-position: 0% 50%;
  }
}

.blog-title {
  font-size: 18px;
  margin-bottom: 12px;
  position: relative;
  z-index: 2;
  transition: transform 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}

.blog-title a {
  color: #fff;
  text-decoration: none;
  transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  cursor: pointer;
  position: relative;
}

/* 标题文字hover特效 */
.blog-title a::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 0;
  height: 1px;
  background: linear-gradient(90deg, #ff6b8b, #ff8fa3);
  transition: width 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}

.blog-title a:hover {
  color: #ff6b8b;
  text-shadow: 0 0 8px rgba(255, 107, 139, 0.4);
}

.blog-title a:hover::after {
  width: 100%;
}

.blog-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  font-size: 12px;
  color: #ccc;
  margin-bottom: 16px;
  position: relative;
  z-index: 2;
  transition: transform 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}

.meta-item a {
  color: #ff6b8b;
  text-decoration: none;
  cursor: pointer;
  transition: all 0.3s ease;
}

.meta-item a:hover {
  text-decoration: underline;
  color: #ff8fa3;
}

.blog-excerpt {
  font-size: 14px;
  line-height: 1.6;
  color: #eee;
  margin-bottom: 16px;
  position: relative;
  z-index: 2;
  transition: all 0.4s ease;
}

.read-more {
  color: #ff6b8b;
  text-decoration: none;
  font-weight: 500;
  cursor: pointer;
  font-size: 13px;
  transition: all 0.3s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  padding-left: 4px;
}

.read-more:hover {
  text-decoration: underline;
  color: #ff8fa3;
  padding-left: 8px;
}

.blog-footer {
  display: flex;
  gap: 20px;
  font-size: 13px;
  color: #ccc;
  position: relative;
  z-index: 2;
  padding-top: 8px;
  border-top: 1px solid rgba(255, 255, 255, 0.05);
}

.like-btn, .comment-btn {
  cursor: pointer;
  transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  padding: 4px 8px;
  border-radius: 4px;
}

.like-btn:hover, .comment-btn:hover {
  color: #ff6b8b;
  background-color: rgba(255, 107, 139, 0.1);
}

/* 无限滚动触发标记（不可见） */
.load-trigger {
  height: 1px;
  margin-top: 10px;
}

/* 加载提示 */
.empty-tip, .load-more-tip {
  padding: 15px;
  text-align: center;
  color: #ccc;
  font-size: 13px;
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  transition: all 0.3s ease;
}

.empty-tip:hover, .load-more-tip:hover {
  background-color: rgba(17, 40, 65, 0.95);
  color: #eee;
}

/* 侧边栏底部页脚样式 */
.sidebar-footer {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  padding: 15px;
  margin-top: auto;
  text-align: center;
}

.sidebar-footer .footer-info {
  font-size: 11px;
  color: #ccc;
  line-height: 1.4;
  margin-bottom: 8px;
}

.sidebar-footer .footer-links {
  display: flex;
  justify-content: center;
  gap: 12px;
}

.sidebar-footer .footer-links a {
  color: #eee;
  text-decoration: none;
  font-size: 11px;
  transition: color 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.sidebar-footer .footer-links a:hover {
  color: #ff6b8b;
}

/* 响应式适配 */
@media (max-width: 992px) {
  .main-container {
    flex-direction: column;
    padding: 70px 15px 20px;
  }

  .sidebar {
    width: 100%;
    height: auto;
    position: static;
    top: 0;
    margin-bottom: 20px;
  }

  .content-area {
    width: 100%;
  }

  .sidebar-footer {
    margin-top: 20px;
  }

  /* 移动端弱化悬浮效果，提升体验 */
  .blog-card {
    padding: 20px;
  }

  .blog-card:hover {
    transform: translateY(-6px) scale(1.01);
    box-shadow: 0 12px 24px rgba(255, 107, 139, 0.2);
  }

  .card-decoration {
    display: none; /* 移动端关闭渐变光效，提升性能 */
  }
}

@media (max-width: 576px) {
  .nav-right {
    gap: 12px;
  }

  .nav-item {
    font-size: 13px;
  }

  .search-box {
    flex-direction: column;
  }

  .search-btn {
    width: 100%;
  }

  .blog-card:hover {
    transform: translateY(-4px) scale(1.005);
  }
}
</style>