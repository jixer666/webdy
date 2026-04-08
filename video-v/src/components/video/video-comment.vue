<template>
  <div class="comment-container">
    <div class="flex justify-between p-3">
      <div class="flex">
        <div :class="['pr-5', 'cursor-pointer', 'text-gray-300', { '!text-[#020617]': showTab }]" @click="showTab = true">TA的作品</div>
        <div :class="['pr-5', 'cursor-pointer', 'text-gray-300', { '!text-[#020617]': !showTab }]" @click="showTab = false">评论区</div>
      </div>
    </div>
    <user-video v-show="showTab" :video-id="videoId" @update-video="updateVideo" :user-id="userId" />
    <comment v-if="!showTab" @update-comment-count="emits('updateCommentCount', videoId)" :video-id="videoId" />
  </div>
</template>

<script setup>
import { useUserStore } from "@/stores/userStores";
import Comment from "@/components/video/comment.vue";
import { onBeforeMount, ref } from "vue";
import UserVideo from "@/components/video/user-video.vue";
import { getOtherSelf } from "@/api/user";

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
const showTab = ref(true);

const emits = defineEmits(["updateCommentCount", "updateVideo"]);
const updateVideo = (videoId) => {
  emits("updateVideo", videoId);
};
const userStore = useUserStore();
onBeforeMount(() => {
  // getOtherSelf(props.userId).then((res) => {
  //   userVideoList.value= res.data.videoIndexVoList;
  // });
});
</script>

<style scoped lang="less">
.comment-container {
  width: 30vw;
  height: 100%;
  //background-color: #FE2C5A;
  position: relative;
  background: linear-gradient(to bottom, #fff, #ccc);
}
</style>
