<template>
  <div class="login-container">
    <!-- 背景漂浮元素（新增动效） -->
    <div class="float-element float-paw">🐾</div>
    <div class="float-element float-cloud">☁️</div>
    <div class="float-element float-star">✨</div>
    <div class="float-element float-heart">❤️</div>
    <div class="float-element float-cat">🐱</div>
    <div class="float-element float-moon">🌙</div>

    <!-- 登录盒子 - 添加入场动画类 enter-animation -->
    <div class="login-box enter-animation">
      <!-- 左侧Banner（修复遮挡+新增装饰） -->
      <div class="login-banner">
        <div class="banner-decoration decoration-1">✿</div>
        <div class="banner-decoration decoration-2">✧</div>

        <div class="banner-avatar">
          <div class="avatar-inner">🐱</div>
        </div>
        <h2 class="banner-title">欢迎登录高宇轩的个人网站</h2>
        <p class="banner-subtitle">一起开启编程小冒险吧～</p>

        <!-- Banner小贴士 -->
        <div class="banner-tips">
          <p>💡 测试账号：admin</p>
          <p>💡 测试密码：admin123</p>
        </div>
      </div>

      <!-- 右侧登录表单（保留原有逻辑+新增动效） -->
      <div class="login-form">
        <div class="form-header">
          <h3 class="title">登录一下吧～</h3>
          <p class="subtitle">输入你的账号密码哦✨</p>
        </div>

        <el-form ref="loginRef" :model="loginForm" :rules="loginRules" class="form-content">
          <!-- 用户名输入框 -->
          <el-form-item prop="username" class="form-item">
            <el-input
                v-model="loginForm.username"
                type="text"
                size="large"
                auto-complete="off"
                placeholder="请输入用户名"
                class="cute-input"
                @focus="inputFocus('username')"
                @blur="inputBlur('username')"
            >
              <template #prefix>
                <span class="input-icon">👤</span>
              </template>
              <!-- 清空按钮 -->
              <template #suffix v-if="loginForm.username">
                <span class="clear-icon" @click="loginForm.username = ''">🗑️</span>
              </template>
            </el-input>
          </el-form-item>

          <!-- 密码输入框（新增密码可见切换） -->
          <el-form-item prop="password" class="form-item">
            <el-input
                v-model="loginForm.password"
                :type="showPassword ? 'text' : 'password'"
                size="large"
                auto-complete="off"
                placeholder="请输入密码"
                @keyup.enter="handleLogin"
                class="cute-input"
                @focus="inputFocus('password')"
                @blur="inputBlur('password')"
            >
              <template #prefix>
                <span class="input-icon">🔒</span>
              </template>
              <!-- 密码可见切换 -->
              <template #suffix>
                <span class="password-icon" @click="showPassword = !showPassword">
                  {{ showPassword ? '🙈' : '👁️' }}
                </span>
              </template>
            </el-input>
          </el-form-item>

          <!-- 验证码区域（完全保留原有逻辑） -->
          <el-form-item prop="code" v-if="captchaEnabled" class="form-item">
            <el-row :gutter="10" class="code-row">
              <el-col :span="14">
                <el-input
                    v-model="loginForm.code"
                    size="large"
                    auto-complete="off"
                    placeholder="请输入验证码"
                    @keyup.enter="handleLogin"
                    class="cute-input"
                    @focus="inputFocus('code')"
                    @blur="inputBlur('code')"
                >
                  <template #prefix>
                    <span class="input-icon">🧩</span>
                  </template>
                </el-input>
              </el-col>
              <el-col :span="10">
                <div class="login-code" @click="getCode">
                  <img :src="codeUrl" class="login-code-img" alt="验证码" v-if="codeUrl"/>
                  <div class="code-loading" v-else>加载中...✨</div>
                </div>
              </el-col>
            </el-row>
          </el-form-item>

          <!-- 记住我 + 新增忘记密码 -->
          <el-form-item class="form-item remember-item">
            <el-row :gutter="10">
              <el-col :span="12">
                <el-checkbox v-model="loginForm.rememberMe" class="cute-checkbox">
                  记住我～😜
                </el-checkbox>
              </el-col>
              <el-col :span="12" class="forgot-password">
                <router-link class="forgot-link" :to="'/forgot-password'">
                  忘记密码？🥺
                </router-link>
              </el-col>
            </el-row>
          </el-form-item>

          <!-- 登录按钮 -->
          <el-form-item class="form-item">
            <el-button
                :loading="loading"
                size="large"
                type="primary"
                style="width:100%;"
                @click.prevent="handleLogin"
                class="cute-btn"
            >
              <span v-if="!loading">登录～🚀</span>
              <span v-else>登录中...</span>
            </el-button>
          </el-form-item>

          <!-- 新增其他登录方式 -->
          <div class="other-login">
            <p class="other-title">其他登录方式👇</p>
            <div class="login-icons">
              <span class="icon-item" title="微信登录">📱</span>
              <span class="icon-item" title="GitHub登录">🐙</span>
              <span class="icon-item" title="QQ登录">🐧</span>
            </div>
          </div>

          <!-- 注册链接 -->
          <div class="register-link">
            还没有账户？
            <router-link class="link-type" :to="'/register'">立即注册✨</router-link>
          </div>

          <!-- 新增登录小贴士 -->
          <div class="login-tips">
            <p>💡 登录后可查看更多个性化内容哦～</p>
            <p>🔒 我们会保护你的账号安全，请放心登录</p>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, watch, getCurrentInstance, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getCodeImg } from "@/api/login" // 保留你原有接口
import Cookies from "js-cookie"
import { encrypt, decrypt } from "@/utils/jsencrypt" // 保留你原有加密工具
import useUserStore from '@/store/modules/user' // 保留你原有Store

// 环境变量标题
const title = import.meta.env.VITE_APP_TITLE
// 用户仓库
const userStore = useUserStore()
// 路由相关
const route = useRoute()
const router = useRouter()
const { proxy } = getCurrentInstance() // 保留你原有proxy

// 登录表单（完全保留原有结构）
const loginForm = ref({
  username: "admin",
  password: "admin123",
  rememberMe: false,
  code: "",
  uuid: ""
})

// 新增：密码可见切换（不影响原有逻辑）
const showPassword = ref(false)

// 输入框聚焦状态（新增动效用，不影响原有逻辑）
const inputState = reactive({
  username: false,
  password: false,
  code: false
})

// 表单校验规则（保留你原有规则）
const loginRules = {
  username: [{ required: true, trigger: "blur", message: "请输入您的账号哦～" }],
  password: [{ required: true, trigger: "blur", message: "请输入您的密码哦～" }],
  code: [{ required: true, trigger: "change", message: "请输入验证码哦～" }]
}

// 验证码相关（完全保留原有逻辑）
const codeUrl = ref("")
const loading = ref(false)
const captchaEnabled = ref(false)
// 注册开关
const register = ref(true)
const redirect = ref(undefined)

// 新增：输入框聚焦/失焦事件（仅动效用）
const inputFocus = (key) => {
  inputState[key] = true
}
const inputBlur = (key) => {
  inputState[key] = false
}

// 监听路由参数（保留你原有逻辑）
watch(route, (newRoute) => {
  redirect.value = newRoute.query && newRoute.query.redirect
}, { immediate: true })

// 登录处理（完全保留你原有逻辑）
function handleLogin() {
  proxy.$refs.loginRef.validate(valid => {
    if (valid) {
      loading.value = true
      // 记住密码逻辑（保留原有）
      if (loginForm.value.rememberMe) {
        Cookies.set("username", loginForm.value.username, { expires: 30 })
        Cookies.set("password", encrypt(loginForm.value.password), { expires: 30 })
        Cookies.set("rememberMe", loginForm.value.rememberMe, { expires: 30 })
      } else {
        Cookies.remove("username")
        Cookies.remove("password")
        Cookies.remove("rememberMe")
      }
      // 调用登录接口（保留原有）
      userStore.login(loginForm.value).then(() => {
        const query = route.query
        const otherQueryParams = Object.keys(query).reduce((acc, cur) => {
          if (cur !== "redirect") {
            acc[cur] = query[cur]
          }
          return acc
        }, {})
        router.push({ path: redirect.value || "/", query: otherQueryParams })
      }).catch(() => {
        loading.value = false
        // 重新获取验证码
        if (captchaEnabled.value) {
          getCode()
        }
      })
    }
  })
}

// 获取验证码（完全保留你原有逻辑）
function getCode() {
  getCodeImg().then(res => {
    captchaEnabled.value = res.captchaEnabled === undefined ? true : res.captchaEnabled
    if (captchaEnabled.value) {
      codeUrl.value = "data:image/gif;base64," + res.img
      loginForm.value.uuid = res.uuid
    }
  })
}

// 从Cookie获取记住的密码（保留你原有逻辑）
function getCookie() {
  const username = Cookies.get("username")
  const password = Cookies.get("password")
  const rememberMe = Cookies.get("rememberMe")
  loginForm.value = {
    username: username === undefined ? loginForm.value.username : username,
    password: password === undefined ? loginForm.value.password : decrypt(password),
    rememberMe: rememberMe === undefined ? false : Boolean(rememberMe)
  }
}

// 初始化（保留你原有逻辑）
onMounted(() => {
  getCode()
  getCookie()
})
</script>

<style lang='scss' scoped>
// 可爱风格配色（匹配设计图）
$cute-pink: #ff87a2;     // 主粉色（匹配设计图）
$cute-pink-light: #ffc2d1; // 浅粉色
$cute-pink-deep: #ff6b8b;  // 深粉色
$cute-white: #ffffff;    // 白色
$cute-border: #ffd6e0;   // 边框色
$text-primary: #ff6b8b;  // 文字主色
$text-secondary: #886677;// 次要文字色
$text-light: #f8f0f3;    // 浅色文字

.login-container {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100vh;
  min-height: 600px;
  background: #fff8f9;
  position: relative;
  overflow: hidden;

  // 背景漂浮元素（新增动效）
  .float-element {
    position: absolute;
    font-size: 28px;
    opacity: 0.7;
    animation: float 10s ease-in-out infinite;
    z-index: 0;
    filter: drop-shadow(0 2px 4px rgba(255, 107, 139, 0.2));
  }
  .float-paw {
    top: 15%;
    right: 10%;
    animation-delay: 0s;
  }
  .float-cloud {
    bottom: 20%;
    left: 8%;
    animation-delay: 2s;
  }
  .float-star {
    top: 30%;
    left: 15%;
    animation-delay: 1s;
  }
  .float-heart {
    top: 60%;
    right: 15%;
    animation-delay: 4s;
    color: $cute-pink-deep;
  }
  .float-cat {
    bottom: 10%;
    right: 20%;
    animation-delay: 3s;
  }
  .float-moon {
    top: 10%;
    left: 20%;
    animation-delay: 5s;
  }

  // 入场动画核心样式
  .enter-animation {
    animation: enterSlide 0.8s cubic-bezier(0.25, 1, 0.5, 1) forwards;
    opacity: 0;
    transform: translateY(50px); // 初始位置在下方50px
  }

  // 登录盒子（修复遮挡：调整布局）
  .login-box {
    display: flex;
    width: 850px;
    height: 690px;
    background: $cute-white;
    border-radius: 24px;
    box-shadow: 0 15px 40px rgba(255, 107, 139, 0.15);
    overflow: hidden;
    position: relative;
    z-index: 1;
    border: 2px solid $cute-border;
    transition: all 0.5s ease;

    &:hover {
      box-shadow: 0 20px 50px rgba(255, 107, 139, 0.2);
    }

    // 左侧Banner（修复遮挡+新增装饰）
    .login-banner {
      flex: 0 0 35%; // 固定宽度，避免挤压表单
      background: linear-gradient(180deg, $cute-pink, $cute-pink-light);
      color: $cute-white;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      padding: 30px 20px;
      text-align: center;
      position: relative;

      // 新增Banner装饰元素
      .banner-decoration {
        position: absolute;
        font-size: 24px;
        opacity: 0.8;
        animation: rotate 15s linear infinite;
      }
      .decoration-1 {
        top: 20px;
        left: 20px;
        animation-delay: 0s;
      }
      .decoration-2 {
        bottom: 20px;
        right: 20px;
        animation-delay: 5s;
      }

      .banner-avatar {
        width: 90px;
        height: 90px;
        margin-bottom: 25px;
        background: $cute-white;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        box-shadow: 0 6px 15px rgba(0, 0, 0, 0.1);
        border: 4px solid rgba(255, 255, 255, 0.9);
        transition: all 0.3s ease;

        &:hover {
          transform: scale(1.05) rotate(5deg);
        }

        .avatar-inner {
          font-size: 40px;
        }
      }

      .banner-title {
        font-size: 24px;
        font-weight: 600;
        margin-bottom: 12px;
        text-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
      }

      .banner-subtitle {
        font-size: 15px;
        opacity: 0.9;
        margin-bottom: 30px;
      }

      // 新增Banner小贴士
      .banner-tips {
        background: rgba(255, 255, 255, 0.2);
        padding: 15px;
        border-radius: 12px;
        font-size: 13px;
        line-height: 1.6;
        backdrop-filter: blur(5px);
        border: 1px solid rgba(255, 255, 255, 0.3);
      }
    }

    // 右侧表单（修复遮挡+新增动效）
    .login-form {
      flex: 1;
      padding: 30px 45px; // 缩小内边距
      display: flex;
      flex-direction: column;
      justify-content: center;

      .form-header {
        text-align: center;
        margin-bottom: 25px;

        .title {
          font-size: 26px;
          font-weight: 600;
          color: $text-primary;
          margin-bottom: 8px;
        }

        .subtitle {
          font-size: 14px;
          color: $text-secondary;
        }
      }

      .form-content {
        .form-item {
          margin-bottom: 20px; // 缩小项间距
        }

        // 输入框（新增聚焦动效）
        .cute-input {
          :deep(.el-input__inner) {
            height: 48px;
            line-height: 48px;
            padding-left: 45px;
            border-radius: 14px;
            border: 2px solid $cute-border;
            font-size: 14px;
            transition: all 0.4s cubic-bezier(0.25, 0.8, 0.25, 1);

            // 聚焦动效
            &:focus,
            &.is-focus {
              border-color: $text-primary;
              box-shadow: 0 0 12px rgba(255, 107, 139, 0.2);
              transform: translateY(-2px);
              background-color: $text-light;
            }
          }

          .input-icon {
            height: 48px;
            width: 22px;
            margin-left: 15px;
            font-size: 18px;
            color: $text-primary;
          }

          // 新增清空/密码切换图标
          .clear-icon, .password-icon {
            cursor: pointer;
            font-size: 16px;
            color: $text-secondary;
            transition: all 0.3s ease;
            margin-right: 10px;

            &:hover {
              color: $text-primary;
              transform: scale(1.1);
            }
          }
        }

        // 验证码行（修复遮挡）
        .code-row {
          align-items: center;
        }

        // 验证码区域（点击动效）
        .login-code {
          width: 100%;
          height: 48px;
          display: flex;
          align-items: center;
          justify-content: center;
          background: #f9f0f3;
          border-radius: 14px;
          cursor: pointer;
          transition: all 0.4s cubic-bezier(0.25, 0.8, 0.25, 1);
          border: 2px solid $cute-border;
          position: relative;

          &:hover {
            border-color: $text-primary;
            transform: scale(1.03);
            box-shadow: 0 4px 8px rgba(255, 107, 139, 0.1);
          }

          .login-code-img {
            max-width: 100%;
            max-height: 100%;
            border-radius: 10px;
          }

          // 新增验证码加载状态
          .code-loading {
            font-size: 14px;
            color: $text-primary;
            animation: pulse 1.5s infinite;
          }
        }

        // 记住我 + 忘记密码（修复遮挡）
        .remember-item {
          margin-bottom: 15px;

          .forgot-password {
            text-align: right;

            .forgot-link {
              color: $text-primary;
              font-size: 13px;
              text-decoration: none;
              transition: all 0.3s ease;

              &:hover {
                color: $cute-pink;
                transform: scale(1.05);
                text-decoration: underline;
              }
            }
          }
        }

        // 复选框
        .cute-checkbox {
          color: $text-secondary;
          font-size: 13px;

          :deep(.el-checkbox__inner) {
            border-radius: 6px;
            border-color: $cute-border;
            transition: all 0.3s ease;
          }

          :deep(.el-checkbox__input.is-checked .el-checkbox__inner) {
            background-color: $text-primary;
            border-color: $text-primary;
          }
        }
      }

      // 登录按钮（新增hover+点击动效）
      .cute-btn {
        height: 48px;
        border-radius: 14px;
        font-size: 16px;
        font-weight: 500;
        background-color: $cute-pink;
        border-color: $cute-pink;
        transition: all 0.4s cubic-bezier(0.25, 0.8, 0.25, 1);
        position: relative;
        overflow: hidden;

        &::after {
          content: '';
          position: absolute;
          top: 0;
          left: -100%;
          width: 100%;
          height: 100%;
          background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.2), transparent);
          animation: shine 2s infinite;
        }

        &:hover {
          background-color: $cute-pink-deep;
          border-color: $cute-pink-deep;
          transform: translateY(-3px);
          box-shadow: 0 8px 16px rgba(255, 107, 139, 0.25);
        }

        &:active {
          transform: translateY(-1px);
          box-shadow: 0 4px 8px rgba(255, 107, 139, 0.2);
        }
      }

      // 新增其他登录方式
      .other-login {
        margin: 20px 0;
        text-align: center;

        .other-title {
          font-size: 13px;
          color: $text-secondary;
          margin-bottom: 10px;
        }

        .login-icons {
          display: flex;
          justify-content: center;
          gap: 20px;

          .icon-item {
            font-size: 24px;
            cursor: pointer;
            transition: all 0.3s ease;
            padding: 8px;
            border-radius: 50%;
            background: $text-light;

            &:hover {
              transform: scale(1.2) rotate(10deg);
              color: $cute-pink-deep;
              box-shadow: 0 4px 8px rgba(255, 107, 139, 0.2);
            }
          }
        }
      }

      // 注册链接（修复遮挡+hover动效）
      .register-link {
        text-align: center;
        margin-top: 10px;
        color: $text-secondary;
        font-size: 14px;

        .link-type {
          color: $text-primary;
          text-decoration: none;
          margin-left: 5px;
          transition: all 0.3s ease;

          &:hover {
            color: $cute-pink;
            transform: scale(1.05);
            text-decoration: underline;
          }
        }
      }

      // 新增登录小贴士
      .login-tips {
        margin-top: 15px;
        padding: 12px;
        background: $text-light;
        border-radius: 12px;
        border: 1px solid $cute-border;

        p {
          font-size: 12px;
          color: $text-secondary;
          line-height: 1.5;
          margin: 0;
        }
      }
    }
  }

  // 响应式适配
  @media (max-width: 850px) {
    .login-box {
      width: 90%;
      max-width: 500px;
      height: auto;
      flex-direction: column;
      padding: 20px 0;

      .login-banner {
        flex: 1;
        padding: 20px;
        margin-bottom: 20px;
        border-radius: 20px 20px 0 0;
      }

      .login-form {
        padding: 20px 30px;
      }
    }
  }
}

// 入场滑入动画
@keyframes enterSlide {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

// 旋转动画
@keyframes rotate {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}

// 闪烁动画
@keyframes pulse {
  0% {
    opacity: 0.6;
  }
  50% {
    opacity: 1;
  }
  100% {
    opacity: 0.6;
  }
}

// 按钮高光动画
@keyframes shine {
  100% {
    left: 100%;
  }
}

// 漂浮动画
@keyframes float {
  0% {
    transform: translateY(0) rotate(0deg);
  }
  50% {
    transform: translateY(-20px) rotate(5deg);
  }
  100% {
    transform: translateY(0) rotate(0deg);
  }
}
</style>