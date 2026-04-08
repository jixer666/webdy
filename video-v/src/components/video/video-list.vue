<template>
  <swiper
    @swiper="setControlledSwiper"
    :direction="'vertical'"
    :slidesPerView="1"
    :spaceBetween="30"
    :mousewheel="true"
    :keyboard="{ enabled: true, onlyInViewport: true, pageUpDown: true }"
    :observer="true"
    :observe-slide-children="true"
    @slideChangeTransitionEnd="slideChangeTransitionEnd"
    :modules="modules"
    :allow-slide-next="allowSlide"
    :allow-slide-prev="allowSlide"
    :allow-touch-move="allowSlide"
    :no-swiping-class="'comment-container'"
    :no-swiping="true"
    class="mySwiper"
  >
    <swiper-slide v-for="(video, index) in videos" :key="index">
      <div style="position: relative; display: flex" :class="['video-item']">
        <div style="height: 100%; width: 100%; position: relative" :id="video.videoId"></div>
        <video-bar
          :id="`bar-${video.videoId}`"
          @click-message="clickMessage"
          @like-video="likeVideoFun"
          @collection-video="collectionVideo"
          @follow-video="followVideo"
          :video="video"
        ></video-bar>
        <div :id="`videoTitle-${video.videoId}`" class="text-white text-[20px] absolute left-[20px] bottom-[4rem]">
          <div class="mb-2">@{{ video.name }}</div>
          <div>{{ video.title }}</div>
        </div>
        <video-comment
          @mouseenter="commentMouseenter(false)"
          @mouseleave="commentMouseenter(true)"
          @update-comment-count="updateCommentCount"
          @update-video="updateVideo"
          :videoId="video.videoId"
          :user-id="video.userId"
          v-if="messageShow === video.videoId"
          :class="['animate__animated', { animate__slideInRight: messageShow === video.videoId }]"
        />
      </div>
    </swiper-slide>
  </swiper>
</template>
<script setup>
import { Swiper, SwiperSlide } from "swiper/vue";
import "swiper/css";
import "swiper/css/pagination";
import "./style.css";

// import required modules
import { Mousewheel, Pagination, Keyboard } from "swiper";
import DPlayer from "dplayer";
import { nextTick, onMounted, ref } from "vue";
import VideoBar from "@/components/video/video-bar.vue";
import VideoComment from "@/components/video/video-comment.vue";
import { animateCSS } from "@/utils/animateCSS";
import { addCollection, likeVideo, unCollection, unFollow, unLikeVideo, userFollow } from "@/api/user";
import { getListAllComments } from "@/api/comment";
import { useUserStore } from "@/stores/userStores";
import { searchVideoById } from "@/api/video";
import { addHistory } from "@/api/history";

const userStore = useUserStore();
const modules = [Mousewheel, Pagination, Keyboard];

const emits = defineEmits(["get-page"]);

// 存放视频的数组
const videos = ref([]);
// 存放dplayer实例的数组
const dPlayerRef = [];
// swiper的实例
const swiperRef = ref();

//  swiper 的实例set方法
const setControlledSwiper = (swiper) => {
  swiperRef.value = swiper;
};
// 是否允许滑动
const allowSlide = ref(true);

// 当鼠标进入comment-container时，不允许滑动
const commentMouseenter = (flag) => {
  allowSlide.value = flag;
};

// 添加视频
const addVideo = (videoList) => {
  videos.value.push(...videoList);
  nextTick(() => {
    for (let i = 0; i < videoList.length; i++) {
      const video = videoList[i];
      const player = new DPlayer({
        container: document.getElementById(video.videoId),
        video: {
          url: video.url,
        },
        loop: true,
      });
      dPlayerRef.push(player);
      // 将video-bar添加到dplayer的container中
      let querySelector = document.querySelector(`#bar-${video.videoId}`);
      player.container.appendChild(querySelector);

      const videoTitle = document.querySelector(`#videoTitle-${video.videoId}`);
      player.container.appendChild(videoTitle);
    }
  });
};

let time = 0;
let timer = null; // 定时器
let activeVideoIndex = 0; // 当前播放的视频的索引
// 当过渡动画结束时
const slideChangeTransitionEnd = ({ activeIndex }) => {
  //当视频还有3个的时候，加载下一页
  if (activeIndex >= videos.value.length - 3) {
    emits("get-page");
  }
  activeVideoIndex = activeIndex;
  dPlayerRef[activeIndex].play();
  const element = videos.value[activeIndex];
  console.log(element);
  // 添加历史记录
  addHistory(element.videoId, userStore.getUserInfo().id)
    .then((res) => {
      console.log(res);
    })
    .catch((err) => {
      console.log(err);
    });
  // 开始计时
  // console.log(dPlayerRef[activeIndex]);
  // console.log(swiperRef.value);
  // console.log("slideChangeTransitionEnd", activeIndex);
};

// 当过渡动画开始时
const slideChangeTransitionStart = ({ activeIndex }) => {
  // console.log("slideChangeTransitionStart", activeIndex);
};

//  点击video-bar时，显示video-comment
const messageShow = ref();

// 点击video-bar时，显示video-comment
const clickMessage = (video, commentElement) => {
  if (messageShow.value === video) {
    // 当前评论区已经打开了,需要关闭
    commentElement.classList.remove("animate__slideInRight");
    commentElement.style.setProperty("--animate-duration", "0.3s");
    // 当commentElement slideOutRight动画结束后，将messageShow置为null
    animateCSS(commentElement, "slideOutRight").then(() => {
      messageShow.value = null;
    });
  } else {
    messageShow.value = video;
  }
};

/**
 * 用户点赞或取消点赞
 * @param videoId
 * @param isLike
 * @returns {Promise<void>}
 */
const likeVideoFun = async (videoId, isLike) => {
  const findVideo = videos.value.find((item) => item.videoId === videoId);
  if (isLike) {
    // 当前是喜欢,则删除喜欢
    const res = await unLikeVideo(videoId);
    findVideo.isLike = false;
    findVideo.likeCount--;
  } else {
    // 当前不是喜欢,则添加喜欢
    const res = await likeVideo(videoId);
    findVideo.isLike = true;
    findVideo.likeCount++;
  }
};

/**
 * 用户收藏或取消收藏
 * @param videoId
 * @param isCollection
 * @returns {Promise<void>}
 */
const collectionVideo = async (videoId, isCollection) => {
  const findVideo = videos.value.find((item) => item.videoId === videoId);
  // 如果已经收藏,则取消收藏,否则添加收藏
  if (isCollection) {
    // 当前是收藏,则删除收藏
    await unCollection(videoId);
    findVideo.isCollection = false;
    findVideo.collectionCount--;
  } else {
    // 当前不是收藏,则添加收藏
    await addCollection(videoId);
    findVideo.isCollection = true;
    findVideo.collectionCount++;
  }
};

/**
 * 用户
 * @param videoId 视频id
 * @param userId 视频作者的id
 */
const followVideo = async (videoId, userId) => {
  const res = await userFollow(userId);
  // 把该视频的作者视频全部进行关注或取消关注
  videos.value.forEach((item) => {
    if (item.userId === userId) {
      item.isFollow = true;
    }
  });
};

const updateCommentCount = (videoId) => {
  const findVideo = videos.value.find((item) => item.videoId === videoId);
  findVideo.commentCount++;
};

/**
 * 切换当前视频
 */
const updateVideo = async (videoId) => {
  // 根据视频id 切换当前视频信息
  const activeIndex = swiperRef.value.activeIndex;
  const playerRefElement = dPlayerRef[activeIndex];
  const res = await searchVideoById(videoId);

  videos.value[activeIndex] = { ...res.data.userDetail, ...res.data.videoDetail, ...res.data.lcczDetail };
  messageShow.value = videos.value[activeIndex].videoId;
  playerRefElement.switchVideo({
    url: videos.value[activeIndex].url,
  });
  // 添加历史记录
  addHistory(videoId, userStore.getUserInfo().id)
    .then((res) => {
      console.log(res);
    })
    .catch((err) => {
      console.log(err);
    });
};

/**
 * 暴露给父组件的方法
 */
defineExpose({
  addVideo,
});

onMounted(() => {});
</script>
