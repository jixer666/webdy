package com.example.web.util;

import java.util.UUID;

/**
 * 字符串工具类
 *
 */
public class StringUtils {

    public static String getUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
