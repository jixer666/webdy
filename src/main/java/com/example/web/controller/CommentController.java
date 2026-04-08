package com.example.web.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.example.web.annotation.ResponseResult;
import com.example.web.dao.CommentDao;
import com.example.web.entity.Comment;
import com.example.web.entity.User;
import com.example.web.enums.RedisConstant;
import com.example.web.util.RedisUtils;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.CommentPostVo;
import com.example.web.vo.CommentRootVo;
import com.example.web.vo.MessageVo;
import com.github.pagehelper.PageInfo;
import com.example.web.service.CommentService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@ResponseResult
@Api(tags = "评论服务√")
@RequestMapping("comment")
public class CommentController {
    /**
     * 服务对象
     */
    @Resource
    private CommentService commentService;

    @Resource
    private CommentDao commentDao;

    @PostMapping("/sava")
    @ApiOperation("发布评论")
    public MessageVo save(@RequestBody @Validated CommentPostVo commentPostVo) {
        if (ObjectUtils.isNull(commentPostVo.getMessage())) {
            throw new RuntimeException("message不能为空");
        }
        return commentService.save(commentPostVo);
    }

    @GetMapping("/listAllComments")
    @ApiOperation("根据视频的的id 拿到所有的留言")
    public Map listAllComments(
            @RequestParam("videoId") Long videoId,
            @RequestParam("size") int size,
            @RequestParam("current") int current
    ) {

        PageInfo<CommentRootVo> list = commentService.listAllComments(videoId, size, current);

        final Map map = new HashMap<>();
        map.put("page", list);
        Long commentCount = 0L;
        String countKey = RedisConstant.Video.COMMENT_COUNT + videoId;
        if (RedisUtils.hasKey(countKey)) {
            commentCount = RedisUtils.getCount(countKey);
        } else {
            commentCount =      RedisUtils.setCount(countKey,commentDao.selectCount(new LambdaQueryWrapper<Comment>().eq(Comment::getVideoId,videoId)));
            RedisUtils.setCount(countKey,commentCount);
        }
        map.put("commentCount", commentCount);
        return map;
    }



    /*
     * 点赞 评论
     * */

    @ApiOperation("点赞评论")
    @GetMapping("/likeComment")
    public Long likeComment(Integer commentId) {
        String key = RedisConstant.COMMENT.LIKE_SET + commentId;
        User user = ThreadLocalUtils.get();
        return RedisUtils.addSetKey(key, String.valueOf(user.getId()));
    }

    @ApiOperation("取消点赞评论")
    @GetMapping("/unLikeComment")
    public Long unLikeComment(Integer commentId) {
        String key = RedisConstant.COMMENT.LIKE_SET + commentId;
        User user = ThreadLocalUtils.get();
        return RedisUtils.removeSetKey(key, String.valueOf(user.getId()));
    }


    /**
     * 删除数据
     *
     * @param commentId
     * @return 删除是否成功
     */
//    @ApiOperation("删除评论")
//    @DeleteMapping
//    public ResponseEntity<Boolean> deleteById(Integer commentId, Long videoId) {
//        User user = (User) ThreadLocalUtils.get(Constent.USER);
//
//        return ResponseEntity.ok(this.commentService.deleteById(commentId, Long.valueOf(user.getId()), videoId));
//    }

}

