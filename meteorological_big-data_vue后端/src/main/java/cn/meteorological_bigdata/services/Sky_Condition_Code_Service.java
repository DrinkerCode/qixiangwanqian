package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Dewpoint_Temperature;
import cn.meteorological_bigdata.entity.Sky_Condition_Code;
import cn.meteorological_bigdata.entity.Sky_Condition_Code_Detail;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class Sky_Condition_Code_Service {
    /**
     * @program:Sky_Condition_Code_Service
     * @description:天空条件总覆盖范围代码数据预览
     * @author:郑迁炜
     * @create:2024/2/25 14:36
     */
    public QxResult getSky_Condition_CodeList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                              LocalDateTime observation_date_right, String observation_year,
                                              String observation_month, String observation_day,
                                              String observation_hour, String sky_condition_code_left,
                                              String sky_condition_code_right, String district_station) throws QxEx {
        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<Sky_Condition_Code>(page, pageSize);
        var query = new QueryWrapper<Sky_Condition_Code>().lambda();
        LambdaQueryWrapper<Sky_Condition_Code> wrapper = new LambdaQueryWrapper<>();
        if (!StringUntil.isNullOrEmpty(observation_date_left) && !StringUntil.isNullOrEmpty(observation_date_right)) {
            query.ge(Sky_Condition_Code::getObservation_date, observation_date_left)
                    .le(Sky_Condition_Code::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_left) && StringUntil.isNullOrEmpty(observation_date_right)) {
            query.eq(Sky_Condition_Code::getObservation_date, observation_date_left);
        }
        if (!StringUntil.isNullOrEmpty(observation_date_right) && !StringUntil.isNullOrEmpty(observation_date_left)) {
            query.eq(Sky_Condition_Code::getObservation_date, observation_date_right);
        }
        if (!StringUntil.isNullOrEmpty(observation_year)) {
            query.eq(Sky_Condition_Code::getObservation_year, observation_year);
        }
        if (!StringUntil.isNullOrEmpty(observation_month)) {
            query.eq(Sky_Condition_Code::getObservation_month, observation_month);
        }
        if (!StringUntil.isNullOrEmpty(observation_day)) {
            query.eq(Sky_Condition_Code::getObservation_day, observation_day);
        }
        if (!StringUntil.isNullOrEmpty(observation_hour)) {
            query.eq(Sky_Condition_Code::getObservation_hour, observation_hour);
        }
        if (!StringUntil.isNullOrEmpty(sky_condition_code_left) && !StringUntil.isNullOrEmpty(sky_condition_code_right)) {
            query.ge(Sky_Condition_Code::getSky_condition_code, sky_condition_code_left)
                    .le(Sky_Condition_Code::getSky_condition_code, sky_condition_code_right);
        }
        if (!StringUntil.isNullOrEmpty(sky_condition_code_left) && StringUntil.isNullOrEmpty(sky_condition_code_right)) {
            query.eq(Sky_Condition_Code::getSky_condition_code, sky_condition_code_left);
        }
        if (!StringUntil.isNullOrEmpty(sky_condition_code_right) && StringUntil.isNullOrEmpty(sky_condition_code_left)) {
            query.eq(Sky_Condition_Code::getSky_condition_code, sky_condition_code_right);
        }
        if (!StringUntil.isNullOrEmpty(district_station)) {
            query.eq(Sky_Condition_Code::getDistrict_station, district_station);
        }

        query.orderByDesc(Sky_Condition_Code::getObservation_date);
        List<Sky_Condition_Code> result = DbService.skyConditionCodeService.list(query);
        if (StringUntil.isNullOrEmpty(result) || result.size() == 0) {
            throw new QxEx("表单暂无数据：请联系超级管理员或检查服务器连接");
        }
        List<Sky_Condition_Code_Detail> detailList = new ArrayList<>();
        for (Sky_Condition_Code code : result) {
            LambdaQueryWrapper<Sky_Condition_Code_Detail> detailQuery = new LambdaQueryWrapper<>();
            detailQuery.eq(Sky_Condition_Code_Detail::getSky_condition_code, code.getSky_condition_code());
            detailList.add(DbService.skyConditionCodeDetailService.getOne(detailQuery));
        }
        List<Map<String, Object>> detailMapList = new ArrayList<>();
        for (int i = 0; i < result.size(); i++) {
            Map<String, Object> codeList = new HashMap<>();
            codeList.put("tktjzfgfwdmid", result.get(i).getTktjzfgfwdmid());
            codeList.put("adddate", result.get(i).getAdddate());
            codeList.put("updatedate", result.get(i).getUpdatedate());
            codeList.put("observation_data", result.get(i).getObservation_day());
            codeList.put("observation_year", result.get(i).getObservation_year());
            codeList.put("observation_mouth", result.get(i).getObservation_month());
            codeList.put("observation_day", result.get(i).getObservation_day());
            codeList.put("observation_hour", result.get(i).getObservation_hour());
            codeList.put("sky_condition_code", result.get(i).getSky_condition_code());
            codeList.put("district_station", result.get(i).getDistrict_station());
            detailMapList.add(codeList);
        }
        detailList.forEach(detail -> {
            detailMapList.forEach(map ->
                    {
                        if (map.get("sky_condition_code").equals(detail.getSky_condition_code())) {
                            map.put("sky_condition_code_detail", detail.getSky_condition_code_detail());
                        }
                    }
            );
        });
        ipage.setTotal(result.size());
        List<Map<String, Object>> pageDetailMapList = new ArrayList<>();
        for (int i = 0; i < pageSize; i++) {
            if (page == 1) {
                pageDetailMapList.add(detailMapList.get(i));
            }
            if (page > 1) {
                if (i == result.size() - (page - 1) * pageSize) {
                    break;
                }
                pageDetailMapList.add(detailMapList.get(i + (pageSize * (page - 1))));
            }
        }
        return QxResult.ok(ipage.getTotal(), pageDetailMapList);

    }

    /**
     * @program:Sky_Condition_Code_Service
     * @description:新增天空条件总覆盖范围代码信息
     * @author:郑迁炜
     * @create:2024/2/25 22:59
     */
    public QxResult saveSky_Condition_Code(Sky_Condition_Code skyConditionCode) throws QxEx {
        if (StringUntil.isNullOrEmpty(skyConditionCode.getObservation_date())) {
            throw new QxEx("观测时间不能为空");
        }
        if (StringUntil.isNullOrEmpty(skyConditionCode.getSky_condition_code())) {
            throw new QxEx("天空条件总覆盖范围代码为空");
        }
        if (StringUntil.isNullOrEmpty(skyConditionCode.getDistrict_station())) {
            throw new QxEx("区站号不能为空");
        }
        int year = skyConditionCode.getObservation_date().getYear();
        int mouth = skyConditionCode.getObservation_date().getMonthValue();
        int day = skyConditionCode.getObservation_date().getDayOfMonth();
        int hour = skyConditionCode.getObservation_date().getHour();

        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        skyConditionCode.setTktjzfgfwdmid(uuid);
        skyConditionCode.setAdddate(now);
        skyConditionCode.setUpdatedate(now);
        skyConditionCode.setObservation_year(year);
        skyConditionCode.setObservation_month(mouth);
        skyConditionCode.setObservation_day(day);
        skyConditionCode.setObservation_hour(hour);

        DbService.skyConditionCodeService.save(skyConditionCode);
        return QxResult.ok();
    }

    /**
     * @program:Sky_Condition_Code_Service
     * @description:修改天空条件总覆盖范围代码信息
     * @author:郑迁炜
     * @create:2024/2/25 23:02
     */
    public QxResult updateSky_Condition_Code(Sky_Condition_Code skyConditionCode) throws QxEx {
        if (StringUntil.isNullOrEmpty(skyConditionCode.getTktjzfgfwdmid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.skyConditionCodeService.updateById(skyConditionCode);
        return QxResult.ok();
    }

    /**
     * @program:Sky_Condition_Code_Service
     * @description:删除天空条件总覆盖范围代码信息
     * @author:郑迁炜
     * @create:2024/2/25 23:04
     */
    public QxResult deleteSky_Condition_Code(String[] tktjzfgfwdmids) throws QxEx {
        if (StringUntil.isNullOrEmpty(tktjzfgfwdmids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var tktjzfgfwdmid : tktjzfgfwdmids) {
            DbService.skyConditionCodeService.removeById(tktjzfgfwdmid);
        }
        return QxResult.ok();
    }

    /**
     * @program:Sky_Condition_Code_Service
     * @description:根据天空条件总覆盖范围代码id获取天空条件总覆盖范围代码信息
     * @author:郑迁炜
     * @create:2024/2/25 23:04
     */
    public QxResult getSky_Condition_CodeBySkyConditionCodeId(String skyConditionCodeId) throws QxEx {
        if (StringUntil.isNullOrEmpty(skyConditionCodeId)) {
            throw new QxEx("请选择想要查询对象");
        }
        var skyConditionCode = DbService.skyConditionCodeService.getById(skyConditionCodeId);
        if (StringUntil.isNullOrEmpty(skyConditionCode)) {
            throw new QxEx("查询的对象不存在");
        }
        return QxResult.ok(skyConditionCode);
    }
}
