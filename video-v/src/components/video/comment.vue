<template>
  <div>
    <el-scrollbar height="85vh">
      <div class="comment-list">
        <div v-for="(item, index) in page.list" :key="index" class="comment-item">
          <div class="comment-left">
            <el-avatar :size="50" :src="item.root.member.avatar" />
          </div>
          <div class="comment-right">
            <div class="item">{{ item.root.member.username }}</div>
            <div class="item message">
              {{ item.root.content.message }}
            </div>
            <div class="item">{{ dayjs().to(dayjs(item.root.createTime)) }}</div>
            <div class="comment-bottom item">
              <div
                class="item pointer"
                @click="atReply(item.root.id, item.root.id, item.root.member.id, item.root.member.username, item.root.content.message)"
              >
                回复
              </div>
              <div class="item">分享</div>
              <div class="item" style="display: flex; justify-content: center; align-items: center">
                <icon-love
                  width="20"
                  class="pointer"
                  :iconStyle="{ fill: item.root.isLike ? '#FE2C55 !important' : '#fff' }"
                  height="20"
                  @click="like(item.root.id, item.root.isLike, item.root)"
                />
                <!--                <icon-user-love  width="20" class="pointer" height="20"/>-->
                <span>{{ item.root.likeCount }}</span>
              </div>
            </div>
            <div class="replay">
              <div v-for="(reply, replyIndex) in item.replies" :key="replyIndex" class="comment-replay">
                <div class="comment-left">
                  <el-avatar :size="50" :src="reply.member.avatar" />
                </div>
                <div class="comment-right">
                  <div class="item">{{ reply.member.username }}</div>
                  <div class="item message">
                    {{ `@${reply.content.at_name_to_mid.username}:` + reply.content.message }}
                  </div>
                  <div class="item">{{ dayjs().to(dayjs(reply.createTime)) }}</div>
                  <div class="comment-bottom item">
                    <div
                      class="item pointer"
                      @click="atReply(item.root.id, reply.id, reply.member.id, reply.member.username, reply.content.message)"
                    >
                      回复
                    </div>
                    <div class="item">分享</div>
                    <div class="item" style="display: flex; justify-content: center; align-items: center">
                      <!--  如果当前用户已点赞,则设置style fill 为 #FE2C55 !important-->
                      <!--  :iconStyle="{ fill: '#FE2C55 !important' }"-->
                      <icon-love
                        width="20"
                        class="cursor-pointer"
                        :iconStyle="{ fill: reply.isLike ? '#FE2C55 !important' : '#fff' }"
                        @click="like(reply.id, reply.isLike, reply)"
                        height="20"
                      />
                      <!--<icon-user-love  width="20" class="pointer" height="20"/>-->
                      <span>{{ reply.likeCount }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </el-scrollbar>
    <div class="reply">
      <div class="comment-input">
        <div class="absolute top-[-20px]"></div>
        <input type="text" v-model="comment.message" placeholder="留下你的精彩评论吧" class="input mt-1" />
        <icon-send v-show="comment.message !== ''" class="send" @click="sendComment" />
      </div>
    </div>
  </div>
</template>

<script setup>
import IconSend from "@/components/icons/IconSend.vue";
import { useUserStore } from "@/stores/userStores";
import { onBeforeMount, reactive } from "vue";
import { addComment, dislikeComment, getListAllComments, likeComment } from "@/api/comment";
import IconLove from "@/components/icons/IconLove.vue";
import dayjs from "dayjs";

const props = defineProps({
  videoId: {
    type: Number,
    required: true,
  },
});

const emits = defineEmits(["updateCommentCount"]);

const userStore = useUserStore();
const page = reactive({
  list: [],
  current: 1,
  size: 10,
});

// 评论内容
const comment = reactive({
  videoId: props.videoId,
  root: 0,
  parent: "0",
  message: "",
  replyId: userStore.getUserInfo().id,
  replyedId: 0,
});

// @用户的名字
const atUserComment = reactive({
  username: "",
  message: "",
});

// 发送评论
const sendComment = async () => {
  const res = await addComment(comment);
  page.current = 1;

  // 重置comment
  comment.message = "";
  comment.root = 0;
  comment.parent = "0";
  comment.replyedId = 0;
  // 清空At用户的名字
  atUserComment.username = "";
  atUserComment.message = "";
  emits("updateCommentCount", comment.videoId);
  // 评论成功后,重新获取评论列表
  loadComment();
};

/**
 * 回复指定评论
 * @param root  评论id (在哪条评论下回复)
 * @param parent  评论id (在哪条评论下回复)
 * @param replyedId 被评论的用户id
 * @param username 被评论的用户名
 * @param message 被评论的用户名
 */
const atReply = (root, parent, replyedId, username, message) => {
  comment.root = root;
  comment.parent = parent;
  comment.replyedId = replyedId;
  // 设置At用户的名字 和 评论内容
  atUserComment.username = username;
  atUserComment.message = message;
};

/**
 * 点赞
 */
const like = (commentId, isLike, item) => {
  if (isLike) {
    dislikeComment(commentId).then((res) => {
      if (res.code === 200) {
        item.isLike = false;
        item.likeCount--;
      }
    });
  } else {
    likeComment(commentId).then((res) => {
      if (res.code === 200) {
        item.isLike = true;
        item.likeCount++;
      }
    });
  }
};

const loadComment = () => {
  console.log(props.videoId);
  getListAllComments(props.videoId, page.current, page.size).then((res) => {
    const pageResult = res.data.page;
    page.list = pageResult.list;
    page.current = pageResult.pageNum;
    console.log(res);
  });
};

onBeforeMount(() => {
  console.log(props);
  loadComment();
});
</script>

<style scoped lang="less">
.comment-list {
  margin-bottom: 10vh;
}

.comment-item {
  display: flex;

  .comment-right {
    width: 80%;
    margin-left: 10px;

    .item {
      width: 100%;
      min-height: 25px;
      //line-height: 50%;
    }
    .message {
      // 文本超出 换行
      word-break: break-all;
      width: 80%;
    }
  }

  .comment-bottom {
    display: flex;

    .item {
      width: 50px;
    }
  }

  .comment-replay {
    display: flex;
  }
}

.reply {
  width: 100%;
  min-height: 5vh;
  position: fixed;
  bottom: 10px;
  //right: 10px;
}

.comment-input {
  min-height: 5vh;
  display: flex;
  align-items: center;
  //padding: 10px;
  margin: 0 10px;
  background-color: #77706a;
  opacity: 0.9;
  border-radius: 15px;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
  position: relative;
  //textarea{
  //  flex: 1;
  //  display: block;
  //  margin-left: 10px;
  //  margin-right: 30%;
  //  font-size: 16px;
  //  border: none;
  //  outline: none;
  //  background-color: transparent;
  //}
  input {
    color: #fff;
    background-color: #77706a;
    width: 100%;
    border: none;
    outline: none;
    margin-left: 10px;
    margin-right: 30%;
    font-size: 16px;
    padding: 8px 8px 10px 15px;
    transition: all 0.3s ease-in-out;
    line-height: 50%;
  }
  input::placeholder {
    color: #a8abb2;
  }
  .send {
    position: absolute;
    right: 10px;
    cursor: pointer;
  }
}
</style>
