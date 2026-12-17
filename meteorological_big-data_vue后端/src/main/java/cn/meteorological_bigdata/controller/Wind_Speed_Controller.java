package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Wind_Speed;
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
@RequestMapping("/Qx/Wind_Speed")
@Api(tags = "实现风速相关接口")
public class Wind_Speed_Controller {

    @ApiOperation(value = "浏览风速信息")
    @RequestMapping(value = "/getWind_SpeedList", method = RequestMethod.POST, name = "浏览风速信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "observation_date_left", value = "实际观测时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_date_right", value = "实际观测时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_year", value = "实际观测年份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_month", value = "实际观测月份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_day", value = "实际观测日", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_hour", value = "实际观测小时", required = false, dataType = "String"),
            @ApiImplicitParam(name = "wind_speed_left", value = "左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "wind_speed_right", value = "右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String")
    })
    public QxResult getWind_SpeedList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                      LocalDateTime observation_date_right, String observation_year,
                                      String observation_month, String observation_day,
                                      String observation_hour, String wind_speed_left, String wind_speed_right,
                                      String district_station) throws QxEx {
        return WebService.windSpeedService.getWind_SpeedList(page, pageSize, observation_date_left, observation_date_right,
                observation_year, observation_month, observation_day, observation_hour, wind_speed_left,
                wind_speed_right, district_station);
    }

    @ApiOperation(value = "新增风速信息")
    @RequestMapping(value = "/saveWind_Speed", method = RequestMethod.POST, name = "新增风速信息")
    public QxResult saveWind_Speed(Wind_Speed wind_Speed) throws QxEx {
        return WebService.windSpeedService.saveWind_Speed(wind_Speed);
    }

    @ApiOperation(value = "修改风速信息")
    @RequestMapping(value = "/updateWind_Speed", method = RequestMethod.POST, name = "修改风速信息")
    public QxResult updateWind_Speed(Wind_Speed wind_Speed) throws QxEx {
        return WebService.windSpeedService.updateWind_Speed(wind_Speed);
    }

    @ApiOperation(value = "删除风速信息")
    @RequestMapping(value = "/deleteWind_Speed", method = RequestMethod.POST, name = "删除风速信息")
    public QxResult deleteWind_Speed(String[] fsids) throws QxEx {
        return WebService.windSpeedService.deleteWind_Speed(fsids);
    }

    @ApiOperation(value = "根据风速id查询风速信息")
    @RequestMapping(value = "/getWind_SpeedByFsid", method = RequestMethod.POST, name = "根据风速id查询风速信息")
    public QxResult getWind_SpeedByFsid(String fsid) throws QxEx {
        return WebService.windSpeedService.getWind_SpeedByFsid(fsid);
    }
}
