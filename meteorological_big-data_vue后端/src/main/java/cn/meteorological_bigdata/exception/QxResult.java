package cn.meteorological_bigdata.exception;

import com.alibaba.fastjson2.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Map;

public class QxResult<T> implements Serializable {
    @ApiModelProperty("接口调用状态(默认0异常,1成功)")
    @JSONField(
            ordinal = 1
    )
    public int status;
    @ApiModelProperty("调用接口返回错误信息")
    @JSONField(
            ordinal = 2
    )
    public String msg;
    @ApiModelProperty("调用接口返回值")
    @JSONField(
            ordinal = 3
    )
    public T result;
    @ApiModelProperty("调用接口返回值,备用1")
    @JSONField(
            ordinal = 4
    )
    public Object result1;
    @ApiModelProperty("调用接口返回值,备用2")
    @JSONField(
            ordinal = 4
    )
    public Object result2;
    @ApiModelProperty("调用接口返回值,备用3")
    @JSONField(
            ordinal = 5
    )
    public Object result3;
    @ApiModelProperty("调用接口返回值,备用4")
    @JSONField(
            ordinal = 6
    )
    public Object result4;
    @ApiModelProperty("调用接口返回值,备用5")
    @JSONField(
            ordinal = 7
    )
    public Object result5;
    @ApiModelProperty("调用接口返回值,备用6")
    @JSONField(
            ordinal = 8
    )
    public Object result6;
    @ApiModelProperty("分页查询时,返回数据总量")
    @JSONField(
            ordinal = 9
    )
    public Long totalCount = null;
    @ApiModelProperty("调用接口格式化日志")
    @JSONField(
            ordinal = 10
    )
    public Map<String, String> logBack;

    public QxResult() {
        this.status = 0;
    }
    public QxResult(int status) {
        this.status = status;
    }

    public QxResult(int status, String msg, T objs) {
        this.status = status;
        this.msg = msg;
        this.result = objs;
    }
    public static <B> QxResult<B> ok() {
        QxResult<B> result = new QxResult(1);
        return result;
    }

    public static <T> QxResult<T> ok(T objs) {
        QxResult<T> result = new QxResult(1, (String)null, objs);
        return result;
    }

    public static <T> QxResult<T> ok(long totalCount, T objs) {
        QxResult<T> result = new QxResult(1, (String)null, objs);
        result.totalCount = totalCount;
        return result;
    }

    public static <T> QxResult<T> ok(String msg, T objs) {
        QxResult<T> result = new QxResult(1, msg, objs);
        return result;
    }

    public static <T> QxResult<T> bad() {
        QxResult<T> result = new QxResult(0);
        return result;
    }

    public static <T> QxResult<T> bad(Exception ex) {
        Throwable exs = QxEx.getHandleException(ex);
        QxResult<T> result = new QxResult(0, exs.getMessage(), (Object)null);
        return result;
    }

    public static <T> QxResult<T> bad(Throwable ex) {
        Throwable exs = QxEx.getHandleException(ex);
        QxResult<T> result = new QxResult(0, exs.getMessage(), (Object)null);
        return result;
    }

    public static <T> QxResult<T> bad(String msg) {
        QxResult<T> result = new QxResult(0, msg, (Object)null);
        return result;
    }

    public static <T> QxResult<T> bad(int status, String msg) {
        QxResult<T> result = new QxResult(status, msg, (Object)null);
        return result;
    }

    public static <T> QxResult<T> bad(String msg, T objs) {
        QxResult<T> result = new QxResult(0, msg, objs);
        return result;
    }

    public static QxResult<String> loginOut() {
        QxResult<String> result = new QxResult(-100, "用户登录信息丢失,请重新登录系统", (Object)null);
        return result;
    }

    public static QxResult<String> complete(String msg) {
        QxResult<String> result = new QxResult(100, msg, (Object)null);
        return result;
    }

    public static QxResult<String> complete() {
        QxResult<String> result = new QxResult(100, "complete", (Object)null);
        return result;
    }

    public static <T> QxResult<T> custom(int status, String msg) {
        QxResult<T> jsResult = new QxResult(status, msg, (Object)null);
        return jsResult;
    }

    public static <T> QxResult<T> custom(int status, String msg, T result) {
        QxResult<T> jsResult = new QxResult(status, msg, result);
        return jsResult;
    }

    public static <T> QxResult<T> custom(int status, String msg, T result, Object result1) {
        QxResult<T> jsResult = new QxResult(status, msg, result);
        jsResult.result1 = result1;
        return jsResult;
    }

    public static <T> QxResult<T> custom(int status, String msg, T result, Object result1, Object result2) {
        QxResult<T> jsResult = new QxResult(status, msg, result);
        jsResult.result1 = result1;
        jsResult.result2 = result2;
        return jsResult;
    }

    private static String toJsonString(Object object, boolean isPrettyFormat, boolean isRemoveNull) {
        try {
            Class<?> cls = Class.forName("com.jdjqkj.jd_util_basic.JdStringUtil");
            Method method = cls.getMethod("toJsonString", Object.class, Boolean.TYPE);
            String json = (String)method.invoke((Object)null, object, isPrettyFormat);
            if (isRemoveNull == Boolean.FALSE) {
                return json;
            } else {
                json = json.replace(",\"totalCount\":null", "");
                json = json.replace(",\"logBack\":null", "");

                for(int i = 1; i <= 6; ++i) {
                    json = json.replace(",\"result" + i + "\":null", "");
                }

                return json;
            }
        } catch (Exception var7) {
            LoggerFactory.getLogger(QxEx.class).error("[Qx] 将对象转为JSON字符串错误:" + var7.getMessage());
            return null;
        }
    }

    public String toJson() {
        return toJsonString(this, false, false);
    }

    public String toJson(boolean format, boolean isRemoveNull) {
        return toJsonString(this, format, isRemoveNull);
    }

    public String toJson(boolean format) {
        return toJsonString(this, format, false);
    }



}
