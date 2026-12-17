package cn.meteorological_bigdata.utils;

import cn.meteorological_bigdata.enums.Quarter;
import cn.meteorological_bigdata.services.untilInterface.DateExtractor;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;

/**
 * @program:Statistics
 * @description:统计分类方法
 * @author:郑迁炜
 * @create:2024/4/9 17:10
 */
public class Statistics<T> {
//    /**
//     * @program:Statistics
//     * @description:根据年份季度分类提取数据
//     * @author:郑迁炜
//     * @create:2024/4/9 17:10
//     */
//    public static <T> Map<Integer, Map<Integer, List<T>>> classifyDataByYearAndQuarter(List<T> results, DateExtractor<T, LocalDateTime> extractor) {
//        Map<Integer, Map<Integer, List<T>>> yearlyQuarterlyData = new HashMap<>();
//
//        for (T result : results) {
//            LocalDateTime date = extractor.extractDate(result);
//            int year = extractYear(date);
//            int quarter = extractQuarter(date);
//
//            yearlyQuarterlyData.computeIfAbsent(year, k -> new HashMap<>())
//                    .computeIfAbsent(quarter, k -> new ArrayList<>())
//                    .add(result);
//        }
//
//        return yearlyQuarterlyData;
//    }

//    private static <T> int extractYear(T date) {
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime((Date) date);
//        return calendar.get(Calendar.YEAR);
//    }

    public static Quarter getQuarter(int month) {
        switch (month) {
            case 1:
            case 2:
            case 3:
                return Quarter.春;
            case 4:
            case 5:
            case 6:
                return Quarter.夏;
            case 7:
            case 8:
            case 9:
                return Quarter.秋;
            case 10:
            case 11:
            case 12:
                return Quarter.冬;
            default:
                throw new IllegalArgumentException("Invalid month: " + month);
        }
    }

    public static int getNumMonthsInQuarter(Quarter quarter) {
        switch (quarter) {
            case 春:
            case 夏:
            case 秋:
            case 冬:
                return 3;
            default:
                return 0;
        }
    }
    private static <T> int extractQuarter(T date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime((Date) date);
        int month = calendar.get(Calendar.MONTH);
        return (month / 3) + 1;
    }


    /**
     * @program:Statistics
     * @description:根据某一字段（省份）归类数据
     * @author:郑迁炜
     * @create:2024/4/9 17:10
     */
    public static <T> Map<String, List<T>> classifyDataByProvince(List<T> results, Function<T, String> getFieldFunction) {
        Map<String, List<T>> provinceToObjectsMap = new HashMap<>();
        for (T object : results) {
            String fieldValue = getFieldFunction.apply(object);
            if (fieldValue != null) {
                List<T> objects = provinceToObjectsMap.getOrDefault(fieldValue, new ArrayList<>());
                objects.add(object);
                provinceToObjectsMap.put(fieldValue, objects);
            }
        }
        return provinceToObjectsMap;
    }

    /**
     * @program:Statistics
     * @description:根据省份划分七大区域
     * @author:郑迁炜
     * @create:2024/4/10 12:49
     */
    public static String getProvinceToRegin(String province) {
        switch (province) {
            case "黑龙江":
            case "吉林":
            case "辽宁":
                return "东北地区";
            case "北京":
            case "天津":
            case "河北":
            case "山西":
            case "内蒙古":
                return "华北地区";
            case "山东":
            case "江苏":
            case "上海":
            case "浙江":
            case "安徽":
            case "江西":
            case "福建":
            case "台湾":
                return "华东地区";
            case "河南":
            case "湖北":
            case "湖南":
                return "华中";
            case "广东":
            case "广西":
            case "海南":
            case "香港":
            case "澳门":
                return "华南地区";
            case "重庆":
            case "四川":
            case "云南":
            case "贵州":
            case "西藏":
                return "西南地区";
            case "陕西":
            case "甘肃":
            case "青海":
            case "宁夏":
            case "新疆":
                return "西北地区";
            default:
                throw new IllegalArgumentException("Invalid province: " + province);
       }
    }


    // 根据月份获取天数的方法
    public static int getDaysInMonth(int month) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return 28; // 简化为每个二月都是28天
            default:
                return 0; // 非法月份，返回0
        }
    }


}
