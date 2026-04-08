package com.example.web.vo;

import lombok.Data;


@Data
public class UserDetail {
    //用户的id
    private Long userId;

    /**
     * 头像地址
     */
    private String avatar;

    //判断自己是否关注 默认为false
    private Boolean isFollow = false;

    private String name;
}
