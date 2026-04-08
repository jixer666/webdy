<template>
  <div>
    <div>
      <el-button @click="addDialog = true">添加分类</el-button>
    </div>
    <el-table :data="tableData.records">
      <el-table-column prop="name" label="分类名称"  />
      <el-table-column prop="introduction" label="分类的描述" />
      <el-table-column label="操作">
        <template #default="scope">
          <el-button size="small" @click="openEditUser(scope.row.id)"
            >修改</el-button
          >
          <el-button size="small" @click="deleted(scope.row.id)" type="danger"
            >删除</el-button
          >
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
        <el-form-item label="分类名称">
          <el-input v-model="formData.name" />
        </el-form-item>
        <el-form-item label="分类描述">
          <el-input v-model="formData.introduction" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="edit">更新</el-button>
          <el-button @click="resetForm">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <el-dialog
      :close-on-click-modal="false"
      :close-on-press-escape="false"
      v-model="addDialog"
      title="新增分类"
      width="30%"
      :before-close="resetForm"
    >
      <el-form :model="formData" label-width="120px">
        <el-form-item label="分类名称">
          <el-input v-model="formData.name" />
        </el-form-item>
        <el-form-item label="分类描述">
          <el-input v-model="formData.introduction" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="add">新增</el-button>
          <el-button @click="resetForm">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>

<script setup>
import { Plus } from "@element-plus/icons-vue";
import { ElMessage, ElMessageBox } from "element-plus";
import { onMounted, reactive, ref } from "vue";
import {
  getSortByPage,
  updateSort,
  addSort,
  getSortById,
  deleteSort,
} from "@/api/sort";
import { useUserStore } from "@/stores/userStores";
const tableData = reactive({
  records: [],
  pages: 0,
  page: 1,
  size: 10,
});
const formData = ref({});

const userStore = useUserStore();
const token = userStore.token;
const editDialog = ref(false);
const addDialog = ref(false);

const openEditUser = async (id) => {
  const res = await getSortById(id);
  if (res.success) {
    formData.value = res.data;
    editDialog.value = true;
  } else {
    ElMessage.error(res.msg);
  }
};
const edit = async () => {
  const res = await updateSort(formData.value);
  if (res.success) {
    ElMessage.success("修改成功");
  } else {
    ElMessage.error(res.msg);
  }
  editDialog.value = false;
  resetForm();
  loadData();
};

const add = async () => {
  const res = await addSort(formData.value);
  if (res.success) {
    ElMessage.success("添加成功");
  } else {
    ElMessage.error(res.msg);
  }
  addDialog.value = false;
  resetForm();
  loadData();
};
const deleted = async (id) => {
  ElMessageBox.confirm("确认要删除该分类?", "Warning", {
    confirmButtonText: "确认",
    cancelButtonText: "取消",
    type: "warning",
  }).then(async () => {
    const res = await deleteSort(id);
    if (res.success) {
      ElMessage.success("删除完成");
    } else {
      ElMessage.error(res.msg);
    }
    loadData();
  });
};
const resetForm = () => {
  if (addDialog.value) {
    addDialog.value = false;
  }
  if (editDialog.value) {
    editDialog.value = false;
  }
  formData.value = {};
};

const loadData = async () => {
  const res = await getSortByPage(tableData.page, tableData.size);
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
