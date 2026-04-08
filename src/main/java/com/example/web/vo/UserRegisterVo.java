package com.example.web.vo;

import lombok.Data;


@Data
public class UserRegisterVo {


    /**
     * 用户名
     */
    private String username;
    /**
     * 密码
     */
    private String password;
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


}
