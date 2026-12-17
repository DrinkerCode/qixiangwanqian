package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Observation_Station;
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
@RequestMapping("/Qx/Observation_Station")
@Api(tags = "实现观测站点相关接口")
public class Observation_Station_Controller {
    @ApiOperation(value = "浏览观测站点信息")
    @RequestMapping(value = "/getObservation_StationList", method = RequestMethod.POST, name = "浏览观测站点信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "province", value = "省", required = false, dataType = "String"),
            @ApiImplicitParam(name = "station_name", value = "站点名称", required = false, dataType = "String"),
            @ApiImplicitParam(name = "lat_left", value = "纬度左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "lat_right", value = "纬度右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "lon_left", value = "经度左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "lon_right", value = "经度右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "pressure_sensor_sea_level_left", value = "气压传感器拔海高度左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "pressure_sensor_sea_level_right", value = "气压传感器拔海高度右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_site_elevation_left", value = "观测场拔海高度左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_site_elevation_right", value = "观测场拔海高度右区间", required = false, dataType = "String"),
    })
    public QxResult getObservation_StationList(Integer page, Integer pageSize, String province,
                                               String station_name, String lat_left, String lat_right,
                                               String lon_left, String lon_right,
                                               String pressure_sensor_sea_level_left, String pressure_sensor_sea_level_right,
                                               String observation_site_elevation_left, String observation_site_elevation_right) throws QxEx {
        return WebService.observationStationService.getObservation_StationList(page, pageSize, province, station_name,
                lat_left, lat_right, lon_left, lon_right,
                pressure_sensor_sea_level_left, pressure_sensor_sea_level_right,
                observation_site_elevation_left, observation_site_elevation_right);
    }

    @ApiOperation(value = "新增观测站点信息")
    @RequestMapping(value = "/saveObservation_Station", method = RequestMethod.POST, name = "保存观测站点信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "observation_station", value = "观测站点", required = true, dataType = "Observation_Station")
    })
    public QxResult saveObservation_Station(Observation_Station observation_station) throws QxEx {
        return WebService.observationStationService.saveObservation_Station(observation_station);
    }

    @ApiOperation(value = "更新观测站点信息")
    @RequestMapping(value = "/updateObservation_Station", method = RequestMethod.POST, name = "修改观测站点信息")
    public QxResult updateObservation_Station(Observation_Station observation_station) throws QxEx {
        return WebService.observationStationService.updateObservation_Station(observation_station);
    }
    @ApiOperation(value = "删除观测站点信息")
    @RequestMapping(value = "/deleteObservation_Station", method = RequestMethod.POST, name = "删除观测站点信息")
    public QxResult deleteObservation_Station(String[] district_stations) throws QxEx {
        return WebService.observationStationService.deleteObservation_Station(district_stations);
    }
    @ApiOperation(value = "根据观测站点id查询观测站点信息")
    @RequestMapping(value = "/getObservation_StationByDistrictStation", method = RequestMethod.POST, name = "根据观测站点id查询观测站点信息")
    public QxResult getObservation_StationByDistrictStation(String district_station) throws QxEx {
        return WebService.observationStationService.getObservation_StationByDistrictStation(district_station);
    }
}
