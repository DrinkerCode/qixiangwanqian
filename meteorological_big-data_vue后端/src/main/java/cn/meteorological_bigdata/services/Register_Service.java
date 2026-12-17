package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.dbservice.mapper.User_mapper;
import cn.meteorological_bigdata.dbservice.service.User_DbService;
import cn.meteorological_bigdata.entity.User;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Register_Service {
//    @Autowired
//    private User_DbService userDbService;
    /**
     * @program:Register_Service
     * @description:注册
     * @author:郑迁炜
     * @create:2024/2/19 10:50
     */
    public User register(String username, String password, String name, String phone, String address, String email){
        var existQuery = new QueryWrapper<User>().lambda();
        existQuery.eq(User::getUsername, username);
        User existUser = DbService.userService.getOne(existQuery);

        var registerUser = new User();
        if (existUser == null || StringUntil.isEmpty(existUser) ){
            registerUser.setUsername(username);
            registerUser.setPassword(password);
            registerUser.setName(name);
            registerUser.setPhone(phone);
            registerUser.setAddress(address);
            registerUser.setEmail(email);
            registerUser.setPower("0");
            registerUser.setLoginCount(0);
            DbService.userService.save(registerUser);
        } else {
            throw new QxEx("该用户已存在");
        }
        return registerUser;
    }


}
