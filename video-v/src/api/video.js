import { deleted,get, post } from "@/api/client";

/**
 * 视频上传
 * @param video
 * @returns {*}
 */
export function uploadVideo(video) {
  return post("/video", video);
}

/**
 * 分页获取视频
 * @param page
 * @param size
 * @returns {*}
 */
export function getVideoPage(page, size) {
  return get("/video", { page, size });
}

export const selectVideo = () => {
  return get(`/video/select`, );
}

/**
 * 获取喜欢的视频
 * @returns {*}
 */
export function getSelfLike(page, size, userId) {
  return get("/videoLike", { page, size, userId });
}

/**
 * 获取收藏的视频
 * @param page
 * @param size
 * @returns {*}
 */
export function getSelfCollect(page, size) {
  return get("/mycollection", { page, size });
}

/**
 * 获取历史记录
 * @param page
 * @param size
 * @returns {*}
 */
export function getSelfHistory(page, size) {
  return get("/history", { page, size });
}

/**
 * 分页获取推荐视频
 * @param count
 * @returns {*}
 */
export function getRecommentPage(count) {
  return get("/index/recomment", { count });
}

export function updateVideo(data){
  return post("/video/edit",data)
}

/**
 * 分页获取关注的人的视频
 * @param page
 * @param size
 * @returns {*}
 */
export function getMyFollowing() {
  return get("/index/myFollowing");
}

/**
 * 根据id获取视频
 * @param videoId 视频id
 * @returns {*}
 */
export function searchVideoById(videoId) {
  return get("/index/searchVideoById", { videoId });
}

/**
 * 根据关键字搜索视频
 * @param keyword 关键字
 * @returns {*}
 */
export function searchVideoByKeyword(keyword) {
  return get("/index/searchVideo", { keyword });
}


/**
 * 删除视频
 */
export function deleteVideo(id){
  return get("/video/deleteVideo",{ id })
}
