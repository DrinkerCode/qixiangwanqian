package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Comment;
import cn.meteorological_bigdata.entity.CommentLike;
import cn.meteorological_bigdata.entity.User;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.filter.SensitivityFilter;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.WebService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class Comment_Service {
    public int getCommentCountByPostId(String postId) {
        return (int) DbService.commentDbService.count(new QueryWrapper<Comment>().eq("postid", postId));
    }
    /**
     * @program:Comment_Service
     * @description:递归设置子集的isCurrentUserComment和userName
     * @author:郑迁炜
     * @create:2024/4/9 11:46
     */
    public void setChildrenIsCurrentUserComment(Comment comment, String uid) {
        if (!StringUntil.isNullOrEmpty(comment.getChildren())) {
            for (Comment childComment : comment.getChildren()) {
                childComment.setUsername(DbService.userService.getById(uid).getUsername());
                LambdaQueryWrapper<CommentLike> queryWrapperCommentLike = new LambdaQueryWrapper<>();
                queryWrapperCommentLike.eq(CommentLike::getUid, uid)
                        .eq(CommentLike::getCommentid, childComment.getCid());
                childComment.setCommentlikecount(WebService.commentLikeService.getCommentLikeByComentId(childComment.getCid()));
                if (DbService.commentLikeDbService.count(queryWrapperCommentLike) > 0) {
                    childComment.setIslike(1);
                } else {
                    childComment.setIslike(0);
                }
                if (childComment.uid.equals(uid)) {
                    childComment.setIsCurrentUserComment("1");
                } else {
                    childComment.setIsCurrentUserComment("0");
                }
                setChildrenIsCurrentUserComment(childComment, uid);
            }
        }

    }


    /**
     * @program:Comment_Service
     * @description:新增评论
     * @author:郑迁炜
     * @create:2024/4/9 10:10
     */
    public QxResult addComment(String uid, String postid, String content, String parentcommentid) {
        if (StringUntil.isNullOrEmpty(uid)) {
            throw new QxEx("请先登录");
        }
        if (StringUntil.isNullOrEmpty(postid)) {
            throw new QxEx("参数错误");
        }
        if (StringUntil.isNullOrEmpty(content)) {
            throw new QxEx("评论内容不能为空");
        }
        if (SensitivityFilter.containsSensitiveWords(content)) {
            throw new QxEx("评论内容包含敏感词汇！");
        }
        Comment comment = new Comment();
        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        User user = DbService.userService.getById(uid);
        comment.setCid(uuid);
        comment.setUsername(user.getUsername());
        comment.setContent(content);
        comment.setPostid(postid);
        comment.setUid(uid);
        if (!StringUntil.isNullOrEmpty(parentcommentid)) {
            comment.setParentcommentid(parentcommentid);
        }
        comment.setAdddate(now);
        comment.setUpdatedate(now);
        DbService.commentDbService.save(comment);
        var query = new QueryWrapper<Comment>().select("cid", "content", "postid", "uid", "username" ,"parentcommentid")
                .eq("cid", uuid)
                .eq( "parentcommentid",parentcommentid);
        QxResult result = new QxResult<>();
        result.result = comment;
        result.result1 = DbService.commentDbService.getOne(query).getUsername(); ;
        return QxResult.ok(result);
    }

    /**
     * @program:Comment_Service
     * @description:删除评论
     * @author:郑迁炜
     * @create:2024/4/9 10:21
     */
    public QxResult deleteComment(String[] cids) {
        if (StringUntil.isNullOrEmpty(cids)) {
            throw new QxEx("选择想要删除的对象");
        }
        for (String cid : cids) {
            DbService.commentDbService.removeById(cid);
        }
        return QxResult.ok();
    }




    public List<Comment> getCommentsByPostId(String postId) {
        List<Comment> comments = DbService.commentDbService.selectByPostId(postId);
        // 构建评论的嵌套结构
        return buildCommentTree(comments, null);
    }

    private List<Comment> buildCommentTree(List<Comment> comments, String parentId) {
        List<Comment> result = new ArrayList<>();
        for (Comment comment : comments) {
            if (Objects.equals(comment.getParentcommentid(), parentId)) {
                List<Comment> children = buildCommentTree(comments, comment.getCid());
                comment.setChildren(children);
                result.add(comment);
            }
        }
        return result;
    }
}
