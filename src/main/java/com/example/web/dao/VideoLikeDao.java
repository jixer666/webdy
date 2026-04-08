package com.example.web.dao;

import org.apache.ibatis.annotations.Mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.web.entity.VideoLike;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 视频点赞记录表(VideoLike)表数据库访问层
 *
 * @author makejava
 */
@Mapper
public interface VideoLikeDao extends BaseMapper<VideoLike> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    VideoLike queryById(Long id);

    /**
     * 查询全部数据
     *
     * @return 对象列表
     */
    List<VideoLike> queryAll();


    /**
     * 新增数据
     *
     * @param videoLike 实例对象
     * @return 影响行数
     */
    int insert(VideoLike videoLike);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<VideoLike> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<VideoLike> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<VideoLike> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<VideoLike> entities);

    /**
     * 修改数据
     *
     * @param videoLike 实例对象
     * @return 影响行数
     */
    int update(VideoLike videoLike);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    @Select("SELECT DISTINCT(video_id) from video_like LIMIT 10")
    List<Long> selectDinstinctVideo();
}

