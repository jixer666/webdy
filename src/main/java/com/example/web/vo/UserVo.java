package com.example.web.vo;

import lombok.Data;

import java.util.List;


@Data
public class UserVo {
    private Integer id;
    /**
     * 用户名
     */
    private String username;

    /**
     * 真名
     */
    private String name;
    /**
     * 电话
     */
    private String phone;
    /**
     * 1是管理员，2是会员用户，3是普通用户
     */
    private Integer level;

    /**
     * 头像地址
     */
    private String avatar;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 居住地
     */
    private String address;

    /**
     * 个人简介
     */
    private String description;
    /**
     * 关注人数 followingCount
     * 数据库查
     */
    private Long followingCount;

    private Long likeCount;

    //判断自己是否关注 默认为false
    private Boolean isFollow = false;

    /**
     * 粉丝数量
     * redis中查
     */
    private Long befollwingCount;

    private List<VideoIndexVo> videoIndexVoList;

}
