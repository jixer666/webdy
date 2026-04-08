<template>
  <div class="admin-container">
    <!-- 侧边导航栏 -->
    <div class="sidebar">
      <div class="sidebar-header">
        <div class="logo">
          <svg viewBox="0 0 24 24" width="24" height="24" fill="currentColor">
            <path d="M12 2l3.09 6.26L22 9.27l-5 4.87 1.18 6.88L12 17.77l-6.18 3.25L7 14.14 2 9.27l6.91-1.01L12 2z"/>
          </svg>
          <span>后台管理系统</span>
        </div>
      </div>
      <el-scrollbar class="sidebar-scroll">
        <el-menu
          :default-openeds="['/admin']"
          background-color="#1a1a2e"
          text-color="rgba(255, 255, 255, 0.7)"
          active-text-color="#6366f1"
          :router="true"
          class="admin-menu"
        >
          <el-sub-menu index="/admin">
            <template #title>
              <el-icon class="menu-icon"><VideoPlay /></el-icon>
              <span>系统管理</span>
            </template>
            <el-menu-item index="/admin/user">
              <el-icon class="menu-item-icon"><User /></el-icon>
              <span>用户管理</span>
            </el-menu-item>
            <el-menu-item index="/admin/sort">
              <el-icon class="menu-item-icon"><Grid /></el-icon>
              <span>分类管理</span>
            </el-menu-item>
            <el-menu-item index="/admin/video">
              <el-icon class="menu-item-icon"><VideoCamera /></el-icon>
              <span>视频管理</span>
            </el-menu-item>
            <el-menu-item index="/admin/article">
              <el-icon class="menu-item-icon"><Document /></el-icon>
              <span>文章管理</span>
            </el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-scrollbar>
    </div>

    <!-- 主内容区域 -->
    <div class="main-content">
      <!-- 顶部导航 -->
      <el-header class="admin-header">
        <div class="header-left">
          <el-page-header @back="goBack" class="page-header">
            <template #content>
              <span class="page-title">{{ title }}</span>
            </template>
          </el-page-header>
        </div>
        <div class="header-right">
          <div class="user-info">
            <span class="user-name">{{ userStore.useInfo.name }}</span>
            <el-dropdown class="user-dropdown">
              <el-icon class="user-avatar"><User /></el-icon>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="userLogout" class="logout-item">
                    <el-icon><SwitchButton /></el-icon>
                    <span>退出登录</span>
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </div>
      </el-header>

      <!-- 内容区域 -->
      <el-main class="admin-main">
        <el-scrollbar class="main-scroll">
          <router-view v-slot="{ Component, route }">
            <transition name="fade" mode="out-in">
              <component :is="Component" />
            </transition>
          </router-view>
        </el-scrollbar>
      </el-main>
    </div>
  </div>
</template>

<script setup>
import { Message, Setting, VideoPlay, User, Grid, VideoCamera, Document, SwitchButton } from "@element-plus/icons-vue";
import { onMounted, ref } from "vue";
import { onBeforeRouteUpdate, useRoute, useRouter } from "vue-router";
import { logout } from "@/api/user";
import { useUserStore } from "@/stores/userStores";

const router = useRouter();
const route = useRoute();
const title = ref("");
const goBack = () => {
  router.back();
};
const userStore = useUserStore();

const userLogout = async () => {
  await logout();
  userStore.clear();
  await router.push("/login");
};

onBeforeRouteUpdate((to, from) => {
  title.value = to.meta.title;
});

onMounted(() => {
  title.value = route.meta.title;
});
</script>

<style scoped>
.admin-container {
  display: flex;
  width: 100vw;
  height: 100vh;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
}

/* 侧边栏 */
.sidebar {
  width: 260px;
  background: linear-gradient(180deg, #1a1a2e 0%, #16213e 100%);
  box-shadow: 2px 0 10px rgba(0, 0, 0, 0.1);
  z-index: 100;
  transition: all 0.3s ease;
}

.sidebar-header {
  padding: 24px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.logo {
  display: flex;
  align-items: center;
  gap: 12px;
  color: #ffffff;
  font-size: 18px;
  font-weight: 600;
  
  svg {
    color: #6366f1;
  }
}

.sidebar-scroll {
  height: calc(100vh - 80px);
}

.admin-menu {
  border-right: none !important;
  
  .el-menu-item {
    height: 56px;
    line-height: 56px;
    margin: 4px 8px;
    border-radius: 8px;
    background: transparent !important;
    transition: all 0.3s ease;
    
    &:hover {
      background: rgba(99, 102, 241, 0.1) !important;
      color: #ffffff;
    }
    
    &.is-active {
      background: rgba(99, 102, 241, 0.2) !important;
      color: #6366f1;
    }
  }
  
  .el-sub-menu__title {
    height: 56px;
    line-height: 56px;
    border-radius: 8px;
    margin: 4px 8px;
    transition: all 0.3s ease;
    
    &:hover {
      background: rgba(99, 102, 241, 0.1) !important;
      color: #ffffff;
    }
  }
  
  .el-sub-menu .el-menu {
    background: transparent !important;
    
    .el-menu-item {
      margin: 2px 8px;
      padding-left: 56px !important;
    }
  }
}

.menu-icon {
  margin-right: 12px;
  font-size: 18px;
}

.menu-item-icon {
  margin-right: 10px;
  font-size: 16px;
}

/* 主内容区域 */
.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

/* 顶部导航 */
.admin-header {
  height: 64px;
  background: white;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  z-index: 10;
}

.page-header {
  margin: 0;
  
  :deep(.el-page-header__content) {
    font-size: 18px;
    font-weight: 600;
    color: #1e293b;
  }
  
  :deep(.el-page-header__back) {
    color: #64748b;
    transition: all 0.3s ease;
    
    &:hover {
      color: #6366f1;
    }
  }
}

.page-title {
  font-size: 18px;
  font-weight: 600;
  color: #1e293b;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 16px;
}

.user-name {
  font-size: 14px;
  font-weight: 500;
  color: #475569;
}

.user-dropdown {
  cursor: pointer;
  transition: all 0.3s ease;
  
  &:hover {
    color: #6366f1;
  }
}

.user-avatar {
  font-size: 24px;
  color: #64748b;
}

.logout-item {
  display: flex;
  align-items: center;
  gap: 8px;
  
  el-icon {
    margin-right: 0;
  }
}

/* 内容区域 */
.admin-main {
  flex: 1;
  padding: 24px;
  overflow: hidden;
}

.main-scroll {
  height: 100%;
  border-radius: 12px;
  background: white;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  padding: 24px;
}

/* 过渡动画 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .sidebar {
    width: 200px;
  }
  
  .admin-main {
    padding: 16px;
  }
  
  .main-scroll {
    padding: 16px;
  }
}
</style>
