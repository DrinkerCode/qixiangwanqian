package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.entity.Dewpoint_Temperature;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.WebService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Date;

@RestController
@RequestMapping("/Qx/Dewpoint_Temperature")
@Api(tags = "实现露点温度相关接口")
public class Dewpoint_Temperature_Controller {
    @ApiOperation(value = "浏览露点温度信息")
    @RequestMapping(value = "/getDewpoint_TemperatureList", method = RequestMethod.POST, name = "浏览露点温度信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页条数", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "observation_date_left", value = "实际观测时间_左区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_date_right", value = "实际观测时间_右区间", required = false, dataType = "Date"),
            @ApiImplicitParam(name = "observation_year", value = "实际观测年份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_month", value = "实际观测月份", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_day", value = "实际观测日", required = false, dataType = "String"),
            @ApiImplicitParam(name = "observation_hour", value = "实际观测小时", required = false, dataType = "String"),
            @ApiImplicitParam(name = "dewpoint_temperature_left", value = "左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "dewpoint_temperature_right", value = "右区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "district_station", value = "区站号", required = false, dataType = "String")
    })
    public QxResult getDewpoint_TemperatureList(Integer page, Integer pageSize, LocalDateTime observation_date_left,
                                                LocalDateTime observation_date_right, String observation_year,
                                                String observation_month, String observation_day,
                                                String observation_hour, String dewpoint_temperature_left,
                                                String dewpoint_temperature_right, String district_station) throws QxEx {
        return WebService.deTemperatureService.getDewpoint_TemperatureList(page, pageSize, observation_date_left,
                observation_date_right, observation_year, observation_month, observation_day, observation_hour,
                dewpoint_temperature_left, dewpoint_temperature_right, district_station);
    }

    /**
     * @program:Dewpoint_Temperature_Controller
     * @description:新增露点温度信息 前端需反传的参数必须是Dewpoint_Temperature类的实例其中包含observation_date，dewpoint_temperature，district_station字段即可
     * @author:郑迁炜
     * @create:2024/2/21 10:08
     */
    @ApiOperation(value = "新增露点温度信息")
    @RequestMapping(value = "/saveDewpoint_Temperature", method = RequestMethod.POST, name = "新增露点温度信息")
    public QxResult saveDewpoint_Temperature(Dewpoint_Temperature dewpoint_Temperature) throws QxEx {
        return WebService.deTemperatureService.saveDewpoint_Temperature(dewpoint_Temperature);
    }

    @ApiOperation(value = "修改露点温度信息")
    @RequestMapping(value = "/updateDewpoint_Temperature", method = RequestMethod.POST, name = "修改露点温度信息")
    public QxResult updateDewpoint_Temperature(Dewpoint_Temperature dewpoint_Temperature) throws QxEx {
        return WebService.deTemperatureService.updateDewpoint_Temperature(dewpoint_Temperature);
    }

    @ApiOperation(value = "删除露点温度信息")
    @RequestMapping(value = "/deleteDewpoint_Temperature", method = RequestMethod.POST, name = "删除露点温度信息")
    public QxResult deleteDewpoint_Temperature(String[] ldwdids) throws QxEx {
        return WebService.deTemperatureService.deleteDewpoint_Temperature(ldwdids);
    }

    @ApiOperation(value = "根据露点温度id查询露点温度信息")
    @RequestMapping(value = "/getDewpoint_TemperatureByLdwdid", method = RequestMethod.POST, name = "根据露点温度id查询露点温度信息")
    public QxResult getDewpoint_TemperatureByLdwdid(String ldwdid) throws QxEx {
        return WebService.deTemperatureService.getDewpoint_TemperatureByLdwdid(ldwdid);
    }

    @ApiOperation(value = "历年季度平均值")
    @RequestMapping(value = "/getEcharsQuarterlyAverageOverTheYear", method = RequestMethod.POST, name = "历年季度平均值")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "date_left", value = "年月左区间", required = false, dataType = "String"),
            @ApiImplicitParam(name = "date_right", value = "年月右区间", required = false, dataType = "String")
    })
    public QxResult getEcharsQuarterlyAverageOverTheYear(String date_left, String date_right) throws QxEx {
        return WebService.deTemperatureService.getEcharsQuarterlyAverageOverTheYear(date_left, date_right);
    }

    @ApiOperation(value = "全国年平均")
    @RequestMapping(value = "/getEcharsAnnulAverageForEachProvince", method = RequestMethod.POST, name = "省份年平均")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "year", value = "年", required = false, dataType = "String")
    })
    public QxResult getEcharsAnnulAverageForEachProvince(String year) throws QxEx {
        return WebService.deTemperatureService.getEcharsAverageDewpointTemperatureByProvinceAndYear(year);
    }

    @ApiOperation(value = "两年对比的月均露点")
    @RequestMapping(value = "/getEcharsAverageMouthlyDewPointTemperature", method = RequestMethod.POST, name = "两年对比的月均露点")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "year_one", value = "年", required = false, dataType = "String"),
            @ApiImplicitParam(name = "year_two", value = "年", required = false, dataType = "String")
    })
    public QxResult getEcharsAverageMouthlyDewPointTemperature(String year_one, String year_two) throws QxEx {
        return WebService.deTemperatureService.getEcharsAverageMouthlyDewPointTemperature(year_one, year_two);
    }


}
