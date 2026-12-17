package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Dewpoint_Temperature;
import cn.meteorological_bigdata.entity.Wind_Direction;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Wind_Direction_Service {
    /**
     * @program:Wind_Direction_Service
     * @description:浏览风向信息
     * @author:郑迁炜
     * @create:2024/2/26 15:44
     */
    public QxResult getWind_DirectionList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                          LocalDateTime observation_date_right, String observation_year,
                                          String observation_month, String observation_day,
                                          String observation_hour, String wind_direction_left,
                                          String wind_direction_right, String district_station) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Wind_Direction>(page, pageSize);
        var query = new QueryWrapper<Wind_Direction>().lambda();

        //查询条件
        if (!StringUntil.isNullOrEmpty(observation_date_left) && !StringUntil.isNullOrEmpty(observation_date_right)) {
            query.ge(Wind_Direction::getObservation_date, observation_date_left)
                    .le(Wind_Direction::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_left) && StringUntil.isNullOrEmpty(observation_date_right)) {
            query.eq(Wind_Direction::getObservation_date, observation_date_left);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_right) && !StringUntil.isNullOrEmpty(observation_date_left)) {
            query.eq(Wind_Direction::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_year)) {
            query.eq(Wind_Direction::getObservation_year, observation_year);
        }
        if (!StringUntil.isNullOrEmpty(observation_month)) {
            query.eq(Wind_Direction::getObservation_month, observation_month);
        }
        if (!StringUntil.isNullOrEmpty(observation_day)) {
            query.eq(Wind_Direction::getObservation_day, observation_day);
        }
        if (!StringUntil.isNullOrEmpty(observation_hour)) {
            query.eq(Wind_Direction::getObservation_hour, observation_hour);
        }
        //区间查询
        if (!StringUntil.isNullOrEmpty(wind_direction_left) && !StringUntil.isNullOrEmpty(wind_direction_right)) {
            query.ge(Wind_Direction::getWind_direction, wind_direction_left)
                    .le(Wind_Direction::getWind_direction, wind_direction_right);
        }
        if (!StringUntil.isNullOrEmpty(wind_direction_left) && StringUntil.isNullOrEmpty(wind_direction_right)) {
            query.eq(Wind_Direction::getWind_direction, wind_direction_left);
        }
        if (!StringUntil.isNullOrEmpty(wind_direction_right) && StringUntil.isNullOrEmpty(wind_direction_left)) {
            query.eq(Wind_Direction::getWind_direction, wind_direction_right);
        }
        if (!StringUntil.isNullOrEmpty(district_station)) {
            query.eq(Wind_Direction::getDistrict_station, district_station);
        }
        //根据新增时间进行降序排序
        query.orderByDesc(Wind_Direction::getAdddate);

        DbService.windDirectionService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:Wind_Direction_Service
     * @description:新增风向信息
     * @author:郑迁炜
     * @create:2024/2/26 15:47
     */
    public QxResult saveWind_Direction(Wind_Direction wind_Direction) throws QxEx {
        if (StringUntil.isNullOrEmpty(wind_Direction.getObservation_date())) {
            throw new QxEx("观测时间不能为空");
        }
        if (StringUntil.isNullOrEmpty(wind_Direction.getWind_direction())) {
            throw new QxEx("风向信息不能为空");
        }
        if (StringUntil.isNullOrEmpty(wind_Direction.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        int year = wind_Direction.getObservation_date().getYear();
        int mouth = wind_Direction.getObservation_date().getMonthValue();
        int day = wind_Direction.getObservation_date().getDayOfMonth();
        int hour = wind_Direction.getObservation_date().getHour();

        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        wind_Direction.setFxid(uuid);
        wind_Direction.setAdddate(now);
        wind_Direction.setUpdatedate(now);
        wind_Direction.setObservation_year(year);
        wind_Direction.setObservation_month(mouth);
        wind_Direction.setObservation_day(day);
        wind_Direction.setObservation_hour(hour);

        DbService.windDirectionService.save(wind_Direction);
        return QxResult.ok();
    }

    /**
     * @program:Wind_Direction_Service
     * @description:修改风向信息
     * @author:郑迁炜
     * @create:2024/2/26 15:49
     */
    public QxResult updateWind_Direction(Wind_Direction wind_Direction) throws QxEx {
        if (StringUntil.isNullOrEmpty(wind_Direction.getFxid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.windDirectionService.updateById(wind_Direction);
        return QxResult.ok();
    }

    /**
     * @program:Wind_Direction_Service
     * @description:删除风向信息
     * @author:郑迁炜
     * @create:2024/2/26 15:49
     */
    public QxResult deleteWind_Direction(String[] ldwdids) throws QxEx {
        if (StringUntil.isNullOrEmpty(ldwdids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var ldwdid : ldwdids) {
            DbService.windDirectionService.removeById(ldwdid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Wind_Direction_Service
     * @description:根据风向id查询风向信息
     * @author:郑迁炜
     * @create:2024/2/26 15:50
     */
    public QxResult getWind_DirectionByFxid(String ldwdid) throws QxEx {
        if (StringUntil.isNullOrEmpty(ldwdid)) {
            throw new QxEx("请选择想要查询对象");
        }
        var wind_Direction = DbService.windDirectionService.getById(ldwdid);
        if (StringUntil.isNullOrEmpty(wind_Direction)) {
            throw new QxEx("查询对象不存在");
        }
        return QxResult.ok(wind_Direction);
    }
}
