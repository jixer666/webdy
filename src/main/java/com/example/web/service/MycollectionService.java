package com.example.web.service;

import com.example.web.vo.VideoIndexVo;
import com.github.pagehelper.PageInfo;
import com.example.web.entity.Mycollection;


/**
 * 收藏分组表(Mycollection)表服务接口
 *
 * @author makejava
 */
public interface MycollectionService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Mycollection queryById(Long id);

    /**
     * 分页查询
     *
     * @return 查询结果
     */
    PageInfo<VideoIndexVo> queryAll(Integer page, Integer size);

    /**
     * 新增数据
     *
     * @param mycollection 实例对象
     * @return 实例对象
     */
    Mycollection insert(Mycollection mycollection);


    /**
     * 通过主键删除数据
     *
     * @param videoId
     * @return 是否成功
     */
    Mycollection deleteById(Long videoId);

}
