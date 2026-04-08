package com.example.web.entity;

import java.time.LocalDateTime;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
/**
 * 视频投稿记录表(Video)实体类
 *
 * @author makejava
 */
public class Video implements Serializable {
    private static final long serialVersionUID = -89284134298293200L;
    /**
     * 主键id
     */
    private Long id;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 分类id
     */
    private Long sortId;
    /**
     * 视频链接
     */
    private String url;
    /**
     * 封面链接
     */
    private String thumbnail;
    /**
     * 视频标题
     */
    private String title;
    /**
     * 视频类型：0原创 1转载
     */
    private Integer type;
    /**
     * 视频时长
     */
    private String time;
    /**
     * 视频发布地址
     */
    private String address;

    /**
     * 视频简介
     */
    private String description;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

}

