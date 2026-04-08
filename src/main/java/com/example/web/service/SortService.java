package com.example.web.service;

import com.github.pagehelper.PageInfo;
import com.example.web.entity.Sort;

import java.util.List;


/**
 * (Sort)表服务接口
 *
 * @author makejava
 */
public interface SortService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Sort queryById(Integer id);

    /**
     * 分页查询
     *
     * @return 查询结果
     */
    PageInfo<Sort> queryPage(Integer page, Integer size);

    /**
     * 新增数据
     *
     * @param sort 实例对象
     * @return 实例对象
     */
    Sort insert(Sort sort);

    /**
     * 修改数据
     *
     * @param sort 实例对象
     * @return 实例对象
     */
    Sort update(Sort sort);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);

    List<Sort> queryAll();

}
