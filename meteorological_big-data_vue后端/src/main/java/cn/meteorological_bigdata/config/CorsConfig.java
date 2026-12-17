package cn.meteorological_bigdata.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @program:CorsConfig
 * @description:前后端跨域申请
 * @author:郑迁炜
 * @create:2024/2/19 22:53
 */
@Configuration
public class CorsConfig {
    @Autowired
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**").allowedOrigins("http://localhost:9999");
            }
        };

    }
}
