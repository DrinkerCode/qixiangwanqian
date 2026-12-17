package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.User;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LoginService {
    /**
     * @program:LoginService
     * @description:根据用户信息存储生成
     * @author:郑迁炜
     * @create:2024/2/19 10:48
     */
    public static User getLoginUserByUser(User user, String loginIp) {
        var loginUser = new User();
        loginUser.setUid(user.getUid());
        loginUser.setUsername(user.getUsername());
        loginUser.setName(user.getName());
        loginUser.setPhone(user.getPhone());
        loginUser.setAddress(user.getAddress());
        loginUser.setEmail(user.getEmail());
        loginUser.setPower(user.getPower());
        loginUser.setLoginDate(LocalDateTime.now());
        loginUser.setLoginGuid(StringUntil.getUUID());
        loginUser.setLoginCount(user.getLoginCount());
        loginUser.setLoginIp(loginIp);
        return loginUser;
    }
    /**
     * @program:LoginService
     * @description:获取登录信息
     * @author:郑迁炜
     * @create:2024/2/19 10:48
     */
    public static User getLoginUserModel() {
        return null;
    }

    /**
     * @program:LoginService
     * @description:是否验证重复登录获取登录用户信息
     * @author:郑迁炜
     * @create:2024/2/19 10:48
     */
    public static User getLoginUserModel(boolean checkSingle) {
        return null;
    }

    /**
     * @program:LoginService
     * @description:移除登录信息
     * @author:郑迁炜
     * @create:2024/2/19 10:49
     */
    public static void removeLoginUserModel() {

    }

}
