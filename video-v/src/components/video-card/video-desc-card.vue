<template>
  <div class="video-card">
    <div class="card-content cursor-pointer" @click="showVideo = true">
      <div class="card-cover rounded-lg overflow-hidden relative">
        <el-image
          style="width: 100%; height: 100%"
          class="cover-image"
          :src="video.thumbnail"
          fit="cover"
        />
        <div class="cover-overlay">
          <div class="play-icon">
            <svg viewBox="0 0 24 24" width="32" height="32" fill="white">
              <path d="M8 5v14l11-7z"/>
            </svg>
          </div>
        </div>
        <div class="video-info">
          <div class="like-count">
            <svg viewBox="0 0 24 24" width="16" height="16" fill="white">
              <path d="M12 21.35l-1.45-1.32C5.4 15.36 2 12.28 2 8.5 2 5.42 4.42 3 7.5 3c1.74 0 3.41.81 4.5 2.09C13.09 3.81 14.76 3 16.5 3 19.58 3 22 5.42 22 8.5c0 3.78-3.4 6.86-8.55 11.54L12 21.35z"/>
            </svg>
            {{ video.likeCount }}
          </div>
        </div>
      </div>
      <div class="card-info">
        <div class="video-title">{{ video.description ?? video.title }}</div>
      </div>
    </div>
    <Teleport to="body">
      <video-full v-if="showVideo" :video-id="video.videoId" @close-video="showVideo = false" />
    </Teleport>
  </div>
</template>

<script setup>
import VideoFull from "@/components/video/video-full.vue";
import { ref } from "vue";
import { useRouter } from "vue-router";

defineProps({
  video: {
    type: Object,
    default: {
      id: "",
      thumbnail: "", //封面链接
      title: "",
      likeCount: 0,
      time: 0,
    },
  },
});
const showVideo = ref(false);

const router = useRouter();
</script>

<style scoped>
.video-card {
  width: 280px;
  margin: 12px;
  transition: all 0.3s ease;
  
  &:hover {
    transform: translateY(-8px);
  }
}

.card-content {
  background: rgba(255, 255, 255, 0.05);
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.3);
  transition: all 0.3s ease;
  backdrop-filter: blur(10px);
  
  &:hover {
    box-shadow: 0 12px 30px rgba(99, 102, 241, 0.3);
  }
}

.card-cover {
  position: relative;
  width: 100%;
  height: 160px;
  overflow: hidden;
}

.cover-image {
  width: 100%;
  height: 100%;
  transition: transform 0.4s ease;
}

.card-content:hover .cover-image {
  transform: scale(1.05);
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

.card-content:hover .cover-overlay {
  opacity: 1;
}

.play-icon {
  width: 56px;
  height: 56px;
  background: rgba(99, 102, 241, 0.8);
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  backdrop-filter: blur(4px);
  transition: all 0.3s ease;
  
  &:hover {
    background: rgba(99, 102, 241, 1);
    transform: scale(1.1);
  }
  
  svg {
    margin-left: 4px;
  }
}

.video-info {
  position: absolute;
  bottom: 8px;
  left: 12px;
  display: flex;
  align-items: center;
  gap: 4px;
  color: white;
  font-size: 12px;
  font-weight: 500;
  background: rgba(0, 0, 0, 0.6);
  padding: 4px 8px;
  border-radius: 12px;
  backdrop-filter: blur(4px);
}

.like-count {
  display: flex;
  align-items: center;
  gap: 4px;
}

.card-info {
  padding: 16px;
}

.video-title {
  color: rgba(255, 255, 255, 0.95);
  font-weight: 500;
  font-size: 14px;
  line-height: 1.4;
  word-break: break-all;
  overflow: hidden;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  transition: color 0.2s ease;
}

.card-content:hover .video-title {
  color: #818cf8;
}
</style>
