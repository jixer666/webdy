package com.example.web.controller;

import com.example.web.annotation.ResponseResult;
import com.example.web.vo.FollowingVo;
import com.github.pagehelper.PageInfo;
import com.example.web.entity.Following;
import com.example.web.service.FollowingService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 用户关注分组表(Following)表控制层
 *
 * @author makejava
 */
@Api(tags = "关注&粉丝√")
@ResponseResult
@RequestMapping("following")
public class FollowingController {
    /**
     * 服务对象
     */
    @Resource
    private FollowingService followingService;

    /**
     * 分页查询
     *
     * @param page 页码
     * @param size 页长
     * @return 查询结果
     */
    @ApiOperation("查询 关注 和 粉丝")
    @GetMapping
    public PageInfo<FollowingVo> queryAll(Integer page, Integer size,
                                          @ApiParam(name = "isFollow", value = "1 是查询关注信息列表，2是查询粉丝列表")
                                          @RequestParam Integer isFollow, Integer userId) {
        return this.followingService.queryAll(page, size, isFollow, userId);
    }


//    /**
//     * 通过主键查询单条数据
//     *
//     * @param id 主键
//     * @return 单条数据
//     */
//
//    @GetMapping("{id}")
//    public Following queryById(@PathVariable("id") Long id) {
//        return this.followingService.queryById(id);
//    }

    /**
     * 新增数据
     *
     * @param following 实体
     * @return 新增结果
     */
    @ApiOperation("新增关注，只需要传 follwingId 即可")
    @PostMapping
    public Following add(@RequestBody Following following) {
        return this.followingService.insert(following);
    }


    /**
     * 删除数据
     *
     * @param follwingId 关注的id
     * @return 删除是否成功
     */
    @ApiOperation("取消关注，解除关系")
    @DeleteMapping
    public Boolean deleteById(Long follwingId) {
        return this.followingService.deleteByFollowingId(follwingId);
    }

}

