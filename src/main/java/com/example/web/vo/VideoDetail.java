package com.example.web.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Data
public class VideoDetail {

    //拿到video的封面 喜欢数量 Title
    private Long videoId;
    /**
     * 分类id
     */
    private Long sortId;
    /**
     * 封面链接
     */
    private String thumbnail;
    /**
     * 视频标题
     */
    private String title;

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
     * 视频类型：0原创 1转载
     */
    private Integer type;
    /**
     * 视频链接
     */
    private String url;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

}
