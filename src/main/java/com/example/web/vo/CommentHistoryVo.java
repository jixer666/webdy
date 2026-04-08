package com.example.web.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;


@Data
public class CommentHistoryVo implements Serializable {
    /**
     * 评论id
     */
    private Integer id;
    /**
     * 商品id
     */
    private Integer goodsId;

    /*
     * 商品名字
     * */
    private String goodsName;
    /**
     * 评论的数据
     */
    private String message;
    /**
     * 评论人的id
     */
    private Integer replyId;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /**
     * 评论图片
     */
    private String picurl;

    /*
     *评论的 等级数量
     * */
    private int grade;


}
