import { get, post } from "@/api/client";

/**
 * 添加评论
 * @param data
 * @returns {*}
 */
export function addComment(data) {
  return post("/comment/sava", data);
}

/**
 * 获取评论列表
 * @param videoId 视频id
 * @param current 当前页
 * @param size 每页显示条数
 * @returns {*}
 */
export function getListAllComments(videoId, current, size) {
  return get("/comment/listAllComments", { videoId, current, size });
}

/**
 * 获取评论列表
 * @param commentId
 * @returns {*}
 */
export function likeComment(commentId) {
  return get("/comment/likeComment", { commentId });
}

/**
 *  不喜欢评论
 * @param commentId 评论id
 * @returns {*}
 */
export function dislikeComment(commentId) {
  return get("/comment/unLikeComment", { commentId });
}
