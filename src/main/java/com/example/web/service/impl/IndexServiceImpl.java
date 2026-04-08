package com.example.web.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.web.dao.CommentDao;
import com.example.web.dao.UserDao;
import com.example.web.dao.VideoDao;
import com.example.web.dao.VideoLikeDao;
import com.example.web.entity.Comment;
import com.example.web.entity.User;
import com.example.web.entity.Video;
import com.example.web.enums.RedisConstant;
import com.example.web.service.IndexService;
import com.example.web.util.RedisUtils;
import com.example.web.util.SwapePageUtil;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author
 * description:
 **/
@Slf4j
@Service
public class IndexServiceImpl implements IndexService {


    @Resource
    private UserDao userDao;

    @Resource
    private VideoDao videoDao;

    @Resource
    private CommentDao commentDao;

    @Resource
    private RedisTemplate redisTemplate;


    @Resource
    private VideoLikeDao videoLikeDao;


    @Override
    public PageInfo<VideoDetailVo> searchVideo(String keyword) throws InterruptedException {

        final LambdaQueryWrapper<Video> videoLambdaQueryWrapper = new LambdaQueryWrapper<>();
        videoLambdaQueryWrapper.like(Video::getTitle, keyword);

        List<Video> videos = videoDao.selectList(videoLambdaQueryWrapper);
        PageHelper.startPage(1, videos.size());
        List<VideoDetailVo> videoVoList = new LinkedList<>();


        //开4个线程
        User localUser = ThreadLocalUtils.get();
        Integer localUserId = localUser.getId();

        videos.forEach((video -> {

            videoVoList.add(videoToDetailVo(video, localUserId, false));

        }));

        return PageInfo.of(videoVoList);
    }

    @Override
    public PageInfo<HotVideo> hot() {
        //PageHelper.startPage(0, 10);

        ArrayList<HotVideo> list = new ArrayList<>();
        List<Long> collect = videoLikeDao.selectDinstinctVideo();
        log.info("拿到的集合{}", collect);

        videoDao.selectBatchIds(collect).forEach(video -> {
            HotVideo hotVideo = new HotVideo();
            String likeSetKey = RedisConstant.Video.LIKE_SET + video.getId();
            hotVideo.setLikeCount((double) (RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSetCount(likeSetKey) : 0L));
            hotVideo.setId(video.getId());

            hotVideo.setTitle(video.getTitle());

            list.add(hotVideo);
        });

        final List<HotVideo> collect1 = list.stream().sorted(Comparator.comparing(hotVideo -> hotVideo.getLikeCount())).collect(Collectors.toList());
        return SwapePageUtil.swapePage(collect, collect1);
    }


    //进来之前没有判断是否有作品
    //拿到所有的视频
    @Override
    public List<VideoDetailVo> getVideoDetail(Long userId, Long sortId, Integer localUserId) {


        //userId !=null
        if (Objects.isNull(userId)) {
            return queryBySortId(sortId);
        } else {
            return queryByUserId(userId, localUserId);
        }

    }


    private List<VideoDetailVo> queryByUserId(Long usrId, Integer localUserId) {

        List<VideoDetailVo> videoDetails = new ArrayList<>();


        //第一步 组装 user信息
        UserDetail userDetail = new UserDetail();
        final User user = userDao.selectById(usrId);
        Long userId = Long.valueOf(user.getId());
        BeanUtils.copyProperties(user, userDetail);
        userDetail.setName(user.getName());
        userDetail.setUserId(userId);
        //判断是否关注

        userDetail.setIsFollow(RedisUtils.hasKey(RedisConstant.User.FOLLOWING_SET + userId) ? RedisUtils.isSetHas(RedisConstant.User.FOLLOWING_SET + userId, String.valueOf(localUserId)) : false);


        // 根据userId 拿到所发布的 视频
        List<Video> videoList = videoDao.selectList(new LambdaQueryWrapper<Video>().eq(Video::getUserId, userId).orderByDesc(Video::getCreateTime));
        if (videoList.size() == 0) {
            //返回空 集合
            return videoDetails;
        }

        //组装点赞数 & 视频
        videoList.stream().parallel().forEach(video -> {

            VideoDetail videoDetail = new VideoDetail();
            final VideoDetailVo videoDetailVo = new VideoDetailVo();
            videoDetailVo.setCreateTime(video.getCreateTime());

            BeanUtils.copyProperties(video, videoDetail);
            Long videoId = video.getId();
            videoDetail.setVideoId(videoId);
            videoDetail.setCreateTime(video.getCreateTime());


            LcczDetail lcczDetail = new LcczDetail();
            String collectSetKey = RedisConstant.Video.COLLECTION_SET + videoId;
            String likeSetKey = RedisConstant.Video.LIKE_SET + videoId;
            String zhuanfaKey = RedisConstant.Video.ZHUAN_FA_COUNT + videoId;
            String countKey = RedisConstant.Video.COMMENT_COUNT + videoId;

            //喜欢
            lcczDetail.setLikeCount(RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSetCount(likeSetKey) : 0L);
            lcczDetail.setIsLike(RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSet(likeSetKey).contains(String.valueOf(localUserId)) : false);

            //收藏
            lcczDetail.setCollectionCount(RedisUtils.hasKey(collectSetKey) ? RedisUtils.getSetCount(collectSetKey) : 0L);
            lcczDetail.setIsCollection(RedisUtils.hasKey(collectSetKey) ? RedisUtils.getSet(collectSetKey).contains(String.valueOf(localUserId)) : false);

            //转发
            lcczDetail.setZzhuanfaCount(RedisUtils.hasKey(zhuanfaKey) ? RedisUtils.getCount(zhuanfaKey) : 0L);

            //评论数量
            //评论数量
            Long commentCount = 0L;
            if (RedisUtils.hasKey(countKey)) {
                commentCount = RedisUtils.getCount(countKey);
            } else {

                commentCount = RedisUtils.setCount(countKey, commentDao.selectCount(new LambdaQueryWrapper<Comment>().eq(Comment::getVideoId, videoId)));
                RedisUtils.setCount(countKey, commentCount);
            }

            lcczDetail.setCommentCount(commentCount);
            videoDetailVo.setUserDetail(userDetail);
            videoDetailVo.setLcczDetail(lcczDetail);
            videoDetailVo.setVideoDetail(videoDetail);
            videoDetailVo.setVideoCount((long) videoList.size());
            videoDetails.add(videoDetailVo);

        });


        return videoDetails;
    }

    //1、组装 视频先
    private List<VideoDetailVo> queryBySortId(Long sortId) {

        List<VideoDetailVo> videoDetails = new ArrayList<>();
        User localUser = ThreadLocalUtils.get();
        Integer localUserId = localUser.getId();


        // 根据userId 拿到所发布的 视频
        List<Video> videoList = videoDao.selectList(new LambdaQueryWrapper<Video>().eq(Video::getSortId, sortId).orderByDesc(Video::getCreateTime));
        if (videoList.size() == 0) {
            //返回空 集合
            return videoDetails;
        }

        //组装 视频用户


        //组装点赞数 & 视频
        videoList.stream().parallel().forEach(video -> {
            VideoDetail videoDetail = new VideoDetail();
            final VideoDetailVo videoDetailVo = new VideoDetailVo();

            videoDetailVo.setCreateTime(video.getCreateTime());
            //第一步 组装 user信息
            UserDetail userDetail = new UserDetail();
            final User user = userDao.selectById(video.getUserId());
            Long userId = Long.valueOf(user.getId());
            BeanUtils.copyProperties(user, userDetail);
            userDetail.setUserId(userId);
            //判断是否关注
            userDetail.setIsFollow(RedisUtils.hasKey(RedisConstant.User.FOLLOWING_SET + userId) ? RedisUtils.getSet(RedisConstant.User.FOLLOWING_SET + userId).contains(String.valueOf(localUserId)) : false);
            userDetail.setName(user.getName());


            BeanUtils.copyProperties(video, videoDetail);
            Long videoId = video.getId();
            videoDetail.setVideoId(videoId);
            videoDetail.setCreateTime(video.getCreateTime());


            LcczDetail lcczDetail = new LcczDetail();
            String collectSetKey = RedisConstant.Video.COLLECTION_SET + videoId;
            String likeSetKey = RedisConstant.Video.LIKE_SET + videoId;
            String zhuanfaKey = RedisConstant.Video.ZHUAN_FA_COUNT + videoId;
            String countKey = RedisConstant.Video.COMMENT_COUNT + videoId;

            //喜欢
            lcczDetail.setLikeCount(RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSetCount(likeSetKey) : 0L);
            lcczDetail.setIsLike(RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSet(likeSetKey).contains(String.valueOf(localUserId)) : false);

            //收藏
            lcczDetail.setCollectionCount(RedisUtils.hasKey(collectSetKey) ? RedisUtils.getSetCount(collectSetKey) : 0L);
            lcczDetail.setIsCollection(RedisUtils.hasKey(collectSetKey) ? RedisUtils.getSet(collectSetKey).contains(String.valueOf(localUserId)) : false);

            //转发
            lcczDetail.setZzhuanfaCount(RedisUtils.hasKey(zhuanfaKey) ? RedisUtils.getCount(zhuanfaKey) : 0L);

            //评论数量
            Long commentCount = 0L;
            if (RedisUtils.hasKey(countKey)) {
                commentCount = RedisUtils.getCount(countKey);
            } else {

                commentCount = RedisUtils.setCount(countKey, commentDao.selectCount(new LambdaQueryWrapper<Comment>().eq(Comment::getVideoId, videoId)));
                RedisUtils.setCount(countKey, commentCount);
            }

            lcczDetail.setCommentCount(commentCount);


            videoDetailVo.setUserDetail(userDetail);
            videoDetailVo.setLcczDetail(lcczDetail);
            videoDetailVo.setVideoDetail(videoDetail);
            videoDetailVo.setVideoCount((long) videoList.size());
            log.info("拿到的单个detail===》{}", videoDetailVo);
            videoDetails.add(videoDetailVo);

        });


        return videoDetails;
    }


    @Override
    public PageInfo recommend(Long current, Long size) {
        return null;
    }


    @Override
    public void initVideoList(Integer userId) {
        //先查询 用户有没有喜欢视频 有的话，那拿到同一类，然后 拿到视频的 sort  然后 往redis 丢 30 个 10个喜欢的视频，其余的 都是
        String redisSetKey = RedisConstant.Video.ALL_VIDEO + userId.toString();
        log.info("存储的key==》{}", redisSetKey);
//        if(RedisUtils.hasKey(redisSetKey)){
//            return;
//        }
        redisTemplate.delete(redisSetKey);

        List<Video> videos = videoDao.queryAll();

        List<VideoVo> videoVoList = copyList(videos, userId);


        videoVoList.stream().parallel().forEach(videoVo -> {
            redisTemplate.opsForSet().add(redisSetKey, JSON.toJSONString(videoVo));
            log.info("存储视频成功 -->{}", videoVo);
        });


    }


    private List<VideoVo> copyList(List<Video> lists, Integer userId) {
        List<VideoVo> videoVoList = new ArrayList<VideoVo>();
        lists.stream().parallel().forEach(video -> {
            videoVoList.add(copyVideoToVo(video, userId));
        });
        log.info("返回的长度--》{}", videoVoList.size());
        return videoVoList;
    }


    private VideoVo copyVideoToVo(Video video, Integer userId) {
        VideoVo videoVo = new VideoVo();

        BeanUtils.copyProperties(video, videoVo);

        videoVo.setVideoId(video.getId());
        //处理user信息
        User user1 = userDao.selectById(video.getUserId());
        videoVo.setAvatar(user1.getAvatar());
        videoVo.setName(user1.getName());
        String likeSetKey = RedisConstant.Video.LIKE_SET + videoVo.getVideoId();
        videoVo.setLikeCount(RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSetCount(likeSetKey) : 0L);


        log.info("转化一个");
        return videoVo;

    }

    @Override
    public VideoDetailVo searchVideoById(Integer videoId) {
        final Video video = videoDao.selectById(videoId);

        User localUser = ThreadLocalUtils.get();
        Integer localUserId = localUser.getId();
        return videoToDetailVo(video, localUserId, true);
    }


    //isOne 是否是单数据查询
    public VideoDetailVo videoToDetailVo(Video video, Integer localUserId, Boolean isOne) {


        //第一步 组装 user信息
        UserDetail userDetail = new UserDetail();
        final User user = userDao.selectById(video.getUserId());
        Long userId = Long.valueOf(user.getId());
        BeanUtils.copyProperties(user, userDetail);
        userDetail.setName(user.getName());
        userDetail.setUserId(userId);
        //判断是否关注

        userDetail.setIsFollow(RedisUtils.hasKey(RedisConstant.User.FOLLOWING_SET + userId) ? RedisUtils.isSetHas(RedisConstant.User.FOLLOWING_SET + userId, String.valueOf(localUserId)) : false);


        VideoDetail videoDetail = new VideoDetail();
        final VideoDetailVo videoDetailVo = new VideoDetailVo();
        videoDetailVo.setCreateTime(video.getCreateTime());

        BeanUtils.copyProperties(video, videoDetail);
        Long videoId = video.getId();
        videoDetail.setVideoId(videoId);
        videoDetail.setCreateTime(video.getCreateTime());


        LcczDetail lcczDetail = new LcczDetail();
        String collectSetKey = RedisConstant.Video.COLLECTION_SET + videoId;
        String likeSetKey = RedisConstant.Video.LIKE_SET + videoId;
        String zhuanfaKey = RedisConstant.Video.ZHUAN_FA_COUNT + videoId;
        String countKey = RedisConstant.Video.COMMENT_COUNT + videoId;

        //如果不是单数据查询，就不需要这些数据
        if (isOne) {
            lcczDetail.setIsLike(RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSet(likeSetKey).contains(String.valueOf(localUserId)) : false);
            //收藏
            lcczDetail.setCollectionCount(RedisUtils.hasKey(collectSetKey) ? RedisUtils.getSetCount(collectSetKey) : 0L);
            lcczDetail.setIsCollection(RedisUtils.hasKey(collectSetKey) ? RedisUtils.getSet(collectSetKey).contains(String.valueOf(localUserId)) : false);
            //转发
            lcczDetail.setZzhuanfaCount(RedisUtils.hasKey(zhuanfaKey) ? RedisUtils.getCount(zhuanfaKey) : 0L);

            //评论数量
            //评论数量
            Long commentCount = 0L;
            if (RedisUtils.hasKey(countKey)) {
                commentCount = RedisUtils.getCount(countKey);
            } else {

                commentCount = RedisUtils.setCount(countKey, commentDao.selectCount(new LambdaQueryWrapper<Comment>().eq(Comment::getVideoId, videoId)));
                RedisUtils.setCount(countKey, commentCount);
            }

            lcczDetail.setCommentCount(commentCount);
        }


        //喜欢
        lcczDetail.setLikeCount(RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSetCount(likeSetKey) : 0L);


        videoDetailVo.setUserDetail(userDetail);
        videoDetailVo.setLcczDetail(lcczDetail);
        videoDetailVo.setVideoDetail(videoDetail);
        return videoDetailVo;
    }
}
