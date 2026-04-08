<template>
  <div>

    <div class="search-line">
      标题
      <el-input v-model="searchData.title.value" style="width: 80px; margin-right:30px; margin-left:10px"/>
      文章分类
      <el-select v-model="searchData.sort.value" placeholder="文章分类"
                 style="width: 120px; margin-right:30px; margin-left:10px">
        <el-option
            v-for="cat in categories"
            :label="cat.label"
            :value="cat.value"/>

      </el-select>

      作者
      <el-input v-model="searchData.author.value" style="width: 80px; margin-right:30px; margin-left:10px"/>


      <el-button type="primary" @click="loadData()">查询</el-button>
      <el-button type="warning" @click="clearnSearch()">重置</el-button>
      <el-button type="success" @click="addDialog = true">添加</el-button>
    </div>


    <div class="border w-full">
      <el-table :data="tableData.records">
        <!---------------------表单数据------------------------------->

        <el-table-column prop="title" label="标题"/>
        <el-table-column prop="sort" label="文章分类" width="250">
          <template #default="scope">
            <span>{{ getCategoryName(scope.row.sort) }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="author" label="作者" width="130"/>

        <el-table-column prop="createTime" label="创建时间" width="200"/>
        <!---------------------表单数据------------------------------->
        <el-table-column label="操作" width="140">
          <template #default="scope">

            <el-button size="small" @click="openEdit(scope.row.id)">修改</el-button>
            <el-button size="small" @click="deleted(scope.row.id)" type="danger">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <el-pagination
        style="margin-bottom: 20px"
        background
        layout="prev, pager, next"
        :page-count="tableData.pages"
        v-model:current-page="tableData.page"
        @update:current-page="loadData"
    />


    <!------------------详情弹窗--------------------------------->
    <el-dialog
        :close-on-click-modal="false"
        :close-on-press-escape="false"
        v-model="detailDialog"
        title="详情"
        width="50%"
        :before-close="resetForm"
    >
      <!--   -

      -->
      <el-button @click="resetForm">关闭</el-button>
    </el-dialog>

    <!------------------新增弹窗--------------------------------->
    <el-dialog
        :close-on-click-modal="false"
        :close-on-press-escape="false"
        v-model="addDialog"
        title="新增"
        width="70%"
        :before-close="resetForm"
    >
      <!------------------数据开始--------------------------------->
      <el-form :model="form" label-width="120px">
        <el-form-item label="标题">
          <el-input v-model="form.title" style="width: 100%"/>
        </el-form-item>
        <el-form-item label="文章分类">

          <el-select v-model="form.sort" placeholder="文章分类" style="width: 100%">
            <el-option
                v-for="cat in categories"
                :label="cat.label"
                :value="cat.value"/>
          </el-select>


        </el-form-item>
        <el-form-item label="图片">
          <ImgsUpload
              :fileList=imgList
              @changeImgList="changeImgList"
              :arrLength="1"
          />

        </el-form-item>

        <el-form-item label="文章简述">
          <textarea v-model="form.description" class="article-textarea"/>
        </el-form-item>

        <el-form-item label="文章内容">
          <textarea v-model="form.content" class="article-textarea"/>

        </el-form-item>


        <el-form-item label="作者">
          <el-input v-model="form.author" style="width: 100%"/>
        </el-form-item>

        <!------------------数据截止--------------------------------->
        <el-form-item>
          <el-button type="primary" @click="add">添加</el-button>
          <el-button @click="resetForm">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <!------------------编辑弹窗--------------------------------->
    <el-dialog
        :close-on-click-modal="false"
        :close-on-press-escape="false"
        v-model="editDialog"
        title="编辑"
        width="70%"
        :before-close="resetForm"
    >
      <!------------------数据开始--------------------------------->
      <el-form :model="form" label-width="120px">
        <el-form-item label="标题">
          <el-input v-model="form.title" style="width: 100%"/>
        </el-form-item>
        <el-form-item label="文章分类">

          <el-select v-model="form.sort" placeholder="文章分类" style="width: 100%">
            <el-option
                v-for="cat in categories"
                :label="cat.label"
                :value="cat.value"/>
          </el-select>


        </el-form-item>
        <el-form-item label="图片">
          <ImgsUpload
              :fileList=imgList
              @changeImgList="changeImgList"
              :arrLength="1"
          />

        </el-form-item>
        <el-form-item label="文章简述">
          <textarea v-model="form.description"
                    style="max-width:100%;max-height:100px;min-width:100%;min-height:100px;border: 1px solid black"></textarea>
        </el-form-item>
        <el-form-item label="文章内容">
          <textarea v-model="form.content"
                    style="max-width:100%;max-height:500px;min-width:100%;min-height:500px;border: 1px solid black"></textarea>
        </el-form-item>

        <el-form-item label="作者">
          <el-input v-model="form.author" style="width: 100%"/>
        </el-form-item>
        <!------------------数据截止--------------------------------->
        <el-form-item>
          <el-button type="primary" @click="edit">修改</el-button>
          <el-button @click="resetForm">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>


  </div>


</template>

<script setup>
import {ElMessage, ElMessageBox} from "element-plus";
import {onMounted, reactive, ref} from "vue";
import ImgsUpload from "@/components/img/imgsUpload/index.vue"
// import ImgsShow from "@/components/img/imgShow/index.vue"
import {getAllSort} from "@/api/sort";
import {
  getArticlePage,
  updateArticle,
  deletedArticle,
  addArticle,
  getArticleById,
  sortArticle
} from "@/api/article"
import {useUserStore} from "@/stores/userStores";
// import articleAlert from "@/views/student/article/articleAlert.vue";
const tableData = reactive({
  records: [],
  orderBy: '',
  pages: 0,
  page: 1,
  size: 10,
  query: {}
});
const form = ref({
  id: '', //${column.comment}
  title: '', //标题
  sort: '', //文章分类
  content: '', //文章内容
  pictures: '', //图片
  author: '', //作者

  createTime: '', //创建时间
});
//------------选择框------------------------
const options = [
  {
    value: 'Option1',
    label: 'Option1',
  },
  {
    value: 'Option2',
    label: 'Option2',
    disabled: true,
  },

];

//------------基本常量------------------------
const userStore = useUserStore();
const token = userStore.token;
const detailDialog = ref(false);
const editDialog = ref(false);
const addDialog = ref(false);

// --------图片相关----------
const imgList = ref([])
const changeImgList = (array) => {
  imgList.value = array;
  form.value.pictures = JSON.stringify(array);
}

const dealImgJson = () => {
  // 图片处理
  console.log("拿到的图片值", form.value.pictures)
  if ('' != form.value.pictures && null != form.value.pictures) {
    imgList.value = JSON.parse(form.value.pictures.replace(/[\\]/g, ''));
  }
}

// ------------------- 搜索操作 ------------------------

const searchData = ref({
  //${column.comment}
  id: {
    key: 'id',
    sqlKeyword: 'LIKE',
    value: ''
  },
  //标题
  title: {
    key: 'title',
    sqlKeyword: 'LIKE',
    value: ''
  },
  //文章分类
  sort: {
    key: 'sort',
    sqlKeyword: 'EQ',
    value: ''
  },
  //文章内容
  content: {
    key: 'content',
    sqlKeyword: 'EQ',
    value: ''
  },
  //图片
  pictures: {
    key: 'pictures',
    sqlKeyword: 'EQ',
    value: ''
  },
  //作者
  author: {
    key: 'author',
    sqlKeyword: 'LIKE',
    value: ''
  },
  //收藏数量
  collectioncunt: {
    key: 'collection_count',
    sqlKeyword: 'EQ',
    value: ''
  },
  //创建时间
  createtime: {
    key: 'create_time',
    sqlKeyword: 'EQ',
    value: ''
  },

});

// 分类数据
const categories = reactive([]);

// 当前选中的分类

// 根据分类ID获取分类名称
const getCategoryName = (sortId) => {
  if (!sortId) return '未分类';
  const category = categories.find(cat => cat.value == sortId);
  return category ? category.label : `分类(${sortId})`;
};

function clearnSearch() {
  searchData.value.id.value = '';
  searchData.value.title.value = '';
  searchData.value.sort.value = '';
  searchData.value.content.value = '';
  searchData.value.pictures.value = '';
  searchData.value.author.value = '';
  searchData.value.collectioncunt.value = '';
  searchData.value.createtime.value = '';
  loadData();
}


/**
 * 查看详情
 * */
const openDetail = async (id) => {
  const res = await getArticleById(id);
  form.value = res.data;
  // 图片处理
  dealImgJson();
  detailDialog.value = true;
}

/**
 * 打开编辑按钮
 */
const openEdit = async (id) => {
  const res = await getArticleById(id);
  form.value = res.data;
  // 图片处理
  dealImgJson();
  editDialog.value = true;
};

/**
 *修改
 */
const edit = async () => {
  const res = await updateArticle(form.value);
  ElMessage.success("修改成功");
  editDialog.value = false;
  loadData();
  resetForm();
};

/**
 *添加
 */
const add = async () => {
  const res = await addArticle(form.value);
  ElMessage.success("添加成功");
  addDialog.value = false;
  loadData();
  resetForm();
};

/**
 * 删除数据
 */
const deleted = async (id) => {
  ElMessageBox.confirm("是否确认删除？", "提示", {
    confirmButtonText: "确认",
    cancelButtonText: "取消",
    type: "warning",
  }).then(async () => {
    const res = await deletedArticle({id});
    ElMessage.success("success");
    loadData();
  });
};

/**
 * 重置表单
 */
const resetForm = () => {
  if (addDialog.value) {
    addDialog.value = false;
  }
  if (editDialog.value) {
    editDialog.value = false;
  }
  if (detailDialog.value) {
    detailDialog.value = false;
  }
  form.value = {};
  // 图片处理
  imgList.value = [];
};

const loadData = async () => {
  console.log('Loading article data...');
  tableData.query = searchData.value;
  const res = await getArticlePage(tableData);
  console.log('Article data response:', res);
  if (res.success) {
    tableData.records = res.data.list || [];
    tableData.page = res.data.pageNum || 1;
    tableData.pages = res.data.pages || 0;
  } else {
    console.error('Failed to load article data:', res);
    tableData.records = [];
  }
};

onMounted(() => {
  getAllSort().then((res) => {
    categories.push({
      value: '',
      label: "全部",
    })
    let map = res.data.map((item) => {
      return {
        value: item.id,
        label: item.name,
      };
    });
    categories.push(...map);
  });
  loadData();
});

</script>

<style scoped>

.search-line {
  display: flex;
  margin-bottom: 10px;
  text-align: center;
  line-height: 35px;
}

/* 文本域样式 */
.article-textarea {
  width: 100%;
  min-height: 100px;
  max-height: 500px;
  padding: 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  resize: vertical;
  font-size: 14px;
  line-height: 1.5;
  transition: border-color 0.3s ease;
  
  &:focus {
    outline: none;
    border-color: #6366f1;
    box-shadow: 0 0 0 2px rgba(99, 102, 241, 0.2);
  }
}

/* 文章简述文本域 */
.article-textarea {
  min-height: 100px;
  max-height: 200px;
}

/* 表单样式 */
:deep(.el-form-item) {
  margin-bottom: 20px;
}

:deep(.el-form-item__label) {
  font-weight: 500;
  color: #475569;
}

:deep(.el-input__inner) {
  border-radius: 6px;
  transition: all 0.3s ease;
  
  &:focus {
    border-color: #6366f1;
    box-shadow: 0 0 0 2px rgba(99, 102, 241, 0.2);
  }
}

:deep(.el-select) {
  .el-input__inner {
    border-radius: 6px;
  }
}

/* 按钮样式 */
:deep(.el-button) {
  border-radius: 6px;
  transition: all 0.3s ease;
}

:deep(.el-button--primary) {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  
  &:hover {
    background: linear-gradient(135deg, #5a67d8 0%, #6b46c1 100%);
  }
}
</style>

