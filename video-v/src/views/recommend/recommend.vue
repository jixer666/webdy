<template>
  <div>
    <video-list
      ref="videoContainer"
      :videos="tableData.list"
      @getPage="page"
    ></video-list>
  </div>
</template>

<script setup>
import VideoList from "@/components/video/video-list.vue";
import { onBeforeMount, onMounted, reactive, ref } from "vue";
import { getRecommentPage } from "@/api/video";

const videoContainer = ref();
const tableData = reactive({
  list: [],
  count: 5,
  leaveCount: 1,
});

const page = async () => {
  if (tableData.leaveCount <= 0) {
    return;
  }
  const res = await getRecommentPage(tableData.count);
  // tableData.list 根据videoId 去重
  const filterList = res.data.list.filter((item) => {
    return !tableData.list.some((item2) => {
      return item.videoId === item2.videoId;
    });
  });
  console.log(filterList.length, res.data.list.length);
  tableData.list.push(...filterList);
  tableData.leaveCount = res.data.leaveCount;
  tableData.count = res.data.count;
  videoContainer.value.addVideo(filterList);
};

onMounted(() => {
  page();
});
</script>

<style scoped></style>
