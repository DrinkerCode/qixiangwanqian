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
@RequestMapping("Qx/CommentLike")
@Api(tags = "实现评论点赞相关接口")
public class CommentLike_Controller {

    @ApiOperation(value = "评论点赞")
    @RequestMapping(value = "/addCommentLike", method = RequestMethod.POST, name = "评论点赞")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "uid", value = "用户id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "commentid", value = "评论id", required = true, dataType = "String")
    })
    public QxResult addCommentLike(String uid, String commentid){
        return WebService.commentLikeService.addCommentLike(uid, commentid);
    }
}
