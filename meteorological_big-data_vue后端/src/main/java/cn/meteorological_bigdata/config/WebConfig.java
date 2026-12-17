package cn.meteorological_bigdata.config;

import cn.meteorological_bigdata.Interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/Qx/**") // 只拦截API请求
                .excludePathPatterns("/Qx/Login/userLogin", "/Qx/Register/getRegister"); // 不
    }
}
