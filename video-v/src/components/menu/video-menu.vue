<template>
  <div class="header-left">
    <div class="logo-container">
      <span class="logo-text">大健康</span>
    </div>
    
    <div class="nav-section">
      <router-link to="/home" :class="['item', { active: route.path === '/home' }]">视频首页</router-link>
      <router-link to="/recommend" :class="['item', { active: route.path === '/recommend' }]">推荐</router-link>
      <router-link to="/follow" :class="['item', { active: route.path === '/follow' }]">关注</router-link>
      <router-link to="/me" :class="['item', { active: route.path === '/me' }]">我的</router-link>
    </div>
    
    <div class="nav-section category-list">
      <div class="section-title">分类</div>
      <router-link
          v-for="cat in categories"
          :to="getRouter(cat.value)" :class="['item']">{{cat.label}}</router-link>
    </div>
  </div>
</template>

<script setup>
import { useRoute } from "vue-router";

import {getAllSort} from "@/api/sort";
import {ref, computed, onMounted, reactive} from 'vue'
 ;

const route = useRoute();
//
// // 分类数据
const categories = reactive([]);

const getRouter = (value) => {
  return '/sort?sortId='+value

}
onMounted(() => {
  getAllSort().then((res) => {
    // categories.push({
    //   value: 0,
    //   label: "全部",
    // })
    let map = res.data.map((item) => {
      return {
        value: item.id,
        label: item.name,
      };
    });
    categories.push(...map);
  });

});
</script>

<style scoped lang="less">
.header-left {
  position: fixed;
  display: flex;
  flex-direction: column;
  width: 180px;
  color: #a8abb2;
  height: 100vh;
  background: linear-gradient(180deg, #0f0f23 0%, #1a1a2e 100%);
  align-items: center;
  z-index: 200;
  box-shadow: 2px 0 12px rgba(0, 0, 0, 0.3);

  .logo-container {
    width: 100%;
    padding: 20px 0;
    display: flex;
    justify-content: center;
    border-bottom: 1px solid rgba(255, 255, 255, 0.05);
    margin-bottom: 10px;
    
    .logo-text {
      font-size: 20px;
      font-weight: 700;
      background: linear-gradient(135deg, #6366f1 0%, #8b5cf6 50%, #ec4899 100%);
      -webkit-background-clip: text;
      -webkit-text-fill-color: transparent;
      background-clip: text;
    }
  }

  .nav-section {
    width: 100%;
    padding: 8px 12px;
    
    .section-title {
      font-size: 11px;
      color: rgba(255, 255, 255, 0.3);
      text-transform: uppercase;
      letter-spacing: 1px;
      padding: 8px 12px;
      margin-bottom: 4px;
    }
  }

  .item {
    width: 100%;
    height: 44px;
    line-height: 44px;
    text-align: center;
    cursor: pointer;
    color: rgba(255, 255, 255, 0.6);
    font-weight: 500;
    border-radius: 10px;
    margin: 4px 8px;
    transition: all 0.3s ease;
    position: relative;
    overflow: hidden;

    &:hover {
      background: linear-gradient(90deg, rgba(99, 102, 241, 0.2) 0%, rgba(139, 92, 246, 0.1) 100%);
      color: #fff;
      
      &::before {
        opacity: 1;
      }
    }

    &::before {
      content: '';
      position: absolute;
      left: 0;
      top: 0;
      width: 3px;
      height: 100%;
      background: linear-gradient(180deg, #6366f1 0%, #8b5cf6 100%);
      border-radius: 0 3px 3px 0;
      opacity: 0;
      transition: opacity 0.3s ease;
    }
  }

  .active {
    background: linear-gradient(90deg, rgba(99, 102, 241, 0.3) 0%, rgba(139, 92, 246, 0.15) 100%);
    color: #fff;
    
    &::before {
      opacity: 1;
    }
  }

  .web-index {
    font-size: 22px;
    font-weight: 700;
    padding: 16px 0;
    background: linear-gradient(135deg, #6366f1 0%, #8b5cf6 50%, #ec4899 100%);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    background-clip: text;
  }
  
  .category-list {
    flex: 1;
    overflow-y: auto;
    padding-bottom: 20px;
    
    &::-webkit-scrollbar {
      width: 4px;
    }
    
    &::-webkit-scrollbar-thumb {
      background: rgba(255, 255, 255, 0.1);
      border-radius: 2px;
    }
  }
}
</style>
