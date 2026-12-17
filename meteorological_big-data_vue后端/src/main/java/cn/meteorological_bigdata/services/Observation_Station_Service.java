package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Observation_Station;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

@Service
public class Observation_Station_Service {
    /**
     * @program:Observation_Station_Service
     * @description:浏览观测站点信息
     * @author:郑迁炜
     * @create:2024/2/21 21:56
     */
    public QxResult getObservation_StationList(Integer page, Integer pageSize, String province, String station_name,
                                               String lat_left, String lat_right, String lon_left, String lon_right,
                                               String pressure_sensor_sea_level_left, String pressure_sensor_sea_level_right,
                                               String observation_site_elevation_left, String observation_site_elevation_right) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Observation_Station>(page, pageSize);
        var query = new QueryWrapper<Observation_Station>().lambda();

        //查询条件
        if (!StringUntil.isNullOrEmpty(province)) {
            query.like(Observation_Station::getProvince, province);
        }
        if (!StringUntil.isNullOrEmpty(station_name)) {
            query.like(Observation_Station::getStation_name, station_name);
        }
        //区间查询
        if (!StringUntil.isNullOrEmpty(lat_left)) {
            query.le(Observation_Station::getLat, lat_left);
        }
        if (!StringUntil.isNullOrEmpty(lat_right)) {
            query.ge(Observation_Station::getLat, lat_right);
        }
        if (!StringUntil.isNullOrEmpty(lon_left)) {
            query.le(Observation_Station::getLon, lon_left);
        }
        if (!StringUntil.isNullOrEmpty(lon_right)) {
            query.ge(Observation_Station::getLon, lon_right);
        }
        //区间查询
        if (!StringUntil.isNullOrEmpty(pressure_sensor_sea_level_left) && StringUntil.isNullOrEmpty(pressure_sensor_sea_level_right)) {
            query.eq(Observation_Station::getPressure_sensor_sea_level, pressure_sensor_sea_level_left);
        }
        if (StringUntil.isNullOrEmpty(pressure_sensor_sea_level_left) && !StringUntil.isNullOrEmpty(pressure_sensor_sea_level_right)) {
            query.eq(Observation_Station::getPressure_sensor_sea_level, pressure_sensor_sea_level_right);
        }
        if (!StringUntil.isNullOrEmpty(pressure_sensor_sea_level_left)) {
            query.le(Observation_Station::getPressure_sensor_sea_level, pressure_sensor_sea_level_left);
        }
        if (!StringUntil.isNullOrEmpty(pressure_sensor_sea_level_right)) {
            query.ge(Observation_Station::getPressure_sensor_sea_level, pressure_sensor_sea_level_right);
        }

        if (!StringUntil.isNullOrEmpty(observation_site_elevation_left) && StringUntil.isNullOrEmpty(observation_site_elevation_right)) {
            query.eq(Observation_Station::getObservation_site_elevation, observation_site_elevation_left);
        }
        if (StringUntil.isNullOrEmpty(observation_site_elevation_left) && !StringUntil.isNullOrEmpty(observation_site_elevation_right)) {
            query.eq(Observation_Station::getObservation_site_elevation, observation_site_elevation_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_site_elevation_left)) {
            query.le(Observation_Station::getObservation_site_elevation, observation_site_elevation_left);
        }
        if (!StringUntil.isNullOrEmpty(observation_site_elevation_right)) {
            query.ge(Observation_Station::getObservation_site_elevation, observation_site_elevation_right);
        }
        //----end----

        DbService.observationStationService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:Observation_Station_Service
     * @description:新增观测站点信息
     * @author:郑迁炜
     * @create:2024/2/21 22:44
     */
    public QxResult saveObservation_Station(Observation_Station observation_station) throws QxEx {
        if (StringUntil.isNullOrEmpty(observation_station.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        if (StringUntil.isNullOrEmpty(observation_station.getProvince())) {
            throw new QxEx("观测点位于省份不能为空");
        }
        if (StringUntil.isNullOrEmpty(observation_station.getStation_name())) {
            throw new QxEx("观测站点名称不能为空");
        }
        if (StringUntil.isNullOrEmpty(observation_station.getLat())) {
            throw new QxEx("观测站点所处纬度（度分）不能为空");
        }
        if (StringUntil.isNullOrEmpty(observation_station.getLon())) {
            throw new QxEx("观测站点所处经度（度分）不能为空");
        }
        if (StringUntil.isNullOrEmpty(observation_station.getPressure_sensor_sea_level())) {
            throw new QxEx("气压传感器拔海高度（米）不能为空");
        }
        if (StringUntil.isNullOrEmpty(observation_station.getObservation_site_elevation())) {
            throw new QxEx("观测场拔海高度（米）不能为空");
        }

        DbService.observationStationService.save(observation_station);
        return QxResult.ok();
    }

    /**
     * @program:Observation_Station_Service
     * @description:更新观测站点信息
     * @author:郑迁炜
     * @create:2024/2/21 23:18
     */
    public QxResult updateObservation_Station(Observation_Station observation_station) throws QxEx {
        if (StringUntil.isNullOrEmpty(observation_station.getDistrict_station())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.observationStationService.updateById(observation_station);
        return QxResult.ok();
    }

    /**
     * @program:Observation_Station_Service
     * @description:删除观测站点信息
     * @author:郑迁炜
     * @create:2024/2/21 23:22
     */
    public QxResult deleteObservation_Station(String[] district_stations) throws QxEx {
        if (StringUntil.isNullOrEmpty(district_stations)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var district_station : district_stations) {
            DbService.observationStationService.removeById(district_station);
        }
        return QxResult.ok();
    }

    /**
     * @program:Observation_Station_Service
     * @description:根据观测站点id查询观测站点信息
     * @author:郑迁炜
     * @create:2024/2/21 23:26
     */
    public QxResult getObservation_StationByDistrictStation(String district_station) throws QxEx {
        if (StringUntil.isNullOrEmpty(district_station)) {
            throw new QxEx("请选择想要查询对象");
        }
        var observation_Station = DbService.observationStationService.getById(district_station);
        if (StringUntil.isEmpty(observation_Station)) {
            throw new QxEx("查询对象不存在");
        }
        return QxResult.ok(observation_Station);
    }

}
