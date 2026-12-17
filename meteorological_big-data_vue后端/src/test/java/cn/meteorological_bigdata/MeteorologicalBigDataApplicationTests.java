package cn.meteorological_bigdata;

import cn.meteorological_bigdata.services.AIService;
import cn.meteorological_bigdata.services.AIServiceImpl;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

@SpringBootTest
class MeteorologicalBigDataApplicationTests {

    @Test
    void contextLoads() {
        UUID uuid = UUID.randomUUID();
        String i = "6fc4148a-5b0e-4502-9b31-30232df73a31";
        System.out.println(i.length());
    }

}
