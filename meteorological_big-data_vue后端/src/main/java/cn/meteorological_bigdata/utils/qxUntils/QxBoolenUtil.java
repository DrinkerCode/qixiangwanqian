package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.exception.QxEx;

public final class QxBoolenUtil {
    public QxBoolenUtil() {
    }

    public static boolean toboolean(Object object) {
        return toboolean(object, (Boolean)null);
    }

    public static boolean toboolean(Object object, Boolean defalutValue) {
        try {
            if (StringUntil.isEmpty(object)) {
                throw new QxEx("值不能为空");
            } else {
                Integer intValue = QxIntUtil.toInteger(object, (Integer)null);
                if (intValue != null) {
                    return intValue >= 1;
                } else {
                    String value = StringUntil.toString(object).trim();
                    return Boolean.parseBoolean(value);
                }
            }
        } catch (Exception var4) {
            if (defalutValue != null) {
                return defalutValue;
            } else {
                throw new QxEx(QxBoolenUtil.class, "将字符串转boolean类型", var4);
            }
        }
    }

    public static Boolean toBoolean(Object object) {
        try {
            return toboolean(object, (Boolean)null);
        } catch (Exception var2) {
            return null;
        }
    }

    public static Boolean toBoolean(Object object, Boolean defalutValue) {
        try {
            return toboolean(object, (Boolean)null);
        } catch (Exception var3) {
            return defalutValue;
        }
    }

    public static void main(String[] args) {
        System.out.println(toboolean("0", false));
    }

    static {
    }
}
