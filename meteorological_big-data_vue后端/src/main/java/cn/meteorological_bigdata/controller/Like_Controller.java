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
@RequestMapping("Qx/PostLike")
@Api(tags = "实现帖子点赞相关接口")
public class Like_Controller {

    @ApiOperation(value = "帖子点赞")
    @RequestMapping(value = "/addLike", method = RequestMethod.POST, name = "帖子点赞")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "uid", value = "用户id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "postid", value = "帖子id", required = true, dataType = "String")
    })
    public QxResult addLike(String uid, String postid) {
        return WebService.likeService.addLike(uid, postid);
    }
}
