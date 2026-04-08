package com.example.web.controller;

import com.example.web.annotation.ResponseResult;
import com.example.web.entity.Video;
import com.example.web.exception.CustomException;
import com.example.web.util.ShortUrlUtils;
import com.example.web.vo.VideoDetail;
import com.example.web.vo.VideoDetailVo;
import com.github.pagehelper.PageInfo;
import com.example.web.service.VideoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 视频投稿记录表(Video)表控制层
 *
 * @author makejava
 */

@Api(tags = "视频 √")
@ResponseResult
@RequestMapping("video")
public class VideoController {
    /**
     * 服务对象
     */
    @Resource
    private VideoService videoService;



    /**
     * 分页查询
     *
     * @param page 页码
     * @param size 页长
     * @return 查询结果
     */
    @GetMapping
    public PageInfo<VideoDetailVo> queryAll(Integer page, Integer size) {
        return this.videoService.queryAll(page, size);
    }


    @GetMapping("/select")
    public List<Video> selectVideos() {
        return this.videoService.select();
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */

    @GetMapping("{id}")
    public Video queryById(@PathVariable("id") Long id) {
        return this.videoService.queryById(id);
    }

    /**
     * 新增数据
     * 需要 给用户的粉丝发放通知 使用websockt，同时查看用户是否有查看记录
     *
     * @param video 实体
     * @return 新增结果
     */
    @ApiOperation("新增视频")
    @PostMapping
    public Video add(@RequestBody Video video) {
        return this.videoService.insert(video);
    }

    /**
     * 编辑数据
     *
     * @param video 实体
     * @return 编辑结果
     */
    @PostMapping("/edit")
    public Video edit(@RequestBody Video video) {
        return this.videoService.update(video);
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @GetMapping("/deleteVideo")
    public Boolean deleteById(@RequestParam String id) {
        return this.videoService.deleteById(id);
    }


}

