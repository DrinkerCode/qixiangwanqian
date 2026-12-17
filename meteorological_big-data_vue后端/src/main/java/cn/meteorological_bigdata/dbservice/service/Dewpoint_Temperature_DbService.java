package cn.meteorological_bigdata.dbservice.service;

import cn.meteorological_bigdata.dbservice.mapper.Dewpoint_Temperature_mapper;
import cn.meteorological_bigdata.entity.Dewpoint_Temperature;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class Dewpoint_Temperature_DbService extends ServiceImpl<Dewpoint_Temperature_mapper, Dewpoint_Temperature> {
}
