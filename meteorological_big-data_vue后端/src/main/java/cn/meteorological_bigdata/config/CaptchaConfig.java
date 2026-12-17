package cn.meteorological_bigdata.config;

import cn.meteorological_bigdata.services.CaptchaCacheRedis_Service;
import com.anji.captcha.properties.AjCaptchaProperties;
import com.anji.captcha.service.CaptchaCacheService;
import com.anji.captcha.service.impl.CaptchaServiceFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.StringRedisTemplate;

@Configuration
public class CaptchaConfig {
    @Autowired
    StringRedisTemplate redisTemplate;
    @Primary
    @Bean(name = "AjCaptchaCacheService")
    public CaptchaCacheService captchaCacheService(AjCaptchaProperties config){
        //缓存类型redis/local/....
        CaptchaCacheService ret = CaptchaServiceFactory.getCache(config.getCacheType().name());
        if(ret instanceof CaptchaCacheRedis_Service){
            ((CaptchaCacheRedis_Service)ret).setStringRedisTemplate(redisTemplate);
        }
        return ret;
    }
}
