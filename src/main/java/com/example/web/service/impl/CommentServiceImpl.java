package com.example.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.web.dao.CommentDao;
import com.example.web.dao.UserDao;
import com.example.web.entity.Comment;
import com.example.web.entity.User;
import com.example.web.enums.RedisConstant;
import com.example.web.service.CommentService;
import com.example.web.util.RedisUtils;
import com.example.web.util.SwapePageUtil;
import com.example.web.util.ThreadLocalUtils;
import com.example.web.vo.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.github.pagehelper.PageInfo;

/**
 * @author ADMIN
 * @description 针对表【comment】的数据库操作Service实现
 */
@Service
public class CommentServiceImpl
        implements CommentService {


    @Resource
    private CommentDao commentDao;

    @Resource
    private UserDao userDao;


    @Override
    public PageInfo<CommentRootVo> listAllComments(Long videoId, int size, int current) {

        List<CommentRootVo> list = new ArrayList<>();
        Page<Comment> commentPage = new Page<>(current, size);
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getRoot, "0").eq(Comment::getParent, "0").eq(Comment::getVideoId, videoId);

        final Page<Comment> page = commentDao.selectPage(commentPage, wrapper);

        List<String> collect = page.getRecords().stream().map(Comment::getId).map((id) -> {

            return String.valueOf(id);
        }).collect(Collectors.toList());
        for (String rooId :
                collect) {
            list.add(listComments(rooId));
        }

        final PageInfo<CommentRootVo> pageInfo = new PageInfo<>();


        BeanUtils.copyProperties(page, pageInfo);
        pageInfo.setList(list);

        return SwapePageUtil.swapePage(collect, list);
    }

    @Override
    public Boolean deleteById(Integer id, Long userId, Long videoId) {

        //删除 最外面的 评论数量
        String countKey = RedisConstant.Video.COMMENT_COUNT + videoId;
        RedisUtils.decrease(countKey);

        //删除评论点赞
        String likeKeySet = RedisConstant.COMMENT.LIKE_SET + id;
        RedisUtils.removeSetKey(likeKeySet, String.valueOf(userId));

        return commentDao.deleteById(id) > 0;

    }

    @Override
    public CommentRootVo listComments(String rootId) {


        //1、先拼装 replies
        /*
         *
         *
         * */
        CommentRootVo commentRootVo = new CommentRootVo();


        List<Reply> replies = new ArrayList<>();

        List<Comment> commentList = commentDao.selectAllByRoot(rootId);

        for (Comment comment : commentList
        ) {
            Reply reply = createReply(comment);
            replies.add(reply);
            commentRootVo.setCount(commentRootVo.getCount() + 1);
        }
        commentRootVo.setReplies(replies);

        /*
         * 1、如果是一级评论就要拼接root
         *
         * */


        Root root = createRoot(rootId);
        commentRootVo.setRoot(root);
        return commentRootVo;
    }


    @Override
    public MessageVo save(CommentPostVo commentPostVo) {


        User user = ThreadLocalUtils.get();
        commentPostVo.setReplyId(user.getId());

        Comment comment = new Comment();
        comment.setVideoId(commentPostVo.getVideoId());
        /*
         * level设置
         * 如果 parent 和root = 0则 level 为0，一级评论
         * 否则 查询 当前parent 相同的有多少，然后 +1
         * */
        if (commentPostVo.getParent().equals("0")) {
            comment.setLevel(0);
        } else {
            int levelAll = commentDao.selectCountByParentId(commentPostVo.getParent());
            comment.setLevel(levelAll + 1);
        }
        comment.setRoot(commentPostVo.getRoot());
        comment.setMessage(commentPostVo.getMessage());
        comment.setParent(commentPostVo.getParent());
        comment.setReplyedId(commentPostVo.getReplyedId());
        comment.setReplyId(commentPostVo.getReplyId());
        commentDao.insert(comment);

        //外层 评论数量
        String countKey = RedisConstant.Video.COMMENT_COUNT + comment.getVideoId();
        RedisUtils.increase(countKey);

        //组装返回数据
        Comment commentreturn = commentDao.selectById(comment.getId());
        if (Objects.isNull(commentreturn)) {
            throw new RuntimeException("发布评论失败");
        }
        MessageVo messageVo = new MessageVo();
        messageVo.setId(commentreturn.getId());
        messageVo.setVideoId(commentreturn.getVideoId());
        messageVo.setRoot(commentreturn.getRoot());
        messageVo.setParent(commentreturn.getParent());
        messageVo.setReplyId(commentreturn.getReplyId());

        messageVo.setReply(createReply(commentreturn));

        return messageVo;
    }


    private Root createRoot(String rootId) {

        Comment comment = commentDao.selectById(rootId);
        Root root = new Root();

        root.setId(Integer.valueOf(rootId));
        root.setRoot(comment.getRoot());
        root.setParent(comment.getParent());
        root.setVideoId(comment.getVideoId());
        root.setReplyId(comment.getReplyId());

        root.setMember(createUserReply(comment.getReplyId()));

        Content content = new Content();
        content.setMessage(comment.getMessage());

        root.setContent(content);


        root.setCreateTime(comment.getCreateTime());
        Long likeCount = 0L;
        Boolean isLike = false;


        //判断 单条 评论里面的内容是否 点赞 以及  点赞数量

        String key = RedisConstant.COMMENT.LIKE_SET + rootId;

        if (RedisUtils.hasKey(key)) {
            likeCount = RedisUtils.getSetCount(key);
            User user = ThreadLocalUtils.get();
            isLike = RedisUtils.isSetHas(key, String.valueOf(user.getId()));

        }


        root.setLikeCount(likeCount);
        root.setIsLike(isLike);


        return root;
    }


    private Reply createReply(Comment commentreturn) {
        Reply reply = new Reply();
        reply.setId(commentreturn.getId());
        reply.setVideoId(commentreturn.getVideoId());
        reply.setCreateTime(commentreturn.getCreateTime());
        reply.setRoot(commentreturn.getRoot());
        reply.setParent(commentreturn.getParent());
        reply.setReplyId(commentreturn.getReplyId());

        /*
         * 组装 reply的 评论数量 以及 自己是否评论
         * */
        Long likeCount = 0L;
        Boolean isLike = false;


        //判断 单条 评论里面的内容是否 点赞 以及  点赞数量

        String key = RedisConstant.COMMENT.LIKE_SET + reply.getId();

        if (RedisUtils.hasKey(key)) {
            likeCount = RedisUtils.getSetCount(key);
            User user = ThreadLocalUtils.get();
            isLike = RedisUtils.isSetHas(key, String.valueOf(user.getId()));

        }


        reply.setLikeCount(likeCount);
        reply.setIsLike(isLike);


        /*
         * 如果不是1级评论，就设置子类的 members
         * */
        Content content = null;
        if (!commentreturn.getParent().equals("0") && !commentreturn.getRoot().equals("0")) {
            content = createContent(commentreturn.getReplyedId());
            content.getMembers().get(0).setCurrent_level(commentDao.selectById(commentreturn.getParent()).getLevel());

        } else {
            content = new Content();
        }


        content.setMessage(commentreturn.getMessage());


        reply.setContent(content);


        //设置当前的评论的level
        final UserReply userReply = createUserReply(commentreturn.getReplyId());
        userReply.setCurrent_level(commentreturn.getLevel());
        reply.setMember(userReply);

        return reply;
    }

    /*
     * 被评论的id
     * */
    private Content createContent(Integer replyedId) {
        final Content content = new Content();

        final ArrayList<UserReply> userReplies = new ArrayList<>();
        final UserReply userReply = createUserReply(replyedId);
        userReplies.add(userReply);
        content.setMembers(userReplies);
        content.setAt_name_to_mid(new at_name_to_mid(userReply.getUsername(), Math.toIntExact(userReply.getId())));

        return content;

    }


    private UserReply createUserReply(Integer id) {


        final User sysUser = userDao.selectById(id);


        final UserReply userReply = new UserReply();
        userReply.setUsername(sysUser.getName());
        userReply.setAvatar(sysUser.getAvatar());
        userReply.setId(Long.valueOf(id));
        return userReply;
    }
}




