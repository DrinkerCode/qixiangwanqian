package cn.meteorological_bigdata.services;

import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;

public interface AIService {
    public String callWithMessage(String Text) throws NoApiKeyException, InputRequiredException;
}
