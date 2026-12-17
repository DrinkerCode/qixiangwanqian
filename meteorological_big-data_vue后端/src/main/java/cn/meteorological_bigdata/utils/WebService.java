package cn.meteorological_bigdata.utils;

import cn.meteorological_bigdata.services.*;
import cn.meteorological_bigdata.utils.qxUntils.QxSpringBootBeanUntil;
import com.anji.captcha.service.CaptchaCacheService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Component
public class WebService {
    private static final Logger logger = Logger.getLogger(WebService.class.getName());
//    public static CaptchaService captchaService;
    public static LoginService loginService;
    public static Register_Service registerService;
    public static User_Service userService;
    public static Dewpoint_Temperature_Service deTemperatureService;
    public static Liquid_Precipitation_One_Hour_Service linquidOneService;
    public static Liquid_Precipitation_Six_Hour_Service linquidSixService;
    public static Observation_Station_Service observationStationService;
    public static Sea_Level_Pressure_Service seaLevelPressureService;
    public static Sky_Condition_Code_Service skyConditionCodeService;
    public static Spatial_Temperature_Service spatialTemperatureService;
    public static Station_Id_Mapping_Service stationIdMappingService;
    public static Wind_Direction_Service windDirectionService;
    public static Wind_Speed_Service windSpeedService;
    public static Sky_Condition_Code_Detail_Service skyConditionCodeDetailService;
    public static CaptchaService captchaService;
    public static ImportService importService;

    public static Post_Service postService;
    public static LikeService likeService;
    public static Comment_Service commentService;
    public static CommentLike_Service commentLikeService;


    @PostConstruct
    private void init(){
//        captchaService = QxSpringBootBeanUntil.getBean(CaptchaService.class);
        loginService = QxSpringBootBeanUntil.getBean(LoginService.class);
        logger.log(Level.INFO, "loginService连接成功");
        registerService = QxSpringBootBeanUntil.getBean(Register_Service.class);
        logger.log(Level.INFO, "registerService连接成功");
        userService = QxSpringBootBeanUntil.getBean(User_Service.class);
        logger.log(Level.INFO, "userService连接成功");
        deTemperatureService = QxSpringBootBeanUntil.getBean(Dewpoint_Temperature_Service.class);
        logger.log(Level.INFO, "deTemperatureService连接成功");
        linquidOneService = QxSpringBootBeanUntil.getBean(Liquid_Precipitation_One_Hour_Service.class);
        logger.log(Level.INFO, "linquidOneService连接成功");
        linquidSixService = QxSpringBootBeanUntil.getBean(Liquid_Precipitation_Six_Hour_Service.class);
        logger.log(Level.INFO, "linquidSixService连接成功");
        observationStationService = QxSpringBootBeanUntil.getBean(Observation_Station_Service.class);
        logger.log(Level.INFO, "observationStationService连接成功");
        seaLevelPressureService = QxSpringBootBeanUntil.getBean(Sea_Level_Pressure_Service.class);
        logger.log(Level.INFO, "seaLevelPressureService连接成功");
        skyConditionCodeService = QxSpringBootBeanUntil.getBean(Sky_Condition_Code_Service.class);
        logger.log(Level.INFO, "skyConditionCodeService连接成功");
        spatialTemperatureService = QxSpringBootBeanUntil.getBean(Spatial_Temperature_Service.class);
        logger.log(Level.INFO, "spatialTemperatureService连接成功");
        stationIdMappingService = QxSpringBootBeanUntil.getBean(Station_Id_Mapping_Service.class);
        logger.log(Level.INFO, "stationIdMappingService连接成功");
        windDirectionService = QxSpringBootBeanUntil.getBean(Wind_Direction_Service.class);
        logger.log(Level.INFO, "windDirectionService连接成功");
        windSpeedService = QxSpringBootBeanUntil.getBean(Wind_Speed_Service.class);
        logger.log(Level.INFO, "windSpeedService连接成功");
        skyConditionCodeDetailService = QxSpringBootBeanUntil.getBean(Sky_Condition_Code_Detail_Service.class);
        logger.log(Level.INFO, "skyConditionCodeDetailService连接成功");
        captchaService = QxSpringBootBeanUntil.getBean(CaptchaService.class);
        logger.log(Level.INFO, "captchaCacheService连接成功");

        importService = QxSpringBootBeanUntil.getBean(ImportService.class);
        logger.log(Level.INFO, "importService连接成功");

        postService = QxSpringBootBeanUntil.getBean(Post_Service.class);
        logger.log(Level.INFO, "postService连接成功");
        commentService = QxSpringBootBeanUntil.getBean(Comment_Service.class);
        logger.log(Level.INFO, "commentService连接成功");
        likeService = QxSpringBootBeanUntil.getBean(LikeService.class);
        logger.log(Level.INFO, "likeService连接成功");
        commentLikeService = QxSpringBootBeanUntil.getBean(CommentLike_Service.class);
        logger.log(Level.INFO, "commentLikeService连接成功");




        logger.log(Level.INFO, "基础页面功能连接成功Bean注入");
    }
}
