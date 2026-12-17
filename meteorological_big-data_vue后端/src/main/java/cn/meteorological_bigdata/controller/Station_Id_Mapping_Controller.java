package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Station_Id_Mapping;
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
@RequestMapping("/Qx/Station_Id_Mapping")
@Api(tags = "实现站点ID和站点名、经纬度的对应关系相关接口")
public class Station_Id_Mapping_Controller {
    @ApiOperation(value = "浏览站点ID和站点名、经纬度的对应关系信息")
    @RequestMapping(value = "/getStation_Id_MappingList", method = RequestMethod.POST, name = "浏览站点ID和站点名、经纬度的对应关系信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String"),
            @ApiImplicitParam(name = "WBAN", value = "NCDC WBAN编号", required = false, dataType = "String"),
            @ApiImplicitParam(name = "station_name", value = "观测站点名称", required = false, dataType = "String"),
            @ApiImplicitParam(name = "CTRY", value = "各国家简称id", required = false, dataType = "String"),
            @ApiImplicitParam(name = "ICAO", value = "国际民航组织ID", required = false, dataType = "String"),
            @ApiImplicitParam(name = "lat_left", value = "观测站点所处纬度（度分）_左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "lat_right", value = "观测站点所处纬度（度分）_右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "lon_left", value = "观测站点所处经度（度分）_左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "lon_right", value = "观测站点所处经度（度分）_右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "elev_left", value = "海拔（米）_左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "elev_right", value = "海拔（米）_右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "starttime_left", value = "开始记录时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "starttime_right", value = "开始记录时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "endtime_left", value = "结束记录时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "endtime_right", value = "结束记录时间_右区间", required = false, dataType = "Date")
    })
    public QxResult getStation_Id_MappingList(Integer page, Integer pageSize, String district_station, String WBAN,
                                              String station_name, String CTRY, String ICAO, String lat_left,
                                              String lat_right, String lon_left, String lon_right, String elev_left,
                                              String elev_right, LocalDateTime starttime_left, LocalDateTime starttime_right,
                                              LocalDateTime endtime_left, LocalDateTime endtime_right) throws QxEx {
        return WebService.stationIdMappingService.getStation_Id_MappingList(page, pageSize, district_station, WBAN,
                station_name, CTRY, ICAO, lat_left, lat_right, lon_left, lon_right, elev_left, elev_right,
                starttime_left, starttime_right, endtime_left, endtime_right);
    }

    @ApiOperation(value = "新增站点ID和站点名、经纬度的对应关系信息")
    @RequestMapping(value = "/saveStation_Id_Mapping", method = RequestMethod.POST, name = "新增站点ID和站点名、经纬度的对应关系信息")
    public QxResult saveStation_Id_Mapping(Station_Id_Mapping station_id_mapping) throws QxEx {
        return WebService.stationIdMappingService.saveStation_Id_Mapping(station_id_mapping);
    }

    @ApiOperation(value = "修改站点ID和站点名、经纬度的对应关系信息")
    @RequestMapping(value = "/updateStation_Id_Mapping", method = RequestMethod.POST, name = "修改站点ID和站点名、经纬度的对应关系信息")
    public QxResult updateStation_Id_Mapping(Station_Id_Mapping station_id_mapping) throws QxEx {
        return WebService.stationIdMappingService.updateStation_Id_Mapping(station_id_mapping);
    }

    @ApiOperation(value = "删除站点ID和站点名、经纬度的对应关系信息")
    @RequestMapping(value = "/deleteStation_Id_Mapping", method = RequestMethod.POST, name = "删除站点ID和站点名、经纬度的对应关系信息")
    public QxResult deleteStation_Id_Mapping(String[] stationids) throws QxEx {
        return WebService.stationIdMappingService.deleteStation_Id_Mapping(stationids);
    }

    @ApiOperation(value = "根据站点ID和站点名、经纬度的对应关系信息id查询站点ID和站点名、经纬度的对应关系信息")
    @RequestMapping(value = "/getStation_Id_MappingByStationIdMappingId", method = RequestMethod.POST, name = "根据站点ID和站点名、经纬度的对应关系信息id查询站点ID和站点名、经纬度的对应关系信息")
    public QxResult getStation_Id_MappingByStationIdMappingId(String station_id_mapping_id) throws QxEx {
        return WebService.stationIdMappingService.getStation_Id_MappingByStationIdMappingId(station_id_mapping_id);
    }

}
