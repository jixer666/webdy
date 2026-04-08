<template>
  <div class="home">
    <video-menu />
    <div style="height: 100%; width: 100%; margin-left: 170px">
      <video-header />
      <div class="content">
        <router-view></router-view>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRoute } from "vue-router";
import VideoHeader from "@/components/header/video-header.vue";
import VideoMenu from "@/components/menu/video-menu.vue";

const route = useRoute();
</script>

<style scoped lang="less">
.home {
  display: flex;
  height: 100%;
  width: 100%;
  background-color: #252632;
}

.content {
  margin: 10vh 20px 0;
}
</style>
