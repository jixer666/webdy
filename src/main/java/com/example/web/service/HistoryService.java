package com.example.web.service;
import com.example.web.vo.VideoIndexVo;
import com.github.pagehelper.PageInfo;
import com.example.web.entity.History;


/**
 * (History)表服务接口
 *
 * @author makejava
 */
public interface HistoryService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    History queryById(Integer id);

    /**
     * 分页查询
     * @return 查询结果
     */
    PageInfo<VideoIndexVo> queryAll(Integer page, Integer size);

    /**
     * 新增数据
     *
     * @param history 实例对象
     * @return 实例对象
     */
    History insert(History history);

    /**
     * 修改数据
     *
     * @param history 实例对象
     * @return 实例对象
     */
    History update(History history);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);

}
