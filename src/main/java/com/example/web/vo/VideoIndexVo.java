package com.example.web.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Data
public class VideoIndexVo {


    private Long id;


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
     * 喜欢数
     */
    private Long likeCount;

    /**
     * 视频时长
     */
    private String time;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    //用户名
    private String name;

}
