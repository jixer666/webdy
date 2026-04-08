<template>
  <div class="me">
    <div class="me-header">
      <div class="avatar-container">
        <el-avatar :size="120" :src="userInfo.avatar" class="avatar" />
      </div>
      <div class="me-header-right">
        <div class="me-header-right-top">
          <div class="name">{{ userInfo.name }}</div>
          <div class="username">视频号:{{ userInfo.id }}</div>
        </div>
        <div class="me-header-right-bottom">
          <div class="item cursor-pointer" @click="checkFollow(1)">
            <div class="item-value">{{ userInfo.followingCount }}</div>
            <div class="item-label">关注</div>
          </div>
          <div class="item cursor-pointer" @click="checkFollow(2)">
            <div class="item-value">{{ userInfo.befollwingCount }}</div>
            <div class="item-label">粉丝</div>
          </div>
          <div class="item">
            <div class="item-value">{{ userInfo.likeCount }}</div>
            <div class="item-label">获赞</div>
          </div>
        </div>
      </div>
    </div>
    <div class="me-content">
      <div class="tab-bar" style="position: sticky; top: 10vh">
        <div class="tab-container">
          <div
            :class="['tab-item', activeTab === 'works' ? 'active' : '']"
            @click="switchTab('works')"
          >
            作品
          </div>
          <div
            :class="['tab-item', activeTab === 'like' ? 'active' : '']"
            @click="switchTab('like')"
          >
            喜欢
          </div>
          <div
            v-show="!route.query.userId"
            :class="['tab-item', activeTab === 'collection' ? 'active' : '']"
            @click="switchTab('collection')"
          >
            收藏
          </div>
          <div
            v-show="!route.query.userId"
            :class="['tab-item', activeTab === 'history' ? 'active' : '']"
            @click="switchTab('history')"
          >
            观看历史
          </div>
        </div>
      </div>
      <div class="content-container">
        <works :videos="works" v-if="activeTab === 'works'" />
        <like v-if="activeTab === 'like'" />
        <collection v-if="!route.query.userId && activeTab === 'collection'" />
        <history v-if="!route.query.userId && activeTab === 'history'" />
      </div>
    </div>

    <el-dialog v-model="followDialogVisible" width="30%" style="background-color: #252632">
      <template #header>
        <div class="flex">
          <div
            :class="[
              'mr-2',
              'cursor-pointer',
              'text-xl',
              'hover:text-white',
              'text-[#9ca3af]',
              { '!text-white': followPage.isFollow === 1 },
            ]"
            @click="switchFollow(1)"
          >
            关注({{ userInfo.followingCount }})
          </div>
          <div
            :class="[
              'mr-2',
              'cursor-pointer',
              'text-xl',
              'hover:text-white',
              'text-[#9ca3af]',
              { '!text-white': followPage.isFollow === 2 },
            ]"
            @click="switchFollow(2)"
          >
            粉丝({{ userInfo.befollwingCount }})
          </div>
        </div>
      </template>

      <div v-infinite-scroll="loadFollow" :infinite-scroll-disabled="disabled" class="h-[500px] overflow-auto">
        <div
          v-for="(item, index) in followPage.list"
          :key="index"
          class="mb-2 flex border-b-2 border-b-gray-400 justify-between items-center"
        >
          <div class="flex items-center">
            <div><el-avatar :src="item.avatar" /></div>
            <div class="text-white ml-2">{{ item.username }}</div>
          </div>
          <div class="mr-3">
            <el-button v-if="!route.query.userId" @click="followUser(item)" class="text-white">{{
              item.isFollow ? "取消关注" : "关注"
            }}</el-button>
          </div>
        </div>
        <div class="mt-2 text-center" v-if="followPage.hasNextPage">正在加载中.......</div>
        <div class="mt-2 text-center" v-if="disabled && !followPage.hasNextPage">已经到底了</div>
      </div>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="followDialogVisible = false">关闭</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from "vue";
import Works from "@/views/me/works.vue";
import History from "@/views/me/history.vue";
import Like from "@/views/me/like.vue";
import Collection from "@/views/me/collection.vue";
import { useRoute } from "vue-router";
import { getFollowListPage, getOtherSelf, getSelf, unFollow, userFollow } from "@/api/user";
import { useUserStore } from "@/stores/userStores";

const route = useRoute();
const userStore = useUserStore();
const activeTab = ref(route.query.tab || "works");

const userInfo = reactive({
  id: null,
  username: "",
  name: "",
  phone: "",
  level: null,
  avatar: "",
  email: "",
  address: null,
  description: null,
  followingCount: null,
  likeCount: 0,
  isFollow: false,
  befollwingCount: 0,
});

const works = reactive([]);

const switchTab = (tab) => {
  activeTab.value = tab;
  route.query.tab = tab;
};

// 关注弹窗
const followDialogVisible = ref(false);

//切换关注或者粉丝
const switchFollow = (following) => {
  if (following === followPage.isFollow) {
    return;
  }
  followPage.page = 0;
  followPage.isFollow = following;
  followPage.list = [];
  followPage.hasNextPage = true;
  loadFollow();
};
//  弹窗关注的分页对象
const followPage = reactive({
  list: [],
  page: 0,
  size: 10,
  hasNextPage: true,
  loading: false,
  isFollow: 1,
});

// 是否可以进行滚动
const disabled = computed(() => !followPage.hasNextPage);

// 查看关注或者粉丝
const checkFollow = (isFollow) => {
  followDialogVisible.value = true;
  followPage.isFollow = isFollow;
  loadFollow();
};

//获取关注或者粉丝数据
const loadFollow = async () => {
  console.log("loadFollow");
  if (disabled.value || followPage.loading) {
    return;
  }
  followPage.loading = true;
  followPage.page++;

  const res = await getFollowListPage(
    followPage.page,
    followPage.size,
    followPage.isFollow,
    route.query.userId ?? userStore.getUserInfo().id,
  );
  res.data.list.forEach((item) => {
    item.isFollow = true;
  });
  followPage.list.push(...res.data.list);
  followPage.hasNextPage = res.data.hasNextPage;
  followPage.page = res.data.pageNum;
  followPage.pages = res.data.pages;
  followPage.size = res.data.pageSize;
  followPage.loading = false;
};

/**
 * 关注或者取消关注
 */
const followUser = (item) => {
  if (item.isFollow) {
    // 取消关注
    unFollow(item.userId).then((res) => {
      if (res.code === 200) {
        item.isFollow = false;
      }
    });
  } else {
    // 关注
    userFollow(item.userId).then((res) => {
      if (res.code === 200) {
        item.isFollow = true;
      }
    });
  }
};

onMounted(() => {
  const userId = route.query.userId;
  if (userId) {
    // 进入其他人页面
    getOtherSelf(userId).then((res) => {
      res = res.data;
      userInfo.id = res.id;
      userInfo.username = res.username;
      userInfo.name = res.name;
      userInfo.phone = res.phone;
      userInfo.level = res.level;
      userInfo.avatar = res.avatar;
      userInfo.email = res.email;
      userInfo.address = res.address;
      userInfo.description = res.description;
      userInfo.followingCount = res.followingCount;
      userInfo.likeCount = res.likeCount;
      userInfo.isFollow = res.isFollow;
      userInfo.befollwingCount = res.befollwingCount;
      works.push(...res.videoIndexVoList);
    });
  } else {
    getSelf().then((res) => {
      res = res.data;
      userInfo.id = res.id;
      userInfo.username = res.username;
      userInfo.name = res.name;
      userInfo.phone = res.phone;
      userInfo.level = res.level;
      userInfo.avatar = res.avatar;
      userInfo.email = res.email;
      userInfo.address = res.address;
      userInfo.description = res.description;
      userInfo.followingCount = res.followingCount;
      userInfo.likeCount = res.likeCount;
      userInfo.isFollow = res.isFollow;
      userInfo.befollwingCount = res.befollwingCount;
      works.push(...res.videoIndexVoList);
    });
  }
});
</script>

<style scoped lang="less">
.me {
  padding: 24px;
  max-width: 1200px;
  margin: 0 auto;
  min-height: 100vh;
}

// 抽取.me-header 样式
.me-header {
  display: flex;
  align-items: center;
  margin-bottom: 32px;
  padding: 24px;
  background: linear-gradient(180deg, #1a1a2e 0%, #16213e 100%);
  border-radius: 20px;
  backdrop-filter: blur(10px);
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.3);

  .avatar-container {
    margin-right: 32px;
    
    .avatar {
      border: 4px solid rgba(99, 102, 241, 0.3);
      transition: all 0.3s ease;
      
      &:hover {
        transform: scale(1.05);
        border-color: rgba(99, 102, 241, 0.8);
      }
    }
  }

  .me-header-right {
    flex: 1;
    display: flex;
    flex-direction: column;
    gap: 20px;

    .me-header-right-top {
      .name {
        font-size: 24px;
        font-weight: 700;
        color: #ffffff;
        margin-bottom: 8px;
      }

      .username {
        font-size: 14px;
        color: rgba(255, 255, 255, 0.6);
      }
    }

    .me-header-right-bottom {
      display: flex;
      gap: 40px;

      .item {
        display: flex;
        flex-direction: column;
        align-items: center;
        gap: 4px;
        cursor: pointer;
        transition: all 0.2s ease;
        
        &:hover {
          transform: translateY(-2px);
        }

        .item-value {
          font-size: 18px;
          font-weight: 600;
          color: #ffffff;
        }

        .item-label {
          font-size: 12px;
          color: rgba(255, 255, 255, 0.5);
        }
      }
    }
  }
}

.me-content {

  background: linear-gradient(180deg, #1a1a2e 0%, #16213e 100%);

  .tab-bar {
    background: rgba(255, 255, 255, 0.05);
    border-radius: 12px 12px 0 0;
    backdrop-filter: blur(10px);
    border-bottom: 1px solid rgba(255, 255, 255, 0.1);
    
    .tab-container {
      display: flex;
      padding: 0 24px;
      
      .tab-item {
        padding: 16px 24px;
        margin-right: 8px;
        color: rgba(255, 255, 255, 0.5);
        font-size: 16px;
        font-weight: 500;
        cursor: pointer;
        transition: all 0.3s ease;
        border-radius: 8px 8px 0 0;
        
        &:hover {
          color: #ffffff;
          background: rgba(255, 255, 255, 0.05);
        }
        
        &.active {
          color: #6366f1;
          background: rgba(99, 102, 241, 0.1);
          border-bottom: 3px solid #6366f1;
        }
      }
    }
  }
  
  .content-container {
    background: rgba(255, 255, 255, 0.03);
    border-radius: 0 0 12px 12px;
    padding: 24px;
    min-height: 400px;
  }
}
</style>
