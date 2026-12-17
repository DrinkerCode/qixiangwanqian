package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Dewpoint_Temperature;
import cn.meteorological_bigdata.entity.Sea_Level_Pressure;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Sea_Level_Pressure_Service {
    /**
     * @program:Sea_Level_Pressure_Service
     * @description:海平面压力数据浏览
     * @author:郑迁炜
     * @create:2024/2/22 10:07
     */
    public QxResult getSea_Level_PressureList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                              LocalDateTime observation_date_right, String observation_year,
                                              String observation_month, String observation_day,
                                              String observation_hour, String sea_level_pressure_left,
                                              String sea_level_pressure_right, String district_station) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Sea_Level_Pressure>(page, pageSize);
        var query = new QueryWrapper<Sea_Level_Pressure>().lambda();

        if (!StringUntil.isNullOrEmpty(observation_date_left) && !StringUntil.isNullOrEmpty(observation_date_right)) {
            query.ge(Sea_Level_Pressure::getObservation_date, observation_date_left)
                    .le(Sea_Level_Pressure::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_left) && StringUntil.isNullOrEmpty(observation_date_right)) {
            query.eq(Sea_Level_Pressure::getObservation_date, observation_date_left);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_right) && !StringUntil.isNullOrEmpty(observation_date_left)) {
            query.eq(Sea_Level_Pressure::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_year)) {
            query.eq(Sea_Level_Pressure::getObservation_year, observation_year);
        }
        if (!StringUntil.isNullOrEmpty(observation_month)) {
            query.eq(Sea_Level_Pressure::getObservation_month, observation_month);
        }
        if (!StringUntil.isNullOrEmpty(observation_day)) {
            query.eq(Sea_Level_Pressure::getObservation_day, observation_day);
        }
        if (!StringUntil.isNullOrEmpty(observation_hour)) {
            query.eq(Sea_Level_Pressure::getObservation_hour, observation_hour);
        }
        //区间查询
        if (!StringUntil.isNullOrEmpty(sea_level_pressure_left) && !StringUntil.isNullOrEmpty(sea_level_pressure_right)) {
            query.ge(Sea_Level_Pressure::getSea_level_pressure, sea_level_pressure_left)
                    .le(Sea_Level_Pressure::getSea_level_pressure, sea_level_pressure_right);
        }
        if (!StringUntil.isNullOrEmpty(sea_level_pressure_left) && StringUntil.isNullOrEmpty(sea_level_pressure_right)) {
            query.eq(Sea_Level_Pressure::getSea_level_pressure, sea_level_pressure_left);
        }
        if (!StringUntil.isNullOrEmpty(sea_level_pressure_right) && StringUntil.isNullOrEmpty(sea_level_pressure_left)) {
            query.eq(Sea_Level_Pressure::getSea_level_pressure, sea_level_pressure_right);
        }
        if (!StringUntil.isNullOrEmpty(district_station)) {
            query.eq(Sea_Level_Pressure::getDistrict_station, district_station);
        }
        //根据新增时间进行降序排序
        query.orderByDesc(Sea_Level_Pressure::getAdddate);

        DbService.seaLevelPressureService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:Sea_Level_Pressure_Service
     * @description:新增海平面压力信息
     * @author:郑迁炜
     * @create:2024/2/22 10:09
     */
    public QxResult saveSea_Level_Pressure(Sea_Level_Pressure sea_Level_Pressure) throws QxEx {
        if (StringUntil.isNullOrEmpty(sea_Level_Pressure.getObservation_date())) {
            throw new QxEx("观测时间不能为空");
        }
        if (StringUntil.isNullOrEmpty(sea_Level_Pressure.getSea_level_pressure())) {
            throw new QxEx("海平面压力不能为空");
        }
        if (StringUntil.isNullOrEmpty(sea_Level_Pressure.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        int year = sea_Level_Pressure.getObservation_date().getYear();
        int mouth = sea_Level_Pressure.getObservation_date().getMonthValue();
        int day = sea_Level_Pressure.getObservation_date().getDayOfMonth();
        int hour = sea_Level_Pressure.getObservation_date().getHour();

        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        sea_Level_Pressure.setHpmylid(uuid);
        sea_Level_Pressure.setAdddate(now);
        sea_Level_Pressure.setUpdatedate(now);
        sea_Level_Pressure.setObservation_year(year);
        sea_Level_Pressure.setObservation_month(mouth);
        sea_Level_Pressure.setObservation_day(day);
        sea_Level_Pressure.setObservation_hour(hour);

        DbService.seaLevelPressureService.save(sea_Level_Pressure);
        return QxResult.ok();
    }

    /**
     * @program:Sea_Level_Pressure_Service
     * @description:修改海平面压力信息
     * @author:郑迁炜
     * @create:2024/2/22 10:09
     */
    public QxResult updateSea_Level_Pressure(Sea_Level_Pressure sea_Level_Pressure) throws QxEx {
        if (StringUntil.isNullOrEmpty(sea_Level_Pressure.getHpmylid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.seaLevelPressureService.updateById(sea_Level_Pressure);
        return QxResult.ok();
    }

    /**
     * @program:Sea_Level_Pressure_Service
     * @description:删除海平面压力信息
     * @author:郑迁炜
     * @create:2024/2/22 10:09
     */
    public QxResult deleteSea_Level_Pressure(String[] hpmylids) throws QxEx {
        if (StringUntil.isNullOrEmpty(hpmylids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var hpmylid : hpmylids) {
            DbService.seaLevelPressureService.removeById(hpmylid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Sea_Level_Pressure_Service
     * @description:根据海平面压力id查询海平面压力信息
     * @author:郑迁炜
     * @create:2024/2/22 10:09
     */
    public QxResult getSea_Level_PressureByHpmylid(String hpmylid) throws QxEx {
        if (StringUntil.isNullOrEmpty(hpmylid)) {
            throw new QxEx("请选择想要查询对象");
        }
        var sea_Level_Pressure = DbService.seaLevelPressureService.getById(hpmylid);
        if (StringUntil.isNullOrEmpty(sea_Level_Pressure)) {
            throw new QxEx("查询的对象不存在");
        }
        return QxResult.ok(sea_Level_Pressure);
    }
}
