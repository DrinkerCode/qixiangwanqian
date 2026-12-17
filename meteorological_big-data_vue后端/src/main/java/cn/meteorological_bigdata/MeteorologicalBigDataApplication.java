package cn.meteorological_bigdata;

import com.anji.captcha.properties.AjCaptchaProperties;
import lombok.extern.slf4j.Slf4j;
//import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.ServletComponentScan;
//import org.springframework.context.annotation.ComponentScan;

@Slf4j
@ServletComponentScan
@SpringBootApplication
@EnableConfigurationProperties(AjCaptchaProperties.class)
//@EnableWebSocketMessageBroker
public class MeteorologicalBigDataApplication {

    public static void main(String[] args) {
        var app = new SpringApplication(MeteorologicalBigDataApplication.class);
        app.setBannerMode(Banner.Mode.OFF);
        app.setLogStartupInfo(false);
        app.run(args);
//        SpringApplication.run(MeteorologicalBigDataApplication.class, args);
    }

}
