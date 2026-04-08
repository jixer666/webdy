<template>
    <!-- 上传后显示 -->
    <div id="look">
      <div id="look_img" v-for="(item, index) in fileList" :key="index">
        <img :src="item" alt="">
        <div id="look_event">
          <img src="https://s1.ax1x.com/2022/08/08/vMEtPO.png" alt="" title="点击查看" @click="look(index)">
          <img src="https://s1.ax1x.com/2022/08/08/vMEaxH.png" alt="" title="点击删除" @click="deletes(index)">
        </div>
      </div>
      <!-- 上传图片按钮 -->
      <div id="demo" v-show="uploadnum">
        <input type="file" id="demo_file" accept="image/png,image/gif,image/jpeg" multiple @change="update($event)">
        <img src="https://s1.ax1x.com/2022/08/08/vMEwMd.png" alt="" id="demo_img"  >
      </div>
    </div>


    <!-- 图片预览 -->
    <div id="preview" v-if="show" @click="() => { show = false }">
      <div id="preview_close">
        <img src="https://s1.ax1x.com/2022/08/08/vMEURe.png" alt="" title="关闭" @click="() => { show = false }">
      </div>
      <div id="preview_last" v-if="pvwWhere != 0" @click.stop="previewLast()">
        <img src="https://s1.ax1x.com/2022/08/08/vMEBqI.png" alt="" title="上一张">
      </div>
      <div id="preview_next" v-if="pvwWhere != imgSrc.length - 1" @click.stop="previewNext()">
        <img src="https://s1.ax1x.com/2022/08/08/vMErZt.png" alt="" title="下一张">
      </div>
      <img :src="pvwSrc" alt="">
    </div>

  </template>

  <script setup >
import { ref } from "vue";
import { reactive } from "vue";
import { easyUpload } from "@/api/login.js";

const props = defineProps({
  arrLength: {
    type: Number,
    default: 1
  },

  fileList: {
    type: Array,
    default: []
  }
})

const emit = defineEmits(["changeImgList"])

      const imgSrc = ref([]);//已上传图片数组
      const uploadnum = ref(true);//控制上传按钮的显示隐藏
      const show = ref(false);//控制预览图片遮罩层显示隐藏
      const pvwSrc = ref(null);//预览图片地址
      const pvwWhere = ref(0);//选择哪一张进行预览以及控制上一张下一张



      const update = (e) => {
        let files = e.target.files;
        let filesLength = props.arrLength- imgSrc.value.length;
        for (let i = 0; i < filesLength; i++) {
         const file = files[i]
          if(file){
            upLoadIFile(files[i]);
          }
        };
      };
      //判断照片数量是否满足规定数量；满足则隐藏上传按钮
      const panduan = () => {
        if (props.fileList.length >= props.arrLength) {
          uploadnum.value = false;
        } else {
          uploadnum.value = true;
        }
      };



      //删除图片
      const deletes = (i) => {
        copyList();
        imgSrc.value.splice(i, 1);
        emit('changeImgList', imgSrc.value);

        panduan();
      };
      //图片预览
      const look = (i) => {
        copyList();
        pvwWhere.value = i;
        show.value = true;
        pvwSrc.value = imgSrc.value[pvwWhere.value]
      };
      //预览：上一张功能
      const previewLast = () => {
        pvwWhere.value--;
        pvwSrc.value = imgSrc.value[pvwWhere.value]
      };
      //预览：下一张功能
      const previewNext = () => {
        pvwWhere.value++;
        pvwSrc.value = imgSrc.value[pvwWhere.value]
      }


      var upLoadIFile = async (file) =>{
        let param = new FormData();
        param.append("file", file);

      await easyUpload(param).then((res)=>{
        copyList();
        imgSrc.value.push(res.data); //将img转化为二进制数据
        emit('changeImgList', imgSrc.value);
        panduan();
       })

      }

      const copyList= ()=>{

       imgSrc.value =  props.fileList;

      }

  </script>


  <style>
  #demo {
    width: 20vh;
    height: 20vh;
    position: relative;
    border: 3px dashed #dcdcdc;
    display: flex;
    justify-content: center;
    align-items: center;
    margin-left: 1em;
    margin-top: 1em;
  }

  #demo_file {
    opacity: 0;
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    cursor: pointer;
  }

  #demo_img {
    display: block;
    width: 50%;
    height: 50%;
  }

  #look {
    width: 69vh;
    display: flex;
    flex-wrap: wrap;
    justify-content: left;
    align-items: center;
  }

  #look_img {
    width: 20vh;
    height: 20vh;
    margin-left: 1em;
    margin-top: 1em;
    display: flex;
    justify-content: space-around;
  }

  #look_img img {
    display: block;
    width: 20vh;
    height: 20vh;
    cursor: pointer;
  }

  #look_event {
    background: rgba(0, 0, 0, 0.6);
    width: 20vh;
    height: 0px;
    position: absolute;
    transition: 1s;
    display: flex;
    justify-content: center;
    align-items: center;
  }

  #look_event img {
    display: block;
    width: 2em;
    height: 0em;
    cursor: pointer;
  }

  #look_img:hover #look_event {
    height: 20vh;
    /* opacity: 50%; */
  }

  #look_img:hover #look_event>img {
    height: 2em;
  }

  #preview {
    position: fixed;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    background: rgba(0, 0, 0, 0.8);
    display: flex;
    justify-content: center;
    align-items: center;
  }

  #preview img {
    width: 40%;
  }

  #preview_close {
    position: absolute;
    top: 4vh;
    right: 0;
    display: flex;
    justify-content: center;
  }

  #preview_last {
    position: absolute;
    left: 0;
    top: 50%;
    display: flex;
    justify-content: center;
  }

  #preview_next {
    position: absolute;
    right: 0;
    top: 50%;
    display: flex;
    justify-content: center;
  }
  </style>
