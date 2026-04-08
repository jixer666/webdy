<template>
  <div class="home-container">
    <div
      class="card-list"
      v-infinite-scroll="page"
      :infinite-scroll-disabled="disabled"
    >
      <video-card
        v-for="(item, index) in tableData.records"
        :key="index"
        :video="item"
      ></video-card>
    </div>
    <div class="loading-container">
      <p class="loading-text" v-if="loading">
        <span class="loading-dot"></span>
        <span class="loading-dot"></span>
        <span class="loading-dot"></span>
        正在加载...
      </p>
      <p class="end-text" v-if="!tableData.hasNextPage">
        <span class="end-line"></span>
        <span class="end-message">没有更多内容了</span>
        <span class="end-line"></span>
      </p>
    </div>
  </div>
</template>

<script setup>
import VideoCard from "@/components/video-card/video-card.vue";
import { computed, onMounted, reactive, ref } from "vue";
import { getVideoPage } from "@/api/video";

const tableData = reactive({
  records: [],
  pages: 0,
  page: 0,
  size: 18,
  hasNextPage: true,
});
const loading = ref(false);
const disabled = computed(() => loading.value || !tableData.hasNextPage);
const page = async () => {
  loading.value = true;
  const res = await getVideoPage(tableData.page + 1, tableData.size);
  tableData.records.push(...res.data.list);
  tableData.page = res.data.pageNum;
  tableData.pages = res.data.pages;
  tableData.size = res.data.pageSize;
  tableData.hasNextPage = res.data.hasNextPage;
  loading.value = false;
};

onMounted(() => {
  console.log("home");
  page();
});
</script>

<style scoped lang="less">
.home-container {
  min-height: 100vh;
  padding: 20px;
}

.card-list {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  justify-content: flex-start;
}

.loading-container {
  width: 100%;
  padding: 30px 0;
  display: flex;
  justify-content: center;
}

.loading-text {
  display: flex;
  align-items: center;
  gap: 6px;
  color: rgba(255, 255, 255, 0.6);
  font-size: 14px;
  
  .loading-dot {
    width: 8px;
    height: 8px;
    background: #6366f1;
    border-radius: 50%;
    animation: loadingBounce 1.4s infinite ease-in-out both;
    
    &:nth-child(1) {
      animation-delay: -0.32s;
    }
    
    &:nth-child(2) {
      animation-delay: -0.16s;
    }
  }
}

@keyframes loadingBounce {
  0%, 80%, 100% {
    transform: scale(0);
  }
  40% {
    transform: scale(1);
  }
}

.end-text {
  display: flex;
  align-items: center;
  gap: 16px;
  color: rgba(255, 255, 255, 0.4);
  font-size: 13px;
  
  .end-line {
    width: 60px;
    height: 1px;
    background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.2), transparent);
  }
  
  .end-message {
    white-space: nowrap;
  }
}
</style>
