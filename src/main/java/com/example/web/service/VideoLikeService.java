package com.example.web.service;

import com.example.web.vo.VideoIndexVo;
import com.github.pagehelper.PageInfo;
import com.example.web.entity.VideoLike;


/**
 * 视频点赞记录表(VideoLike)表服务接口
 *
 * @author makejava
 */
public interface VideoLikeService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    VideoLike queryById(Long id);

    /**
     * 分页查询
     *
     * @return 查询结果
     */
    PageInfo<VideoIndexVo> queryAll(Integer page, Integer size, Integer userId);

    /**
     * 新增数据
     *
     * @param videoLike 实例对象
     * @return 实例对象
     */
    VideoLike insert(VideoLike videoLike);

    /**
     * 修改数据
     *
     * @param videoLike 实例对象
     * @return 实例对象
     */
    VideoLike update(VideoLike videoLike);


    boolean deleteById(Long videoId);

}
