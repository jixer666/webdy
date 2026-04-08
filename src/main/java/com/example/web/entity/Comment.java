package com.example.web.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 *
 * @TableName comment
 */
@TableName(value ="comment")
@Data
public class Comment implements Serializable {
    /**
     * 评论id
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 视频的的 id
     */
    private Integer videoId;

    /**
     * 根id
     */
    private String root;

    /**
     * 被评论的评论的id
     */
    private String parent;

    /**
     * 留言内容
     */
    private String message;

    /**
     * 留言人的id
     */
    private Integer replyId;

    /**
     * 被留言的人的id
     */
    private Integer replyedId;

    /**
     * 当前留言的层级
     */
    private Integer level;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}
