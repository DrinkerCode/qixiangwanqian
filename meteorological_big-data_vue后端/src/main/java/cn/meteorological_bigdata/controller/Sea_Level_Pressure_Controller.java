package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Sea_Level_Pressure;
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
@RequestMapping("/Qx/Sea_Level_Pressure")
@Api(tags = "实现海平面压力相关接口")
public class Sea_Level_Pressure_Controller {
    @ApiOperation(value = "浏览海平面压力信息")
    @RequestMapping(value = "/getSea_Level_PressureList", method = RequestMethod.POST, name = "浏览海平面压力信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "observation_date_left", value = "实际观测时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_date_right", value = "实际观测时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_year", value = "实际观测年份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_month", value = "实际观测月份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_day", value = "实际观测日", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_hour", value = "实际观测小时", required = false, dataType = "String"),
            @ApiImplicitParam(name = "sea_level_pressure_left", value = "左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "sea_level_pressure_right", value = "右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String")

    })
    public QxResult getSea_Level_PressureList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                              LocalDateTime observation_date_right, String observation_year,
                                              String observation_month, String observation_day,
                                              String observation_hour, String sea_level_pressure_left,
                                              String sea_level_pressure_right, String district_station) throws QxEx {
        return WebService.seaLevelPressureService.getSea_Level_PressureList(page, pageSize, observation_date_left, observation_date_right,
                observation_year, observation_month, observation_day, observation_hour, sea_level_pressure_left,
                sea_level_pressure_right, district_station);
    }

    @ApiOperation(value = "新增海平面压力信息")
    @RequestMapping(value = "/saveSea_Level_Pressure", method = RequestMethod.POST, name = "新增海平面压力信息")
    public QxResult saveSea_Level_Pressure(Sea_Level_Pressure sea_Level_Pressure) throws QxEx {
        return WebService.seaLevelPressureService.saveSea_Level_Pressure(sea_Level_Pressure);
    }

    @ApiOperation(value = "修改海平面压力信息")
    @RequestMapping(value = "/updateSea_Level_Pressure", method = RequestMethod.POST, name = "修改海平面压力信息")
    public QxResult updateSea_Level_Pressure(Sea_Level_Pressure sea_Level_Pressure) throws QxEx {
        return WebService.seaLevelPressureService.updateSea_Level_Pressure(sea_Level_Pressure);
    }

    @ApiOperation(value = "删除海平面压力信息")
    @RequestMapping(value = "/deleteSea_Level_Pressure", method = RequestMethod.POST, name = "删除海平面压力信息")
    public QxResult deleteSea_Level_Pressure(String[] hpmylids) throws QxEx {
        return WebService.seaLevelPressureService.deleteSea_Level_Pressure(hpmylids);
    }

    @ApiOperation(value = "根据海平面压力id查询海平面压力信息")
    @RequestMapping(value = "/getSea_Level_PressureByHpmylid", method = RequestMethod.POST, name = "根据海平面压力id查询海平面压力信息")
    public QxResult getSea_Level_PressureByHpmylid(String hpmylid) throws QxEx {
        return WebService.seaLevelPressureService.getSea_Level_PressureByHpmylid(hpmylid);
    }

}
