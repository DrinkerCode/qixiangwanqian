package cn.meteorological_bigdata.utils;

import cn.meteorological_bigdata.entity.Observation_Station;
import cn.meteorological_bigdata.entity.untilEntity.Import_Excel;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.*;

/**
 * @program:ImportUtils
 * @description:文件导入工具类
 * @author:郑迁炜
 * @create:2024/2/29 18:57
 */
public class ImportUtils {
    /**
     * @program:ImportUtils
     * @description:读取excel数据格式_全文件方式
     * @author:郑迁炜
     * @create:2024/3/1 19:48
     */
    public static Map<Object, Object> readExcel_allFile(MultipartFile file) {
        var originalFileName = file.getOriginalFilename();
        int lastIndex = originalFileName.lastIndexOf("\\");
        if (lastIndex != -1) {
            // Windows系统路径分隔符
            originalFileName = originalFileName.substring(lastIndex + 1);
        } else {
            lastIndex = originalFileName.lastIndexOf("/");
            if (lastIndex != -1) {
                // Unix/Linux系统路径分隔符
                originalFileName = originalFileName.substring(lastIndex + 1);
            }
        }
        List<List<Object>> rows = new ArrayList<>();
        try (InputStream inputStream = file.getInputStream()) {
            Workbook workbook = null;
            //兼容区分XLSX和XLS两种格式的excel文件
            String fileExtension = originalFileName.substring(originalFileName.lastIndexOf(".") + 1);
            if ("xlsx".equals(fileExtension)) {
                workbook = new XSSFWorkbook(inputStream);
            } else if ("xls".equals(fileExtension)) {
                workbook = new HSSFWorkbook(inputStream);
            } else {
                throw new QxEx("暂不兼容该数据文件格式，目前仅兼容.xlsx和.xls文件格式");
            }
            //一个excel文件中多个sheet，默认先选第一个sheet
            Iterator<Sheet> sheetIterator = workbook.sheetIterator();

            while(sheetIterator.hasNext()) {
                Sheet sheet = sheetIterator.next();
                for (Row row : sheet) {
                    List<Object> cellsData = new ArrayList<>();
                    for (Cell cell : row) {
                        var cellValue = getCellValue(cell);
                        cellsData.add(cellValue);
                    }
                    rows.add(cellsData);
                }
            }
            //分为行列分别提取数据


        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Map<Object, Object> map = new HashMap<>();

        List<Object> headLine = rows.get(0);
        map.put("HeadLine", headLine);
        List<Import_Excel> data = new ArrayList<>();

        if (ImportUtils.getHeadLineStation(headLine)) {
            if (StringUntil.isNullOrEmpty(rows) || rows.size() == 0) {
                throw new QxEx("数据为空");
            }
            List<Observation_Station> dataStation = new ArrayList<>();
            rows.remove(0);
            for (int i = 1; i < rows.size(); i++) {
                Observation_Station observationStation = new Observation_Station();
                observationStation.setProvince(rows.get(i).get(0).toString());
                observationStation.setDistrict_station(rows.get(i).get(1).toString().split("\\.")[0]);
                observationStation.setStation_name(rows.get(i).get(2).toString());
                observationStation.setLat(rows.get(i).get(3).toString());
                observationStation.setLon(rows.get(i).get(4).toString());
                observationStation.setPressure_sensor_sea_level(rows.get(i).get(5).toString());
                observationStation.setObservation_site_elevation(rows.get(i).get(6).toString());
                dataStation.add(observationStation);
            }

            map.put(originalFileName, dataStation);
            return map;

        }
        if (ImportUtils.getHeadLine(headLine)) {
            for (int i = 1; i < rows.size(); i++) {
                Import_Excel importExcel = new Import_Excel();
                importExcel.setObservation_date((LocalDateTime) rows.get(i).get(0));
                importExcel.setObservation_year((int) Math.round((Double) rows.get(i).get(1)));
                importExcel.setObservation_month((int) Math.round((Double) rows.get(i).get(2)));
                importExcel.setObservation_day((int) Math.round((Double) rows.get(i).get(3)));
                importExcel.setObservation_hour((int) Math.round((Double) rows.get(i).get(4)));
                importExcel.setSpatial_temperature(rows.get(i).get(5).toString());
                importExcel.setDewpoint_temperature(rows.get(i).get(6).toString());
                importExcel.setSea_level_pressure(rows.get(i).get(7).toString());
                importExcel.setWind_direction(rows.get(i).get(8).toString());
                importExcel.setWind_speed(rows.get(i).get(9).toString());
                importExcel.setSky_condition_code(rows.get(i).get(10).toString());
                importExcel.setLiquid_precipitation_one_hour(rows.get(i).get(11).toString());
                importExcel.setLiquid_precipitation_six_hour(rows.get(i).get(12).toString());
                data.add(importExcel);
            }
        }else {
            throw new QxEx("暂不兼容该数据文件格式，目前仅兼容.xlsx和.xls文件格式或数据格式异常，无法智能识别");
        }

        map.put(originalFileName, data);
        return map;
    }

    /**
     * @program:ImportUtils
     * @description:读取excel数据格式_绝对路径方式
     * @author:郑迁炜
     * @create:2024/3/12 14:42
     */
    public static Object readExcel_filePath(String filePath) {
        List<List<Object>> rows = new ArrayList<>();
        String originalFileName = new File(filePath).getName();
        try (InputStream inputStream = new FileInputStream(filePath)) {
            Workbook workbook = null;
            //兼容区分XLSX和XLS两种格式的excel文件
            String fileExtension = filePath.substring(filePath.lastIndexOf(".") + 1);
            if ("xlsx".equals(fileExtension)) {
                workbook = new XSSFWorkbook(inputStream);
            } else if ("xls".equals(fileExtension)) {
                workbook = new HSSFWorkbook(inputStream);
            } else {
                throw new QxEx("暂不兼容该数据文件格式，目前仅兼容.xlsx和.xls文件格式");
            }
            //一个excel文件中多个sheet，默认先选第一个sheet
            Sheet sheet = workbook.getSheetAt(0);
            //分为行列分别提取数据
            for (Row row : sheet) {
                List<Object> cellsData = new ArrayList<>();
                for (Cell cell : row) {
                    var cellValue = getCellValue(cell);
                    cellsData.add(cellValue);
                }
                rows.add(cellsData);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Map<Object, Object> map = new HashMap<>();
        map.put(originalFileName, rows);
        return map;
    }

    /**
     * @program:ImportUtils
     * @description:处理excel中不同的数据格式
     * @author:郑迁炜
     * @create:2024/3/2 14:28
     */
    private static Object getCellValue(Cell cell) {
        switch (cell.getCellType()) {
            case STRING -> {
                //字符串格式
                return cell.getStringCellValue();
            }
            case NUMERIC -> {
                //单独处理日期格式
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getLocalDateTimeCellValue();
                } else {
                    return cell.getNumericCellValue();
                }
            }
            case BOOLEAN -> {
                //布尔值格式
                return cell.getBooleanCellValue();
            }
            case FORMULA -> {
                //处理excel表格中的公式格式
                Workbook workbook = cell.getSheet().getWorkbook();
                FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
                CellValue cellValue = evaluator.evaluate(cell);
                //根据公式返回的结果字符串或书句子，返回相应类型结果
                switch (cellValue.getCellType()) {
                    case NUMERIC -> {
                        return cellValue.getNumberValue();
                    }
                    case STRING -> {
                        return cellValue.getStringValue();
                    }
                    //其他类型
                    default -> {
                        return cellValue.toString();
                    }
                }
            }
            case BLANK -> {
                return "";
            }
            default -> {
                return cell.toString();
            }
        }
    }
//    public static void main(String[] args) {
//        Object rows = readExcel_filePath("D:\\503530-99999-2021.xlsx");
//        System.out.println(rows);
//    }

    /**
     * @program:ImportUtils
     * @description:模板匹配标题头适配
     * @author:郑迁炜
     * @create:2024/4/10 19:35
     */
    public static boolean getHeadLine(List<Object> head) {
        // 遍历两个列表，逐一比较对应位置的元素是否相同
        for (int i = 0; i < head.size(); i++) {
            Object obj = head.get(i);
            String strObj = obj.toString(); // 将 Object 转换为 String
            if (!strObj.contains(existingHeadlines.get(i)) || !strObj.contains(existingHeadlines_plus.get(i)) ) {
                if (strObj.equals(existingHeadlines_plus.get(i))) {
                    continue;
                }
                return false; // 如果任何一个元素不相同，则列表不相等
            }
        }
        return true;
    }

    public static boolean getHeadLineStation(List<Object> head) {
        for (int i = 0; i < head.size(); i++) {
            Object obj = head.get(i);
            String strObj = obj.toString(); // 将 Object 转换为 String
            if (!strObj.contains(existingStationHeadlines.get(i))) {
                return false; // 如果任何一个元素不相同，则列表不相等
            }
        }
        return true;
    }



    /**
     * @program:ImportUtils
     * @description:站点标题头
     * @author:郑迁炜
     * @create:2024/4/10 23:09
     */
    private static final List<String> existingStationHeadlines = List.of(
            "省份",
            "区站号",
            "站名",
            "纬度（度分）",
            "经度（度分）",
            "气压传感器拔海高度（米）",
            "观测场拔海高度（米）"
    );


    /**
     * @program:ImportUtils
     * @description:已有标题头(数据导入)
     * @author:郑迁炜
     * @create:2024/4/10 19:39
     */
    private static final List<String> existingHeadlines = List.of(
            "Date",
            "年",
            "月",
            "日",
            "小时",
            "温度",
            "露点温度",
            "气压",
            "风向",
            "风速",
            "云量",
            "1小时雨量",
            "6小时雨量",
            "区站号"
    );

   // Date	观测年	观测月	观测日	观测小时	空气温度	露点温度	海平面气压	风向	风速	天空条件总覆盖范围代码	液体沉淀深度尺寸-一小时持续时间	液体沉淀深度尺寸-六小时持续时间	区站号

    /**
     * @program:ImportUtils
     * @description:已有标题头(数据导入)
     * @author:郑迁炜
     * @create:2024/4/10 19:39
     */
    private static final List<String> existingHeadlines_plus = List.of(
            "Date",
            "观测年",
            "观测月",
            "观测日",
            "观测小时",
            "空气温度",
            "露点温度",
            "海平面气压",
            "风向",
            "风速",
            "天空条件总覆盖范围代码",
            "液体沉淀深度尺寸-一小时持续时间",
            "液体沉淀深度尺寸-六小时持续时间",
            "区站号"
    );





}
