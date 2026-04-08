package com.example.web.controller;
import com.example.web.annotation.ResponseResult;
import com.example.web.entity.History;
import com.example.web.vo.VideoIndexVo;
import com.github.pagehelper.PageInfo;
import com.example.web.service.HistoryService;

import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

/**
 * (History)表控制层
 *
 * @author makejava
 */
@Api(tags = "浏览历史")
@ResponseResult
@RequestMapping("history")
public class HistoryController {
    /**
     * 服务对象
     */
    @Resource
    private HistoryService historyService;

    /**
     * 分页查询
     *
     * @param page 页码
     * @param size  页长
     * @return 查询结果
     */
    @GetMapping
    public PageInfo<VideoIndexVo> queryAll(Integer page, Integer size) {
        return this.historyService.queryAll(page,size);
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */

//    @GetMapping("{id}")
//    public History queryById(@PathVariable("id") Integer id) {
//        return this.historyService.queryById(id);
//    }

    /**
     * 新增数据
     *
     * @param history 实体
     * @return 新增结果
     */
    @PostMapping
    public History add(@RequestBody History history) {
        return this.historyService.insert(history);
    }

    /**
     * 编辑数据
     *
     * @param history 实体
     * @return 编辑结果
     */
//    @PutMapping
//    public History edit(History history) {
//        return this.historyService.update(history);
//    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
//    @DeleteMapping
//    public Boolean deleteById(Integer id) {
//        return this.historyService.deleteById(id);
//    }

}

