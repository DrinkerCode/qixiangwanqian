package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Dewpoint_Temperature;
import cn.meteorological_bigdata.entity.Wind_Speed;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Wind_Speed_Service {

    /**
     * @program:Wind_Speed_Service
     * @description:浏览风速信息
     * @author:郑迁炜
     * @create:2024/2/26 16:00
     */
    public QxResult getWind_SpeedList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                      LocalDateTime observation_date_right, String observation_year,
                                      String observation_month, String observation_day,
                                      String observation_hour, String wind_speed_left, String wind_speed_right,
                                      String district_station) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Wind_Speed>(page, pageSize);
        var query = new QueryWrapper<Wind_Speed>().lambda();

        //查询条件
        if (!StringUntil.isNullOrEmpty(observation_date_left) && !StringUntil.isNullOrEmpty(observation_date_right)) {
            query.ge(Wind_Speed::getObservation_date, observation_date_left)
                    .le(Wind_Speed::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_left) && StringUntil.isNullOrEmpty(observation_date_right)) {
            query.eq(Wind_Speed::getObservation_date, observation_date_left);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_right) && !StringUntil.isNullOrEmpty(observation_date_left)) {
            query.eq(Wind_Speed::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_year)) {
            query.eq(Wind_Speed::getObservation_year, observation_year);
        }
        if (!StringUntil.isNullOrEmpty(observation_month)) {
            query.eq(Wind_Speed::getObservation_month, observation_month);
        }
        if (!StringUntil.isNullOrEmpty(observation_day)) {
            query.eq(Wind_Speed::getObservation_day, observation_day);
        }
        if (!StringUntil.isNullOrEmpty(observation_hour)) {
            query.eq(Wind_Speed::getObservation_hour, observation_hour);
        }
        //区间查询
        if (!StringUntil.isNullOrEmpty(wind_speed_left) && !StringUntil.isNullOrEmpty(wind_speed_right)) {
            query.ge(Wind_Speed::getWind_speed, wind_speed_left)
                    .le(Wind_Speed::getWind_speed, wind_speed_right);
        }
        if (!StringUntil.isNullOrEmpty(wind_speed_left) && StringUntil.isNullOrEmpty(wind_speed_right)) {
            query.eq(Wind_Speed::getWind_speed, wind_speed_left);
        }
        if (!StringUntil.isNullOrEmpty(wind_speed_right) && StringUntil.isNullOrEmpty(wind_speed_left)) {
            query.eq(Wind_Speed::getWind_speed, wind_speed_right);
        }
        if (!StringUntil.isNullOrEmpty(district_station)) {
            query.eq(Wind_Speed::getDistrict_station, district_station);
        }
        //根据新增时间进行降序排序
        query.orderByDesc(Wind_Speed::getAdddate);

        DbService.windSpeedService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:Wind_Speed_Service
     * @description:新增风速信息
     * @author:郑迁炜
     * @create:2024/2/26 16:03
     */
    public QxResult saveWind_Speed(Wind_Speed wind_Speed) throws QxEx {
        if (StringUntil.isNullOrEmpty(wind_Speed.getObservation_date())) {
            throw new QxEx("观测时间不能为空");
        }
        if (StringUntil.isNullOrEmpty(wind_Speed.getWind_speed())) {
            throw new QxEx("风俗信息不能为空");
        }
        if (StringUntil.isNullOrEmpty(wind_Speed.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        int year = wind_Speed.getObservation_date().getYear();
        int mouth = wind_Speed.getObservation_date().getMonthValue();
        int day = wind_Speed.getObservation_date().getDayOfMonth();
        int hour = wind_Speed.getObservation_date().getHour();

        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        wind_Speed.setFsid(uuid);
        wind_Speed.setAdddate(now);
        wind_Speed.setUpdatedate(now);
        wind_Speed.setObservation_year(year);
        wind_Speed.setObservation_month(mouth);
        wind_Speed.setObservation_day(day);
        wind_Speed.setObservation_hour(hour);

        DbService.windSpeedService.save(wind_Speed);
        return QxResult.ok();
    }

    /**
     * @program:Wind_Speed_Service
     * @description:修改风速信息
     * @author:郑迁炜
     * @create:2024/2/26 16:04
     */
    public QxResult updateWind_Speed(Wind_Speed wind_Speed) throws QxEx {
        if (StringUntil.isNullOrEmpty(wind_Speed.getFsid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.windSpeedService.updateById(wind_Speed);
        return QxResult.ok();
    }

    /**
     * @program:Wind_Speed_Service
     * @description:删除风速信息
     * @author:郑迁炜
     * @create:2024/2/26 16:05
     */
    public QxResult deleteWind_Speed(String[] fsids) throws QxEx {
        if (StringUntil.isNullOrEmpty(fsids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var fsid : fsids) {
            DbService.windSpeedService.removeById(fsid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Wind_Speed_Service
     * @description:根据风速id查询风速信息
     * @author:郑迁炜
     * @create:2024/2/26 16:06
     */
    public QxResult getWind_SpeedByFsid(String fsid) throws QxEx {
        if (StringUntil.isNullOrEmpty(fsid)) {
            throw new QxEx("请选择想要查询对象");
        }
        var wind_Speed = DbService.windSpeedService.getById(fsid);
        if (StringUntil.isNullOrEmpty(wind_Speed)) {
            throw new QxEx("查询的对象不存在");
        }
        return QxResult.ok(wind_Speed);
    }
}
