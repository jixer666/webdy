package com.example.web.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Data
public class FollowingVo {
    /**
     * 主键id
     */
    private Long id;
    /**
     * 用户id
     */
    private Integer userId;


    //用户信息

    /**
     * 用户名
     */
    private String username;
    /**
     * 头像地址
     */
    private String avatar;
    /**
     * 个人简介
     */
    private String description;


    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
