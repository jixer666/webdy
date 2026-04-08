package com.example.web.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.web.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * (Article)表数据库访问层
 */
@Mapper
public interface ArticleDao extends BaseMapper<Article> {

    @Update("update article set collection_count=collection_count +1 where id = #{articleId}")
    void increCount(Long articleId);

    @Update("update article set collection_count=collection_count-1 where id = #{articleId}")
    void decreCount(Long articleId);

    @Select("select * from article limit 3")
    List<Article> selectThree();
}

