package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;
import cn.meteorological_bigdata.utils.qxUntils.QxDoubleUtil;

public final class QxFloatUtil {
    public QxFloatUtil() {
    }

    public static float tofloat(Object object) {
        return tofloat(object, (Float)null);
    }

    public static float tofloat(Object object, Float defalutValue) {
        try {
            double value = QxDoubleUtil.todouble(object, (Double)null);
            return Double.valueOf(value).floatValue();
        } catch (Exception var4) {
            if (defalutValue != null) {
                return defalutValue;
            } else {
                throw new QxEx(QxDoubleUtil.class, "字符串转float时错误", var4);
            }
        }
    }

    public static Float toFloat(Object object) {
        try {
            double value = QxDoubleUtil.todouble(object, (Double)null);
            return Double.valueOf(value).floatValue();
        } catch (Exception var3) {
            return null;
        }
    }

    public static Float toFloat(Object object, Float defalutValue) {
        try {
            double value = QxDoubleUtil.todouble(object, (Double)null);
            return Double.valueOf(value).floatValue();
        } catch (Exception var4) {
            return defalutValue;
        }
    }

    public static String toString(float value) {
        return QxDoubleUtil.toString(Float.valueOf(value).doubleValue());
    }

    public static String toString(float value, int digits) {
        return QxDoubleUtil.toString(Float.valueOf(value).doubleValue(), digits);
    }
}
