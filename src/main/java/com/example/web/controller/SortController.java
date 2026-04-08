package com.example.web.controller;

import com.example.web.annotation.ResponseResult;
import com.github.pagehelper.PageInfo;
import com.example.web.entity.Sort;
import com.example.web.service.SortService;

import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * (Sort)表控制层
 *
 * @author makejava
 */
@Api(tags = "视频分类管理，√")
@ResponseResult
@RequestMapping("sort")
public class SortController {
    /**
     * 服务对象
     */
    @Resource
    private SortService sortService;

    /**
     * 分页查询
     *
     * @param page 页码
     * @param size 页长
     * @return 查询结果
     */
    @GetMapping
    public PageInfo<Sort> queryPage(Integer page, Integer size) {
        return this.sortService.queryPage(page, size);
    }

    /**
     * 查询全部分类
     *
     * @return
     */
    @GetMapping("queryAll")
    public List<Sort> queryAll() {
        return this.sortService.queryAll();
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */

    @GetMapping("{id}")
    public Sort queryById(@PathVariable("id") Integer id) {
        return this.sortService.queryById(id);
    }

    /**
     * 新增数据
     *
     * @param sort 实体
     * @return 新增结果
     */
    @PostMapping
    public Sort add(@RequestBody Sort sort) {
        return this.sortService.insert(sort);
    }

    /**
     * 编辑数据
     *
     * @param sort 实体
     * @return 编辑结果
     */
    @PutMapping
    public Sort edit(Sort sort) {
        return this.sortService.update(sort);
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @DeleteMapping
    public Boolean deleteById(Integer id) {
        return this.sortService.deleteById(id);
    }

}

