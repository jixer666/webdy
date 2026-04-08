package com.example.web.controller;

import com.example.web.annotation.ResponseResult;
import com.example.web.vo.VideoIndexVo;
import com.github.pagehelper.PageInfo;
import com.example.web.entity.Mycollection;
import com.example.web.service.MycollectionService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 收藏分组表(Mycollection)表控制层
 *
 * @author makejava
 */
@Api(tags = "收藏√ ")
@ResponseResult
@RequestMapping("mycollection")
public class MycollectionController {
    /**
     * 服务对象
     */
    @Resource
    private MycollectionService mycollectionService;

    /**
     * 分页查询
     *
     * @param page 页码
     * @param size 页长
     * @return 查询结果
     */
    @GetMapping
    public PageInfo<VideoIndexVo> queryAll(Integer page, Integer size) {
        return this.mycollectionService.queryAll(page, size);
    }

//    /**
//     * 通过主键查询单条数据
//     *
//     * @param id 主键
//     * @return 单条数据
//     */

//    @GetMapping("{id}")
//    public Mycollection queryById(@PathVariable("id") Long id) {
//        return this.mycollectionService.queryById(id);
//    }

    /**
     * 新增数据
     *
     * @param mycollection 实体
     * @return 新增结果
     */
    @ApiOperation("收藏视频")
    @PostMapping
    public Mycollection add(@RequestBody Mycollection mycollection) {
        return this.mycollectionService.insert(mycollection);
    }


    /**
     * 删除数据
     *
     * @param videoId 主键
     * @return 删除是否成功
     */
    @ApiOperation("取消收藏，传vedioId")
    @DeleteMapping
    public Mycollection deleteById(@RequestParam("videoId") Long videoId) {
        return this.mycollectionService.deleteById(videoId);
    }

}

