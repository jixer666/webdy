<template>
  <div class="card cursor-pointer" @click="showVideo = true">
    <div class="card-cover">
      <el-image class="cover-image" style="width: 100%; height: 100%" :src="video.videoDetail.thumbnail" fit="cover" />
      <div class="cover-overlay">
        <div class="play-icon">
          <svg viewBox="0 0 24 24" width="40" height="40" fill="white">
            <path d="M8 5v14l11-7z"/>
          </svg>
        </div>
      </div>
    </div>
    <div class="card-bottom">
      <div class="describe">{{ video.videoDetail.title }}</div>
      <div class="card-info">
        <div class="author" @click.stop="checkUserInfo(video.userDetail.userId)">
          <el-avatar :size="24" :src="video.userDetail.avatar" />
          <span class="author-name">@ {{ video.userDetail.name }}</span>
        </div>
      </div>
    </div>
    <Teleport to="body">
      <video-full v-if="showVideo" :video-id="video.videoDetail.videoId" @close-video="showVideo = false" />
    </Teleport>
  </div>
</template>

<script setup>
import VideoFull from "@/components/video/video-full.vue";
import { ref } from "vue";
import { useRouter } from "vue-router";
const showVideo = ref(false);

defineProps({
  video: {
    type: Object,
    default: {
      id: "",
      thumbnail: "", //封面链接
      title: "",
      likeCount: 0,
      time: 0,
      userId: null,
    },
  },
});
const router = useRouter();
const checkUserInfo = (userId) => {
  router.push({ path: "/me", query: { userId: userId } });
};
</script>

<style scoped lang="less">
.card {
  width: 250px;
  height: 300px;
  background-color: #1a1a2e;
  border-radius: 12px;
  overflow: hidden;
  margin: 10px;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.3);
  
  &:hover {
    transform: translateY(-8px);
    box-shadow: 0 12px 30px rgba(99, 102, 241, 0.3);
    
    .cover-overlay {
      opacity: 1;
    }
    
    .cover-image {
      transform: scale(1.05);
    }
  }
}

.card-cover {
  width: 100%;
  height: 180px;
  position: relative;
  overflow: hidden;
}

.cover-image {
  width: 100%;
  height: 100%;
  transition: transform 0.4s ease;
}

.cover-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.4);
  display: flex;
  justify-content: center;
  align-items: center;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.play-icon {
  width: 60px;
  height: 60px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  backdrop-filter: blur(4px);
  transition: all 0.3s ease;
  
  svg {
    margin-left: 4px;
  }
  
  &:hover {
    background: rgba(99, 102, 241, 0.8);
    transform: scale(1.1);
  }
}

.card-bottom {
  height: 120px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  background: linear-gradient(180deg, #1a1a2e 0%, #16213e 100%);
  padding: 12px 16px;
  
  .describe {
    color: rgba(255, 255, 255, 0.95);
    font-weight: 500;
    font-size: 15px;
    line-height: 1.4;
    font-family: "Microsoft YaHei", serif;
    word-break: break-all;
    overflow: hidden;
    display: -webkit-box;
    -webkit-line-clamp: 2;
    -webkit-box-orient: vertical;
  }
  
  .card-info {
    display: flex;
    align-items: center;
    justify-content: space-between;
  }
  
  .author {
    display: flex;
    align-items: center;
    gap: 8px;
    cursor: pointer;
    transition: all 0.2s ease;
    
    &:hover {
      .author-name {
        color: #818cf8;
      }
    }
  }
  
  .author-name {
    color: rgba(255, 255, 255, 0.5);
    font-size: 13px;
    transition: color 0.2s ease;
  }
}
</style>
