package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Liquid_Precipitation_One_Hour;
import cn.meteorological_bigdata.entity.Liquid_Precipitation_Six_Hour;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

import static cn.meteorological_bigdata.utils.Statistics.getDaysInMonth;
import static cn.meteorological_bigdata.utils.Statistics.getProvinceToRegin;

@Service
public class Liquid_Precipitation_One_Hour_Service {

    /**
     * @program:Liquid_Precipitation_One_Hour_Service
     * @description:液体沉淀深度尺寸-一小时持续时间数据浏览
     * @author:郑迁炜
     * @create:2024/2/21 10:49
     */
    public QxResult getLinquipitation_One_HourList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                                   LocalDateTime observation_date_right, String observation_year,
                                                   String observation_month, String observation_day,
                                                   String observation_hour, String liquid_precipitation_one_hour_left,
                                                   String liquid_precipitation_one_hour_right, String district_station) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Liquid_Precipitation_One_Hour>(page, pageSize);
        var query = new QueryWrapper<Liquid_Precipitation_One_Hour>().lambda();

        //查询条件
        if (!StringUntil.isNullOrEmpty(observation_date_left) && !StringUntil.isNullOrEmpty(observation_date_right)) {
            query.ge(Liquid_Precipitation_One_Hour::getObservation_date, observation_date_left)
                    .le(Liquid_Precipitation_One_Hour::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_left) && StringUntil.isNullOrEmpty(observation_date_right)) {
            query.eq(Liquid_Precipitation_One_Hour::getObservation_date, observation_date_left);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_right) && !StringUntil.isNullOrEmpty(observation_date_left)) {
            query.eq(Liquid_Precipitation_One_Hour::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_year)) {
            query.eq(Liquid_Precipitation_One_Hour::getObservation_year, observation_year);
        }
        if (!StringUntil.isNullOrEmpty(observation_month)) {
            query.eq(Liquid_Precipitation_One_Hour::getObservation_month, observation_month);
        }
        if (!StringUntil.isNullOrEmpty(observation_day)) {
            query.eq(Liquid_Precipitation_One_Hour::getObservation_day, observation_day);
        }
        if (!StringUntil.isNullOrEmpty(observation_hour)) {
            query.eq(Liquid_Precipitation_One_Hour::getObservation_hour, observation_hour);
        }
        //区间查询
        if (!StringUntil.isNullOrEmpty(liquid_precipitation_one_hour_left) && StringUntil.isNullOrEmpty(liquid_precipitation_one_hour_right)) {
            query.eq(Liquid_Precipitation_One_Hour::getLiquid_precipitation_one_hour, liquid_precipitation_one_hour_left);
        }
        if (StringUntil.isNullOrEmpty(liquid_precipitation_one_hour_left) && !StringUntil.isNullOrEmpty(liquid_precipitation_one_hour_right)) {
            query.eq(Liquid_Precipitation_One_Hour::getLiquid_precipitation_one_hour, liquid_precipitation_one_hour_right);
        }
        if (!StringUntil.isNullOrEmpty(liquid_precipitation_one_hour_left)) {
            query.le(Liquid_Precipitation_One_Hour::getLiquid_precipitation_one_hour, liquid_precipitation_one_hour_left);
        }
        if (!StringUntil.isNullOrEmpty(liquid_precipitation_one_hour_right)) {
            query.ge(Liquid_Precipitation_One_Hour::getLiquid_precipitation_one_hour, liquid_precipitation_one_hour_right);
        }
        if (!StringUntil.isNullOrEmpty(district_station)) {
            query.eq(Liquid_Precipitation_One_Hour::getDistrict_station, district_station);
        }
        //根据新增时间进行降序排序
        query.orderByDesc(Liquid_Precipitation_One_Hour::getAdddate);

        DbService.liquidPrecipitationOneHourDbService.page(ipage, query);

        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:Liquid_Precipitation_One_Hour_Service
     * @description:新增液体沉淀深度尺寸-一小时持续时间信息
     * @author:郑迁炜
     * @create:2024/2/21 11:03
     */
    public QxResult saveLiquid_Precipitation_One_Hour(Liquid_Precipitation_One_Hour liquid_Precipitation_One_Hour) throws QxEx {
        if (StringUntil.isNullOrEmpty(liquid_Precipitation_One_Hour.getObservation_date())) {
            throw new QxEx("观测时间不能为空");
        }
        if (StringUntil.isNullOrEmpty(liquid_Precipitation_One_Hour.getLiquid_precipitation_one_hour())) {
            throw new QxEx("液体沉淀深度尺寸");
        }
        if (StringUntil.isNullOrEmpty(liquid_Precipitation_One_Hour.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        int year = liquid_Precipitation_One_Hour.getObservation_date().getYear();
        int mouth = liquid_Precipitation_One_Hour.getObservation_date().getMonthValue();
        int day = liquid_Precipitation_One_Hour.getObservation_date().getDayOfMonth();
        int hour = liquid_Precipitation_One_Hour.getObservation_date().getHour();

        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        liquid_Precipitation_One_Hour.setYtcdxdcconehourid(uuid);
        liquid_Precipitation_One_Hour.setAdddate(now);
        liquid_Precipitation_One_Hour.setUpdatedate(now);
        liquid_Precipitation_One_Hour.setObservation_year(year);
        liquid_Precipitation_One_Hour.setObservation_month(mouth);
        liquid_Precipitation_One_Hour.setObservation_day(day);
        liquid_Precipitation_One_Hour.setObservation_hour(hour);

        DbService.liquidPrecipitationOneHourDbService.save(liquid_Precipitation_One_Hour);
        return QxResult.ok();
    }

    /**
     * @program:Liquid_Precipitation_One_Hour_Service
     * @description:修改液体沉淀深度尺寸-一小时持续时间信息
     * @author:郑迁炜
     * @create:2024/2/21 11:12
     */
    public QxResult updateLiquid_Precipitation_One_Hour(Liquid_Precipitation_One_Hour liquid_Precipitation_One_Hour) throws QxEx {
        if (StringUntil.isNullOrEmpty(liquid_Precipitation_One_Hour.getYtcdxdcconehourid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.liquidPrecipitationOneHourDbService.updateById(liquid_Precipitation_One_Hour);
        return QxResult.ok();
    }

    /**
     * @program:Liquid_Precipitation_One_Hour_Service
     * @description:删除液体沉淀深度尺寸-一小时持续时间信息
     * @author:郑迁炜
     * @create:2024/2/21 11:16
     */
    public QxResult deleteLiquid_Precipitation_One_Hour(String[] ytcdxdcconehourids) throws QxEx {
        if (StringUntil.isNullOrEmpty(ytcdxdcconehourids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var ytcdxdcconehourid : ytcdxdcconehourids) {
            DbService.liquidPrecipitationOneHourDbService.removeById(ytcdxdcconehourid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Liquid_Precipitation_One_Hour_Service
     * @description:根据ytcdxdcconehourid查询所有信息
     * @author:郑迁炜
     * @create:2024/2/21 11:20
     */
    public QxResult getLiquid_Precipitation_One_HourByYtcdxdcconehourid(String ytcdxdcconehourid) throws QxEx {
        if (StringUntil.isNullOrEmpty(ytcdxdcconehourid)) {
            throw new QxEx("请选择想要查询对象");
        }
        var liquid_Precipitation_One_Hour = DbService.liquidPrecipitationOneHourDbService.getById(ytcdxdcconehourid);
        if (StringUntil.isEmpty(liquid_Precipitation_One_Hour)) {
            throw new QxEx("查询对象不存在");
        }
        return QxResult.ok(liquid_Precipitation_One_Hour);
    }

    /**
     * @program:Liquid_Precipitation_One_Hour_Service
     * @description:一小时降水量七大地理分区划分降水量
     * @author:郑迁炜
     * @create:2024/4/10 12:32
     */
    public QxResult getEchartsLiquid_PrecipitationrByDistrict(String date_left, String date_right) {
        var query = new QueryWrapper<Liquid_Precipitation_One_Hour>();
        if (!StringUntil.isNullOrEmpty(date_left)) {
            int year_left =Integer.parseInt(date_left.substring(0, 4));
            query.lambda().ge(Liquid_Precipitation_One_Hour::getObservation_year, year_left);
        }
        if (!StringUntil.isNullOrEmpty(date_right)) {
            int year_right =Integer.parseInt(date_right.substring(0, 4));
            query.lambda().le(Liquid_Precipitation_One_Hour::getObservation_year, year_right);
        }
        List<Liquid_Precipitation_One_Hour> data = DbService.liquidPrecipitationOneHourDbService.list(query);
        Map<String, List<Liquid_Precipitation_One_Hour>> regionData = new HashMap<>();
        if (StringUntil.isNullOrEmpty(data) || data.size() == 0) {
            throw new QxEx("暂无数据");
        }
        for (Liquid_Precipitation_One_Hour entry : data) {
            String province = DbService.observationStationService.getById(entry.getDistrict_station()).getProvince();
            String region = getProvinceToRegin(province);
            if (!regionData.containsKey(region)) {
                regionData.put(region, new ArrayList<>());
            }
            regionData.get(region).add(entry);
        }
        Map<String, Map<Integer, Double>> regionYearlyAverage = new HashMap<>();
        for (String region : regionData.keySet()) {
            Map<Integer, Double> yearlyAverage = new HashMap<>();
            for (Liquid_Precipitation_One_Hour entry : regionData.get(region)) {
                int year = entry.getObservation_year();
                double precipitation = Double.parseDouble(entry.getLiquid_precipitation_one_hour());
                if (!yearlyAverage.containsKey(year)) {
                    yearlyAverage.put(year, 0.0);
                }
                yearlyAverage.put(year, yearlyAverage.get(year) + precipitation);
            }
            for (int year : yearlyAverage.keySet()) {
                double totalPrecipitation = yearlyAverage.get(year);
                int count = getCountByYear(regionData.get(region), year);
                double averagePrecipitation = totalPrecipitation / count;
                yearlyAverage.put(year, averagePrecipitation);
            }
            regionYearlyAverage.put(region, yearlyAverage);
        }
        List<List<Object>> formattedData = new ArrayList<>();

        Set<Integer> allYears = new HashSet<>();
        for (Map<Integer, Double> yearlyData : regionYearlyAverage.values()) {
            allYears.addAll(yearlyData.keySet());
        }

        List<Object> yearRow = new ArrayList<>();
        yearRow.add("年份");
        yearRow.addAll(allYears);
        formattedData.add(yearRow);

        // 添加每个区域的数据
        for (String region : regionYearlyAverage.keySet()) {
            List<Object> result = new ArrayList<>();
            result.add(region);
            Map<Integer, Double> yearlyData = regionYearlyAverage.get(region);
            for (int year : allYears) {
                result.add(yearlyData.containsKey(year) ? yearlyData.get(year) : null);
            }
            formattedData.add(result);
        }

        return QxResult.ok(formattedData);
    }

    /**
     * @program:Liquid_Precipitation_One_Hour_Service
     * @description:该年份全国每月降水量均值（一小时与六小时对比）
     * @author:郑迁炜
     * @create:2024/4/10 14:40
     */
    public QxResult getEchartsLiquid_PrecipitationrByYear(String year) {
        var query_one = new QueryWrapper<Liquid_Precipitation_One_Hour>();
        var query_six = new QueryWrapper<Liquid_Precipitation_Six_Hour>();
        int year_eq = 2023;
        if (!StringUntil.isNullOrEmpty(year)) {
            year_eq =Integer.parseInt(year.substring(0, 4));
            query_one.lambda().eq(Liquid_Precipitation_One_Hour::getObservation_year, year);
            query_six.lambda().eq(Liquid_Precipitation_Six_Hour::getObservation_year, year);
        }else {
            query_one.lambda().eq(Liquid_Precipitation_One_Hour::getObservation_year, year_eq);
            query_six.lambda().eq(Liquid_Precipitation_Six_Hour::getObservation_year, year_eq);
        }
        List<Liquid_Precipitation_One_Hour> data_one = DbService.liquidPrecipitationOneHourDbService.list(query_one);
        List<Liquid_Precipitation_Six_Hour> data_six = DbService.liquidPrecipitationSixHourDbService.list(query_six);
        if (StringUntil.isNullOrEmpty(data_one) || data_one.size() == 0) {
            throw new QxEx("一小时降水量暂无数据");
        }
        if (StringUntil.isNullOrEmpty(data_six) || data_six.size() == 0) {
            throw new QxEx("六小时降水量暂无数据");
        }
        //一小时
        Map<Integer, Double> monthlyPrecipitationSum_one = new HashMap<>();
        for (Liquid_Precipitation_One_Hour dataPoint : data_one) {
            int month = dataPoint.getObservation_month();
            monthlyPrecipitationSum_one.put(month, Double.valueOf(monthlyPrecipitationSum_one.getOrDefault(month, 0.0) + Double.valueOf(dataPoint.getLiquid_precipitation_one_hour())));
        }
        Map<Integer, Double> monthlyPrecipitationAverage_one = new HashMap<>();
        for (Map.Entry<Integer, Double> entry : monthlyPrecipitationSum_one.entrySet()) {
            int month = entry.getKey();
            Double sum = entry.getValue();
            var query_one_day = new QueryWrapper<Liquid_Precipitation_One_Hour>();
            query_one_day.lambda().eq(Liquid_Precipitation_One_Hour::getObservation_year, year_eq)
                    .eq(Liquid_Precipitation_One_Hour::getObservation_month, month);
            long day = DbService.liquidPrecipitationOneHourDbService.count(query_one_day);
            double average = sum / day; // 计算均值
            monthlyPrecipitationAverage_one.put(month, average);
        }
        //六小时
        Map<Integer, Double> monthlyPrecipitationSum_six = new HashMap<>();
        for (Liquid_Precipitation_Six_Hour dataPoint : data_six) {
            int month = dataPoint.getObservation_month();
            monthlyPrecipitationSum_six.put(month, Double.valueOf(monthlyPrecipitationSum_six.getOrDefault(month, 0.0) + Double.valueOf(dataPoint.getLiquid_precipitation_six_hour())));
        }

        Map<Integer, Double> monthlyPrecipitationAverage_six = new HashMap<>();
        for (Map.Entry<Integer, Double> entry : monthlyPrecipitationSum_six.entrySet()) {
            int month = entry.getKey();
            Double sum = entry.getValue();
            var query_six_day = new QueryWrapper<Liquid_Precipitation_Six_Hour>();
            query_six_day.lambda().eq(Liquid_Precipitation_Six_Hour::getObservation_year, year_eq)
                    .eq(Liquid_Precipitation_Six_Hour::getObservation_month, month);
            query_six_day.lambda().eq(Liquid_Precipitation_Six_Hour::getObservation_month, month);
            long day = DbService.liquidPrecipitationSixHourDbService.count(query_six_day);
            double average = sum / day; // 计算均值
            monthlyPrecipitationAverage_six.put(month, average);
        }
        List<Object> result = new ArrayList<>();
        result.add(monthlyPrecipitationAverage_one);
        result.add(monthlyPrecipitationAverage_six);

        return QxResult.ok(result);
    }







    // 假设获取某年份数据条数的方法
    private static int getCountByYear(List<Liquid_Precipitation_One_Hour> data, int year) {
        int count = 0;
        for (Liquid_Precipitation_One_Hour entry : data) {
            if (entry.getObservation_year() == year) {
                count++;
            }
        }
        return count;
    }

    private static List<Integer> getAllYears(Map<String, Map<Integer, Double>> regionYearlyAverage) {
        List<Integer> allYears = new ArrayList<>();
        for (Map<Integer, Double> yearlyData : regionYearlyAverage.values()) {
            allYears.addAll(yearlyData.keySet());
        }
        return allYears;
    }

}
