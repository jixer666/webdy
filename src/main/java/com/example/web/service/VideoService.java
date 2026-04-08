package com.example.web.service;

import com.example.web.entity.Video;
import com.example.web.exception.CustomException;
import com.example.web.vo.VideoDetail;
import com.example.web.vo.VideoDetailVo;
import com.github.pagehelper.PageInfo;

import java.util.List;


/**
 * 视频投稿记录表(Video)表服务接口
 *
 * @author makejava
 */
public interface VideoService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Video queryById(Long id);

    /**
     * 分页查询
     *
     * @return 查询结果
     */
    PageInfo<VideoDetailVo> queryAll(Integer page, Integer size);

    /**
     * 新增数据
     *
     * @param video 实例对象
     * @return 实例对象
     */
    Video insert(Video video);

    /**
     * 修改数据
     *
     * @param video 实例对象
     * @return 实例对象
     */
    Video update(Video video);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(String id);


    List<Video> select();
}
