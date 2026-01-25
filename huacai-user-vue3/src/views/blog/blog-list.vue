<template>
  <div class="blog-home-page">
    <!-- 雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 雪花拖尾容器 -->
    <div class="snow-trail-container" id="snow-trail-container"></div>
    <!-- 雪花鼠标DOM元素（供工具类使用） -->
    <div ref="snowMouseElement" class="snow-mouse"></div>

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
              placeholder="搜索文章/分类/标签..."
              class="search-input"
              v-model="searchKeyword"
              @keyup.enter="handleSearch"
          >
          <button class="search-btn" @click="handleSearch">搜索</button>
        </div>

        <!-- 搜索结果提示 -->
        <div v-if="searchTip" class="search-tip">{{ searchTip }}</div>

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
            <!-- 卡片装饰元素 -->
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
// 注释掉雪花工具类（如果没有对应的实现）
// import { SnowEffect, SnowMouse } from '@/utils' // 引入封装的雪花鼠标类

// 模拟API请求（如果没有真实后端接口，取消注释使用模拟数据）
// 导入分类API（模拟）
const getCategoryList = async () => {
  return {
    code: 200,
    rows: [
      { id: '1', name: 'Java后端', articleCount: 15 },
      { id: '2', name: '前端开发', articleCount: 10 },
      { id: '3', name: '数据库', articleCount: 8 },
      { id: '4', name: '面试经验', articleCount: 5 }
    ]
  }
}

// 导入文章API（模拟）
const getArticleList = async (params) => {
  const mockArticles = [
    {
      id: '1',
      title: 'SpringBoot整合MyBatis-Plus实战教程',
      createTime: '2026-01-20',
      categoryId: '1',
      viewCount: 1258,
      likeCount: 89,
      commentCount: 23,
      content: 'MyBatis-Plus（简称MP）是一个MyBatis的增强工具，在MyBatis的基础上只做增强不做改变，为简化开发、提高效率而生。本文将详细讲解如何在SpringBoot项目中整合MyBatis-Plus，包括基本配置、CRUD操作、分页插件、条件构造器等核心功能的使用。通过实战案例，让你快速掌握MyBatis-Plus的使用技巧，提升开发效率。'
    },
    {
      id: '2',
      title: 'Vue3组合式API完全指南',
      createTime: '2026-01-15',
      categoryId: '2',
      viewCount: 987,
      likeCount: 76,
      commentCount: 18,
      content: 'Vue3的组合式API（Composition API）是Vue3的核心特性之一，相比Vue2的选项式API，它提供了更灵活的代码组织方式和更好的类型支持。本文将从基础到进阶，全面讲解组合式API的使用，包括setup函数、响应式API（ref、reactive）、生命周期钩子、依赖注入等内容，并通过实际案例演示如何使用组合式API开发复杂组件。'
    },
    {
      id: '3',
      title: 'MySQL索引优化实战：从原理到实践',
      createTime: '2026-01-10',
      categoryId: '3',
      viewCount: 1560,
      likeCount: 120,
      commentCount: 35,
      content: '索引是MySQL性能优化的核心，合理的索引设计可以极大提升查询效率。本文将深入讲解MySQL索引的底层原理（B+树结构）、常见索引类型（主键索引、普通索引、联合索引、唯一索引）、索引失效场景以及优化技巧。通过实际案例分析慢查询SQL，手把手教你如何优化索引，让你的查询性能提升10倍以上。'
    },
    {
      id: '4',
      title: 'Redis分布式锁实现方案详解',
      createTime: '2026-01-05',
      categoryId: '3',
      viewCount: 1120,
      likeCount: 95,
      commentCount: 28,
      content: '在分布式系统中，分布式锁是解决并发问题的重要手段。Redis作为高性能的缓存中间件，常被用来实现分布式锁。本文将详细讲解基于Redis的分布式锁的多种实现方案，包括基本的SETNX实现、带过期时间的实现、Redlock算法等，并分析每种方案的优缺点和适用场景。同时提供完整的代码实现，帮助你在项目中正确使用Redis分布式锁。'
    },
    {
      id: '5',
      title: 'Java多线程并发编程核心知识点总结',
      createTime: '2026-01-01',
      categoryId: '1',
      viewCount: 1380,
      likeCount: 108,
      commentCount: 32,
      content: '多线程并发编程是Java高级开发的必备技能，也是面试的重点考察内容。本文将系统总结Java多线程的核心知识点，包括线程的创建方式、线程状态、同步机制（synchronized、Lock）、线程池、CAS、AQS、ThreadLocal等，并结合实际案例讲解并发编程中的常见问题（如死锁、竞态条件）及其解决方案。'
    }
  ]

  return {
    code: 200,
    rows: mockArticles.slice((params.pageNum-1)*params.pageSize, params.pageNum*params.pageSize),
    total: 12
  }
}

const getHotArticles = async (limit) => {
  return {
    code: 200,
    rows: [
      { id: '1', title: 'SpringBoot整合MyBatis-Plus实战教程' },
      { id: '3', title: 'MySQL索引优化实战：从原理到实践' },
      { id: '5', title: 'Java多线程并发编程核心知识点总结' },
      { id: '4', title: 'Redis分布式锁实现方案详解' },
      { id: '2', title: 'Vue3组合式API完全指南' }
    ]
  }
}

const getArticleDetail = async (id) => {
  return {
    code: 200,
    data: {
      id,
      title: '文章详情',
      content: '文章内容详情...'
    }
  }
}

const getArticleListByTagName = async (params) => {
  return getArticleList(params)
}

export default {
  name: 'BlogList', // 匹配路由中的name: BlogList
  setup() {
    // 雪花特效相关
    const snowCanvas = ref(null)
    let snowEffectInstance = null

    // 雪花鼠标相关（完全匹配你的工具类）
    const snowMouseElement = ref(null)
    let snowMouseInstance = null

    // 分类列表（从后端获取）
    const categoryList = ref([])
    // 搜索和筛选参数
    const searchKeyword = ref('')
    const currentCategory = ref('')
    const currentTag = ref('')
    const totalArticle = ref(0)
    // 搜索提示
    const searchTip = ref('')

    // 文章列表相关
    const articleList = ref([])
    const listLoading = ref(false)
    const loadingMore = ref(false)
    const hasMore = ref(true)
    const loadTrigger = ref(null)
    let observer = null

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

    // 所有标签列表（和标签云保持一致）
    const allTags = ref([
      'SpringBoot', 'Vue3', 'MySQL优化', 'Redis', '多线程',
      'JVM', '面试', '项目实战', '微服务', 'Linux', 'Git', '算法'
    ])

    // 格式化日期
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

    // 获取分类名称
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
      searchTip.value = ''
      nextTick(() => {
        initIntersectionObserver()
      })
    }

    // 获取文章列表（兼容分类/标签/搜索/全部）
    const fetchArticleList = async (isLoadMore = false) => {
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
          // 按标签名称查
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

          if (!isLoadMore) {
            articleList.value = newList
          } else {
            articleList.value = [...articleList.value, ...newList.map(item => ({
              ...item,
              isLoadingMore: true
            }))]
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

    // 初始化无限滚动监听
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

    // 获取分类列表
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

    // 搜索事件（支持分类/标签/标题）
    const handleSearch = () => {
      const keyword = searchKeyword.value.trim()
      if (!keyword) {
        searchTip.value = ''
        return
      }

      // 清空原有筛选
      currentCategory.value = ''
      currentTag.value = ''
      resetArticleList()

      // 1. 优先匹配分类
      const matchedCategory = categoryList.value.find(item =>
          item.name.toLowerCase().includes(keyword.toLowerCase())
      )

      if (matchedCategory) {
        currentCategory.value = matchedCategory.id
        searchTip.value = `已筛选【${matchedCategory.name}】分类下的文章`
        fetchArticleList()
        return
      }

      // 2. 匹配标签
      const matchedTag = allTags.value.find(tag =>
          tag.toLowerCase().includes(keyword.toLowerCase())
      )

      if (matchedTag) {
        currentTag.value = matchedTag
        searchTip.value = `已筛选【${matchedTag}】标签下的文章`
        fetchArticleList()
        return
      }

      // 3. 标题搜索
      searchTip.value = `正在搜索包含「${keyword}」的文章`
      fetchArticleList()
    }

    // 跳转到文章详情（核心适配你的路由）
    const goToArticleDetail = (id) => {
      if (!id) {
        console.error('文章ID不能为空');
        alert('文章ID不存在，无法跳转');
        return;
      }
      // 使用命名路由跳转，匹配你的路由配置
      router.push({
        name: 'BlogDetail',
        query: { id }
      }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转文章详情失败:', err)
        }
      });
    }

    // 获取热门文章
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

    // 初始化
    onMounted(async () => {
      // 加载基础数据
      await fetchCategoryList()
      await fetchHotArticles()
      await fetchArticleList()

      // 初始化雪花和滚动监听
      nextTick(() => {
        initIntersectionObserver()

        // 注释掉雪花特效初始化（如果没有对应的工具类）
        // // 初始化雪花特效
        // if (snowCanvas.value) {
        //   snowEffectInstance = new SnowEffect(snowCanvas.value)
        //   snowEffectInstance.init()
        // }

        // // 初始化你的雪花鼠标工具类（100%匹配你的调用方式）
        // if (snowMouseElement.value) {
        //   // 1. 创建SnowMouse实例（无参构造，匹配你的代码）
        //   snowMouseInstance = new SnowMouse()
        //   // 2. 调用init方法，传入DOM元素（完全匹配你的接口）
        //   snowMouseInstance.init(snowMouseElement.value)
        // }
      })
    })

    // 销毁
    onUnmounted(() => {
      // 注释掉雪花特效销毁（如果没有对应的工具类）
      // // 销毁雪花特效
      // if (snowEffectInstance) {
      //   snowEffectInstance.destroy()
      //   snowEffectInstance = null
      // }

      // 销毁滚动监听
      if (observer) observer.disconnect()

      // 注释掉雪花鼠标销毁（如果没有对应的工具类）
      // // 销毁你的雪花鼠标工具类实例（匹配你的destroy方法）
      // if (snowMouseInstance) {
      //   snowMouseInstance.destroy()
      //   snowMouseInstance = null
      // }
    })

    return {
      snowCanvas,
      snowMouseElement, // 暴露给模板的ref
      searchKeyword,
      currentCategory,
      currentTag,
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
      goToArticleDetail,
      searchTip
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
  //cursor: none !important;
}

.blog-home-page {
  width: 100%;
  min-height: 100vh;
  background-color: #fff8f9; /* 粉色系背景 */
  color: #886677; /* 文字主色 */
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

/* 雪花鼠标容器样式（仅占位，具体样式由你的工具类控制） */
.snow-mouse {
  /* 基础占位样式，你的工具类会覆盖这些样式 */
  display: block;
  /* 隐藏原生鼠标，配合雪花鼠标显示 */
}

/* 隐藏原生鼠标（配合雪花鼠标效果） */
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

  /* 移动端恢复原生鼠标，隐藏雪花鼠标 */
  .snow-mouse {
    display: none !important;
  }
  body {
    cursor: default !important;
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