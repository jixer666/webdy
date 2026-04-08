//package com.example.webdouying;
//
//import com.example.webdouying.dao.FollowingDao;
//import com.example.webdouying.dao.UserDao;
//import com.example.webdouying.entity.Following;
//import com.example.webdouying.entity.User;
//import com.example.webdouying.util.Mp4Utils;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.List;
//
//@SpringBootTest
//class WebdouyingApplicationTests {
//
//    @Autowired
//    UserDao userDao;
//    @Autowired
//    FollowingDao followingDao;
//
//    @Test
//    void contextLoads() throws Exception {
//        final String s = Mp4Utils.randomGrabberFFmpegVideoImage("D:\\data\\client\\file\\video\\1\\63419eb9-90be-4f68-adec-e0e50b56ecf9.mp4");
//        System.out.println("拿到的路径是==》" + s);
//    }
//
//    @Test
//    void test() {
//
//        List<String> strings = Arrays.asList("1b85995d-ca38-40ec-8c86-de19212d5e33.jpg",
//                "2b10bb5c-4164-456d-9e47-0b35e1170647.jpg",
//                "4ceaa243-4229-4066-b37e-9fcf41fc8b67.jpg",
//                "5a5cdd14-272f-4083-8928-17a13e2b37b6.jpg",
//                "06b0a978-5973-4659-a5ee-bbe1065200cf.jpg",
//                "7a8d2318-7f42-4b7e-93cb-3a58541dab3a.jpg");
//
//        for (int i = 0; i < 50; i++) {
//            // 用字母随机生成username
//            StringBuilder username = new StringBuilder();
//            for (int j = 0; j < 6; j++) {
//                int random = (int) (Math.random() * 26 + 97);
//                username.append((char) random);
//            }
//            User user = new User();
//            user.setAvatar("http://localhost:8080/file/" + strings.get((int) (Math.random() * 6)));
//            user.setName(username.toString());
//            user.setUsername(username.toString());
//            user.setPassword("e10adc3949ba59abbe56e057f20f883e");
//            userDao.insert(user);
//            Following following = new Following();
//            following.setUserId(user.getId());
//            following.setFollwingId(2);
//            following.setCreateTime(LocalDateTime.now());
//            followingDao.insert(following);
//        }
//
//
//
//
//    }
//
//
//}
