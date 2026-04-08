package com.example.web.vo;

import lombok.Data;


@Data
public class VideoVo {

    //up主信息
    private Long userId;

    private String avatar;

    private String name;

    private Boolean isFollow;


    //视频信息
    private Long videoId;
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
     * 视频简介
     */
    private String description;

    /*
     * 视频地址
     * */
    private String address;

    //是否喜欢
    private Boolean isLike;

    //是否收藏
    private Boolean isCollection;

    //
    private Long likeCount;

    private Long commentCount;

    private Long collectionCount;

    private Long zhuanfaCount;


}
