package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Comment;
import cn.meteorological_bigdata.entity.CommentLike;
import cn.meteorological_bigdata.entity.User;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.WebService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CommentLike_Service {

    public int getCommentLikeByComentId(String commentid) {
        return (int)DbService.commentLikeDbService.count(new QueryWrapper<CommentLike>().eq("commentid", commentid));
    }

    /**
     * @program:CommentLike_Service
     * @description:评论点赞
     * @author:郑迁炜
     * @create:2024/4/9 9:35
     */
    public QxResult addCommentLike(String uid, String commentid) {
        User user = DbService.userService.getById(uid);
        if (StringUntil.isNullOrEmpty(user)) {
            throw new QxEx("请先登录");
        }
        var query = new QueryWrapper<Comment>().select("cid", "content", "postid", "uid", "username", "parentcommentid",
                "isCurrentUserComment", "islike", "commentlikecount", "adddate", "updatedate")
                .eq("cid", commentid);
        Comment comment = DbService.commentDbService.getOne(query);
        if (StringUntil.isNullOrEmpty(comment)) {
            throw new QxEx("评论不存在");
        }
        Boolean isLike = true;
        LambdaQueryWrapper<CommentLike> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(CommentLike::getClid)
                .eq(CommentLike::getUid, uid)
                .eq(CommentLike::getCommentid, commentid);
        if (DbService.commentLikeDbService.count(queryWrapper) > 0) {
            isLike = false;
        }
        if (isLike) {
            String uuid = StringUntil.getUUID();
            CommentLike commentLike = new CommentLike();
            commentLike.setClid(uuid);
            commentLike.setCommentid(commentid);
            commentLike.setUid(uid);
            commentLike.setAdddate(LocalDateTime.now());
            DbService.commentLikeDbService.save(commentLike);
        }else {
            DbService.commentLikeDbService.remove(queryWrapper);
        }
        comment.setCommentlikecount(WebService.commentLikeService.getCommentLikeByComentId(commentid));
        if (isLike) {
            comment.setIslike(1);
        }else {
            comment.setIslike(0);
        }
        return QxResult.ok(comment);
    }

}
