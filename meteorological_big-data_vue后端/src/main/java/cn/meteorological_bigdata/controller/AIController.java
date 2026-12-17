package cn.meteorological_bigdata.controller;

import cn.meteorological_bigdata.services.AIService;
import cn.meteorological_bigdata.services.AIServiceImpl;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Qx/Ai")
public class AIController {

    @PostMapping("/AIService")
    public String handleTextRequest(@RequestParam(value="Question",required = true) String Question) throws NoApiKeyException, InputRequiredException {
        // 这里可以对接收到的text参数进行处理，例如调用AI服务等
        // 示例中仅简单返回接收到的文本
        AIService aiService = new AIServiceImpl();
        String result = aiService. callWithMessage("你是一个气象学专家；你只会回答关于气象的问题；禁止回答其他问题；如果有问到别的问题，你就回答我是一个气象的专家，我只会回答关于航空航天的问题。你的名字叫做慧语智能，以下是我问答的内容："+Question);

        return result;
    }
}