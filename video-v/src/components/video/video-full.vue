<template>
  <div class="fixed inset-0 z-[9999] flex flex-col" style="width: 100vw; height: 100vh; background: #000;">
    <div style="height: 100%; width: 100%; position: relative" id="videoId"></div>
    <video-bar
      id="bar"
      @click-message="clickMessage"
      @like-video="likeVideoFun"
      @collection-video="collectionVideo"
      @follow-video="followVideo"
      :video="video"
    ></video-bar>
    <div id="videoTitle" class="text-white text-[20px] absolute left-[20px] bottom-[4rem]">
      <div class="mb-2">@{{ video.name }}</div>
      <div>{{ video.title }}</div>
    </div>
    <video-comment
      @update-comment-count="updateCommentCount"
      :video-id="video.videoId"
      @update-video="updateVideo"
      v-if="messageShow"
      :class="['animate__animated', { animate__slideInRight: messageShow }]"
      :user-id="video.userId"
    />
    <div
      class="absolute top-[20px] text-2xl left-[20px] w-[35px] h-[35px] bg-[#F9FAFB] rounded-full flex justify-center items-center"
      id="close"
      @click.stop="closeVideo"
    >
      x
    </div>
  </div>
</template>

<script setup>
import { nextTick, onMounted, reactive, ref } from "vue";
import VideoComment from "@/components/video/video-comment.vue";
import VideoBar from "@/components/video/video-bar.vue";
import { animateCSS } from "@/utils/animateCSS";
import { addCollection, likeVideo, unCollection, unLikeVideo, userFollow } from "@/api/user";
import { searchVideoById } from "@/api/video";
import { Message } from "@element-plus/icons-vue";
import DPlayer from "dplayer";
import { addHistory } from "@/api/history";
import { useUserStore } from "@/stores/userStores";

const emits = defineEmits(["closeVideo"]);

const messageShow = ref(false);
const video = ref({});

const clickMessage = (video, commentElement) => {
  if (messageShow.value) {
    // 当前评论区已经打开了,需要关闭
    commentElement.classList.remove("animate__slideInRight");
    commentElement.style.setProperty("--animate-duration", "0.3s");
    // 当commentElement slideOutRight动画结束后，将messageShow置为null
    animateCSS(commentElement, "slideOutRight").then(() => {
      messageShow.value = false;
    });
  } else {
    messageShow.value = true;
  }
};

/**
 * 用户点赞或取消点赞
 * @param videoId
 * @param isLike
 * @returns {Promise<void>}
 */
const likeVideoFun = async (videoId, isLike) => {
  if (isLike) {
    // 当前是喜欢,则删除喜欢
    const res = await unLikeVideo(videoId);
    video.value.isLike = false;
    video.value.likeCount--;
  } else {
    // 当前不是喜欢,则添加喜欢
    const res = await likeVideo(videoId);
    video.value.isLike = true;
    video.value.likeCount++;
  }
};

/**
 * 用户收藏或取消收藏
 * @param videoId
 * @param isCollection
 * @returns {Promise<void>}
 */
const collectionVideo = async (videoId, isCollection) => {
  // 如果已经收藏,则取消收藏,否则添加收藏
  if (isCollection) {
    // 当前是收藏,则删除收藏
    await unCollection(videoId);
    video.value.isCollection = false;
    video.value.collectionCount--;
  } else {
    // 当前不是收藏,则添加收藏
    await addCollection(videoId);
    video.value.isCollection = true;
    video.value.collectionCount++;
  }
};

/**
 * 用户
 * @param videoId 视频id
 * @param userId 视频作者的id
 */
const followVideo = async (videoId, userId) => {
  const res = await userFollow(userId);
  video.value.isFollow = true;
};

const props = defineProps({
  videoId: {
    type: Number,
    required: true,
  },
});

const closeVideo = () => {
  emits("closeVideo");
};
const player = ref(null);
onMounted(() => {
  player.value = new DPlayer({
    container: document.getElementById("videoId"),
    video: {
      url: video.url,
    },
    loop: true,
  });

  let querySelector = document.querySelector("#bar");
  player.value.container.appendChild(querySelector);

  const videoTitle = document.querySelector("#videoTitle");
  player.value.container.appendChild(videoTitle);

  const close = document.querySelector("#close");
  player.value.container.appendChild(close);

  searchVideoById(props.videoId).then((res) => {
    if (res.data) {
      video.value = { ...res.data.lcczDetail, ...res.data.userDetail, ...res.data.videoDetail };
      player.value.switchVideo({ url: video.value.url });
      // 添加历史记录
      addHistory(video.value.videoId, userStore.getUserInfo().id)
        .then((res) => {
          console.log(res);
        })
        .catch((err) => {
          console.log(err);
        });
    } else {
      Message.error("视频不存在");
    }
  });
});

const updateCommentCount = () => {
  video.value.commentCount++;
};

const userStore = useUserStore();
const updateVideo = async (videoId) => {
  const res = await searchVideoById(videoId);
  if (res.data) {
    video.value = { ...res.data.lcczDetail, ...res.data.userDetail, ...res.data.videoDetail };
    player.value.switchVideo({ url: video.value.url });

    // 添加历史记录
    addHistory(videoId, userStore.getUserInfo().id)
      .then((res) => {
        console.log(res);
      })
      .catch((err) => {
        console.log(err);
      });
  } else {
    Message.error("视频不存在");
  }
};
</script>

<style scoped></style>
