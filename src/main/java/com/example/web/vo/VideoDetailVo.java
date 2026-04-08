package com.example.web.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Data
public class VideoDetailVo {

    /*
     * 用户信息
     * */
    private UserDetail userDetail;


    /*
     * 视频信息
     * */

    private VideoDetail videoDetail;



    /*
     * 点赞 收藏 转发 评论
     * */

    private LcczDetail lcczDetail;


    // 视频数量
    private Long videoCount;

    //视频创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

}
