package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Dewpoint_Temperature;
import cn.meteorological_bigdata.entity.Spatial_Temperature;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Spatial_Temperature_Service {

    /**
     * @program:Spatial_Temperature_Service
     * @description:浏览空间温度信息
     * @author:郑迁炜
     * @create:2024/2/25 23:14
     */
    public QxResult getSpatial_TemperatureList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                               LocalDateTime observation_date_right, String observation_year,
                                               String observation_month, String observation_day,
                                               String observation_hour, String spatial_temperature_left,
                                               String spatial_temperature_right, String district_station) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Spatial_Temperature>(page, pageSize);
        var query = new QueryWrapper<Spatial_Temperature>().lambda();

        //查询条件
        if (!StringUntil.isNullOrEmpty(observation_date_left) && !StringUntil.isNullOrEmpty(observation_date_right)) {
            query.ge(Spatial_Temperature::getObservation_date, observation_date_left)
                    .le(Spatial_Temperature::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_left) && StringUntil.isNullOrEmpty(observation_date_right)) {
            query.eq(Spatial_Temperature::getObservation_date, observation_date_left);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_right) && !StringUntil.isNullOrEmpty(observation_date_left)) {
            query.eq(Spatial_Temperature::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_year)) {
            query.eq(Spatial_Temperature::getObservation_year, observation_year);
        }
        if (!StringUntil.isNullOrEmpty(observation_month)) {
            query.eq(Spatial_Temperature::getObservation_month, observation_month);
        }
        if (!StringUntil.isNullOrEmpty(observation_day)) {
            query.eq(Spatial_Temperature::getObservation_day, observation_day);
        }
        if (!StringUntil.isNullOrEmpty(observation_hour)) {
            query.eq(Spatial_Temperature::getObservation_hour, observation_hour);
        }

        //区间查询
        if (!StringUntil.isNullOrEmpty(spatial_temperature_left) && !StringUntil.isNullOrEmpty(spatial_temperature_right)) {
            query.ge(Spatial_Temperature::getSpatial_temperature, spatial_temperature_left)
                    .le(Spatial_Temperature::getSpatial_temperature, spatial_temperature_right);
        }
        if (!StringUntil.isNullOrEmpty(spatial_temperature_left) && StringUntil.isNullOrEmpty(spatial_temperature_right)) {
            query.eq(Spatial_Temperature::getSpatial_temperature, spatial_temperature_left);
        }
        if (!StringUntil.isNullOrEmpty(spatial_temperature_right) && StringUntil.isNullOrEmpty(spatial_temperature_left)) {
            query.eq(Spatial_Temperature::getSpatial_temperature, spatial_temperature_right);
        }
        if (!StringUntil.isNullOrEmpty(district_station)) {
            query.eq(Spatial_Temperature::getDistrict_station, district_station);
        }
        //根据新增时间进行降序排序
        query.orderByDesc(Spatial_Temperature::getAdddate);

        DbService.spatialTemperatureService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:Spatial_Temperature_Service
     * @description:新增空间温度信息
     * @author:郑迁炜
     * @create:2024/2/25 23:17
     */
    public QxResult saveSpatial_Temperature(Spatial_Temperature spatialTemperature) throws QxEx {
        if (StringUntil.isNullOrEmpty(spatialTemperature.getObservation_date())) {
            throw new QxEx("观测时间不能为空");
        }
        if (StringUntil.isNullOrEmpty(spatialTemperature.getSpatial_temperature())) {
            throw new QxEx("空间温度不能为空");
        }
        if (StringUntil.isNullOrEmpty(spatialTemperature.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        int year = spatialTemperature.getObservation_date().getYear();
        int mouth = spatialTemperature.getObservation_date().getMonthValue();
        int day = spatialTemperature.getObservation_date().getDayOfMonth();
        int hour = spatialTemperature.getObservation_date().getHour();

        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        spatialTemperature.setKjwdid(uuid);
        spatialTemperature.setAdddate(now);
        spatialTemperature.setUpdatedate(now);
        spatialTemperature.setObservation_year(year);
        spatialTemperature.setObservation_month(mouth);
        spatialTemperature.setObservation_day(day);
        spatialTemperature.setObservation_hour(hour);

        DbService.spatialTemperatureService.save(spatialTemperature);
        return QxResult.ok();
    }

    /**
     * @program:Spatial_Temperature_Service
     * @description:修改空间温度信息
     * @author:郑迁炜
     * @create:2024/2/25 23:20
     */
    public QxResult updateSpatial_Temperature(Spatial_Temperature spatialTemperature) throws QxEx {
        if (StringUntil.isNullOrEmpty(spatialTemperature.getKjwdid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.spatialTemperatureService.updateById(spatialTemperature);
        return QxResult.ok();
    }

    /**
     * @program:Spatial_Temperature_Service
     * @description:删除空间温度信息
     * @author:郑迁炜
     * @create:2024/2/25 23:21
     */
    public QxResult deleteSpatial_Temperature(String[] kjwdids) throws QxEx {
        if (StringUntil.isNullOrEmpty(kjwdids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var kjwdid : kjwdids) {
            DbService.spatialTemperatureService.removeById(kjwdid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Spatial_Temperature_Service
     * @description:根据空间温度id获取空间温度信息
     * @author:郑迁炜
     * @create:2024/2/25 23:23
     */
    public QxResult getSpatial_TemperatureBySpatialTemperatureId(String kjwdid) {
        if (StringUntil.isNullOrEmpty(kjwdid)) {
            return QxResult.bad("请选择想要查询对象");
        }
        var spatialTemperature = DbService.spatialTemperatureService.getById(kjwdid);
        if (StringUntil.isNullOrEmpty(spatialTemperature)) {
            throw new QxEx("查询的对象不存在");
        }
        return QxResult.ok(spatialTemperature);
    }
}
