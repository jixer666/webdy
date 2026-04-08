<template>
  <div class="bar" ref="bar">
    <div class="item">
      <div class="avatar cursor-pointer">
        <el-avatar :size="50" :src="video.avatar" @click="clickMessage(video)" />
        <div
          :class="[
            'add',
            {
              hidden: video.isFollow || video.userId === userStore.getUserInfo().id,
            },
          ]"
          @click="follow(video)"
        >
          +
        </div>
      </div>
    </div>
    <div class="item">
      <icon-love class="cursor-pointer" v-if="!video.isLike" @click="likeVideo(video)" />
      <icon-user-love class="cursor-pointer" v-if="video.isLike" @click="likeVideo(video)" />
      <div class="text-center">{{ video.likeCount }}</div>
    </div>
    <div class="item">
      <icon-message class="cursor-pointer" @click="clickMessage(video)" />
      <div class="text-center">{{ video.commentCount }}</div>
    </div>
    <div class="item">
      <icon-collect class="cursor-pointer" v-if="!video.isCollection" @click="collectionVideo(video)" />
      <icon-user-collect class="cursor-pointer" v-if="video.isCollection" @click="collectionVideo(video)" />
      <div class="text-center">{{ video.collectionCount }}</div>
    </div>
  </div>
</template>

<script setup>
import IconLove from "@/components/icons/IconLove.vue";
import IconUserLove from "@/components/icons/IconUserLove.vue";
import IconMessage from "@/components/icons/IconMessage.vue";
import IconCollect from "@/components/icons/IconCollect.vue";
import IconUserCollect from "@/components/icons/IconUserCollect.vue";
import { ref } from "vue";
import { useDebounceFn, useThrottleFn } from "@vueuse/core";
import { useUserStore } from "@/stores/userStores";

const emits = defineEmits(["clickMessage", "likeVideo", "collectionVideo", "followVideo"]);
const bar = ref(null);
const props = defineProps({
  // 评论区是否显示
  video: {
    type: Object,
    required: true,
  },
});

const userStore = useUserStore();

const clickMessage = (video) => {
  // 获取bar 父节点 的下一个兄弟元素
  const commentElement = bar.value.parentNode.nextElementSibling;
  console.log(bar.value.parentNode);
  console.log(bar.value.parentNode.nextElementSibling);
  emits("clickMessage", video.videoId, commentElement);
};

/**
 * 给视频点赞
 * @type {PromisifyFn<(function(*): void)|*>}
 */
const likeVideo = useThrottleFn((video) => {
  emits("likeVideo", video.videoId, video.isLike);
}, 500);

/**
 * 收藏视频
 * @param video
 */
const collectionVideo = useThrottleFn((video) => {
  emits("collectionVideo", video.videoId, video.isCollection);
}, 500);

/**
 * 关注用户
 */
const follow = useThrottleFn((video) => {
  // 如果是自己,则不进行任何操作
  if (video.userId === userStore.getUserInfo().id) {
    return;
  }
  emits("followVideo", video.videoId, video.userId);
}, 500);
</script>

<style scoped lang="less">
.bar {
  position: absolute;
  //left: calc(100vw - 250px);
  bottom: 10vw;
  right: 20px;
  display: flex;
  flex-direction: column;
  width: 50px;

  .item {
    color: #fff;
    height: 50px;
    width: 50px;
    margin-bottom: 30px;
  }
}

.icon-love {
  cursor: pointer;
}

.avatar {
  position: relative;

  :hover {
    // 放大1.2倍
    transform: scale(1.1);
    // 过渡
    transition: transform 0.2s;
  }
}
.add {
  position: absolute;
  bottom: 0px;
  right: 30%;
  width: 20px;
  height: 20px;
  border-radius: 50%;
  color: #fff;
  text-align: center;
  line-height: 20px;
  font-size: 16px;
  background-color: #fe2c5a;
  cursor: pointer;
  //悬浮放大,过渡
  :hover {
    transform: scale(1.4);
    transition: transform 0.2s;
  }
}
</style>
