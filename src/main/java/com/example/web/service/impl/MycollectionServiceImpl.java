package com.example.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.beust.jcommander.internal.Lists;
import com.example.web.dao.VideoDao;
import com.example.web.dao.VideoLikeDao;
import com.example.web.entity.Mycollection;
import com.example.web.dao.MycollectionDao;
import com.example.web.entity.User;
import com.example.web.entity.Video;
import com.example.web.entity.VideoLike;
import com.example.web.enums.RedisConstant;
import com.example.web.exception.CustomException;
import com.example.web.service.MycollectionService;
import com.example.web.util.RedisUtils;
import com.example.web.util.SwapePageUtil;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.VideoIndexVo;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import javax.annotation.Resource;

/**
 * 收藏分组表(Mycollection)表服务实现类
 *
 * @author makejava
 */
@Slf4j
@Service("mycollectionService")
public class MycollectionServiceImpl implements MycollectionService {
    @Resource
    private MycollectionDao myCollectionDao;

    @Resource
    private VideoDao videoDao;

    @Resource
    private VideoLikeDao videoLikeDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Mycollection queryById(Long id) {
        return this.myCollectionDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param page 页码
     * @param size 页大小
     * @return 查询结果
     */
    @Override
    public PageInfo<VideoIndexVo> queryAll(Integer page, Integer size) {
        PageHelper.<VideoIndexVo>startPage(page, size);

        User user = ThreadLocalUtils.get();
        List<Mycollection> list = this.myCollectionDao.selectList(new LambdaQueryWrapper<Mycollection>()
                .eq(Mycollection::getUserId, user.getId()));

        if (Objects.isNull(list)) {
            return SwapePageUtil.swapePage(list, Lists.newArrayList());
        }

        List<VideoIndexVo> videoCollection = new ArrayList<>();

        list.forEach(mycollection -> {
            VideoIndexVo indexVo = new VideoIndexVo();
            BeanUtils.copyProperties(mycollection, indexVo);
            indexVo.setId(mycollection.getId());
            indexVo.setVideoId(mycollection.getVideoId());
            log.info("一个 collection==>{}", mycollection);
            Long videoId = indexVo.getVideoId();
            Video video = videoDao.selectById(videoId);

            indexVo.setThumbnail(video.getThumbnail());
            indexVo.setTitle(video.getTitle());

            //视频喜欢数redis处理  双端检索
            //TODO
            String key = RedisConstant.Video.LIKE_SET + video.getId();
            Long like_count = 0L;


            if (RedisUtils.hasKey(key)) {
                synchronized (this.getClass()) {
                    if (RedisUtils.hasKey(key)) {
                        like_count = RedisUtils.getSetCount(key);
                    } else {
                        //TODO
                        //数据库同步到数据库
                        like_count = videoLikeDao.selectCount(new LambdaQueryWrapper<VideoLike>().eq(VideoLike::getVideoId, video.getId()));
                    }
                }

            } else {
                like_count = RedisUtils.getSetCount(key);

            }

            indexVo.setLikeCount(like_count);
            videoCollection.add(indexVo);

        });


        return SwapePageUtil.swapePage(list, videoCollection);


    }

    /**
     * 新增数据
     *
     * @param mycollection 实例对象
     * @return 实例对象
     */
    @SneakyThrows
    @Override
    public Mycollection insert(Mycollection mycollection) {
        User user = ThreadLocalUtils.get();
        mycollection.setUserId(Long.valueOf(user.getId()));


        //收藏数量 +1
        String keySet = RedisConstant.Video.COLLECTION_SET + mycollection.getVideoId();
        if (!RedisUtils.isSetHas(keySet, String.valueOf(user.getId()))) {
            RedisUtils.addSetKey(keySet, String.valueOf(user.getId()));
        }
        final LambdaQueryWrapper<Mycollection> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Mycollection::getVideoId, mycollection.getVideoId())
                .eq(Mycollection::getUserId, user.getId());

        Long CollectionCount = myCollectionDao.selectCount(wrapper);
        if (CollectionCount > 0) {
            throw new CustomException("该视频已收藏");
        }
        this.myCollectionDao.insert(mycollection);
        return mycollection;
    }


    /**
     * 通过主键删除数据
     *
     * @param videoId
     * @return 是否成功
     */
    @SneakyThrows
    @Override
    public Mycollection deleteById(Long videoId) {

        User user = ThreadLocalUtils.get();
        final LambdaQueryWrapper<Mycollection> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Mycollection::getVideoId, videoId)
                .eq(Mycollection::getUserId, user.getId());

        Mycollection mycollection = myCollectionDao.selectOne(wrapper);
        if (Objects.isNull(mycollection)) {
            throw new CustomException("不存在此收藏，请检查参数");
        }

        myCollectionDao.updateById(mycollection);
        //收藏数量 -1
        String keySet = RedisConstant.Video.COLLECTION_SET + videoId;
        if (RedisUtils.isSetHas(keySet, String.valueOf(user.getId()))) {
            RedisUtils.removeSetKey(keySet, String.valueOf(user.getId()));
        }

        return mycollection;
    }
}
