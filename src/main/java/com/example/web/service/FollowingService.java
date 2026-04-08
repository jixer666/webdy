package com.example.web.service;

import com.example.web.vo.FollowingVo;
import com.github.pagehelper.PageInfo;
import com.example.web.entity.Following;


/**
 * 用户关注分组表(Following)表服务接口
 *
 * @author makejava
 */
public interface FollowingService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Following queryById(Long id);

    /**
     * 分页查询
     *
     * @return 查询结果
     */
    PageInfo<FollowingVo> queryAll(Integer page, Integer size, Integer isFollow, Integer userId);

    /**
     * 新增数据
     *
     * @param following 实例对象
     * @return 实例对象
     */
    Following insert(Following following);

    /**
     * 修改数据
     *
     * @param following 实例对象
     * @return 实例对象
     */
    Following update(Following following);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    Boolean deleteByFollowingId(Long follwingId);
}
