package com.example.web.service;

import com.example.web.vo.HotVideo;
import com.example.web.vo.VideoDetailVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface IndexService {

    public PageInfo<VideoDetailVo> searchVideo(String keyword) throws InterruptedException;

    public List<VideoDetailVo> getVideoDetail(Long userId, Long sortId, Integer localUserId);

    PageInfo<HotVideo> hot();

    PageInfo recommend(Long current, Long size);

    public void initVideoList(Integer userId);

    VideoDetailVo searchVideoById(Integer videoId);
}
