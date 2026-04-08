package com.example.web.vo;

import lombok.Data;

import java.util.Date;


@Data
public class VideoLikeVo {

    private static final long serialVersionUID = -16657443179210930L;
    /**
     * 主键id
     */
    private Long id;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 视频投稿id
     */
    private Long videoId;
    /**
     * 创建时间
     */
    private Date createTime;

    /*
     * 是否喜欢 1是喜欢，2是不喜欢
     *
     * */
    private int isLike;

    private String videoTitle;

    private String indexPicture;

    private Long likeCount;


}
