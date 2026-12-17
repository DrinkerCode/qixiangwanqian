package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;

import java.math.BigDecimal;
import java.math.BigInteger;

public final class QxLongUtil {
    public QxLongUtil() {
    }

    public static long tolong(Object object) {
        return tolong(object, (Long)null);
    }

    public static long tolong(Object object, Long defalutValue) {
        try {
            if (StringUntil.isEmpty(object)) {
                throw new QxEx("值不能为空");
            } else if (!object.getClass().equals(Double.class) && !object.getClass().equals(Double.TYPE)) {
                if (!object.getClass().equals(Integer.class) && !object.getClass().equals(Integer.TYPE)) {
                    if (!object.getClass().equals(Boolean.class) && !object.getClass().equals(Boolean.TYPE)) {
                        if (!object.getClass().equals(Float.class) && !object.getClass().equals(Float.TYPE)) {
                            if (!object.getClass().equals(Short.class) && !object.getClass().equals(Short.TYPE)) {
                                if (!object.getClass().equals(Byte.class) && !object.getClass().equals(Byte.TYPE)) {
                                    if (object.getClass().equals(BigDecimal.class)) {
                                        return ((BigDecimal)object).longValue();
                                    } else if (object.getClass().equals(BigInteger.class)) {
                                        return ((BigInteger)object).longValue();
                                    } else if (object.getClass().equals(Integer.class)) {
                                        return ((Integer)object).longValue();
                                    } else {
                                        String value = StringUntil.toString(object);
                                        if (value.matches("^[-0-9]*$") == Boolean.FALSE) {
                                            throw new QxEx("值内容错误[" + object + "]");
                                        } else {
                                            return Long.parseLong(value);
                                        }
                                    }
                                } else {
                                    return ((Byte)object).longValue();
                                }
                            } else {
                                return ((Short)object).longValue();
                            }
                        } else {
                            return ((Float)object).longValue();
                        }
                    } else {
                        return (Boolean)object ? 1L : 0L;
                    }
                } else {
                    return ((Integer)object).longValue();
                }
            } else {
                return ((Double)object).longValue();
            }
        } catch (Exception var3) {
            if (defalutValue != null) {
                return defalutValue;
            } else {
                throw new QxEx(QxIntUtil.class, "字符串转long", var3);
            }
        }
    }

    public static Long toLong(Object object) {
        try {
            return tolong(object, (Long)null);
        } catch (Exception var2) {
            return null;
        }
    }

    public static Long toLong(Object object, Long defalutValue) {
        try {
            return tolong(object, (Long)null);
        } catch (Exception var3) {
            return defalutValue;
        }
    }
}
