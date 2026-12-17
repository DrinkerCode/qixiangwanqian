package cn.meteorological_bigdata.utils.qxUntils;

import cn.meteorological_bigdata.utils.DbService;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

public final class QxTypeUtil {
    public QxTypeUtil() {
    }

    public static Object getStringToTypeValue(Class<?> cls, String value) {
        if (String.class.equals(cls)) {
            return StringUntil.toString(value);
        } else if (!Integer.TYPE.equals(cls) && !Integer.class.equals(cls)) {
            if (!Long.TYPE.equals(cls) && !Long.class.equals(cls)) {
                if (BigInteger.class.equals(cls)) {
                    long val = QxLongUtil.tolong(value, 0L);
                    return BigInteger.valueOf(val);
                } else if (BigDecimal.class.equals(cls)) {
                    double val = QxDoubleUtil.todouble(value, 0.0);
                    return BigDecimal.valueOf(val);
                } else if (!Double.TYPE.equals(cls) && !Double.class.equals(cls)) {
                    if (!Float.TYPE.equals(cls) && !Float.class.equals(cls)) {
                        if (BigDecimal.class.equals(cls)) {
                            float v = (float) QxDoubleUtil.todouble(value, -99999.999);
                            return (double) v == -99999.999 ? null : new BigDecimal((double) v);
                        } else if (!Boolean.TYPE.equals(cls) && !Boolean.class.equals(cls)) {
                            LocalDateTime date;
                            if (Date.class.equals(cls)) {
                                date = QxDateUtil.getStringToLocalDateTime(value);
                                return date == null ? null : QxDateUtil.getLocalDateTimeToDate(date);
                            } else if (LocalDateTime.class.equals(cls)) {
                                return QxDateUtil.getStringToLocalDateTime(value);
                            } else if (LocalDate.class.equals(cls)) {
                                date = QxDateUtil.getStringToLocalDateTime(value);
                                return date == null ? null : date.toLocalDate();
                            } else if (LocalTime.class.equals(cls)) {
                                return QxDateUtil.getStringToLocalTime(value);
                            } else if (Time.class.equals(cls)) {
                                LocalTime time = QxDateUtil.getStringToLocalTime(value);
                                return time == null ? null : Time.valueOf(time);
                            } else {
                                return null;
                            }
                        } else {
                            if (StringUntil.toString(value).equalsIgnoreCase("0")) {
                                value = "false";
                            }

                            if (StringUntil.toString(value).equalsIgnoreCase("1")) {
                                value = "true";
                            }

                            return QxBoolenUtil.toboolean(value, false);
                        }
                    } else {
                        return (float) QxDoubleUtil.todouble(value, 0.0);
                    }
                } else {
                    return QxDoubleUtil.todouble(value, 0.0);
                }
            } else {
                return QxLongUtil.tolong(value, 0L);
            }
        } else {
            return QxIntUtil.toInt(value, 0);
        }
    }

    public static <T> T getTypeValue(Class<T> cls, Object keyValue) {
        if (keyValue == null) {
            return null;
        } else if (cls.equals(keyValue.getClass())) {
            return (T) keyValue;
        } else if (cls == String.class) {
            return (T) StringUntil.toString(keyValue);
        } else {
            Integer value;
            if (cls == Integer.TYPE) {
                value = QxIntUtil.toInt(keyValue, 0);
                return (T) value;
            } else if (cls == Integer.class) {
                value = QxIntUtil.toInteger(keyValue, (Integer) null);
                return (T) value;
            } else {
                Long value_;
                if (cls == Long.TYPE) {
                    value_ = QxLongUtil.tolong(keyValue, 0L);
                    return (T) value_;
                } else if (cls == Long.class) {
                    value_ = QxLongUtil.toLong(keyValue, (Long) null);
                    return (T) value_;
                } else {
                    Double value_d;
                    if (cls == Double.TYPE) {
                        value_d = QxDoubleUtil.toDouble(keyValue, 0.0);
                        return (T) value_d;
                    } else if (cls == Double.class) {
                        value_d = QxDoubleUtil.toDouble(keyValue, (Double) null);
                        return (T) value_d;
                    } else {
                        Float value_f = null;
                        if (cls == Float.TYPE) {
                            value_f = QxFloatUtil.toFloat(keyValue, 0.0F);
                            return (T) value_f;
                        } else if (cls == Float.class) {
                            value_f = QxFloatUtil.toFloat(keyValue, (Float) null);
                            return (T) value_f;
                        } else {
                            Boolean value_b;
                            if (cls == Boolean.TYPE) {
                                value_b = QxBoolenUtil.toBoolean(keyValue, false);
                                return (T) value_b;
                            } else if (cls == Boolean.class) {
                                value_b = QxBoolenUtil.toBoolean(keyValue, (Boolean) null);
                                return (T) value_b;
                            } else if (cls == LocalDateTime.class) {
                                if (keyValue.getClass().equals(String.class)) {
                                    return (T) QxDateUtil.getStringToLocalDateTime((String) keyValue);
                                } else if (keyValue instanceof Date) {
                                    return (T) QxDateUtil.getDateToLocalDateTime((Date) keyValue);
                                } else if (keyValue.getClass().equals(LocalDate.class)) {
                                    return (T) ((LocalDate) keyValue).atTime(LocalTime.of(0, 0));
                                } else {
                                    return !keyValue.getClass().equals(Long.class) && !keyValue.getClass().equals(Long.TYPE) ? null : (T) QxDateUtil.getLocalDateTimeByStamp((Long) keyValue);
                                }
                            } else {
                                LocalDateTime localDateTime;
                                if (cls == Date.class) {
                                    if (!keyValue.getClass().equals(String.class)) {
                                        Date date;
                                        if (keyValue.getClass().equals(LocalDateTime.class)) {
                                            date = QxDateUtil.getLocalDateTimeToDate((LocalDateTime) keyValue);
                                            return (T) date;
                                        }

                                        if (keyValue.getClass().equals(LocalDate.class)) {
                                            date = QxDateUtil.getLocalDateToDate((LocalDate) keyValue);
                                            return (T) date;
                                        }

                                        return null;
                                    }

                                    localDateTime = QxDateUtil.getStringToLocalDateTime((String) keyValue);
                                    if (localDateTime != null) {
                                        Date date = QxDateUtil.getLocalDateTimeToDate(localDateTime);
                                        return (T) date;
                                    }
                                } else {
                                    if (cls == LocalDate.class) {
                                        if (keyValue.getClass().equals(String.class)) {
                                            localDateTime = QxDateUtil.getStringToLocalDateTime((String) keyValue);
                                            if (localDateTime != null) {
                                                return (T) localDateTime.toLocalDate();
                                            }

                                            return null;
                                        }

                                        if (keyValue.getClass().equals(Date.class)) {
                                            localDateTime = QxDateUtil.getDateToLocalDateTime((Date) keyValue);
                                            return (T) localDateTime.toLocalDate();
                                        }

                                        if (keyValue.getClass().equals(java.sql.Date.class)) {
                                            return (T) ((java.sql.Date) keyValue).toLocalDate();
                                        }

                                        return null;
                                    }

                                    if (cls == LocalTime.class) {
                                        if (keyValue.getClass().equals(String.class)) {
                                            LocalTime localTime = QxDateUtil.getStringToLocalTime((String) keyValue);
                                            if (localTime != null) {
                                                return (T) localTime;
                                            }

                                            localDateTime = QxDateUtil.getStringToLocalDateTime((String) keyValue);
                                            if (localDateTime != null) {
                                                return (T) localDateTime.toLocalTime();
                                            }

                                            return null;
                                        }

                                        if (keyValue.getClass().equals(LocalDateTime.class)) {
                                            localDateTime = (LocalDateTime) keyValue;
                                            return (T) localDateTime.toLocalTime();
                                        }

                                        if (keyValue.getClass().equals(Time.class)) {
                                            Time time = (Time) keyValue;
                                            return (T) time.toLocalTime();
                                        }

                                        if (keyValue.getClass().equals(Date.class)) {
                                            localDateTime = QxDateUtil.getDateToLocalDateTime((Date) keyValue);
                                            return (T) localDateTime.toLocalTime();
                                        }

                                        return null;
                                    }

                                    if (cls == BigInteger.class) {
                                        value = Math.toIntExact(QxLongUtil.toLong(keyValue, (Long) null));
                                        if (value == null) {
                                            return null;
                                        }

                                        return (T) BigInteger.valueOf(value);
                                    }

                                    if (cls == BigDecimal.class) {
                                        if (keyValue.getClass().equals(String.class)) {
                                            double value_double = QxDoubleUtil.todouble(keyValue, 0.0);
                                            return (T) BigDecimal.valueOf(value_double);
                                        }

                                        if (keyValue.getClass().equals(BigInteger.class)) {
                                            BigInteger value_big = (BigInteger) keyValue;
                                            return (T) BigDecimal.valueOf((long) value_big.intValue());
                                        }

                                        if (!keyValue.getClass().equals(Long.class) && !keyValue.getClass().equals(Long.TYPE)) {
                                            if (!keyValue.getClass().equals(Integer.class) && !keyValue.getClass().equals(Integer.TYPE)) {
                                                if (!keyValue.getClass().equals(Double.class) && !keyValue.getClass().equals(Double.TYPE)) {
                                                    if (!keyValue.getClass().equals(Float.class) && !keyValue.getClass().equals(Float.TYPE)) {
                                                        return null;
                                                    }
                                                    float value_float = (Float) keyValue;
                                                    return (T) BigDecimal.valueOf((double) value_float);
                                                }
                                                double value_double = (Double) keyValue;
                                                return (T) BigDecimal.valueOf(value_double);
                                            }
                                            Integer value_Integer = (Integer) keyValue;
                                            return (T) BigDecimal.valueOf((long) value_Integer);
                                        }
                                        Long value_long = (Long) keyValue;
                                        return (T) BigDecimal.valueOf(value_long);
                                    }
                                }

                                try {
                                    return (T) keyValue;
                                } catch (Exception var4) {
                                    QxLogUtil.error(QxTypeUtil.class, "根据类型转换Object异常 -> " + cls.getSimpleName() + " 转 " + keyValue.getClass().getSimpleName());
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
