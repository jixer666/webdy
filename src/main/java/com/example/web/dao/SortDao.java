package com.example.web.dao;
import org.apache.ibatis.annotations.Mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.web.entity.Sort;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * (Sort)表数据库访问层
 *
 * @author makejava
 */
 @Mapper
public interface SortDao extends BaseMapper<Sort> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Sort queryById(Integer id);

    /**
     * 查询全部数据
     * @return 对象列表
     */
    List<Sort> queryAll();


    /**
     * 新增数据
     *
     * @param sort 实例对象
     * @return 影响行数
     */
    int insert(Sort sort);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<Sort> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<Sort> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<Sort> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<Sort> entities);

    /**
     * 修改数据
     *
     * @param sort 实例对象
     * @return 影响行数
     */
    int update(Sort sort);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

}

