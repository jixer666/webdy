import { deleted, get, post, put } from "@/api/client";

/**
 * 获取所有分类
 */
export function getAllSort() {
  return get("/sort/queryAll");
}

/**
 * 根据id获取分类
 * @param id 分类id
 * @returns {*}
 */
export function getSortById(id) {
  return get(`/sort/${id}`);
}

/**
 * 分页获取分类
 * @param page 页码
 * @param size 每页数量
 * @returns {*}
 */
export function getSortByPage(page, size) {
  return get("/sort", { page, size });
}

/**
 * 新增sort
 */
export function addSort(sort) {
  return post("/sort", sort);
}

/**
 * 修改分类
 * @param sort
 * @returns {*}
 */
export function updateSort(sort) {
  return put("/sort", sort);
}

/**
 * 删除分类
 * @param id
 * @returns {*}
 */
export function deleteSort(id) {
  return deleted("/sort", { id });
}

/**
 * 获取分类下的视频
 * @param sortId 分类id
 * @param page 页码
 * @param size 每页数量
 * @returns {*}
 */
export function getSortVideos(sortId) {
  return get("/index/sorts", { sortId });
}
