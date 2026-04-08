<template>
  <div>
    <el-table :data="tableData.records">
      <el-table-column prop="videoDetail.title" label="视频标题" width="200">
        <template #default="scope">
          <el-text truncated>{{ scope.row.videoDetail.title }}</el-text>
        </template>
      </el-table-column>

      <el-table-column prop="userDetail.name" label="创作人" width="220" />
      <el-table-column prop="videoDetail.thumbnail" label="视频封面" width="220">
        <template #default="scope">
          <img :src="scope.row.videoDetail.thumbnail" alt="" style="width: 100px; height: 100px" />
        </template>
      </el-table-column>
      <el-table-column prop="videoDetail.createTime" label="创建时间" width="220" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button size="small" @click="openEditUser(scope.row.videoDetail.videoId)">修改</el-button>
          <el-button size="small" @click="deleted(scope.row.videoDetail.videoId)" type="danger">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination
      style="margin-bottom: 20px"
      background
      layout="prev, pager, next"
      :page-count="tableData.pages"
      v-model:current-page="tableData.page"
      @update:current-page="loadData"
    />

    <el-dialog
      :close-on-click-modal="false"
      :close-on-press-escape="false"
      v-model="editDialog"
      title="修改"
      width="30%"
      :before-close="resetForm"
    >
      <el-form :model="formData" label-width="120px">
        <el-form-item label="标题">
          <el-input v-model="formData.title" />
        </el-form-item>
        <el-form-item label="视频封面">
          <!--          <el-input v-model="formData.thumbnail" />-->

          <el-upload
            v-model:file-list="uploadList"
            :action="uploadUrl"
            :headers="{ token }"
            list-type="picture-card"
            :limit="1"
            :on-success="uploadSuccess"
          >
            <el-icon><Plus /></el-icon>
          </el-upload>
        </el-form-item>
        <el-form-item label="视频类型">
          <el-select v-model="formData.type">
            <el-option label="原创" :value="0" />
            <el-option label="转载" :value="1" />
          </el-select>
        </el-form-item>
        <el-form-item label="发布地址">
          <el-input v-model="formData.address" />
        </el-form-item>
        <el-form-item label="视频描述">
          <el-input v-model="formData.description" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="edit">更新</el-button>
          <el-button @click="resetForm">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <!--    <el-dialog>-->
    <!--      <div id=""></div>-->
    <!--    </el-dialog>-->
  </div>
</template>

<script setup>
import { Plus } from "@element-plus/icons-vue";
import { ElMessage, ElMessageBox } from "element-plus";
import { onMounted, reactive, ref } from "vue";
import { updateSort, getSortById, deleteSort } from "@/api/sort";
import { useUserStore } from "@/stores/userStores";
import { getVideoPage, searchVideoById ,deleteVideo,updateVideo} from "@/api/video";
const tableData = reactive({
  records: [],
  pages: 0,
  page: 1,
  size: 10,
});
const formData = ref({
  id: null,
  title: "",
  thumbnail: "",
  type: "",
  address: "",
  description: "",
});

const uploadUrl = import.meta.env.VITE_BASE_URL + "/file/uploadImage";
const uploadList = ref([]);
const uploadSuccess = (response, uploadFile, uploadFiles) => {
  if (response.success) {
    formData.value.thumbnail = response.data;
  }
};

const userStore = useUserStore();
const token = userStore.token;
const editDialog = ref(false);

const openEditUser = async (id) => {
  const res = await searchVideoById(id);
  if (res.success) {
    uploadList.value = [];
    formData.value.id = res.data.videoDetail.videoId;
    formData.value.title = res.data.videoDetail.title;
    formData.value.thumbnail = res.data.videoDetail.thumbnail;
    formData.value.type = res.data.videoDetail.type;
    formData.value.address = res.data.videoDetail.address;
    formData.value.description = res.data.videoDetail.description;
    uploadList.value = [{ url: res.data.videoDetail.thumbnail }];
    editDialog.value = true;
  } else {
    ElMessage.error(res.msg);
  }
};
const edit = async () => {
  const res = await updateVideo(formData.value);
  if (res.success) {
    ElMessage.success("修改成功");
  } else {
    ElMessage.error(res.msg);
  }
  editDialog.value = false;
  resetForm();
  loadData();
};

const deleted = async (id) => {
  ElMessageBox.confirm("确认要删除该视频?", "Warning", {
    confirmButtonText: "确认",
    cancelButtonText: "取消",
    type: "warning",
  }).then(async () => {
    const res = await deleteVideo(id);
    if (res.success) {
      ElMessage.success("删除完成");
    } else {
      ElMessage.error(res.msg);
    }
    loadData();
  });
};
const resetForm = () => {
  if (editDialog.value) {
    editDialog.value = false;
  }
  formData.value.id = null;
  formData.value.title = "";
  formData.value.thumbnail = "";
  formData.value.type = 0;
  formData.value.address = "";
  formData.value.description = "";
  uploadList.value = [];
};

const loadData = async () => {
  const res = await getVideoPage(tableData.page, tableData.size);
  if (res.success) {
    tableData.records = res.data.list;
    tableData.page = res.data.pageNum;
    tableData.pages = res.data.pages;
  }
};

onMounted(() => {
  loadData();
});
</script>

<style scoped></style>
