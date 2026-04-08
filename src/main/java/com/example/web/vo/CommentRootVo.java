package com.example.web.vo;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("二级评论分页")
public class CommentRootVo {

    private List<Reply> replies;

    private Root root;

    private int count;




}
