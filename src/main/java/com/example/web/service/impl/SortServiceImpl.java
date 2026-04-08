package com.example.web.service.impl;

import com.example.web.entity.Sort;
import com.example.web.dao.SortDao;
import com.example.web.service.SortService;
import org.springframework.stereotype.Service;

import java.util.List;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import javax.annotation.Resource;

/**
 * (Sort)表服务实现类
 *
 * @author makejava
 */
@Service("sortService")
public class SortServiceImpl implements SortService {
    @Resource
    private SortDao sortDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Sort queryById(Integer id) {
        return this.sortDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param page 页码
     * @param size 页大小
     * @return 查询结果
     */
    @Override
    public PageInfo<Sort> queryPage(Integer page, Integer size) {
        PageHelper.startPage(page, size);

        List<Sort> list = this.sortDao.queryAll();

        return new PageInfo<>(list);
    }

    /**
     * 新增数据
     *
     * @param sort 实例对象
     * @return 实例对象
     */
    @Override
    public Sort insert(Sort sort) {
        this.sortDao.insert(sort);
        return sort;
    }

    /**
     * 修改数据
     *
     * @param sort 实例对象
     * @return 实例对象
     */
    @Override
    public Sort update(Sort sort) {
        this.sortDao.update(sort);
        return this.queryById(sort.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer id) {
        return this.sortDao.deleteById(id) > 0;
    }

    @Override
    public List<Sort> queryAll() {
        return sortDao.queryAll();
    }
}
