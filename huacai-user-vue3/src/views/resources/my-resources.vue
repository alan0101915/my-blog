<template>
  <div class="resource-share-page">
    <!-- 雪花特效Canvas层（和主页保持一致） -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 雪花鼠标组件（和主页保持一致） -->
    <div ref="boneElement" class="snow-cursor"></div>

    <!-- 顶部导航栏（复用主页风格） -->
    <nav class="nav-bar">
      <div class="nav-container">
        <div class="nav-left">高宇轩的技术博客</div>
        <div class="nav-right">
          <a href="javascript:;" class="nav-item" @click="goToHome">博客首页</a>
          <a href="#" class="nav-item active">资源分享</a>
          <a href="#" class="nav-item">技术分类</a>
          <a href="#" class="nav-item">标签合集</a>
          <a href="#" class="nav-item">关于我</a>
          <a href="#" class="nav-item">留言板</a>
          <span class="theme-toggle">●</span>
        </div>
      </div>
    </nav>

    <!-- 主内容区域 -->
    <main class="resource-container">
      <!-- 页面标题 -->
      <div class="page-header">
        <h1 class="page-title">📦 开发工具资源分享</h1>
        <p class="page-desc">整理了日常开发中常用的工具、插件、脚本等资源，免费分享给大家</p>
      </div>

      <!-- 资源分类筛选 -->
      <div class="resource-filter" v-if="categoryList.length">
        <button
            class="filter-item"
            :class="{ active: activeCategoryId === 'all' }"
            @click="activeCategoryId = 'all'"
        >
          全部资源
        </button>
        <button
            class="filter-item"
            :class="{ active: activeCategoryId === item.id }"
            @click="activeCategoryId = item.id"
            v-for="item in categoryList"
            :key="item.id || item.name"
        >
          {{ item.name }}
        </button>
      </div>

      <!-- 加载中提示 -->
      <div class="loading-tip" v-if="loading">加载资源列表中...</div>

      <!-- 无资源提示 -->
      <div class="empty-tip" v-if="!loading && filteredResources.length === 0">
        暂无相关资源，敬请期待...
      </div>

      <!-- 资源列表 -->
      <div class="resource-list" v-if="!loading && filteredResources.length">
        <div class="resource-card" v-for="resource in filteredResources" :key="resource.id || resource.name">
          <!-- 资源卡片头部 -->
          <div class="resource-header">
            <h3 class="resource-title">{{ resource.name }}</h3>
            <span class="resource-tag">{{ getCategoryName(resource.categoryId) }}</span>
          </div>

          <!-- 资源信息 -->
          <div class="resource-info">
            <div class="info-item">
              <span class="info-label">📅 更新时间：</span>
              <span class="info-value">{{ formatDate(resource.updateTime) }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">📦 文件大小：</span>
              <span class="info-value">{{ formatFileSize(resource.fileSize) }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">⬇️ 下载次数：</span>
              <span class="info-value">{{ resource.downloadCount || 0 }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">🔖 版本：</span>
              <span class="info-value">{{ resource.version || '1.0.0' }}</span>
            </div>
          </div>

          <!-- 资源描述 -->
          <div class="resource-desc" v-html="resource.description"></div>

          <!-- 资源下载区 -->
          <div class="resource-actions">
            <button class="download-btn" @click="handleDownload(resource)">
              📥 立即下载
            </button>
            <button class="detail-btn" @click="handleViewDetail(resource)">
              ℹ️ 查看详情
            </button>
          </div>
        </div>
      </div>
    </main>

    <!-- 底部栏（复用主页风格） -->
    <footer class="custom-footer">
      <div class="footer-top">
        <div class="update-container">
          <i class="update-icon">📅</i>
          <span class="update-time">最后更新: 2026-01-18</span>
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
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
// 导入雪花特效（和主页保持一致）
import { SnowEffect } from '@/utils'

export default {
  name: 'MyResources', // 必须和路由中的name: MyResources一致
  setup() {
    const router = useRouter()

    // 雪花鼠标相关（复用主页逻辑）
    const boneElement = ref(null)
    let mouseX = 0, mouseY = 0, boneX = 0, boneY = 0, animationId = null
    const config = { followSpeed: 0.5, rotateAmplitude: 10 }

    // 雪花特效实例
    const snowCanvas = ref(null)
    let snowEffectInstance = null

    // 资源数据
    const resourceList = ref([])
    const categoryList = ref([])
    const loading = ref(true)
    const activeCategoryId = ref('all')

    // 模拟资源数据（无需后端也能显示）
    const mockCategoryList = [
      { id: 1, name: '前端工具' },
      { id: 2, name: '后端工具' },
      { id: 3, name: '开发插件' },
      { id: 4, name: '脚本工具' }
    ]

    const mockResourceList = [
      {
        id: 1,
        name: 'Vue3 开发模板',
        categoryId: 1,
        updateTime: '2026-01-10',
        fileSize: 2048000, // 2MB
        downloadCount: 128,
        version: '1.0.2',
        description: '包含Vue3 + Vite + Pinia的基础项目模板，内置常用工具函数和组件',
        downloadUrl: '#',
        fileSuffix: '.zip'
      },
      {
        id: 2,
        name: 'VSCode 插件合集',
        categoryId: 3,
        updateTime: '2026-01-05',
        fileSize: 1024000, // 1MB
        downloadCount: 89,
        version: '2.1.0',
        description: '前端开发必备的VSCode插件列表及配置文件，一键导入即可使用',
        downloadUrl: '#',
        fileSuffix: '.json'
      },
      {
        id: 3,
        name: 'Node.js 工具库',
        categoryId: 2,
        updateTime: '2026-01-15',
        fileSize: 3072000, // 3MB
        downloadCount: 56,
        version: '1.5.0',
        description: '包含常用的Node.js工具函数，如文件操作、数据校验、接口请求等',
        downloadUrl: '#',
        fileSuffix: '.zip'
      },
      {
        id: 4,
        name: 'Python 自动化脚本',
        categoryId: 4,
        updateTime: '2026-01-12',
        fileSize: 512000, // 500KB
        downloadCount: 42,
        version: '1.3.0',
        description: '包含文件处理、数据爬取、自动化测试等常用Python脚本',
        downloadUrl: '#',
        fileSuffix: '.zip'
      },
      {
        id: 4,
        name: 'Python 自动化脚本',
        categoryId: 4,
        updateTime: '2026-01-12',
        fileSize: 512000, // 500KB
        downloadCount: 42,
        version: '1.3.0',
        description: '包含文件处理、数据爬取、自动化测试等常用Python脚本',
        downloadUrl: '#',
        fileSuffix: '.zip'
      },
      {
        id: 4,
        name: 'Python 自动化脚本',
        categoryId: 4,
        updateTime: '2026-01-12',
        fileSize: 512000, // 500KB
        downloadCount: 42,
        version: '1.3.0',
        description: '包含文件处理、数据爬取、自动化测试等常用Python脚本',
        downloadUrl: '#',
        fileSuffix: '.zip'
      }
    ]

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

    // 格式化文件大小
    const formatFileSize = (bytes) => {
      if (!bytes || bytes === 0 || isNaN(bytes)) return '0 B'
      const k = 1024
      const sizes = ['B', 'KB', 'MB', 'GB']
      const i = Math.floor(Math.log(bytes) / Math.log(k))
      return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
    }

    // 获取分类名称
    const getCategoryName = (categoryId) => {
      if (!categoryId) return '未分类'
      const target = categoryList.value.find(item => item.id === categoryId)
      return target ? target.name : '未分类'
    }

    // 筛选资源
    const filteredResources = computed(() => {
      if (activeCategoryId.value === 'all' || !activeCategoryId.value) {
        return resourceList.value
      }
      return resourceList.value.filter(item => item.categoryId === activeCategoryId.value)
    })

    // 获取资源数据（使用模拟数据，无需后端）
    const fetchResourceData = async () => {
      try {
        loading.value = true
        // 模拟接口请求延迟
        await new Promise(resolve => setTimeout(resolve, 500))
        categoryList.value = mockCategoryList
        resourceList.value = mockResourceList
      } catch (error) {
        console.error('获取资源列表异常：', error)
        alert('获取资源失败，请稍后重试')
      } finally {
        loading.value = false
      }
    }

    // 下载资源
    const handleDownload = (resource) => {
      if (!resource || !resource.downloadUrl || resource.downloadUrl === '#') {
        alert('该资源暂无下载链接，敬请期待！')
        return
      }
      resource.downloadCount = (resource.downloadCount || 0) + 1
      alert(`开始下载：${resource.name}`)
    }

    // 查看详情（暂未开发）
    const handleViewDetail = (resource) => {
      if (!resource) return
      alert(`【${resource.name}】详情页暂未开发，敬请期待！`)
    }

    // 返回首页
    const goToHome = () => {
      router.push({ name: 'HomePage' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转首页失败:', err)
        }
      })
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

    // 挂载生命周期
    onMounted(async () => {
      // 获取资源数据
      await fetchResourceData()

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

      // 监听鼠标移动
      window.addEventListener('mousemove', handleMouseMove, { passive: true })
    })

    // 卸载生命周期
    onUnmounted(() => {
      // 销毁雪花特效
      if (snowEffectInstance && typeof snowEffectInstance.destroy === 'function') {
        snowEffectInstance.destroy()
        snowEffectInstance = null
      }

      // 清除动画
      if (animationId) cancelAnimationFrame(animationId)
      window.removeEventListener('mousemove', handleMouseMove)
    })

    return {
      snowCanvas,
      boneElement,
      resourceList,
      categoryList,
      loading,
      activeCategoryId,
      filteredResources,
      formatDate,
      formatFileSize,
      getCategoryName,
      handleDownload,
      handleViewDetail,
      goToHome
    }
  }
}
</script>

<style scoped>
/* 全局样式重置（和主页保持一致） */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
  cursor: none !important; /* 全局雪花鼠标 */
}

/* 页面容器（粉色可爱风） */
.resource-share-page {
  width: 100vw;
  min-height: 100vh;
  background-color: #fff8f9; /* 浅粉色背景 */
  color: #886677; /* 文字主色 */
  position: relative;
  overflow-x: hidden;
}

/* 雪花鼠标样式（适配粉色系） */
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
  background: linear-gradient(135deg, #ff6b8b 0%, #ff87a2 50%, #ff6b8b 100%); /* 粉色渐变 */
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  filter: drop-shadow(0 0 6px rgba(255, 107, 139, 0.9)) drop-shadow(0 0 12px rgba(255, 107, 139, 0.7)); /* 粉色阴影 */
  transition: none !important;
}
.snow-cursor::after {
  content: "❄️";
  display: block;
  width: 100%;
  height: 100%;
}

/* 雪花Canvas样式（和主页一致） */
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

/* 资源页面容器 */
.resource-container {
  max-width: 1200px;
  min-height: calc(100vh - 70px);
  margin: 0 auto;
  padding: 80px 20px 60px;
  position: relative;
  z-index: 1;
}

/* 页面标题（粉色可爱风） */
.page-header {
  text-align: center;
  margin-bottom: 40px;
  padding-bottom: 20px;
  border-bottom: 2px solid #ff6b8b; /* 粉色下划线 */
}
.page-title {
  font-size: 32px;
  color: #ff6b8b; /* 主粉色 */
  margin-bottom: 10px;
  margin-top: 0;
}
.page-desc {
  font-size: 16px;
  color: #886677; /* 次要文字色 */
  margin: 0;
}

/* 分类筛选（粉色可爱风） */
.resource-filter {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 30px;
  padding: 15px;
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  border: 2px solid #ffd6e0; /* 粉色边框 */
  box-shadow: 0 8px 20px rgba(255, 107, 139, 0.1); /* 粉色阴影 */
}
.filter-item {
  padding: 8px 18px;
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
  border: none;
  border-radius: 20px; /* 圆角 */
  color: #886677; /* 次要文字色 */
  font-size: 14px;
  cursor: none !important;
  transition: all 0.3s ease;
}
.filter-item:hover {
  background-color: rgba(255, 107, 139, 0.2); /* 深粉色背景 */
  color: #ff6b8b; /* 主粉色 */
  transform: scale(1.03);
}
.filter-item.active {
  background-color: #ff6b8b; /* 主粉色 */
  color: #ffffff; /* 白色文字 */
  box-shadow: 0 4px 10px rgba(255, 107, 139, 0.2); /* 粉色阴影 */
}

/* 加载/空提示（粉色可爱风） */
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

/* 资源列表 */
.resource-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 25px;
}

/* 资源卡片（粉色可爱风） */
.resource-card {
  background-color: #ffffff; /* 白色背景 */
  border-radius: 24px; /* 圆角 */
  padding: 25px;
  box-shadow: 0 8px 24px rgba(255, 107, 139, 0.12); /* 粉色阴影 */
  transition: all 0.3s ease;
  border: 2px solid #ffd6e0; /* 粉色边框 */
  position: relative;
  overflow: hidden;
}
.resource-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3); /* 加深粉色阴影 */
}
.resource-card::after {
  content: "";
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(45deg, rgba(255, 107, 139, 0.1), rgba(255, 194, 209, 0)); /* 粉色渐变 */
  opacity: 0;
  transition: opacity 0.3s ease;
  pointer-events: none;
  z-index: 1;
}
.resource-card:hover::after {
  opacity: 1;
}

/* 资源卡片头部（粉色可爱风） */
.resource-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 15px;
  padding-bottom: 15px;
  border-bottom: 2px solid #ff6b8b; /* 粉色下划线 */
  position: relative;
  z-index: 2;
}
.resource-title {
  font-size: 18px;
  color: #ff6b8b; /* 主粉色 */
  margin: 0;
  line-height: 1.4;
}
.resource-tag {
  padding: 4px 10px;
  background-color: rgba(255, 107, 139, 0.2); /* 浅粉色背景 */
  border-radius: 15px; /* 圆角 */
  color: #ff6b8b; /* 主粉色 */
  font-size: 12px;
  transition: all 0.3s ease;
}
.resource-tag:hover {
  background-color: #ff6b8b; /* 主粉色 */
  color: #ffffff; /* 白色文字 */
}

/* 资源信息（粉色可爱风） */
.resource-info {
  margin-bottom: 15px;
  position: relative;
  z-index: 2;
}
.info-item {
  display: flex;
  margin-bottom: 8px;
  font-size: 14px;
}
.info-label {
  color: #886677; /* 次要文字色 */
  min-width: 90px;
}
.info-value {
  color: #886677; /* 次要文字色 */
  font-weight: 500;
}

/* 资源描述（粉色可爱风） */
.resource-desc {
  font-size: 14px;
  line-height: 1.6;
  color: #886677; /* 次要文字色 */
  margin-bottom: 20px;
  max-height: 120px;
  overflow-y: auto;
  padding-right: 5px;
  position: relative;
  z-index: 2;
  /* 透明滚动条 - Firefox */
  scrollbar-width: thin;
  scrollbar-color: rgba(255, 107, 139, 0.3) transparent;
}
/* 透明滚动条 - Chrome/Safari */
.resource-desc::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}
.resource-desc::-webkit-scrollbar-track {
  background: transparent;
}
.resource-desc::-webkit-scrollbar-thumb {
  background-color: rgba(255, 107, 139, 0.3); /* 粉色滚动条 */
  border-radius: 3px;
}

/* 资源操作区（粉色可爱风） */
.resource-actions {
  display: flex;
  gap: 12px;
  position: relative;
  z-index: 2;
}
.download-btn, .detail-btn {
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
.download-btn {
  background-color: #ff87a2; /* 浅粉色 */
  color: #ffffff; /* 白色文字 */
}
.download-btn:hover {
  background-color: #ff6b8b; /* 主粉色 */
  color: #ffffff; /* 白色文字 */
  transform: scale(1.03);
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.4); /* 加深阴影 */
}
.detail-btn {
  background-color: rgba(255, 194, 209, 0.2); /* 浅粉色背景 */
  color: #886677; /* 次要文字色 */
}
.detail-btn:hover {
  background-color: rgba(255, 107, 139, 0.2); /* 深粉色背景 */
  color: #ff6b8b; /* 主粉色 */
  transform: scale(1.03);
  box-shadow: 0 5px 15px rgba(255, 107, 139, 0.2); /* 加深阴影 */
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

/* 响应式适配 */
@media (max-width: 768px) {
  .resource-list {
    grid-template-columns: 1fr;
  }
  .page-title {
    font-size: 24px;
  }
  .nav-right {
    gap: 12px;
  }
  .nav-item {
    font-size: 13px;
  }
  .resource-card {
    padding: 20px;
  }
  .resource-actions {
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
  /* 移动端恢复原生鼠标，隐藏雪花鼠标 */
  .snow-cursor {
    display: none !important;
  }
  * {
    cursor: default !important;
  }
}
</style>