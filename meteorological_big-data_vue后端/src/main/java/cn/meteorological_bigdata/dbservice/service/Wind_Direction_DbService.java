package cn.meteorological_bigdata.dbservice.service;

import cn.meteorological_bigdata.dbservice.mapper.Wind_Direction_mapper;
import cn.meteorological_bigdata.entity.Wind_Direction;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class Wind_Direction_DbService extends ServiceImpl<Wind_Direction_mapper, Wind_Direction> {
}
