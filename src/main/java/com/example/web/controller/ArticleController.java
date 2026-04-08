package com.example.web.controller;



import com.example.web.entity.Article;
import com.example.web.entity.Video;
import com.example.web.service.ArticleService;

import com.example.web.annotation.ResponseResult;
import com.example.web.vo.model.PageDto;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * (Article)表控制层
 */
@Api(tags = "文章模块√")
@ResponseResult
@RequestMapping("article")
public class ArticleController {

    public static final String modelName = "文章模块";
    /**
     * 服务对象
     */
    @Resource
    private ArticleService articleService;


    @ApiOperation("1、查看文章")
    @PostMapping("/page")
    public PageInfo<Article> queryAll(@RequestBody PageDto pageDto) {
        return this.articleService.queryAll(pageDto);
    }

    @ApiOperation("1、查看文章")
    @PostMapping("/pageMyCollect")
    public PageInfo<Article> pageMyCollect(@RequestBody PageDto pageDto) {
        return this.articleService.pageMyCollect(pageDto);
    }

    @ApiOperation("1、根据分类查看文章")
    @GetMapping("/sortArticle")
    public List<Article> sortArticle(Integer currentCategory) {
        return this.articleService.sortArticle(currentCategory);
    }

    @ApiOperation(modelName + " list查询")
    @GetMapping("/list")
    public List<Article> querryList() {
        return this.articleService.querryList();
    }

    @ApiOperation(modelName + " list查询")
    @GetMapping("/select")
    public List<Article> select() {
        return this.articleService.select();
    }


    @ApiOperation("通过主键查询单条 " + modelName + " 数据")
    @GetMapping("/detail")
    public Article queryById(@RequestParam("id") Long id) {
        return this.articleService.queryById(id);
    }

    @ApiOperation("新增 " + modelName + " 数据")
    @PostMapping("/save")
    public Article add(@RequestBody Article article) {
        return this.articleService.insert(article);
    }

    @ApiOperation("编辑 " + modelName + " 数据")
    @PostMapping("/updateById")
    public Article edit(@RequestBody Article article) {
        return this.articleService.update(article);
    }

    @ApiOperation("通过id 删除 " + modelName + " 数据")
    @DeleteMapping("/delete")
    public Boolean deleteById(@RequestParam("id") Long id) {
        return this.articleService.deleteById(id);
    }






}

