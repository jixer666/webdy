package com.example.web.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

@ApiModel
@Data
public class Reply implements Serializable {

    @ApiModelProperty("评论的id")
    private Integer id;

    /**
     *
     */
    @ApiModelProperty("视频的id")
    private Integer videoId;


    private String root;

    private String parent;



    private Integer replyId;

    private UserReply member;

    private Content content;

    //是否点赞
    private Boolean isLike;

    //点赞数量
    private Long likeCount;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;



}
