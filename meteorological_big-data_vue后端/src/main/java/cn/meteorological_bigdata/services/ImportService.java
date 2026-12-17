package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.*;
import cn.meteorological_bigdata.entity.untilEntity.FileProgress;
import cn.meteorological_bigdata.entity.untilEntity.Import_Excel;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.services.untilInterface.ImportServerIn;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.ImportUtils;
import cn.meteorological_bigdata.utils.WebService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
//import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.print.DocFlavor;
import java.io.File;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ImportService implements ImportServerIn {

//    @Autowired
//    private SimpMessagingTemplate messagingTemplate;
//
//    @Value("${config.folder-path}")
//    private String templateFolderConfig;

    /**
     * @program:ImportService
     * @description:导入数据_获取全文件方式
     * @author:郑迁炜
     * @create:2024/3/3 12:54
     */
    public QxResult importExcel_allFile(Integer page, Integer pageSize, MultipartFile[] fileList, String isExport) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        if (StringUntil.isNullOrEmpty(fileList)) {
            throw new QxEx("请选择并添加想要解析的文件数据");
        }
        List<Map<Object, Object>> fileDataList = new ArrayList<>();
        List<String> fileNameList = new ArrayList<>();
        String fileName = null;
        for (var file : fileList) {
            if (StringUntil.isNullOrEmpty(file)) {
                throw new QxEx("当前解析的文件异常" + file.toString());
            }
            fileName = file.getOriginalFilename().toString();
            fileNameList.add(fileName);
            var fileData = ImportUtils.readExcel_allFile(file);
            fileDataList.add(fileData);
//            //解析过程进度
//            filesProcessed++;
//            double percentage = (double) filesProcessed / totalFiles * 100;
//            FileProgress fileProgress = new FileProgress(file.getName(), percentage);
//            messagingTemplate.convertAndSend("/topic/upImportExcel_allFile",  fileProgress);
        }
        if (StringUntil.isNullOrEmpty(fileDataList) || fileDataList.size() == 0) {
            throw new QxEx("解析文件数据失败");
        }
        List<Import_Excel> fileImport = new ArrayList<>();
        for (var fileData : fileDataList) {
            for (int i = 0; i < fileNameList.size(); i++) {
                fileImport.addAll((Collection<? extends Import_Excel>) fileData.get(fileNameList.get(i)));
            }
        }
        if (!StringUntil.isNullOrEmpty(isExport) && isExport.equals("1")) {
            WebService.importService.dataClassification(fileDataList,fileName);
        }
        //数据分页加载
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        List<Import_Excel> pageData = fileImport.stream()
                .skip((page - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
        PageImpl<Import_Excel> pageInfo = new PageImpl<>(pageData, pageable, fileDataList.size());
        QxResult result = QxResult.ok(fileDataList.size(), pageInfo);
        result.result2 = fileName;
        return result;
    }

    /**
     * @program:ImportService
     * @description:导入数据_绝对路径方式
     * @author:郑迁炜
     * @create:2024/3/12 15:27
     */
    public QxResult importExcel_filePath(Integer page, Integer pageSize, List<String> filePathList) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        List<Object> fileDataList = new ArrayList<>();
        int totalFiles = filePathList.size();
        int filesProcessed = 0;
        if (filePathList.size() == 0 || StringUntil.isNullOrEmpty(filePathList)) {
            throw new QxEx("请选择并添加想要解析的文件数据");
        }
        for (var filePath : filePathList) {
            if (StringUntil.isNullOrEmpty(filePath)) {
                throw new QxEx("当前解析的文件异常" + filePath.toString());
            }
            var fileData = ImportUtils.readExcel_filePath(filePath);
            fileDataList.add(fileData);

//            //解析过程进度
//            filesProcessed++;
//            double percentage = (double) filesProcessed / totalFiles * 100;
//            String originalFileName = new File(filePath).getName();
//            FileProgress fileProgress = new FileProgress(originalFileName, percentage);
//            messagingTemplate.convertAndSend("/topic/upImportExcel_filePath",  fileProgress);
        }
        if (StringUntil.isNullOrEmpty(fileDataList) || fileDataList.size() == 0) {
            throw new QxEx("解析文件数据失败");
        }

        List<Object> pageDetailMapList = new ArrayList<>();
        for (int i = 0; i < pageSize; i++) {
            if (page == 1) {
                pageDetailMapList.add(fileDataList.get(i));
            }
            if (page > 1) {
                if (i == totalFiles - (page - 1) * pageSize){
                    break;
                }
                pageDetailMapList.add(fileDataList.get(i + (pageSize * (page - 1))));
            }
        }
        return QxResult.ok(totalFiles, pageDetailMapList);
    }


    /**
     * @program:ImportService
     * @description:根据数据进行数据分类
     * @author:郑迁炜
     * @create:2024/3/3 13:16
     */
    public QxResult dataClassification(List<Map<Object, Object>> fileDataList, String fileName) throws QxEx {
        if (fileDataList.size() == 0 || StringUntil.isNullOrEmpty(fileDataList)) {
            throw new QxEx("文件数据异常");
        }
        for (var fileData : fileDataList) {
            if (StringUntil.isNullOrEmpty(fileData)) {
                throw new QxEx("文件数据异常");
            }
            if (!(fileData instanceof Map)) {
                throw new QxEx("文件数据格式异常，目前仅支持MAP类型");
            }
            //检验标题头是否匹配
            List<Object> headLine = new ArrayList<>();
            headLine.add(fileDataList.get(0).get("HeadLine"));


            if (ImportUtils.getHeadLineStation(headLine)) {
                headLine.clear();
                headLine.add("省份");
                headLine.add("区站号");
                headLine.add("站名");
                headLine.add("纬度（度分）");
                headLine.add("经度（度分）");
                headLine.add("气压传感器拔海高度（米）");
                headLine.add("观测场拔海高度（米）");
                var data = fileData.get(fileName);
                for (int i = 0; i < ((ArrayList) data).size(); i++) {
                    Observation_Station importExcel= (Observation_Station) ((ArrayList<?>) data).get(i);
                    if (StringUntil.isNullOrEmpty(importExcel)) {
                        throw new QxEx("数据异常");
                    }
                    QueryWrapper<Observation_Station> queryWrapper = new QueryWrapper<>();
                    queryWrapper.lambda().eq(Observation_Station::getDistrict_station, importExcel.getDistrict_station());
                    if (DbService.observationStationService.exists(queryWrapper)) {
                        continue;
                    }
                    Observation_Station observationStation = new Observation_Station();
                    observationStation.setProvince(importExcel.getProvince());
                    observationStation.setDistrict_station(importExcel.getDistrict_station());
                    observationStation.setStation_name(importExcel.getStation_name());
                    observationStation.setLat(importExcel.getLat());
                    observationStation.setLon(importExcel.getLon());
                    observationStation.setPressure_sensor_sea_level(importExcel.getPressure_sensor_sea_level());
                    observationStation.setObservation_site_elevation(importExcel.getObservation_site_elevation());

                    DbService.observationStationService.save(observationStation);
                }



            }


            if (ImportUtils.getHeadLine(headLine)) {
                headLine.clear();
                headLine.add("日期");
                headLine.add("年份");
                headLine.add("月份");
                headLine.add("日期");
                headLine.add("小时");
                headLine.add("空间温度");
                headLine.add("露点温度");
                headLine.add("海平面压力");
                headLine.add("风向");
                headLine.add("风速");
                headLine.add("云量");
                headLine.add("一小时雨量");
                headLine.add("六小时雨量");
                var data = fileData.get(fileName);
                String station = fileName.substring(0, 5);;
                for (int i = 0; i < ((ArrayList) data).size(); i++) {
                    Import_Excel importExcel= (Import_Excel) ((ArrayList<?>) data).get(i);
                    if (StringUntil.isNullOrEmpty(importExcel)) {
                        throw new QxEx("数据异常");
                    }
                    LocalDateTime observation_date = importExcel.getObservation_date();
                    int observation_year = importExcel.getObservation_year();
                    int observation_month = importExcel.getObservation_month();
                    int observation_day = importExcel.getObservation_day();
                    int observation_hour = importExcel.getObservation_hour();
                    String spatial_temperature = importExcel.getSpatial_temperature();
                    String dewpoint_temperature = importExcel.getDewpoint_temperature();
                    String sea_level_pressure = importExcel.getSea_level_pressure();
                    String wind_direction = importExcel.getWind_direction();
                    String wind_speed = importExcel.getWind_speed();
                    String skyConditionCode = importExcel.getSky_condition_code().split("\\.")[0];
                    String liquid_precipitation_one_hour = importExcel.getLiquid_precipitation_one_hour();
                    String liquid_precipitation_six_hour = importExcel.getLiquid_precipitation_six_hour();

                    var queryWrapper = new QueryWrapper<Observation_Station>().lambda().eq(Observation_Station::getDistrict_station, station);

                    if (!DbService.observationStationService.exists(queryWrapper)) {
                        throw new QxEx("当前站点暂未入库，不可导入信息进行关联！");
                    }

                    //各个数据入库
                    if (StringUntil.isNullOrEmpty(observation_date)) {
                        throw new QxEx("数据异常-观测时间异常");
                    }
                    if (StringUntil.isNullOrEmpty(station)) {
                        throw new QxEx("数据异常-站点异常");
                    }
                    LocalDateTime now = LocalDateTime.now();
                    Spatial_Temperature spatialTemperature = new Spatial_Temperature();
                    spatialTemperature.setKjwdid(StringUntil.getUUID());
                    spatialTemperature.setAdddate(now);
                    spatialTemperature.setUpdatedate(now);
                    spatialTemperature.setObservation_date(observation_date);
                    spatialTemperature.setObservation_year(observation_year);
                    spatialTemperature.setObservation_month(observation_month);
                    spatialTemperature.setObservation_day(observation_day);
                    spatialTemperature.setObservation_hour(observation_hour);
                    spatialTemperature.setDistrict_station(station);
                    spatialTemperature.setSpatial_temperature(spatial_temperature);
                    DbService.spatialTemperatureService.save(spatialTemperature);

                    Dewpoint_Temperature dewpointTemperature = new Dewpoint_Temperature();
                    dewpointTemperature.setLdwdid(StringUntil.getUUID());
                    dewpointTemperature.setAdddate(now);
                    dewpointTemperature.setUpdatedate(now);
                    dewpointTemperature.setObservation_date(observation_date);
                    dewpointTemperature.setObservation_year(observation_year);
                    dewpointTemperature.setObservation_month(observation_month);
                    dewpointTemperature.setObservation_day(observation_day);
                    dewpointTemperature.setObservation_hour(observation_hour);
                    dewpointTemperature.setDistrict_station(station);
                    dewpointTemperature.setDewpoint_temperature(dewpoint_temperature);
                    DbService.dewpointTemperatureService.save(dewpointTemperature);


                    Sea_Level_Pressure seaLevelPressure = new Sea_Level_Pressure();
                    seaLevelPressure.setHpmylid(StringUntil.getUUID());
                    seaLevelPressure.setAdddate(now);
                    seaLevelPressure.setUpdatedate(now);
                    seaLevelPressure.setObservation_date(observation_date);
                    seaLevelPressure.setObservation_year(observation_year);
                    seaLevelPressure.setObservation_month(observation_month);
                    seaLevelPressure.setObservation_day(observation_day);
                    seaLevelPressure.setObservation_hour(observation_hour);
                    seaLevelPressure.setDistrict_station(station);
                    seaLevelPressure.setSea_level_pressure(sea_level_pressure);
                    DbService.seaLevelPressureService.save(seaLevelPressure);


                    Wind_Direction windDirection = new Wind_Direction();
                    windDirection.setFxid(StringUntil.getUUID());
                    windDirection.setAdddate(now);
                    windDirection.setUpdatedate(now);
                    windDirection.setObservation_date(observation_date);
                    windDirection.setObservation_year(observation_year);
                    windDirection.setObservation_month(observation_month);
                    windDirection.setObservation_day(observation_day);
                    windDirection.setObservation_hour(observation_hour);
                    windDirection.setDistrict_station(station);
                    windDirection.setWind_direction(wind_direction);
                    DbService.windDirectionService.save(windDirection);

                    Wind_Speed windSpeed = new Wind_Speed();
                    windSpeed.setFsid(StringUntil.getUUID());
                    windSpeed.setAdddate(now);
                    windSpeed.setUpdatedate(now);
                    windSpeed.setObservation_date(observation_date);
                    windSpeed.setObservation_year(observation_year);
                    windSpeed.setObservation_month(observation_month);
                    windSpeed.setObservation_day(observation_day);
                    windSpeed.setObservation_hour(observation_hour);
                    windSpeed.setDistrict_station(station);
                    windSpeed.setWind_speed(wind_speed);
                    DbService.windSpeedService.save(windSpeed);

                    Sky_Condition_Code skyConditionCode1 = new Sky_Condition_Code();
                    skyConditionCode1.setTktjzfgfwdmid(StringUntil.getUUID());
                    skyConditionCode1.setAdddate(now);
                    skyConditionCode1.setUpdatedate(now);
                    skyConditionCode1.setObservation_date(observation_date);
                    skyConditionCode1.setObservation_year(observation_year);
                    skyConditionCode1.setObservation_month(observation_month);
                    skyConditionCode1.setObservation_day(observation_day);
                    skyConditionCode1.setObservation_hour(observation_hour);
                    skyConditionCode1.setDistrict_station(station);
                    skyConditionCode1.setSky_condition_code(skyConditionCode);
                    DbService.skyConditionCodeService.save(skyConditionCode1);


                    Liquid_Precipitation_One_Hour liquidPrecipitationOneHour = new Liquid_Precipitation_One_Hour();
                    liquidPrecipitationOneHour.setYtcdxdcconehourid(StringUntil.getUUID());
                    liquidPrecipitationOneHour.setAdddate(now);
                    liquidPrecipitationOneHour.setUpdatedate(now);
                    liquidPrecipitationOneHour.setObservation_date(observation_date);
                    liquidPrecipitationOneHour.setObservation_year(observation_year);
                    liquidPrecipitationOneHour.setObservation_month(observation_month);
                    liquidPrecipitationOneHour.setObservation_day(observation_day);
                    liquidPrecipitationOneHour.setObservation_hour(observation_hour);
                    liquidPrecipitationOneHour.setDistrict_station(station);
                    liquidPrecipitationOneHour.setLiquid_precipitation_one_hour(liquid_precipitation_one_hour);
                    DbService.liquidPrecipitationOneHourDbService.save(liquidPrecipitationOneHour);



                    Liquid_Precipitation_Six_Hour liquidPrecipitationSixHour = new Liquid_Precipitation_Six_Hour();
                    liquidPrecipitationSixHour.setYtcdxdccsixhourid(StringUntil.getUUID());
                    liquidPrecipitationSixHour.setAdddate(now);
                    liquidPrecipitationSixHour.setUpdatedate(now);
                    liquidPrecipitationSixHour.setObservation_date(observation_date);
                    liquidPrecipitationSixHour.setObservation_year(observation_year);
                    liquidPrecipitationSixHour.setObservation_month(observation_month);
                    liquidPrecipitationSixHour.setObservation_day(observation_day);
                    liquidPrecipitationSixHour.setObservation_hour(observation_hour);
                    liquidPrecipitationSixHour.setDistrict_station(station);
                    liquidPrecipitationSixHour.setLiquid_precipitation_six_hour(liquid_precipitation_six_hour);
                    DbService.liquidPrecipitationSixHourDbService.save(liquidPrecipitationSixHour);
                }
            }
        }
        return QxResult.ok();
    }
}
