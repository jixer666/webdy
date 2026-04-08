<template>
  <div class="header-center">
    <div class="header-left-spacer"></div>
    <div class="search-wrapper">
      <input
        class="search-input"
        v-model="searchText"
        placeholder="搜索视频..."
        @keyup.enter="toSearch"
      />
      <div class="search-btn" @click="toSearch">
        <svg viewBox="0 0 24 24" width="18" height="18" fill="currentColor">
          <path d="M15.5 14h-.79l-.28-.27C15.41 12.59 16 11.11 16 9.5 16 5.91 13.09 3 9.5 3S3 5.91 3 9.5 5.91 16 9.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79l5 4.99L20.49 19l-4.99-5zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14z"/>
        </svg>
      </div>
    </div>
    <div class="header-actions">
      <div class="action-item" @click="submission">
        <div class="action-icon">
          <svg viewBox="0 0 24 24" width="20" height="20" fill="currentColor">
            <path d="M17 10.5V7c0-.55-.45-1-1-1H4c-.55 0-1 .45-1 1v10c0 .55.45 1 1 1h12c.55 0 1-.45 1-1v-3.5l4 4v-11l-4 4zM14 13h-3v3H9v-3H6v-2h3V8h2v3h3v2z"/>
          </svg>
        </div>
        <span>投稿</span>
      </div>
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
</template>

<script setup>
import { useRoute, useRouter } from "vue-router";
import { onMounted, reactive, ref } from "vue";
import { login, logout } from "@/api/user";

import { storeToRefs } from "pinia";
import IconUserLove from "@/components/icons/IconUserLove.vue";

const route = useRoute();
const router = useRouter();
const searchText = ref("");
import { useUserStore } from "@/stores/userStores";
const userStore = useUserStore();
onMounted(() => {});

/**
 * 投稿
 */
const submission = () => {
  router.push("/submission");
};

const toSearch = () => {
  router.push({
    path: "/search",
    query: {
      keyword: searchText.value,
    },
  });
};

const toLogout = async () => {
  userStore.clear();
  await logout();
  await router.push("/login");
};

const handleClose = () => {};
</script>

<style scoped>
.header-center {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 64px;
  padding: 0 24px;
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 100%);
  color: #fff;
  position: fixed;
  top: 0;
  left: 170px;
  right: 0;
  z-index: 100;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.3);
}

.header-left-spacer {
  width: 1px;
}

.search-wrapper {
  position: relative;
  width: 360px;
  display: flex;
  align-items: center;
}

.search-input {
  width: 100%;
  height: 40px;
  padding: 0 44px 0 16px;
  background: rgba(255, 255, 255, 0.08);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 20px;
  color: #fff;
  font-size: 14px;
  outline: none;
  transition: all 0.3s ease;
}

.search-input::placeholder {
  color: rgba(255, 255, 255, 0.4);
}

.search-input:focus {
  background: rgba(255, 255, 255, 0.12);
  border-color: #6366f1;
  box-shadow: 0 0 0 3px rgba(99, 102, 241, 0.2);
}

.search-btn {
  position: absolute;
  right: 4px;
  width: 32px;
  height: 32px;
  background: linear-gradient(135deg, #6366f1 0%, #8b5cf6 100%);
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  cursor: pointer;
  transition: all 0.3s ease;
}

.search-btn:hover {
  transform: scale(1.1);
  box-shadow: 0 4px 12px rgba(99, 102, 241, 0.4);
}

.search-btn svg {
  color: #fff;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 20px;
}

.action-item {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  border-radius: 20px;
  cursor: pointer;
  transition: all 0.3s ease;
  color: rgba(255, 255, 255, 0.7);
}

.action-item:hover {
  background: rgba(255, 255, 255, 0.1);
  color: #fff;
}

.action-item:hover .action-icon {
  transform: scale(1.1);
}

.action-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  transition: transform 0.3s ease;
}

.user-avatar {
  cursor: pointer;
  transition: all 0.3s ease;
}

.user-avatar:hover {
  transform: scale(1.1);
}

.user-avatar :deep(.el-avatar) {
  border: 2px solid rgba(255, 255, 255, 0.2);
  transition: all 0.3s ease;
}

.user-avatar:hover :deep(.el-avatar) {
  border-color: #6366f1;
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
  color: #fff;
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

:deep(.header-popover) {
  background-color: #1a1a2e !important;
  border: 1px solid rgba(255, 255, 255, 0.1) !important;
}

:deep(.header-popover .el-popper__arrow::before) {
  background-color: #1a1a2e !important;
  border: 1px solid rgba(255, 255, 255, 0.1) !important;
}
</style>
