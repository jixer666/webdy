<template>
  <div class="">
    <div class="flex flex-wrap">
      <video-desc-card
        v-for="(item, index) in tableData.records"
        :key="index"
        :video="item"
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
import { useRoute } from "vue-router";
import { getSelfCollect, getSelfLike } from "@/api/video";
const tableData = reactive({
  records: [],
  pages: 0,
  page: 1,
  size: 10,
});

const route = useRoute();

const page = async () => {
  const res = await getSelfCollect(tableData.page, tableData.size);
  tableData.records = res.data.list;
  tableData.page = res.data.pageNum;
  tableData.pages = res.data.pages;
  tableData.size = res.data.pageSize;
};

onMounted(() => {
  page();
});
</script>

<style scoped></style>
