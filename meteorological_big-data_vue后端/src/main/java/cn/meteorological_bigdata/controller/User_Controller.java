package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.User;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.WebService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Qx/User")
@Api(tags = "实现用户信息相关接口")
public class User_Controller {
    @ApiOperation(value = "浏览总体用户信息")
    @RequestMapping(value = "/getUserList", method = RequestMethod.POST, name = "浏览总体用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "username", value = "模糊查询用户名", required = false, dataType = "String"),
            @ApiImplicitParam(name = "name", value = "模糊查询姓名", required = false, dataType = "String")
    })
    public QxResult getUserList(HttpServletRequest request, Integer page, Integer pageSize, String username, String name) {
        return WebService.userService.getListByPage(page, pageSize, username, name, null);
    }

    @ApiOperation(value = "模糊查询用户")
    @RequestMapping(value = "/getUser", method = RequestMethod.POST, name = "模糊查询用户")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "username", value = "用户账号", required = false, dataType = "String"),
            @ApiImplicitParam(name = "uid", value = "用户id", required = false, dataType = "String"),
            @ApiImplicitParam(name = "name", value = "用户名", required = false, defaultValue = "String")
    })
    public QxResult getUser(Integer page, Integer pageSize, String username, String uid, String name){
        return WebService.userService.getUser(page, pageSize, username, uid, name);
    }

    /**
     * @program:User_Controller
     * @description:新增用户
     * 前端需反传的参数必须是User类的实例其中包含username,password,name,phone,address,email
     * @author:郑迁炜
     * @create:2024/2/21 10:10
     */
    @ApiOperation(value = "新增用户")
    @RequestMapping(value = "/saveUser", method = RequestMethod.POST, name = "新增用户")
    public QxResult saveUser(User user) {
        return WebService.userService.saveUser(user);
    }

    @ApiOperation(value = "修改用户")
    @RequestMapping(value = "/updateUser", method = RequestMethod.POST, name = "修改用户")
    public QxResult updateUser(User user) {
        return WebService.userService.updateUser(user);
    }

    @ApiOperation(value = "删除用户")
    @RequestMapping(value = "/deleteUser", method = RequestMethod.POST, name = "删除用户")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "uids", value = "用户ids", required = true, dataType = "String")
    })
    public QxResult deleteUser(String[] uids) {
        return WebService.userService.deleteUser(uids);
    }

    @ApiOperation(value = "根据Uid获取用户信息")
    @RequestMapping(value = "/getUserByUid", method = RequestMethod.POST, name = "根据Uid获取用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "uid", value = "用户id", required = true, dataType = "String")
    })
    public QxResult getUserByUid(String uid, HttpServletRequest request) {
        return WebService.userService.getUserByUid(uid);
    }
}
