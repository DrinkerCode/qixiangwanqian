package cn.meteorological_bigdata.utils;

import cn.meteorological_bigdata.dbservice.service.*;
import cn.meteorological_bigdata.utils.qxUntils.QxSpringBootBeanUntil;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;


@Component
public class DbService {
    private static final Logger logger = Logger.getLogger(DbService.class.getName());
    public static Dewpoint_Temperature_DbService dewpointTemperatureService;
    public static Liquid_Precipitation_One_Hour_DbService liquidPrecipitationOneHourDbService;
    public static Liquid_Precipitation_Six_Hour_DbService liquidPrecipitationSixHourDbService;
    public static Observation_Station_DbService observationStationService;
    public static Sea_Level_Pressure_DbService seaLevelPressureService;
    public static Sky_Condition_Code_DbService skyConditionCodeService;
    public static Sky_Condition_Code_Detail_DbService skyConditionCodeDetailService;
    public static Spatial_Temperature_DbService spatialTemperatureService;
    public static Station_Id_Mapping_DbService stationIdMappingService;
    public static Superuser_DbService superuserService;
    public static User_DbService userService;
    public static WeatherData_DbService weatherDataService;
    public static Wind_Direction_DbService windDirectionService;
    public static Wind_Speed_DbService windSpeedService;

    public static Post_DbService postDbService;
    public static Like_DbService likeDbService;
    public static Comment_DbService commentDbService;
    public static CommentLike_DbService commentLikeDbService;
    @Autowired
    public void setQxSpringBootBeanUtil(QxSpringBootBeanUntil qxSpringBootBeanUtil) {
    }

    @PostConstruct
    private void init(){

        dewpointTemperatureService = QxSpringBootBeanUntil.getBean(Dewpoint_Temperature_DbService.class);
        liquidPrecipitationOneHourDbService = QxSpringBootBeanUntil.getBean(Liquid_Precipitation_One_Hour_DbService.class);
        liquidPrecipitationSixHourDbService = QxSpringBootBeanUntil.getBean(Liquid_Precipitation_Six_Hour_DbService.class);
        observationStationService = QxSpringBootBeanUntil.getBean(Observation_Station_DbService.class);
        seaLevelPressureService = QxSpringBootBeanUntil.getBean(Sea_Level_Pressure_DbService.class);
        skyConditionCodeService = QxSpringBootBeanUntil.getBean(Sky_Condition_Code_DbService.class);
        skyConditionCodeDetailService = QxSpringBootBeanUntil.getBean(Sky_Condition_Code_Detail_DbService.class);
        spatialTemperatureService = QxSpringBootBeanUntil.getBean(Spatial_Temperature_DbService.class);
        stationIdMappingService = QxSpringBootBeanUntil.getBean(Station_Id_Mapping_DbService.class);
        superuserService = QxSpringBootBeanUntil.getBean(Superuser_DbService.class);
        userService = QxSpringBootBeanUntil.getBean(User_DbService.class);
        weatherDataService = QxSpringBootBeanUntil.getBean(WeatherData_DbService.class);
        windDirectionService = QxSpringBootBeanUntil.getBean(Wind_Direction_DbService.class);
        windSpeedService = QxSpringBootBeanUntil.getBean(Wind_Speed_DbService.class);
        postDbService = QxSpringBootBeanUntil.getBean(Post_DbService.class);
        likeDbService = QxSpringBootBeanUntil.getBean(Like_DbService.class);
        commentDbService = QxSpringBootBeanUntil.getBean(Comment_DbService.class);
        commentLikeDbService = QxSpringBootBeanUntil.getBean(CommentLike_DbService.class);

        logger.log(Level.INFO, "数据库连接成功Bean注入");
    }
}
