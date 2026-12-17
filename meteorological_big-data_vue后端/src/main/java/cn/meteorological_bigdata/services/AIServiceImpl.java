package cn.meteorological_bigdata.services;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.aigc.generation.models.QwenParam;
import com.alibaba.dashscope.common.Message;
import com.alibaba.dashscope.common.Role;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;

import java.util.ArrayList;

public class AIServiceImpl implements AIService {
    @Override
    public String callWithMessage(String Text) throws NoApiKeyException, InputRequiredException {
        Generation gen = new Generation();
        Message userMsg = Message.builder().role(Role.USER.getValue()).content(Text).build();
        ArrayList<Message> messages = new ArrayList<Message>();
        messages.add(userMsg);
//        System.out.println(messages);
        QwenParam param = QwenParam.builder().model("qwen1.5-72b-chat").messages(messages)
                .resultFormat(QwenParam.ResultFormat.MESSAGE)
                .topP(0.8)
                .apiKey("sk-REDACTED")
                .build();
        GenerationResult result = gen.call(param);
        return result.getOutput().getChoices().get(0).getMessage().getContent();
    }
}
