<template>
  <div>
    <video-list ref="videoContainer" :videos="tableData.list"></video-list>
  </div>
</template>

<script setup>
import VideoList from "@/components/video/video-list.vue";
import { onBeforeMount, onMounted, reactive, ref } from "vue";
import { getMyFollowing, getRecommentPage } from "@/api/video";

const videoContainer = ref();
const tableData = reactive({
  list: [],
});

const page = async () => {
  const res = await getMyFollowing();
  const mapList = res.data.map((item) => {
    return {
      ...item.lcczDetail,
      ...item.userDetail,
      ...item.videoDetail,
      isFollow: true,
    };
  });
  tableData.list = mapList;
  videoContainer.value.addVideo(mapList);
};

onMounted(() => {
  page();
});
</script>

<style scoped></style>
