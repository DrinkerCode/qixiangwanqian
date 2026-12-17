package cn.meteorological_bigdata.exception;

import com.bestvike.linq.util.Strings;
import org.slf4j.LoggerFactory;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.LinkedHashMap;
import java.util.Map;

public class QxEx extends RuntimeException{
    private int errCode;
    private String error;
    private String errorMore;
    private Class<?> cls;

    public QxEx(String message) {
        this.errCode = 0;
        this.error = message;
    }

    public QxEx(String message, int errorCode) {
        this.errCode = errorCode;
        this.error = message;
    }

    public QxEx(Class<?> cls, String message) {
        this(cls, message, (Throwable)null);
    }

    public QxEx(String message, Throwable ex) {
        super(message, ex);
        this.errCode = 0;
        this.error = message;
        StackTraceElement[] stackTraces = ex.getStackTrace();
        if (stackTraces != null && stackTraces.length > 0) {
            try {
                this.cls = Class.forName(stackTraces[0].getClassName());
            } catch (Throwable var5) {
                this.cls = QxEx.class;
            }
        } else {
            this.cls = QxEx.class;
        }
    }
    public QxEx(String message, Throwable ex, int errorCode) {
        super(message, ex);
        this.errCode = errorCode;
        this.error = message;
        StackTraceElement[] stackTraces = ex.getStackTrace();
        if (stackTraces != null && stackTraces.length > 0) {
            try {
                this.cls = Class.forName(stackTraces[0].getClassName());
            } catch (ClassNotFoundException var6) {
                this.cls = QxEx.class;
            }
        } else {
            this.cls = QxEx.class;
        }
    }

    public QxEx(Class<?> cls, String message, Throwable ex) {
        super(message, ex);
        this.errCode = 0;
        this.cls = cls;
        this.error = message;
    }

    public QxEx(Class<?> cls, String message, Throwable ex, int errorCode) {
        super(message, ex);
        this.errCode = errorCode;
        this.cls = cls;
        this.error = message;
    }

    public static Throwable getHandleException(Throwable ex) {
        if (ex == null) {
            return ex;
        } else if (ex.getClass().equals(QxEx.class)) {
            return ex;
        } else {
            Throwable throwable;
            if (ex.getClass().equals(InvocationTargetException.class)) {
                throwable = ((InvocationTargetException)ex).getTargetException();
                return throwable == null ? ex : getHandleException(throwable);
            } else if (ex.getClass().equals(UndeclaredThrowableException.class)) {
                throwable = ((UndeclaredThrowableException)ex).getUndeclaredThrowable();
                return throwable == null ? ex : getHandleException(throwable);
            } else {
                return ex;
            }
        }
    }

    public static String getJsonString(Throwable ex) {
        if (ex == null) {
            return "{}";
        } else {
            Map<String, Object> map = getMap(ex);
            return toJsonString(map, true);
        }
    }
    public static Map<String, Object> getMap(Throwable ex) {
        LinkedHashMap<String, Object> msg = new LinkedHashMap();
        if (ex == null) {
            return msg;
        } else {
            ex = getHandleException(ex);
            msg.put("message", ex.getMessage());
            msg.put("cn/meteorological_bigdata/exception", ex.getClass().getSimpleName());
            StackTraceElement[] trace = ex.getStackTrace();
            if (trace != null && trace.length > 0) {
                int index = 0;
                StackTraceElement[] var4 = trace;
                int var5 = trace.length;

                for(int var6 = 0; var6 < var5; ++var6) {
                    StackTraceElement item = var4[var6];
                    if (item.toString().indexOf("com.jdjqkj.") >= 0) {
                        msg.put("code_" + index++, item.toString());
                    }
                }
            }

            return msg;
        }
    }

    private static String toJsonString(Object object, boolean isPrettyFormat) {
        try {
            Class<?> cls = Class.forName("com.jdjqkj.jd_util_basic.JdStringUtil");
            Method method = cls.getMethod("toJsonString", Object.class, Boolean.TYPE);
            return (String)method.invoke((Object)null, object, isPrettyFormat);
        } catch (Exception var4) {
            LoggerFactory.getLogger(QxEx.class).error("[Qx] 将对象转为JSON字符串错误:" + var4.getMessage());
            return null;
        }
    }
    private void addJdExLog(Class<?> cls, String message, Throwable ex) {
        if (ex == null) {
            LoggerFactory.getLogger(cls).warn("[Qx] " + message);
        } else {
            ex = getHandleException(ex);
            String err = message + (Strings.isNullOrEmpty(ex.getMessage()) ? "" : " -> " + ex.getMessage());
            if (ex.getClass().equals(QxEx.class) != Boolean.TRUE && ex.getClass().equals(ThreadDeath.class) != Boolean.TRUE && ex.getClass().equals(InterruptedException.class) != Boolean.TRUE) {
                LoggerFactory.getLogger(cls).error("[Qx] " + err, ex);
            } else {
                LoggerFactory.getLogger(cls).error("[Qx] " + err);
            }
        }
    }
    public int getErrCode() {
        return this.errCode;
    }

    public Class<?> getCls() {
        return this.cls;
    }

    public String getMessage() {
        return this.error;
    }

    @Deprecated
    public String toJsonString() {
        return getJsonString(this);
    }

    public Map<String, Object> toMap() {
        return getMap(this);
    }

    public String toJSON() {
        return getJsonString(this);
    }

}
