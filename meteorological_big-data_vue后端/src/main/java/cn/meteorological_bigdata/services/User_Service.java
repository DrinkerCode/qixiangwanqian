package cn.meteorological_bigdata.services;

import cn.meteorological_bigdata.entity.Superuser;
import cn.meteorological_bigdata.entity.User;
import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.exception.QxResult;
import cn.meteorological_bigdata.utils.DbService;
import cn.meteorological_bigdata.utils.qxUntils.StringUntil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bestvike.linq.Linq;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class User_Service {

    /**
     * @program:User_Service
     * @description:根据用户uid获取用户信息
     * @author:郑迁炜
     * @create:2024/2/16 10:16
     */
    public User getByUid(String uid) throws QxEx{
        if (StringUntil.isEmpty(uid)) {
            return null;
        }
        return DbService.userService.getById(uid);
    }

    /**
     * @program:User_Service
     * @description:根据用户账号,获取用户信息
     * @author:郑迁炜
     * @create:2024/2/16 10:16
     */
    public User getByUserName(String userAccount) throws QxEx {

        if (StringUntil.isEmpty(userAccount) == true) {
            return null;
        }
        var query = new QueryWrapper<User>().lambda()
                .eq(User::getUsername, userAccount);

        return Linq.of(DbService.userService.list(query)).firstOrDefault();
    }

    /**
     * @program:User_Service
     * @description:登录(验证用户名密码，并更新date)
     * @author:郑迁炜
     * @create:2024/2/16 10:16
     */
    public User login(String username, String password, String loginIp) {
        if (StringUntil.isEmpty(username)) {
            throw new QxEx("账号不能为空");
        }

        if (StringUntil.isEmpty(password)) {
            throw new QxEx("密码不能为空");
        }

        var query = new QueryWrapper<User>().lambda()
                .eq(User::getUsername, username)
                .eq(User::getPassword, password);
        var querySuper = new QueryWrapper<Superuser>().lambda()
                .eq(Superuser::getUsername, username)
                .eq(Superuser::getPassword, password);
        var user = Linq.of(DbService.userService.list(query)).firstOrDefault();
        var superUser = Linq.of(DbService.superuserService.list(querySuper)).firstOrDefault();
        if (StringUntil.isEmpty(user) && StringUntil.isNullOrEmpty(superUser)) {
            throw new QxEx("账号或密码错误");
        }
        var loginUser = new User();
        if (!StringUntil.isEmpty(user)) {
            var loginGuid = StringUntil.getUUID();
            var updateUser = new User();
            updateUser.setUid(user.getUid());
            updateUser.setLoginIp(loginIp);
            updateUser.setLoginDate(LocalDateTime.now());
            updateUser.setLoginGuid(loginGuid);
            updateUser.setLoginCount(user.getLoginCount() + 1);
            DbService.userService.updateById(updateUser);

            loginUser.setUid(user.getUid());
            loginUser.setUsername(user.getUsername());
            loginUser.setName(user.getName());
            loginUser.setPhone(user.getPhone());
            loginUser.setEmail(user.getEmail());
            loginUser.setAddress(user.getAddress());
            loginUser.setPower(user.getPower());
            loginUser.setLoginIp(user.getLoginIp());
            loginUser.setLoginDate(user.getLoginDate());
            loginUser.setLoginCount(user.getLoginCount());
            loginUser.setLoginGuid(loginGuid);
        }
        return loginUser;
    }


    /**
     * @program:User_Service
     * @description:分页获取用户信息
     * @author:郑迁炜
     * @create:2024/2/16 10:16
     */
    public  QxResult getListByPage(Integer page, Integer pageSize, String username, String name, User user) throws QxEx {

        var loginModel = LoginService.getLoginUserModel(true);

        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var query = new QueryWrapper<User>().lambda();
        var ipage = new Page<>(page, pageSize);

        if (StringUntil.isNotEmpty(username)) {
            query = query.like(User::getUsername, username);
        }

        if (StringUntil.isNotEmpty(name)) {
            query = query.like(User::getName, name);
        }

        //按照登录时间排序
        query = query.orderByAsc(User::getLoginDate);

        var list = DbService.userService.list(query);

        return QxResult.ok(list);

    }

    /**
     * @program:User_Service
     * @description:模糊查询用户
     * @author:郑迁炜
     * @create:2024/2/16 10:17
     */
    public QxResult getUser(Integer page, Integer pageSize, String username, String uid, String name) throws QxEx {

        if (StringUntil.isEmpty(pageSize) || pageSize <= 0 || pageSize == null) {
            pageSize = 10;
        }
        if (StringUntil.isEmpty(page) || page <= 0 || page == null) {
            page = 1;
        }
        var ipage = new Page<User>(page, pageSize);
        var query = new QueryWrapper<User>().lambda();


        //模糊查询
        if (!StringUntil.isNullOrEmpty(username)) {
            query.like(User::getUsername, username);
        }

        if (!StringUntil.isNullOrEmpty(name)) {
            query.like(User::getName, name);
        }

        if (!StringUntil.isNullOrEmpty(uid)) {
            query.like(User::getUid, uid);
        }

        //根据登录时间排序
        query.orderByDesc(User::getLoginDate);

        DbService.userService.page(ipage, query);

        if (ipage.getRecords() != null || StringUntil.isNotEmpty(ipage.getRecords())) {
            for (var item : ipage.getRecords()) {
                item.setPassword(null);
            }
        }
        return QxResult.ok(ipage.getTotal(), ipage.getRecords());
    }

    /**
     * @program:User_Service
     * @description:新增用户
     * @author:郑迁炜
     * @create:2024/2/16 10:17
     */
    public QxResult saveUser(User user) throws QxEx {
        String uuid = StringUntil.getUUID();
        LocalDateTime now = LocalDateTime.now();
        user.setUid(uuid);
        user.setLoginDate(now);
        user.setLoginIp(null);
        user.setLoginCount(0);
        user.setPower("0");
        user.setLoginGuid(StringUntil.getUUID());
        DbService.userService.save(user);
        return QxResult.ok();
    }

    /**
     * @program:User_Service
     * @description:更新用户
     * @author:郑迁炜
     * @create:2024/2/16 10:17
     */
    public QxResult updateUser(User user) throws QxEx {
        if (StringUntil.isNullOrEmpty(user.getUid())) {
            throw new QxEx("请选择想要更新对象");
        }
        DbService.userService.updateById(user);
        return QxResult.ok();
    }

    /**
     * @program:User_Service
     * @description:删除用户
     * @author:郑迁炜
     * @create:2024/2/16 10:18
     */
    public QxResult deleteUser(String[] uids) throws QxEx {
        if (StringUntil.isNullOrEmpty(uids)) {
            throw new QxEx("请选择想要删除对象");
        }
        for (var uid : uids) {
            DbService.userService.removeById(uid);
        }
        return QxResult.ok();
    }

    /**
     * @program:User_Service
     * @description:根据uid获取用户信息
     * @author:郑迁炜
     * @create:2024/2/16 10:22
     */
    public QxResult getUserByUid(String uid) throws QxEx {
        var user = DbService.userService.getById(uid);
        if (StringUntil.isEmpty(user) || user == null) {
            throw new QxEx("用户不存在");
        }
        return QxResult.ok(user);
    }
}
