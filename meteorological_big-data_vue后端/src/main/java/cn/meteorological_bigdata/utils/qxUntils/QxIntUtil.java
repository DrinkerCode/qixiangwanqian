package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;

import java.math.BigDecimal;
import java.math.BigInteger;

public final class QxIntUtil {
    public QxIntUtil() {
    }

    public static boolean isInt(String str) {
        try {
            if (str.matches("^[-0-9]*$") == Boolean.TRUE) {
                (new BigDecimal(str)).toString();
                return true;
            } else {
                return false;
            }
        } catch (Exception var2) {
            return false;
        }
    }

    public static int toInt(Object inString) {
        return toInt(inString, (Integer)null);
    }

    public static int toInt(Object object, Integer defalutValue) {
        try {
            if (StringUntil.isEmpty(object)) {
                throw new QxEx("值不能为空");
            } else if (!object.getClass().equals(Double.class) && !object.getClass().equals(Double.TYPE)) {
                if (!object.getClass().equals(Long.class) && !object.getClass().equals(Long.TYPE)) {
                    if (!object.getClass().equals(Boolean.class) && !object.getClass().equals(Boolean.TYPE)) {
                        if (!object.getClass().equals(Float.class) && !object.getClass().equals(Float.TYPE)) {
                            if (!object.getClass().equals(Short.class) && !object.getClass().equals(Short.TYPE)) {
                                if (!object.getClass().equals(Byte.class) && !object.getClass().equals(Byte.TYPE)) {
                                    if (object.getClass().equals(BigDecimal.class)) {
                                        return ((BigDecimal)object).intValue();
                                    } else if (object.getClass().equals(BigInteger.class)) {
                                        return ((BigInteger)object).intValue();
                                    } else if (object.getClass().equals(Integer.class)) {
                                        return (Integer)object;
                                    } else {
                                        String value = StringUntil.toString(object).trim();
                                        if (value.matches("^[0-9-]*$") == Boolean.FALSE) {
                                            throw new QxEx("值内容错误[" + object + "]");
                                        } else {
                                            return Integer.parseInt(value);
                                        }
                                    }
                                } else {
                                    return ((Byte)object).intValue();
                                }
                            } else {
                                return ((Short)object).intValue();
                            }
                        } else {
                            return ((Float)object).intValue();
                        }
                    } else {
                        return (Boolean)object ? 1 : 0;
                    }
                } else {
                    return ((Long)object).intValue();
                }
            } else {
                return ((Double)object).intValue();
            }
        } catch (Exception var3) {
            if (defalutValue != null) {
                return defalutValue;
            } else {
                throw new QxEx(QxIntUtil.class, "字符串转int", var3);
            }
        }
    }

    public static Integer toInteger(Object object, Integer defalutValue) {
        try {
            return toInt(object);
        } catch (Exception var3) {
            return defalutValue;
        }
    }

    public static String toHexString(long value, int hex) {
        return StringUntil.toHexString(value, hex);
    }

    public static String toHex(int num) {
        return Integer.toHexString(num);
    }

    public static long toHexLong(String hexStr, int hex) {
        return StringUntil.toHexStringToLong(hexStr, hex);
    }
}
