package cn.meteorological_bigdata.dbservice.service;

import cn.meteorological_bigdata.dbservice.mapper.Wind_Speed_mapper;
import cn.meteorological_bigdata.entity.Wind_Speed;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class Wind_Speed_DbService extends ServiceImpl<Wind_Speed_mapper, Wind_Speed> {
}
