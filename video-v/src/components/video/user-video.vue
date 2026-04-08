<template>
  <div class="pl-3 pr-3">
    <div class="flex justify-between pt-2 pb-2">
      <div class="flex flex-col justify-between">
        <div class="cursor-pointer" @click="checkUserInfo(userInfo.id)">@{{ userInfo.name }}</div>
        <div>粉丝 {{ userInfo.befollwingCount }} |点赞数 {{ userInfo.likeCount }}</div>
      </div>
      <div>
        <el-button v-show="userInfo.id !== userStore.getUserInfo().id">{{ userInfo.isFollow ? "已关注" : "关注" }}</el-button>
      </div>
    </div>
    <div class="w-full">
      <div class="overflow-y-auto h-[70vh]">
        <div class="grid grid-cols-3 gap-0.5">
          <div v-for="(item, index) in userInfo.videoIndexVoList" :key="index" class="h-32 border-b-gray-400">
            <div
              :class="[
                'w-full',
                'h-full',
                'relative',
                'overflow-hidden',
                'cursor-pointer',
                'rounded',
                { container: item.videoId === activeVideo },
              ]"
              @click="switchVideo(item.videoId)"
            >
              <img
                :src="item.thumbnail"
                class="select-none transition-transform hover:scale-[1.2] delay-600"
                style="object-fit: cover; width: 100%; height: 100%"
              />
              <span v-if="item.videoId === activeVideo">正在播放中....</span>
              <div class="absolute bottom-1 left-1">
                <icon-love width="15" height="15" />
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import IconLove from "@/components/icons/IconLove.vue";
import { onBeforeMount, reactive, ref } from "vue";
import { getOtherSelf } from "@/api/user";
import { useRouter } from "vue-router";
import { useUserStore } from "@/stores/userStores";
// 视频id
const props = defineProps({
  videoId: {
    type: Number,
    required: true,
  },
  userId: {
    type: Number,
    required: true,
  },
});
const emits = defineEmits(["updateVideo"]);
const activeVideo = ref(props.videoId);
const userStore = useUserStore();
const router = useRouter();

const switchVideo = (videoId) => {
  activeVideo.value = videoId;
  emits("updateVideo", videoId);
};
const userInfo = reactive({
  id: 0,
  username: "",
  name: "",
  phone: null,
  level: 2,
  avatar: "",
  email: null,
  address: "",
  description: "",
  followingCount: 0,
  likeCount: 0,
  isFollow: false,
  befollwingCount: 0,
  videoIndexVoList: [],
});

const checkUserInfo = (userId) => {
  router.push({
    path: "/me",
    query: {
      userId,
    },
  });
};

onBeforeMount(() => {
  getOtherSelf(props.userId).then((res) => {
    // 给用户信息赋值
    userInfo.id = res.data.id;
    userInfo.username = res.data.username;
    userInfo.name = res.data.name;
    userInfo.phone = res.data.phone;
    userInfo.level = res.data.level;
    userInfo.avatar = res.data.avatar;
    userInfo.email = res.data.email;
    userInfo.address = res.data.address;
    userInfo.description = res.data.description;
    userInfo.followingCount = res.data.followingCount;
    userInfo.likeCount = res.data.likeCount;
    userInfo.isFollow = res.data.isFollow;
    userInfo.befollwingCount = res.data.befollwingCount;
    userInfo.videoIndexVoList = res.data.videoIndexVoList;
  });
});
</script>

<style scoped lang="less">
.container::before {
  content: "";
  display: block;
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(165, 162, 162, 0.95); /* 遮罩的颜色 */
  opacity: 1; /* 遮罩的不透明度 */
}
.container span {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  display: flex;
  justify-content: center;
  color: #fff; /* 文字颜色 */
  font-size: 0.8rem; /* 文字大小 */
}
</style>
