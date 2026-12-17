package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Liquid_Precipitation_Six_Hour;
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
@RequestMapping("/Qx/Liquid_Precipitation_Six_Hour")
@Api(tags = "实现液体沉淀深度尺寸-六小时持续时间相关接口")
public class Liquid_Precipitation_Six_Hour_Controller {
    @ApiOperation(value = "浏览液体沉淀深度尺寸-六小时持续时间信息")
    @RequestMapping(value = "/getLiquid_Precipitation_Six_HourList", method = RequestMethod.POST, name = "浏览液体沉淀深度尺寸-六小时持续时间信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "observation_date_left", value = "实际观测时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_date_right", value = "实际观测时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_year", value = "实际观测年份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_month", value = "实际观测月份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_day", value = "实际观测日", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_hour", value = "实际观测小时", required = false, dataType = "String"),
            @ApiImplicitParam(name = "liquid_precipitation_six_hour_left", value = "左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "liquid_precipitation_six_hour_right", value = "右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String")
    })
    public QxResult getLiquid_Precipitation_Six_HourList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                                         LocalDateTime observation_date_right, String observation_year,
                                                         String observation_month, String observation_day,
                                                         String observation_hour, String liquid_precipitation_six_hour_left,
                                                         String liquid_precipitation_six_hour_right, String district_station) throws QxEx {
        return WebService.linquidSixService.getLiquid_Precipitation_Six_HourList(page, pageSize, observation_date_left, observation_date_right,
                observation_year, observation_month, observation_day, observation_hour, liquid_precipitation_six_hour_left,
                liquid_precipitation_six_hour_right, district_station);
    }

    @ApiOperation(value = "新增液体沉淀深度尺寸-六小时持续时间信息")
    @RequestMapping(value = "/saveLiquid_Precipitation_Six_Hour", method = RequestMethod.POST, name = "新增液体沉淀深度尺寸-六小时持续时间信息")
    public QxResult saveLiquid_Precipitation_Six_Hour(Liquid_Precipitation_Six_Hour liquid_precipitation_six_hour) throws QxEx {
        return WebService.linquidSixService.saveLiquid_Precipitation_Six_Hour(liquid_precipitation_six_hour);
    }

    @ApiOperation(value = "更新液体沉淀深度尺寸-六小时持续时间信息")
    @RequestMapping(value = "/updateLiquid_Precipitation_Six_Hour", method = RequestMethod.POST, name = "更新液体沉淀深度尺寸-六小时持续时间信息")
    public QxResult updateLiquid_Precipitation_Six_Hour(Liquid_Precipitation_Six_Hour liquid_precipitation_six_hour) throws QxEx {
        return WebService.linquidSixService.updateLiquid_Precipitation_Six_Hour(liquid_precipitation_six_hour);
    }

    @ApiOperation(value = "删除液体沉淀深度尺寸-六小时持续时间信息")
    @RequestMapping(value = "/deleteLiquid_Precipitation_Six_Hour", method = RequestMethod.POST, name = "删除液体沉淀深度尺寸-六小时持续时间信息")
    public QxResult deleteLiquid_Precipitation_Six_Hour(String[] ytcdxdccsixhourids) throws QxEx {
        return WebService.linquidSixService.deleteLiquid_Precipitation_Six_Hour(ytcdxdccsixhourids);
    }

    @ApiOperation(value = "通过id查询液体沉淀深度尺寸-六小时持续时间信息")
    @RequestMapping(value = "/getLiquid_Precipitation_Six_HourByYtcdxdccsixhourid", method = RequestMethod.POST, name = "通过id查询液体沉淀深度尺寸-六小时持续时间信息")
    public QxResult getLiquid_Precipitation_Six_HourByYtcdxdccsixhourid(String ytcdxdccsixhourid) throws QxEx {
        return WebService.linquidSixService.getLiquid_Precipitation_Six_HourByYtcdxdccsixhourid(ytcdxdccsixhourid);
    }
}
