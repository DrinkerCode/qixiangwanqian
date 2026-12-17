package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Spatial_Temperature;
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
@RequestMapping("/Qx/Spatial_Temperature")
@Api(tags = "实现空间温度相关接口")
public class Spatial_Temperature_Controller {
    @ApiOperation(value = "浏览空间温度信息")
    @RequestMapping(value = "/getSpatial_TemperatureList", method = RequestMethod.POST, name = "浏览空间温度信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "observation_date_left", value = "实际观测时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_date_right", value = "实际观测时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_year", value = "实际观测年份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_month", value = "实际观测月份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_day", value = "实际观测日", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_hour", value = "实际观测小时", required = false, dataType = "String"),
            @ApiImplicitParam(name = "spatial_temperature_left", value = "左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "spatial_temperature_right", value = "右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String")
    })
    public QxResult getSpatial_TemperatureList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                               LocalDateTime observation_date_right, String observation_year,
                                               String observation_month, String observation_day,
                                               String observation_hour, String spatial_temperature_left,
                                               String spatial_temperature_right, String district_station) throws QxEx {
        return WebService.spatialTemperatureService.getSpatial_TemperatureList(page, pageSize, observation_date_left, observation_date_right,
                observation_year, observation_month, observation_day, observation_hour, spatial_temperature_left,
                spatial_temperature_right, district_station);
    }

    @ApiOperation(value = "新增空间温度信息")
    @RequestMapping(value = "/saveSpatial_Temperature", method = RequestMethod.POST, name = "新增空间温度信息")
    public QxResult saveSpatial_Temperature(Spatial_Temperature spatialTemperature) {
        return WebService.spatialTemperatureService.saveSpatial_Temperature(spatialTemperature);
    }

    @ApiOperation(value = "修改空间温度信息")
    @RequestMapping(value = "/updateSpatial_Temperature", method = RequestMethod.POST, name = "修改空间温度信息")
    public QxResult updateSpatial_Temperature(Spatial_Temperature spatialTemperature) {
        return WebService.spatialTemperatureService.updateSpatial_Temperature(spatialTemperature);
    }

    @ApiOperation(value = "删除空间温度信息")
    @RequestMapping(value = "/deleteSpatial_Temperature", method = RequestMethod.POST, name = "删除空间温度信息")
    public QxResult deleteSpatial_Temperature(String[] kjwdids) {
        return WebService.spatialTemperatureService.deleteSpatial_Temperature(kjwdids);
    }

    @ApiOperation(value = "根据空间温度id获取空间温度信息")
    @RequestMapping(value = "/getSpatial_TemperatureBySpatialTemperatureId", method = RequestMethod.POST, name = "根据空间温度id获取空间温度信息")
    public QxResult getSpatial_TemperatureBySpatialTemperatureId(String kjwdid) {
        return WebService.spatialTemperatureService.getSpatial_TemperatureBySpatialTemperatureId(kjwdid);
    }

}