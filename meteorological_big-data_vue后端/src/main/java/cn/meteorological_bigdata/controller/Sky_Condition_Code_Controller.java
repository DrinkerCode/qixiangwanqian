package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Sky_Condition_Code;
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

import java.time.LocalDateTime;

@RestController
@RequestMapping("/Qx/Sky_Condition_Code")
@Api(tags = "实现天空条件总覆盖范围代码相关接口")
public class Sky_Condition_Code_Controller {
    @ApiOperation(value = "浏览天空条件总覆盖范围代码信息")
    @RequestMapping(value = "/getSky_Condition_CodeList", method = RequestMethod.POST, name = "浏览天空条件总覆盖范围代码信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "observation_date_left", value = "实际观测时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_date_right", value = "实际观测时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_year", value = "实际观测年份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_month", value = "实际观测月份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_day", value = "实际观测日", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_hour", value = "实际观测小时", required = false, dataType = "String"),
            @ApiImplicitParam(name = "sky_condition_code_left", value = "左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "sky_condition_code_right", value = "右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String")
    })
    public QxResult getSky_Condition_CodeList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                              LocalDateTime observation_date_right, String observation_year,
                                              String observation_month, String observation_day,
                                              String observation_hour, String sky_condition_code_left,
                                              String sky_condition_code_right, String district_station) throws QxEx {
        return WebService.skyConditionCodeService.getSky_Condition_CodeList(page, pageSize, observation_date_left, observation_date_right,
                observation_year, observation_month, observation_day, observation_hour,
                sky_condition_code_left, sky_condition_code_right, district_station);
    }

    @ApiOperation(value = "新增天空条件总覆盖范围代码信息")
    @RequestMapping(value = "/saveSky_Condition_Code", method = RequestMethod.POST, name = "新增天空条件总覆盖范围代码信息")
    public QxResult saveSky_Condition_Code(Sky_Condition_Code skyConditionCode) {
        return WebService.skyConditionCodeService.saveSky_Condition_Code(skyConditionCode);
    }

    @ApiOperation(value = "修改天空条件总覆盖范围代码信息")
    @RequestMapping(value = "/updateSky_Condition_Code", method = RequestMethod.POST, name = "修改天空条件总覆盖范围代码信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "sky_Condition_Code", value = "天空条件总覆盖范围代码信息", required = true, dataType = "Sky_Condition_Code")
    })
    public QxResult updateSky_Condition_Code(Sky_Condition_Code skyConditionCode) {
        return WebService.skyConditionCodeService.updateSky_Condition_Code(skyConditionCode);
    }

    @ApiOperation(value = "删除天空条件总覆盖范围代码信息")
    @RequestMapping(value = "/deleteSky_Condition_Code", method = RequestMethod.POST, name = "删除天空条件总覆盖范围代码信息")
    public QxResult deleteSky_Condition_Code(String[] skyConditionCodeIds) {
        return WebService.skyConditionCodeService.deleteSky_Condition_Code(skyConditionCodeIds);
    }

    @ApiOperation(value = "根据天空条件总覆盖范围代码id获取天空条件总覆盖范围代码信息")
    @RequestMapping(value = "/getSky_Condition_CodeBySkyConditionCodeId", method = RequestMethod.POST, name = "根据天空条件总覆盖范围代码id获取天空条件总覆盖范围代码信息")
    public QxResult getSky_Condition_CodeBySkyConditionCodeId(String skyConditionCodeId) {
        return WebService.skyConditionCodeService.getSky_Condition_CodeBySkyConditionCodeId(skyConditionCodeId);
    }


}
