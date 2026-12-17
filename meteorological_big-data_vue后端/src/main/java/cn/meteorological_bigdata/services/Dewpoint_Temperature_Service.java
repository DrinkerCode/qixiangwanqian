package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Dewpoint_Temperature;
import cn.meteorological_bigdata.entity.Observation_Station;
import cn.meteorological_bigdata.enums.Quarter;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.services.untilInterface.DateExtractor;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.GenericDateExtractor;
import cn.meteorological_bigdata.utils.Statistics;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sun.tools.javac.Main;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static cn.meteorological_bigdata.utils.Statistics.*;

@Service
public class Dewpoint_Temperature_Service {

    /**
     * @program:Dewpoint_Temperature_Service
     * @description:露点温度数据预览
     * @author:郑迁炜
     * @create:2024/2/20 23:51
     */
    public QxResult getDewpoint_TemperatureList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                                LocalDateTime observation_date_right, String observation_year,
                                                String observation_month, String observation_day,
                                                String observation_hour, String dewpoint_temperature_left,
                                                String dewpoint_temperature_right, String district_station) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Dewpoint_Temperature>(page, pageSize);
        var query = new QueryWrapper<Dewpoint_Temperature>().lambda();

        //查询条件
        if (!StringUntil.isNullOrEmpty(observation_date_left) && !StringUntil.isNullOrEmpty(observation_date_right)) {
            query.ge(Dewpoint_Temperature::getObservation_date, observation_date_left)
                    .le(Dewpoint_Temperature::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_left) && StringUntil.isNullOrEmpty(observation_date_right)) {
            query.eq(Dewpoint_Temperature::getObservation_date, observation_date_left);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_right) && !StringUntil.isNullOrEmpty(observation_date_left)) {
            query.eq(Dewpoint_Temperature::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_year)) {
            query.eq(Dewpoint_Temperature::getObservation_year, observation_year);
        }
        if (!StringUntil.isNullOrEmpty(observation_month)) {
            query.eq(Dewpoint_Temperature::getObservation_month, observation_month);
        }
        if (!StringUntil.isNullOrEmpty(observation_day)) {
            query.eq(Dewpoint_Temperature::getObservation_day, observation_day);
        }
        if (!StringUntil.isNullOrEmpty(observation_hour)) {
            query.eq(Dewpoint_Temperature::getObservation_hour, observation_hour);
        }
        //区间查询
        if (!StringUntil.isNullOrEmpty(dewpoint_temperature_left) && !StringUntil.isNullOrEmpty(dewpoint_temperature_right)) {
            query.ge(Dewpoint_Temperature::getDewpoint_temperature, dewpoint_temperature_left)
                    .le(Dewpoint_Temperature::getDewpoint_temperature, dewpoint_temperature_right);
        }
        if (!StringUntil.isNullOrEmpty(dewpoint_temperature_left) && StringUntil.isNullOrEmpty(dewpoint_temperature_right)) {
            query.eq(Dewpoint_Temperature::getDewpoint_temperature, dewpoint_temperature_left);
        }
        if (!StringUntil.isNullOrEmpty(dewpoint_temperature_right) && StringUntil.isNullOrEmpty(dewpoint_temperature_left)) {
            query.eq(Dewpoint_Temperature::getDewpoint_temperature, dewpoint_temperature_right);
        }
        if (!StringUntil.isNullOrEmpty(district_station)) {
            query.eq(Dewpoint_Temperature::getDistrict_station, district_station);
        }
        //根据新增时间进行降序排序
        query.orderByDesc(Dewpoint_Temperature::getAdddate);

        DbService.dewpointTemperatureService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:Dewpoint_Temperature_Service
     * @description:新增露点温度信息
     * @author:郑迁炜
     * @create:2024/2/21 9:46
     */
    public QxResult saveDewpoint_Temperature(Dewpoint_Temperature dewpointTemperature) throws QxEx {
        if (StringUntil.isNullOrEmpty(dewpointTemperature.getObservation_date())) {
            throw new QxEx("观测时间不能为空");
        }
        if (StringUntil.isNullOrEmpty(dewpointTemperature.getDewpoint_temperature())) {
            throw new QxEx("露点温度不能为空");
        }
        if (StringUntil.isNullOrEmpty(dewpointTemperature.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        int year = dewpointTemperature.getObservation_date().getYear();
        int mouth = dewpointTemperature.getObservation_date().getMonthValue();
        int day = dewpointTemperature.getObservation_date().getDayOfMonth();
        int hour = dewpointTemperature.getObservation_date().getHour();

        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        dewpointTemperature.setLdwdid(uuid);
        dewpointTemperature.setAdddate(now);
        dewpointTemperature.setUpdatedate(now);
        dewpointTemperature.setObservation_year(year);
        dewpointTemperature.setObservation_month(mouth);
        dewpointTemperature.setObservation_day(day);
        dewpointTemperature.setObservation_hour(hour);

        DbService.dewpointTemperatureService.save(dewpointTemperature);
        return QxResult.ok();
    }

    /**
     * @program:Dewpoint_Temperature_Service
     * @description:修改露点温度信息
     * @author:郑迁炜
     * @create:2024/2/21 10:15
     */
    public QxResult updateDewpoint_Temperature(Dewpoint_Temperature dewpointTemperature) throws QxEx {
        if (StringUntil.isNullOrEmpty(dewpointTemperature.getLdwdid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.dewpointTemperatureService.updateById(dewpointTemperature);
        return QxResult.ok();
    }

    /**
     * @program:Dewpoint_Temperature_Service
     * @description:删除露点温度信息
     * @author:郑迁炜
     * @create:2024/2/21 10:15
     */
    public QxResult deleteDewpoint_Temperature(String[] ldwdids) throws QxEx {
        if (StringUntil.isNullOrEmpty(ldwdids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var ldwdid : ldwdids) {
            DbService.dewpointTemperatureService.removeById(ldwdid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Dewpoint_Temperature_Service
     * @description:根据ldwdid查询所有信息
     * @author:郑迁炜
     * @create:2024/2/21 9:35
     */
    public QxResult getDewpoint_TemperatureByLdwdid(String ldwdid) throws QxEx {
        if (StringUntil.isNullOrEmpty(ldwdid)) {
            throw new QxEx("请选择想要查询对象");
        }
        var dewpointTemperature = DbService.dewpointTemperatureService.getById(ldwdid);
        if (StringUntil.isNullOrEmpty(dewpointTemperature)) {
            throw new QxEx("查询的对象不存在");
        }
        return QxResult.ok(dewpointTemperature);
    }

    /**
     * @program:Dewpoint_Temperature_Service
     * @description:历年季度平均值
     * @author:郑迁炜
     * @create:2024/4/9 10:55
     */
    public QxResult getEcharsQuarterlyAverageOverTheYear(String date_left, String date_right) {
        var queryWrapper = new QueryWrapper<Dewpoint_Temperature>();

        //查询
        if (!StringUntil.isNullOrEmpty(date_left)) {
            int year_left = Integer.parseInt(date_left.substring(0, 4));
            queryWrapper.lambda().ge(Dewpoint_Temperature::getObservation_year, year_left);
        }
        if (!StringUntil.isNullOrEmpty(date_right)) {
            int year_right = Integer.parseInt(date_right.substring(0, 4));
            queryWrapper.lambda().le(Dewpoint_Temperature::getObservation_year, year_right);
        }
        if (StringUntil.isNullOrEmpty(date_right) && StringUntil.isNullOrEmpty(date_left)) {
            queryWrapper.lambda().ge(Dewpoint_Temperature::getObservation_year, 2020)
                    .le(Dewpoint_Temperature::getObservation_year, 2023);
        }

        List<Dewpoint_Temperature> results = DbService.dewpointTemperatureService.list(queryWrapper);
        if (StringUntil.isNullOrEmpty(results) || results.size() == 0) {
            throw new QxEx("暂无数据");
        }
        if (StringUntil.isNullOrEmpty(results)) {
            throw new QxEx("暂无数据");
        }
        //根据年份季度分类
        Map<Integer, Map<Quarter, Double>> groupedByYearAndQuarter = results.stream()
                .collect(Collectors.groupingBy(
                        Dewpoint_Temperature::getObservation_year,
                        Collectors.groupingBy(
                                g -> getQuarter(g.getObservation_month()),
                                Collectors.collectingAndThen(
                                        Collectors.averagingDouble(
                                                dewpoint -> Double.parseDouble(dewpoint.getDewpoint_temperature())
                                        ),
                                        average -> round(average, 2)
                                )
                        )
                ));


        return QxResult.ok(groupedByYearAndQuarter);
    }

    /**
     * @program:Dewpoint_Temperature_Service
     * @description:根据省份的年平均露点温度
     * @author:郑迁炜
     * @create:2024/4/9 16:54
     */
    public QxResult getEcharsAverageDewpointTemperatureByProvinceAndYear(String year) {
        var queryWrapper = new QueryWrapper<Dewpoint_Temperature>();
        var queryObservation_Station = new QueryWrapper<Observation_Station>().lambda();
        int year_abs;
        if (!StringUntil.isNullOrEmpty(year)) {
            year_abs = Integer.parseInt(year.substring(0, 4));
            queryWrapper.lambda().eq(Dewpoint_Temperature::getObservation_year, year);
        } else {
            year_abs = 2023;
        }
        List<Dewpoint_Temperature> results = DbService.dewpointTemperatureService.list(queryWrapper);
        List<Observation_Station> observation_Stations = DbService.observationStationService.list(queryObservation_Station);
        //根据区站号先进行归类
        var averageDewpointByYearOfStation = results.stream()
                .filter(entry -> entry.getObservation_year() == year_abs)
                .collect(Collectors.groupingBy(
                        Dewpoint_Temperature::getDistrict_station,
                        Collectors.averagingDouble(
                                entry -> round(Double.parseDouble(entry.getDewpoint_temperature()),2)
                        )
                ));

        Map<String, Double> averageDewpointsByProvince = averageDewpointByYearOfStation.entrySet().stream()
                .collect(Collectors.groupingBy(
                        entry -> getProvinceForStation(entry.getKey(), observation_Stations), // 根据区站号获取省份
                        Collectors.collectingAndThen(
                                Collectors.averagingDouble(Map.Entry::getValue), // 计算每个省份的平均露点温度
                                average -> round(average, 2) // 将平均值保留两位小数
                        )

                        // 计算每个省份的平均露点温度
                ));
        return QxResult.ok(averageDewpointsByProvince);

    }

    public static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        DecimalFormat df = new DecimalFormat("#.##");
        df.setMaximumFractionDigits(places);
        return Double.valueOf(df.format(value));
    }


    /**
     * @program:Dewpoint_Temperature_Service
     * @description:两年月均露点对比
     * @author:郑迁炜
     * @create:2024/4/10 9:07
     */
    public QxResult getEcharsAverageMouthlyDewPointTemperature(String year_one, String year_two) {
        var queryone = new QueryWrapper<Dewpoint_Temperature>();
        var querytwo = new QueryWrapper<Dewpoint_Temperature>();
        if (!StringUntil.isNullOrEmpty(year_one)) {
            queryone.lambda().eq(Dewpoint_Temperature::getObservation_year, year_one);
        } else {
            queryone.lambda().eq(Dewpoint_Temperature::getObservation_year, 2022);
        }
        if (!StringUntil.isNullOrEmpty(year_two)) {
            querytwo.lambda().eq(Dewpoint_Temperature::getObservation_year, year_two);
        } else {
            querytwo.lambda().eq(Dewpoint_Temperature::getObservation_year, 2023);
        }

        List<Dewpoint_Temperature> results_one = DbService.dewpointTemperatureService.list(queryone);
        List<Dewpoint_Temperature> results_two = DbService.dewpointTemperatureService.list(querytwo);
        var calculateMouthlyAverage_one = results_one.stream()
                .collect(Collectors.groupingBy(
                        dewpoint -> dewpoint.getObservation_month(),
                        Collectors.averagingDouble(
                                entry -> round(Double.parseDouble(entry.getDewpoint_temperature()), 2)
                        )
                ));

        var calculateMouthlyAverage_two = results_two.stream()
                .collect(Collectors.groupingBy(
                        dewpoint -> dewpoint.getObservation_month(),
                        Collectors.averagingDouble(
                                entry -> Double.parseDouble(entry.getDewpoint_temperature())
                                )
                        ));
        DecimalFormat df = new DecimalFormat("#.##");
        calculateMouthlyAverage_one.replaceAll((k, v) -> Double.parseDouble(df.format(v)));
        calculateMouthlyAverage_two.replaceAll((k, v) -> Double.parseDouble(df.format(v)));
        QxResult result = new QxResult<>();
        result.result = calculateMouthlyAverage_one;
        result.result1 = calculateMouthlyAverage_two;

        return result;
    }


    private String getProvinceForStation(String stationId, List<Observation_Station> observationStations) {
        return observationStations.stream()
                .filter(station -> station.getDistrict_station().equals(stationId))
                .map(Observation_Station::getProvince)
                .findFirst()
                .orElse("Unknown"); // 如果找不到省份，则默认为"Unknown"
    }


    public static long getCountForQuarter(List<Dewpoint_Temperature> data, int year, Quarter quarter) {
        return data.stream()
                .filter(d -> d.getObservation_year() == year && getQuarter(d.getObservation_month()) == quarter)
                .count();
    }

}
