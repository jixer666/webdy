package com.example.web.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import com.example.web.dao.*;
import com.example.web.entity.*;
import com.example.web.enums.RedisConstant;
import com.example.web.exception.CustomException;
import com.example.web.service.FollowingService;
import com.example.web.service.UserService;
import com.example.web.util.RedisUtils;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.UserRegisterVo;
import com.example.web.vo.UserVo;
import com.example.web.vo.VideoIndexVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;

/**
 * (User)表服务实现类
 *
 * @author makejava
 */
@Slf4j
@Service("userService")
public class UserServiceImpl implements UserService {
    @Resource
    private UserDao userDao;

    @Resource
    private FollowingService followingService;

    @Resource
    private VideoLikeDao videoLikeDao;

    @Resource
    private VideoDao videoDao;

    @Resource
    private FollowingDao followingDao;

    @Resource
    private MycollectionDao collectionDao;

    @Resource
    private HistoryDao historyDao;


    @Override
    public User login(UserDTO userDTO) throws CustomException {
        User loginUser = null;
        String username = userDTO.getUsername();
        //  图像验证码
       // String code = String.valueOf(userDTO.getCode());
        if (StringUtils.hasLength(username)) {

            // 校验图像验证码是否正确
      //      String redisCaptchaCode = RedisUtils.getString(RedisConstant.CAPTCHA + userDTO.getUuid());
          //  if (Objects.equals(code, redisCaptchaCode)) {
                // 前端传递过来的密码，需要进行加密后跟数据库中的密码做比对的
                String password = userDTO.getPassword();
                String md5Password = SecureUtil.md5(password);


                List<User> userList = userDao.selectList(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
                for (User user : userList) {
                    // 前端传递过来的密码加密后和数据库中的密文进行比对
                    if (Objects.equals(user.getPassword(), md5Password)) {
                        log.info("用户名密码登录成功,用户名{},密码{}", username, password);


                        loginUser = user;
                    }
                }
        //    } else {
        //        throw new CustomException("图像验证码错误");
        //    }
        }


        return loginUser;
    }

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public UserVo queryById(Integer id) {

        final UserVo userVo = new UserVo();

        Integer userId = id;
        User localUser = ThreadLocalUtils.get();
        Integer localUserId = localUser.getId();

        User user1 = userDao.selectById(userId);
        BeanUtils.copyProperties(user1, userVo);

        //组装点赞数量
        //点赞数量 1、先查看是否发布过作品 3、从发布作品中遍历累加得到点赞总数
        final List<Video> videos = videoDao.selectList(new LambdaQueryWrapper<Video>().eq(Video::getUserId, userId));
        Long likeConut = 0L;
        for (Video video : videos
        ) {
            String key = RedisConstant.Video.LIKE_SET + video.getId();
            if (RedisUtils.hasKey(key)) {
                likeConut += RedisUtils.getSetCount(key);
            }
        }
        userVo.setLikeCount(likeConut);

        //粉丝

        userVo.setBefollwingCount(RedisUtils.hasKey(RedisConstant.User.FOLLOWING_SET + userId) ? RedisUtils.getSetCount(RedisConstant.User.FOLLOWING_SET + userId) : 0L);

        //关注
        userVo.setFollowingCount(followingDao.selectCount(new LambdaQueryWrapper<Following>().eq(Following::getFollwingId, userId)));
        //判断自己是否关注

        userVo.setIsFollow(RedisUtils.hasKey(RedisConstant.User.FOLLOWING_SET + userId) ? RedisUtils.getSet(RedisConstant.User.FOLLOWING_SET + userId).contains(String.valueOf(localUserId)) : false);

        //组装 个人videolist
        ArrayList<VideoIndexVo> videoIndexVos = new ArrayList<>();

        videos.stream().parallel().forEach(video -> {
            final VideoIndexVo indexVo = new VideoIndexVo();
            BeanUtils.copyProperties(video, indexVo);
            indexVo.setId(video.getId());
            indexVo.setVideoId(video.getId());


            //处理 点赞数量


            indexVo.setLikeCount(RedisUtils.hasKey(RedisConstant.Video.LIKE_SET + video.getId()) ? RedisUtils.getSetCount(RedisConstant.Video.LIKE_SET + video.getId()) : 0L);
            videoIndexVos.add(indexVo);
        });
        userVo.setVideoIndexVoList(videoIndexVos);


        return userVo;
    }

    /**
     * 分页查询
     *
     * @param page  页码
     * @param size  页大小
     * @param level
     * @return 查询结果
     */
    @Override
    public PageInfo<User> queryAll(Integer page, Integer size, Integer level) {
        PageHelper.startPage(page, size);
        final LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        // 1是管理员，2是会员用户
        if (!ObjectUtils.isEmpty(level)) {
            wrapper.eq(User::getLevel, level);
        }

        List<User> list = this.userDao.selectList(wrapper);

        return new PageInfo<>(list);
    }

    /**
     * 新增数据
     *
     * @param userRegisterVo 实例对象
     * @return 实例对象
     */
    @Override
    public User insert(UserRegisterVo userRegisterVo) {
        final User user = new User();

        BeanUtils.copyProperties(userRegisterVo, user);
        log.info("账号注册成功==》账号{},密码{}", user.getUsername(), user.getPassword());
        //设置user
        user.setIsDelete(0);
        user.setPassword(SecureUtil.md5(user.getPassword()));
        user.setLikeCount(0L);
        user.setFollowingCount(0L);
        user.setBefollwingCount(0L);
        this.userDao.insert(user);

        return user;
    }

    /**
     * 修改数据
     *
     * @param user 实例对象
     * @return 实例对象
     */
    @Override
    public User update(User user) {
        if (!ObjectUtils.isEmpty(user.getPassword())) {
            user.setPassword(SecureUtil.md5(user.getPassword()));
        }
        this.userDao.update(user);
        return user;
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer id) {

        //删除收藏 喜欢 点赞 视频 浏览历史
        collectionDao.delete(new LambdaQueryWrapper<Mycollection>().eq(Mycollection::getVideoId, id));
        RedisUtils.deleteKey(RedisConstant.Video.COLLECTION_SET + id);
        videoLikeDao.delete(new LambdaQueryWrapper<VideoLike>().eq(VideoLike::getVideoId, id));
        RedisUtils.deleteKey(RedisConstant.Video.LIKE_SET + id);

        historyDao.delete(new LambdaQueryWrapper<History>().eq(History::getVideoId, id));


        return this.userDao.deleteById(id) > 0;
    }


    @Override
    public UserVo getSelf() {

        final UserVo userVo = new UserVo();
        User user = ThreadLocalUtils.get();
        Integer userId = user.getId();


        User user1 = userDao.selectById(userId);
        BeanUtils.copyProperties(user1, userVo);
        userVo.setName(user1.getName());

        //组装点赞数量
        //点赞数量 1、先查看是否发布过作品 3、从发布作品中遍历累加得到点赞总数
        final List<Video> videos = videoDao.selectList(new LambdaQueryWrapper<Video>().eq(Video::getUserId, userId));
        AtomicReference<Long> likeConut = new AtomicReference<>(0L);

        videos.stream().parallel().forEach(video -> {
            String key = RedisConstant.Video.LIKE_SET + video.getId();
            if (RedisUtils.hasKey(key)) {
                likeConut.updateAndGet(v -> v + RedisUtils.getSetCount(key));
            } else {
                likeConut.updateAndGet(v -> v + 0);
            }
            ;
        });


        userVo.setLikeCount(likeConut.get());
        //粉丝数
        userVo.setBefollwingCount((RedisUtils.hasKey(RedisConstant.User.FOLLOWING_SET + userId) ? RedisUtils.getSetCount(RedisConstant.User.FOLLOWING_SET + userId) : 0L));

        /**
         * 关注人数 followingCount
         * 数据库查
         */
        //关注数量
        userVo.setFollowingCount(followingDao.selectCount(new LambdaQueryWrapper<Following>().eq(Following::getFollwingId, userId)));

        //组装 个人videolist
        ArrayList<VideoIndexVo> videoIndexVos = new ArrayList<>();
        videos.stream().parallel().forEach(video -> {
            final VideoIndexVo indexVo = new VideoIndexVo();
            BeanUtils.copyProperties(video, indexVo);
            indexVo.setVideoId(video.getId());
            indexVo.setId(video.getId());
            //处理 点赞数量
            indexVo.setLikeCount(RedisUtils.hasKey(RedisConstant.Video.LIKE_SET + video.getId()) ? RedisUtils.getSetCount(RedisConstant.Video.LIKE_SET + video.getId()) : 0L);
            videoIndexVos.add(indexVo);
        });
        userVo.setVideoIndexVoList(videoIndexVos);


        return userVo;
    }
}
