<template>
  <div class="index-page">
    <header class="header">
      <div class="header-content">
        <div class="header-text">
          <h1>大健康知识平台</h1>
          <p>关注健康，享受生活</p>
        </div>
        <div class="logout">
          <el-popover placement="bottom" :width="180" trigger="click" popper-class="header-popover">
            <div class="user-popover">
              <div class="popover-user-info">
                <el-avatar :size="50" :src="userStore.useInfo.avatar" />
                <div class="popover-user-name">{{ userStore.useInfo.name }}</div>
              </div>
              <el-divider style="margin: 12px 0" />
              <el-button class="logout-btn" @click="toLogout">
                <svg viewBox="0 0 24 24" width="16" height="16" fill="currentColor">
                  <path d="M17 7l-1.41 1.41L18.17 11H8v2h10.17l-2.58 2.58L17 17l5-5zM4 5h8V3H4c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h8v-2H4V5z"/>
                </svg>
                退出登录
              </el-button>
            </div>
            <template #reference>
              <div class="user-avatar">
                <el-avatar :src="userStore.useInfo.avatar" />
              </div>
            </template>
          </el-popover>
        </div>
      </div>
    </header>

    <div class="main-content">
      <section class="feature">
        <a href="#articles" class="feature-link">
          <div class="feature-item">
            <div class="feature-icon">
              <svg viewBox="0 0 24 24" width="48" height="48" fill="currentColor">
                <path d="M18 2H6c-1.1 0-2 .9-2 2v16c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V4c0-1.1-.9-2-2-2zM6 4h5v8l-2.5-1.5L6 12V4z"/>
              </svg>
            </div>
            <h3>专业知识</h3>
            <p>权威专家提供可靠健康知识</p>
          </div>
        </a>
        <a href="#videos" class="feature-link">
          <div class="feature-item">
            <div class="feature-icon">
              <svg viewBox="0 0 24 24" width="48" height="48" fill="currentColor">
                <path d="M17 10.5V7c0-.55-.45-1-1-1H4c-.55 0-1 .45-1 1v10c0 .55.45 1 1 1h12c.55 0 1-.45 1-1v-3.5l4 4v-11l-4 4z"/>
              </svg>
            </div>
            <h3>视频课程</h3>
            <p>生动直观的健康指导</p>
          </div>
        </a>
        <a href="https://www.deepseek.com/" target="_blank" class="feature-link">
          <div class="feature-item">
            <div class="feature-icon">
              <svg viewBox="0 0 24 24" width="48" height="48" fill="currentColor">
                <path d="M21 11.5v-1c0-.8-.7-1.5-1.5-1.5H16v6h1.5v-2h1.1l.9 2H21l-.9-2.1c.5-.3.9-.8.9-1.4zm-1.5 0h-2v-1h2v1zm-13-.5h-2V9H3v6h1.5v-2.5h2V15H8V9H6.5v2zM13 9H9.5v6H13c.8 0 1.5-.7 1.5-1.5v-3c0-.8-.7-1.5-1.5-1.5zm0 4.5h-2v-3h2v3z"/>
              </svg>
            </div>
            <h3>健康对话</h3>
            <p>智能AI对话</p>
          </div>
        </a>
      </section>

      <section id="articles" class="section">
        <div class="section-header">
          <h2 class="section-title">精选健康文章</h2>
          <a href="#articles" class="card-link">进入模块 →</a>
        </div>
        <div class="card-grid">
          <div class="card" v-for="article in articles" :key="article.id">
            <div class="card-image">
              <img :src="getPic(article.pictures)" :alt="article.title">
              <div class="card-overlay"></div>
            </div>
            <div class="card-content">
              <h3 class="card-title">{{ article.title }}</h3>
              <p class="card-text">{{ article.description }}</p>
            </div>
          </div>
        </div>
      </section>

      <section id="videos" class="section">
        <div class="section-header">
          <h2 class="section-title">热门视频课程</h2>
          <a href="#videos" class="card-link">进入模块 →</a>
        </div>
        <div class="card-grid">
          <div class="card" v-for="video in videos" :key="video.id">
            <div class="card-image">
              <img :src="video.thumbnail" :alt="video.title">
              <div class="card-overlay">
                <div class="play-button">
                  <svg viewBox="0 0 24 24" width="32" height="32" fill="white">
                    <path d="M8 5v14l11-7z"/>
                  </svg>
                </div>
              </div>
            </div>
            <div class="card-content">
              <h3 class="card-title">{{ video.title }}</h3>
              <p class="card-text">{{ video.description }}</p>
            </div>
          </div>
        </div>
      </section>
    </div>
  </div>
</template>

<script setup>
import { useUserStore } from "@/stores/userStores";
import { useRoute, useRouter } from "vue-router";
import {ref, computed, onMounted, reactive} from 'vue'
import {logout} from "@/api/user";
import {
  select, sortArticle
} from "@/api/article";

import { selectVideo } from "@/api/video";

const router = useRouter();
const userStore = useUserStore();

const articles = ref([])
const videos = ref([])

const getPic = (pic) => {
  if(pic){
    return JSON.parse(pic.replace(/[\\]/g, ''))[0];
  }
}

const loadData = async () => {
  const res = await select();
  articles.value = res.data;

  const res2 = await selectVideo();
  videos.value = res2.data;
}

const toLogout = async () => {
  userStore.clear();
  await logout();
  await router.push("/login");
};

onMounted(() => {
  loadData();
});
</script>

<style>
.index-page {
  min-height: 100vh;
  background: linear-gradient(180deg, #f8fafc 0%, #e2e8f0 100%);
}

.header {
  background: linear-gradient(135deg, #ffffff 0%, #f1f5f9 100%);
  padding: 24px 0;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.06);
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-text h1 {
  color: #1e293b;
  font-size: 28px;
  font-weight: 700;
  margin-bottom: 4px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.header-text p {
  color: #64748b;
  font-size: 14px;
}

.user-avatar {
  cursor: pointer;
  transition: transform 0.3s ease;
}

.user-avatar:hover {
  transform: scale(1.1);
}

.user-avatar :deep(.el-avatar) {
  border: 2px solid #e2e8f0;
  transition: all 0.3s ease;
}

.user-avatar:hover :deep(.el-avatar) {
  border-color: #667eea;
}

.user-popover {
  padding: 8px 0;
}

.popover-user-info {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 12px;
  gap: 8px;
}

.popover-user-name {
  color: #1e293b;
  font-size: 14px;
  font-weight: 500;
}

.logout-btn {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  background: rgba(239, 68, 68, 0.1);
  border: 1px solid rgba(239, 68, 68, 0.3);
  color: #ef4444;
}

.logout-btn:hover {
  background: rgba(239, 68, 68, 0.2);
  border-color: rgba(239, 68, 68, 0.5);
}

.main-content {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 24px;
}

.feature {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 24px;
  margin-bottom: 50px;
}

.feature-link {
  text-decoration: none;
}

.feature-item {
  text-align: center;
  padding: 32px 24px;
  background: linear-gradient(135deg, #ffffff 0%, #f8fafc 100%);
  border: 1px solid #e2e8f0;
  border-radius: 16px;
  transition: all 0.3s ease;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.04);
}

.feature-item:hover {
  transform: translateY(-8px);
  background: linear-gradient(135deg, #ffffff 0%, #f1f5f9 100%);
  box-shadow: 0 20px 40px rgba(102, 126, 234, 0.15);
  border-color: rgba(102, 126, 234, 0.3);
}

.feature-icon {
  color: #667eea;
  margin-bottom: 16px;
}

.feature-item h3 {
  color: #1e293b;
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 8px;
}

.feature-item p {
  color: #64748b;
  font-size: 14px;
}

.section {
  margin-bottom: 50px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.section-title {
  color: #1e293b;
  font-size: 24px;
  font-weight: 700;
  position: relative;
  padding-left: 16px;
}

.section-title::before {
  content: '';
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
  width: 4px;
  height: 24px;
  background: linear-gradient(180deg, #667eea 0%, #764ba2 100%);
  border-radius: 2px;
}

.card-link {
  color: #667eea;
  text-decoration: none;
  font-weight: 500;
  font-size: 14px;
  transition: all 0.3s ease;
}

.card-link:hover {
  color: #764ba2;
  transform: translateX(4px);
}

.card-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 24px;
}

.card {
  background: #ffffff;
  border: 1px solid #e2e8f0;
  border-radius: 16px;
  overflow: hidden;
  transition: all 0.3s ease;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.04);
}

.card:hover {
  transform: translateY(-8px);
  box-shadow: 0 20px 40px rgba(102, 126, 234, 0.15);
  border-color: rgba(102, 126, 234, 0.3);
}

.card:hover .card-overlay {
  opacity: 1;
}

.card:hover .card-title {
  color: #667eea;
}

.card-image {
  position: relative;
  width: 100%;
  height: 180px;
  overflow: hidden;
}

.card-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.4s ease;
}

.card:hover .card-image img {
  transform: scale(1.1);
}

.card-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(102, 126, 234, 0.3);
  display: flex;
  justify-content: center;
  align-items: center;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.play-button {
  width: 60px;
  height: 60px;
  background: rgba(255, 255, 255, 0.9);
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  transition: all 0.3s ease;
}

.play-button:hover {
  background: #ffffff;
  transform: scale(1.1);
}

.play-button svg {
  color: #667eea;
}

.card-content {
  padding: 20px;
}

.card-title {
  color: #1e293b;
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 8px;
  transition: color 0.3s ease;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.card-text {
  color: #64748b;
  font-size: 13px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
</style>
