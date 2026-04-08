import { get, post } from "@/api/client";

export function getHistoryList(params) {
  return get("/history/list", params);
}

export function addHistory(videoId, userId) {
  return post("/history", { videoId, userId });
}
