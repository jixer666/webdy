package com.example.web.controller;

import com.example.web.annotation.ResponseResult;
import com.example.web.vo.VideoIndexVo;
import com.github.pagehelper.PageInfo;
import com.example.web.entity.VideoLike;
import com.example.web.service.VideoLikeService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 视频点赞记录表(VideoLike)表控制层
 *
 * @author makejava
 */
@ResponseResult
@Api(tags = "视频喜欢√")
@RequestMapping("videoLike")
public class VideoLikeController {
    /**
     * 服务对象
     */
    @Resource
    private VideoLikeService videoLikeService;

    /**
     * 分页查询
     *
     * @param page 页码
     * @param size 页长
     * @return 查询结果
     */
    @ApiOperation("查询喜欢的视频")
    @GetMapping
    public PageInfo<VideoIndexVo> queryAll(Integer page, Integer size,Integer userId) {
        return this.videoLikeService.queryAll(page, size,userId);
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */

//    @GetMapping("{id}")
//    public VideoLike queryById(@PathVariable("id") Long id) {
//        return this.videoLikeService.queryById(id);
//    }

    /**
     * 新增数据
     *
     * @param videoLike 实体
     * @return 新增结果
     */
    @ApiOperation("喜欢视频")
    @PostMapping
    public VideoLike add(@RequestBody VideoLike videoLike) {
        return this.videoLikeService.insert(videoLike);
    }

    /**
     * 编辑数据
     *
     * @param videoLike 实体
     * @return 编辑结果
     */
//    @PutMapping
//    public VideoLike edit(VideoLike videoLike) {
//        return this.videoLikeService.update(videoLike);
//    }

    /**
     * 删除数据
     *
     * @param videoId 视频id
     * @return 删除是否成功
     */
    @DeleteMapping
    @ApiOperation("取消喜欢")
    public Boolean deleteById(Long videoId) {
        return this.videoLikeService.deleteById(videoId);
    }

}

