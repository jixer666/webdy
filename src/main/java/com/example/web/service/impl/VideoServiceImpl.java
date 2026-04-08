package com.example.web.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.web.constant.Constants;
import com.example.web.dao.*;
import com.example.web.entity.*;
import com.example.web.enums.RedisConstant;
import com.example.web.exception.CustomException;
import com.example.web.service.VideoService;
import com.example.web.util.RedisUtils;
import com.example.web.util.SwapePageUtil;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.LcczDetail;
import com.example.web.vo.UserDetail;
import com.example.web.vo.VideoDetail;
import com.example.web.vo.VideoDetailVo;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import javax.annotation.Resource;

/**
 * 视频投稿记录表(Video)表服务实现类
 *
 * @author makejava
 * @since
 */
@Slf4j
@Service("videoService")
public class VideoServiceImpl implements VideoService {
    @Resource
    private VideoDao videoDao;

    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private UserDao userDao;

    @Resource
    private CommentDao commentDao;

    @Resource
    private HistoryDao historyDao;

    @Resource
    private VideoLikeDao videoLikeDao;

    @Resource
    private MycollectionDao mycollectionDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Video queryById(Long id) {
        return this.videoDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param page 页码
     * @param size 页大小
     * @return 查询结果
     */
    @Override
    public PageInfo<VideoDetailVo> queryAll(Integer page, Integer size) {
        PageHelper.startPage(page, size);
        List<Video> list = this.videoDao.queryAll();
        List<VideoDetailVo> videoDetails = new LinkedList<>();
        //组装点赞数 & 视频
        list.stream().parallel().forEach(video -> {
            Long videoId = video.getId();
            final VideoDetailVo videoDetailVo = new VideoDetailVo();
            UserDetail userDetail = new UserDetail();
            final User user = userDao.selectById(video.getUserId());
            Long userId = Long.valueOf(user.getId());
            BeanUtils.copyProperties(user, userDetail);
            userDetail.setUserId(userId);
            userDetail.setName(user.getName());
            VideoDetail videoDetail = new VideoDetail();
            BeanUtils.copyProperties(video, videoDetail);
            videoDetailVo.setCreateTime(video.getCreateTime());
            videoDetail.setVideoId(videoId);
            videoDetail.setCreateTime(video.getCreateTime());
            LcczDetail lcczDetail = new LcczDetail();
            String collectSetKey = RedisConstant.Video.COLLECTION_SET + videoId;
            String likeSetKey = RedisConstant.Video.LIKE_SET + videoId;
            String zhuanfaKey = RedisConstant.Video.ZHUAN_FA_COUNT + videoId;
            String countKey = RedisConstant.Video.COMMENT_COUNT + videoId;
            //喜欢
            lcczDetail.setLikeCount(RedisUtils.hasKey(likeSetKey) ? RedisUtils.getSetCount(likeSetKey) : 0L);
            //收藏
            lcczDetail.setCollectionCount(RedisUtils.hasKey(collectSetKey) ? RedisUtils.getSetCount(collectSetKey) : 0L);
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
            videoDetailVo.setVideoCount((long) list.size());
            videoDetails.add(videoDetailVo);
        });
        return SwapePageUtil.swapePage(list, videoDetails);
    }

    /**
     * 新增数据
     *
     * @param video 实例对象
     * @return 实例对象
     */
    @Override
    public Video insert(Video video) {
        User user = ThreadLocalUtils.get();
        Integer userId = user.getId();
        video.setUserId(Long.valueOf(userId));
        this.videoDao.insert(video);
        redisTemplate.opsForZSet().add(RedisConstant.Video.VIDEO_HOT_ZSET, video.getId(), 0);
        //往 set 里面丢 视频
        redisTemplate.opsForSet().add(RedisConstant.Video.ALL_VIDEO, JSON.toJSONString(video));
        return video;
    }

    /**
     * 修改数据
     *
     * @param video 实例对象
     * @return 实例对象
     */
    @Override
    public Video update(Video video) {
        this.videoDao.update(video);
        return this.queryById(video.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(String id) {

        // 删除收藏、喜欢、重新刷新缓存

        historyDao.delete(new LambdaQueryWrapper<History>().eq(History::getVideoId,id));
        videoLikeDao.delete(new LambdaQueryWrapper<VideoLike>().eq(VideoLike::getVideoId,id));
        mycollectionDao.delete(new LambdaQueryWrapper<Mycollection>().eq(Mycollection::getVideoId,id));
        videoDao.deleteById(id);
        return true;
    }

    @Override
    public List<Video> select() {
        return videoDao.select();
    }
}
