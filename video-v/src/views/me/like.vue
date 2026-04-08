<template>
  <div class="">
    <div class="flex flex-wrap">
      <video-desc-card
        v-for="(item, index) in tableData.records"
        :video="item"
        :key="index"
      />
    </div>

    <div>
      <el-pagination
        style="margin-bottom: 20px"
        background
        layout="prev, pager, next"
        :page-count="tableData.pages"
        v-model:current-page="tableData.page"
        @update:current-page="page"
      />
    </div>
  </div>
</template>

<script setup>
import VideoDescCard from "@/components/video-card/video-desc-card.vue";
import { onMounted, reactive, ref } from "vue";
import { getSelfLike } from "@/api/video";
import { useRoute } from "vue-router";
import { useUserStore } from "@/stores/userStores";

const tableData = reactive({
  records: [],
  pages: 0,
  page: 1,
  size: 10,
  userId: "",
});

const route = useRoute();

const page = async () => {
  const res = await getSelfLike(
    tableData.page,
    tableData.size,
    tableData.userId,
  );

  tableData.records = res.data.list;
  tableData.page = res.data.pageNum;
  tableData.pages = res.data.pages;
  tableData.size = res.data.pageSize;
};
const userStore = useUserStore();
onMounted(() => {
  if (route.query.userId) {
    tableData.userId = route.query.userId;
  } else {
    tableData.userId = userStore.getUserInfo().id;
  }
  page();
});
</script>

<style scoped></style>
