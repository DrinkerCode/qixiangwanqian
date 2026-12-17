package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Superuser;
import cn.meteorological_bigdata.entity.User;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.services.LoginService;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.QxLogUtil;
import cn.meteorological_bigdata.utils.qxUntils.RemoteIpUntil;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import cn.meteorological_bigdata.utils.WebService;
import com.anji.captcha.model.common.ResponseModel;
import com.anji.captcha.model.vo.CaptchaVO;
import com.anji.captcha.service.CaptchaService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bestvike.linq.Linq;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/Qx/Login")
@Api(tags = "实现登录相关接口")
public class Login_Controller {
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username", value = "用户名", required = true, dataType = "String"),
            @ApiImplicitParam(name = "password", value = "密码", required = true, dataType = "String"),
            @ApiImplicitParam(name = "nonceStr", value = "滑块验证码_随机字符串", required = true, dataType = "String"),
            @ApiImplicitParam(name = "value", value = "滑块验证码_验证值", required = true, dataType = "String")
    })
    @ApiOperation(value = "用户请求登录", notes = "用户请求登录")
    @RequestMapping(value = "/userLogin", method = RequestMethod.POST)
    public QxResult userLogin(HttpServletRequest request, String username, String password, String nonceStr, String value){
        if (!StringUntil.isNullOrEmpty(value)) {
            var msg = WebService.captchaService.checkImageCode(nonceStr,value);
            if (!StringUntil.isNullOrEmpty(msg)) {
                throw new QxEx("验证码异常");
            }
        }

        var qxResult = QxResult.ok();
        //获取实时登录Ip
        var loginIp = RemoteIpUntil.getRemoteIp(request);
        var loginUser = WebService.userService.login(username, password, loginIp);
        var query_adminUser = new QueryWrapper<Superuser>().lambda();
        query_adminUser.eq(Superuser::getUsername, username).eq(Superuser::getPassword,password);
        var superUser = Linq.of(DbService.superuserService.list(query_adminUser)).firstOrDefault();

        if (StringUntil.isNullOrEmpty(loginUser) && StringUntil.isNullOrEmpty(superUser)) {
            throw new QxEx("账号异常");
        }
        qxResult.result1 = loginUser;
        if (DbService.superuserService.exists(query_adminUser)) {
            qxResult.result = "0";
        }else {
            qxResult.result = "1";
        }
        return qxResult;
    }

    @ApiOperation(value = "用户退出登录")
    @RequestMapping(value = "/userLoginOut", method = RequestMethod.POST, name = "用户退出登录")
    public QxResult loginOut() {
        var loginUser = LoginService.getLoginUserModel();
        if (StringUntil.isEmpty(loginUser) || loginUser == null) {
            return QxResult.ok();
        }
        QxLogUtil.info(this.getClass(), "移除登录的用户 -> " + loginUser.getUsername());
        LoginService.removeLoginUserModel();
        return QxResult.ok();
    }

}
