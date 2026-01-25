<template>
  <div class="register-container">
    <!-- 背景漂浮元素 -->
    <div class="float-element float-paw">🐾</div>
    <div class="float-element float-cloud">☁️</div>
    <div class="float-element float-star">✨</div>
    <div class="float-element float-heart">❤️</div>
    <div class="float-element float-cat">🐱</div>
    <div class="float-element float-moon">🌙</div>

    <!-- 注册盒子（添加入场动画类） -->
    <div class="register-box enter-animation">
      <!-- 左侧Banner -->
      <div class="register-banner">
        <div class="banner-decoration decoration-1">✿</div>
        <div class="banner-decoration decoration-2">✧</div>

        <div class="banner-content">
          <div class="banner-avatar">
            <div class="avatar-inner">🐱</div>
          </div>
          <h2 class="banner-title">欢迎加入{{ title }}</h2>
          <p class="banner-subtitle">创建你的专属账号～✨</p>

          <div class="banner-tips">
            <p>💡 用户名长度：2-20个字符</p>
            <p>💡 密码长度：5-20个字符</p>
            <p>💡 密码不能包含非法字符哦～</p>
          </div>
        </div>
      </div>

      <!-- 右侧注册表单 -->
      <div class="register-form">
        <div class="form-header">
          <h3 class="title">创建账号～🥳</h3>
          <p class="subtitle">填写信息就能加入我们啦～</p>
        </div>

        <el-form ref="registerRef" :model="registerForm" :rules="registerRules" class="form-content">
          <el-form-item prop="username" class="form-item">
            <el-input
                v-model="registerForm.username"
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
              <template #suffix v-if="registerForm.username">
                <span class="clear-icon" @click="registerForm.username = ''">🗑️</span>
              </template>
            </el-input>
          </el-form-item>

          <el-form-item prop="password" class="form-item">
            <el-input
                v-model="registerForm.password"
                :type="showPassword ? 'text' : 'password'"
                size="large"
                auto-complete="off"
                placeholder="请输入密码"
                @keyup.enter="handleRegister"
                class="cute-input"
                @focus="inputFocus('password')"
                @blur="inputBlur('password')"
            >
              <template #prefix>
                <span class="input-icon">🔒</span>
              </template>
              <template #suffix>
                <span class="password-icon" @click="showPassword = !showPassword">
                  {{ showPassword ? '🙈' : '👁️' }}
                </span>
              </template>
            </el-input>
          </el-form-item>

          <el-form-item prop="confirmPassword" class="form-item">
            <el-input
                v-model="registerForm.confirmPassword"
                :type="showConfirmPassword ? 'text' : 'password'"
                size="large"
                auto-complete="off"
                placeholder="请确认密码"
                @keyup.enter="handleRegister"
                class="cute-input"
                @focus="inputFocus('confirmPassword')"
                @blur="inputBlur('confirmPassword')"
            >
              <template #prefix>
                <span class="input-icon">🔒</span>
              </template>
              <template #suffix>
                <span class="password-icon" @click="showConfirmPassword = !showConfirmPassword">
                  {{ showConfirmPassword ? '🙈' : '👁️' }}
                </span>
              </template>
            </el-input>
          </el-form-item>

          <el-form-item prop="code" v-if="captchaEnabled" class="form-item">
            <el-row :gutter="10" class="code-row">
              <el-col :span="14">
                <el-input
                    size="large"
                    v-model="registerForm.code"
                    auto-complete="off"
                    placeholder="请输入验证码"
                    @keyup.enter="handleRegister"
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
                <div class="register-code" @click="getCode">
                  <img :src="codeUrl" class="register-code-img" alt="验证码" v-if="codeUrl"/>
                  <div class="code-loading" v-else>加载中...✨</div>
                </div>
              </el-col>
            </el-row>
          </el-form-item>

          <el-form-item class="form-item">
            <el-button
                :loading="loading"
                size="large"
                type="primary"
                style="width:100%;"
                @click.prevent="handleRegister"
                class="cute-btn"
            >
              <span v-if="!loading">注册～🚀</span>
              <span v-else>注册中...</span>
            </el-button>
          </el-form-item>

          <div class="login-link">
            已有账户？
            <router-link class="link-type" :to="'/login'">立即登录✨</router-link>
          </div>

          <div class="register-tips">
            <p>💡 注册成功后即可体验全部功能哦～</p>
            <p>🔒 我们会保护你的账号安全，请放心注册</p>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, getCurrentInstance, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessageBox } from "element-plus"
import { getCodeImg, register } from "@/api/login"

const title = import.meta.env.VITE_APP_TITLE
const router = useRouter()
const { proxy } = getCurrentInstance()

const registerForm = ref({
  username: "",
  password: "",
  confirmPassword: "",
  code: "",
  uuid: ""
})

const showPassword = ref(false)
const showConfirmPassword = ref(false)
const inputState = reactive({
  username: false,
  password: false,
  confirmPassword: false,
  code: false
})

const equalToPassword = (rule, value, callback) => {
  if (registerForm.value.password !== value) {
    callback(new Error("两次输入的密码不一致哦～🥺"))
  } else {
    callback()
  }
}

const registerRules = {
  username: [
    { required: true, trigger: "blur", message: "请输入您的用户名哦～" },
    { min: 2, max: 20, message: "用户名长度要在 2-20 个字符之间哦～", trigger: "blur" }
  ],
  password: [
    { required: true, trigger: "blur", message: "请输入您的密码哦～" },
    { min: 5, max: 20, message: "密码长度要在 5-20 个字符之间哦～", trigger: "blur" },
    { pattern: /^[^<>"'|\\]+$/, message: "密码不能包含 < > \" ' \\ | 这些字符哦～", trigger: "blur" }
  ],
  confirmPassword: [
    { required: true, trigger: "blur", message: "请再次输入您的密码哦～" },
    { required: true, validator: equalToPassword, trigger: "blur" }
  ],
  code: [{ required: true, trigger: "change", message: "请输入验证码哦～" }]
}

const codeUrl = ref("")
const loading = ref(false)
const captchaEnabled = ref(true)

const inputFocus = (key) => {
  inputState[key] = true
}
const inputBlur = (key) => {
  inputState[key] = false
}

function handleRegister() {
  proxy.$refs.registerRef.validate(valid => {
    if (valid) {
      loading.value = true
      register(registerForm.value).then(res => {
        const username = registerForm.value.username
        ElMessageBox.alert(`<font color='#ff6b8b'>恭喜你，${username} 注册成功啦～🎉</font>`, "注册成功", {
          dangerouslyUseHTMLString: true,
          type: "success",
        }).then(() => {
          router.push("/login")
        }).catch(() => {})
      }).catch(() => {
        loading.value = false
        if (captchaEnabled) {
          getCode()
        }
      })
    }
  })
}

function getCode() {
  getCodeImg().then(res => {
    captchaEnabled.value = res.captchaEnabled === undefined ? true : res.captchaEnabled
    if (captchaEnabled.value) {
      codeUrl.value = "data:image/gif;base64," + res.img
      registerForm.value.uuid = res.uuid
    }
  })
}

onMounted(() => {
  getCode()
})
</script>

<style lang='scss' scoped>
$cute-pink: #ff87a2;
$cute-pink-light: #ffc2d1;
$cute-pink-deep: #ff6b8b;
$cute-white: #ffffff;
$cute-border: #ffd6e0;
$text-primary: #ff6b8b;
$text-secondary: #886677;
$text-light: #f8f0f3;

.register-container {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100vh;
  min-height: 600px;
  background: #fff8f9;
  position: relative;
  overflow: hidden;
}

// 背景漂浮元素
.float-element {
  position: absolute;
  font-size: 28px;
  opacity: 0.7;
  animation: float 10s ease-in-out infinite;
  z-index: 0;
  filter: drop-shadow(0 2px 4px rgba(255, 107, 139, 0.2));
}
.float-paw { top: 15%; right: 10%; animation-delay: 0s; }
.float-cloud { bottom: 20%; left: 8%; animation-delay: 2s; }
.float-star { top: 30%; left: 15%; animation-delay: 1s; }
.float-heart { top: 60%; right: 15%; animation-delay: 4s; color: $cute-pink-deep; }
.float-cat { bottom: 10%; right: 20%; animation-delay: 3s; }
.float-moon { top: 10%; left: 20%; animation-delay: 5s; }

// 入场动画核心样式
.enter-animation {
  animation: enterSlide 0.8s cubic-bezier(0.25, 1, 0.5, 1) forwards;
  opacity: 0;
  transform: translateY(50px);
}

// 注册盒子
.register-box {
  display: flex;
  width: 850px;
  height: 600px;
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

  .register-banner {
    flex: 0 0 35%;
    background: linear-gradient(180deg, $cute-pink, $cute-pink-light);
    color: $cute-white;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 30px 20px;
    text-align: center;
    position: relative;

    .banner-decoration {
      position: absolute;
      font-size: 24px;
      opacity: 0.8;
      animation: rotate 15s linear infinite;
    }
    .decoration-1 { top: 20px; left: 20px; animation-delay: 0s; }
    .decoration-2 { bottom: 20px; right: 20px; animation-delay: 5s; }

    .banner-content {
      position: relative;
      z-index: 1;
      padding: 20px;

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

        .avatar-inner { font-size: 40px; }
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
  }

  .register-form {
    flex: 1;
    padding: 30px 45px;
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
      .form-item { margin-bottom: 20px; }

      .cute-input {
        :deep(.el-input__inner) {
          height: 48px;
          line-height: 48px;
          padding-left: 45px;
          border-radius: 14px;
          border: 2px solid $cute-border;
          font-size: 14px;
          transition: all 0.4s cubic-bezier(0.25, 0.8, 0.25, 1);

          &:focus {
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

      .code-row { align-items: center; }

      .register-code {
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

        .register-code-img {
          max-width: 100%;
          max-height: 100%;
          border-radius: 10px;
        }

        .code-loading {
          font-size: 14px;
          color: $text-primary;
          animation: pulse 1.5s infinite;
        }
      }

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

      .login-link {
        text-align: center;
        margin-top: 15px;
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

      .register-tips {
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
}

// 动画定义
@keyframes enterSlide {
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes rotate {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

@keyframes pulse {
  0% { opacity: 0.6; }
  50% { opacity: 1; }
  100% { opacity: 0.6; }
}

@keyframes shine {
  100% { left: 100%; }
}

@keyframes float {
  0% { transform: translateY(0) rotate(0deg); }
  50% { transform: translateY(-20px) rotate(5deg); }
  100% { transform: translateY(0) rotate(0deg); }
}

// 响应式适配
@media (max-width: 850px) {
  .register-box {
    width: 90%;
    max-width: 500px;
    height: auto;
    flex-direction: column;
    padding: 20px 0;

    .register-banner {
      flex: 1;
      padding: 20px;
      margin-bottom: 20px;
      border-radius: 20px 20px 0 0;
    }

    .register-form {
      padding: 20px 30px;
    }
  }
}
</style>