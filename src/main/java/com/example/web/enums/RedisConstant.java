package com.example.web.enums;

/**
 * Redis常量
 *
 * @author zed
 */
public interface RedisConstant {
    // 图像验证码
    String CAPTCHA = "webdy:captcha:";
    // 短信验证码
    String USER = "user:";




    public static class Video {
        //存储所有的 video set
        public static String ALL_VIDEO ="webdy:all_video:";

        public static String VIDEO_HOT_ZSET = "webdy:video_hot_zset:";

        // 视频喜欢的集合
        public static String LIKE_SET = "webdy:VIDEO_LIKE_SET:";


        // 视频收藏数量
        public static String COLLECTION_SET = "webdy:VIDEO_COLLECTION_SET:";

        //视频转发数量
        public static String ZHUAN_FA_COUNT = "webdy:VIDEO_ZHUAN_FA_COUNT:";
        //评论数量
        public static String COMMENT_COUNT = "webdy:VIDEO_COMMENT_COUNT:";

    }

    public static class COMMENT {
        //评论的 点赞集合
        public static String LIKE_SET = "webdy:COMMENT_LIKE_SET:";

    }

    public static class Zset{
        //周热门
        public static String WEEK_HOT_ZSET = "webdy:WEEK_HOT_ZSET";
    }

    public static class User{
        //粉丝数
        public static String FOLLOWING_SET = "webdy:FOLLOWING_SET";
        //关注数量

    }



}




