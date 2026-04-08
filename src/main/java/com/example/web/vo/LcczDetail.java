package com.example.web.vo;

import lombok.Data;


@Data
public class LcczDetail {
    /*
     * 喜欢（点赞)数
     */
    private Long likeCount;
    private Boolean isLike;
    //评论数量
    private Long commentCount;

    //收藏数
    private Long collectionCount;
    private Boolean isCollection;

    //转发数
    private Long zzhuanfaCount;
}
