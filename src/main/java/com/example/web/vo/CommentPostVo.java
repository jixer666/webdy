package com.example.web.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;



@ApiModel("插入评论模型")
@Data
public class CommentPostVo implements Serializable {

    /**
     *
     */
    @ApiModelProperty("视频id")
    private Integer videoId;
    ;

    /**
     *
     */
    @ApiModelProperty("一级评论id，如果本身是一级评论，则插入0")
    private String root;

    /**
     *
     */
    @ApiModelProperty("被评论的评论id")
    private String parent;

    /**
     *
     */
    @ApiModelProperty("评论的消息")
    /*
     *一级：message： 期待1
     * 二级：message：期待2
     * 三级：message：回复@立青：期待3
     * */

    private String message;


    @ApiModelProperty("用户id")
    private int replyId;


    /**
     *
     */
    @ApiModelProperty("被评论的用户的id")
    private Integer replyedId;

    /**
     *
     */


}
