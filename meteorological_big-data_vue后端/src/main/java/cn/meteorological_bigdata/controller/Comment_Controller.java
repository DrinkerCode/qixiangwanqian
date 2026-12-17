package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.WebService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("Qx/Comment")
@Api(tags = "实现评论相关接口")
public class Comment_Controller {

    @ApiOperation(value = "新增评论")
    @RequestMapping(value = "/addComment", method = RequestMethod.POST, name = "新增评论")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "uid", value = "用户id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "postid", value = "帖子id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "content", value = "评论内容", required = true, dataType = "String"),
            @ApiImplicitParam(name = "parentcommentid", value = "父级评论id", required = false, dataType = "String")
    })
    public QxResult addComment(String uid, String postid, String content, String parentcommentid) {
        return WebService.commentService.addComment(uid, postid, content, parentcommentid);
    }

    @ApiOperation(value = "删除评论")
    @RequestMapping(value = "/deleteComment", method = RequestMethod.POST, name = "删除评论")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "cids", value = "评论id", required = true, dataType = "String")
    })
    public QxResult deleteComment(String[] cids) {
        return WebService.commentService.deleteComment(cids);
    }
}
