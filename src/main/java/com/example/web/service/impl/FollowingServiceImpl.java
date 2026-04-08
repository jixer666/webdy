package com.example.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.web.dao.UserDao;
import com.example.web.entity.Following;
import com.example.web.dao.FollowingDao;
import com.example.web.entity.User;
import com.example.web.enums.RedisConstant;
import com.example.web.service.FollowingService;
import com.example.web.util.RedisUtils;
import com.example.web.util.SwapePageUtil;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.FollowingVo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import javax.annotation.Resource;

/**
 * 用户关注分组表(Following)表服务实现类
 *
 * @author makejava
 */
@Service("followingService")
public class FollowingServiceImpl implements FollowingService {
    @Resource
    private FollowingDao followingDao;

    @Resource
    private UserDao userDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Following queryById(Long id) {
        return this.followingDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param page        页码
     * @param size        页大小
     * @param isFollow
     * @param userId
     * @return 查询结果
     */
    @Override
    public PageInfo<FollowingVo> queryAll(Integer page, Integer size, Integer isFollow, Integer userId) {
        PageHelper.startPage(page, size);

        final LambdaQueryWrapper<Following> wrapper = new LambdaQueryWrapper<>();

        List<Following> list = new ArrayList<>();
        if (isFollow != 1) {
            //找粉丝
            wrapper.eq(Following::getUserId, userId);

        } else {
            //找 关注的人
            wrapper.eq(Following::getFollwingId, userId);
        }
        list = this.followingDao.selectList(wrapper);
        List<FollowingVo> followingVos = new ArrayList<>();
        list.forEach(following -> {

            FollowingVo followingVo = new FollowingVo();
            followingVo.setId(following.getId());
            followingVo.setCreateTime(following.getCreateTime());
            User userone = null;
            if (isFollow != 1) {
                //组装粉丝
                userone = userDao.selectById(following.getFollwingId());
                followingVo.setAvatar(userone.getAvatar());
                followingVo.setUserId(userone.getId());
                followingVo.setDescription(userone.getDescription());
                followingVo.setUsername(userone.getUsername());
            } else {
                //组装 关注的up
                userone = userDao.selectById(following.getUserId());
                followingVo.setAvatar(userone.getAvatar());
                followingVo.setUserId(userone.getId());
                followingVo.setDescription(userone.getDescription());
                followingVo.setUsername(userone.getUsername());
            }
            //组装用户信息
            followingVos.add(followingVo);

        });

        return SwapePageUtil.swapePage(list, followingVos);
    }

    /**
     * 新增数据
     *
     * @param following 实例对象
     * @return 实例对象
     */
    @Override
    public Following insert(Following following) {
        User user = ThreadLocalUtils.get();
        following.setUserId(following.getFollwingId());
        following.setFollwingId(user.getId());
        String key = RedisConstant.User.FOLLOWING_SET + following.getUserId();

        RedisUtils.addSetKey(key, String.valueOf(user.getId()));

        this.followingDao.insert(following);
        return following;
    }

    /**
     * 修改数据
     *
     * @param following 实例对象
     * @return 实例对象
     */
    @Override
    public Following update(Following following) {
        this.followingDao.update(following);
        return this.queryById(following.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.followingDao.deleteById(id) > 0;
    }

    @Override
    public Boolean deleteByFollowingId(Long follwingId) {


        String key = RedisConstant.User.FOLLOWING_SET + follwingId;
        User user = ThreadLocalUtils.get();
        RedisUtils.removeSetKey(key, String.valueOf(user.getId()));
        followingDao.delete(new LambdaQueryWrapper<Following>().eq(Following::getUserId, follwingId).eq(Following::getFollwingId, user.getId()));

        return true;
    }
}
