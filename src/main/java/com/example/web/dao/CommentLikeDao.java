package com.example.web.dao;

import org.apache.ibatis.annotations.Mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.web.entity.CommentLike;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (CommentLike)表数据库访问层
 *
 * @author makejava
 */
@Mapper
public interface CommentLikeDao extends BaseMapper<CommentLike> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    CommentLike queryById(Integer id);

    /**
     * 查询全部数据
     *
     * @return 对象列表
     */
    List<CommentLike> queryAll();


    /**
     * 新增数据
     *
     * @param commentLike 实例对象
     * @return 影响行数
     */
    int insert(CommentLike commentLike);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<CommentLike> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<CommentLike> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<CommentLike> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<CommentLike> entities);

    /**
     * 修改数据
     *
     * @param commentLike 实例对象
     * @return 影响行数
     */
    int update(CommentLike commentLike);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

}

