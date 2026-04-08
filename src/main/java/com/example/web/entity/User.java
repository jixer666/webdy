package com.example.web.entity;

import java.util.Date;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * (User)实体类
 *
 * @author makejava
 */
public class User implements Serializable {
    private static final long serialVersionUID = 945881494626690623L;

    private Integer id;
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
     * 0正常 1删除
     */
    private Integer isDelete;
    /**
     * 头像地址
     */
    private String avatar;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 追随人数
     */
    private Long followingCount;

    private Long likeCount;
    /**
     * 粉丝数量
     */
    private Long befollwingCount;
    /**
     * 居住地
     */
    private String address;
    /**
     * 个人简介
     */
    private String description;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 创建人
     */
    private String creater;
    /**
     * 更新时间
     */
    private Date updateTime;
    /**
     * 更新人
     */
    private String updater;


}

