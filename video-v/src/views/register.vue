<template>
  <div class="register">
    <div class="register-bg">
      <div class="bg-decoration">
        <svg class="wave" viewBox="0 0 1440 320" preserveAspectRatio="none">
          <path fill="rgba(16, 185, 129, 0.1)" fill-opacity="1" d="M0,160L48,176C96,192,192,224,288,213.3C384,203,480,149,576,138.7C672,128,768,160,864,186.7C960,213,1056,235,1152,218.7C1248,203,1344,149,1392,122.7L1440,96L1440,320L1392,320C1344,320,1248,320,1152,320C1056,320,960,320,864,320C768,320,672,320,576,320C480,320,384,320,288,320C192,320,96,320,48,320L0,320Z"></path>
        </svg>
        <svg class="wave wave-2" viewBox="0 0 1440 320" preserveAspectRatio="none">
          <path fill="rgba(6, 182, 212, 0.1)" fill-opacity="1" d="M0,224L48,213.3C96,203,192,181,288,181.3C384,181,480,203,576,218.7C672,235,768,245,864,234.7C960,224,1056,192,1152,181.3C1248,171,1344,181,1392,186.7L1440,192L1440,320L1392,320C1344,320,1248,320,1152,320C1056,320,960,320,864,320C768,320,672,320,576,320C480,320,384,320,288,320C192,320,96,320,48,320L0,320Z"></path>
        </svg>
      </div>
    </div>
    <div class="register-container">
      <div class="register-card">
        <div class="logo-section">
          <div class="logo-icon">
            <svg viewBox="0 0 24 24" width="36" height="36" fill="white">
              <path d="M15 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm-9-2V7H4v3H1v2h3v3h2v-3h3v-2H6zm9 4c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"/>
            </svg>
          </div>
          <h1>用户注册</h1>
          <p>加入大健康服务平台</p>
        </div>
        
        <el-form class="register-form" :model="form" :rules="rules" ref="formRef">
          <el-form-item prop="username">
            <div class="input-wrapper">
              
              <el-input v-model="form.username" placeholder="请输入用户名" />
            </div>
          </el-form-item>
          
          <el-form-item prop="password">
            <div class="input-wrapper">
             
              <el-input type="password" v-model="form.password" placeholder="请输入密码" />
            </div>
          </el-form-item>
          
          <el-form-item prop="name">
            <div class="input-wrapper">
              
              <el-input v-model="form.name" placeholder="请输入真实姓名" />
            </div>
          </el-form-item>
          
          <el-form-item prop="phone">
            <div class="input-wrapper">
              
              <el-input v-model="form.phone" placeholder="请输入电话号码" />
            </div>
          </el-form-item>
          
          <el-form-item prop="email">
            <div class="input-wrapper">
              <el-input v-model="form.email" placeholder="请输入邮箱" />
            </div>
          </el-form-item>
          
          <el-form-item prop="avatar">
            <div class="avatar-upload">
              <span class="avatar-label">头像</span>
              <el-upload 
                v-model:file-list="uploadList" 
                :action="uploadUrl" 
                list-type="picture-card" 
                :limit="1" 
                :on-success="uploadSuccess"
                class="avatar-uploader"
              >
                <div v-if="!form.avatar" class="upload-placeholder">
                  <svg viewBox="0 0 24 24" width="32" height="32" fill="currentColor">
                    <path d="M19 13h-6v6h-2v-6H5v-2h6V5h2v6h6v2z"/>
                  </svg>
                  <span>上传头像</span>
                </div>
                <el-image v-else :src="form.avatar" class="avatar-preview" />
              </el-upload>
            </div>
          </el-form-item>
          
          <el-form-item>
            <el-button type="primary" class="register-btn" @click="toRegister(formRef)">
              <span>注 册</span>
            </el-button>
            <el-button class="back-btn" @click="toLogin">
              <span>返 回 登 录</span>
            </el-button>
          </el-form-item>
        </el-form>
        
        <div class="register-footer">
          <span>注册即表示同意</span>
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
import { addUser } from "@/api/user";
import { Plus } from "@element-plus/icons-vue";

const router = useRouter();
const form = reactive({
  username: "",
  password: "",
  name: "",
  phone: "",
  email: "",
  avatar: "",
  level: 2,
});

const uploadList = ref([]);
const uploadUrl = import.meta.env.VITE_BASE_URL + "/file/uploadImage";
const formRef = ref();

const rules = {
  username: [{ required: true, message: "请输入用户名", trigger: "blur" }],
  password: [{ required: true, message: "请输入密码", trigger: "blur" }],
  name: [{ required: true, message: "请输入真实姓名", trigger: "blur" }],
  phone: [{ required: true, message: "请输入电话", trigger: "blur" }],
  email: [
    { required: true, message: "请输入邮箱", trigger: "blur" },
    { type: "email", message: "请输入正确的邮箱格式", trigger: "blur" }
  ],
  avatar: [{ required: true, message: "请上传头像", trigger: "blur" }],
};

onMounted(() => {});

const uploadSuccess = (response, uploadFile, uploadFiles) => {
  if (response.success) {
    form.avatar = response.data;
    ElMessage.success("头像上传成功");
  }
};

function toRegister(formEl) {
  formEl.validate(async (valid) => {
    if (valid) {
      const res = await addUser(form);
      if (!res.success) {
        ElMessage.error(res.msg);
        return;
      }
      ElMessage.success("注册成功，请登录");
      await router.push("/login");
    } else {
      return false;
    }
  });
}

function toLogin() {
  router.push("/login");
}
</script>

<style>
.register {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  position: relative;
  overflow: hidden;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e8f0 100%);
  padding: 20px 0;
}

.register-bg {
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

.register-container {
  position: relative;
  z-index: 10;
  width: 100%;
  max-width: 420px;
}

.register-card {
  background: white;
  border-radius: 24px;
  padding: 32px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.08);
}

.logo-section {
  text-align: center;
  margin-bottom: 28px;
}

.logo-icon {
  width: 64px;
  height: 64px;
  margin: 0 auto 16px;
  background: linear-gradient(135deg, #10b981 0%, #06b6d4 100%);
  border-radius: 18px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 10px 30px rgba(16, 185, 129, 0.3);
}

.logo-section h1 {
  color: #1e293b;
  font-size: 22px;
  font-weight: 700;
  margin-bottom: 6px;
}

.logo-section p {
  color: #64748b;
  font-size: 14px;
}

.register-form {
  width: 100%;
}

.register-form :deep(.el-form-item) {
  margin-bottom: 16px;
}

.register-form :deep(.el-form-item__label) {
  color: #475569;
  font-weight: 500;
}

.input-wrapper {
  position: relative;
  width: 100%;
  background: #f8fafc;
  border: 2px solid #e2e8f0;
  border-radius: 12px;
  transition: all 0.3s ease;
}

.input-wrapper:focus-within {
  border-color: #10b981;
  background: white;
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
  padding: 4px 14px 4px 42px;
}

.input-wrapper :deep(.el-input__inner) {
  color: #1e293b;
  height: 44px;
}

.input-wrapper :deep(.el-input__inner::placeholder) {
  color: #94a3b8;
}

.avatar-upload {
  width: 100%;
}

.avatar-label {
  display: block;
  color: #475569;
  font-weight: 500;
  margin-bottom: 10px;
}

.avatar-uploader :deep(.el-upload--picture-card) {
  width: 100px;
  height: 100px;
  background: #f8fafc;
  border: 2px dashed #e2e8f0;
  border-radius: 12px;
  transition: all 0.3s ease;
}

.avatar-uploader :deep(.el-upload--picture-card:hover) {
  border-color: #10b981;
  background: rgba(16, 185, 129, 0.05);
}

.upload-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #94a3b8;
  gap: 4px;
}

.upload-placeholder span {
  font-size: 12px;
}

.avatar-preview {
  width: 100%;
  height: 100%;
  object-fit: cover;
  border-radius: 10px;
}

.register-btn {
  width: 100%;
  height: 48px;
  background: linear-gradient(135deg, #10b981 0%, #06b6d4 100%);
  border: none;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  color: #fff;
  cursor: pointer;
  transition: all 0.3s ease;
  margin-bottom: 12px;
}

.register-btn:hover {
  transform: translateY(-2px);
}

.back-btn {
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

.back-btn:hover {
  border-color: #10b981;
  color: #10b981;
}

.register-footer {
  text-align: center;
  margin-top: 20px;
  font-size: 12px;
  color: #94a3b8;
}

.register-footer a {
  color: #10b981;
  text-decoration: none;
  margin: 0 4px;
}

.register-footer a:hover {
  text-decoration: underline;
}
</style>
