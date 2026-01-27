<template>
  <div class="blog-detail-page">
    <!-- 雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 星星鼠标容器（和参考页完全一致） -->
    <div ref="starElement" class="star-cursor"></div>
    <!-- 拖尾容器（星星鼠标必须的，参考页里的核心） -->
    <div id="snow-trail-container" class="trail-container"></div>

    <!-- 顶部导航栏 -->
    <nav class="nav-bar">
      <div class="nav-container">
        <div class="nav-left">高宇轩的技术博客</div>
        <div class="nav-right">
          <a href="javascript:;" class="nav-item" @click="goBack">博客首页</a>
          <a href="#" class="nav-item">技术分类</a>
          <a href="#" class="nav-item">标签合集</a>
          <a href="#" class="nav-item">关于我</a>
          <a href="#" class="nav-item">留言板</a>
          <span class="theme-toggle">●</span>
        </div>
      </div>
    </nav>

    <!-- 主内容区域 -->
    <main class="detail-container">
      <!-- 加载中提示 -->
      <div class="loading-tip" v-if="loading">加载文章详情中...</div>

      <!-- 文章不存在提示 -->
      <div class="empty-tip" v-if="!loading && !articleDetail.id">
        该文章不存在或已被删除
      </div>

      <!-- 文章详情内容 -->
      <div class="article-content" v-if="!loading && articleDetail.id">
        <!-- 文章标题区 -->
        <div class="article-header">
          <h1 class="article-title">{{ articleDetail.title }}</h1>
          <div class="article-meta">
            <span class="meta-item">📅 {{ formatDate(articleDetail.createTime) }}</span>
            <span class="meta-item">📁 {{ getCategoryName(articleDetail.categoryId) }}</span>
            <span class="meta-item">👁️ {{ articleDetail.viewCount || 0 }}</span>
            <span class="meta-item">👍 {{ articleDetail.likeCount || 0 }}</span>
            <span class="meta-item">💬 {{ articleDetail.commentCount || 0 }}</span>
          </div>
        </div>

        <!-- 文章标签 -->
        <div class="article-tags" v-if="articleDetail.tags && articleDetail.tags.length">
          <span class="tag-item" v-for="tag in articleDetail.tags" :key="tag.id || tag">
            {{ tag.name || tag }}
          </span>
        </div>

        <!-- 文章正文（支持HTML渲染） -->
        <div class="article-body" v-html="articleDetail.content"></div>

        <!-- 文章底部操作区 -->
        <div class="article-footer">
          <button class="like-btn" @click="handleLike">
            👍 {{ articleDetail.likeCount || 0 }} 点赞
          </button>
          <button class="back-btn" @click="goBack">← 返回博客列表</button>
        </div>
      </div>
    </main>

    <!-- 底部栏（复用参考页风格） -->
    <footer class="custom-footer">
      <div class="footer-top">
        <div class="update-container">
          <i class="update-icon">📅</i>
          <span class="update-time">最后更新: 2026-01-27</span>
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
  </div>
</template>

<script>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
// 完全和参考页一致的导入方式
import { StarMouse } from '@/utils/index.js'
// 导入API
import { getArticleDetail } from '@/api/blog/article'
import { getCategoryList } from '@/api/blog/category'

export default {
  name: 'BlogDetail', // 匹配路由中的name: BlogDetail
  setup() {
    const route = useRoute() // 获取路由参数
    const router = useRouter()
    const snowCanvas = ref(null)
    let snowEffectInstance = null

    // 星星鼠标 - 和参考页完全一致的变量命名
    const starElement = ref(null)
    let starMouseInstance = null

    // 文章详情数据
    const articleDetail = ref({})
    // 加载状态
    const loading = ref(true)
    // 分类列表（用于匹配分类名称）
    const categoryList = ref([])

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

    // 获取文章详情
    const fetchArticleDetail = async () => {
      const id = route.query.id
      if (!id) {
        loading.value = false
        return
      }

      try {
        loading.value = true
        // 1. 先获取分类列表
        const categoryRes = await getCategoryList()
        if (categoryRes.code === 200) {
          categoryList.value = categoryRes.rows || []
        }

        // 2. 获取文章详情
        const res = await getArticleDetail(id)
        if (res.code === 200) {
          articleDetail.value = res.data || {}
        } else {
          console.error('获取文章详情失败：', res.msg)
          alert('获取文章详情失败：' + res.msg)
        }
      } catch (error) {
        console.error('获取文章详情异常：', error)
        alert('获取文章失败，请稍后重试')
      } finally {
        loading.value = false
      }
    }

    // 点赞功能（示例）
    const handleLike = () => {
      if (!articleDetail.value.id) return
      // 本地临时更新，实际项目调用点赞接口
      articleDetail.value.likeCount = (articleDetail.value.likeCount || 0) + 1
    }

    // 返回博客列表页
    const goBack = () => {
      router.push({ name: 'BlogList' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转博客列表失败:', err)
        }
      })
    }

    // 初始化
    onMounted(async () => {
      await fetchArticleDetail()

      // 雪花特效暂时注释（参考页也是注释的，如需开启可取消）
      // if (snowCanvas.value) {
      //   snowEffectInstance = new SnowEffect(snowCanvas.value)
      //   snowEffectInstance.init()
      // }

      // 初始化星星鼠标 - 和参考页1:1的配置
      if (starElement.value) {
        // 创建星星鼠标实例（完全复用参考页的配置参数）
        starMouseInstance = new StarMouse({
          element: starElement.value,
          speed: 0.22, // 跟随速度（参考页的丝滑参数）
          size: 24,    // 星星大小
          trailLength: 8, // 拖尾长度
          trailSize: 8,   // 拖尾粒子大小
          trailContainerId: 'snow-trail-container', // 拖尾容器ID（必须和模板里的id一致）
          // 糖果配色（和页面粉色风格匹配）
          colors: [
            '#fff3b9', '#87ffbb', '#ffc2d1', '#d6ffff', '#fff8f9'
          ]
        })
        // 初始化星星鼠标
        starMouseInstance.init()
        console.log('星星鼠标初始化成功') // 调试日志
      } else {
        console.error('星星鼠标DOM元素获取失败')
      }
    })

    // 销毁
    onUnmounted(() => {
      // 销毁雪花特效
      if (snowEffectInstance && typeof snowEffectInstance.destroy === 'function') {
        snowEffectInstance.destroy()
        snowEffectInstance = null
      }

      // 销毁星星鼠标 - 和参考页一致的销毁方式
      if (starMouseInstance && typeof starMouseInstance.destroy === 'function') {
        starMouseInstance.destroy()
        starMouseInstance = null
      }
    })

    return {
      snowCanvas,
      starElement, // 暴露星星鼠标ref给模板
      articleDetail,
      loading,
      formatDate,
      getCategoryName,
      handleLike,
      goBack
    }
  }
}
</script>

<style scoped>
/* 全局样式重置（和参考页完全一致） */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
  cursor: none !important; /* 全局隐藏原生鼠标 */
}

/* 页面容器（复用参考页的粉色可爱风） */
.blog-detail-page {
  width: 100vw;
  min-height: 100vh;
  background-color: #fff8f9; /* 浅粉色背景 */
  color: #886677; /* 文字主色 */
  position: relative;
  overflow-x: hidden;
}

/* 雪花Canvas样式（和参考页一致） */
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

/* 星星鼠标容器样式（1:1复制参考页） */
.star-cursor {
  pointer-events: none;
  z-index: 9999999;
  /* 星星样式由StarMouse类内部设置，这里只需基础定位 */
}

/* 拖尾容器样式（1:1复制参考页，必须有） */
.trail-container {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 9999998;
}

/* 导航栏样式（复用参考页的粉色风格） */
.nav-bar {
  width: 100%;
  height: 70px;
  background-color: rgba(255, 194, 209, 0.8); /* 浅粉色背景 */
  position: fixed;
  top: 0;
  left: 0;
  z-index: 100;
  backdrop-filter: blur(5px);
  border-bottom: 1px solid #ffd6e0; /* 粉色边框 */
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
}
.nav-item:hover {
  color: #ff6b8b; /* 主粉色 */
}
.theme-toggle {
  font-size: 12px;
  color: #ff6b8b; /* 主粉色 */
}

/* 详情页容器（适配参考页的布局） */
.detail-container {
  max-width: 1200px;
  min-height: calc(100vh - 70px);
  margin: 0 auto;
  padding: 80px 20px 60px;
  position: relative;
  z-index: 1;
}

/* 加载/空提示（复用参考页的粉色风格） */
.loading-tip, .empty-tip {
  padding: 30px;
  text-align: center;
  color: #886677; /* 次要文字色 */
  font-size: 16px;
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  margin-top: 20px;
  border: 2px solid #ffd6e0; /* 粉色边框 */
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1); /* 粉色阴影 */
}

/* 文章内容区（复用参考页的粉色风格） */
.article-content {
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  padding: 25px;
  box-shadow: 0 8px 24px rgba(255, 107, 139, 0.12); /* 粉色阴影 */
  border: 2px solid #ffd6e0; /* 粉色边框 */
  margin-top: 20px;
  transition: all 0.3s ease;
}
.article-content:hover {
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3);
}

/* 文章标题 - 粉色系（参考页风格） */
.article-header {
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 2px solid #ff6b8b; /* 粉色下划线 */
}
.article-title {
  font-size: 28px;
  line-height: 1.4;
  margin-bottom: 15px;
  color: #ff6b8b; /* 主粉色 */
}
.article-meta {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  font-size: 14px;
  color: #886677; /* 次要文字色 */
}
.meta-item {
  display: flex;
  align-items: center;
  gap: 5px;
}

/* 文章标签 - 粉色系（参考页风格） */
.article-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #ffd6e0; /* 粉色边框 */
}
.tag-item {
  padding: 6px 14px;
  background-color: rgba(255, 107, 139, 0.2); /* 浅粉色背景 */
  border-radius: 18px; /* 圆角 */
  color: #ff6b8b; /* 主粉色 */
  font-size: 13px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}
.tag-item:hover {
  background-color: #ff6b8b; /* 主粉色 */
  color: #ffffff; /* 白色文字 */
  transform: scale(1.05);
  box-shadow: 0 4px 8px rgba(255, 107, 139, 0.3);
}

/* 文章正文 - 粉色系（参考页风格） */
.article-body {
  font-size: 16px;
  line-height: 1.8;
  color: #665566; /* 调整文字色更易读 */
  margin-bottom: 30px;
}
.article-body p {
  margin-bottom: 18px;
  text-align: justify;
}
.article-body h2, .article-body h3 {
  margin: 24px 0 16px;
  color: #ff6b8b; /* 主粉色 */
  border-bottom: 1px solid #ffd6e0; /* 粉色下划线 */
  padding-bottom: 5px;
}
.article-body img {
  max-width: 100%;
  border-radius: 12px; /* 圆角 */
  margin: 15px auto;
  display: block;
  border: 2px solid #ffd6e0; /* 粉色边框 */
  transition: all 0.3s ease;
}
.article-body img:hover {
  transform: scale(1.02);
  box-shadow: 0 8px 16px rgba(255, 107, 139, 0.2);
}
.article-body pre {
  background-color: rgba(255, 194, 209, 0.1); /* 浅粉色背景 */
  padding: 20px;
  border-radius: 12px; /* 圆角 */
  overflow-x: auto;
  margin: 20px 0;
  color: #665566; /* 次要文字色 */
  border: 1px solid #ffd6e0; /* 粉色边框 */
  font-size: 14px;
}
.article-body code {
  background-color: rgba(255, 194, 209, 0.3); /* 浅粉色背景 */
  padding: 3px 8px;
  border-radius: 6px;
  color: #ff6b8b; /* 主粉色 */
  font-size: 14px;
}

/* 文章底部 - 粉色系（参考页风格） */
.article-footer {
  display: flex;
  gap: 12px;
  padding-top: 20px;
  border-top: 1px solid #ffd6e0; /* 粉色边框 */
}
.like-btn, .back-btn {
  flex: 1;
  padding: 10px 0;
  border-radius: 20px; /* 圆角 */
  border: none;
  cursor: none !important;
  transition: all 0.3s ease;
  font-size: 14px;
  text-align: center;
  box-shadow: 0 4px 10px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
}
.like-btn {
  background-color: #ff87a2; /* 浅粉色 */
  color: #ffffff; /* 白色文字 */
}
.like-btn:hover {
  background-color: #ff6b8b; /* 主粉色 */
  color: #ffffff; /* 白色文字 */
  transform: scale(1.03);
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4); /* 加深阴影 */
}
.back-btn {
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
  color: #886677; /* 次要文字色 */
}
.back-btn:hover {
  background-color: rgba(255, 107, 139, 0.2); /* 深粉色背景 */
  color: #ff6b8b; /* 主粉色 */
  transform: scale(1.03);
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.2); /* 加深阴影 */
}

/* 底部栏（1:1复制参考页） */
.custom-footer {
  width: 100%;
  background-color: #fff8f9; /* 浅粉色背景 */
  border-top: 2px solid #ff6b8b; /* 粉色边框 */
  padding: 15px 20px;
  position: relative;
  z-index: 2;
  transition: all 0.3s ease;
  max-width: 1600px;
  margin: 0 auto;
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
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
}
.social-link:hover {
  color: #ffffff; /* 白色文字 */
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(255, 194, 209, 0.15)); /* 粉色渐变 */
  transform: translateY(-2px);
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
  padding-top: 10px;
}
.copyright-text {
  background: linear-gradient(90deg, #ff6b8b, #ff87a2, #ffd6e0); /* 粉色渐变 */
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

/* 响应式适配（完全复用参考页） */
@media (max-width: 768px) {
  /* 移动端恢复原生鼠标，隐藏星星鼠标 */
  .star-cursor {
    display: none !important;
  }
  .trail-container {
    display: none !important;
  }
  * {
    cursor: default !important;
  }

  .article-content {
    padding: 20px;
  }
  .article-title {
    font-size: 22px;
  }
  .article-body {
    font-size: 15px;
  }
  .nav-right {
    gap: 12px;
  }
  .nav-item {
    font-size: 13px;
  }
  .article-footer {
    flex-direction: column;
  }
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
}

@media (max-width: 576px) {
  .article-footer {
    flex-direction: column;
    gap: 10px;
  }
  .like-btn, .back-btn {
    width: 100%;
    height: 45px;
  }
}
</style>