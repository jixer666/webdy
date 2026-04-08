package com.example.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.web.dao.ArticleDao;
import com.example.web.entity.Article;

import com.example.web.service.ArticleService;

import com.example.web.vo.model.PageDto;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * (Article)表服务实现类
 */
@Service("articleService")
public class ArticleServiceImpl extends ServiceImpl<ArticleDao, Article>
        implements ArticleService {


    @Override
    public Article queryById(Long id) {
        Article article = this.getBaseMapper().selectById(id);

        return article;
    }


    @Override
    public PageInfo<Article> queryAll(PageDto pageDto) {
        PageHelper.startPage(pageDto.getPage(), pageDto.getSize());

        List<Article> list = this.getBaseMapper().selectList(pageDto.toQueryWrapper());


        return new PageInfo<>(list);
    }

    @Override
    public Article insert(Article article) {
        this.getBaseMapper().insert(article);
        return article;
    }

    @Override
    public Article update(Article article) {
        this.getBaseMapper().updateById(article);
        return this.queryById(article.getId());
    }

    @Override
    public List<Article> querryList() {
        return this.getBaseMapper().selectList(null);
    }

    @Override
    public boolean deleteById(Long id) {
        return this.getBaseMapper().deleteById(id) > 0;
    }


    @Override
    public void collectionArticle(Long articleId) {

        // 文章收藏数＋ 1
        this.getBaseMapper().increCount(articleId);
    }

    @Override
    public void unCollectionArticle(Long articleId) {
        // 收藏表删库


    }

    @Override
    public List<Article> sortArticle(Integer currentCategory) {
        if (0 == currentCategory) {
            return this.getBaseMapper().selectList(null);
        }
        return this.getBaseMapper().selectList(new LambdaQueryWrapper<Article>().eq(Article::getSort, currentCategory));

    }

    @Override
    public List<Article> select() {
        return this.getBaseMapper().selectThree();
    }

    @Override
    public PageInfo<Article> pageMyCollect(PageDto pageDto) {
        PageHelper.startPage(pageDto.getPage(), pageDto.getSize());

        List<Long> myCollectionList = null;
        List<Article> list = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(myCollectionList)) {
            QueryWrapper queryWrapper = pageDto.toQueryWrapper();
            queryWrapper.in("id", myCollectionList);
            list = this.getBaseMapper().selectList(queryWrapper);
        }

        return new PageInfo<>(list);
    }
}
