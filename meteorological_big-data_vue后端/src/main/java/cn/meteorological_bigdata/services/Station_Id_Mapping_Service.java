package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Station_Id_Mapping;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Station_Id_Mapping_Service {

    /**
     * @program:Station_Id_Mapping_Service
     * @description:浏览站点ID和站点名、经纬度的对应关系信息
     * @author:郑迁炜
     * @create:2024/2/25 23:38
     */
    public QxResult getStation_Id_MappingList(Integer page, Integer pageSize, String district_station, String WBAN,
                                              String station_name, String CTRY, String ICAO, String lat_left,
                                              String lat_right, String lon_left, String lon_right, String elev_left,
                                              String elev_right, LocalDateTime starttime_left, LocalDateTime starttime_right,
                                              LocalDateTime endtime_left, LocalDateTime endtime_right) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Station_Id_Mapping>(page, pageSize);
        var query = new QueryWrapper<Station_Id_Mapping>().lambda();

        if (!StringUntil.isNullOrEmpty(district_station)) {
            query.eq(Station_Id_Mapping::getDistrict_station, district_station);
        }
        if (!StringUntil.isNullOrEmpty(WBAN)) {
            query.eq(Station_Id_Mapping::getWBAN, WBAN);
        }
        if (!StringUntil.isNullOrEmpty(station_name)) {
            query.like(Station_Id_Mapping::getStation_name, station_name);
        }
        if (!StringUntil.isNullOrEmpty(CTRY)) {
            query.eq(Station_Id_Mapping::getCTRY, CTRY);
        }
        if (!StringUntil.isNullOrEmpty(ICAO)) {
            query.eq(Station_Id_Mapping::getCTRY, ICAO);
        }
        //区间查询
        if (!StringUntil.isNullOrEmpty(lat_left) && StringUntil.isNullOrEmpty(lat_right)) {
            query.eq(Station_Id_Mapping::getLat, lat_left);
        }
        if (StringUntil.isNullOrEmpty(lat_left) && !StringUntil.isNullOrEmpty(lat_right)) {
            query.eq(Station_Id_Mapping::getLat, lat_right);
        }
        if (!StringUntil.isNullOrEmpty(lon_left) && StringUntil.isNullOrEmpty(lon_right)) {
            query.eq(Station_Id_Mapping::getLon, lon_left);
        }
        if (StringUntil.isNullOrEmpty(lon_left) && !StringUntil.isNullOrEmpty(lon_right)) {
            query.eq(Station_Id_Mapping::getLon, lon_right);
        }
        if (!StringUntil.isNullOrEmpty(elev_left) && StringUntil.isNullOrEmpty(elev_right)) {
            query.eq(Station_Id_Mapping::getElev, elev_left);
        }
        if (StringUntil.isNullOrEmpty(elev_left) && !StringUntil.isNullOrEmpty(elev_right)) {
            query.eq(Station_Id_Mapping::getElev, elev_right);
        }
        if (!StringUntil.isNullOrEmpty(starttime_left) && StringUntil.isNullOrEmpty(starttime_right)) {
            query.eq(Station_Id_Mapping::getStarttime, starttime_left);
        }
        if (StringUntil.isNullOrEmpty(starttime_left) && !StringUntil.isNullOrEmpty(starttime_right)) {
            query.eq(Station_Id_Mapping::getStarttime, elev_right);
        }
        if (!StringUntil.isNullOrEmpty(endtime_left) && StringUntil.isNullOrEmpty(endtime_right)) {
            query.eq(Station_Id_Mapping::getEndtime, endtime_left);
        }
        if (StringUntil.isNullOrEmpty(endtime_left) && !StringUntil.isNullOrEmpty(endtime_left)) {
            query.eq(Station_Id_Mapping::getEndtime, endtime_left);
        }

        //根据新增时间进行降序排序
        query.orderByDesc(Station_Id_Mapping::getStarttime);

        DbService.stationIdMappingService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());


    }

    /**
     * @program:Station_Id_Mapping_Service
     * @description:新增站点ID和站点名、经纬度的对应关系信息
     * @author:郑迁炜
     * @create:2024/2/25 23:52
     */
    public QxResult saveStation_Id_Mapping(Station_Id_Mapping stationIdMapping) throws QxEx {
        if (StringUntil.isNullOrEmpty(stationIdMapping.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getWBAN())) {
            throw new QxEx("NCDC WBAN编号不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getStation_name())) {
            throw new QxEx("观测站点名称不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getCTRY())) {
            throw new QxEx("各国家简称id不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getICAO())) {
            throw new QxEx("国际民航组织ID不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getLat())) {
            throw new QxEx("纬度不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getLon())) {
            throw new QxEx("经度不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getElev())) {
            throw new QxEx("海拔不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getStarttime())) {
            throw new QxEx("开始记录时间不能为空");
        }
        if (StringUntil.isNullOrEmpty(stationIdMapping.getEndtime())) {
            throw new QxEx("结束记录时间不能为空");
        }
        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        stationIdMapping.setStationid(uuid);
//        stationIdMapping.setAdddate(now);
//        stationIdMapping.setUpdatedate(now);

        DbService.stationIdMappingService.save(stationIdMapping);
        return QxResult.ok();
    }

    /**
     * @program:Station_Id_Mapping_Service
     * @description:修改站点ID和站点名、经纬度的对应关系信息
     * @author:郑迁炜
     * @create:2024/2/25 23:58
     */
    public QxResult updateStation_Id_Mapping(Station_Id_Mapping stationIdMapping) throws QxEx {
        if (StringUntil.isNullOrEmpty(stationIdMapping.getStationid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.stationIdMappingService.updateById(stationIdMapping);
        return QxResult.ok();
    }

    /**
     * @program:Station_Id_Mapping_Service
     * @description:删除站点ID和站点名、经纬度的对应关系信息
     * @author:郑迁炜
     * @create:2024/2/25 23:59
     */
    public QxResult deleteStation_Id_Mapping(String[] stationids) throws QxEx {
        if (StringUntil.isNullOrEmpty(stationids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var stationid : stationids) {
            DbService.stationIdMappingService.removeById(stationid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Station_Id_Mapping_Service
     * @description:根据站点ID和站点名、经纬度的对应关系信息id查询站点ID和站点名、经纬度的对应关系信息
     * @author:郑迁炜
     * @create:2024/2/26 0:01
     */
    public QxResult getStation_Id_MappingByStationIdMappingId(String station_id_mapping_id) throws QxEx {
        if (StringUntil.isNullOrEmpty(station_id_mapping_id)) {
            throw new QxEx("请选择想要查询对象");
        }
        var stationIdMapping = DbService.stationIdMappingService.getById(station_id_mapping_id);
        if (StringUntil.isNullOrEmpty(stationIdMapping)) {
            throw new QxEx("查询不到该对象");
        }
        return QxResult.ok(stationIdMapping);
    }
}
