package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Like;
import cn.meteorological_bigdata.entity.Post;
import cn.meteorological_bigdata.entity.User;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.WebService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.alibaba.druid.sql.PagerUtils.count;

@Service
public class LikeService {
    public int getLikeCountByPostId(String postId) {
        return (int) DbService.likeDbService.count(new QueryWrapper<Like>().eq("postid", postId));
    }

    /**
     * @program:LikeService
     * @description:点赞实现
     * @author:郑迁炜
     * @create:2024/4/9 9:32
     */
    public QxResult addLike(String uid, String postid) {
        User user = DbService.userService.getById(uid);
        if (StringUntil.isNullOrEmpty(user)) {
            throw new QxEx("请先登录");
        }
        Post post = DbService.postDbService.getById(postid);
        if (StringUntil.isNullOrEmpty(post)) {
            throw new QxEx("系统错误，帖子不存在！");
        }
        boolean isLiked = true;
        LambdaQueryWrapper<Like> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(Like::getLikeid)
                .eq(Like::getUid, uid)
                .eq(Like::getPostid, postid);
        if (DbService.likeDbService.count(queryWrapper) > 0) {
            isLiked = false;
        }

        if (isLiked) {
            String uuid = StringUntil.getUUID();
            LocalDateTime adddate = LocalDateTime.now();
            Like like = new Like();
            like.setLikeid(uuid);
            like.setUid(uid);
            like.setPostid(postid);
            like.setAdddata(adddate);
            DbService.likeDbService.save(like);
        }else {
            DbService.likeDbService.remove(queryWrapper);
        }
        post.setLikecount(WebService.likeService.getLikeCountByPostId(post.getPostid()));
        if (isLiked) {
            post.setIslike(1);
        }else {
            post.setIslike(0);
        }

        return QxResult.ok(post);
    }
}
