package cn.meteorological_bigdata.utils;

import cn.meteorological_bigdata.services.untilInterface.DateExtractor;

import java.time.LocalDateTime;
import java.util.function.Function;

public class GenericDateExtractor<T,U> implements DateExtractor<T, U> {
    private Function<T, U> extractorFunction;
    public GenericDateExtractor(Function<T, U> extractorFunction) {
        this.extractorFunction = extractorFunction;
    }
    @Override
    public U extractDate(T obj) {
        return extractorFunction.apply(obj);
    }
}
