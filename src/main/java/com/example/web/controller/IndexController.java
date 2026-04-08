package com.example.web.controller;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.web.annotation.ResponseResult;
import com.example.web.dao.FollowingDao;
import com.example.web.dao.UserDao;
import com.example.web.dao.VideoDao;
import com.example.web.entity.Following;
import com.example.web.entity.User;
import com.example.web.enums.RedisConstant;
import com.example.web.service.IndexService;
import com.example.web.service.UserService;
import com.example.web.service.VideoService;
import com.example.web.util.RedisUtils;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author
 * description:
 **/
@Slf4j
@Api(tags = "首页")
@ResponseResult
@RequestMapping("index")
public class IndexController {


    @Resource
    private VideoService videoService;

    @Resource
    private UserService userService;

    @Resource
    private FollowingDao followingDao;

    @Resource
    private UserDao userDao;



    @Resource
    private RedisTemplate<String, String> redisTemplate;

    @Resource
    private IndexService indexService;

    @SneakyThrows
    @ApiOperation("根据title 模糊搜索视频")
    @GetMapping("searchVideo")
    public PageInfo<VideoDetailVo> searchVideo(String keyword) {

        return indexService.searchVideo(keyword);
    }

    @ApiOperation("根据videoId 搜索视频")
    @GetMapping("searchVideoById")
    public VideoDetailVo searchVideoById(Integer videoId) {

        return indexService.searchVideoById(videoId);
    }


    /*
     * 推荐算法
     *  项目启动数据库视频数据全部数据放到set里面 ，每次弹出 10条，之后对10条记录做分析 找出排名靠前的，拿到分类 经过4次操作，之后渐渐只推此类视频
     * */
    @ApiOperation("推荐")
    @GetMapping("/recomment")
    public Map<String, Object> recommend(Integer count) {

        PageHelper.startPage(1, count);
        final List<VideoVo> videoVos = new ArrayList<>();
        User user = ThreadLocalUtils.get();
        Integer userId = user.getId();
        String key = RedisConstant.Video.ALL_VIDEO + userId;


        List<String> videoListString = redisTemplate.opsForSet().pop(key, count);

        videoListString.stream().parallel().forEach(videoString -> {


            VideoVo videoVo = JSON.parseObject(videoString, VideoVo.class);
            //组装vo
            //处理点赞 收藏 喜欢 转发
            videoVo.setIsCollection(RedisUtils.hasKey(RedisConstant.Video.COLLECTION_SET + videoVo.getVideoId()) ? RedisUtils.isSetHas(RedisConstant.Video.COLLECTION_SET + videoVo.getVideoId(), userId.toString()) : false);
            videoVo.setIsLike(RedisUtils.hasKey(RedisConstant.Video.LIKE_SET + videoVo.getVideoId()) ? RedisUtils.isSetHas(RedisConstant.Video.LIKE_SET + videoVo.getVideoId(), userId.toString()) : false);

            videoVo.setLikeCount(RedisUtils.hasKey(RedisConstant.Video.LIKE_SET + videoVo.getVideoId()) ? RedisUtils.getSetCount(RedisConstant.Video.LIKE_SET + videoVo.getVideoId()) : 0);
            videoVo.setCollectionCount(RedisUtils.hasKey(RedisConstant.Video.COLLECTION_SET + videoVo.getVideoId()) ? RedisUtils.getSetCount(RedisConstant.Video.COLLECTION_SET + videoVo.getVideoId()) : 0);
            videoVo.setZhuanfaCount(RedisUtils.hasKey(RedisConstant.Video.ZHUAN_FA_COUNT + videoVo.getVideoId()) ? RedisUtils.getCount(RedisConstant.Video.ZHUAN_FA_COUNT + videoVo.getVideoId()) : 0);
            videoVo.setCommentCount(RedisUtils.hasKey(RedisConstant.Video.COMMENT_COUNT + videoVo.getVideoId()) ? RedisUtils.getCount(RedisConstant.Video.COMMENT_COUNT + videoVo.getVideoId()) : 0);
            //处理user信息

            videoVo.setName(userDao.selectById(videoVo.getUserId()).getName());
            videoVo.setIsFollow(RedisUtils.hasKey(RedisConstant.User.FOLLOWING_SET + videoVo.getUserId()) ? RedisUtils.isSetHas(RedisConstant.User.FOLLOWING_SET + videoVo.getUserId().toString(), userId.toString()) : false);
            videoVos.add(videoVo);

        });

        Map<String, Object> map = new HashMap<>();
        map.put("count", videoVos.size());
        map.put("leaveCount", redisTemplate.opsForSet().size(key));
        map.put("list", videoVos);
        return map;
    }


    /*
     * 查看自己关注的 视频
     * 1、拿到自己关注的 up，然后查询 一个月 他们发布的视频 按照排序
     * */
    @ApiOperation("关注√")
    @GetMapping("/myFollowing")
    public List<VideoDetailVo> myFollowing() {

        User user = ThreadLocalUtils.get();
        Integer userId = user.getId();
        final List<Following> followings = followingDao.selectList(new LambdaQueryWrapper<Following>().eq(Following::getFollwingId, userId));

        List<VideoDetailVo> list = new ArrayList<>();

        followings.stream().parallel().forEach(following -> {
            try {
                User user2 = ThreadLocalUtils.get();

                List<VideoDetailVo> videoDetail = indexService.getVideoDetail(Long.valueOf(following.getUserId()), null, user2.getId());

                if (videoDetail.size() != 0) {
                    list.addAll(videoDetail);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }


        });


        List<VideoDetailVo> collect = new ArrayList<>();
        if (!CollectionUtils.isEmpty(list)) {
            collect = list.stream().sorted(Comparator.comparing(VideoDetailVo::getCreateTime).reversed()).collect(Collectors.toList());
        }


        return collect;
    }

    @ApiOperation("我的√")
    @GetMapping("/mySelf")
    public UserVo mySelf() {
        final UserVo self = userService.getSelf();
        return self;
    }

    /*
     * redis的排序做
     * zset hotvideo:
     * */
    @ApiOperation("热点视频√")
    @GetMapping("/hot")
    public PageInfo<HotVideo> hot() {
        return indexService.hot();
    }

    @ApiOperation("根据视频分类获得对应的视频√")
    @GetMapping("sorts")
    public PageInfo<VideoDetailVo> sorts(Long sortId) {


        final List<VideoDetailVo> videoDetails = indexService.getVideoDetail(null, sortId, null);


        return new PageInfo<VideoDetailVo>(videoDetails);
    }


}
