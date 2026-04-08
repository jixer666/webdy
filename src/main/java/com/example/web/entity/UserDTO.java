package com.example.web.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author
 * description:
 **/
@ApiModel("登入模型")
@Data
public class UserDTO {

    private String username;

    private String password;

//    @ApiModelProperty("验证码")
//    private int code;
//
//    String uuid;

    /**
     * 1是管理员，2是会员用户，3是普通用户
     */
    @ApiModelProperty("1是管理员，2是会员用户，3是普通用户")
    private Integer level;
}
