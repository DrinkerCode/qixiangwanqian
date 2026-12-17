package cn.meteorological_bigdata.dbservice.service;

import cn.meteorological_bigdata.dbservice.mapper.User_mapper;
import cn.meteorological_bigdata.entity.User;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class User_DbService extends ServiceImpl<User_mapper, User> {
}
