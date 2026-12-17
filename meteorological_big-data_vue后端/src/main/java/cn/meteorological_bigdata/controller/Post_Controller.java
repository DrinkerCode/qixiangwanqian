package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Post;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.WebService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("Qx/Post")
@Api(tags = "实现帖子相关接口")
public class Post_Controller {
    @ApiOperation(value = "获取帖子列表")
    @RequestMapping(value = "/getPostList", method = RequestMethod.POST, name = "获取帖子列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "uid", value = "用户id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "title", value = "帖子标题", required = true, dataType = "String")
    })
    public QxResult getPostList(Integer page, Integer pageSize, String uid, String title) {
        return WebService.postService.getPostList(page, pageSize, uid, title);
    }


    @ApiOperation(value = "获取帖子详情")
    @RequestMapping(value = "/getPostDetail", method = RequestMethod.POST, name = "获取帖子详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postid", value = "帖子id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "uid", value = "用户id", required = true, dataType = "String")
    })
    public QxResult getPostDetail(String postid, String uid) {
        return WebService.postService.getPostDetail(postid, uid);
    }

    @ApiOperation(value = "获取单个用户的发帖详情")
    @RequestMapping(value = "/getUserPostDetail", method = RequestMethod.POST, name = "获取单个用户的发帖详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "uid", value = "用户id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "title", value = "帖子标题", required = false, dataType = "String"),
            @ApiImplicitParam(name = "adddate_left", value = "发帖时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "adddate_right", value = "发帖时间_右区间", required = false, dataType = "Date"),

    })
    public QxResult getUserPostDetail(Integer page, Integer pageSize, String uid, String title, LocalDateTime adddate_left, LocalDateTime adddate_right) {
        return WebService.postService.getUserPostDetail(page, pageSize, uid, title, adddate_left, adddate_right);
    }

    @ApiOperation(value = "发布帖子")
    @RequestMapping(value = "/savePosting", method = RequestMethod.POST, name = "发布帖子")
    public QxResult savePosting(Post post) {
        return WebService.postService.savePosting(post);
    }

    @ApiOperation(value = "删除帖子")
    @RequestMapping(value = "/deletePost", method = RequestMethod.POST, name = "删除帖子")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postids", value = "帖子id", required = true, dataType = "Array<String>")
    })
    public QxResult deletePost(String[] postids) {
        return WebService.postService.deletePost(postids);
    }

    @ApiOperation(value = "更新帖子")
    @RequestMapping(value = "/updatePost", method = RequestMethod.POST, name = "更新帖子")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postid", value = "帖子id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "uid", value = "用户id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "title", value = "帖子标题", required = true, dataType = "String"),
            @ApiImplicitParam(name = "content", value = "帖子内容", required = true, dataType = "String")
    })
    public QxResult updatePost(Post post) {
        return WebService.postService.updatePost(post);
    }



}
