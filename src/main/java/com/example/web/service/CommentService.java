package com.example.web.service;

import com.example.web.vo.CommentPostVo;
import com.example.web.vo.CommentRootVo;
import com.example.web.vo.MessageVo;
import com.github.pagehelper.PageInfo;

/**
* @author ADMIN
* @description 针对表【comment】的数据库操作Service
*/
public interface CommentService  {


    MessageVo save(CommentPostVo commentPostVo);

    CommentRootVo listComments(String rootId);

    PageInfo<CommentRootVo> listAllComments(Long messageBoardId, int size, int current);


    Boolean deleteById(Integer id, Long userId, Long videoId);
}
