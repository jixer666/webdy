package com.example.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.web.dao.VideoDao;
import com.example.web.dao.VideoLikeDao;
import com.example.web.entity.History;
import com.example.web.dao.HistoryDao;
import com.example.web.entity.Video;
import com.example.web.entity.VideoLike;
import com.example.web.enums.RedisConstant;
import com.example.web.service.HistoryService;
import com.example.web.util.RedisUtils;
import com.example.web.util.SwapePageUtil;
import com.example.web.vo.VideoIndexVo;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import javax.annotation.Resource;

/**
 * (History)表服务实现类
 *
 * @author makejava
 */
@Service("historyService")
public class HistoryServiceImpl implements HistoryService {
    @Resource
    private HistoryDao historyDao;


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
    public History queryById(Integer id) {
        return this.historyDao.queryById(id);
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
        PageHelper.startPage(page, size);

        List<History> list = this.historyDao.queryAll();

        List<VideoIndexVo> videoHistorys = new ArrayList<>();

        list.forEach(history -> {
            VideoIndexVo indexVo = new VideoIndexVo();
            BeanUtils.copyProperties(history, indexVo);


            Integer videoId = history.getVideoId();

            indexVo.setId(Long.valueOf(history.getId()));
            indexVo.setVideoId(Long.valueOf(history.getVideoId()));


            Video video = videoDao.selectById(videoId);

            indexVo.setThumbnail(video.getThumbnail());
            indexVo.setTitle(video.getTitle());

            //视频喜欢数redis处理  双端检索

            String key = RedisConstant.Video.LIKE_SET + video.getId();
            Long like_count = 0L;


            if (RedisUtils.hasKey(key)) {
                synchronized (this.getClass()) {
                    if (RedisUtils.hasKey(key)) {
                        like_count = RedisUtils.getSetCount(key);
                    } else {
                        //数据库同步到数据库
                        like_count = videoLikeDao.selectCount(new LambdaQueryWrapper<VideoLike>().eq(VideoLike::getVideoId, video.getId()));
                    }
                }

            } else {
                like_count = RedisUtils.getSetCount(key);

            }

            indexVo.setLikeCount(like_count);
            videoHistorys.add(indexVo);

        });


        return SwapePageUtil.swapePage(list, videoHistorys);
    }

    /**
     * 新增数据
     *
     * @param history 实例对象
     * @return 实例对象
     */
    @Override
    public History insert(History history) {
        this.historyDao.insert(history);
        return history;
    }

    /**
     * 修改数据
     *
     * @param history 实例对象
     * @return 实例对象
     */
    @Override
    public History update(History history) {
        this.historyDao.update(history);
        return this.queryById(history.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer id) {
        return this.historyDao.deleteById(id) > 0;
    }
}
