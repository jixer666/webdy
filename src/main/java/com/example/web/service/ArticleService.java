package com.example.web.service;

import com.example.web.entity.Article;
import com.example.web.vo.model.PageDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * (Article)表服务接口
 */
public interface ArticleService {

    Article queryById(Long id);

    PageInfo<Article> queryAll(PageDto pageDto);

    Article insert(Article article);

    Article update(Article article);

    boolean deleteById(Long id);

    List<Article> querryList();

    void collectionArticle(Long articleId);

    void unCollectionArticle(Long articleId);

    PageInfo<Article> pageMyCollect(PageDto pageDto);

    List<Article> sortArticle(Integer currentCategory);

    List<Article> select();
}
