package com.example.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.web.dao.VideoDao;
import com.example.web.entity.User;
import com.example.web.entity.Video;
import com.example.web.entity.VideoLike;
import com.example.web.dao.VideoLikeDao;
import com.example.web.enums.RedisConstant;
import com.example.web.service.VideoLikeService;
import com.example.web.util.RedisUtils;
import com.example.web.util.SwapePageUtil;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.VideoIndexVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import javax.annotation.Resource;

/**
 * 视频点赞记录表(VideoLike)表服务实现类
 *
 * @author makejava
 */
@Slf4j
@Service("videoLikeService")
public class VideoLikeServiceImpl implements VideoLikeService {
    @Resource
    private VideoLikeDao videoLikeDao;

    @Resource
    private VideoDao videoDao;

    @Resource
    private RedisTemplate redisTemplate;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public VideoLike queryById(Long id) {
        return this.videoLikeDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param page   页码
     * @param size   页大小
     * @param userId
     * @return 查询结果
     */
    @Override
    public PageInfo<VideoIndexVo> queryAll(Integer page, Integer size, Integer userId) {
        PageHelper.startPage(page, size);

        LambdaQueryWrapper<VideoLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(VideoLike::getUserId, userId);

        List<VideoLike> list = this.videoLikeDao.selectList(wrapper);

        List<VideoIndexVo> videoLikes = new ArrayList<>();

        list.stream().parallel().forEach(videoLike -> {

            VideoIndexVo indexVo = new VideoIndexVo();
            indexVo.setCreateTime(videoLike.getCreateTime());

            Long videoId = videoLike.getVideoId();
            Video video = videoDao.selectById(videoId);
            BeanUtils.copyProperties(video, indexVo);
            indexVo.setId(videoLike.getId());
            indexVo.setVideoId(videoLike.getVideoId());


            indexVo.setCreateTime(video.getCreateTime());
            indexVo.setThumbnail(video.getThumbnail());
            indexVo.setTitle(video.getTitle());


            //视频喜欢数redis处理  双端检索

            String key = RedisConstant.Video.LIKE_SET + videoLike.getVideoId();

            Long like_count = RedisUtils.hasKey(key) ? RedisUtils.getSetCount(key) : 0;
            log.info("key ===>{},数量是===》{}", key, like_count);


            indexVo.setLikeCount(like_count);


            videoLikes.add(indexVo);

        });


        return SwapePageUtil.swapePage(list, videoLikes);
    }

    /**
     * 新增数据
     *
     * @param videoLike 实例对象
     * @return 实例对象
     */
    @Override
    public VideoLike insert(VideoLike videoLike) {
        User user = ThreadLocalUtils.get();
        videoLike.setUserId(Long.valueOf(user.getId()));
        //视频喜欢set -1
        String key = RedisConstant.Video.LIKE_SET + videoLike.getVideoId();

        //热点排行 ==》喜欢排行+1
        redisTemplate.opsForZSet().incrementScore(RedisConstant.Video.VIDEO_HOT_ZSET, videoLike.getVideoId(), 1);

        RedisUtils.addSetKey(key, String.valueOf(user.getId()));

        this.videoLikeDao.insert(videoLike);
        return videoLike;
    }

    /**
     * 修改数据
     *
     * @param videoLike 实例对象
     * @return 实例对象
     */
    @Override
    public VideoLike update(VideoLike videoLike) {
        this.videoLikeDao.update(videoLike);
        return this.queryById(videoLike.getId());
    }


    @Override
    public boolean deleteById(Long videoId) {
        User user = ThreadLocalUtils.get();
        final Integer userId = user.getId();


        //视频喜欢set -1
        String key = RedisConstant.Video.LIKE_SET + videoId;

        //视频排行 -1

        Double score = redisTemplate.opsForZSet().score(RedisConstant.Video.VIDEO_HOT_ZSET, videoId) - 1;

        redisTemplate.opsForZSet().remove(RedisConstant.Video.VIDEO_HOT_ZSET, videoId);
        redisTemplate.opsForZSet().add(RedisConstant.Video.VIDEO_HOT_ZSET, videoId, score);

        return videoLikeDao.delete(new LambdaQueryWrapper<VideoLike>().eq(VideoLike::getUserId, userId).eq(VideoLike::getVideoId, videoId)) > 0;
    }
}
