package cn.meteorological_bigdata.utils.qxUntils;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Component
public class QxSpringBootBeanUntil implements ApplicationContextAware {
    private static ApplicationContext applicationContext;
    private static DefaultListableBeanFactory defaultListableBean;

    private static final Logger logger = Logger.getLogger(QxSpringBootBeanUntil.class.getName());
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        if(QxSpringBootBeanUntil.applicationContext == null) {
            QxSpringBootBeanUntil.applicationContext = applicationContext;
        }
        defaultListableBean = (DefaultListableBeanFactory) applicationContext.getAutowireCapableBeanFactory();
        QxLogUtil.info(QxSpringBootBeanUntil.class, "ApplicationContext配置成功");
        System.out.println("---------------------------------------------------------------------");
        logger.log(Level.INFO, "ApplicationContext配置成功");
        System.out.println("========ApplicationContext配置成功,在普通类可以通过调用SpringUtils.getAppContext()获取applicationContext对象,applicationContext="+QxSpringBootBeanUntil.applicationContext+"========");

        System.out.println("---------------------------------------------------------------------");
        // 可以初始化设置一些SpEL参数
        System.setProperty("TopicArray", "dataTopic,weatherTopic");
    }

    //获取applicationContext
    public static ApplicationContext getApplicationContext() {
        return applicationContext;
    }

    //通过name获取 Bean.
    public static Object getBean(String name){
        return getApplicationContext().getBean(name);
    }

    //通过class获取Bean.
    public static <T> T getBean(Class<T> clazz){
        if (applicationContext == null) {
            QxLogUtil.warn(QxSpringBootBeanUntil.class, "ApplicationContext is null");
            return null;
        } else {
            try {
                return applicationContext.getBean(clazz);
            }catch (Exception e) {
                QxLogUtil.warn(QxSpringBootBeanUntil.class, e.getMessage());
                return null;
            }
        }
    }

    //通过name,以及Clazz返回指定的Bean
    public static <T> T getBean(String name,Class<T> clazz){
        return getApplicationContext().getBean(name, clazz);
    }
}
