package com.example.web.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;


@Data
@ApiModel("插入 留言")
public class MessageVo implements Serializable {

    /**
     * 评论id
     */
    @ApiModelProperty("评论的id")
    private Integer id;

    /**
     *
     */
    @ApiModelProperty("评论视频id")
    /**
     * 视频的 id
     */
    private Integer videoId;


    private String root;

    private String parent;


    private Integer replyId;


    private Reply reply;


}
