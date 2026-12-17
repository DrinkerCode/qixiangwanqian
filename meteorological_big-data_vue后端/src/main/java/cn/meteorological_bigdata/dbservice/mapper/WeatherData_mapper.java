package cn.meteorological_bigdata.dbservice.mapper;

import cn.meteorological_bigdata.entity.WeatherData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WeatherData_mapper extends BaseMapper<WeatherData> {
}
