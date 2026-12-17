package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Wind_Direction;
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
@RequestMapping("/Qx/Wind_Direction")
@Api(tags = "实现风向相关接口")
public class Wind_Direction_Controller {

    @ApiOperation(value = "浏览风向信息")
    @RequestMapping(value = "/getWind_DirectionList", method = RequestMethod.POST, name = "浏览风向信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "observation_date_left", value = "实际观测时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_date_right", value = "实际观测时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_year", value = "实际观测年份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_month", value = "实际观测月份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_day", value = "实际观测日", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_hour", value = "实际观测小时", required = false, dataType = "String"),
            @ApiImplicitParam(name = "wind_direction_left", value = "左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "wind_direction_right", value = "右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String")
    })
    public QxResult getWind_DirectionList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                          LocalDateTime observation_date_right, String observation_year,
                                          String observation_month, String observation_day,
                                          String observation_hour, String wind_direction_left, String wind_direction_right,
                                          String district_station) throws QxEx {
        return WebService.windDirectionService.getWind_DirectionList(page, pageSize, observation_date_left, observation_date_right,
                observation_year, observation_month, observation_day, observation_hour,
                wind_direction_left, wind_direction_right, district_station);
    }

    @ApiOperation(value = "新增风向信息")
    @RequestMapping(value = "/saveWind_Direction", method = RequestMethod.POST, name = "新增风向信息")
    public QxResult saveWind_Direction(Wind_Direction wind_Direction) throws QxEx {
        return WebService.windDirectionService.saveWind_Direction(wind_Direction);
    }

    @ApiOperation(value = "修改风向信息")
    @RequestMapping(value = "/updateWind_Direction", method = RequestMethod.POST, name = "修改风向信息")
    public QxResult updateWind_Direction(Wind_Direction wind_Direction) throws QxEx {
        return WebService.windDirectionService.updateWind_Direction(wind_Direction);
    }

    @ApiOperation(value = "删除风向信息")
    @RequestMapping(value = "/deleteWind_Direction", method = RequestMethod.POST, name = "删除风向信息")
    public QxResult deleteWind_Direction(String[] fxids) throws QxEx {
        return WebService.windDirectionService.deleteWind_Direction(fxids);
    }

    @ApiOperation(value = "根据风向id查询风向信息")
    @RequestMapping(value = "/getWind_DirectionByFxid", method = RequestMethod.POST, name = "根据风向id查询风向信息")
    public QxResult getWind_DirectionByFxid(String fxid) throws QxEx {
        return WebService.windDirectionService.getWind_DirectionByFxid(fxid);
    }
}
