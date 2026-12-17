package cn.meteorological_bigdata.services.untilInterface;

import java.time.LocalDateTime;
import java.util.Date;

public interface DateExtractor<T, U> {
    U extractDate(T obj);
}
