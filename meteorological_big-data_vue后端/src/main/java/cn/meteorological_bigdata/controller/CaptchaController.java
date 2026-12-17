package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.untilEntity.Captcha;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.WebService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Qx/captcha")
@ApiModel(value = "实现验证码相关接口")
public class CaptchaController {

    @ApiOperation(value = "获取验证码")
    @RequestMapping(value = "/getCaptcha", method = RequestMethod.POST, name = "获取验证码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "captcha", value = "图片验证码", required = true, dataType = "Captcha")
    })
    public QxResult getCaptcha(Captcha captcha) {
        return QxResult.ok(WebService.captchaService.getCaptcha(captcha));
    }
}
