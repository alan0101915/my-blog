<template>
  <div class="blog-home-page">
    <!-- 1. 雪花Canvas层（保留） -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>

    <!-- 2. 星星鼠标核心DOM + 拖尾容器（新增） -->
    <div id="star-mouse" class="star-mouse"></div>
    <div id="snow-trail-container" class="trail-container"></div>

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
            <img src="../../assets/images/Avatar.jpg" alt="头像" class="avatar" onerror="this.src='https://via.placeholder.com/80/ff6b8b/ffffff?text=头像'">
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
              <!-- 固定：全站总文章数 -->
              <span class="stats-num">{{ globalTotalArticle }}</span>
              <span class="stats-text">博客文章</span>
            </div>
            <div class="stats-item">
              <span class="stats-num">{{ categoryList.length }}</span>
              <span class="stats-text">技术分类</span>
            </div>
            <div class="stats-item">
              <span class="stats-num">{{ allTags.length }}</span>
              <span class="stats-text">标签</span>
            </div>
          </div>
          <button class="subscribe-btn">订阅博客</button>
        </div>

        <!-- 分类导航（动态渲染） -->
        <div class="category-box">
          <div class="box-header">技术分类</div>
          <ul class="category-list" v-if="categoryList.length > 0">
            <li class="category-item" :class="{active: currentCategory === ''}" @click="handleCategoryClick('')">
              <a href="javascript:;">全部</a>
              <!-- 固定：全站总文章数 -->
              <span class="count">{{ globalTotalArticle }}</span>
            </li>
            <li class="category-item"
                v-for="category in categoryList"
                :key="category.id"
                :class="{active: currentCategory === category.id}"
                @click="handleCategoryClick(category.id)">
              <a href="javascript:;">{{ category.name }}</a>
              <!-- 显示统计后的分类文章数 -->
              <span class="count">{{ category.articleCount || 0 }}</span>
            </li>
          </ul>
          <div class="empty-tip" v-else>加载分类中...</div>
        </div>

        <!-- 标签云（动态渲染：替换静态标签为后端获取的 allTags） -->
        <div class="tag-cloud-box">
          <div class="box-header">标签云</div>
          <div class="tag-list" v-if="allTags.length > 0">
            <a href="javascript:;"
               class="tag-item"
               v-for="tag in allTags"
               :key="typeof tag === 'string' ? tag : tag.id"
               :class="{active: currentTag === (typeof tag === 'string' ? tag : tag.name)}"
               @click="handleTagClick(typeof tag === 'string' ? tag : tag.name)">
              {{ typeof tag === 'string' ? tag : tag.name }}
            </a>
          </div>
          <div class="empty-tip" v-else>{{ tagLoading ? '加载标签中...' : '暂无标签数据' }}</div>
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
          <div class="empty-tip" v-else>{{ hotLoading ? '加载中...' : '暂无热门文章' }}</div>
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
              placeholder="搜索文章/分类/标签..."
              class="search-input"
              v-model="searchKeyword"
              @keyup.enter="handleSearch"
          >
          <button class="search-btn" @click="handleSearch">搜索</button>
        </div>

        <!-- 搜索结果提示 -->
        <div v-if="searchTip" class="search-tip">{{ searchTip }}</div>

        <!-- 博客列表 -->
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
          <!-- 无限滚动触发标记 -->
          <div ref="loadTrigger" class="load-trigger"></div>
        </div>
        <div class="empty-tip" v-else>{{ listLoading ? '加载中...' : '暂无文章数据' }}</div>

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
// 引入项目封装的 request 网络请求工具
import request from '@/utils/request'
// 🌟 导入封装好的标签查询接口
import { getArticleListByTagName } from '@/api/blog/article.js'
// 引入星星鼠标类
import { StarMouse } from '@/utils/index.js'

/**
 * 真实网络请求：获取所有已发布文章（用于统计分类文章数）
 * @returns {Promise} 所有已发布文章列表
 */
const getAllPublishedArticles = async () => {
  try {
    const res = await request({
      url: '/blog/article/list',
      method: 'get',
      params: {
        pageNum: 1,
        pageSize: 9999, // 设为足够大的数，获取所有文章
        isPublish: 1
      }
    })
    return res.code === 200 ? res.rows || [] : []
  } catch (error) {
    console.error('获取所有文章失败：', error)
    return []
  }
}

/**
 * 真实网络请求：获取文章列表（分页+筛选）
 * @param {Object} params 筛选与分页参数
 * @returns {Promise} 接口返回结果
 */
const getArticleList = async (params) => {
  // 补全默认分页参数，避免接口报错
  const requestParams = {
    pageNum: 1,
    pageSize: 5,
    isPublish: 1,
    ...params
  }
  return request({
    url: '/blog/article/list',
    method: 'get',
    params: requestParams
  })
}

/**
 * 真实网络请求：获取热门文章
 * @param {Number} limit 返回条数限制
 * @returns {Promise} 接口返回结果
 */
const getHotArticles = async (limit) => {
  return request({
    url: '/blog/article/hot',
    method: 'get',
    params: { limit }
  })
}

/**
 * 真实网络请求：获取文章详情
 * @param {String/Number} id 文章ID
 * @returns {Promise} 接口返回结果
 */
const getArticleDetail = async (id) => {
  return request({
    url: '/blog/article/detail',
    method: 'get',
    params: { id }
  })
}

/**
 * 真实网络请求：获取分类列表
 */
const getCategoryList = async () => {
  return request({
    url: '/blog/category/list',
    method: 'get'
  })
}

/**
 * 真实网络请求：获取标签列表（替换模拟标签数据）
 */
const getTagList = async () => {
  return request({
    url: '/blog/tag/list',
    method: 'get'
  })
}

/**
 * 真实网络请求：获取全站总文章数（单独请求，确保固定不变）
 */
const getGlobalTotalArticle = async () => {
  try {
    const res = await getArticleList({
      pageNum: 1,
      pageSize: 1,
      isPublish: 1
    })
    return res.code === 200 ? res.total || 0 : 0
  } catch (error) {
    console.error('获取全站总文章数失败：', error)
    return 0
  }
}

/**
 * 🌟 核心逻辑：统计每个分类下的文章数
 * @param {Array} categoryList 分类列表
 * @param {Array} articleList 所有文章列表
 * @returns {Array} 带文章数的分类列表
 */
const calculateCategoryArticleCount = (categoryList, articleList) => {
  // 1. 按 categoryId 分组统计文章数
  const categoryCountMap = {}
  articleList.forEach(article => {
    const { categoryId } = article
    if (!categoryId) return
    // 累加对应分类的文章数
    categoryCountMap[categoryId] = (categoryCountMap[categoryId] || 0) + 1
  })

  // 2. 给每个分类添加 articleCount 字段
  return categoryList.map(category => {
    return {
      ...category,
      articleCount: categoryCountMap[category.id] || 0
    }
  })
}

// ---------------------- 业务逻辑（完整保留，已集成分类统计）----------------------
export default {
  name: 'BlogList',
  setup() {
    // 雪花Canvas相关（可选）
    const snowCanvas = ref(null)

    // 🌟 星星鼠标核心实例
    let starMouseInstance = null

    // 业务数据与状态
    const categoryList = ref([])
    const searchKeyword = ref('')
    const currentCategory = ref('')
    const currentTag = ref('')
    // 全局总文章数（固定不变，仅初始化时赋值）
    const globalTotalArticle = ref(0)
    const searchTip = ref('')
    const articleList = ref([])
    const listLoading = ref(false)
    const loadingMore = ref(false)
    const hasMore = ref(true)
    const loadTrigger = ref(null)
    let observer = null

    const pagination = reactive({
      currentPage: 1,
      pageSize: 5,
      total: 0,
      totalPage: 0
    })

    const hotArticles = ref([])
    const hotLoading = ref(false)

    // 标签列表：从后端接口获取（响应式数据）
    const allTags = ref([])
    const tagLoading = ref(false) // 标签加载状态

    // 工具方法：格式化日期
    const formatDate = (date) => {
      if (!date) return '未知时间'
      try {
        const d = new Date(date)
        if (isNaN(d.getTime())) return '未知时间'
        return `${d.getFullYear()}-${(d.getMonth() + 1).toString().padStart(2, '0')}-${d.getDate().toString().padStart(2, '0')}`
      } catch (e) {
        return '未知时间'
      }
    }

    // 工具方法：根据分类ID获取分类名称
    const getCategoryName = (categoryId) => {
      if (!categoryId) return '未知分类'
      const target = categoryList.value.find(item => item.id === categoryId)
      return target ? target.name : '未知分类'
    }

    // 计算属性：总页数
    const totalPage = computed(() => {
      return Math.ceil(pagination.total / pagination.pageSize)
    })

    // 重置文章列表（用于筛选、搜索、标签切换时）
    const resetArticleList = () => {
      articleList.value = []
      pagination.currentPage = 1
      hasMore.value = true
      searchTip.value = ''
      nextTick(() => {
        initIntersectionObserver()
      })
    }

    // 文章列表请求（支持加载更多，核心修改：使用导入的 getArticleListByTagName 接口）
    const fetchArticleList = async (isLoadMore = false) => {
      if ((isLoadMore && (loadingMore.value || !hasMore.value)) || (!isLoadMore && listLoading.value)) {
        return
      }

      try {
        if (isLoadMore) loadingMore.value = true
        else listLoading.value = true

        let res;
        if (currentCategory.value) {
          res = await getArticleList({
            pageNum: pagination.currentPage,
            pageSize: pagination.pageSize,
            categoryId: currentCategory.value,
            isPublish: 1
          })
        } else if (currentTag.value) {
          // 🌟 核心修改：调用导入的正式标签查询接口，适配参数格式
          res = await getArticleListByTagName({
            tagName: currentTag.value,
            isPublish: 1,
            pageNum: pagination.currentPage,
            pageSize: pagination.pageSize
          })
        } else if (searchKeyword.value) {
          res = await getArticleList({
            pageNum: pagination.currentPage,
            pageSize: pagination.pageSize,
            title: searchKeyword.value,
            isPublish: 1
          })
        } else {
          res = await getArticleList({
            pageNum: pagination.currentPage,
            pageSize: pagination.pageSize,
            isPublish: 1
          })
        }

        if (res.code === 200) {
          const newList = res.rows || []
          // 仅更新分页相关的总数量（不影响全局固定总文章数）
          pagination.total = res.total || 0
          pagination.totalPage = Math.ceil(pagination.total / pagination.pageSize)

          if (!isLoadMore) {
            articleList.value = newList
          } else {
            // 合并新数据，移除模拟数据的额外字段
            articleList.value = [...articleList.value, ...newList]
          }

          hasMore.value = pagination.currentPage < pagination.totalPage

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

    // 无限滚动初始化（IntersectionObserver）
    const initIntersectionObserver = () => {
      if (observer) {
        observer.disconnect()
        observer = null
      }

      if (!loadTrigger.value || !hasMore.value) return

      observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
          if (entry.isIntersecting && !loadingMore.value && hasMore.value) {
            pagination.currentPage += 1
            fetchArticleList(true)
          }
        })
      }, {
        threshold: 0.1,
        rootMargin: '50px'
      })

      observer.observe(loadTrigger.value)
    }

    // 分类列表请求（集成文章数统计）
    const fetchCategoryList = async () => {
      try {
        // 1. 获取原始分类列表
        const res = await getCategoryList()
        let rawCategoryList = res.code === 200 ? res.rows || [] : []

        // 2. 获取所有已发布文章
        const allArticles = await getAllPublishedArticles()

        // 3. 统计分类文章数并更新分类列表
        categoryList.value = calculateCategoryArticleCount(rawCategoryList, allArticles)
      } catch (error) {
        console.error('获取分类异常：', error)
        categoryList.value = []
      }
    }

    // 标签列表请求
    const fetchTagList = async () => {
      try {
        tagLoading.value = true
        const res = await getTagList()
        if (res.code === 200) {
          // 适配两种后端返回格式：
          // 情况1：接口返回 {code:200, rows: [...]}（和分类列表一致）
          allTags.value = res.rows || []
          // 情况2：接口返回 {code:200, data: [...]}（直接返回标签数组）
          // allTags.value = res.data || []
        } else {
          console.error('标签列表加载失败：', res.msg || '接口返回异常')
          allTags.value = []
        }
      } catch (error) {
        console.error('获取标签列表失败：', error)
        allTags.value = []
      } finally {
        tagLoading.value = false
      }
    }

    // 分类点击事件
    const handleCategoryClick = (categoryId) => {
      currentCategory.value = categoryId
      currentTag.value = ''
      searchKeyword.value = ''
      searchTip.value = ''
      resetArticleList()
      fetchArticleList()
    }

    // 标签点击事件
    const handleTagClick = (tagName) => {
      currentTag.value = tagName
      currentCategory.value = ''
      searchKeyword.value = ''
      searchTip.value = ''
      resetArticleList()
      fetchArticleList()
    }

    // 搜索事件
    const handleSearch = () => {
      const keyword = searchKeyword.value.trim()
      if (!keyword) {
        searchTip.value = ''
        return
      }

      currentCategory.value = ''
      currentTag.value = ''
      resetArticleList()

      // 匹配分类
      const matchedCategory = categoryList.value.find(item =>
          item.name.toLowerCase().includes(keyword.toLowerCase())
      )

      if (matchedCategory) {
        currentCategory.value = matchedCategory.id
        searchTip.value = `已筛选【${matchedCategory.name}】分类下的文章`
        fetchArticleList()
        return
      }

      // 匹配标签
      const matchedTag = allTags.value.find(tag =>
          (typeof tag === 'string' ? tag : tag.name).toLowerCase().includes(keyword.toLowerCase())
      )

      if (matchedTag) {
        currentTag.value = typeof matchedTag === 'string' ? matchedTag : matchedTag.name
        searchTip.value = `已筛选【${typeof matchedTag === 'string' ? matchedTag : matchedTag.name}】标签下的文章`
        fetchArticleList()
        return
      }

      // 匹配文章标题
      searchTip.value = `正在搜索包含「${keyword}」的文章`
      fetchArticleList()
    }

    // 跳转到文章详情
    const goToArticleDetail = (id) => {
      if (!id) {
        console.error('文章ID不能为空');
        alert('文章ID不存在，无法跳转');
        return;
      }
      router.push({
        name: 'BlogDetail',
        query: { id }
      }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转文章详情失败:', err)
        }
      });
    }

    // 热门文章请求
    const fetchHotArticles = async () => {
      try {
        hotLoading.value = true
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

    // 组件挂载初始化
    onMounted(async () => {
      // 1. 先获取全站总文章数（仅初始化一次，固定不变）
      globalTotalArticle.value = await getGlobalTotalArticle()
      // 2. 加载分类（已集成文章数统计）、标签、热门文章
      await fetchCategoryList()
      await fetchHotArticles()
      await fetchTagList()
      // 3. 加载分页文章列表
      await fetchArticleList()

      nextTick(() => {
        initIntersectionObserver()

        // 初始化星星鼠标
        const starMouseEl = document.getElementById('star-mouse')
        if (starMouseEl) {
          starMouseInstance = new StarMouse({
            element: starMouseEl,
            speed: 0.15,
            size: 24,
            trailLength: 8,
            trailSize: 8
          })
          starMouseInstance.init()
        }
      })
    })

    // 组件销毁清理
    onUnmounted(() => {
      // 销毁无限滚动监听
      if (observer) observer.disconnect()

      // 销毁星星鼠标实例
      if (starMouseInstance) {
        starMouseInstance.destroy()
        starMouseInstance = null
      }
    })

    // 暴露给模板的数据和方法
    return {
      snowCanvas,
      searchKeyword,
      currentCategory,
      currentTag,
      globalTotalArticle,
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
      goToArticleDetail,
      searchTip,
      allTags,
      tagLoading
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

.blog-home-page {
  width: 100%;
  min-height: 100vh;
  background-color: #fff8f9; /* 粉色系背景 */
  color: #886677; /* 文字主色 */
  position: relative;
}

/* 雪花Canvas样式（保留） */
.snow-canvas {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 0;
}

/* 🌟 星星鼠标 + 拖尾容器样式（新增） */
.star-mouse {
  display: none; /* 初始隐藏，由JS控制显示 */
}

.trail-container {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 9999997; /* 低于星星鼠标，高于页面内容 */
}

/* 隐藏原生鼠标（PC端） */
body {
  cursor: none !important;
}

/* 导航栏样式 - 粉色系 */
.nav-bar {
  width: 100%;
  height: 60px;
  background-color: rgba(255, 194, 209, 0.8); /* 浅粉色背景 */
  position: fixed;
  top: 0;
  left: 0;
  z-index: 100;
  backdrop-filter: blur(5px);
  border-bottom: 1px solid #ffd6e0; /* 粉色边框 */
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
  color: #ff6b8b; /* 主粉色 */
}

.nav-right {
  display: flex;
  align-items: center;
  gap: 25px;
}

.nav-item {
  color: #886677; /* 次要文字色 */
  text-decoration: none;
  font-size: 16px;
  transition: color 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.nav-item.active {
  color: #ff6b8b; /* 主粉色 */
  font-weight: bold;
}

.nav-item:hover {
  color: #ff6b8b; /* 主粉色 */
}

.theme-toggle {
  font-size: 12px;
  color: #ff6b8b; /* 主粉色 */
}

/* 主容器样式 */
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

/* 左侧侧边栏样式 */
.sidebar {
  width: 300px;
  height: calc(100vh - 80px);
  position: sticky;
  top: 70px;
  display: flex;
  flex-direction: column;
  gap: 20px;
  overflow-y: auto;
  /* 透明滚动条 - Firefox */
  scrollbar-width: thin;
  scrollbar-color: rgba(255, 107, 139, 0.3) transparent;
}

/* 透明滚动条 - Chrome/Safari */
.sidebar::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}
.sidebar::-webkit-scrollbar-track {
  background: transparent;
}
.sidebar::-webkit-scrollbar-thumb {
  background-color: rgba(255, 107, 139, 0.3); /* 粉色滚动条 */
  border-radius: 3px;
  transition: background-color 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}
.sidebar::-webkit-scrollbar-thumb:hover {
  background-color: rgba(255, 107, 139, 0.5); /* 加深粉色 */
}

/* 右侧内容区样式 */
.content-area {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 20px;
}

/* 博主信息卡片 - 粉色系 */
.profile-card {
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  padding: 20px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  border: 2px solid #ffd6e0; /* 粉色边框 */
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1); /* 粉色阴影 */
}

.profile-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3); /* 加深阴影 */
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
  border: 3px solid #ff6b8b; /* 粉色边框 */
}

.profile-name {
  font-size: 16px;
  font-weight: bold;
  color: #ff6b8b; /* 主粉色 */
}

.profile-desc {
  font-size: 12px;
  color: #886677; /* 次要文字色 */
  text-align: center;
}

.profile-icons {
  display: flex;
  gap: 12px;
  margin-top: 5px;
  font-size: 14px;
  color: #ff6b8b; /* 主粉色 */
}

.profile-stats {
  display: flex;
  justify-content: space-around;
  padding: 10px 0;
  border-top: 1px solid #ffd6e0; /* 粉色边框 */
  border-bottom: 1px solid #ffd6e0; /* 粉色边框 */
  margin-bottom: 15px;
}

.stats-item {
  text-align: center;
}

.stats-num {
  display: block;
  font-size: 18px;
  font-weight: bold;
  color: #ff6b8b; /* 主粉色 */
}

.stats-text {
  font-size: 11px;
  color: #886677; /* 次要文字色 */
}

.subscribe-btn {
  width: 100%;
  height: 36px;
  background-color: #ff87a2; /* 浅粉色 */
  color: #ffffff; /* 白色文字 */
  border: none;
  border-radius: 20px; /* 圆角 */
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  box-shadow: 0 4px 10px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
}

.subscribe-btn:hover {
  transform: scale(1.03);
  background-color: #ff6b8b; /* 深粉色 */
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4); /* 加深阴影 */
}

/* 分类/标签/热门文章盒子通用样式 - 粉色系 */
.category-box, .tag-cloud-box, .hot-article-box {
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  padding: 15px;
  border: 2px solid #ffd6e0; /* 粉色边框 */
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1); /* 粉色阴影 */
}

.box-header {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 12px;
  padding-bottom: 5px;
  border-bottom: 2px solid #ff6b8b; /* 粉色下划线 */
  color: #ff6b8b; /* 主粉色 */
}

/* 分类列表样式 - 粉色系 */
.category-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.category-item {
  padding: 6px 8px;
  border-radius: 10px; /* 圆角 */
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  display: flex;
  justify-content: space-between;
  align-items: center;
  cursor: pointer;
}

.category-item.active {
  background-color: rgba(255, 107, 139, 0.2); /* 浅粉色背景 */
}

.category-item:hover {
  background-color: rgba(255, 107, 139, 0.1); /* 更浅粉色 */
}

.category-item a {
  color: #886677; /* 次要文字色 */
  text-decoration: none;
  font-size: 13px;
}

.category-item a:hover {
  color: #ff6b8b; /* 主粉色 */
}

.count {
  font-size: 11px;
  color: #886677; /* 次要文字色 */
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
  padding: 2px 5px;
  border-radius: 8px;
}

/* 标签云样式 - 粉色系 */
.tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-item {
  padding: 4px 10px;
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
  border-radius: 15px; /* 圆角 */
  color: #886677; /* 次要文字色 */
  text-decoration: none;
  font-size: 12px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  cursor: pointer;
}

.tag-item.active {
  background-color: rgba(255, 107, 139, 0.2); /* 深粉色背景 */
  color: #ff6b8b; /* 主粉色 */
}

.tag-item:hover {
  background-color: #ff6b8b; /* 主粉色 */
  color: #ffffff; /* 白色文字 */
  transform: scale(1.03);
}

/* 热门文章样式 - 粉色系 */
.hot-article-list {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.hot-article-item {
  padding: 6px 0;
  border-bottom: 1px solid #ffd6e0; /* 粉色边框 */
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
  color: #886677; /* 次要文字色 */
  text-decoration: none;
  font-size: 13px;
}

.rank {
  display: inline-block;
  width: 18px;
  height: 18px;
  line-height: 18px;
  text-align: center;
  background-color: #ff6b8b; /* 主粉色 */
  border-radius: 50%;
  font-size: 11px;
  margin-right: 8px;
  color: #ffffff; /* 白色文字 */
}

.hot-article-item .title {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.hot-article-item a:hover .title {
  color: #ff6b8b; /* 主粉色 */
}

/* 搜索框样式 - 粉色系 */
.search-box {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}

.search-input {
  flex: 1;
  height: 38px;
  padding: 0 15px;
  background-color: #ffffff; /* 白色背景 */
  border: 2px solid #ffd6e0; /* 粉色边框 */
  border-radius: 20px; /* 圆角 */
  color: #886677; /* 次要文字色 */
  outline: none;
  font-size: 13px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.search-input::placeholder {
  color: #ccc; /* 占位符颜色 */
}

.search-input:focus {
  border-color: #ff6b8b; /* 主粉色边框 */
  box-shadow: 0 0 0 2px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
}

.search-btn {
  width: 80px;
  height: 38px;
  background-color: #ff87a2; /* 浅粉色 */
  color: #ffffff; /* 白色文字 */
  border: none;
  border-radius: 20px; /* 圆角 */
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  font-size: 13px;
  box-shadow: 0 4px 10px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
}

.search-btn:hover {
  background-color: #ff6b8b; /* 主粉色 */
  transform: scale(1.03);
  box-shadow: 0 0 10px rgba(255, 107, 139, 0.3); /* 加深阴影 */
}

/* 搜索提示样式 - 粉色系 */
.search-tip {
  font-size: 12px;
  color: #ff6b8b; /* 主粉色 */
  padding: 8px 10px;
  background-color: rgba(255, 107, 139, 0.1); /* 浅粉色背景 */
  border-radius: 10px; /* 圆角 */
  margin-bottom: 10px;
  transition: all 0.3s ease;
}

/* 博客列表样式 */
.blog-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

/* 博客卡片样式 - 粉色系 */
.blog-card {
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  padding: 24px;
  transition: all 0.6s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  overflow: hidden;
  position: relative;
  opacity: 0;
  transform: translateY(20px);
  box-shadow: 0 8px 24px rgba(255, 107, 139, 0.12); /* 粉色阴影 */
  border: 2px solid #ffd6e0; /* 粉色边框 */
}

/* 卡片装饰元素 - 粉色渐变 */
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

/* 渐入上浮动画 */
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

.blog-card.animate-in {
  animation: fadeInUp 0.8s ease forwards;
  animation-delay: calc(var(--animation-delay) * 0.1s);
}

.blog-card.loading-more {
  animation-duration: 0.5s;
}

/* 卡片索引延迟 */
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

/* 卡片悬浮效果 - 粉色系 */
.blog-card:hover {
  transform: translateY(-10px) scale(1.02);
  box-shadow: 0 20px 40px rgba(255, 107, 139, 0.25),
  0 0 0 1px rgba(255, 107, 139, 0.1); /* 粉色阴影 */
  background-color: #ffffff; /* 白色背景 */

  .card-decoration {
    opacity: 1;
    animation: gradientFlow 3s ease infinite;
  }

  .blog-title {
    transform: translateX(-4px);
  }

  .blog-meta {
    transform: translateY(-2px);
  }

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

/* 博客卡片内容样式 - 粉色系 */
.blog-title {
  font-size: 18px;
  margin-bottom: 12px;
  position: relative;
  z-index: 2;
  transition: transform 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  color: #886677; /* 次要文字色 */
}

.blog-title a {
  color: #ff6b8b; /* 主粉色 */
  text-decoration: none;
  transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  cursor: pointer;
  position: relative;
}

.blog-title a::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 0;
  height: 1px;
  background: linear-gradient(90deg, #ff6b8b, #ff8fa3); /* 粉色渐变下划线 */
  transition: width 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}

.blog-title a:hover {
  color: #ff6b8b; /* 主粉色 */
  text-shadow: 0 0 8px rgba(255, 107, 139, 0.4); /* 粉色文字阴影 */
}

.blog-title a:hover::after {
  width: 100%;
}

.blog-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  font-size: 12px;
  color: #886677; /* 次要文字色 */
  margin-bottom: 16px;
  position: relative;
  z-index: 2;
  transition: transform 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}

.meta-item a {
  color: #ff6b8b; /* 主粉色 */
  text-decoration: none;
  cursor: pointer;
  transition: all 0.3s ease;
}

.meta-item a:hover {
  text-decoration: underline;
  color: #ff8fa3; /* 浅粉色 */
}

.blog-excerpt {
  font-size: 14px;
  line-height: 1.6;
  color: #886677; /* 次要文字色 */
  margin-bottom: 16px;
  position: relative;
  z-index: 2;
  transition: all 0.4s ease;
}

.read-more {
  color: #ff6b8b; /* 主粉色 */
  text-decoration: none;
  font-weight: 500;
  cursor: pointer;
  font-size: 13px;
  transition: all 0.3s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  padding-left: 4px;
}

.read-more:hover {
  text-decoration: underline;
  color: #ff8fa3; /* 浅粉色 */
  padding-left: 8px;
}

.blog-footer {
  display: flex;
  gap: 20px;
  font-size: 13px;
  color: #886677; /* 次要文字色 */
  position: relative;
  z-index: 2;
  padding-top: 8px;
  border-top: 1px solid #ffd6e0; /* 粉色边框 */
}

.like-btn, .comment-btn {
  cursor: pointer;
  transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
  padding: 4px 8px;
  border-radius: 4px;
}

.like-btn:hover, .comment-btn:hover {
  color: #ff6b8b; /* 主粉色 */
  background-color: rgba(255, 107, 139, 0.1); /* 浅粉色背景 */
}

/* 无限滚动触发标记 */
.load-trigger {
  height: 1px;
  margin-top: 10px;
}

/* 空提示/加载提示样式 - 粉色系 */
.empty-tip, .load-more-tip {
  padding: 15px;
  text-align: center;
  color: #886677; /* 次要文字色 */
  font-size: 13px;
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  transition: all 0.3s ease;
  border: 2px solid #ffd6e0; /* 粉色边框 */
}

.empty-tip:hover, .load-more-tip:hover {
  background-color: #ffffff; /* 白色背景 */
  color: #ff6b8b; /* 主粉色 */
}

/* 侧边栏页脚样式 - 粉色系 */
.sidebar-footer {
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  padding: 15px;
  margin-top: auto;
  text-align: center;
  border: 2px solid #ffd6e0; /* 粉色边框 */
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1); /* 粉色阴影 */
}

.sidebar-footer .footer-info {
  font-size: 11px;
  color: #886677; /* 次要文字色 */
  line-height: 1.4;
  margin-bottom: 8px;
}

.sidebar-footer .footer-links {
  display: flex;
  justify-content: center;
  gap: 12px;
}

.sidebar-footer .footer-links a {
  color: #886677; /* 次要文字色 */
  text-decoration: none;
  font-size: 11px;
  transition: color 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.sidebar-footer .footer-links a:hover {
  color: #ff6b8b; /* 主粉色 */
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

  .blog-card {
    padding: 20px;
  }

  .blog-card:hover {
    transform: translateY(-6px) scale(1.01);
    box-shadow: 0 12px 24px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
  }

  .card-decoration {
    display: none;
  }

  /* 移动端恢复原生鼠标，隐藏星星鼠标 */
  body {
    cursor: default !important;
  }

  .star-mouse {
    display: none !important;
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