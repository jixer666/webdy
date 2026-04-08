<template>
  <div>
    <div class="card-list min-h-screen" v-loading="tableData.loading">
      <video-card v-for="(item, index) in tableData.records" :key="index" :video="item"></video-card>
    </div>
  </div>
</template>

<script setup>
import VideoCard from "@/components/video-card/video-card.vue";
import { computed, onMounted, reactive, ref, watch } from "vue";
import { getSortVideos } from "@/api/sort";
import { useRoute } from "vue-router";

const route = useRoute();
const tableData = reactive({
  records: [],
  pages: 0,
  page: 0,
  size: 18,
  hasNextPage: true,
  loading: false,
});
const page = async () => {
  tableData.records = [];
  tableData.loading = true;
  const res = await getSortVideos(route.query.sortId);
  tableData.records = res.data.list;
  tableData.page = res.data.pageNum;
  tableData.pages = res.data.pages;
  tableData.size = res.data.pageSize;
  tableData.hasNextPage = res.data.hasNextPage;
  tableData.loading = false;
};

onMounted(() => {
  page();
  // 监听路由变化
  watch(
    () => route.query.sortId,
    () => {
      page();
    },
  );
});
</script>

<style scoped lang="less">
.card-list {
  display: flex;
  flex-wrap: wrap;
}
/deep/ .el-divider__text {
  background-color: #252632 !important;
}
</style>
