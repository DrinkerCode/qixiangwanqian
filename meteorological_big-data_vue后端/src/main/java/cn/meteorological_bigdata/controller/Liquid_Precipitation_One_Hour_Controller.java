package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Liquid_Precipitation_One_Hour;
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

import java.time.LocalDateTime;

@RestController
@RequestMapping("/Qx/Liquid_Precipitation_One_Hour")
@Api(tags = "实现液体沉淀深度尺寸-一小时持续时间相关接口")
public class Liquid_Precipitation_One_Hour_Controller {
    @ApiOperation(value = "浏览液体沉淀深度尺寸-一小时持续时间信息")
    @RequestMapping(value = "/getLiquid_Precipitation_One_HourList", method = RequestMethod.POST, name = "浏览液体沉淀深度尺寸-一小时持续时间信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "observation_date_left", value = "实际观测时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_date_right", value = "实际观测时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_year", value = "实际观测年份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_month", value = "实际观测月份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_day", value = "实际观测日", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_hour", value = "实际观测小时", required = false, dataType = "String"),
            @ApiImplicitParam(name = "liquid_precipitation_one_hour_left", value = "左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "liquid_precipitation_one_hour_right", value = "右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String")
    })
    public QxResult getLiquid_Precipitation_One_HourList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                                         LocalDateTime observation_date_right, String observation_year,
                                                         String observation_month, String observation_day,
                                                         String observation_hour, String liquid_precipitation_one_hour_left,
                                                         String liquid_precipitation_one_hour_right, String district_station) throws QxEx {
        return WebService.linquidOneService.getLinquipitation_One_HourList(page, pageSize, observation_date_left, observation_date_right,
                observation_year, observation_month, observation_day, observation_hour, liquid_precipitation_one_hour_left,
                liquid_precipitation_one_hour_right, district_station);
    }

    @ApiOperation(value = "新增液体沉淀深度尺寸-一小时持续时间信息")
    @RequestMapping(value = "/saveLiquid_Precipitation_One_Hour", method = RequestMethod.POST, name = "新增液体沉淀深度尺寸-一小时持续时间信息")
    public QxResult saveLiquid_Precipitation_One_Hour(Liquid_Precipitation_One_Hour liquid_precipitation_one_hour) throws QxEx {
        return WebService.linquidOneService.saveLiquid_Precipitation_One_Hour(liquid_precipitation_one_hour);
    }

    @ApiOperation(value = "修改液体沉淀深度尺寸-一小时持续时间信息")
    @RequestMapping(value = "/updateLiquid_Precipitation_One_Hour")
    public QxResult updateLiquid_Precipitation_One_Hour(Liquid_Precipitation_One_Hour liquid_precipitation_one_hour) throws QxEx {
        return WebService.linquidOneService.updateLiquid_Precipitation_One_Hour(liquid_precipitation_one_hour);
    }

    @ApiOperation(value = "删除液体沉淀深度尺寸-一小时持续时间信息")
    @RequestMapping(value = "/deleteLiquid_Precipitation_One_Hour")
    public QxResult deleteLiquid_Precipitation_One_Hour(String[] ytcdxdcconehourids) throws QxEx {
        return WebService.linquidOneService.deleteLiquid_Precipitation_One_Hour(ytcdxdcconehourids);
    }

    @ApiOperation(value = "根据id查询液体沉淀深度尺寸-一小时持续时间信息")
    @RequestMapping(value = "/getLiquid_Precipitation_One_HourByYtcdxdcconehourid")
    public QxResult getLiquid_Precipitation_One_HourByYtcdxdcconehourid(String ytcdxdcconehourid) throws QxEx {
        return WebService.linquidOneService.getLiquid_Precipitation_One_HourByYtcdxdcconehourid(ytcdxdcconehourid);
    }

    @ApiOperation(value = "七大地理分区划分降水量")
    @RequestMapping(value = "/getEchartsLiquid_PrecipitationrByDistrict", method = RequestMethod.POST, name = "七大地理分区划分降水量")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "choice", value = "1[一小时降水量],6[六小时降水量]", required = false, dataType = "String"),
            @ApiImplicitParam(name = "year_one", value = "年", required = false, dataType = "String"),
            @ApiImplicitParam(name = "year_two", value = "年", required = false, dataType = "String")
    })
    public QxResult getEchartsLiquid_PrecipitationrByDistrict(String choice, String date_left,String date_right) {
        if (StringUntil.isNullOrEmpty(choice) || choice.equals("1")) {
            return WebService.linquidOneService.getEchartsLiquid_PrecipitationrByDistrict(date_left, date_right);
        }else {
            return WebService.linquidSixService.getEchartsLiquid_PrecipitationrByDistrict(date_left, date_right);
        }
    }

    @ApiOperation(value = "该年份全国每月降水量均值（一小时与六小时对比）")
    @RequestMapping(value = "/getEchartsLiquid_PrecipitationrByYear", method = RequestMethod.POST, name = "该年份全国每月降水量均值（一小时与六小时对比）")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "date", value = "年", required = false, dataType = "String"),
    })
    public QxResult getEchartsLiquid_PrecipitationrByYear(String date) {
        return WebService.linquidOneService.getEchartsLiquid_PrecipitationrByYear(date);
    }

}
