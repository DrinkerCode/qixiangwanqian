package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Sky_Condition_Code_Detail;
import cn.meteorological_bigdata.exception.QxEx;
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
@RequestMapping("/Qx/Sky_Condition_Code_Detail")
@Api(tags = "实现天空条件总覆盖范围代码注释相关接口")
public class Sky_Condition_Code_Detail_Controller {

    @ApiOperation(value = "浏览天空条件总覆盖范围代码注释信息")
    @RequestMapping(value = "/getSky_Condition_Code_DetailList", method = RequestMethod.POST, name = "浏览天空条件总覆盖范围代码注释信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "sky_condition_code", value = "天空条件总覆盖范围代码id", required = false, dataType = "String"),
            @ApiImplicitParam(name = "sky_condition_code_detail", value = "天空条件总覆盖范围代码注释内容", required = false, dataType = "String")
    })
    public QxResult getSky_Condition_Code_DetailList(Integer page, Integer pageSize,
                                                     String sky_condition_code, String sky_condition_code_detail) throws QxEx {
        return WebService.skyConditionCodeDetailService.getSky_Condition_Code_DetailList(page, pageSize,
                sky_condition_code, sky_condition_code_detail);
    }

    @ApiOperation(value = "新增天空条件总覆盖范围代码注释信息")
    @RequestMapping(value = "/saveSky_Condition_Code_Detail", method = RequestMethod.POST, name = "新增天空条件总覆盖范围代码注释信息")
    public QxResult saveSky_Condition_Code_Detail(Sky_Condition_Code_Detail skyConditionCodeDetail) throws QxEx {
        return WebService.skyConditionCodeDetailService.saveSky_Condition_Code_Detail(skyConditionCodeDetail);
    }

    @ApiOperation(value = "修改天空条件总覆盖范围代码注释信息")
    @RequestMapping(value = "/updateSky_Condition_Code_Detail", method = RequestMethod.POST, name = "修改天空条件总覆盖范围代码注释信息")
    public QxResult updateSky_Condition_Code_Detail(Sky_Condition_Code_Detail skyConditionCodeDetail) throws QxEx {
        return WebService.skyConditionCodeDetailService.updateSky_Condition_Code_Detail(skyConditionCodeDetail);
    }

    @ApiOperation(value = "删除天空条件总覆盖范围代码注释信息")
    @RequestMapping(value = "/deleteSky_Condition_Code_Detail", method = RequestMethod.POST, name = "删除天空条件总覆盖范围代码注释信息")
    public QxResult deleteSky_Condition_Code_Detail(String[] skyConditionCodes) throws QxEx {
        return WebService.skyConditionCodeDetailService.deleteSky_Condition_Code_Detail(skyConditionCodes);
    }

    @ApiOperation(value = "根据天空条件总覆盖范围代码注释id获取天空条件总覆盖范围代码注释信息")
    @RequestMapping(value = "/getSky_Condition_Code_DetailBySkyConditionCodeDetailId", method = RequestMethod.POST, name = "根据天空条件总覆盖范围代码注释id获取天空条件总覆盖范围代码注释信息")
    public QxResult getSky_Condition_Code_DetailBySkyConditionCodeDetailId(String skyConditionCode) throws QxEx {
        return WebService.skyConditionCodeDetailService.getSky_Condition_Code_DetailBySkyConditionCodeDetailId(skyConditionCode);
    }
}
