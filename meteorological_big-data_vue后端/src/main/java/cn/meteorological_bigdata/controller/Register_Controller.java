package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.WebService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Qx/Register")
@Api(tags = "实现注册相关接口")
public class Register_Controller {

    @ApiOperation(value = "注册用户信息")
    @RequestMapping(value = "/getRegister", method = RequestMethod.POST, name = "注册用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username", value = "用户账号", required = true, dataType = "String"),
            @ApiImplicitParam(name = "password", value = "用户密码", required = true, dataType = "String"),
            @ApiImplicitParam(name = "name", value = "用户姓名", required = true, dataType = "String"),
            @ApiImplicitParam(name = "phone", value = "用户手机号", required = true, dataType = "String"),
            @ApiImplicitParam(name = "address", value = "用户联系住址", required = false, dataType = "String"),
            @ApiImplicitParam(name = "email", value = "用户邮箱", required = true, dataType = "String"),
    })
    public QxResult register(String username, String password, String name, String phone, String address, String email) {

        if(username == null || StringUntil.isEmpty(username)) {
            throw new QxEx("账号不能为空");
        }
        if (password == null || StringUntil.isEmpty(password)) {
            throw new QxEx("密码不能为空");
        }
        if (name == null || StringUntil.isEmpty(name)) {
            throw new QxEx("姓名不能为空");
        }
        if (phone == null || StringUntil.isEmpty(phone)) {
            throw new QxEx("手机号不能为空");
        }
        if (email == null || StringUntil.isEmpty(email)) {
            throw new QxEx("邮箱不能为空");
        }

        var registerUser = WebService.registerService.register(username, password, name, phone, address, email);

        var qxResult = QxResult.ok();
        qxResult.result1 = registerUser;
        return qxResult;
    }
}
