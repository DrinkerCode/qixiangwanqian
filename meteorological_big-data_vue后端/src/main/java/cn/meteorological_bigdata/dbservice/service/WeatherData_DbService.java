package cn.meteorological_bigdata.dbservice.service;

import cn.meteorological_bigdata.dbservice.mapper.WeatherData_mapper;
import cn.meteorological_bigdata.entity.WeatherData;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class WeatherData_DbService extends ServiceImpl<WeatherData_mapper, WeatherData> {
}
