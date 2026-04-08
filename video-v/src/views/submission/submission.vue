<template>
  <div class="h-[90vh] text-white w-1/2 ml-auto mr-auto">
    <div>投稿标题</div>
    <div>
      <el-input v-model="video.title" />
    </div>

    <div class="mt-4">
      <div>发布地址</div>
      <el-input v-model="video.address" />
    </div>
    <div class="mt-4">
      <div>上传视频</div>
      <el-upload
        class="upload-demo"
        drag
        accept="video/mp4"
        :action="uploadVideoUrl"
        :headers="{ token }"
        :on-success="uploadVideoSuccess"
        :limit="1"
      >
        <el-icon class="el-icon--upload">
          <upload-filled />
        </el-icon>
        <div class="el-upload__text">将文件拖到此处或 <em>点击上传</em></div>
        <template #tip>
          <div class="el-upload__tip">大小小于20mb的mp4文件</div>
        </template>
      </el-upload>
      <span> 上传封面 </span>
      <el-upload
        :action="uploadImageUrl"
        :on-success="uploadImageSuccess"
        list-type="picture-card"
        :limit="1"
        :headers="{ token }"
        :accept="'image/*'"
      >
        <el-icon>
          <Plus />
        </el-icon>

        <template #file="{ file }">
          <div>
            <img
              class="el-upload-list__item-thumbnail"
              :src="file.url"
              alt=""
            />
          </div>
        </template>
      </el-upload>
      <div class="mt-5">
        <div>选择视频分类</div>
        <el-select
          v-model="video.sortId"
          placeholder="Select"
          size="large"
          filterable
        >
          <el-option
            v-for="item in sortList"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </div>
      <div class="mt-5">
        <div>视频类型</div>
        <el-switch
          v-model="video.type"
          :active-value="1"
          :inactive-value="0"
          active-text="转载"
          inactive-text="原创"
        />
      </div>
      <div class="mt-5">
        <div>视频简介</div>
        <el-input type="textarea" v-model="video.description" />
      </div>
      <div class="mt-5">
        <el-button type="primary" @click="upload">提交</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { UploadFilled, Plus } from "@element-plus/icons-vue";
import { onMounted, reactive } from "vue";
import { uploadVideo } from "@/api/video";
import { getAllSort } from "@/api/sort";
import { ElMessage } from "element-plus";
import { useRouter } from "vue-router";
import { useUserStore } from "@/stores/userStores";

const uploadVideoUrl = "http://127.0.0.1:9091/file/uploadvideo";
const uploadImageUrl = "http://127.0.0.1:9091/file/uploadImage";
const userStore = useUserStore();
const token = userStore.getToken();
const router = useRouter();
const video = reactive({
  address: "",
  description: "",
  sortId: null,
  thumbnail: "",
  time: "",
  title: "",
  type: 0,
  url: "",
  userId: 0,
});
const sortList = reactive([]);

/**
 * 用户上传视频
 * @returns {Promise<void>}
 */
const upload = async () => {
  if (video.title === "") {
    ElMessage.error("标题不能为空");
    return;
  }
  if (video.address === "") {
    ElMessage.error("地址不能为空");
    return;
  }
  if (video.url === "") {
    ElMessage.error("视频地址不能为空");
    return;
  }
  if (video.thumbnail === "") {
    ElMessage.error("封面不能为空");
    return;
  }
  if (video.sortId === null) {
    ElMessage.error("分类不能为空");
    return;
  }
  if (video.description === "") {
    ElMessage.error("简介不能为空");
    return;
  }
  const res = await uploadVideo(video);
  ElMessage.success({ message: "上传成功" });
  await router.push({ path: "/me", query: { tab: "works" } });
};

/**
 * 上传视频
 * @param response
 */
const uploadVideoSuccess = (response) => {
  if (response.code === 200) {
    video.url = response.data.address;
    video.time = response.data.time;
  } else {
    ElMessage.error(response.message);
  }
};

/**
 * 上传封面
 * @param response
 */
const uploadImageSuccess = (response) => {
  debugger;
  if (response.code === 200) {
    video.thumbnail = response.data;
  } else {
    ElMessage.error(response.message);
  }
};

onMounted(() => {
  getAllSort().then((res) => {
    let map = res.data.map((item) => {
      return {
        value: item.id,
        label: item.name,
      };
    });
    sortList.push(...map);
  });
});
</script>

<style scoped></style>
