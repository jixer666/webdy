package com.example.web.dao;

import org.apache.ibatis.annotations.Mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.web.entity.Following;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户关注分组表(Following)表数据库访问层
 *
 * @author makejava
 */
@Mapper
public interface FollowingDao extends BaseMapper<Following> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Following queryById(Long id);

    /**
     * 查询全部数据
     *
     * @return 对象列表
     */
    List<Following> queryAll();


    /**
     * 新增数据
     *
     * @param following 实例对象
     * @return 影响行数
     */
    int insert(Following following);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<Following> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<Following> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<Following> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<Following> entities);

    /**
     * 修改数据
     *
     * @param following 实例对象
     * @return 影响行数
     */
    int update(Following following);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

}

