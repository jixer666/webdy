<template>
  <div class="flex flex-wrap">
    <video-desc-card v-for="item in videos" :video="item" :key="item" />
  </div>
</template>

<script setup>
import VideoDescCard from "@/components/video-card/video-desc-card.vue";
import { onMounted } from "vue";
const props = defineProps({
  videos: {
    type: Array,
    default: [],
  },
});
onMounted(() => {});
</script>

<style scoped></style>
