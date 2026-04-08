

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '评论id',
  `video_id` int(0) NULL DEFAULT NULL COMMENT '视频的的 id',
  `root` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '根id',
  `parent` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '被评论的评论的id',
  `message` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '留言内容',
  `reply_id` int(0) NULL DEFAULT NULL COMMENT '留言人的id',
  `replyed_id` int(0) NULL DEFAULT NULL COMMENT '被留言的人的id',
  `level` int(0) NULL DEFAULT NULL COMMENT '当前留言的层级',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `index_parent`(`parent`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 129 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;



DROP TABLE IF EXISTS `following`;
CREATE TABLE `following`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '被关注用户id',
  `follwing_id` int(0) NULL DEFAULT NULL COMMENT '追随人的id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 714 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户关注分组表' ROW_FORMAT = Dynamic;

DROP TABLE IF EXISTS `history`;
CREATE TABLE `history`  (
  `id` int(0) NOT NULL AUTO_INCREMENT,
  `video_id` int(0) NULL DEFAULT NULL,
  `user_id` int(0) NULL DEFAULT NULL,
  `create_time` datetime(0) NULL DEFAULT NULL,
  `stay_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '视频停留时长',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

DROP TABLE IF EXISTS `mycollection`;
CREATE TABLE `mycollection`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `video_id` bigint(0) NULL DEFAULT NULL COMMENT '视频id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '收藏分组表' ROW_FORMAT = Dynamic;


DROP TABLE IF EXISTS `sort`;
CREATE TABLE `sort`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类名字',
  `introduction` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类的描述',
  `picurl` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片地址',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sort
-- ----------------------------
INSERT INTO `sort` VALUES (7, '感情', '人类感情模块', 'D:\\data\\client\\avatar\\16df82ca-5a10-44fb-9870-b5b5648e21b5image\\jpg', '2023-04-17 23:27:03');
INSERT INTO `sort` VALUES (8, '美女', '美女模块', NULL, NULL);
INSERT INTO `sort` VALUES (9, '音乐', '音乐模块', NULL, NULL);
INSERT INTO `sort` VALUES (10, '搞笑', '搞笑模块', NULL, NULL);
INSERT INTO `sort` VALUES (11, '动物', '动物模块', NULL, NULL);
INSERT INTO `sort` VALUES (13, '测试2', '测试2', NULL, '2023-04-30 14:39:12');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int(0) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '密码',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '真名',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电话',
  `level` tinyint(0) NULL DEFAULT 2 COMMENT '1是管理员，2是会员用户，3是普通用户',
  `is_delete` tinyint(1) NULL DEFAULT 0 COMMENT '0正常 1删除',
  `avatar` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '头像地址',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `following_count` bigint(0) NULL DEFAULT 0 COMMENT '追随人数',
  `like_count` bigint(0) NULL DEFAULT 0,
  `beFollwing_count` bigint(0) NULL DEFAULT 0 COMMENT '粉丝数量',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '居住地',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '个人简介',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `creater` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `updater` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 725 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (2, 'cangshu', 'e10adc3949ba59abbe56e057f20f883e', '仓鼠', '16683377597', 2, 0, 'http://localhost:9091/file/f4c1e406-cace-488c-9090-2547580c851d.jpg', '20171040306@qq.com', NULL, NULL, NULL, NULL, NULL, '2023-02-28 18:15:04', NULL, NULL, NULL);
INSERT INTO `user` VALUES (7, 'admin', 'e10adc3949ba59abbe56e057f20f883e', 'admin', '16683377597', 1, 0, 'http://localhost:9091/file/f4c1e406-cace-488c-9090-2547580c851d.jpg', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (15, 'liqing', 'e10adc3949ba59abbe56e057f20f883e', '立青', '16227975119', 2, 0, 'http://localhost:9091/file/f4c1e406-cace-488c-9090-2547580c851d.jpg', '20171040306@qq.com', 0, 0, 0, '四川宜宾', '立青呀', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (17, 'xiaoaila', 'e10adc3949ba59abbe56e057f20f883e', '小爱', 'xxx', 2, 0, 'http://localhost:9091/file/f4c1e406-cace-488c-9090-2547580c851d.jpg', NULL, NULL, NULL, NULL, '四川广安', '我是小爱同学，分享关于爱情视频', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (18, 'yingying', 'e10adc3949ba59abbe56e057f20f883e', '盈盈', '', 2, 0, 'http://localhost:9091/file/f4c1e406-cace-488c-9090-2547580c851d.jpg', NULL, NULL, NULL, NULL, '四川广安', '盈盈晚夏', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (19, 'music', 'e10adc3949ba59abbe56e057f20f883e', 'musicMaster', '', 2, 0, 'http://localhost:9091/file/f4c1e406-cace-488c-9090-2547580c851d.jpg', NULL, NULL, NULL, NULL, '四川广安', 'musicMaster', NULL, NULL, NULL, NULL);
INSERT INTO `user` VALUES (20, 'interest', 'e10adc3949ba59abbe56e057f20f883e', 'interesting', NULL, 2, 0, 'http://localhost:9091/file/f4c1e406-cace-488c-9090-2547580c851d.jpg', NULL, NULL, NULL, NULL, '四川', 'interesting', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for video
-- ----------------------------
DROP TABLE IF EXISTS `video`;
CREATE TABLE `video`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `sort_id` bigint(0) NULL DEFAULT NULL COMMENT '分类id',
  `url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '视频链接',
  `thumbnail` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '封面链接',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '视频标题',
  `type` int(0) NOT NULL COMMENT '视频类型：0原创 1转载',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '视频时长',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '视频发布地址',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '视频简介',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 98 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '视频投稿记录表' ROW_FORMAT = Dynamic;


DROP TABLE IF EXISTS `video_collection`;
CREATE TABLE `video_collection`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `video_id` bigint(0) NULL DEFAULT NULL COMMENT '视频投稿id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '视频收藏记录表' ROW_FORMAT = Dynamic;


-- ----------------------------
DROP TABLE IF EXISTS `video_like`;
CREATE TABLE `video_like`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `video_id` bigint(0) NOT NULL COMMENT '视频投稿id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 69 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '视频点赞记录表' ROW_FORMAT = Dynamic;



SET FOREIGN_KEY_CHECKS = 1;
