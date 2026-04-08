package com.example.web.util;

import com.alibaba.ttl.TransmittableThreadLocal;
import com.example.web.entity.User;

/**
 * 线程本地工具类
 *
 */
public class ThreadLocalUtils {

    private static ThreadLocal<User> threadLocal = new TransmittableThreadLocal<>();

    public static void set(User user) {
        threadLocal.set(user);
    }

    public static User get() {
        return threadLocal.get();
    }

    public static void remove(){
        threadLocal.remove();
    }

}
