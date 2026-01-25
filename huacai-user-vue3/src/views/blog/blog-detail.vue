<template>
  <div class="blog-detail-page">
    <!-- 雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 雪花鼠标DOM元素（供工具类使用） -->
    <div ref="snowMouseElement" class="snow-mouse"></div>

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
  </div>
</template>

<script>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
// 导入雪花特效工具类
import SnowEffect from '@/utils/snowEffect'
// 导入你的雪花鼠标工具类（匹配你的路径）
import SnowMouse from '@/utils/mouse/Snow'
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

    // 雪花鼠标相关（完全匹配你的工具类）
    const snowMouseElement = ref(null)
    let snowMouseInstance = null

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
      router.push({ name: 'BlogList' })
    }

    // 初始化
    onMounted(async () => {
      await fetchArticleDetail()

      // 初始化雪花特效
      if (snowCanvas.value) {
        snowEffectInstance = new SnowEffect(snowCanvas.value)
        snowEffectInstance.init()
      }

      // 初始化你的雪花鼠标工具类（100%匹配你的调用方式）
      if (snowMouseElement.value) {
        // 1. 创建SnowMouse实例（无参构造）
        snowMouseInstance = new SnowMouse()
        // 2. 调用init方法，传入DOM元素
        snowMouseInstance.init(snowMouseElement.value)
      }
    })

    // 销毁
    onUnmounted(() => {
      // 销毁雪花特效
      if (snowEffectInstance) {
        snowEffectInstance.destroy()
        snowEffectInstance = null
      }

      // 销毁你的雪花鼠标工具类实例
      if (snowMouseInstance) {
        snowMouseInstance.destroy()
        snowMouseInstance = null
      }
    })

    return {
      snowCanvas,
      snowMouseElement, // 暴露给模板的ref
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
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
  cursor: none !important;
}
/* 基础样式 - 粉色可爱风 */
.blog-detail-page {
  width: 100%;
  min-height: 100vh;
  background-color: #fff8f9; /* 浅粉色背景 */
  color: #886677; /* 文字主色 */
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

/* 雪花鼠标容器样式（仅占位，具体样式由你的工具类控制） */
.snow-mouse {
  /* 基础占位样式，你的工具类会覆盖这些样式 */
  display: block;
}

/* 隐藏原生鼠标（配合雪花鼠标效果） */
:deep(body) {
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
  cursor: pointer;
}

.nav-item:hover {
  color: #ff6b8b; /* 主粉色 */
}

.theme-toggle {
  font-size: 12px;
  color: #ff6b8b; /* 主粉色 */
}

/* 详情页容器 */
.detail-container {
  max-width: 1000px;
  min-height: calc(100vh - 60px);
  margin: 0 auto;
  padding: 80px 20px 40px;
  position: relative;
  z-index: 1;
}

/* 加载/空提示 - 粉色系 */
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

/* 文章内容区 - 粉色系 */
.article-content {
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  padding: 30px;
  box-shadow: 0 8px 24px rgba(255, 107, 139, 0.12); /* 粉色阴影 */
  border: 2px solid #ffd6e0; /* 粉色边框 */
}

/* 文章标题 - 粉色系 */
.article-header {
  margin-bottom: 20px;
  padding-bottom: 20px;
  border-bottom: 2px solid #ff6b8b; /* 粉色下划线 */
}

.article-title {
  font-size: 24px;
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

/* 文章标签 - 粉色系 */
.article-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 20px;
  padding-bottom: 20px;
  border-bottom: 1px solid #ffd6e0; /* 粉色边框 */
}

.tag-item {
  padding: 4px 12px;
  background-color: rgba(255, 107, 139, 0.2); /* 浅粉色背景 */
  border-radius: 18px; /* 圆角 */
  color: #ff6b8b; /* 主粉色 */
  font-size: 12px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.tag-item:hover {
  background-color: #ff6b8b; /* 主粉色 */
  color: #ffffff; /* 白色文字 */
  transform: scale(1.03);
}

/* 文章正文 - 粉色系 */
.article-body {
  font-size: 16px;
  line-height: 1.8;
  color: #886677; /* 次要文字色 */
  margin-bottom: 30px;
}

.article-body p {
  margin-bottom: 16px;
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
  margin: 10px 0;
  border: 2px solid #ffd6e0; /* 粉色边框 */
}

.article-body pre {
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
  padding: 15px;
  border-radius: 12px; /* 圆角 */
  overflow-x: auto;
  margin: 10px 0;
  color: #886677; /* 次要文字色 */
  border: 1px solid #ffd6e0; /* 粉色边框 */
}

.article-body code {
  background-color: rgba(255, 194, 209, 0.3); /* 浅粉色背景 */
  padding: 2px 6px;
  border-radius: 4px;
  color: #ff6b8b; /* 主粉色 */
}

/* 文章底部 - 粉色系 */
.article-footer {
  display: flex;
  gap: 20px;
  padding-top: 20px;
  border-top: 1px solid #ffd6e0; /* 粉色边框 */
}

.like-btn, .back-btn {
  padding: 8px 16px;
  border-radius: 20px; /* 圆角 */
  border: none;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 14px;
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
  background-color: #ff6b8b; /* 主粉色 */
  color: #ffffff; /* 白色文字 */
  transform: scale(1.03);
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4); /* 加深阴影 */
}

/* 响应式适配 */
@media (max-width: 768px) {
  /* 移动端恢复原生鼠标，隐藏雪花鼠标 */
  .snow-mouse {
    display: none !important;
  }
  :deep(body) {
    cursor: default !important;
  }

  .article-content {
    padding: 20px;
  }

  .article-title {
    font-size: 20px;
  }

  .article-body {
    font-size: 14px;
  }

  .nav-right {
    gap: 12px;
  }

  .nav-item {
    font-size: 13px;
  }
}

@media (max-width: 576px) {
  .article-footer {
    flex-direction: column;
    gap: 10px;
  }

  .like-btn, .back-btn {
    width: 100%;
    height: 40px;
  }
}
</style>