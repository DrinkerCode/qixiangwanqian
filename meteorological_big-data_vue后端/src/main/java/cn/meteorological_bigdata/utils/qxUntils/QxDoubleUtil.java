package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.enums.RoundType;
import cn.meteorological_bigdata.exception.QxEx;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DecimalFormat;

public final class QxDoubleUtil {
    public QxDoubleUtil() {
    }

    public static boolean isDouble(String str) {
        try {
            (new BigDecimal(str)).toString();
            return true;
        } catch (Exception var2) {
            return false;
        }
    }

    public static double toRound(double value, int digits) {
        return toRound(value, digits, RoundType.ROUND_HALF_UP);
    }

    public static double toRound(double value, int digits, RoundType roundType) {
        try {
            if (digits < 0) {
                digits = 0;
            }

            BigDecimal b = new BigDecimal(value);
            value = b.setScale(digits, roundType.getValue()).doubleValue();
            return value;
        } catch (Exception var5) {
            throw new QxEx(QxDoubleUtil.class, "四舍五入保留小数位数", var5);
        }
    }

    public static double todouble(Object object) {
        return todouble(object, (Double)null);
    }

    public static double todouble(Object object, Double defalutValue) {
        try {
            if (StringUntil.isEmpty(object)) {
                throw new QxEx("值不能为空");
            } else if (!object.getClass().equals(Integer.class) && !object.getClass().equals(Integer.TYPE)) {
                if (!object.getClass().equals(Long.class) && !object.getClass().equals(Long.TYPE)) {
                    if (!object.getClass().equals(Double.class) && !object.getClass().equals(Double.TYPE)) {
                        if (!object.getClass().equals(Float.TYPE) && !object.getClass().equals(Float.class)) {
                            if (!object.getClass().equals(Boolean.class) && !object.getClass().equals(Boolean.TYPE)) {
                                if (object.getClass().equals(BigInteger.class)) {
                                    return ((BigInteger)object).doubleValue();
                                } else if (object.getClass().equals(BigDecimal.class)) {
                                    return ((BigDecimal)object).doubleValue();
                                } else {
                                    String value = String.valueOf(object).trim();
                                    if (value.matches("^[-0-9.]*$") == Boolean.FALSE) {
                                        throw new QxEx("值内容错误[" + object + "]");
                                    } else {
                                        return Double.parseDouble(value);
                                    }
                                }
                            } else {
                                return (Boolean)object ? 1.0 : 0.0;
                            }
                        } else {
                            return ((Float)object).doubleValue();
                        }
                    } else {
                        return (Double)object;
                    }
                } else {
                    return ((Long)object).doubleValue();
                }
            } else {
                return ((Integer)object).doubleValue();
            }
        } catch (Exception var3) {
            if (defalutValue != null) {
                return defalutValue;
            } else {
                throw new QxEx(QxDoubleUtil.class, "字符串转Double时错误", var3);
            }
        }
    }

    public static Double toDouble(Object object) {
        try {
            return todouble(object, (Double)null);
        } catch (Exception var2) {
            return null;
        }
    }

    public static Double toDouble(Object object, Double defalutValue) {
        try {
            return todouble(object, (Double)null);
        } catch (Exception var3) {
            return defalutValue;
        }
    }

    public static String toString(double value) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        String str = decimalFormat.format(value);
        return str.startsWith(".") ? "0" + str : str;
    }

    public static String toString(double value, int digits) {
        String pattern = "0";
        if (digits > 0) {
            pattern = "." + StringUntil.paddingRight(pattern, digits, "0");
        }

        DecimalFormat decimalFormat = new DecimalFormat(pattern);
        String str = decimalFormat.format(value);
        return str.startsWith(".") ? "0" + str : str;
    }
}
