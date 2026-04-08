import { deleted, get, post } from "@/api/client";

/**
 * 退出登录
 * @returns {*}
 */
export function logout() {
  return get("/user/logout");
}

/**
 * 登录
 * @param user
 * @returns {*}
 */
export function login(user) {
  return post("/user/login", user);
}

/**
 * 进入自己页面的时候获取自己的信息
 * @returns {*}
 */
export function getSelf() {
  return get("/user/self");
}

/**
 * 获取其他人的信息
 * @param id 用户id
 * @returns {*}
 */
export function getOtherSelf(id) {
  return get(`/user/${id}`);
}

/**
 * 视频点赞
 * @param videoId 视频id
 * @returns {*}
 */
export function likeVideo(videoId) {
  return post("/videoLike", { videoId });
}

/**
 * 视频取消点赞
 * @param videoId
 * @returns {*}
 */
export function unLikeVideo(videoId) {
  return deleted("/videoLike", { videoId });
}

/**
 * 视频收藏
 * @param videoId
 * @returns {*}
 */
export function addCollection(videoId) {
  return post("/mycollection", { videoId });
}

/**
 * 视频取消收藏
 * @param videoId
 * @returns {*}
 */
export function unCollection(videoId) {
  return deleted("/mycollection", { videoId });
}

/**
 * 用户关注
 * @param follwingId 关注的用户id
 * @returns {*}
 */
export function userFollow(follwingId) {
  return post("/following", { follwingId });
}

/**
 * 用户取消关注
 * @param follwingId 关注的用户id
 * @returns {*}
 */
export function unFollow(follwingId) {
  return deleted("/following", { follwingId });
}

/**
 * 获取用户关注列表
 * @param page 页码
 * @param size 每页数量
 * @param isFollow 1是查询粉丝信息列表，2是查询关注的up信息列表
 * @param userId 用户id
 * @returns {*}
 */
export function getFollowListPage(page, size, isFollow, userId) {
  return get("/following", { page, size, isFollow, userId });
}

/**
 * 查询用户列表
 * @param {*} data
 * @returns
 */
export const getUserList = (data) => {
  return get("/user", data);
};

/**
 * 修改用户信息
 * @param {*} data
 * @returns
 */
export const updateUser = (data) => {
  return post("/user/edit", data);
};

/**
 * 添加用户信息
 * @param {*} data
 * @returns
 */
export const addUser = (data) => {
  return post("/user/register", data);
};
/**
 * 添加用户信息
 * @param {*} data
 * @returns
 */
export const deletedUser = (data) => {
  return deleted("/user", data);
};

/**
 * 添加用户信息
 * @param {*} data
 * @returns
 */
export const getUserById = (id) => {
  return get(`/user/${id}`);
};
