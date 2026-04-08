<template>
  <div class="login">
    <div class="login-bg">
      <div class="bg-decoration">
        <svg class="wave" viewBox="0 0 1440 320" preserveAspectRatio="none">
          <path fill="rgba(102, 126, 234, 0.1)" fill-opacity="1" d="M0,160L48,176C96,192,192,224,288,213.3C384,203,480,149,576,138.7C672,128,768,160,864,186.7C960,213,1056,235,1152,218.7C1248,203,1344,149,1392,122.7L1440,96L1440,320L1392,320C1344,320,1248,320,1152,320C1056,320,960,320,864,320C768,320,672,320,576,320C480,320,384,320,288,320C192,320,96,320,48,320L0,320Z"></path>
        </svg>
        <svg class="wave wave-2" viewBox="0 0 1440 320" preserveAspectRatio="none">
          <path fill="rgba(118, 75, 162, 0.1)" fill-opacity="1" d="M0,224L48,213.3C96,203,192,181,288,181.3C384,181,480,203,576,218.7C672,235,768,245,864,234.7C960,224,1056,192,1152,181.3C1248,171,1344,181,1392,186.7L1440,192L1440,320L1392,320C1344,320,1248,320,1152,320C1056,320,960,320,864,320C768,320,672,320,576,320C480,320,384,320,288,320C192,320,96,320,48,320L0,320Z"></path>
        </svg>
      </div>
    </div>
    <div class="login-container">
      <div class="login-card">
        <div class="logo-section">
          <div class="logo-icon">
            <svg viewBox="0 0 24 24" width="36" height="36" fill="white">
              <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15l-5-5 1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z"/>
            </svg>
          </div>
          <h1>大健康服务平台</h1>
          <p>关注健康，享受生活</p>
        </div>
        
        <el-form class="login-form" :model="form" :rules="rules" ref="formRef">
          <el-form-item prop="username">
            <div class="input-wrapper">
          
              <el-input v-model="form.username" placeholder="请输入用户名" />
            </div>
          </el-form-item>
          <el-form-item prop="password">
            <div class="input-wrapper">
             
              <el-input type="password" v-model="form.password" placeholder="请输入密码"/>
            </div>
          </el-form-item>
          
          <el-form-item>
            <el-button type="primary" class="login-btn" @click="toLogin(formRef)">
              <span>登 录</span>
            </el-button>
            <el-button class="register-btn" @click="toRegister">
              <span>去 注 册</span>
            </el-button>
          </el-form-item>
        </el-form>
        
        <div class="login-footer">
          <span>登录即表示同意</span>
          <a href="#">《用户协议》</a>
          <span>和</span>
          <a href="#">《隐私政策》</a>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ElMessage } from "element-plus";
import { onMounted, reactive, ref } from "vue";
import { useRouter } from "vue-router";
import { login } from "@/api/user";
import { useUserStore } from "@/stores/userStores";
import { storeToRefs } from "pinia";

const router = useRouter();
const form = reactive({
  username: "cangshu",
  password: "123456",
});

const formRef = ref();
const rules = {
  username: [{ required: true, message: "请输入用户名", trigger: "blur" }],
  password: [{ required: true, message: "请输入密码", trigger: "blur" }],
  code: [{ required: true, message: "请输入验证码", trigger: "blur" }],
};

const toRegister = () => {
  router.push("/register");
};

const captchaUrl = ref("");
const refreshCaptcha = () => {
  form.uuid = new Date().getTime();
  captchaUrl.value = "127.0.0.1:9091/user/captcha?uuid=" + form.uuid;
};

onMounted(() => {
  refreshCaptcha();
});

const userStore = useUserStore();

function toLogin(formEl) {
  formEl.validate(async (valid) => {
    if (valid) {
      const res = await login(form);
      if (!res.success) {
        ElMessage.error(res.msg);
        return;
      }
      userStore.setToken(res.data.token);
      userStore.setUserInfo(res.data.user);
      if (res.data.user.level === 1) {
        await router.push("/admin");
        return;
      }
      await router.push("/");
    } else {
      return false;
    }
  });
}
</script>

<style>
.login {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  position: relative;
  overflow: hidden;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e8f0 100%);
}

.login-bg {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  overflow: hidden;
}

.bg-decoration {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
}

.wave {
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 200px;
}

.wave-2 {
  bottom: 20px;
  opacity: 0.7;
}

.login-container {
  position: relative;
  z-index: 10;
  width: 100%;
  max-width: 420px;
  padding: 20px;
}

.login-card {
  background: white;
  border-radius: 24px;
  padding: 40px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.08);
}

.logo-section {
  text-align: center;
  margin-bottom: 36px;
}

.logo-icon {
  width: 72px;
  height: 72px;
  margin: 0 auto 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 10px 30px rgba(102, 126, 234, 0.3);
}

.logo-section h1 {
  color: #1e293b;
  font-size: 24px;
  font-weight: 700;
  margin-bottom: 8px;
}

.logo-section p {
  color: #64748b;
  font-size: 14px;
}

.login-form {
  width: 100%;
}

.login-form :deep(.el-form-item) {
  margin-bottom: 20px;
}

.input-wrapper {
  position: relative;
  width: 100%;
  border: 2px solid #e2e8f0;
  border-radius: 12px;
  transition: all 0.3s ease;
  box-sizing: border-box;
}

.input-wrapper:focus-within {
  border-color: #667eea;
}

.input-icon {
  position: absolute;
  left: 14px;
  top: 50%;
  transform: translateY(-50%);
  color: #94a3b8;
  z-index: 10;
}

.input-wrapper :deep(.el-input__wrapper) {
  background: transparent;
  box-shadow: none;
  padding: 4px 14px 4px 48px;
}

.input-wrapper :deep(.el-input__inner) {
  color: #1e293b;
  height: 44px;
}

.input-wrapper :deep(.el-input__inner::placeholder) {
  color: #94a3b8;
}

.login-btn {
  width: 100%;
  height: 48px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  color: #fff;
  cursor: pointer;
  transition: all 0.3s ease;
  margin-bottom: 12px;
}

.login-btn:hover {
  transform: translateY(-2px);
}

.register-btn {
  width: 100%;
  height: 48px;
  background: white;
  border: 2px solid #e2e8f0;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  color: #64748b;
  cursor: pointer;
  transition: all 0.3s ease;
  margin-left: 0px !important;
}

.register-btn:hover {
  border-color: #667eea;
  color: #667eea;
}

.login-footer {
  text-align: center;
  margin-top: 24px;
  font-size: 12px;
  color: #94a3b8;
}

.login-footer a {
  color: #667eea;
  text-decoration: none;
  margin: 0 4px;
}

.login-footer a:hover {
  text-decoration: underline;
}
</style>
