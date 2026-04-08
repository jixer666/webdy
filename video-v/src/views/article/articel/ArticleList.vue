<template>
  <div class="main">
    <div class="article-container">
      <div class="page-header">
        <el-button type="primary" size="large" class="home-btn" @click="goHome">
          <svg viewBox="0 0 24 24" width="18" height="18" fill="currentColor">
            <path d="M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z" />
          </svg>
          返回首页
        </el-button>
      </div>

      <div class="category-nav">
        <button
          v-for="cat in categories"
          :key="cat.value"
          :class="['category-btn', { active: currentCategory === cat.value }]"
          @click="filterByCategory(cat.value)"
        >
          {{ cat.label }}
        </button>
      </div>

      <div class="article-list">
        <div v-for="article in articles" :key="article.id" class="article-item" @click="showArticleDetail(article)">
          <div class="article-cover-wrapper">
            <img :src="getPic(article.pictures)" :alt="article.title" class="article-cover" />
            <div class="cover-overlay">
              <span class="read-more">阅读全文</span>
            </div>
          </div>
          <div class="article-info">
            <span class="article-category">{{ getCategoryName(article.sort) }}</span>
            <h2 class="article-title">{{ article.title }}</h2>
            <p class="article-desc">{{ article.description }}</p>
            <div class="article-meta">
              <span
                ><svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor">
                  <path
                    d="M12 4.5C7 4.5 2.73 7.61 1 12c1.73 4.39 6 7.5 11 7.5s9.27-3.11 11-7.5c-1.73-4.39-6-7.5-11-7.5zM12 17c-2.76 0-5-2.24-5-5s2.24-5 5-5 5 2.24 5 5-2.24 5-5 5zm0-8c-1.66 0-3 1.34-3 3s1.34 3 3 3 3-1.34 3-3-1.34-3-3-3z"
                  />
                </svg>
                {{ article.views }} 阅读</span
              >
              <span
                ><svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor">
                  <path
                    d="M11.99 2C6.47 2 2 6.48 2 12s4.47 10 9.99 10C17.52 22 22 17.52 22 12S17.52 2 11.99 2zM12 20c-4.42 0-8-3.58-8-8s3.58-8 8-8 8 3.58 8 8-3.58 8-8 8zm.5-13H11v6l5.25 3.15.75-1.23-4.5-2.67z"
                  />
                </svg>
                {{ article.createTime }}</span
              >
            </div>
          </div>
        </div>
      </div>

      <div v-if="showModal" class="article-modal" @click.self="closeModal">
        <div class="modal-backdrop"></div>
        <div class="article-detail">
          <button class="close-btn" @click="closeModal">
            <svg viewBox="0 0 24 24" width="24" height="24" fill="currentColor">
              <path d="M19 6.41L17.59 5 12 10.59 6.41 5 5 6.41 10.59 12 5 17.59 6.41 19 12 13.41 17.59 19 19 17.59 13.41 12z" />
            </svg>
          </button>

          <div class="detail-cover">
            <img :src="getPic(selectedArticle.pictures)" :alt="selectedArticle.title" />
          </div>

          <div class="detail-content">
            <div class="article-header">
              <span class="field">{{ getCategoryName(selectedArticle.sort) }}</span>
            </div>

            <h1 class="title">{{ selectedArticle.title }}</h1>

            <div class="article-meta-detail">
              <span
                ><svg viewBox="0 0 24 24" width="16" height="16" fill="currentColor">
                  <path
                    d="M12 4.5C7 4.5 2.73 7.61 1 12c1.73 4.39 6 7.5 11 7.5s9.27-3.11 11-7.5c-1.73-4.39-6-7.5-11-7.5zM12 17c-2.76 0-5-2.24-5-5s2.24-5 5-5 5 2.24 5 5-2.24 5-5 5zm0-8c-1.66 0-3 1.34-3 3s1.34 3 3 3 3-1.34 3-3-1.34-3-3-3z"
                  />
                </svg>
                {{ selectedArticle.views }} 阅读</span
              >
              <span
                ><svg viewBox="0 0 24 24" width="16" height="16" fill="currentColor">
                  <path
                    d="M11.99 2C6.47 2 2 6.48 2 12s4.47 10 9.99 10C17.52 22 22 17.52 22 12S17.52 2 11.99 2zM12 20c-4.42 0-8-3.58-8-8s3.58-8 8-8 8 3.58 8 8-3.58 8-8 8zm.5-13H11v6l5.25 3.15.75-1.23-4.5-2.67z"
                  />
                </svg>
                {{ selectedArticle.createTime }}</span
              >
            </div>

            <div class="content">
              {{ selectedArticle.content }}
            </div>

            <div class="action-bar">
              <el-button type="primary" round @click="closeModal">
                <svg viewBox="0 0 24 24" width="16" height="16" fill="currentColor">
                  <path d="M20 11H7.83l5.59-5.59L12 4l-8 8 8 8 1.41-1.41L7.83 13H20v-2z" />
                </svg>
                返回列表
              </el-button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, reactive } from "vue";
import { useRouter } from "vue-router";
import { getAllSort } from "@/api/sort";
import { getArticlePage, updateArticle, deletedArticle, addArticle, getArticleById, sortArticle } from "@/api/article";

const router = useRouter();

const categories = reactive([]);
const currentCategory = ref(0);
const articles = ref([]);
const showModal = ref(false);
const selectedArticle = ref(null);

const goHome = () => {
  router.push("/");
};

const getCategoryName = (category) => {
  const cat = categories.find((c) => c.value === category);
  return cat ? cat.label : category;
};

const filterByCategory = async (category) => {
  currentCategory.value = category;
  loadArticle();
};

const loadArticle = async () => {
  const res = await sortArticle(currentCategory.value);
  articles.value = res.data;
};

const showArticleDetail = (article) => {
  selectedArticle.value = article;
  showModal.value = true;
  document.body.style.overflow = "hidden";
};

const closeModal = () => {
  showModal.value = false;
  selectedArticle.value = null;
  document.body.style.overflow = "auto";
};

const getPic = (pic) => {
  if (pic) {
    return JSON.parse(pic.replace(/[\\]/g, ""))[0];
  }
};

onMounted(() => {
  getAllSort().then((res) => {
    categories.push({
      value: 0,
      label: "全部",
    });
    let map = res.data.map((item) => {
      return {
        value: item.id,
        label: item.name,
      };
    });
    categories.push(...map);
  });
  loadArticle();
});
</script>

<style scoped>
.main {
  background: linear-gradient(180deg, #f8fafc 0%, #e2e8f0 100%);
}

.article-container {
  padding: 24px;
  max-width: 1200px;
  margin: 0 auto;
  min-height: 100vh;
}

.page-header {
  margin-bottom: 20px;
}

.home-btn {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 12px 24px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  border-radius: 25px;
  font-weight: 600;
  transition: all 0.3s ease;
}

.home-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 20px rgba(102, 126, 234, 0.4);
}

.category-nav {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 32px;
  padding: 20px;
  background: white;
  border-radius: 16px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
}

.category-btn {
  padding: 10px 20px;
  background: #f1f5f9;
  border: 2px solid transparent;
  border-radius: 25px;
  font-size: 14px;
  font-weight: 500;
  color: #64748b;
  cursor: pointer;
  transition: all 0.3s ease;
}

.category-btn:hover {
  background: #e0e7ff;
  color: #667eea;
}

.category-btn.active {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.3);
}

.article-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(340px, 1fr));
  gap: 24px;
}

.article-item {
  background: white;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.05);
  cursor: pointer;
  transition: all 0.3s ease;
}

.article-item:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 32px rgba(102, 126, 234, 0.15);
}

.article-item:hover .cover-overlay {
  opacity: 1;
}

.article-item:hover .article-cover {
  transform: scale(1.05);
}

.article-cover-wrapper {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.article-cover {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.4s ease;
}

.cover-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(102, 126, 234, 0.7);
  display: flex;
  justify-content: center;
  align-items: center;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.read-more {
  padding: 12px 24px;
  background: white;
  border-radius: 25px;
  color: #667eea;
  font-weight: 600;
  transform: translateY(10px);
  transition: transform 0.3s ease;
}

.article-item:hover .read-more {
  transform: translateY(0);
}

.article-info {
  padding: 20px;
}

.article-category {
  display: inline-block;
  padding: 4px 12px;
  background: linear-gradient(135deg, #e0e7ff 0%, #c7d2fe 100%);
  color: #667eea;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 600;
  margin-bottom: 12px;
}

.article-title {
  font-size: 18px;
  font-weight: 700;
  color: #1e293b;
  margin-bottom: 10px;
  line-height: 1.4;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.article-desc {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin-bottom: 16px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.article-meta {
  display: flex;
  gap: 16px;
  font-size: 13px;
  color: #94a3b8;
}

.article-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.article-modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 1000;
  display: flex;
  justify-content: center;
  align-items: flex-start;
  overflow-y: auto;
  padding: 40px 20px;
}

.modal-backdrop {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.5);
  backdrop-filter: blur(4px);
}

.article-detail {
  position: relative;
  width: 100%;
  max-width: 800px;
  background: white;
  border-radius: 24px;
  overflow: hidden;
  box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.25);
  z-index: 10;
  animation: slideUp 0.3s ease;
}

@keyframes slideUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.close-btn {
  position: absolute;
  top: 20px;
  right: 20px;
  width: 40px;
  height: 40px;
  background: white;
  border: none;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  cursor: pointer;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  z-index: 10;
  transition: all 0.3s ease;
  color: #64748b;
}

.close-btn:hover {
  transform: rotate(90deg);
  color: #667eea;
}

.detail-cover {
  width: 100%;
  height: 350px;
  overflow: hidden;
}

.detail-cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.detail-content {
  padding: 32px 40px 40px;
}

.article-header {
  margin-bottom: 16px;
}

.field {
  display: inline-block;
  padding: 6px 16px;
  background: linear-gradient(135deg, #e0e7ff 0%, #c7d2fe 100%);
  color: #667eea;
  border-radius: 16px;
  font-size: 13px;
  font-weight: 600;
}

.title {
  font-size: 28px;
  font-weight: 700;
  color: #1e293b;
  margin-bottom: 20px;
  line-height: 1.4;
}

.article-meta-detail {
  display: flex;
  gap: 20px;
  padding-bottom: 20px;
  border-bottom: 1px solid #e2e8f0;
  margin-bottom: 24px;
  font-size: 14px;
  color: #94a3b8;
}

.article-meta-detail span {
  display: flex;
  align-items: center;
  gap: 6px;
}

.content {
  font-size: 16px;
  line-height: 1.8;
  color: #475569;
  white-space: pre-wrap;
  word-wrap: break-word;
}

.action-bar {
  margin-top: 32px;
  display: flex;
  justify-content: center;
}

.action-bar .el-button {
  padding: 12px 32px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  font-weight: 600;
}

.action-bar .el-button:hover {
  box-shadow: 0 8px 20px rgba(102, 126, 234, 0.4);
}
</style>
