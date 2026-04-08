package com.example.web.enums;

/**
 * @author
 * description: 等级制度
 **/

public enum LevelType {

    ADMIN(1, "管理员"),
    VIP(2, "会员"),
    CUSTOMER(3, "普通用户");


    int code;
    String indetity;


    LevelType(int code, String indetity) {
        this.code = code;
        this.indetity = indetity;
    }

    public int getCode() {
        return code;
    }

    public String getIndetity() {
        return indetity;
    }
}
