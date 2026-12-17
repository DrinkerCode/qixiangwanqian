package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.*;
import cn.meteorological_bigdata.entity.Dao.PostDao;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.filter.SensitivityFilter;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.WebService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class Post_Service {
    /**
     * @program:Post_Service
     * @description:遍历帖子
     * @author:郑迁炜
     * @create:2024/4/8 21:46
     */
    public QxResult getPostList(Integer page, Integer pageSize, String uid, String title) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 3;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<>(page, pageSize);
        var query = new QueryWrapper<Post>().lambda();
        if (!StringUntil.isNullOrEmpty(title)) {
            query.like(Post::getTitle, title);
        }
        query.orderByAsc(Post::getAdddate);
        List<Post> posts = DbService.postDbService.list(query);
        List<PostDao> postDTOs = new ArrayList<>();
        LambdaQueryWrapper<Like> queryWrapper = new LambdaQueryWrapper<>();

        for (Post post : posts) {
            PostDao postDao = new PostDao();
            postDao.setPost(post);
            postDao.setUsername(DbService.userService.getById(post.getUid()).getUsername());
            post.setLikecount(WebService.likeService.getLikeCountByPostId(post.getPostid()));
            post.setCommentcount(WebService.commentService.getCommentCountByPostId(post.getPostid()));
            queryWrapper.select(Like::getLikeid)
                    .eq(Like::getUid, uid)
                    .eq(Like::getPostid, post.postid);
            if (DbService.likeDbService.count(queryWrapper) > 0) {
                post.setIslike(1);
            } else {
                post.setIslike(0);
            }
            postDTOs.add(postDao);
        }
        posts.forEach(post -> {
            if (post.uid.equals(uid)) {
                post.isCurrentUserPost = "1";
            }else {
                post.isCurrentUserPost = "0";
            }
        });
        ipage.setTotal(postDTOs.size());
        List<PostDao> postDAOList = new ArrayList<>();
        for (int i = 0; i < pageSize && i < postDTOs.size(); i++) {
            if (page == 1) {
                postDAOList.add(postDTOs.get(i));
            }
            if (page > 1) {
                if (i == posts.size() - (page - 1) * pageSize ) {
                    break;
                }
                postDAOList.add(postDTOs.get(i + (pageSize * (page - 1))));
            }
        }
        for (int i = 0; i < postDAOList.size(); i++) {
            if (postDAOList.get(i).getPost().getPostid().equals("1")) {
                postDAOList.remove(i);
            }
        }
        return QxResult.ok(ipage.getTotal(), postDAOList);
    }

    /**
     * @program:Post_Service
     * @description:获取帖子详情
     * @author:郑迁炜
     * @create:2024/4/9 0:32
     */
    public QxResult getPostDetail(String postid, String uid) {
        if (StringUntil.isNullOrEmpty(postid) || StringUntil.isNullOrEmpty(uid)) {
            return QxResult.bad("参数错误");
        }
        Post post = DbService.postDbService.getById(postid);
        PostDao postDao = new PostDao();
        postDao.setUsername(DbService.userService.getById(post.getUid()).getUsername());
        post.setLikecount(WebService.likeService.getLikeCountByPostId(post.getPostid()));
        post.setCommentcount(WebService.commentService.getCommentCountByPostId(post.getPostid()));
        if (post.uid.equals(uid)) {
            post.setIsCurrentUserPost("1");
        }else {
            post.setIsCurrentUserPost("0");
        }
        LambdaQueryWrapper<Like> queryWrapperLike = new LambdaQueryWrapper<>();
        queryWrapperLike.select(Like::getLikeid)
                .eq(Like::getUid, uid)
                .eq(Like::getPostid, post.postid);
        if (DbService.likeDbService.count(queryWrapperLike) > 0) {
            post.setIslike(1);
        } else {
            post.setIslike(0);
        }


        List<Comment> comments = WebService.commentService.getCommentsByPostId(postid);
        comments.sort(Comparator.comparing(Comment::getUpdatedate).reversed());
        for (Comment comment : comments) {
            if (StringUntil.isNullOrEmpty(comment.username)) {
                User commenter = DbService.userService.getById(comment.getUid());
                comment.setUsername(commenter.getUsername());
            }
            LambdaQueryWrapper<CommentLike> queryWrapperCommentLike = new LambdaQueryWrapper<>();
            queryWrapperCommentLike.eq(CommentLike::getUid, uid)
                    .eq(CommentLike::getCommentid, comment.getCid());
            comment.setCommentlikecount(WebService.commentLikeService.getCommentLikeByComentId(comment.getCid()));
            if (DbService.commentLikeDbService.count(queryWrapperCommentLike) > 0) {
                comment.setIslike(1);
            } else {
                comment.setIslike(0);
            }

            if (comment.uid.equals(uid)) {
                comment.setIsCurrentUserComment("1");
            }else {
                comment.setIsCurrentUserComment("0");
            }

            WebService.commentService.setChildrenIsCurrentUserComment(comment, uid);
        }
        List<Object> result = new ArrayList<>();
//        QxResult qxResult = new QxResult<>();
//        qxResult.result = post;
//        qxResult.result1 = postDao;
//        qxResult.result2 = comments;
        result.add(post);
        result.add(postDao);
        result.add(comments);
        return QxResult.ok(result);
    }

    /**
     * @program:Post_Service
     * @description:获取单个用户的发帖详情
     * @author:郑迁炜
     * @create:2024/4/9 1:20
     */
    public QxResult getUserPostDetail(Integer page, Integer pageSize, String uid, String title,
                                      LocalDateTime adddate_left, LocalDateTime adddate_right) {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 3;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }

        var ipage = new Page<Post>(page, pageSize);
        QueryWrapper<Post> query = new QueryWrapper();
        query.eq("uid", uid);
        List<Post> posts = DbService.postDbService.list(query);
        List<PostDao> postDTOs = new ArrayList<>();
        if (!StringUntil.isNullOrEmpty(title)) {
            query.like("title", title);
        }
        if (!StringUntil.isNullOrEmpty(adddate_left)) {
            query.ge("adddate", adddate_left);
        }
        if (!StringUntil.isNullOrEmpty(adddate_right)) {
            query.le("adddate", adddate_right);
        }
        query.lambda().orderByDesc(Post::getAdddate);
        int isLiked = 0;
        LambdaQueryWrapper<Like> queryWrapper = new LambdaQueryWrapper<>();

        for (Post post : posts) {
            PostDao postDao = new PostDao();
            postDao.setPost(post);
            postDao.setUsername(DbService.userService.getById(post.getUid()).getUsername());
            post.setLikecount(WebService.likeService.getLikeCountByPostId(post.getPostid()));
            post.setCommentcount(WebService.commentService.getCommentCountByPostId(post.getPostid()));
            queryWrapper.select(Like::getLikeid)
                    .eq(Like::getUid, uid)
                    .eq(Like::getPostid, post.postid);
            if (DbService.likeDbService.count(queryWrapper) > 0) {
                isLiked = 1;
                post.setIslike(isLiked);
            } else {
                post.setIslike(isLiked);
            }
            postDTOs.add(postDao);
        }

        return QxResult.ok(ipage.getTotal(), postDTOs);
    }


    /**
     * @program:Post_Service
     * @description:发帖
     * @author:郑迁炜
     * @create:2024/4/9 8:41
     */
    public QxResult savePosting(Post post) {
        if (StringUntil.isNullOrEmpty(post)) {
            throw new QxEx("参数错误！");
        }
        if (SensitivityFilter.containsSensitiveWords(post.getContent()) || SensitivityFilter.containsSensitiveWords(post.getTitle())) {
            throw new QxEx("帖子内容包含敏感词汇！");
        }
        String uuid = StringUntil.getUUID();
        post.setPostid(uuid);
        post.setIslike(0);
//        post.setLikecount(0);
//        post.setCommentcount(0);
        post.setAdddate(LocalDateTime.now());
        post.setUpdatedate(LocalDateTime.now());
        DbService.postDbService.save(post);

        return QxResult.ok(post);
    }


    /**
     * @program:Post_Service
     * @description:删帖
     * @author:郑迁炜
     * @create:2024/4/9 8:56
     */
    public QxResult deletePost(String[] postids) {
        if (StringUntil.isNullOrEmpty(postids)) {
            throw new QxEx("请选择想要删除的对象");
        }
        for (String postid : postids) {
            var query =  new UpdateWrapper<Comment>()
                    .set("postid", "1")
                    .eq("postid", postid);

            DbService.commentDbService.update(query);
            var queryLike = new QueryWrapper<Like>().lambda()
                            .eq(Like::getPostid, postid);
            DbService.likeDbService.remove(queryLike);
            DbService.postDbService.removeById(postid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Post_Service
     * @description:修改帖子
     * @author:郑迁炜
     * @create:2024/4/9 9:59
     */
    public QxResult updatePost(Post post) {
        if (StringUntil.isNullOrEmpty(post.getPostid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.postDbService.updateById(post);
        return QxResult.ok();
    }
}
